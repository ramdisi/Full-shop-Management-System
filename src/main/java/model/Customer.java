package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDate;
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter
public class Customer {
    private String ID,title,name,address,city,province,postalCode;
    private Double salary;
    private LocalDate DOB;
}
