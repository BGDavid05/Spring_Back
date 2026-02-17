package edu.bbte.idde.bdim2323.spring.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsedCar {
    private Long id;
    private String title;
    private String brand;
    private int year;
    private double price;
    private int kilometers;
    private LocalDate uploadDate;
}
