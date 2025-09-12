package controller.itemManagement;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import model.Customer;
import model.Item;

import java.net.URL;
import java.util.ResourceBundle;



public class ItemManagementFormController implements Initializable {

    @FXML
    private TableColumn<?, ?> col_description;

    @FXML
    private TableColumn<?, ?> col_itemCode;

    @FXML
    private TableColumn<?, ?> col_packSize;

    @FXML
    private TableColumn<?, ?> col_qtyOnHand;

    @FXML
    private TableColumn<?, ?> col_unitPrice;

    @FXML
    private TableView<Item> tblView;

    @FXML
    private TextField txt_description;

    @FXML
    private TextField txt_packSize;

    @FXML
    private TextField txt_qtyOnHand;

    @FXML
    private TextField txt_unitPrice;

    private ItemManagementService itemManagementService;

    private Item selectedItem;

    @FXML
    void btn_onAction_add(ActionEvent event) {

    }

    @FXML
    void btn_onAction_clear(ActionEvent event) {

    }

    @FXML
    void btn_onAction_delete(ActionEvent event) {
        itemManagementService.deleteSelectedItem(selectedItem.getItemCode());
        loadTable();
        clearInputValues();
    }

    private void clearInputValues() {
        txt_description.setText(null);
        txt_packSize.setText(null);
        txt_qtyOnHand.setText(null);
        txt_unitPrice.setText(null);
    }

    @FXML
    void btn_onAction_update(ActionEvent event) {

    }

    @FXML
    void tbl_onClick_selectDetails(MouseEvent event) {
        selectedItem=tblView.getSelectionModel().getSelectedItem();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        itemManagementService=new ItemManagementController();
        loadTable();
    }

    private void loadTable() {
        col_description.setCellValueFactory(new PropertyValueFactory<>("description"));
        col_itemCode.setCellValueFactory(new PropertyValueFactory<>("itemCode"));
        col_packSize.setCellValueFactory(new PropertyValueFactory<>("packSize"));
        col_unitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        col_qtyOnHand.setCellValueFactory(new PropertyValueFactory<>("qtyOnHand"));
        tblView.setItems(itemManagementService.selectAllItems());
    }
}

