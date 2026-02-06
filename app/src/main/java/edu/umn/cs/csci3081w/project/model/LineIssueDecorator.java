package edu.umn.cs.csci3081w.project.model;

import java.io.PrintStream;

public class LineIssueDecorator extends VehicleDecorator {
  private Vehicle vehicle;

  public LineIssueDecorator(Vehicle v) {
    super(v);
    this.vehicle = v;
  }

  @Override
  public int[] getColor() {
    int[] color = vehicle.getColor();
    color[3] = 155;
    return color;
  }

  @Override
  public int getCurrentCO2Emission() {
    return vehicle.getCurrentCO2Emission();
  }

  @Override
  public void report(PrintStream stream) {
    vehicle.report(stream);
  }

  @Override
  public Position getPosition() {
    return vehicle.getPosition();
  }
}