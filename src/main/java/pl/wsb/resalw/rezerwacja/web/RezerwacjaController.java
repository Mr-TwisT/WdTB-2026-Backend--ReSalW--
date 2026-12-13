package pl.wsb.resalw.rezerwacja.web;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pl.wsb.resalw.rezerwacja.application.RezerwacjaService;
import pl.wsb.resalw.rezerwacja.dto.RezerwacjaRequestDTO;
import pl.wsb.resalw.rezerwacja.dto.RezerwacjaResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/api/rezerwacje")
public class RezerwacjaController {

    private final RezerwacjaService rezerwacjaService;

    public RezerwacjaController(RezerwacjaService rezerwacjaService) {
        this.rezerwacjaService = rezerwacjaService;
    }

    @GetMapping
    public List<RezerwacjaResponseDTO> wszystkie() {
        return rezerwacjaService.wszystkie();
    }

    @GetMapping("/{id}")
    public RezerwacjaResponseDTO poId(@PathVariable Long id) {
        return rezerwacjaService.poId(id);
    }

    @GetMapping("/search")
    public List<RezerwacjaResponseDTO> poNazwieSali(@RequestParam String sala) {
        return rezerwacjaService.poNazwieSali(sala);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RezerwacjaResponseDTO dodaj(@Valid @RequestBody RezerwacjaRequestDTO dto) {
        return rezerwacjaService.dodaj(dto);
    }

    @PutMapping("/{id}")
    public RezerwacjaResponseDTO aktualizuj(@PathVariable Long id,
                                            @Valid @RequestBody RezerwacjaRequestDTO dto) {
        return rezerwacjaService.aktualizuj(id, dto);
    }
}
