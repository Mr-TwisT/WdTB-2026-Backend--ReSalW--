package pl.wsb.resalw.rezerwacja.application;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import pl.wsb.resalw.klient.entity.Klient;
import pl.wsb.resalw.klient.repository.KlientRepository;
import pl.wsb.resalw.rezerwacja.dto.RezerwacjaRequestDTO;
import pl.wsb.resalw.rezerwacja.dto.RezerwacjaResponseDTO;
import pl.wsb.resalw.rezerwacja.entity.Rezerwacja;
import pl.wsb.resalw.rezerwacja.repository.RezerwacjaRepository;
import pl.wsb.resalw.sala.entity.Sala;
import pl.wsb.resalw.sala.repository.SalaRepository;

import java.util.List;

@Service
public class RezerwacjaService {

    private final RezerwacjaRepository rezerwacjaRepository;
    private final SalaRepository salaRepository;
    private final KlientRepository klientRepository;

    public RezerwacjaService(RezerwacjaRepository rezerwacjaRepository,
                             SalaRepository salaRepository,
                             KlientRepository klientRepository) {
        this.rezerwacjaRepository = rezerwacjaRepository;
        this.salaRepository = salaRepository;
        this.klientRepository = klientRepository;
    }

    @Transactional(readOnly = true)
    public List<RezerwacjaResponseDTO> wszystkie() {
        return rezerwacjaRepository.findAll().stream()
                .map(RezerwacjaResponseDTO::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public RezerwacjaResponseDTO poId(Long id) {
        Rezerwacja rezerwacja = znajdzRezerwacje(id);
        return RezerwacjaResponseDTO.from(rezerwacja);
    }

    @Transactional(readOnly = true)
    public List<RezerwacjaResponseDTO> poNazwieSali(String nazwaSali) {
        return rezerwacjaRepository.findBySala_NazwaSali(nazwaSali).stream()
                .map(RezerwacjaResponseDTO::from)
                .toList();
    }

    @Transactional
    public RezerwacjaResponseDTO dodaj(RezerwacjaRequestDTO dto) {
        sprawdzGodziny(dto);
        Sala sala = salaRepository.findById(dto.getSalaId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Nie znaleziono sali"));
        Klient klient = klientRepository.findById(dto.getKlientId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Nie znaleziono klienta"));

        Rezerwacja rezerwacja = new Rezerwacja(
                dto.getDataRezerwacji(), dto.getGodzinaOd(), dto.getGodzinaDo(),
                dto.getStatus(), dto.getCel(), sala, klient
        );
        return RezerwacjaResponseDTO.from(rezerwacjaRepository.save(rezerwacja));
    }

    @Transactional
    public RezerwacjaResponseDTO aktualizuj(Long id, RezerwacjaRequestDTO dto) {
        sprawdzGodziny(dto);
        Rezerwacja rezerwacja = znajdzRezerwacje(id);
        Sala sala = salaRepository.findById(dto.getSalaId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Nie znaleziono sali"));
        Klient klient = klientRepository.findById(dto.getKlientId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Nie znaleziono klienta"));

        rezerwacja.aktualizuj(dto.getDataRezerwacji(), dto.getGodzinaOd(), dto.getGodzinaDo(),
                dto.getStatus(), dto.getCel(), sala, klient);
        return RezerwacjaResponseDTO.from(rezerwacjaRepository.save(rezerwacja));
    }

    private Rezerwacja znajdzRezerwacje(Long id) {
        return rezerwacjaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Nie znaleziono rezerwacji o ID: " + id));
    }

    private void sprawdzGodziny(RezerwacjaRequestDTO dto) {
        if (!dto.getGodzinaDo().isAfter(dto.getGodzinaOd())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Godzina zakończenia musi być późniejsza niż godzina rozpoczęcia");
        }
    }
}
