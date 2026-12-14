package coevolution.visual;
import coevolution.life.Creature;
import javafx.animation.AnimationTimer;
import javafx.scene.layout.HBox;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.control.Button;
import javafx.scene.shape.Rectangle;
import javafx.event.EventHandler;
import javafx.beans.Observable;
import java.util.ArrayList;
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
import javafx.scene.control.ScrollPane;


public class GraphPane extends VBox{
	private VBox graphBox = new VBox();
	
	private ScrollPane graphScroll = new ScrollPane(graphBox);
	
	private Map<String, XYChart.Series<Number, Number>> lines = new HashMap<String, XYChart.Series<Number, Number>>();
	
	private int updateCounter = 0;
		
	public void update(World world) {
		original(world);
		updateCounter++;
		updateGraphs(world.getCreatures());
	}
		
	private void updateGraphs(List<Creature> creatures) {
		if(!lines.containsKey("Population")) {
			LineChart<Number, Number> chart = addLineChart("Population size", false);
			addLine(chart, "Population", "Population");
		}
		addPoint("Population", creatures.size());
		
		if (creatures.isEmpty()) {
			return;
		}
			
		for (String key : creatures.get(0).getStatistics().keySet()) {
			String label = key;
			if(label.equals("ID")) { //Skip uninteresting ID label
				continue;
			}
			
			// Count the sum of values for the entire population, or the amount for which the boolean holds for boolean genes
			boolean isBoolean = toValue(creatures.get(0).getStatistics().get(label)) instanceof Boolean;
			double sum = 0;
			int trueCount = 0;
			for (Creature c : creatures) {
				Object value = toValue(c.getStatistics().get(label));
				if (Boolean.TRUE.equals(value)) {
					trueCount++;
				} else if (value instanceof Number) {
					sum += ((Number) value).doubleValue();
				}
			}
			
			// For boolean values, we track the population size for which the value holds and the population size for which the value doesn't hold
			// We add a new point on every update, and create the charts on the first call
			if (isBoolean) {
				if(!lines.containsKey(label + " true")) {
					LineChart<Number, Number> chart = addLineChart("Creatures (" + label + ")", true);
					addLine(chart, label + " true", "true");
					addLine(chart, label + " false", "false");
				}
				addPoint(label + " true", trueCount);
				addPoint(label + " false", creatures.size()-trueCount);
			} else {
				if(!lines.containsKey(label)) {
					LineChart<Number, Number> chart = addLineChart("Average " + label, false);
					addLine(chart, label, label);
				}
				addPoint(label, sum / creatures.size());
			}
		}
	}
	
	private LineChart<Number, Number> addLineChart(String yLabel, boolean showLegend){
		NumberAxis xAxis = new NumberAxis();
		xAxis.setLabel("Updates");
		xAxis.setForceZeroInRange(false);
		NumberAxis yAxis = new NumberAxis();
		yAxis.setLabel(yLabel);
		yAxis.setForceZeroInRange(false);
		
		LineChart<Number, Number> chart = new LineChart<Number, Number>(xAxis, yAxis);
		chart.setAnimated(false);
		chart.setCreateSymbols(false);
		chart.setLegendVisible(showLegend);
		chart.setPrefHeight(250);
		graphBox.getChildren().add(chart);
		return chart;
	}
	
	private void addLine(LineChart<Number, Number> chart, String key, String name) {
		XYChart.Series<Number, Number> series = new XYChart.Series<Number, Number>();
		series.setName(name);
		chart.getData().add(series);
		lines.put(key, series);
	}
	
	private void addPoint(String key, Number value) {
		lines.get(key).getData().add(new XYChart.Data<Number, Number>(updateCounter, value));
	}
		
	private Object toValue(Object stat) {
		if (stat instanceof ObservableValue) {
			return ((ObservableValue<?>) stat).getValue();
		}
		return stat;
	}
		
	private List<Button> addButtons(World world){
		List<Button> buttons = original(world);
		Button graphsButton = new Button("Graphs");
		graphScroll.setPrefSize(450, 900);
		graphScroll.setFitToWidth(true);
		graphsButton.setOnAction(new EventHandler<ActionEvent>() {
			public void handle(ActionEvent e) {
				updateCharts(world.getCreatures());
				getChildren().set(getChildren().size()-1, graphScroll);
			}
		});
		buttons.add(graphsButton);		
		return buttons;
	}
}



