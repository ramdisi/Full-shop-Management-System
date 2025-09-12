package controller.orderManagementController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import model.Order;
import model.OrderedItem;

import java.net.URL;
import java.util.ResourceBundle;

public class OrderManagementFormController implements Initializable {

    @FXML
    private Button btn_addOrder;

    @FXML
    private Button btn_addOrderItem;

    @FXML
    private Button btn_clearOrderDetails;

    @FXML
    private Button btn_clearOrderItemDetails;

    @FXML
    private Button btn_deleteOrder;

    @FXML
    private Button btn_deleteOrderItem;

    @FXML
    private Button btn_updateOrder;

    @FXML
    private Button btn_updateOrderItem;

    @FXML
    private ComboBox<String> cmb_customer;

    @FXML
    private ComboBox<String> cmb_item;

    @FXML
    private TableColumn<?, ?> col_customerID;

    @FXML
    private TableColumn<?, ?> col_date;

    @FXML
    private TableColumn<?, ?> col_discount;

    @FXML
    private TableColumn<?, ?> col_itemCode;

    @FXML
    private TableColumn<?, ?> col_orderID;

    @FXML
    private TableColumn<?, ?> col_qty;

    @FXML
    private DatePicker date_date;

    @FXML
    private TableView<Order> tbl_order;

    @FXML
    private TableView<OrderedItem> tbl_selectedOrderDetails;

    @FXML
    private TextField txt_discount;

    @FXML
    private TextField txt_qty;

    @FXML
    private TextField txt_selectedOrderID;

    private Order selectedOrder;

    private OrderManagementService orderManagementService;

    private OrderedItem selectedOrderedItem;

    @FXML
    void tbl_onClick_selectOrderDetails(MouseEvent event) {
        selectedOrder = tbl_order.getSelectionModel().getSelectedItem();
        cmb_customer.setValue(selectedOrder.getCustID());
        date_date.setValue(selectedOrder.getDate());
        txt_selectedOrderID.setText(selectedOrder.getOrderID());
        loadOrderedItemTable();
    }

    private void loadOrderedItemTable() {
        col_discount.setCellValueFactory(new PropertyValueFactory<>("discount"));
        col_qty.setCellValueFactory(new PropertyValueFactory<>("Qty"));
        col_itemCode.setCellValueFactory(new PropertyValueFactory<>("itemCode"));
        tbl_selectedOrderDetails.setItems(orderManagementService.selectAllSelectedOrderItems(selectedOrder.getOrderID()));
    }

    @FXML
    void tbl_onClick_selectSelectedOrderItemDetails(MouseEvent event) {
        selectedOrderedItem=tbl_selectedOrderDetails.getSelectionModel().getSelectedItem();
        cmb_item.setValue(selectedOrderedItem.getItemCode());
        cmb_item.setDisable(true);
        txt_qty.setText(selectedOrderedItem.getQty().toString());
        txt_discount.setText(selectedOrderedItem.getDiscount().toString());
    }
    @FXML
    void btn_onAction_addOrder(ActionEvent event) {
        orderManagementService.addOrder(new Order(null,cmb_customer.getValue(),date_date.getValue()));
        clearOrderInputs();
        loadOrderTable();
    }

    @FXML
    void btn_onAction_addOrderItem(ActionEvent event) {
        orderManagementService.addSelectedOrderedItem(new OrderedItem(
                selectedOrder.getOrderID(),
                cmb_item.getValue(),
                Integer.parseInt(txt_qty.getText()),
                Integer.parseInt(txt_discount.getText())
        ));
        clearSelectedOrderItemInputs();
        loadOrderedItemTable();
    }

    @FXML
    void btn_onAction_clearOrderDetails(ActionEvent event) {
        clearOrderInputs();
    }

    @FXML
    void btn_onAction_clearOrderItemDetails(ActionEvent event) {
        clearSelectedOrderItemInputs();
    }

    @FXML
    void btn_onAction_deleteOrder(ActionEvent event) {
        orderManagementService.deleteSelectedOrder(selectedOrder.getOrderID());
        clearOrderInputs();
        loadOrderTable();
    }

    @FXML
    void btn_onAction_deleteOrderItem(ActionEvent event) {
        orderManagementService.deleteSelectedOrderedItem(selectedOrderedItem);
        clearSelectedOrderItemInputs();
        loadOrderedItemTable();
    }

    @FXML
    void btn_onAction_updateOrder(ActionEvent event) {
        orderManagementService.updateSelectedOrder(new Order(selectedOrder.getOrderID(),cmb_customer.getValue(),date_date.getValue()));
        clearOrderInputs();
        loadOrderTable();
    }

    @FXML
    void btn_onAction_updateOrderItem(ActionEvent event) {
        orderManagementService.updateSelectedOrderedItem(new OrderedItem(
                selectedOrderedItem.getOrderID(),
                selectedOrderedItem.getItemCode(),
                Integer.parseInt(txt_qty.getText()),
                Integer.parseInt(txt_discount.getText())
        ));
        clearSelectedOrderItemInputs();
        loadOrderedItemTable();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        orderManagementService=new OrderManagementController();
        loadOrderTable();
        cmb_customer.setItems(orderManagementService.selectAllCustomerIDs());
        cmb_item.setItems(orderManagementService.selectAllItemCodes());
    }

    private void loadOrderTable() {
        col_orderID.setCellValueFactory(new PropertyValueFactory<>("orderID"));
        col_date.setCellValueFactory(new PropertyValueFactory<>("date"));
        col_customerID.setCellValueFactory(new PropertyValueFactory<>("custID"));
        tbl_order.setItems(orderManagementService.selectAllOrders());
    }

    private void clearOrderInputs(){
        cmb_customer.setValue(null);
        date_date.setValue(null);
        tbl_selectedOrderDetails.setItems(null);
        clearSelectedOrderItemInputs();
    }

    private void clearSelectedOrderItemInputs() {
        txt_discount.setText(null);
        txt_qty.setText(null);
        cmb_item.setValue(null);
        cmb_item.setDisable(false);
    }
}
