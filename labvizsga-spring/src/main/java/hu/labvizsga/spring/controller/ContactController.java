package hu.labvizsga.spring.controller;

import hu.labvizsga.spring.dto.ContactRequestDto;
import hu.labvizsga.spring.dto.ContactResponseDto;
import hu.labvizsga.spring.exception.ContactNotFoundException;
import hu.labvizsga.spring.mapper.ContactMapper;
import hu.labvizsga.spring.model.Cim;
import hu.labvizsga.spring.model.Contact;
import hu.labvizsga.spring.repository.CimRepository;
import hu.labvizsga.spring.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
public class ContactController {

    @Autowired
    ContactRepository repo;

    @Autowired
    CimRepository repoCim;

    @Autowired
    ContactMapper mapper;

    @GetMapping("/{id}")
    public ResponseEntity<ContactResponseDto> findById(@PathVariable Long id, @RequestParam(required = false) boolean withAddress) throws ContactNotFoundException {

        Contact contact = repo.findById(id).orElseThrow(() -> new ContactNotFoundException(id));

        if (withAddress){
            Cim cim = repoCim.findByContact_Id(id).orElseThrow(() -> new RuntimeException());
            return ResponseEntity.ok(mapper.toDto(contact, cim));
        }
        return ResponseEntity.ok(mapper.toDto(contact, null));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> findById(@PathVariable Long id, @RequestBody ContactRequestDto dto) throws ContactNotFoundException {

        Contact contact = repo.findById(id).orElseThrow(() -> new ContactNotFoundException(id));

        mapper.toEntity(dto, contact);
        repo.save(contact);

        return ResponseEntity.noContent().build();

    }

}
