package hr.java.vjezba.servis;

import hr.java.vjezba.dto.HardwareDto;
import hr.java.vjezba.repozitorij.HardwareRepository;
import hr.java.vjezba.servis.HardwareServis;
import hr.java.vjezba.domain.Hardware;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class HardwareServisImpl implements HardwareServis {

    private final HardwareRepository hardwareRepository;

    @Override
    public List<HardwareDto> getAllHardware() {
        List<Hardware> hardwares = hardwareRepository.getAllHardware();
        return toDto(hardwares);
    }

    @Override
    public Integer saveNewHardware(HardwareDto hardwareDto) {
        return hardwareRepository.saveNewHardware(convertHardwareDtoToHardware(hardwareDto));
    }

    private Hardware convertHardwareDtoToHardware(HardwareDto hardwareDto) {
        return new Hardware(
                hardwareDto.getNaziv(),
                hardwareDto.getTip(),
                hardwareDto.getCijena(),
                hardwareDto.getSifra(),
                hardwareDto.getId()
        );
    }

    private List<HardwareDto> toDto(List<Hardware> hardwares) {
        List<HardwareDto> dtoList = new ArrayList<>();
        for (Hardware h : hardwares) {
            dtoList.add(new HardwareDto(h.getNaziv(), h.getTip(), h.getSifra(), h.getCijena(), h.getId()));
        }
        return dtoList;
    }

    @Override
    public Optional<HardwareDto> updateHardware(HardwareDto hardwareDto, long id) {
        Optional<Hardware> updatedHardwareOptional = hardwareRepository.updateHardware(convertHardwareDtoToHardware(hardwareDto), id);
        if (updatedHardwareOptional.isPresent()) {
            return Optional.of(convertHardwareToHardwareDto(updatedHardwareOptional.get()));
        }
        return Optional.empty();
    }

    private HardwareDto convertHardwareToHardwareDto(Hardware hardware) {
        return new HardwareDto(
                hardware.getNaziv(),
                hardware.getTip(),
                hardware.getSifra(),
                hardware.getCijena(),
                hardware.getId()
        );
    }

    @Override
    public boolean hardwareByIdExists(long id) {
        return hardwareRepository.hardwareByIdExists(id);
    }

    @Override
    public boolean deleteHardwareById(long id) {
        return hardwareRepository.deleteHardwareById(id);
    }
}