package coevolution;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import coevolution.visual.GraphPane;
import javafx.scene.layout.BorderPane;

public class App extends Application{
	public static BorderPane makeWorld(World world) {
		BorderPane borderPane = original(world);
		GraphPane graph = new GraphPane(world);
		borderPane.setRight(graph);
		return borderPane;
	}
}