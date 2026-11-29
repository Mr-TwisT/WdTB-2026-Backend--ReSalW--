package pl.wsb.resalw.zajecia.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.resalw.zajecia.entity.Zajecia;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1ZajeciaRepositoryTest {

    @Autowired
    private ZajeciaRepository zajecia;

    @Test
    @DisplayName("P1 Jakie zajęcia mają grupy językowe o podanym języku (angielski), od najwcześniejszej daty?")
    void p1ZajeciaGrupOPodanymJezyku() {
        List<Zajecia> found = zajecia.findByGrupa_JezykOrderByDataZajecAsc("angielski");

        // w data.sql wszystkie 3 grupy to angielski, daty: 01.11, 02.11, 03.11
        assertThat(found).hasSize(3);
        assertThat(found).extracting(Zajecia::getNazwaZajec)
                .containsExactly("Język angielski C1", "Język angielski B2", "Język angielski C2");
    }
}