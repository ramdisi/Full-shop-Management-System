package controller.customerManagementController;


import javafx.collections.ObservableList;
import model.Customer;

public interface CustomerManagementService {
    ObservableList<Customer> selectAllCustomers();
    void deleteSelectedCustomer(String cusID);
    void updateSelectedCustomer(Customer customer);
    void addCustomer(Customer customer);
}
