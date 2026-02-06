package edu.umn.cs.csci3081w.project.webserver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import edu.umn.cs.csci3081w.project.model.PassengerFactory;
import edu.umn.cs.csci3081w.project.model.RandomPassengerGenerator;
import javax.websocket.Session;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;


public class GetRoutesCommandTest {

  /**
   * Setup operations before each test runs.
   */
  @BeforeEach
  public void setUp() {
    PassengerFactory.DETERMINISTIC = true;
    PassengerFactory.DETERMINISTIC_NAMES_COUNT = 0;
    PassengerFactory.DETERMINISTIC_DESTINATION_COUNT = 0;
    RandomPassengerGenerator.DETERMINISTIC = true;
  }

  /**
   * Test getRoutes command on the simulator.
   */
  @Test
  public void testGetRoutesCommand() {
    WebServerSession webServerSessionSpy = spy(WebServerSession.class);
    doNothing().when(webServerSessionSpy).sendJson(Mockito.isA(JsonObject.class));
    Session sessionDummy = mock(Session.class);
    webServerSessionSpy.onOpen(sessionDummy);
    JsonObject commandFromClient = new JsonObject();
    commandFromClient.addProperty("command", "getRoutes");
    webServerSessionSpy.onMessage(commandFromClient.toString());
    ArgumentCaptor<JsonObject> messageCaptor = ArgumentCaptor.forClass(JsonObject.class);
    verify(webServerSessionSpy).sendJson(messageCaptor.capture());
    JsonObject commandToClient = messageCaptor.getValue();
    JsonArray routes = commandToClient.getAsJsonArray("routes");
    JsonObject firstRoute = routes.get(0).getAsJsonObject();
    assertEquals("10", firstRoute.get("id").getAsString());
    assertEquals("100",
        firstRoute.getAsJsonArray("stops").get(0).getAsJsonObject()
            .get("id").getAsString());
    assertEquals("0",
        firstRoute.getAsJsonArray("stops").get(0).getAsJsonObject()
            .get("numPeople").getAsString());
    assertEquals("-93.243774",
        firstRoute.getAsJsonArray("stops").get(0).getAsJsonObject()
            .get("position").getAsJsonObject().get("longitude").getAsString());
    assertEquals("44.972392",
        firstRoute.getAsJsonArray("stops").get(0).getAsJsonObject()
            .get("position").getAsJsonObject().get("latitude").getAsString());
  }
}
