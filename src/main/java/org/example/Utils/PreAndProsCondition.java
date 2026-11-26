
package org.example.Utils;

import io.cucumber.java.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PreAndProsCondition {

    private static final Logger LOGGER = LoggerFactory.getLogger(PreAndProsCondition.class);
    public static String screenShot = Parameters.RutaEvidencia;

    @Before()
    public void beforeScenario(Scenario scenario) {
        LOGGER.info("_____________________________________________________");
        LOGGER.info("Running:" + scenario.getName());
        LOGGER.info("create folder for screenshot");

        screenShot = Parameters.RutaEvidencia + ScreenShot.getCurrentDateTime() + "_" + scenario.getName();
        Parameters.RutaEvidenciaActual = screenShot;
        ScreenShot.createFolder(screenShot);
    }

    @After()
    public void afterScenario(Scenario scenario) {
        LOGGER.info("finishing:" + scenario.getName());
        screenShot = Parameters.RutaEvidencia;
    }

    @BeforeStep
    public void beforeStep(Scenario scenario) {
        LOGGER.info("Running step:" + scenario.getName());
    }
}
