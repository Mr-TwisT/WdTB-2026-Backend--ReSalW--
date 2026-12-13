package pl.wsb.resalw.rezerwacja.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import pl.wsb.resalw.rezerwacja.entity.StatusRezerwacji;

import java.time.LocalDate;
import java.time.LocalTime;

public class RezerwacjaRequestDTO {

    @NotNull(message = "Data rezerwacji jest wymagana")
    private LocalDate dataRezerwacji;

    @NotNull(message = "Godzina rozpoczęcia jest wymagana")
    private LocalTime godzinaOd;

    @NotNull(message = "Godzina zakończenia jest wymagana")
    private LocalTime godzinaDo;

    @NotNull(message = "Status rezerwacji jest wymagany")
    private StatusRezerwacji status;

    @Size(max = 120, message = "Cel może mieć maksymalnie 120 znaków")
    private String cel;

    @NotNull(message = "ID sali jest wymagane")
    @Positive(message = "ID sali musi być dodatnie")
    private Long salaId;

    @NotNull(message = "ID klienta jest wymagane")
    @Positive(message = "ID klienta musi być dodatnie")
    private Long klientId;

    public LocalDate getDataRezerwacji() { return dataRezerwacji; }
    public void setDataRezerwacji(LocalDate dataRezerwacji) { this.dataRezerwacji = dataRezerwacji; }
    public LocalTime getGodzinaOd() { return godzinaOd; }
    public void setGodzinaOd(LocalTime godzinaOd) { this.godzinaOd = godzinaOd; }
    public LocalTime getGodzinaDo() { return godzinaDo; }
    public void setGodzinaDo(LocalTime godzinaDo) { this.godzinaDo = godzinaDo; }
    public StatusRezerwacji getStatus() { return status; }
    public void setStatus(StatusRezerwacji status) { this.status = status; }
    public String getCel() { return cel; }
    public void setCel(String cel) { this.cel = cel; }
    public Long getSalaId() { return salaId; }
    public void setSalaId(Long salaId) { this.salaId = salaId; }
    public Long getKlientId() { return klientId; }
    public void setKlientId(Long klientId) { this.klientId = klientId; }
}
