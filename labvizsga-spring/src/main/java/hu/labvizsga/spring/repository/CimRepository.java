package hu.labvizsga.spring.repository;

import hu.labvizsga.spring.model.Cim;
import hu.labvizsga.spring.model.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface CimRepository extends JpaRepository<Cim, Long> {

    public Optional<Cim> findByContact_Id(Long id);
}
