package com.gudang.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import com.gudang.model.Barang;

import javafx.collections.*;

public class BarangController {
    @FXML
    private TextField txtNama, txtJumlah;
    @FXML
    private TableView<Barang> tblBarang;
    @FXML
    private TableColumn<Barang, String> colNama;
    @FXML
    private TableColumn<Barang, Integer> colJumlah;
    private ObservableList<Barang> data = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colNama.setCellValueFactory(cell -> cell.getValue().namaProperty());
        colJumlah.setCellValueFactory(cell -> cell.getValue().jumlahProperty().asObject());
        tblBarang.setItems(data);
    }

    @FXML
    public void tambahBarang() {
        if (!txtNama.getText().isEmpty() && !txtJumlah.getText().isEmpty()) {
            data.add(new Barang(txtNama.getText(), Integer.parseInt(txtJumlah.getText())));
            txtNama.clear();
            txtJumlah.clear();
        }
    }

    @FXML
    public void editBarang() {
        Barang selected = tblBarang.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setNama(txtNama.getText());
            selected.setJumlah(Integer.parseInt(txtJumlah.getText()));
            tblBarang.refresh();
        }
    }

    @FXML
    public void hapusBarang() {
        Barang selected = tblBarang.getSelectionModel().getSelectedItem();
        if (selected != null) {
            data.remove(selected);
        }
    }
}
