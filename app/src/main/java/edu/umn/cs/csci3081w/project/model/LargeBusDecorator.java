package edu.umn.cs.csci3081w.project.model;

import java.io.PrintStream;

public class LargeBusDecorator extends VehicleDecorator {
  private Vehicle lb;

  /**
   * Creates an LargeBusDecorator instance.
   * 
   * @param lb the Vehicle object being decorated.
   */
  public LargeBusDecorator(Vehicle lb) {
    super(lb);
    this.lb = lb;
  }

  /**
   * Gets the color of the LargeBus being decorated.
   * 
   * @return the color value of the LargeBus in a 
   *     4 item array in RBGA format.
   */
  @Override
  public int[] getColor() {
    return new int[]{239, 130, 238, 255};
  }

  /**
   * Gets the current CO2 emission of the LargeBus being decorated.
   * 
   * @return the current CO2 emission of the LargeBus being decorated.
   */
  @Override
  public int getCurrentCO2Emission() {
    return lb.getCurrentCO2Emission();
  }

  /**
   * Provides information about the LargeBus being decorated.
   */
  @Override
  public void report(PrintStream stream) {
    lb.report(stream);
  }

  /**
   * Gets the position of the LargeBus being decorated.
   * 
   * @return the position of the LargeBus being decorated.
   */
  @Override
  public Position getPosition() {
    return lb.getPosition();
  }
}