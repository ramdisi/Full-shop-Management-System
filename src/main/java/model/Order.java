package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDate;
@AllArgsConstructor
@Getter
@ToString
public class Order {
    private String orderID,custID;
    private LocalDate date;
}
