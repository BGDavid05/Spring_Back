package edu.bbte.idde.bdim2323.spring.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class UsedCarRequestDto {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Brand is required")
    private String brand;

    @NotNull(message = "Year is required")
    @Min(value = 1900, message = "Year must be at least 1900")
    @Max(value = 2025, message = "Year cannot be greater than 2025")
    private Integer year;

    @NotNull(message = "Price is required")
    @Min(value = 1, message = "Price must be positive")
    private Double price;

    @NotNull(message = "Kilometers is required")
    @Min(value = 0, message = "Kilometers cannot be negative")
    private Integer kilometers;

    private LocalDate uploadDate;
}
