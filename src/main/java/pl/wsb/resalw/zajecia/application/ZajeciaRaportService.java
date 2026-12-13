package pl.wsb.resalw.zajecia.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.resalw.zajecia.dto.PrzychodGrupyResponseDTO;
import pl.wsb.resalw.zajecia.repository.ZajeciaRepository;

import java.util.List;

@Service
public class ZajeciaRaportService {

    private final ZajeciaRepository zajeciaRepository;

    public ZajeciaRaportService(ZajeciaRepository zajeciaRepository) {
        this.zajeciaRepository = zajeciaRepository;
    }

    @Transactional(readOnly = true)
    public List<PrzychodGrupyResponseDTO> przychodGrup() {
        return zajeciaRepository.przychodGrup().stream()
                .map(PrzychodGrupyResponseDTO::from)
                .toList();
    }
}
