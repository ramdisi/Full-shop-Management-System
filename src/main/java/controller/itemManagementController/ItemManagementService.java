package controller.itemManagement;

import javafx.collections.ObservableList;
import model.Item;

public interface ItemManagementService {
    ObservableList<Item> selectAllItems();
    void deleteSelectedItem(String itemCode);
    void updateSelectedItem(Item item);
    void addItem(Item item);
}
