package coevolution;

import java.lang.Number;
import java.io.InputStream;
import java.io.FileInputStream;
import java.io.File;
import java.io.PrintWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.String;
import java.lang.Object;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.HashMap;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CentralConfig {
	private List<String> allPossibleConfigNames = List.of(
			"fps",
			"defaultRadius",
			"defaultSpeed",
			"defaultSense",
			"worldSize",
			"litterSize",
			"birthCooldown",
			"foodRequiredPerReproduction",
			"maxContinuousMutation",
			"standardDeviationMutation",
			"enumMutationChance",
			"fullEnergy",
			"newbornEnergy",
			"creatureDensity",
			"foodEnergyValue",
			"senseCostPerUnit",
			"foodRequiredForSurvival",
			"waterRequiredForSurvival",
			"foodSpawnChancePerTick",
			"maxFoodSpawned",
			"minFoodExpirationTime",
			"maxFoodExpirationTime",
			"minPreyFoodValue",
			"maxPreySize",
			"sleepEnergyRecoveryPerTick",
			"defaultShelterRadius",
			"shelterCapacity",
			"shelterCount",
			"waterPondRadius",
			"waterPondCount",
			"defaultFoodRadius"
			);
	public void loadFromFile(String filepath) {
		try {
			InputStream inputStream = new FileInputStream(new File(filepath));
	
			Yaml yaml = new Yaml();
			Map<String, Object> data = yaml.load(inputStream);
			for (String key : allPossibleConfigNames) {
				Object value = data.getOrDefault(key, null);
				if (value != null) attemptSet(key, value);
			}
		} catch (FileNotFoundException e) {
			System.out.println(String.format("'%s'-file not found", filepath));
		}
	}
	
	private void attemptSet(String key, Object value) {
		Object configProperty = getConfig(key);
		if (configProperty instanceof DoubleProperty) {
			if (value instanceof Number) {
				((DoubleProperty) configProperty).setValue((Number) value);
			} else {
				System.out.println(String.format("'%s' should be a number", key));
			}
		} else if (configProperty instanceof IntegerProperty) {
			if (value instanceof Number) {
				((IntegerProperty) configProperty).setValue((Number) value);
			} else {
				System.out.println(String.format("'%s' should be a number", key));
			}
		}
	}
	
	public void writeInFile(String filepath) throws IOException {
		Map<String, Object> dataMap = new LinkedHashMap<String, Object>();
		for (String key : allPossibleConfigNames) {
			Object configProperty = getConfig(key);
			if (configProperty instanceof DoubleProperty) {
				dataMap.put(key, ((DoubleProperty) configProperty).getValue());
			} else if (configProperty instanceof IntegerProperty) {
				dataMap.put(key, ((IntegerProperty) configProperty).getValue());
			}
		}
		File file = new File(filepath);
		file.createNewFile();
		
		PrintWriter writer = new PrintWriter(file);
		DumperOptions options = new DumperOptions();
		options.setIndent(2);
		options.setPrettyFlow(true);
		options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
		Yaml yaml = new Yaml(options);
		yaml.dump(dataMap, writer);
	}
}
