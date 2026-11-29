package pl.wsb.resalw.sala.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.resalw.sala.entity.Sala;

public interface SalaRepository extends JpaRepository<Sala, Long> {
}