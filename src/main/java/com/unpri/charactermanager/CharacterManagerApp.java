
package com.unpri.charactermanager;

import java.io.IOException;

import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.view.CharacterController;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CharacterManagerApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        // 1. Membuat Model dalam keadaan kosong
        CharacterManager manager = new CharacterManager();

        // 2. Memuat FXML
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource(
                "/com/unpri/charactermanager/view/CharacterView.fxml"
            )
        );

        Parent root = loader.load();

        // 3. Menghubungkan Controller dengan Model
        CharacterController controller = loader.getController();

        controller.setManager(manager);

        // 4. Menampilkan aplikasi
        stage.setTitle("Character Manager v0.7");

        stage.setScene(
            new Scene(root)
        );

        stage.setMinWidth(640);
        stage.setMinHeight(400);

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
