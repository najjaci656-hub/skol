package hr.java.vjezba.repozitorij;

import hr.java.vjezba.domain.Hardware;

import java.util.List;
import java.util.Optional;

public interface HardwareRepository {

    List<Hardware> getAllHardware();

    Integer saveNewHardware(Hardware hardware);

    Optional<Hardware> updateHardware(Hardware hardwareToUpdate, long id);

    boolean hardwareByIdExists(long id);

    boolean deleteHardwareById(long id);

    List<Hardware> getHardwaresByName(String hardwareName);

    Optional<Hardware> getHardwareById(long id);

    List<Hardware> filterByParameters(Hardware searchHardware);

    Optional<Hardware> updateHardware(Hardware hardwareToUpdate, Integer sifra);
}