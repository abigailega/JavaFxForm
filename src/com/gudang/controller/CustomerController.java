package com.gudang.controller;

import com.gudang.model.Customer;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.io.IOException;

public class CustomerController {

    @FXML
    private TableView<Customer> tblCustomer;
    @FXML
    private TableColumn<Customer, String> colId;
    @FXML
    private TableColumn<Customer, String> colNama;
    @FXML
    private TableColumn<Customer, String> colEmail;
    @FXML
    private TableColumn<Customer, String> colTelepon;

    private ObservableList<Customer> customerList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colTelepon.setCellValueFactory(new PropertyValueFactory<>("telepon"));
        tblCustomer.setItems(customerList);
    }

    @FXML
    public void openTambahCustomer(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/CustomerInput.fxml"));
        Parent root = loader.load();

        // Ambil controller dari form input
        TambahCustomerController tambahController = loader.getController();
        tambahController.setCustomerList(customerList); // kirim referensi list customer

        // Buka window baru (modal)
        Stage stage = new Stage();
        stage.setTitle("Tambah Customer");
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setScene(new Scene(root));
        stage.showAndWait();
    }

    @FXML
    public void openEditCustomer(ActionEvent event) throws IOException {
        Customer selected = tblCustomer.getSelectionModel().getSelectedItem();
        if (selected == null) {
            // Jika belum pilih baris
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Peringatan");
            alert.setHeaderText(null);
            alert.setContentText("Silakan pilih data customer yang akan diedit!");
            alert.showAndWait();
            return;
        }

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/CustomerInput.fxml"));
        Parent root = loader.load();

        TambahCustomerController tambahController = loader.getController();
        tambahController.setCustomerList(customerList);
        tambahController.setEditMode(true); // ← aktifkan mode edit
        tambahController.setSelectedCustomer(selected); // ← kirim data customer yang dipilih

        Stage stage = new Stage();
        stage.setTitle("Edit Customer");
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setScene(new Scene(root));
        stage.showAndWait();

        tblCustomer.refresh(); // perbarui tampilan tabel
    }

    @FXML
    public void openHapusCustomer(ActionEvent event) {
        // 1️⃣ Pastikan ada baris yang dipilih
        Customer selected = tblCustomer.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Peringatan");
            alert.setHeaderText(null);
            alert.setContentText("Silakan pilih data customer yang akan dihapus!");
            alert.showAndWait();
            return;
        }

        // 2️⃣ Tampilkan konfirmasi sebelum menghapus
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Konfirmasi Hapus");
        confirm.setHeaderText(null);
        confirm.setContentText("Apakah Anda yakin ingin menghapus customer ini?");

        ButtonType yaButton = new ButtonType("Ya");
        ButtonType tidakButton = new ButtonType("Tidak");
        confirm.getButtonTypes().setAll(yaButton, tidakButton);

        confirm.showAndWait().ifPresent(response -> {
            if (response == yaButton) {
                // 3️⃣ Jika klik Ya → hapus data
                tblCustomer.getItems().remove(selected);

                Alert info = new Alert(Alert.AlertType.INFORMATION);
                info.setTitle("Informasi");
                info.setHeaderText(null);
                info.setContentText("Data customer berhasil dihapus!");
                info.showAndWait();
            } else {
                // 4️⃣ Jika klik Tidak → batal hapus
                Alert cancel = new Alert(Alert.AlertType.INFORMATION);
                cancel.setTitle("Informasi");
                cancel.setHeaderText(null);
                cancel.setContentText("Penghapusan dibatalkan.");
                cancel.showAndWait();
            }
        });
    }

}
