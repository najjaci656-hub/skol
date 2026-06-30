package hr.java.vjezba.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class HardwareDto {

    private String naziv;
    private String tip;
    private int sifra;
    private int cijena;
    private Long id;

}