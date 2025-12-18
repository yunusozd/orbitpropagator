package org.yunus;

import org.yunus.Propagator;
import org.hipparchus.geometry.euclidean.threed.Vector3D;
import org.knowm.xchart.*; // The plotting library
import org.knowm.xchart.style.markers.SeriesMarkers;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // --- 1. INITIALIZATION ---
        System.out.println("Initializing Simulation...");

        // Define Initial State (Low Earth Orbit)
        // r = 7000 km, v = 7.546 km/s
        Vector3D initialPosition = new Vector3D(7000000.0, 0.0, 0.0);
        Vector3D initialVelocity = new Vector3D(0.0, 7546.0, 0.0);

        // Create our Object
        Spacecraft mySat = new Spacecraft("Sentinel-1", 2300.0, initialPosition, initialVelocity);

        // Create our Engine
        // We set the integrator step size to 10 seconds.
        // Smaller step = More precision, but slower.
        Propagator propagator = new Propagator(10.0);


        // --- 2. PREPARE PLOTTING ---
        List<Double> xData = new ArrayList<>();
        List<Double> yData = new ArrayList<>();


        // --- 3. SIMULATION LOOP ---
        double currentTime = 0.0;
        double endTime = 6000.0; // Run for 6000 seconds (approx 1 orbit)
        double stepSize = 60.0;  // How often we SAVE data (plotting step)

        System.out.println("Starting Propagation...");

        while (currentTime < endTime) {
            // A. Save the current state for the graph
            Vector3D pos = mySat.getPosition();
            xData.add(pos.getX());
            yData.add(pos.getY());

            // B. Move the satellite forward
            // The propagator handles the complex RK4 math internally
            propagator.step(mySat, stepSize);

            // C. Advance clock
            currentTime += stepSize;
        }

        System.out.println("Propagation Complete.");


        // --- 4. VISUALIZATION ---
        System.out.println("Building Chart...");

        // Create Chart
        XYChart chart = new XYChartBuilder()
                .width(800).height(600)
                .title("Orbit Visualization: " + mySat.getName())
                .xAxisTitle("X Position (m)")
                .yAxisTitle("Y Position (m)")
                .build();

        // Customize Chart
        chart.getStyler().setDefaultSeriesRenderStyle(XYSeries.XYSeriesRenderStyle.Scatter);
        chart.getStyler().setChartTitleVisible(true);
        chart.getStyler().setLegendVisible(true);
        chart.getStyler().setMarkerSize(5);

        // Add Data
        XYSeries series = chart.addSeries("Orbit Path", xData, yData);
        series.setMarker(SeriesMarkers.CIRCLE);

        // Show it
        new SwingWrapper(chart).displayChart();
    }
}
