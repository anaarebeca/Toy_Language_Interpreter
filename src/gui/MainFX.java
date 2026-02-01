package gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.statements.IStmt;
import examples.ExamplePrograms;

import java.util.ArrayList;
import java.util.List;

public class MainFX extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        List<IStmt> examplePrograms = new ArrayList<>();
        examplePrograms.add(ExamplePrograms.createExample1());
        examplePrograms.add(ExamplePrograms.createExample2());
        examplePrograms.add(ExamplePrograms.createExample3());
        examplePrograms.add(ExamplePrograms.createExample4());
        examplePrograms.add(ExamplePrograms.createHeapExample1());
        examplePrograms.add(ExamplePrograms.createHeapExample2());
        examplePrograms.add(ExamplePrograms.createHeapExample3());
        examplePrograms.add(ExamplePrograms.createWhileExample());
        examplePrograms.add(ExamplePrograms.createForkAssignmentExample());
        examplePrograms.add(ExamplePrograms.createWrongExample());
        examplePrograms.add(ExamplePrograms.createSwitchExample());
        examplePrograms.add(ExamplePrograms.createSemaphoreExample());

        ProgramExecutorService service = new ProgramExecutorService(examplePrograms);

        FXMLLoader loader = new FXMLLoader(getClass().getResource("prg_pick.fxml"));
        Parent root = loader.load();

        ProgramChooserController controller = loader.getController();
        controller.setService(service);

        Scene scene = new Scene(root, 600, 400);

        scene.getStylesheets().add(getClass().getResource("dark-theme.css").toExternalForm());

        primaryStage.setTitle("Program Selector");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}