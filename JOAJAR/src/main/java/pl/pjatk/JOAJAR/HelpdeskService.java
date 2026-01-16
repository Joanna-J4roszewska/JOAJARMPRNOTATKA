package pl.pjatk.JOAJAR;

import org.springframework.stereotype.Service;
import java.util.Optional;

@Service // <--- WAŻNE: To mówi Springowi, że to jest Serwis
public class HelpdeskService {

    private final AnnouncmentStorage storage;

    // 1. KONSTRUKTOR (Podłączamy Storage do Serwisu)
    public HelpdeskService(AnnouncmentStorage storage) {
        this.storage = storage;
    }

    // 2. Metoda: Utwórz nowe zgłoszenie
    // Tworzymy obiekt "new Announcment", wypełniamy go i wrzucamy do szafy (storage)
    public void createAnnouncment(String id, String zglaszajacy) {
        // Zakładamy, że nowe zgłoszenie nie ma jeszcze pracownika ("") i status to "NOWE"
        Announcment nowe = new Announcment(id, zglaszajacy, "", "NOWE");
        storage.addAnnouncment(nowe);
        System.out.println("Utworzono zgłoszenie: " + id);
    }

    // 3. Metoda: Zmień status
    public void changeStatus(String id, String nowyStatus) {
        // Szukamy w storage po ID
        Optional<Announcment> szukane = storage.findById(id);

        if (szukane.isPresent()) {
            Announcment a = szukane.get(); // Wyjmujemy z pudełka Optional
            a.setStatus(nowyStatus);       // Używamy Settera
            System.out.println("Status zmieniony na: " + nowyStatus);
        } else {
            System.out.println("Nie znaleziono zgłoszenia o ID: " + id);
        }
    }

    // 4. Metoda: Zmień pracownika
    public void changeWorker(String id, String nowyPracownik) {
        Optional<Announcment> szukane = storage.findById(id);

        if (szukane.isPresent()) {
            Announcment a = szukane.get();
            a.setPracownik(nowyPracownik); // Używamy Settera
            System.out.println("Przypisano pracownika: " + nowyPracownik);
        }
    }

    // 5. Metoda: Wypisz zgłoszenie
    public void printAnnouncment(String id) {
        Optional<Announcment> szukane = storage.findById(id);

        if (szukane.isPresent()) {
            Announcment a = szukane.get();
            // Tu zakładam, że nie ma metody toString, więc wypisuję ręcznie:
            System.out.println("Zgłoszenie: " + a.getId() + ", Status: " + a.getStatus());
        }
    }
}

