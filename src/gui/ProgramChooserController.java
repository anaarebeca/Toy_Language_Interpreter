package gui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import model.statements.IStmt;

import java.util.List;

public class ProgramChooserController {

    @FXML
    private ListView<String> programsListView;

    @FXML
    private Button loadButton;

    @FXML
    private Button exitButton;

    private ProgramExecutorService service;

    @FXML
    private void initialize() {
        System.out.println("ProgramChooserController initialized!");

        exitButton.setOnAction(event -> {
            Stage stage = (Stage) exitButton.getScene().getWindow();
            stage.close();
        });

        loadButton.setOnAction(event -> handleLoadProgram());
    }

    public void setService(ProgramExecutorService service) {
        this.service = service;

        List<String> programStrings = service.getAvailableProgramsStrings();
        for (String programString : programStrings) {
            if (programString.length() > 100) {
                programString = programString.substring(0, 100) + "...";
            }
            programsListView.getItems().add(programString);
        }

        System.out.println("Added " + programStrings.size() + " programs to ListView");
    }

    private void handleLoadProgram() {
        int selectedIndex = programsListView.getSelectionModel().getSelectedIndex();

        if (selectedIndex == -1) {
            showError("Please select a program from the list!");
            return;
        }

        try {
            service.selectProgram(selectedIndex);
            System.out.println("Program " + selectedIndex + " selected!");

            openExecutorWindow();

        } catch (Exception e) {
            showError("Error selecting program: " + e.getMessage());
        }
    }

    private void openExecutorWindow() {
        try {
            // Get selected program name for window title
            String selectedProgram = programsListView.getSelectionModel().getSelectedItem();
            if (selectedProgram.length() > 50) {
                selectedProgram = selectedProgram.substring(0, 50) + "...";
            }

            // Load executor FXML
            FXMLLoader loader = new FXMLLoader(getClass().getResource("program_executor.fxml"));
            Parent root = loader.load();

            // Get controller and pass service
            ProgramExecutorController controller = loader.getController();
            controller.setService(service);

            // Create new stage
            Stage executorStage = new Stage();
            executorStage.setTitle("Program Executor - " + selectedProgram);
            Scene executorScene = new Scene(root, 1000, 700);

            // Apply dark theme to executor window
            executorScene.getStylesheets().add(getClass().getResource("dark-theme.css").toExternalForm());

            executorStage.setScene(executorScene);
            executorStage.show();

        } catch (Exception e) {
            System.out.println("DEBUG: Full error stack trace:");
            e.printStackTrace();
            showError("Error opening executor window: " + e.getMessage());
        }
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}