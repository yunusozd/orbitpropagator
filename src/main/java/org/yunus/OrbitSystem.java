package org.yunus;

import org.yunus.Constants;
import org.hipparchus.ode.OrdinaryDifferentialEquation;

public class OrbitSystem implements OrdinaryDifferentialEquation {

    // The integrator asks: "How big is the state vector?"
    // We have 6 elements: Position (x,y,z) and Velocity (vx,vy,vz)
    @Override
    public int getDimension() {
        return 6;
    }

    /**
     * This is the heart of the physics engine.
     * It calculates the derivatives (rates of change) for the current state.
     * * @param t Current time (seconds)
     * @param y Current state array [x, y, z, vx, vy, vz]
     * @return  Derivatives array [vx, vy, vz, ax, ay, az]
     */
    @Override
    public double[] computeDerivatives(double t, double[] y) {

        // 1. UNPACK variables for readability
        // Position
        double rx = y[0];
        double ry = y[1];
        double rz = y[2];

        // Velocity
        double vx = y[3];
        double vy = y[4];
        double vz = y[5];

        // 2. CALCULATE PHYSICS (Two-Body Gravity)
        // r_norm = sqrt(x^2 + y^2 + z^2)
        double r2 = rx*rx + ry*ry + rz*rz;
        double r = Math.sqrt(r2);

        // Acceleration = -mu / r^3 * vector_r
        double mu = Constants.GM_EARTH;
        double a_factor = -mu / (r * r * r); // Pre-calculate -mu/r^3

        double ax = a_factor * rx;
        double ay = a_factor * ry;
        double az = a_factor * rz;

        // 3. PACK the results (Derivatives)
        // d(Position)/dt = Velocity
        // d(Velocity)/dt = Acceleration
        return new double[] {
                vx, vy, vz,  // The change in position is velocity
                ax, ay, az   // The change in velocity is acceleration
        };
    }
}