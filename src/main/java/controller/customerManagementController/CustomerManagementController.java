package controller.customerManagementController;

import db.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Customer;

import java.sql.*;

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
                        resultSet.getDate("DOB").toLocalDate()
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
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("update customer set  custTitle=?,custName=?,DOB=?,salary=?,custAddress=?,City=?,province=?,postalCode=? where custID=?");
            preparedStatement.setString(1,customer.getTitle());
            preparedStatement.setString(2,customer.getName());
            preparedStatement.setDate(3, Date.valueOf(customer.getDOB()));
            preparedStatement.setDouble(4,customer.getSalary());
            preparedStatement.setString(5,customer.getAddress());
            preparedStatement.setString(6,customer.getCity());
            preparedStatement.setString(7,customer.getProvince());
            preparedStatement.setString(8,customer.getPostalCode());
            preparedStatement.setString(9,customer.getID());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void addCustomer(Customer customer) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            ResultSet tempResultSet = connection.prepareStatement("select custID from customer order by custID desc limit 1").executeQuery();
            tempResultSet.next();
            String lastID = tempResultSet.getString("custID");
            String nextID =String.format("C%03d",(Integer.parseInt(lastID.substring(1))+1));            PreparedStatement preparedStatement = connection.prepareStatement("insert into customer (custTitle,custName,DOB,salary,custAddress,city,province,postalCode,custID)values(?,?,?,?,?,?,?,?,?)");
            preparedStatement.setString(1,customer.getTitle());
            preparedStatement.setString(2,customer.getName());
            preparedStatement.setDate(3, Date.valueOf(customer.getDOB()));
            preparedStatement.setDouble(4,customer.getSalary());
            preparedStatement.setString(5,customer.getAddress());
            preparedStatement.setString(6,customer.getCity());
            preparedStatement.setString(7,customer.getProvince());
            preparedStatement.setString(8,customer.getPostalCode());
            preparedStatement.setString(9,nextID);
            preparedStatement.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
