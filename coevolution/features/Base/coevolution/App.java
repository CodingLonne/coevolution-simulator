package coevolution;

import coevolution.environment.World;
import coevolution.visual.WorldView;
import coevolution.visual.utils.ZoomableScrollPane;
import java.lang.Number;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.util.Duration;
import javafx.application.Application;
import javafx.scene.paint.Color;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;


public class App extends Application {
	private CentralConfig config;
	private Timeline timeline;
	private World world;
	
	public static BorderPane makeWorld(World world) {
		// make world view and place it in scrollpane
		WorldView worldView = new WorldView(world);
		ZoomableScrollPane scrollPane = new ZoomableScrollPane(worldView);
		scrollPane.setBackground(new Background(new BackgroundFill(Color.BLACK, null, null)));
		// put worldview-scrollpane, (and info screen) in Hbox
		BorderPane borderPane = new BorderPane();
		borderPane.setCenter(scrollPane);
		return borderPane;
	}

	// ---------------------------------------------------------------
	// default methods needed for javafx application
	// ---------------------------------------------------------------
	@Override
	public void start(Stage primaryStage) throws Exception {
		startup();
		Scene scene = new Scene(makeWorld(world));
		primaryStage.setTitle("Co-evolution Simulator");
		primaryStage.setScene(scene);
		primaryStage.show();
		
		if (this.timeline != null) {
			this.timeline.play();
		}
	}
	


	public static void main(String[] args) {
		launch(args);
	}
	
	// ---------------------------------------------------------------
	// Startup methods
	// ---------------------------------------------------------------
	
	private void startup() {
		init_classes();
        world.spawnCreaturesOnEdge(10);
	}
	
	private void init_classes() {
		this.config = new CentralConfig();
		this.world = new World(config);
		init_timeline(this.config.getFps());
		this.config.fpsProperty().addListener(new ChangeListener<Number>() {
			@Override
			public void changed(ObservableValue<? extends Number> observable, Number oldValue, Number newValue) {
				init_timeline(newValue.intValue());
				if (timeline != null) {
					timeline.play();
				}
			}
		});
	}
	
	private void init_timeline(int fps) {
		if (this.timeline != null) {
			this.timeline.stop();
		}
		if (fps <= 0) {
			this.timeline = null;
		} else {
			this.timeline = new Timeline(new KeyFrame(new Duration(1000d/fps), step));
	        this.timeline.setCycleCount(Timeline.INDEFINITE);
		}
	}
	
	// ---------------------------------------------------------------
	// Step methods
	// ---------------------------------------------------------------
	
	private EventHandler<ActionEvent> step = new EventHandler<ActionEvent>() {
        @Override
        public void handle(ActionEvent e) {
        	world.step();
        }
    };
}
