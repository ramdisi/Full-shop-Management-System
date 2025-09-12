package controller.orderManagementController;

import javafx.collections.ObservableList;
import model.Order;
import model.OrderedItem;

public interface OrderManagementService {
    ObservableList<Order> selectAllOrders();
    void deleteSelectedOrder(String orderID);
    void updateSelectedOrder(Order order);
    void addOrder(Order order);
    ObservableList<String> selectAllCustomerIDs();
    ObservableList<String> selectAllItemCodes();
    ObservableList<OrderedItem> selectAllSelectedOrderItems(String orderID);
    void deleteSelectedOrderedItem(OrderedItem orderedItem);
    void updateSelectedOrderedItem(OrderedItem orderedItem);
    void addSelectedOrderedItem(OrderedItem orderedItem);
}
