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
#TODO-changable-config-at-runtime #TODO-config-loadable-from-file
### FeatureHouse Configs

### Runtime Configs

## How to run
Build the project using FeatureHouse. #TODO-elaborate
From the base folder, go into the `coevolution` folder and execute `mvn clean compile javafx:run` in a terminal.

## TODO
* refactor configs to be able to use file
* refactor water into resources
* refactor resource configs
* Resolve issue where sleeping creatures get eaten (watchful eye vs immune)