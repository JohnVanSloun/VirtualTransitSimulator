package edu.umn.cs.csci3081w.project.model;

import java.io.PrintStream;

public class ElectricTrainDecorator extends VehicleDecorator {
  private Vehicle et;

  /**
   * Creates an ElectricTrainDecorator instance.
   * 
   * @param et the Vehicle object being decorated.
   */
  public ElectricTrainDecorator(Vehicle et) {
    super(et);
    this.et = et;
  }

  /**
   * Gets the color of the ElectricTrain.
   * 
   * @return the color value of the ElectricTrain in a 
   *     4 item array in RBGA format.
   */
  @Override
  public int[] getColor() {
    return new int[] {60, 179, 113, 255};
  }

  /**
   * Gets the current CO2 emission of the ElectricTrain being decorated.
   * 
   * @return the current CO2 emission of the ElectricTrain being decorated.
   */
  @Override
  public int getCurrentCO2Emission() {
    return et.getCurrentCO2Emission();
  }

  /**
   * Provides information about the ElectricTrain being decorated.
   */
  @Override
  public void report(PrintStream stream) {
    et.report(stream);
  }

  /**
   * Gets the position of the ElectricTrain being decorated.
   * 
   * @return the position of the ElectricTrain being decorated.
   */
  @Override
  public Position getPosition() {
    return et.getPosition();
  }
}