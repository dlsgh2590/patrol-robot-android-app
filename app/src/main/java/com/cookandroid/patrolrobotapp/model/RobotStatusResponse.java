package com.cookandroid.patrolrobotapp.model;

public class RobotStatusResponse {
    private int battery;
    private double distance;
    private String patrolTime;

    public int getBattery() { return battery; }
    public double getDistance() { return distance; }
    public String getPatrolTime() { return patrolTime; }
}
