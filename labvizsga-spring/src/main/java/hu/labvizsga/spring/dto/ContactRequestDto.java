package hu.labvizsga.spring.dto;

import hu.labvizsga.spring.model.Cim;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContactRequestDto {

    private Long id;
    private String name;
    private String phone;
}
