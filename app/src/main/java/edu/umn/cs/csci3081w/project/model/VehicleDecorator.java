package edu.umn.cs.csci3081w.project.model;

public abstract class VehicleDecorator extends Vehicle {
  private Vehicle vehicle;

  /**
   * Creates a VehicleDecorator instance.
   * 
   * @param v the vehicle being decorated.
   */
  public VehicleDecorator(Vehicle v) {
    super(v.getId(), v.getLine(), v.getCapacity(), v.getSpeed(), v.getPassengerLoader(),
        v.getPassengerUnloader());
    this.vehicle = v;
  }

  /**
   * Gets the color of the vehicle.
   * 
   * @return the color value of the vehicle in a 
   *     4 item array in RBGA format.
   */
  public int[] getColor() {
    return vehicle.getColor();
  }
}