import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;



public class LogManager {

    private List<String> maintenanceEntries;
    private List<String> reportEntries;
    private List<String> claimEntries;

    public LogManager() {
        // Initialize your LogManager (assuming you have a LogManager class)
        maintenanceEntries = new ArrayList<>();
        reportEntries = new ArrayList<>();
        claimEntries = new ArrayList<>();

        // Add some sample entries for demonstration
        addMaintenanceEntry("Maintenance Entry 1");
        addMaintenanceEntry("Maintenance Entry 2");
        addReportEntry("Report Entry 1");
        addReportEntry("Report Entry 2");
        addClaimEntry("Claim Entry 1");
        addClaimEntry("Claim Entry 2");
    }

    public void start(Stage primaryStage) {
        primaryStage.setTitle("Maintenance and Repair Logs");

        VBox mainLayout = new VBox(10);
        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setPadding(new Insets(20));

        HBox maintenanceBox = createLogBox("Maintenance Log", getMaintenanceEntries());
        HBox repairBox = createLogBox("Repair Log", getReportEntries());

        mainLayout.getChildren().addAll(maintenanceBox, repairBox);

        Scene scene = new Scene(mainLayout, 600, 400);
        primaryStage.setScene(scene);

        primaryStage.show();
    }

    private HBox createLogBox(String logType, List<String> logEntries) {
        HBox logBox = new HBox(10);
        logBox.setAlignment(Pos.CENTER);

        VBox logVBox = new VBox(5);
        logVBox.setAlignment(Pos.CENTER_LEFT);

        Label logLabel = new Label(logType);
        TextArea logTextArea = new TextArea();
        logTextArea.setEditable(false);

        // Display log entries in the TextArea
        for (String entry : logEntries) {
            logTextArea.appendText(entry + "\n");
        }

        logVBox.getChildren().addAll(logLabel, logTextArea);
        logBox.getChildren().add(logVBox);

        return logBox;
    }

    public void addMaintenanceEntry(String maintenanceEntry) {
        maintenanceEntries.add(maintenanceEntry);
    }

    public void addReportEntry(String reportEntry) {
        reportEntries.add(reportEntry);
    }

    public void addClaimEntry(String claimEntry) {
        claimEntries.add(claimEntry);
    }

    public List<String> getMaintenanceEntries() {
        return maintenanceEntries;
    }

    public List<String> getReportEntries() {
        return reportEntries;
    }

    public List<String> getClaimEntries() {
        return claimEntries;
    }
}
