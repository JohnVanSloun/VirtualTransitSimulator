package edu.umn.cs.csci3081w.project.model;

import java.io.PrintStream;

public class SmallBusDecorator extends VehicleDecorator {
  private Vehicle sb;

  /**
   * Creates an SmallBusDecorator instance.
   * 
   * @param sb the Vehicle object being decorated.
   */
  public SmallBusDecorator(Vehicle sb) {
    super(sb);
    this.sb = sb;
  }

  /**
   * Gets the color of the SmallBus being decorated.
   * 
   * @return the color value of the SmallBus in a 
   *     4 item array in RBGA format.
   */
  @Override
  public int[] getColor() {
    return new int[]{122, 0, 25, 255};
  }

  /**
   * Gets the current CO2 emission of the SmallBus being decorated.
   * 
   * @return the current CO2 emission of the SmallBus being decorated.
   */
  @Override
  public int getCurrentCO2Emission() {
    return sb.getCurrentCO2Emission();
  }

  /**
   * Provides information about the SmallBus being decorated.
   */
  @Override
  public void report(PrintStream stream) {
    sb.report(stream);
  }

  /**
   * Gets the position of the SmallBus being decorated.
   * 
   * @return the position of the SmallBus being decorated.
   */
  @Override
  public Position getPosition() {
    return sb.getPosition();
  }
}