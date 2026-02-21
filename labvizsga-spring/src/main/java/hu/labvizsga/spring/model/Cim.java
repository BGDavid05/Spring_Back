package hu.labvizsga.spring.model;

import jakarta.persistence.*;

@Entity
@Table(name = "cim")
public class Cim {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false, length = 255)
    private String street;

    @Column(nullable = false, length = 255)
    private String city;

    @Column(nullable = false, length = 20)
    private String zip;

    @OneToOne
    @JoinColumn(name = "contact_id")
    private Contact contact;

    public Cim(Contact contact, String zip, String street, String city, Long id) {
        this.contact = contact;
        this.zip = zip;
        this.street = street;
        this.city = city;
        this.id = id;
    }

    public Cim() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Contact getContact() {
        return contact;
    }

    public void setContact(Contact contact) {
        this.contact = contact;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getZip() {
        return zip;
    }

    public void setZip(String zip) {
        this.zip = zip;
    }
}
