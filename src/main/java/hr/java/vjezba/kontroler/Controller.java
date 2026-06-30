package hr.java.vjezba.kontroler;

import hr.java.vjezba.dto.HardwareDto;
import hr.java.vjezba.servis.HardwareServis;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RequestMapping("/hardware")
@RestController
@AllArgsConstructor
public class Controller {

    private final HardwareServis hardwareServis;

    @GetMapping
    public List<HardwareDto> getAllHardware() {
        return hardwareServis.getAllHardware();
    }

    @PostMapping("/new")
    public Integer saveNewHardware(@Valid @RequestBody HardwareDto hardwareDto) {
        return hardwareServis.saveNewHardware(hardwareDto);
    }

    @PutMapping("/{hardwareId}")
    public ResponseEntity<HardwareDto> updateHardware(@Valid @RequestBody HardwareDto hardwareDto, @PathVariable long hardwareId) {
        return hardwareServis.updateHardware(hardwareDto, hardwareId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{hardwareId}")
    public ResponseEntity<?> deleteHardware(@PathVariable long hardwareId) {
        if (hardwareServis.hardwareByIdExists(hardwareId)) {
            boolean result = hardwareServis.deleteHardwareById(hardwareId);
            if (result) {
                return new ResponseEntity<>(HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}




