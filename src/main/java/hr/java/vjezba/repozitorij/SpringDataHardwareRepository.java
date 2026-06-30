package hr.java.vjezba.repozitorij;

import hr.java.vjezba.domain.Hardware;
import java.util.Optional;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@Primary
public interface SpringDataHardwareRepository extends JpaRepository<Hardware, Long> {
    Optional<Hardware> findBySifra(int sifra);
}
