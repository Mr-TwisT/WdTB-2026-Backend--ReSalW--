package pl.wsb.resalw.zajecia.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.resalw.zajecia.application.ZajeciaRaportService;
import pl.wsb.resalw.zajecia.dto.PrzychodGrupyResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/api/zajecia")
public class ZajeciaRaportController {

    private final ZajeciaRaportService zajeciaRaportService;

    public ZajeciaRaportController(ZajeciaRaportService zajeciaRaportService) {
        this.zajeciaRaportService = zajeciaRaportService;
    }

    @GetMapping("/raport-przychodow-grup")
    public List<PrzychodGrupyResponseDTO> przychodGrup() {
        return zajeciaRaportService.przychodGrup();
    }
}
