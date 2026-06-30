package hr.java.vjezba.repozitorij;

import hr.java.vjezba.repozitorij.HardwareRepository;
import hr.java.vjezba.domain.Hardware;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class HardwareRepositoryImpl implements HardwareRepository {

    private static final List<Hardware> hardverBaza = new ArrayList<>();

    static {
        hardverBaza.add(new Hardware("Intel Core i7-12700K", "CPU", 350, 1001, 1L));
        hardverBaza.add(new Hardware("NVIDIA RTX 4070", "GPU", 600, 1002, 2L));
        hardverBaza.add(new Hardware("Corsair Vengeance 16GB RAM", "RAM", 80, 1003, 3L));
    }

    @Override
    public List<Hardware> getAllHardware() {
        return hardverBaza;
    }

    @Override
    public Integer saveNewHardware(Hardware hardware) {
        Integer generatedId = hardverBaza.size();
        hardware.setId((long) (hardverBaza.size() + 1));
        hardverBaza.add(hardware);
        return generatedId;
    }

    @Override
    public Optional<Hardware> updateHardware(Hardware hardwareToUpdate, long id) {
        Optional<Hardware> storedHardwareOptional = hardverBaza.stream()
                .filter(a -> a.getId() == id)
                .findFirst();

        if (storedHardwareOptional.isPresent()) {
            Hardware hardware = storedHardwareOptional.get();
            hardware.setNaziv(hardwareToUpdate.getNaziv());
            hardware.setTip(hardwareToUpdate.getTip());
            hardware.setCijena(hardwareToUpdate.getCijena());
            hardware.setSifra(hardwareToUpdate.getSifra());
            return Optional.of(hardware);
        }

        return Optional.empty();
    }

    @Override
    public boolean hardwareByIdExists(long id) {
        return hardverBaza.stream().anyMatch(a -> a.getId() == id);
    }

    @Override
    public boolean deleteHardwareById(long id) {
        return hardverBaza.removeIf(h -> h.getId() == id);
    }

    @Override
    public List<Hardware> getHardwaresByName(String hardwareName) {
        return List.of();
    }

    @Override
    public Optional<Hardware> getHardwareById(long id) {
        return Optional.empty();
    }

    @Override
    public List<Hardware> filterByParameters(Hardware searchHardware) {
        return List.of();
    }

    @Override
    public Optional<Hardware> updateHardware(Hardware hardwareToUpdate, Integer sifra) {
        return Optional.empty();
    }
}