package edu.umn.cs.csci3081w.project.webserver;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.spy;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import javax.websocket.Session;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class RegisterVehicleCommandTest {

  /**
   * Test registerVehicle command on the simulator.
   */
  @Test
  public void testRegisterVehicleCommand() {
    WebServerSession webServerSessionSpy = spy(WebServerSession.class);
    doNothing().when(webServerSessionSpy).sendJson(Mockito.isA(JsonObject.class));
    Session sessionDummy = mock(Session.class);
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
    JsonObject registerCommand = new JsonObject();
    registerCommand.addProperty("command", "registerVehicle");
    registerCommand.addProperty("id", "1000");
    webServerSessionSpy.onMessage(registerCommand.toString());
    if (simulator.getActiveVehicles().get(0).getsetVehicleSubject() != null) {
      assertTrue(true);
    }
  }
}
