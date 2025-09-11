package controller.customerManagement;

import db.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Customer;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerManagementController implements CustomerManagementService{

    @Override
    public ObservableList<Customer> selectAllCustomers() {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            ResultSet resultSet = connection.prepareStatement("select * from customer").executeQuery();
            ObservableList<Customer> returnList = FXCollections.observableArrayList();
            while(resultSet.next()){
                returnList.add(new Customer(
                        resultSet.getString("custID"),
                        resultSet.getString("custTitle"),
                        resultSet.getString("custName"),
                        resultSet.getString("custAddress"),
                        resultSet.getString("city"),
                        resultSet.getString("province"),
                        resultSet.getString("postalCode"),
                        resultSet.getDouble("salary"),
                        resultSet.getDate("DOB")
                ));
            }
            return returnList;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteSelectedCustomer(String cusID) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            connection.prepareStatement("delete from customer where custID='"+cusID+"'").execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void updateSelectedCustomer(Customer customer) {

    }

    @Override
    public void addCustomer(Customer customer) {

    }
}
