package org.yunus;

import org.yunus.Spacecraft;
import org.hipparchus.geometry.euclidean.threed.Vector3D;
import org.hipparchus.ode.nonstiff.ClassicalRungeKuttaIntegrator; // This is standard RK4
import org.hipparchus.ode.ODEStateAndDerivative;

public class Propagator {

    private final OrbitSystem ode;
    private final ClassicalRungeKuttaIntegrator integrator;

    /**
     * Create a new Propagator.
     * @param stepSize The fixed time step for the RK4 solver (e.g., 10.0 seconds)
     */
    public Propagator(double stepSize) {
        this.ode = new OrbitSystem();
        // Hipparchus provides pre-built integrators.
        // ClassicalRungeKuttaIntegrator is the industry standard 4th order fixed-step integrator.
        this.integrator = new ClassicalRungeKuttaIntegrator(stepSize);
    }

    /**
     * Advance the spacecraft by a specific duration.
     * @param sat The spacecraft to move (will be updated in place)
     * @param duration How many seconds to move forward
     */
    public void step(Spacecraft sat, double duration) {

        // 1. EXTRACT STATE: Spacecraft Object -> double[] Array
        // We have to "flatten" the object so the math library can read it.
        double[] y0 = new double[6];
        Vector3D pos = sat.getPosition();
        Vector3D vel = sat.getVelocity();

        y0[0] = pos.getX();
        y0[1] = pos.getY();
        y0[2] = pos.getZ();
        y0[3] = vel.getX();
        y0[4] = vel.getY();
        y0[5] = vel.getZ();

        // 2. INTEGRATE: Run the Math Engine
        // We start at time 0 and integrate to time 'duration'.
        // The library handles the complex RK4 math here.
        ODEStateAndDerivative finalState = integrator.integrate(ode, new ODEStateAndDerivative(0, y0, y0), duration);

        // 3. UPDATE STATE: double[] Array -> Spacecraft Object
        // Retrieve the calculated numbers
        double[] y1 = finalState.getPrimaryState();

        // Rebuild the vectors
        Vector3D newPos = new Vector3D(y1[0], y1[1], y1[2]);
        Vector3D newVel = new Vector3D(y1[3], y1[4], y1[5]);

        // Save them back into the object
        sat.setPosition(newPos);
        sat.setVelocity(newVel);
    }
}