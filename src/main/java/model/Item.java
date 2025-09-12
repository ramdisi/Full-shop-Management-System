package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class Item {
    String itemCode,description,packSize;
    Integer qtyOnHand;
    Double unitPrice;
}
