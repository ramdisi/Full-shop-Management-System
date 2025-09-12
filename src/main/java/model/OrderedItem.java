package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@ToString
public class OrderedItem {
    private String OrderID,ItemCode;
    Integer Qty,discount;
}
