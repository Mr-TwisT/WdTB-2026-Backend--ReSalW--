package pl.wsb.resalw.klient.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.resalw.klient.entity.Klient;
import pl.wsb.resalw.rezerwacja.entity.StatusRezerwacji;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2KlientRepositoryTest {

    @Autowired
    private KlientRepository klienci;

    @Test
    @DisplayName("P2 Którzy klienci mają co najmniej jedną rezerwację sali o podanym statusie (POTWIERDZONA)?")
    void p2KlienciZPotwierdzonaRezerwacja() {
        List<Klient> found = klienci.klienciZRezerwacjaOStatusie(StatusRezerwacji.POTWIERDZONA);

        assertThat(found).extracting(Klient::getEmail)
                .containsExactlyInAnyOrder(
                        "patryk.kowalski@example.com",
                        "nazar.wisniewski@example.com");
    }
}