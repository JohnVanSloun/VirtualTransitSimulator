package edu.umn.cs.csci3081w.project.model;

import java.io.PrintStream;

public class DieselTrainDecorator extends VehicleDecorator {
  private Vehicle dt;

  /**
   * Creates an DieselTrainDecorator instance.
   * 
   * @param dt the Vehicle object being decorated.
   */
  public DieselTrainDecorator(Vehicle dt) {
    super(dt);
    this.dt = dt;
  }

  /**
   * Gets the color of the DieselTrain.
   *
   * @return the color value of the DieselTrain in a
   *     4 item array in RBGA format.
   */
  @Override
  public int[] getColor() {
    return new int[] {255, 204, 51, 255};
  }

  /**
   * Gets the current CO2 emission of the DieselTrain being decorated.
   * 
   * @return the current CO2 emission of the DieselTrain being decorated.
   */
  @Override
  public int getCurrentCO2Emission() {
    return dt.getCurrentCO2Emission();
  }

  /**
   * Provides information about the DieselTrain being decorated.
   */
  @Override
  public void report(PrintStream stream) {
    dt.report(stream);
  }

  /**
   * Gets the position of the DieselTrain being decorated.
   * 
   * @return the position of the DieselTrain being decorated.
   */
  @Override
  public Position getPosition() {
    return dt.getPosition();
  }
}