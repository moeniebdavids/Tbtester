package com.tbtester.recorder;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * EventRecorder - Records user interactions and generates test scripts
 */
public class EventRecorder {
    private static final Logger logger = LogManager.getLogger(EventRecorder.class);
    
    private List<RecordedAction> recordedActions;
    private String recordingName;
    private long recordingStartTime;
    private long recordingEndTime;
    private boolean isRecording;

    public EventRecorder() {
        this.recordedActions = new ArrayList<>();
        this.isRecording = false;
    }

    /**
     * Start recording
     */
    public void startRecording(String recordingName) {
        this.recordingName = recordingName;
        this.recordingStartTime = System.currentTimeMillis();
        this.recordedActions.clear();
        this.isRecording = true;
        logger.info("Recording started: " + recordingName);
    }

    /**
     * Stop recording
     */
    public void stopRecording() {
        this.recordingEndTime = System.currentTimeMillis();
        this.isRecording = false;
        logger.info("Recording stopped. Total actions recorded: " + recordedActions.size());
    }

    /**
     * Record an action
     */
    public void recordAction(String actionType, String elementLocator, String actionValue) {
        if (!isRecording) {
            logger.warn("Recording is not active");
            return;
        }

        RecordedAction action = new RecordedAction(actionType, elementLocator, actionValue, recordedActions.size() + 1);
        recordedActions.add(action);
        logger.info("Action recorded: " + action.toString());
    }

    /**
     * Record click action
     */
    public void recordClick(String elementLocator) {
        recordAction("click", elementLocator, "");
    }

    /**
     * Record type action
     */
    public void recordType(String elementLocator, String text) {
        recordAction("type", elementLocator, text);
    }

    /**
     * Record select action
     */
    public void recordSelect(String elementLocator, String value) {
        recordAction("select", elementLocator, value);
    }

    /**
     * Record navigate action
     */
    public void recordNavigate(String url) {
        recordAction("navigate", "", url);
    }

    /**
     * Record wait action
     */
    public void recordWait(int milliseconds) {
        recordAction("wait", "", String.valueOf(milliseconds));
    }

    /**
     * Record assertion
     */
    public void recordAssertion(String elementLocator, String expectedValue) {
        recordAction("assert", elementLocator, expectedValue);
    }

    /**
     * Get all recorded actions
     */
    public List<RecordedAction> getRecordedActions() {
        return new ArrayList<>(recordedActions);
    }

    /**
     * Get recording duration
     */
    public long getRecordingDuration() {
        return recordingEndTime - recordingStartTime;
    }

    /**
     * Generate Java TestNG script
     */
    public String generateJavaTestScript(String packageName, String className) {
        StringBuilder script = new StringBuilder();
        
        script.append("package ").append(packageName).append(";\n\n");
        script.append("import org.testng.annotations.Test;\n");
        script.append("import com.tbtester.keywords.KeywordLibrary;\n");
        script.append("import com.tbtester.driver.DriverManager;\n");
        script.append("import org.openqa.selenium.WebDriver;\n\n");
        
        script.append("/**\n");
        script.append(" * ").append(className).append(" - Auto-generated test from recording\n");
        script.append(" * Recording: ").append(recordingName).append("\n");
        script.append(" * Generated: ").append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date())).append("\n");
        script.append(" */\n");
        script.append("public class ").append(className).append(" {\n");
        script.append("    private WebDriver driver;\n");
        script.append("    private KeywordLibrary keywords;\n\n");
        
        script.append("    @Test\n");
        script.append("    public void test").append(className).append("() {\n");
        script.append("        driver = DriverManager.initializeChrome();\n");
        script.append("        keywords = new KeywordLibrary(driver);\n");
        script.append("        \n");
        
        for (RecordedAction action : recordedActions) {
            script.append("        ").append(action.toJavaTestLine()).append("\n");
        }
        
        script.append("        \n");
        script.append("        DriverManager.closeDriver();\n");
        script.append("    }\n");
        script.append("}\n");
        
        return script.toString();
    }

    /**
     * Generate keyword-driven script
     */
    public String generateKeywordScript() {
        StringBuilder script = new StringBuilder();
        
        script.append("# Recording: ").append(recordingName).append("\n");
        script.append("# Generated: ").append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date())).append("\n");
        script.append("# Total Actions: ").append(recordedActions.size()).append("\n\n");
        
        for (RecordedAction action : recordedActions) {
            script.append(action.toKeywordLine()).append("\n");
        }
        
        return script.toString();
    }

    /**
     * Save script to file
     */
    public boolean saveScriptToFile(String filePath, String scriptType) {
        try {
            String script;
            if (scriptType.equalsIgnoreCase("java")) {
                script = generateJavaTestScript("com.tbtester.tests", "GeneratedTest");
            } else if (scriptType.equalsIgnoreCase("keyword")) {
                script = generateKeywordScript();
            } else {
                logger.error("Unknown script type: " + scriptType);
                return false;
            }
            
            Files.write(Paths.get(filePath), script.getBytes());
            logger.info("Script saved to: " + filePath);
            return true;
        } catch (Exception e) {
            logger.error("Error saving script to file", e);
            return false;
        }
    }

    /**
     * Print recording summary
     */
    public void printRecordingSummary() {
        System.out.println("\n========== RECORDING SUMMARY ==========");
        System.out.println("Recording Name: " + recordingName);
        System.out.println("Total Actions: " + recordedActions.size());
        System.out.println("Duration: " + getRecordingDuration() + "ms");
        System.out.println("\nActions by Type:");
        
        Map<String, Integer> actionCounts = new HashMap<>();
        for (RecordedAction action : recordedActions) {
            String type = action.getActionType();
            actionCounts.put(type, actionCounts.getOrDefault(type, 0) + 1);
        }
        
        actionCounts.forEach((type, count) -> 
            System.out.println("  " + type + ": " + count)
        );
        
        System.out.println("\nRecorded Actions:");
        for (RecordedAction action : recordedActions) {
            System.out.println("  " + action.toString());
        }
        System.out.println("======================================\n");
    }

    /**
     * Clear recording
     */
    public void clearRecording() {
        recordedActions.clear();
        logger.info("Recording cleared");
    }

    /**
     * Check if recording is active
     */
    public boolean isRecording() {
        return isRecording;
    }

    /**
     * Get action count
     */
    public int getActionCount() {
        return recordedActions.size();
    }

    /**
     * Get recording name
     */
    public String getRecordingName() {
        return recordingName;
    }
}
