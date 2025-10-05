package com.gudang.controller;

import com.gudang.model.Customer;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class TambahCustomerController {

    @FXML
    private TextField txtId;
    @FXML
    private TextField txtNama;
    @FXML
    private TextField txtEmail;
    @FXML
    private TextField txtTelepon;

    private ObservableList<Customer> customerList;
    private boolean editMode = false;
    private Customer selectedCustomer;

    public void setCustomerList(ObservableList<Customer> customerList) {
        this.customerList = customerList;
    }

    public void setEditMode(boolean editMode) {
        this.editMode = editMode;
    }

    public void setSelectedCustomer(Customer customer) {
        this.selectedCustomer = customer;
        if (customer != null) {
            txtId.setText(customer.getId());
            txtNama.setText(customer.getNama());
            txtEmail.setText(customer.getEmail());
            txtTelepon.setText(customer.getTelepon());
            txtId.setDisable(true); // ID tidak bisa diubah saat edit
        }
    }

    @FXML
    public void SaveButton(ActionEvent event) {
        String id = txtId.getText().trim();
        String nama = txtNama.getText().trim();
        String email = txtEmail.getText().trim();
        String telepon = txtTelepon.getText().trim();

        // 1️⃣ Validasi field wajib
        if (id.isEmpty() || nama.isEmpty() || email.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Field Id, Nama, dan Email wajib diisi!");
            return;
        }

        // 2️⃣ Validasi format email
        if (!email.contains("@")) {
            showAlert(Alert.AlertType.ERROR, "Email tidak valid!");
            return;
        }

        if (editMode) {
            // Mode Edit → update data
            selectedCustomer.setNama(nama);
            selectedCustomer.setEmail(email);
            selectedCustomer.setTelepon(telepon);
            showAlert(Alert.AlertType.INFORMATION, "Data customer berhasil diperbarui!");
        } else {
            // Mode Tambah → cek ID unik
            boolean idExists = customerList.stream()
                    .anyMatch(c -> c.getId().equalsIgnoreCase(id));
            if (idExists) {
                showAlert(Alert.AlertType.ERROR, "ID customer sudah ada!");
                return;
            }

            Customer newCustomer = new Customer(id, nama, email, telepon);
            customerList.add(newCustomer);
            showAlert(Alert.AlertType.INFORMATION, "Customer berhasil ditambahkan!");
        }

        // Tutup form setelah simpan/update
        Stage stage = (Stage) txtId.getScene().getWindow();
        stage.close();
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setTitle("Informasi");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
