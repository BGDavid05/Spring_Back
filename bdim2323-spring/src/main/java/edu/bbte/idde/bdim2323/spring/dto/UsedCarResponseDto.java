package edu.bbte.idde.bdim2323.spring.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class UsedCarResponseDto {
    private Long id;
    private String title;
    private String brand;
    private int year;
    private double price;
    private int kilometers;
    private LocalDate uploadDate;
}
