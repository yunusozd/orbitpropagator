package org.yunus;

import org.hipparchus.geometry.euclidean.threed.Vector3D;

public class Spacecraft {

    // --- 1. FIELDS (Private State) ---
    private String name;
    private double mass;       // Kilograms
    private Vector3D position; // Meters (In ECI Frame)
    private Vector3D velocity; // Meters per second

    // --- 2. CONSTRUCTOR (Setup) ---
    public Spacecraft(String name, double mass, Vector3D position, Vector3D velocity) {
        this.name = name;
        this.mass = mass;
        this.position = position;
        this.velocity = velocity;
    }

    // --- 3. GETTERS (Read Access) ---
    public Vector3D getPosition() {
        return position;
    }

    public Vector3D getVelocity() {
        return velocity;
    }

    public double getMass() {
        return mass;
    }

    public String getName() {
        return name;
    }

    // --- 4. SETTERS (Write Access) ---
    // We allow the propagator to update the state
    public void setPosition(Vector3D position) {
        this.position = position;
    }

    public void setVelocity(Vector3D velocity) {
        this.velocity = velocity;
    }

    // Optional: Print method for debugging
    public String toString() {
        return String.format("Sat: %s | R: %.0f km", name, position.getNorm() / 1000.0);
    }
}
