package controller.customerManagementController;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import model.Customer;

import java.net.URL;
import java.util.ResourceBundle;


public class CustomerManagementFormController implements Initializable {

    @FXML
    private ComboBox<String> cmb_title;

    @FXML
    private TableView<Customer> tblView;

    @FXML
    private TableColumn<?, ?> col_address;

    @FXML
    private TableColumn<?, ?> col_city;

    @FXML
    private TableColumn<?, ?> col_dob;

    @FXML
    private TableColumn<?, ?> col_id;

    @FXML
    private TableColumn<?, ?> col_name;

    @FXML
    private TableColumn<?, ?> col_postalCode;

    @FXML
    private TableColumn<?, ?> col_province;

    @FXML
    private TableColumn<?, ?> col_salary;

    @FXML
    private TableColumn<?, ?> col_title;

    @FXML
    private DatePicker date_dob;

    @FXML
    private TextField txt_address;

    @FXML
    private TextField txt_city;

    @FXML
    private TextField txt_name;

    @FXML
    private TextField txt_postalCode;

    @FXML
    private TextField txt_province;

    @FXML
    private TextField txt_salary;

    private CustomerManagementService customerManagementService;

    private Customer selectedCustomer;

    @FXML
    void btn_onAction_addDetails(ActionEvent event) {
        customerManagementService.addCustomer(new Customer(
                null,
                cmb_title.getValue(),
                txt_name.getText(),
                txt_address.getText(),
                txt_city.getText(),
                txt_province.getText(),
                txt_postalCode.getText(),
                Double.parseDouble(txt_salary.getText()),
                date_dob.getValue()
        ));
        loadTable();
        clearInsertedData();
    }

    @FXML
    void btn_onAction_clear(ActionEvent event) {
        clearInsertedData();
    }

    private void clearInsertedData() {
        txt_address.setText(null);
        txt_city.setText(null);
        txt_name.setText(null);
        txt_province.setText(null);
        txt_salary.setText(null);
        txt_postalCode.setText(null);
        date_dob.setValue(null);
    }

    @FXML
    void btn_onAction_deleteDetails(ActionEvent event) {
        customerManagementService.deleteSelectedCustomer(selectedCustomer.getID());
        loadTable();
        clearInsertedData();
    }

    @FXML
    void btn_onAction_updateDetails(ActionEvent event) {
        customerManagementService.updateSelectedCustomer(new Customer(
                selectedCustomer.getID(),
                cmb_title.getValue(),
                txt_name.getText(),
                txt_address.getText(),
                txt_city.getText(),
                txt_province.getText(),
                txt_postalCode.getText(),
                Double.parseDouble(txt_salary.getText()),
                date_dob.getValue()
        ));
        loadTable();
        clearInsertedData();
    }

    @FXML
    void tbl_onClick_selectDetails(MouseEvent event) {
        selectedCustomer = tblView.getSelectionModel().getSelectedItem();
        txt_address.setText(selectedCustomer.getAddress());
        txt_city.setText(selectedCustomer.getCity());
        txt_name.setText(selectedCustomer.getName());
        txt_province.setText(selectedCustomer.getProvince());
        txt_salary.setText(selectedCustomer.getSalary().toString());
        txt_postalCode.setText(selectedCustomer.getPostalCode());
        date_dob.setValue(selectedCustomer.getDOB());
        cmb_title.setValue(selectedCustomer.getTitle());
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        customerManagementService = new CustomerManagementController();
        loadTable();
        cmb_title.setItems(FXCollections.observableArrayList("Mr","Ms","Miss"));
    }

    private void loadTable() {
        col_address.setCellValueFactory(new PropertyValueFactory<>("address"));
        col_city.setCellValueFactory(new PropertyValueFactory<>("city"));
        col_dob.setCellValueFactory(new PropertyValueFactory<>("DOB"));
        col_id.setCellValueFactory(new PropertyValueFactory<>("ID"));
        col_name.setCellValueFactory(new PropertyValueFactory<>("name"));
        col_postalCode.setCellValueFactory(new PropertyValueFactory<>("postalCode"));
        col_province.setCellValueFactory(new PropertyValueFactory<>("province"));
        col_salary.setCellValueFactory(new PropertyValueFactory<>("salary"));
        col_title.setCellValueFactory(new PropertyValueFactory<>("title"));
        tblView.setItems(customerManagementService.selectAllCustomers());
    }
}
