package edu.umn.cs.csci3081w.project.webserver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.spy;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import javax.websocket.Session;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class StartCommandTest {

  /**
   * Test start command on the simulator.
   */
  @Test
  public void testStartCommand() {
    WebServerSession webServerSessionSpy = spy(new WebServerSession());
    doNothing().when(webServerSessionSpy).sendJson(Mockito.isA(JsonObject.class));
    Session sessionDummy = Mockito.mock(Session.class);
    webServerSessionSpy.onOpen(sessionDummy);
    VisualTransitSimulator simulator = webServerSessionSpy.getSimulator();
    JsonObject getLineIssueCommand = new JsonObject();
    getLineIssueCommand.addProperty("command", "start");
    // Correctly set numTimeSteps as a property
    getLineIssueCommand.addProperty("numTimeSteps", "20");
    // Create vehicleStartTimings array
    JsonArray vehicleStartTimings = new JsonArray();
    vehicleStartTimings.add(3);
    vehicleStartTimings.add(5);
    getLineIssueCommand.add("timeBetweenVehicles", vehicleStartTimings);
    webServerSessionSpy.onMessage(getLineIssueCommand.toString());
    JsonObject updateCommand = new JsonObject();
    for (int i = 0; i < 5; i++) {
      updateCommand.addProperty("command", "update");
      webServerSessionSpy.onMessage(updateCommand.toString());
    }
    assertEquals(simulator.getActiveVehicles().size(), 3);
  }
}
