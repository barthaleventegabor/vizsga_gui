package com.example;

import java.io.IOException;
import java.util.List;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class MainController {

    private final Storage storage = new Storage();
    private final ObservableList<Koltseg> koltsegek = FXCollections.observableArrayList();

    @FXML
    private ChoiceBox<String> categoryBox;

    @FXML
    private TableColumn<Koltseg, String> categoryCol;

    @FXML
    private TableColumn<Koltseg, String> dateCol;

    @FXML
    private DatePicker datePicker;

    @FXML
    private TableColumn<Koltseg, Integer> idCol;

    @FXML
    private TableColumn<Koltseg, String> nameCol;

    @FXML
    private TextField nameField;

    @FXML
    private TextArea noteArea;

    @FXML
    private TableColumn<Koltseg, String> noteCol;

    @FXML
    private TableColumn<Koltseg, Double> priceCol;

    @FXML
    private TextField priceField;

    @FXML
    private TableView<Koltseg> table;

    @FXML
    public void initialize() {
        categoryBox.setItems(FXCollections.observableArrayList(
            "Travel",
            "Ingredients",
            "Accommodation",
            "Equipment",
            "Other"
        ));

        idCol.setCellValueFactory(cellData -> new ReadOnlyObjectWrapper<>(cellData.getValue().getId()));
        nameCol.setCellValueFactory(cellData -> new ReadOnlyObjectWrapper<>(cellData.getValue().getChefname()));
        dateCol.setCellValueFactory(cellData -> new ReadOnlyObjectWrapper<>(cellData.getValue().getDatum().toString()));
        categoryCol.setCellValueFactory(cellData -> new ReadOnlyObjectWrapper<>(cellData.getValue().getKategoria()));
        priceCol.setCellValueFactory(cellData -> new ReadOnlyObjectWrapper<>(cellData.getValue().getOsszeg()));
        noteCol.setCellValueFactory(cellData -> new ReadOnlyObjectWrapper<>(cellData.getValue().getMegjegyzes()));

        table.setItems(koltsegek);
        loadData();
    }

    @FXML
    @SuppressWarnings("unused")
    void onClickAddButton(ActionEvent event) {
        if (nameField.getText().isBlank() || datePicker.getValue() == null || categoryBox.getValue() == null || priceField.getText().isBlank()) {
            showError("Minden kötelező mezőt tölts ki.");
            return;
        }

        double osszeg;
        try {
            osszeg = Double.parseDouble(priceField.getText().trim());
        } catch (NumberFormatException e) {
            showError("Az összeg csak szám lehet.");
            return;
        }

        Koltseg ujKoltseg = new Koltseg(
            getNextId(),
            nameField.getText().trim(),
            datePicker.getValue(),
            categoryBox.getValue(),
            osszeg,
            noteArea.getText().trim()
        );

        koltsegek.add(ujKoltseg);

        try {
            storage.writeKoltsegek(List.copyOf(koltsegek));
            clearForm();
        } catch (IOException e) {
            koltsegek.remove(ujKoltseg);
            showError("A fájl mentése nem sikerült.");
        }

    }

    private void loadData() {
        try {
            koltsegek.setAll(storage.loadKoltsegek());
        } catch (IOException e) {
            showError("A költségek betöltése nem sikerült.");
        }
    }

    private int getNextId() {
        int maxId = 0;

        for (Koltseg koltseg : koltsegek) {
            if (koltseg.getId() > maxId) {
                maxId = koltseg.getId();
            }
        }

        return maxId + 1;
    }

    private void clearForm() {
        nameField.clear();
        datePicker.setValue(null);
        categoryBox.setValue(null);
        priceField.clear();
        noteArea.clear();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();

    }

}
