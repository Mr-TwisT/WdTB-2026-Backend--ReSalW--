package pl.wsb.resalw.zajecia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.resalw.zajecia.entity.Zajecia;

import java.util.List;

public interface ZajeciaRepository extends JpaRepository<Zajecia, Long> {

    List<Zajecia> findByGrupa_JezykOrderByDataZajecAsc(String jezyk);
}