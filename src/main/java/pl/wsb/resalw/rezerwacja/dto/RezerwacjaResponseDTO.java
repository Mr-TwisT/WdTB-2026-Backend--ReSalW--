package pl.wsb.resalw.rezerwacja.dto;

import pl.wsb.resalw.rezerwacja.entity.Rezerwacja;
import pl.wsb.resalw.rezerwacja.entity.StatusRezerwacji;

import java.time.LocalDate;
import java.time.LocalTime;

public class RezerwacjaResponseDTO {

    private Long id;
    private LocalDate dataRezerwacji;
    private LocalTime godzinaOd;
    private LocalTime godzinaDo;
    private StatusRezerwacji status;
    private String cel;
    private Long salaId;
    private String nazwaSali;
    private Long klientId;
    private String imieKlienta;
    private String nazwiskoKlienta;

    public RezerwacjaResponseDTO(Long id, LocalDate dataRezerwacji, LocalTime godzinaOd,
                                 LocalTime godzinaDo, StatusRezerwacji status, String cel,
                                 Long salaId, String nazwaSali, Long klientId,
                                 String imieKlienta, String nazwiskoKlienta) {
        this.id = id;
        this.dataRezerwacji = dataRezerwacji;
        this.godzinaOd = godzinaOd;
        this.godzinaDo = godzinaDo;
        this.status = status;
        this.cel = cel;
        this.salaId = salaId;
        this.nazwaSali = nazwaSali;
        this.klientId = klientId;
        this.imieKlienta = imieKlienta;
        this.nazwiskoKlienta = nazwiskoKlienta;
    }

    public static RezerwacjaResponseDTO from(Rezerwacja rezerwacja) {
        return new RezerwacjaResponseDTO(
                rezerwacja.getId(),
                rezerwacja.getDataRezerwacji(),
                rezerwacja.getGodzinaOd(),
                rezerwacja.getGodzinaDo(),
                rezerwacja.getStatus(),
                rezerwacja.getCel(),
                rezerwacja.getSala().getId(),
                rezerwacja.getSala().getNazwaSali(),
                rezerwacja.getKlient().getId(),
                rezerwacja.getKlient().getImie(),
                rezerwacja.getKlient().getNazwisko()
        );
    }

    public Long getId() { return id; }
    public LocalDate getDataRezerwacji() { return dataRezerwacji; }
    public LocalTime getGodzinaOd() { return godzinaOd; }
    public LocalTime getGodzinaDo() { return godzinaDo; }
    public StatusRezerwacji getStatus() { return status; }
    public String getCel() { return cel; }
    public Long getSalaId() { return salaId; }
    public String getNazwaSali() { return nazwaSali; }
    public Long getKlientId() { return klientId; }
    public String getImieKlienta() { return imieKlienta; }
    public String getNazwiskoKlienta() { return nazwiskoKlienta; }
}
