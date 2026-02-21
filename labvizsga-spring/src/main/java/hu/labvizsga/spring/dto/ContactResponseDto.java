package hu.labvizsga.spring.dto;


import com.fasterxml.jackson.annotation.JsonInclude;
import hu.labvizsga.spring.model.Cim;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ContactResponseDto {

    private Long id;
    private String name;
    private String phone;
    private Cim cim;

}
