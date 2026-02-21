package hu.labvizsga.spring.mapper;

import hu.labvizsga.spring.dto.ContactRequestDto;
import hu.labvizsga.spring.dto.ContactResponseDto;
import hu.labvizsga.spring.model.Cim;
import hu.labvizsga.spring.model.Contact;
import org.springframework.stereotype.Component;

@Component
public class ContactMapper {

    public ContactResponseDto toDto(Contact contact, Cim cim) {
        ContactResponseDto contactResponseDto = new ContactResponseDto();

        contactResponseDto.setId(contact.getId());
        contactResponseDto.setName(contact.getName());
        contactResponseDto.setPhone(contact.getPhone());

        if(cim != null){
            contactResponseDto.setCim(cim);
        }

        return contactResponseDto;
    }

    public void toEntity(ContactRequestDto dto, Contact contact){
        if (dto.getName() != null){
            contact.setName(dto.getName());
        }

        if (dto.getPhone() != null){
            contact.setPhone(dto.getPhone());
        }
    }

}
