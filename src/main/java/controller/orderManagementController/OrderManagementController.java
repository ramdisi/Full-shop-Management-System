package controller.orderManagementController;

import db.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Order;
import model.OrderedItem;

import java.sql.*;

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
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("update orders set OrderDate=?,custID=? where orderID=?");
            preparedStatement.setDate(1,Date.valueOf(order.getDate()));
            preparedStatement.setString(2,order.getCustID());
            preparedStatement.setString(3,order.getOrderID());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void addOrder(Order order) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            ResultSet resultSet = connection.prepareStatement("select orderID from orders order by orderID desc limit 1").executeQuery();
            resultSet.next();
            String lastOrderID = resultSet.getString("orderID");
            String nextOrderID = String.format("D%03d",Integer.parseInt(lastOrderID.substring(1))+1);
            PreparedStatement preparedStatement = connection.prepareStatement("insert into orders (OrderID,OrderDate,CustID) values (?,?,?)");
            preparedStatement.setString(1,nextOrderID);
            preparedStatement.setDate(2, Date.valueOf(order.getDate()));
            preparedStatement.setString(3,order.getCustID());
            preparedStatement.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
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

    @Override
    public ObservableList<String> selectAllItemCodes() {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            ResultSet resultSet = connection.prepareStatement("select itemCode from item").executeQuery();
            ObservableList<String> returnList = FXCollections.observableArrayList();
            while (resultSet.next()){
                returnList.add(resultSet.getString("itemCode"));
            }
            return returnList;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ObservableList<OrderedItem> selectAllSelectedOrderItems(String orderID) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            ResultSet resultSet = connection.prepareStatement("select * from orderDetail where orderID='" + orderID + "'").executeQuery();
            ObservableList<OrderedItem> returnList = FXCollections.observableArrayList();
            while (resultSet.next()){
                returnList.add(new OrderedItem(
                        resultSet.getString("OrderID"),
                        resultSet.getString("itemCode"),
                        resultSet.getInt("OrderQTY"),
                        resultSet.getInt("Discount")
                ));
            }
            return returnList;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteSelectedOrderedItem(OrderedItem orderedItem) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            connection.prepareStatement("delete from orderDetail where OrderID='"+orderedItem.getOrderID()+"' and ItemCode='"+orderedItem.getItemCode()+"'").execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateSelectedOrderedItem(OrderedItem orderedItem) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("update orderDetail set OrderQTY=?,Discount=? where OrderID=? and ItemCode=?");
            preparedStatement.setInt(1,orderedItem.getQty());
            preparedStatement.setInt(2,orderedItem.getDiscount());
            preparedStatement.setString(3,orderedItem.getOrderID());
            preparedStatement.setString(4,orderedItem.getItemCode());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void addSelectedOrderedItem(OrderedItem orderedItem) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("insert into orderDetail (OrderID,ItemCode,OrderQTY,discount) values (?,?,?,?)");
            preparedStatement.setString(1,orderedItem.getOrderID());
            preparedStatement.setString(2,orderedItem.getItemCode());
            preparedStatement.setInt(3,orderedItem.getQty());
            preparedStatement.setInt(4,orderedItem.getDiscount());
            preparedStatement.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
