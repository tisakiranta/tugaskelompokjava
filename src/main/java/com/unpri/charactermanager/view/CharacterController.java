package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.util.Locale;

public class CharacterController {

    // Komponen yang dihubungkan dengan FXML
    @FXML private Label countLabel;
    @FXML private TextField nameField;
    @FXML private ComboBox<CharacterType> typeCombo;
    @FXML private Spinner<Integer> levelSpinner;
    @FXML private Label messageLabel;
    @FXML private VBox cardsBox;
    @FXML private Label statusLabel;

    // Model diberikan oleh Application
    private CharacterManager manager;

    // Initialize
    @FXML
    private void initialize() {

        typeCombo.getItems().setAll(CharacterType.values());
        typeCombo.getSelectionModel().selectFirst();

        levelSpinner.setValueFactory(
            new SpinnerValueFactory.IntegerSpinnerValueFactory(
                1, 99, 1
            )
        );

        clearMessage();
    }

    // Menerima Model dari Application
    public void setManager(CharacterManager manager) {

        this.manager = manager;
        refreshList();
    }

    // Menyimpan karakter
    @FXML
    private void handleSave() {

        clearMessage();

        String name = nameField.getText().trim();

        // Validasi nama
        String problem = validateName(name);

        if (problem != null) {
            showError(problem, nameField);
            nameField.requestFocus();
            return;
        }

        // Validasi level
        int level;

        try {

            level = Integer.parseInt(
                levelSpinner.getEditor().getText().trim()
            );

        } catch (NumberFormatException e) {

            showError(
                "Level harus berupa angka",
                levelSpinner
            );

            return;
        }

        // Validasi role
        CharacterType role = typeCombo.getValue();

        if (role == null) {

            showError(
                "Role wajib dipilih",
                typeCombo
            );

            return;
        }

        // Menambahkan karakter melalui Model
        try {

            Character character =
                new Character(name, role, level);

            boolean added = manager.addCharacter(character);

            if (!added) {
                showError("Nama sudah dipakai", nameField);
                return;
            }

        } catch (IllegalArgumentException e) {

            // Pesan error dari Model ditampilkan apa adanya
            showError(e.getMessage(), levelSpinner);
            return;
        }

        // Jika berhasil
        nameField.clear();
        typeCombo.getSelectionModel().selectFirst();
        levelSpinner.getValueFactory().setValue(1);

        showSuccess("Tersimpan: " + name);

        nameField.requestFocus();

        refreshList();
    }

    // Validasi nama
    private String validateName(String name) {

        if (name.isEmpty()) {
            return "Nama wajib diisi";
        }

        if (name.length() < 3 || name.length() > 20) {
            return "Nama harus 3-20 karakter";
        }

        if (!name.matches("[A-Za-z ]+")) {
            return "Nama hanya huruf dan spasi";
        }

        if (manager.isNameTaken(name)) {
            return "Nama sudah dipakai";
        }

        return null;
    }

    // Membuat ulang daftar kartu
    private void refreshList() {

        cardsBox.getChildren().clear();

        for (Character c : manager.getAllCharacters()) {

            cardsBox.getChildren().add(createCard(c));
        }

        int total = manager.getTotalCharacters();

        countLabel.setText(total + " karakter");

        String average = String.format(
            Locale.US,
            "%.2f",
            manager.getAverageLevel()
        );

        statusLabel.setText(
            "Total: " + total
            + " karakter | Rata-rata level: "
            + average
            + " | Siap"
        );
    }

    // Membuat kartu karakter
    private Label createCard(Character c) {

        String info =
            c.getName()
            + " | " + c.getType()
            + " | Lv." + c.getLevel()
            + " | HP: " + c.getHitPoints()
            + " | ATK: " + c.getAttackPower();

        Label card = new Label(info);

        card.setMaxWidth(Double.MAX_VALUE);

        card.setStyle(
            "-fx-background-color: #252B40;"
            + "-fx-background-radius: 8;"
            + "-fx-padding: 15;"
            + "-fx-text-fill: white;"
            + "-fx-font-size: 14px;"
        );

        return card;
    }

    // Menampilkan pesan error
    private void showError(String text, Control source) {

        messageLabel.setText(text);

        messageLabel.setStyle(
            "-fx-text-fill: #E76F83;"
        );

        source.setStyle(
            "-fx-border-color: #E76F83;"
            + "-fx-border-width: 2;"
        );
    }

    // Menampilkan pesan sukses
    private void showSuccess(String text) {

        messageLabel.setText(text);

        messageLabel.setStyle(
            "-fx-text-fill: #66D9A1;"
        );
    }

    // Membersihkan pesan
    private void clearMessage() {

        messageLabel.setText(" ");
        messageLabel.setStyle("");

        nameField.setStyle("");
        typeCombo.setStyle("");
        levelSpinner.setStyle("");
    }

    // Mini-challenge: Reset
    @FXML
    private void handleReset() {

        nameField.clear();

        typeCombo.getSelectionModel().clearSelection();

        levelSpinner.getValueFactory().setValue(1);

        clearMessage();

        nameField.requestFocus();
    }
}
