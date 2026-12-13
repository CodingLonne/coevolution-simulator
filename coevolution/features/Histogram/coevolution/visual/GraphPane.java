package coevolution.visual;
import coevolution.life.Creature;
import javafx.animation.AnimationTimer;
import javafx.scene.layout.HBox;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.control.Button;
import javafx.scene.shape.Rectangle;
import javafx.event.EventHandler;
import javafx.beans.Observable;

import java.util.ArrayList;
import java.util.Collection;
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
	private VBox chartBox = new VBox();
	
	private Map<String, XYChart.Series<String, Number>> histograms = new HashMap<String, XYChart.Series<String, Number>>();
		
	public void update(World world) {
		original(world);
		updateCharts(world.getCreatures());
	}
		
	private void updateCharts(List<Creature> creatures) {
		if (creatures.isEmpty()) { // Mass extinction event: Remove all data
			for (XYChart.Series<String, Number> series : histograms.values()) {
				series.getData().clear();
			}
			return;
		}
			
		for (String key : creatures.get(0).getStatistics().keySet()) {
			String label = key;
			if(label.equals("ID")) { //Skip uninteresting ID label
				continue;
			}
				
			List<Object> values = new ArrayList<Object>();
			for (Creature c : creatures) {
				values.add(toValue(c.getStatistics().get(label)));
			}
			
			// Create new histograms if necessary
			if (!histograms.containsKey(label)) {
				addChart(label);
			}
				
			//Update existing entries
			if(values.get(0) instanceof Boolean) { //Special case for hunting gene
				histograms.get(label).getData().setAll(booleanData(values));
			}
			else {
				histograms.get(label).getData().setAll(numberData(values));
			}
		}
	}
		
	private void addChart(String label) {
		CategoryAxis xAxis = new CategoryAxis();
		xAxis.setAnimated(false);
		xAxis.setLabel(label);
		NumberAxis yAxis = new NumberAxis();
		yAxis.setLabel("Nr of creatures");
			
		BarChart<String, Number> chart = new BarChart<String, Number>(xAxis, yAxis);
		chart.setAnimated(false);
		chart.setLegendVisible(false);
		chart.setCategoryGap(1);
		chart.setBarGap(0);
			
		XYChart.Series<String, Number> series = new XYChart.Series<String, Number>();
		chart.getData().add(series);
		histograms.put(label, series);
		chartBox.getChildren().add(chart);
	}
		
		private List<XYChart.Data<String, Number>> booleanData(List<Object> values) {
			int trueCount = 0;
			// Count amount of times variable is set to true for boolean genes.
			for (Object value : values) {
				if (Boolean.TRUE.equals(value)) {
					trueCount++;
				}
			}
			List<XYChart.Data<String, Number>> data = new ArrayList<XYChart.Data<String, Number>>();
			// False count is maximal trueCount - trueCount
			data.add(new XYChart.Data<String, Number>("false", values.size() - trueCount));
			data.add(new XYChart.Data<String, Number>("true", trueCount));
			return data;
		}
		
		private List<XYChart.Data<String, Number>> numberData(List<Object> values){
			double min = ((Number) values.get(0)).doubleValue();
			double max = min;
			//Find minimum and maximum values for even distribution
			for (Object value : values) {
				double v = ((Number) value).doubleValue();
				min = Math.min(min, v);
				max = Math.max(max, v);
			}
			
			int bins;
			if ((max - min) < 0.1) {
				// Difference small enough everything fits into the same bin
				bins = 1;
			}
			else {
				//Fit everything into 10 bins
				bins = 10;
			}
			// calculate how far apart the bins must be spaced
			double width = (max - min) / bins;
			
			int[] counts = new int[bins];
			
			for (Object value : values) {
				double v = ((Number) value).doubleValue();
				int bin;
				if (bins == 1) {
					bin = 0;
				}
				// Distribute data over 10 bins
				else { bin = (int) ((v - min) / width);
				}
				counts[Math.min(bin,  bins-1)]++;
			}
			
			List<XYChart.Data<String, Number>> data = new ArrayList<XYChart.Data<String, Number>>();
			for (int i = 0; i < bins; i++) {
				// calculate label boundaries
				double from = min + i*width;
				double to;
				if (bins == 1) {
					to = max;
				}
				else {
					to = from + width;		
				}
				String range = String.format("%.2f-%.2f", from, to);
				data.add(new XYChart.Data<String, Number>(range, counts[i]));
			}
			return data;
		}
		
		private Object toValue(Object stat) {
			if (stat instanceof ObservableValue) {
				return ((ObservableValue<?>) stat).getValue();
			}
			return stat;
		}
		
		private List<Button> addButtons(World world){
			List<Button> buttons = original(world);
			
			Button histogramsButton = new Button("Histograms");
			chartBox.setPrefWidth(450);
			chartBox.setPrefHeight(900);
			histogramsButton.setOnAction(new EventHandler<ActionEvent>() {
				public void handle(ActionEvent e) {
					updateCharts(world.getCreatures());
					getChildren().set(getChildren().size()-1, chartBox);
				}
			});
			buttons.add(histogramsButton);
			
			return buttons;
		}
}



