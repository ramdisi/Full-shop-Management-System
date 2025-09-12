package controller.orderManagementController;

import javafx.collections.ObservableList;
import model.Order;

public interface OrderManagementService {
    ObservableList<Order> selectAllOrders();
    void deleteSelectedOrder(String orderID);
    void updateSelectedOrder(Order order);
    void addOrder(Order order);
    ObservableList<String> selectAllCustomerIDs();

}
