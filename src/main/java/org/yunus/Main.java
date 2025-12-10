package org.yunus;
import org.orekit.gnss.antenna.SatelliteAntenna;
import org.hipparchus.geometry.euclidean.threed.Vector3D;
import org.hipparchus.ode.nonstiff.ClassicalRungeKuttaIntegrator;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        Vector3D position = new Vector3D(7000000, 0, 0);
        double distance = position.getNorm();

        System.out.printf("Sun Direction: %f\n", distance);
    }
}
