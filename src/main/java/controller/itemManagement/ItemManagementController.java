package controller.itemManagement;

import db.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Customer;
import model.Item;

import java.sql.Connection;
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

    }

    @Override
    public void addItem(Item item) {

    }
}
