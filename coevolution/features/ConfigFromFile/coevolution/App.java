package coevolution;

import coevolution.environment.World;
import coevolution.visual.WorldView;
import coevolution.visual.utils.ZoomableScrollPane;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import javafx.application.Application;
import javafx.scene.paint.Color;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import java.io.IOException;


public class App extends Application {
	private String defaultConfigFilename = "configurations.yml";
	
	
	// ---------------------------------------------------------------
	// Startup methods
	// ---------------------------------------------------------------
	
	private void init_classes() {
		original();
		this.config.loadFromFile(defaultConfigFilename);
		try {
			this.config.writeInFile(defaultConfigFilename);
		} catch (IOException e) {
			System.out.println(String.format("Could not write config to file '%s'", defaultConfigFilename));
			e.printStackTrace();
		}
	}
}
