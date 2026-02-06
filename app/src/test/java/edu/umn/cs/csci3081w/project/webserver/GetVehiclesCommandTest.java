package edu.umn.cs.csci3081w.project.webserver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import javax.websocket.Session;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

public class GetVehiclesCommandTest {

  /**
   * Test getVehicles command on the simulator.
   */
  @Test
  public void testGetVehiclesCommand() {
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
    JsonObject updateCommand = new JsonObject();
    //Update Sim
    updateCommand.addProperty("command", "update");
    webServerSessionSpy.onMessage(updateCommand.toString());
    webServerSessionSpy.onMessage(updateCommand.toString());
    JsonObject commandFromClient = new JsonObject();
    commandFromClient.addProperty("command", "getVehicles");
    webServerSessionSpy.onMessage(commandFromClient.toString());
    ArgumentCaptor<JsonObject> messageCaptor = ArgumentCaptor.forClass(JsonObject.class);
    verify(webServerSessionSpy).sendJson(messageCaptor.capture());
    JsonObject commandToClient = messageCaptor.getValue();
    JsonArray vehicles = commandToClient.getAsJsonArray("vehicles");
    assertEquals(2, vehicles.size());
    assertEquals(1000, vehicles.get(0).getAsJsonObject().get("id").getAsInt());
    assertEquals(20, vehicles.get(0).getAsJsonObject().get("capacity").getAsInt());
    assertEquals("SMALL_BUS_VEHICLE", vehicles.get(0).getAsJsonObject().get("type").getAsString());
    assertEquals(3000, vehicles.get(1).getAsJsonObject().get("id").getAsInt());
    assertEquals(120, vehicles.get(1).getAsJsonObject().get("capacity").getAsInt());
    assertEquals("ELECTRIC_TRAIN_VEHICLE", vehicles.get(1).getAsJsonObject().get("type")
        .getAsString());
  }

  /**
   * Test getVehicles command on the simulator after then numTimeSteps iteration.
   */
  @Test
  public void testGetVehiclesCommandTenNumTimeSteps() {
    WebServerSession webServerSessionSpy = spy(new WebServerSession());
    doNothing().when(webServerSessionSpy).sendJson(Mockito.isA(JsonObject.class));
    Session sessionDummy = Mockito.mock(Session.class);
    webServerSessionSpy.onOpen(sessionDummy);
    //Start Sim
    JsonObject getStartCommand = new JsonObject();
    getStartCommand.addProperty("command", "start");
    getStartCommand.addProperty("numTimeSteps", "20");
    JsonArray vehicleStartTimings = new JsonArray();
    vehicleStartTimings.add(3);
    vehicleStartTimings.add(5);
    getStartCommand.add("timeBetweenVehicles", vehicleStartTimings);
    webServerSessionSpy.onMessage(getStartCommand.toString());
    JsonObject updateCommand = new JsonObject();
    //Update Sim
    updateCommand.addProperty("command", "update");
    for (int i = 0; i < 10; i++) {
      webServerSessionSpy.onMessage(updateCommand.toString());
    }
    JsonObject commandFromClient = new JsonObject();
    commandFromClient.addProperty("command", "getVehicles");
    webServerSessionSpy.onMessage(commandFromClient.toString());
    ArgumentCaptor<JsonObject> messageCaptor = ArgumentCaptor.forClass(JsonObject.class);
    verify(webServerSessionSpy).sendJson(messageCaptor.capture());
    JsonObject commandToClient = messageCaptor.getValue();
    JsonArray vehicles = commandToClient.getAsJsonArray("vehicles");
    assertEquals(5, vehicles.size());
    assertEquals(1000, vehicles.get(0).getAsJsonObject().get("id").getAsInt());
    assertEquals(20, vehicles.get(0).getAsJsonObject().get("capacity").getAsInt());
    assertEquals("SMALL_BUS_VEHICLE", vehicles.get(0).getAsJsonObject().get("type").getAsString());
    assertEquals(1001, vehicles.get(1).getAsJsonObject().get("id").getAsInt());
    assertEquals(20, vehicles.get(1).getAsJsonObject().get("capacity").getAsInt());
    assertEquals("SMALL_BUS_VEHICLE", vehicles.get(1).getAsJsonObject().get("type").getAsString());
  }
}
