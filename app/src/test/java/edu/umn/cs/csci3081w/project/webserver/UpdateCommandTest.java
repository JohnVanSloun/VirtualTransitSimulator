package edu.umn.cs.csci3081w.project.webserver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.spy;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import javax.websocket.Session;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class UpdateCommandTest {

  /**
   * Test update command on the simulator.
   */
  @Test
  public void testUpdateCommand() {
    WebServerSession webServerSessionSpy = spy(new WebServerSession());
    doNothing().when(webServerSessionSpy).sendJson(Mockito.isA(JsonObject.class));
    Session sessionDummy = Mockito.mock(Session.class);
    webServerSessionSpy.onOpen(sessionDummy);
    VisualTransitSimulator simulator = webServerSessionSpy.getSimulator();
    //Start Sim
    JsonObject getStartCommand = new JsonObject();
    getStartCommand.addProperty("command", "start");
    getStartCommand.addProperty("numTimeSteps", "20");
    JsonArray vehicleStartTimings = new JsonArray();
    vehicleStartTimings.add(3);
    vehicleStartTimings.add(5);
    getStartCommand.add("timeBetweenVehicles", vehicleStartTimings);
    webServerSessionSpy.onMessage(getStartCommand.toString());
    //Update Sim
    JsonObject updateCommand = new JsonObject();
    updateCommand.addProperty("command", "update");
    webServerSessionSpy.onMessage(updateCommand.toString());
    assertEquals(simulator.getActiveVehicles().size(), 2);
  }
}
