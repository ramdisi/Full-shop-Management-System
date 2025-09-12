package controller.itemManagement;

import db.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Customer;
import model.Item;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ItemManagementController implements ItemManagementService{
    @Override
    public ObservableList<Item> selectAllItems() {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            ResultSet resultSet = connection.prepareStatement("select * from item").executeQuery();
            ObservableList<Item> returnArrayList = FXCollections.observableArrayList();
            while(resultSet.next()){
                returnArrayList.add(new Item(
                        resultSet.getString("itemCode"),
                        resultSet.getString("description"),
                        resultSet.getString("packSize"),
                        resultSet.getInt("qtyOnHand"),
                        resultSet.getDouble("unitPrice")
                ));
            }
            return returnArrayList;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteSelectedItem(String itemCode) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            connection.prepareStatement("delete from item where itemCode='"+itemCode+"'").execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateSelectedItem(Item item) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("update item set description=?,packSize=?,unitPrice=?,QtyOnHand=? where itemCode=?");
            preparedStatement.setString(1,item.getDescription());
            preparedStatement.setString(2,item.getPackSize());
            preparedStatement.setDouble(3,item.getUnitPrice());
            preparedStatement.setInt(4,item.getQtyOnHand());
            preparedStatement.setString(5,item.getItemCode());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void addItem(Item item) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            ResultSet resultSet = connection.prepareStatement("select itemCode from item order by itemCode desc limit 1").executeQuery();
            resultSet.next();
            String lastItemCode = resultSet.getString("itemCode");
            String nextItemCode = String.format("P%03d",(Integer.parseInt(lastItemCode.substring(1))+1));
            PreparedStatement preparedStatement = connection.prepareStatement("insert into item (itemCode,description,packSize,unitPrice,QtyOnHand) values (?,?,?,?,?)");
            preparedStatement.setString(1,nextItemCode);
            preparedStatement.setString(2,item.getDescription());
            preparedStatement.setString(3,item.getPackSize());
            preparedStatement.setDouble(4,item.getUnitPrice());
            preparedStatement.setInt(5,item.getQtyOnHand());
            preparedStatement.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
