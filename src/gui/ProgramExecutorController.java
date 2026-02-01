package gui;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.adt.Pair;
import model.values.IValue;
import model.values.StringValue;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ProgramExecutorController {

    @FXML private TextField prgStatesCountField;
    @FXML private TableView<HeapEntry> heapTableView;
    @FXML private TableColumn<HeapEntry, String> heapAddressColumn;
    @FXML private TableColumn<HeapEntry, String> heapValueColumn;
    @FXML private ListView<String> outputListView;
    @FXML private ListView<String> fileTableListView;
    @FXML private ListView<String> prgStateIdsListView;
    @FXML private TableView<SymTableEntry> symTableView;
    @FXML private TableColumn<SymTableEntry, String> symVarNameColumn;
    @FXML private TableColumn<SymTableEntry, String> symValueColumn;
    @FXML private ListView<String> exeStackListView;

    // NEW: Semaphore Table components
    @FXML private TableView<SemaphoreEntry> semaphoreTableView;
    @FXML private TableColumn<SemaphoreEntry, String> semaphoreIndexColumn;
    @FXML private TableColumn<SemaphoreEntry, String> semaphoreValueColumn;
    @FXML private TableColumn<SemaphoreEntry, String> semaphoreListColumn;

    @FXML private Button runOneStepButton;
    @FXML private Button runAllStepsButton;
    @FXML private Button backButton;

    private ProgramExecutorService service;
    private boolean isRunningAllSteps = false;

    public static class HeapEntry {
        private final SimpleStringProperty address;
        private final SimpleStringProperty value;

        public HeapEntry(String address, String value) {
            this.address = new SimpleStringProperty(address);
            this.value = new SimpleStringProperty(value);
        }

        public String getAddress() { return address.get(); }
        public String getValue() { return value.get(); }
    }

    // NEW: Semaphore Entry class
    public static class SemaphoreEntry {
        private final SimpleStringProperty index;
        private final SimpleStringProperty value;
        private final SimpleStringProperty list;

        public SemaphoreEntry(String index, String value, String list) {
            this.index = new SimpleStringProperty(index);
            this.value = new SimpleStringProperty(value);
            this.list = new SimpleStringProperty(list);
        }

        public String getIndex() { return index.get(); }
        public String getValue() { return value.get(); }
        public String getList() { return list.get(); }
    }

    public static class SymTableEntry {
        private final SimpleStringProperty variable;
        private final SimpleStringProperty value;

        public SymTableEntry(String variable, String value) {
            this.variable = new SimpleStringProperty(variable);
            this.value = new SimpleStringProperty(value);
        }

        public String getVariable() { return variable.get(); }
        public String getValue() { return value.get(); }
    }

    @FXML
    private void initialize() {
        System.out.println("ProgramExecutorController initialized!");

        // Set up TableView columns
        heapAddressColumn.setCellValueFactory(new PropertyValueFactory<>("address"));
        heapValueColumn.setCellValueFactory(new PropertyValueFactory<>("value"));

        symVarNameColumn.setCellValueFactory(new PropertyValueFactory<>("variable"));
        symValueColumn.setCellValueFactory(new PropertyValueFactory<>("value"));

        // NEW: Set up Semaphore Table columns
        semaphoreIndexColumn.setCellValueFactory(new PropertyValueFactory<>("index"));
        semaphoreValueColumn.setCellValueFactory(new PropertyValueFactory<>("value"));
        semaphoreListColumn.setCellValueFactory(new PropertyValueFactory<>("list"));

        // Set up button actions
        runOneStepButton.setOnAction(event -> handleRunOneStep());
        runAllStepsButton.setOnAction(event -> handleRunAllSteps());
        backButton.setOnAction(event -> handleBackToSelector());

        // Set up listener for program state selection
        prgStateIdsListView.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> updateSelectedProgramStateData()
        );
    }

    public void setService(ProgramExecutorService service) {
        this.service = service;
        System.out.println("Service set in executor controller");
        updateAllData();
    }

    private void updateAllData() {
        if (service == null) return;

        try {
            // 1. Number of program states
            int stateCount = service.getNumberOfProgramStates();
            if (stateCount == 0) {
                prgStatesCountField.setText("0 (Program completed)");
            } else {
                prgStatesCountField.setText(String.valueOf(stateCount));
            }

            // 2. Heap table
            updateHeapTable();

            // 3. Output
            updateOutputList();

            // 4. File table
            updateFileTableList();

            // 5. Program state IDs
            updateProgramStateIdsList();

            // 6. SymTable and ExeStack for selected program state
            updateSelectedProgramStateData();

            // NEW: 7. Semaphore Table
            updateSemaphoreTable();

        } catch (Exception e) {
            System.out.println("Error updating data: " + e.getMessage());
        }
    }

    private void updateHeapTable() {
        Map<Integer, IValue> heapContent = service.getHeapContent();
        ObservableList<HeapEntry> heapData = FXCollections.observableArrayList();

        for (Map.Entry<Integer, IValue> entry : heapContent.entrySet()) {
            heapData.add(new HeapEntry(
                    entry.getKey().toString(),
                    entry.getValue().toString()
            ));
        }

        heapTableView.setItems(heapData);
    }

    private void updateOutputList() {
        List<IValue> output = service.getOutput();
        ObservableList<String> outputData = FXCollections.observableArrayList();

        for (IValue value : output) {
            outputData.add(value.toString());
        }

        outputListView.setItems(outputData);
    }

    private void updateFileTableList() {
        List<StringValue> fileTable = service.getFileTable();
        ObservableList<String> fileTableData = FXCollections.observableArrayList();

        for (StringValue file : fileTable) {
            fileTableData.add(file.toString());
        }

        fileTableListView.setItems(fileTableData);
    }

    private void updateProgramStateIdsList() {
        List<Integer> stateIds = service.getProgramStateIDs();
        ObservableList<String> stateIdsData = FXCollections.observableArrayList();

        for (Integer id : stateIds) {
            stateIdsData.add("Thread " + id);
        }

        prgStateIdsListView.setItems(stateIdsData);

        if (!stateIdsData.isEmpty()) {
            prgStateIdsListView.getSelectionModel().selectFirst();
        }
    }

    private void updateSelectedProgramStateData() {
        String selected = prgStateIdsListView.getSelectionModel().getSelectedItem();
        if (selected == null || service == null) return;

        try {
            int threadId = Integer.parseInt(selected.replace("Thread ", ""));

            Map<String, IValue> symTable = service.getSymbolTableForProgramState(threadId);
            ObservableList<SymTableEntry> symTableData = FXCollections.observableArrayList();

            for (Map.Entry<String, IValue> entry : symTable.entrySet()) {
                symTableData.add(new SymTableEntry(
                        entry.getKey(),
                        entry.getValue().toString()
                ));
            }

            symTableView.setItems(symTableData);

            List<String> exeStack = service.getExecutionStackForProgramState(threadId);
            ObservableList<String> exeStackData = FXCollections.observableArrayList(exeStack);
            exeStackListView.setItems(exeStackData);

        } catch (Exception e) {
            System.out.println("Error updating selected program state: " + e.getMessage());
        }
    }

    // NEW: Update Semaphore Table
    private void updateSemaphoreTable() {
        Map<Integer, Pair<Integer, List<Integer>>> semaphoreContent = service.getSemaphoreContent();
        ObservableList<SemaphoreEntry> semaphoreData = FXCollections.observableArrayList();

        for (Map.Entry<Integer, Pair<Integer, List<Integer>>> entry : semaphoreContent.entrySet()) {
            int index = entry.getKey();
            int value = entry.getValue().getFirst();
            List<Integer> list = entry.getValue().getSecond();

            semaphoreData.add(new SemaphoreEntry(
                    String.valueOf(index),
                    String.valueOf(value),
                    list.toString()
            ));
        }

        semaphoreTableView.setItems(semaphoreData);
    }

    private void handleRunOneStep() {
        if (isRunningAllSteps) return;

        System.out.println("Run one step button clicked!");

        if (service == null) {
            showError("No program loaded!");
            return;
        }

        try {
            service.oneStep();
            updateAllData();
        } catch (Exception e) {
            showError("Error executing step: " + e.getMessage());
        }
    }

    private void handleRunAllSteps() {
        if (isRunningAllSteps) return;

        System.out.println("Run all steps button clicked!");

        if (service == null) {
            showError("No program loaded!");
            return;
        }

        runOneStepButton.setDisable(true);
        runAllStepsButton.setDisable(true);
        isRunningAllSteps = true;

        new Thread(() -> {
            try {
                int steps = 0;
                int maxSteps = 1000;

                while (service.getNumberOfProgramStates() > 0 && steps < maxSteps) {
                    service.oneStep();
                    steps++;

                    javafx.application.Platform.runLater(() -> {
                        updateAllData();
                    });

                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        break;
                    }
                }

                if (steps >= maxSteps) {
                    javafx.application.Platform.runLater(() -> {
                        showError("Stopped after " + maxSteps + " steps (safety limit). Program might have infinite loop.");
                    });
                }

                System.out.println("Run all steps completed in " + steps + " steps");

            } catch (Exception e) {
                javafx.application.Platform.runLater(() -> {
                    showError("Error during execution: " + e.getMessage());
                });
            } finally {
                javafx.application.Platform.runLater(() -> {
                    runOneStepButton.setDisable(false);
                    runAllStepsButton.setDisable(false);
                    isRunningAllSteps = false;
                    updateAllData();
                });
            }
        }).start();
    }

    private void handleBackToSelector() {
        if (isRunningAllSteps) {
            showError("Please wait for 'Run All Steps' to complete");
            return;
        }

        System.out.println("Back button clicked!");

        if (service != null && service.getNumberOfProgramStates() > 0) {
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setTitle("Program Still Running");
            confirm.setHeaderText("Program execution is not complete");
            confirm.setContentText("Are you sure you want to exit? Open files will be closed.");

            if (confirm.showAndWait().get() != ButtonType.OK) {
                return;
            }
        }

        if (service != null) {
            service.cleanup();
        }

        Stage stage = (Stage) backButton.getScene().getWindow();
        stage.close();

        System.out.println("Executor window closed cleanly");
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}