package pl.wsb.resalw.zajecia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.resalw.zajecia.entity.Zajecia;

import java.util.List;

public interface ZajeciaRepository extends JpaRepository<Zajecia, Long> {


    List<Zajecia> findByGrupa_JezykOrderByDataZajecAsc(String jezyk);


    @Query("""
            select g.nazwaGrupy as nazwaGrupy, count(z) as liczbaZajec, sum(z.cena) as przychod
            from Zajecia z join z.grupa g
            group by g.nazwaGrupy
            order by sum(z.cena) desc
            """)
    List<PrzychodGrupy> przychodGrup();
}