package edu.umn.cs.csci3081w.project.webserver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.umn.cs.csci3081w.project.model.Counter;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;




public class ConfigManagerTest {
  private ConfigManager manager;
  private Counter counter;

  /**
   * Setup deterministic operations before each test runs.
   */
  @BeforeEach
  public void setUp() {
    manager = new ConfigManager();
    counter = new Counter();
  }

  /**
   * Test reading the config.txt file using ConfigManager.
   */
  @Test
  public void testreadConfig() throws UnsupportedEncodingException {
    try {
      manager.readConfig(counter, URLDecoder.decode(getClass().getClassLoader()
          .getResource("config.txt").getFile(), "UTF-8"));
    } catch (UnsupportedEncodingException uee) {
      uee.printStackTrace();
    }

    assertFalse(manager.getLines().isEmpty());
    assertFalse(manager.getStorageFacility() == null);
    assertEquals(10000, manager.getLines().getFirst().getId());
    assertEquals(10001, manager.getLines().get(1).getId());
    assertEquals("Campus Connector", manager.getLines().getFirst().getName());
    assertEquals("Express Train", manager.getLines().get(1).getName());
    assertEquals("BUS_LINE", manager.getLines().getFirst().getType());
    assertEquals("TRAIN_LINE", manager.getLines().get(1).getType());
    assertEquals(4, manager.getStorageFacility().getSmallBusesNum());
    assertEquals(2, manager.getStorageFacility().getLargeBusesNum());
    assertEquals(1, manager.getStorageFacility().getElectricTrainsNum());
    assertEquals(5, manager.getStorageFacility().getDieselTrainsNum());
  }

  /**
   * Test when config don't exist.
   */
  @Test
  public void testReadConfigWithNonExistentFile() {
    ConfigManager configManager = new ConfigManager();
    String nonExistentFileName = "nonexistentfile.txt";
    try {
      configManager.readConfig(new Counter(), nonExistentFileName);
    } catch (Exception e) {
      assertTrue(e instanceof IOException);
    }
  }
}