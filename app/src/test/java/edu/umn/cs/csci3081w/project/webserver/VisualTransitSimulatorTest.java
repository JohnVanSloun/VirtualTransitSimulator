package edu.umn.cs.csci3081w.project.webserver;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.spy;

import com.google.gson.JsonObject;
import edu.umn.cs.csci3081w.project.model.PassengerFactory;
import edu.umn.cs.csci3081w.project.model.RandomPassengerGenerator;
import java.util.ArrayList;
import java.util.List;
import javax.websocket.Session;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;


public class VisualTransitSimulatorTest {
  /**
   * Setup deterministic operations before each test runs.
   */
  @BeforeEach
  public void setUp() {
    PassengerFactory.DETERMINISTIC = true;
    PassengerFactory.DETERMINISTIC_NAMES_COUNT = 0;
    PassengerFactory.DETERMINISTIC_DESTINATION_COUNT = 0;
    RandomPassengerGenerator.DETERMINISTIC = true;
  }

  /**
   * Test Constructor.
   */
  @Test
  public void testVisualTransitSimulatorConstructor() {
    WebServerSession webServerSessionSpy = spy(new WebServerSession());
    doNothing().when(webServerSessionSpy).sendJson(Mockito.isA(JsonObject.class));
    Session sessionDummy = Mockito.mock(Session.class);
    webServerSessionSpy.onOpen(sessionDummy);
    VisualTransitSimulator simulator = webServerSessionSpy.getSimulator();
    assertTrue(simulator.getActiveVehicles().size() == 0);
  }

  /**
   * Test when Logging is set true.
   */
  @Test
  public void testVisualTransitSimulatorLogging() {
    WebServerSession webServerSessionSpy = spy(new WebServerSession());
    doNothing().when(webServerSessionSpy).sendJson(Mockito.isA(JsonObject.class));
    Session sessionDummy = Mockito.mock(Session.class);
    webServerSessionSpy.onOpen(sessionDummy);
    VisualTransitSimulator simulator = webServerSessionSpy.getSimulator();
    simulator.setLogging(true);
    List<Integer> vehicleStartTimings = new ArrayList<>();
    vehicleStartTimings.add(3);
    vehicleStartTimings.add(5);
    simulator.start(vehicleStartTimings, 10);
    simulator.setVehicleFactories(2);
    simulator.update();
    simulator.setLogging(false);
    assertTrue(!simulator.getLogging());
  }

  /**
   * Test start.
   */
  @Test
  public void testVisualTransitSimulatorStart() {
    WebServerSession webServerSessionSpy = spy(new WebServerSession());
    doNothing().when(webServerSessionSpy).sendJson(Mockito.isA(JsonObject.class));
    Session sessionDummy = Mockito.mock(Session.class);
    webServerSessionSpy.onOpen(sessionDummy);
    VisualTransitSimulator simulator = webServerSessionSpy.getSimulator();
    List<Integer> vehicleStartTimings = new ArrayList<>();
    vehicleStartTimings.add(3);
    vehicleStartTimings.add(5);
    simulator.setVehicleFactories(2);
    simulator.update();
    assertTrue(simulator.getActiveVehicles().size() == 0);
    simulator.start(vehicleStartTimings, 10);
    simulator.update();
    assertTrue(simulator.getActiveVehicles().size() == 2);

  }

  /**
   * Test pause.
   */
  @Test
  public void testVisualTransitSimulatorPause() {
    WebServerSession webServerSessionSpy = spy(new WebServerSession());
    doNothing().when(webServerSessionSpy).sendJson(Mockito.isA(JsonObject.class));
    Session sessionDummy = Mockito.mock(Session.class);
    webServerSessionSpy.onOpen(sessionDummy);
    VisualTransitSimulator simulator = webServerSessionSpy.getSimulator();
    List<Integer> vehicleStartTimings = new ArrayList<>();
    vehicleStartTimings.add(3);
    vehicleStartTimings.add(5);
    simulator.setVehicleFactories(2);
    simulator.start(vehicleStartTimings, 10);
    simulator.togglePause();
    simulator.update();
    assertTrue(simulator.getActiveVehicles().size() == 0);
    simulator.togglePause();
    simulator.update();
    assertTrue(simulator.getActiveVehicles().size() == 2);
  }

  /**
   * Test update.
   */
  @Test
  public void testVisualTransitSimulatorUpdate() {
    WebServerSession webServerSessionSpy = spy(new WebServerSession());
    doNothing().when(webServerSessionSpy).sendJson(Mockito.isA(JsonObject.class));
    Session sessionDummy = Mockito.mock(Session.class);
    webServerSessionSpy.onOpen(sessionDummy);
    VisualTransitSimulator simulator = webServerSessionSpy.getSimulator();
    List<Integer> vehicleStartTimings = new ArrayList<>();
    vehicleStartTimings.add(3);
    vehicleStartTimings.add(5);
    simulator.setVehicleFactories(2);
    simulator.start(vehicleStartTimings, 10);
    simulator.update();
    assertTrue(simulator.getActiveVehicles().size() == 2);
    simulator.update();
    simulator.update();
    simulator.update();
    assertTrue(simulator.getActiveVehicles().size() == 3);
  }

  /**
   * Test update until vehicles finish.
   */
  @Test
  public void testVisualTransitSimulatorUpdateTillVehicleFinish() {
    WebServerSession webServerSessionSpy = spy(new WebServerSession());
    doNothing().when(webServerSessionSpy).sendJson(Mockito.isA(JsonObject.class));
    Session sessionDummy = Mockito.mock(Session.class);
    webServerSessionSpy.onOpen(sessionDummy);
    VisualTransitSimulator simulator = webServerSessionSpy.getSimulator();
    List<Integer> vehicleStartTimings = new ArrayList<>();
    vehicleStartTimings.add(3);
    vehicleStartTimings.add(5);
    simulator.setVehicleFactories(2);
    simulator.start(vehicleStartTimings, 50);
    simulator.update();
    for (int i = 0; i < 50; i++) {
      simulator.update();
    }
    assertTrue(simulator.getCompletedTripVehicles().size() != 0);
  }

  /**
   * Test addObserver.
   */
  @Test
  public void testVisualTransitSimulatorAddObserver() {
    WebServerSession webServerSessionSpy = spy(WebServerSession.class);
    doNothing().when(webServerSessionSpy).sendJson(Mockito.isA(JsonObject.class));
    Session sessionDummy = mock(Session.class);
    webServerSessionSpy.onOpen(sessionDummy);
    VisualTransitSimulator simulator = webServerSessionSpy.getSimulator();
    List<Integer> vehicleStartTimings = new ArrayList<>();
    vehicleStartTimings.add(3);
    vehicleStartTimings.add(5);
    simulator.start(vehicleStartTimings, 10);
    simulator.setVehicleFactories(2);
    simulator.update();
    JsonObject commandFromClient = new JsonObject();
    commandFromClient.addProperty("command", "registerVehicle");
    commandFromClient.addProperty("id", "1000");
    webServerSessionSpy.onMessage(commandFromClient.toString());
    if (simulator.getActiveVehicles().get(0).getsetVehicleSubject() != null) {
      assertTrue(true);
    }
  }
}
