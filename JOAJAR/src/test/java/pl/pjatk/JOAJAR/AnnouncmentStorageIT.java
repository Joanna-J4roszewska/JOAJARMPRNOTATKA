package pl.pjatk.JOAJAR;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class AnnouncmentStorageIT {

    @Autowired
    private AnnouncmentStorage storage;

    @Test
    void shouldAddAndFindAnnouncment() {
        // 1. ARRANGE
        Announcment zgloszenie = new Announcment("TEST_IT_1", "Testowy User", "", "NOWE");

        // 2. ACT
        storage.addAnnouncment(zgloszenie);

        // 3. ASSERT
        // TU BYŁ BŁĄD: Zmieniamy getAnnouncement na findById
        Optional<Announcment> znalezione = storage.findById("TEST_IT_1");

        assertTrue(znalezione.isPresent());
        assertEquals("TEST_IT_1", znalezione.get().getId());
    }
}
//@SpringBootTest Ta adnotacja mowi ze to test integracyjny ktory uruchamia calego Springa i laduje pelny kontekst aplikacji
//
//class AnnouncmentStorageIT { Nazwa klasy testowej koncowka IT to skrot od Integration Test czyli test integracyjny
//
//@Autowired Ta adnotacja prosi Springa zeby wstrzyknal tutaj prawdziwy dzialajacy obiekt magazynu a nie mocka
//
//private AnnouncmentStorage storage; Pole ktore przechowa nasz prawdziwy magazyn zarzadzany przez Springa
//
//@Test Oznacza ze ponizsza metoda jest testem do uruchomienia
//
//void shouldAddAndFindAnnouncment() { Nazwa testu ktora mowi ze sprawdzamy czy mozna dodac i znalezc zgloszenie
//
//Announcment zgloszenie = new Announcment("TEST_IT_1", "Testowy User", "", "NOWE"); Etap przygotowania tworzymy obiekt zgloszenia z konkretnymi danymi testowymi
//
//storage.addAnnouncment(zgloszenie); Etap dzialania dodajemy przygotowane zgloszenie do prawdziwej listy w magazynie
//
//Optional<Announcment> znalezione = storage.findById("TEST_IT_1"); Probujemy odnalezc zgloszenie w bazie uzywajac jego identyfikatora wynik zapisujemy w pudelku Optional
//
//assertTrue(znalezione.isPresent()); Sprawdzenie weryfikujemy czy pudelko Optional nie jest puste czyli czy zgloszenie faktycznie zostalo znalezione
//
//assertEquals("TEST_IT_1", znalezione.get().getId()); Sprawdzenie upewniamy sie ze znalezione zgloszenie ma dokladnie to samo ID ktorego szukalismy
//
//} Koniec metody testowej