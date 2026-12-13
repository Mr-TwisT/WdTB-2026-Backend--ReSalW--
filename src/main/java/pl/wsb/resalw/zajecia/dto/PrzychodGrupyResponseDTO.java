package pl.wsb.resalw.zajecia.dto;

import pl.wsb.resalw.zajecia.repository.PrzychodGrupy;

import java.math.BigDecimal;

public class PrzychodGrupyResponseDTO {

    private String nazwaGrupy;
    private long liczbaZajec;
    private BigDecimal przychod;

    public PrzychodGrupyResponseDTO(String nazwaGrupy, long liczbaZajec, BigDecimal przychod) {
        this.nazwaGrupy = nazwaGrupy;
        this.liczbaZajec = liczbaZajec;
        this.przychod = przychod;
    }

    public static PrzychodGrupyResponseDTO from(PrzychodGrupy przychodGrupy) {
        return new PrzychodGrupyResponseDTO(
                przychodGrupy.getNazwaGrupy(),
                przychodGrupy.getLiczbaZajec(),
                przychodGrupy.getPrzychod()
        );
    }

    public String getNazwaGrupy() { return nazwaGrupy; }
    public long getLiczbaZajec() { return liczbaZajec; }
    public BigDecimal getPrzychod() { return przychod; }
}
