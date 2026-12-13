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


public class GraphPane extends VBox{
	
	private ListView<Creature> entityListView;
	
	private ObservableList<Creature> creatures;
	
	// Class that stores data for creatures
	public class CreatureCellFactory implements Callback<ListView<Creature>, ListCell<Creature>> {

		private String getStats(Creature creature) {
			HashMap<String, Observable> map = creature.getStatistics();
			StringBuilder line = new StringBuilder("ID: " + valueOf(map.get("ID")));
			for (Map.Entry<String, Observable> entry : map.entrySet()) {
				if (!entry.getKey().equals("ID")) {
					Object value = valueOf(entry.getValue());
					String text;
					if (value instanceof Double) {
					    text = String.format("%.2f", value); // Make sure doubles don't flood ListView
					} else {
					    text = String.valueOf(value); // Hunting Gene can be a Boolean
					}
					line.append(", ").append(entry.getKey()).append(": ").append(text);
				}
			}
			return line.toString();
		}

		@Override
		public ListCell<Creature> call(ListView<Creature> param) {
			return new ListCell<Creature>() {
				@Override
				protected void updateItem(Creature creature, boolean empty) {
					super.updateItem(creature, empty);
					if (empty || creature == null) {
						setText(null);
					} else {
						setText(getStats(creature));
					}
				}
			};
		}
	}
	
	public void update(World world) {
		original(world);
		// re-run updateItem on the visible cells so changed values show
	    entityListView.refresh();
	}
	
	private List<Button> addButtons(World world){
		List<Button> buttons = original(world);
		Button toEntityListButton = new Button("Entity List");
		buttons.add(toEntityListButton);
		
		entityListView = new ListView<Creature>(creatures);
		entityListView.setCellFactory(new CreatureCellFactory());
		entityListView.setPrefSize(450, 900);
		EventHandler<ActionEvent> toEntityList = new EventHandler<ActionEvent>() {
			public void handle(ActionEvent e) {
				getChildren().set(getChildren().size()-1, entityListView);
			}
		};
		toEntityListButton.setOnAction(toEntityList);
		return buttons;
	}
}



