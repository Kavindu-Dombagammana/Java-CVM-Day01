package controller;

import javafx.event.ActionEvent;
import javafx.scene.control.TextField;
import model.Customer;

import java.util.ArrayList;

public class customerController {
    public TextField txtId;
    public TextField txtUsername;
    public TextField txtAddress;
    public TextField txtSalary;
    public TextField txtEmail;
    public TextField txtPostalCode;

    ArrayList<Customer> customerArrayList = new ArrayList<Customer>();
    public void btnAddCustomerOnAction(ActionEvent actionEvent) {
        int id = Integer.parseInt(txtId.getText());
        String username = txtUsername.getText();
        String address = txtAddress.getText();
        double salary = Double.parseDouble(txtSalary.getText());
        String email = txtEmail.getText();
        String postalCode = txtPostalCode.getText();
        Customer customer= new Customer(id,username,address,salary,email,postalCode);
        customerArrayList.add(customer);
    }
}
