package pl.wsb.resalw.klient.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.resalw.klient.entity.Klient;
import pl.wsb.resalw.rezerwacja.entity.StatusRezerwacji;

import java.util.List;

public interface KlientRepository extends JpaRepository<Klient, Long> {

    @Query("""
            select distinct k
            from Rezerwacja r join r.klient k
            where r.status = :status
            """)
    List<Klient> klienciZRezerwacjaOStatusie(@Param("status") StatusRezerwacji status);
}