package controller.orderManagementController;

import db.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Order;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrderManagementController implements OrderManagementService{
    @Override
    public ObservableList<Order> selectAllOrders() {
        try {
            ObservableList<Order> returnList = FXCollections.observableArrayList();
            Connection connection = DBConnection.getInstance().getConnection();
            ResultSet resultSet = connection.prepareStatement("select * from orders").executeQuery();
            while (resultSet.next()){
                returnList.add(new Order(
                        resultSet.getString("OrderID"),
                        resultSet.getString("CustID"),
                        resultSet.getDate("OrderDate").toLocalDate()
                ));
            }
            return returnList;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteSelectedOrder(String orderID) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            connection.prepareStatement("delete from orders where orderID='"+orderID+"'").execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateSelectedOrder(Order order) {

    }

    @Override
    public void addOrder(Order order) {

    }

    @Override
    public ObservableList<String> selectAllCustomerIDs() {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            ResultSet resultSet = connection.prepareStatement("select custID from customer").executeQuery();
            ObservableList<String> returnList = FXCollections.observableArrayList();
            while (resultSet.next()){
                returnList.add(resultSet.getString("custID"));
            }
            return returnList;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
