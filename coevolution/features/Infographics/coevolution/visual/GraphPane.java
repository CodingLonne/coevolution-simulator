package coevolution.visual;
import coevolution.life.Creature;
import javafx.animation.AnimationTimer;
import javafx.scene.layout.HBox;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.BarChart;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.control.Button;
import javafx.scene.shape.Rectangle;
import javafx.event.EventHandler;
import javafx.beans.Observable;

import java.util.HashMap;
import java.util.List;

import coevolution.environment.World;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.scene.control.ListView;
import javafx.collections.ObservableList;
import javafx.util.Callback;
import javafx.scene.control.ListCell;
import java.util.Map;
import javafx.beans.value.ObservableValue;
import java.util.ArrayList;


public class GraphPane extends VBox{
	
	private BarChart<String, Number> barchart;
	
	private ObservableList<Creature> creatures; 
	
	Rectangle rHist = new Rectangle(450.0, 200.0, Color.MAROON);
	
	Rectangle rGraph = new Rectangle(450.0, 200.0, Color.PINK);
	
	// show a property's value rather than "DoubleProperty [value: ...]"
	private Object valueOf(Observable observable) {
		if (observable instanceof ObservableValue) {
			return ((ObservableValue<?>) observable).getValue();
		}
		return observable;
	}
	
	public void update(World world) {
	    // keep list contents in sync with the world (births and deaths)
	    java.util.List<Creature> current = world.getCreatures();
	    if (!creatures.equals(current)) {
	        creatures.setAll(current);
	    }
	    // re-run updateItem on the visible cells so changed values show
	    entityListView.refresh();
	}
	
	private List<Button> addButtons(World world){
		List<Button> buttons = new ArrayList<Button>();

		Button histogramButton = new Button("Histogram View");
		histogramButton.setOnAction(new EventHandler<ActionEvent>() {
			public void handle(ActionEvent e) {
				getChildren().set(getChildren().size() - 1, rHist);
			}
		});
		buttons.add(histogramButton);

		Button graphButton = new Button("Graph View");
		graphButton.setOnAction(new EventHandler<ActionEvent>() {
			public void handle(ActionEvent e) {
				getChildren().set(getChildren().size() - 1, rGraph);
			}
		});
		buttons.add(graphButton);
		
		AnimationTimer timer = new AnimationTimer() {
		    private long last = 0;

		    @Override
		    public void handle(long now) {
		        if (now - last > 3000000000L) {
		            last = now;
		            if (entityListView.getScene() != null) {
		                update(world);
		            }
		        }
		    }
		};
		timer.start();

		return buttons;
	}
	
	public GraphPane(World world){
		this.creatures = FXCollections.observableArrayList(world.getCreatures());
		
		HBox row = new HBox();
		row.getChildren().addAll(addButtons(world));
		getChildren().addAll(row, rHist);

    }
}



