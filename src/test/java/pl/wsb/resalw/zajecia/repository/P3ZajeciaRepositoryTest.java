package pl.wsb.resalw.zajecia.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3ZajeciaRepositoryTest {

    @Autowired
    private ZajeciaRepository zajecia;

    @Test
    @DisplayName("P3 Ile zajęć odbyła każda grupa językowa i jaki przyniosły łączny przychód (od największego)?")
    void p3PrzychodGrup() {
        List<PrzychodGrupy> wynik = zajecia.przychodGrup();


        assertThat(wynik).hasSize(3);
        assertThat(wynik).extracting(PrzychodGrupy::getNazwaGrupy)
                .containsExactly("Angielski C2 - weekendowa",
                        "Angielski C1 - wieczorna",
                        "Angielski B2 - poranna");
        assertThat(wynik.get(0).getLiczbaZajec()).isEqualTo(1L);
        assertThat(wynik.get(0).getPrzychod()).isEqualByComparingTo(new BigDecimal("45.00"));
    }
}