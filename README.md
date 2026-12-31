# Simulating Co-evolution

This project is a software product line made using FeatureHouse that simulates evolution on simple creatures that move around in a simple world. The creatures need to find food to survive and procreate before their energy runs out and their genes either help or hinder them in this process. In this way we simulate natural selection where the ones most fit to survive and procreate, pass on their traits to the next generation.

## Experiments
In this section we detail several possible experiments you can do analogous to real world phenomena. When executing these experiments please keep in mind that these experiments are conducted in a very simple world and are probably not be reproducible in the real world. However, we can attempt to explain the phenomena in this simple world using biological theory as a kind of though experiment, which will improve our understanding of these biological theories.

## Implementation Details
In this section we go into detail about the way different things are implemented.
### Global structure
The visuals of the project are run using javafx and the config of the project is run using a combination of FeatureHouse and a CentralConfig. In general any big features requiring the modification of code are defined in the FeatureHouse config and any configurations that are numerical or have no big impact on the behavior of the code are defined in the centralConfig.

When starting the program a World (and when enabled info-screens) gets created and a javafx-timeline gets started which executes the "step"-method of the world and the creatures 50 times per second. Every "step" the creatures will decide what to do and potentially food gets spawned [^1].

[^1]: Food gets spawned only when the food-feature is enabled.

### Creature behavior
Creatures perceive the world through the method `world.perceive(creature)`, which returns an instance of the `Perceive`-class containing all the entities that the creature can see at that moment. The `Perceive`-class categorizes the entities into 4 categories:

- Threats (When hunting is enabled)
- Necessities (needed to survive)
- Desires (breeding-partners, extra food, etc)
- Shelter (When shelters are enabled)

The creature will consider all these in order meaning:
1. If there is a threat nearby, then it will move away from that threat
2. If there is a necessity nearby, then it will move towards that necessity
3. If there is a desire nearby, then it will move towards that desire
4. If nothing is nearby, and it is not yet tired, then it will wander
5. If it is tired, then it will move towards a shelter if possible

There are a few circumstances where this default behavior may be overridden these include:
- When a creature has 0 energy left, the creature may die or fall asleep
- When a creature is sleeping, it may not move, but it will recover energy (Nap-feature) or sleep till the night is over (NightSleep).

## Configurable properties and their explanation
There are 2 types of configs. Those that are selected in FeatureHouse before running the project (these affect the code generated) and those that are changeable in the central config of the project at runtime. (Usually these are numbers affecting specific mechanics). We will clarify both of these below.
#TODO-changable-config-at-runtime 
### FeatureHouse Configs
The FeatureHouse configs are all features, which affect substantial parts of the code. They can only be changed before running the project, while the other configs can be changed during.
#### `Base`-feature
The `Base`-feature is always enabled, and it implements all methods and structures which are required in every single configuration, such as the world, the creatures, creature vision and the visual pane.
#### Worldshape features: The `Circle`-feature and `Square`-feature
These features decide the shape of the world, that the creatures inhabit. One of these is always enabled.
#### Reproduction features
##### The kind of Reproduction
There are 2 kinds of reproduction to choose from: `AsexualReproduction` or `SexualReproduction`. The asexual reproduction feature means the creatures reproduce asexually, meaning they don't require a partner in order to reproduce. In contrast, sexual reproduction does require a partner and the creatures are gendered.
##### When to give birth.
After the resources are gathered, the creatures get to give birth. When this happens is determined by which of these features is enabled.
* `BirthBeforeSleep`-feature. This means creatures give birth right before they fall asleep.
* `BirthAtWakeUp`-feature. This means creatures give birth when they wake up.
* `BirthRightAway`-feature. This feature allows creatures to give birth as soon as they have the resources to do so. This is handy for then the `sleep`-feature is not enabled, but is dangerous when creatures have access to many resources as the `maxLitterSize`-cap is not effective in this case.
#### Energy related features
The `Energy`-feature is non-optional and introduces an energy limitation for the creatures. This means that creatures slowly run out of energy as they move, and when they run out, they either die or fall asleep. This introduces stakes into the lives of the creatures, because it gives them a time-limit. Creatures can influence how much energy they spend by their genes. Some genes/attributes spend energy as part of their trade-offs. The base energy consumption is calculated using `c*size^3*speed^2`. This is derived from the kinetic formula `0.5*m*v^2`, where c helps calculate the density and shape factor. Some other genes such as `sense` add to the energy consumption.
##### Sleep features
Creatures can sleep to recharge energy. They do this either at the edge of the map or in shelters when enabled. If they do not reach these before running out of energy, they will die. There are 2 kinds of sleep. `Naps` or `NightSleep`. The `Nightsleep`-feature lets all creatures wake up at the same time, while the `Naps`-feature slowly charges the creatures energy until it has reached the max.
##### Food features
The `Food`-feature spawns food into the map for creatures to collect. You can set food as a resource creatures need to collect in order to survive sleeping or to reproduce. There are several features handling the way in which food spawns. These include:
* The `Expiration`-feature, which despawns food after a certain amount of time. This prevents food from accumulating away from creatures reach and filling up the food-cap.  
* The `MorningRespawn`-feature despawns all food at the same time that all the creatures wake up. (This requires the `NightSleep`-feature to be enabled). This helps reset the field for the next day. 
* The `FoodAllAtOnce`-feature spawns as much food as possible every time that all the creatures wake up. (This requires the `NightSleep`-feature to be enabled). This helps in confunction with `MorningRespawn` to reset the field for the next day. 

##### Hunting features
The `Hunting`-feature enables creatures to hunt each other. This provides them with the resources of the prey-creature and potential bonus resources. Who hunts who must be determined by one or more of the following features.
* The `HuntingGene`-feature introduces a gene, which decides whether a creature is able to hunt or not. To hunt the hunter must have the hunting gene enabled _and_ the prey must have the hunting gene disabled.
* The `SizeBasedHunting`-Feature enables a maximum size on the prey. The prey may be at most `maxPreySize`x the size of the hunter. Usually this is a fraction between 0.0 and 1.0, but in conjunction with the hunting gene it may be bigger.
###### Disengaging the hunt
In response to an observed phenomenon where a hunter chases a faster prey till far outside the map, just for them both to die from lack of energy, a feature was introduced, which allows the hunter to give up on hunts where it gains too slowly on its prey. By default, this disengaging behavior is triggered whenever the prey is faster than the hunter, but by enabling the `DisengageHuntGene`, this threshold for this behavior may be tweaked.
#### Genetics features
The `Genetics`-feature allows access to many genes, which can influence the properties of creatures in various ways. Currently there are the following available genes:
* `SpeedGene`: Controls the speed of the creature. Faster movement costs more energy.
* `SizeGene`: Controls the size of the creature. Heavier creatures consume more energy.
* `SenseGene`: Controls how far the creature can perceive other entities. Perceiving further consumes more energy.
* `HuntingGene`: Controls whether the creature can hunt other creatures. 
* `DisengageHuntGene`: Controls when a hunting creature will give up its hunt.
##### Mutation methods
Every time a creature reproduces, its child will have similar genes with a small mutation. There are 2 mutation methods:
* `BasicMutation`: Draws a number with equal probability between 1 and `maxContinuousMutation` and uses this to either divide or multiply by (50/50 chance). This ensures that the chance to increase is equal to the chance to decrease.
* `NormalDistributionMutation`: Increases or decreases the number based on the gaussian mutation with a similar method to ensure equal decrease vs increase likelyhood.

#### Structure Features
There are several structures which may be enabled. These include shelters and water ponds.
##### Shelters
The `Shelters`-feature introduces as an alternative sleeping place to the edge. However, shelters only house a limited amount of creatures.
##### WaterPonds
The `WaterPond`-feature introduces an obstacle for creatures to navigate around. You max also enable the `WaterNeed`-feature to require creatures to visit water ponds for survival and/or reproduction.

#### Infographics features
There are several infographics that are displayed to the right of the world. You can choose which ones are available by enabling the following features:
* The `CreatureList`-feature adds a list of all the alive creatures.
* The `Graph`-feature contains various graphs showing how different genes evolved over time.
* The `Histogram`-feature contains various histograms showing the distribution of genes over different creatures.

#### Config features
There are a few features that interact with configs. One of these is the `ConfigFromFile`-feature, which loads the configured parameters from a file. By default, it does this from a file named `configurations.yml` which is located in the 'coevolution' folder.

### Runtime Configs
The runtime configs are all the configs which can be manipulated during runtime or via a configurations-yml file. These are usually numerical values. Here they are all listed:
* `fps`: This parameter determines the amount of frames (or `step`-calls) per second.
* `defaultRadius`: This parameter determines the radius that get spawned in initially.
* `defaultSpeed`: This parameter determines the speed that get spawned in initially.
* `defaultSense`: When sense is enabled, this parameter determines the sense that creatures get spawned with initially.
* `worldSize`: This parameter determines the radius of the world when it is circular or square.
#### Breeding configs
* `litterSize`: This parameter determines the amount of children a creature is able to get in 1 labour. This only applies when birth time is not set to immediately, because then the birth limitation is based on cooldown instead.
* `birthCooldown`: This parameter determines the cooldown between birthing children.
* `foodRequiredPerReproduction`: This parameter determines the amount of food needed for reproduction.
#### Mutation configs
* `maxContinuousMutation`: This parameter determines the maximum offset a mutation can give to a gene. This only applies when `BasicMutation` is selected.
* `standardDeviationMutation`: This parameter determines the standard deviation of the mutation. This only applies when `NormalDistributionMutation` is selected.
* `enumMutationChance`: This parameter determines how likely an enum-based gene is to change value.

#### Energy configs
* `fullEnergy`: This parameter determines the maximum energy a creature is able to charge to.
* `creatureDensity`: This parameter influences the energy use per step for creatures. Since energy consumption is based on the kinetic formula `0.5*m*v^2`, we need the creature density to convert from radius/size to mass.
* `foodEnergyValue`: Optionally food can restore energy to its consumer. This parameter determines how much.
* `senseCostPerUnit`: This parameter determines how much energy seeing further costs per step.

#### Resource configs
* `foodRequiredForSurvival`: This parameter determines the amount of food needed to survive sleep.
* `waterRequiredForSurvival`: This parameter determines the amount of water needed to survive sleep.
* `foodSpawnChancePerTick`: This parameter determines the chance that food spawns per tick.
* `maxFoodSpawned`: This parameter determines the max amount of food that gets to exist at once.
* `minFoodExpirationTime`: This parameter determines the minimal time food exists before expiring. (Only when the `Expiration`-feature is enabled)
* `minFoodExpirationTime`: This parameter determines the maximal time food exists before expiring. (Only when the `Expiration`-feature is enabled)
* `minPreyFoodValue`: The base amount of food prey gives.

#### Hunting configs
* `maxPreySize`: This parameter determines the maximum size that a hunter is allowed to hunt. If set to 1, a hunter is only allowed to hunt smaller creatures.

#### Sleeping configs
* `sleepEnergyRecoveryPerTick`: The amount of energy that gets recovered per tick when napping.

#### Structures
* `defaultShelterRadius`: This parameter determines the size of shelters.
* `shelterCapacity`: This parameter determines the amount of creatures a shelter can house.
* `shelterCount`: This parameter determines how many shelters get spawned.
* `waterPondRadius`: This parameter determines the size of the water ponds.
* `waterPondCount`: This parameter determines how many water ponds get spawned.

#### Visual configs
* `defaultFoodRadius`: The radius of food


## How to run
Build the project using FeatureHouse. #TODO-elaborate
From the base folder, go into the `coevolution` folder and execute `mvn clean compile javafx:run` in a terminal.

## TODO
* refactor water into resources
* refactor resource configs
* Resolve issue where sleeping creatures get eaten (watchful eye vs immune)
* Fix Sleeping creatures interaction with hunting
* Add sleep spots as a feature, so shelters and edge can both be disabled or enabled when sleep is selected. Maybe add 'goals' to movable entity to facilitate this.
* make options for how much energy children start with
* Add corpses of dead creatures when they die (improves hunting)
* Add gene that decides how many energy is put into offspring and ability for creature to distribute energy among offspring unequally
* add gene for variable speed per situation 