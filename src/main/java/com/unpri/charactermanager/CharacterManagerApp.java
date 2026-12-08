package com.unpri.charactermanager;

import java.io.IOException;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.view.CharacterController;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CharacterManagerApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        // 1. Membuat Model
        CharacterManager manager = new CharacterManager();

        // 2. Data karakter awal
        manager.addCharacter(
            new Character("Arjuna", CharacterType.WARRIOR, 5)
        );

        manager.addCharacter(
            new Character("Merlin", CharacterType.MAGE, 3)
        );

        manager.addCharacter(
            new Character("Athena", CharacterType.ARCHER, 4)
        );

        // 3. Memuat FXML
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource(
                "/com/unpri/charactermanager/view/CharacterView.fxml"
            )
        );

        Parent root = loader.load();

        // 4. Menghubungkan Controller dengan Model
        CharacterController controller = loader.getController();

        controller.setManager(manager);

        // 5. Menampilkan aplikasi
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
