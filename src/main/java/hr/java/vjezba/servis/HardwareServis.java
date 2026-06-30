package hr.java.vjezba.servis;

import hr.java.vjezba.dto.HardwareDto;
import java.util.List;
import java.util.Optional;

public interface HardwareServis {

    List<HardwareDto> getAllHardware();

    Integer saveNewHardware(HardwareDto hardwareDto);

    Optional<HardwareDto> updateHardware(HardwareDto hardwareDto, long id);

    boolean hardwareByIdExists(long id);

    boolean deleteHardwareById(long id);
}