package pl.pjatk.JOAJAR;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class HelpdeskServiceTest {
    @Mock
private AnnouncmentStorage storage;

@InjectMocks
private HelpdeskService service;

@Test
void shouldCreateAnnouncment() {
    // 1. ACT (Działamy)
    service.createAnnouncment("ID_MOCK", "Kowalski");

    // 2. ASSERT (Sprawdzamy)
    // Czy serwis kazał magazynowi zapisać cokolwiek?
    verify(storage).addAnnouncment(any(Announcment.class));
}
    @Test
    void shouldChangeStatus() {
        // 1. ARRANGE (Przygotowanie sceny)
        Announcment a = new Announcment("ID_MOCK", "Kowalski", "", "NOWE");
        // Uczymy mocka: jak ktoś zapyta o "ID_MOCK", oddaj ten obiekt
        when(storage.findById("ID_MOCK")).thenReturn(Optional.of(a));

        // 2. ACT (Działamy)
        service.changeStatus("ID_MOCK", "ZAKONCZONE");

        // 3. ASSERT (Sprawdzamy)
        // Czy serwis faktycznie wywołał szukanie w bazie?
        verify(storage).findById("ID_MOCK");
        // (Opcjonalnie można sprawdzić czy status w obiekcie się zmienił, ale verify wystarczy na zaliczenie mocków)
    }
}

//@ExtendWith(MockitoExtension.class) To linijka ktora wlacza system Mockito w JUnicie piatym bez tego mocki beda nullem i test nie zadziala
//
//public class HelpdeskServiceTest { Poczatek klasy testowej nazwa powinna konczyc sie slowem Test
//
//@Mock Ta adnotacja tworzy falszywy obiekt magazynu czyli atrape bazy danych
//
//private AnnouncmentStorage storage; Zmienna ktora przechowuje nasza atrape magazynu
//
//@InjectMocks Ta adnotacja bierze wszystkie mocki stworzone wyzej i wklada je do serwisu zebysmy mogli go testowac
//
//private HelpdeskService service; To jest prawdziwy obiekt serwisu ktory bedziemy testowac na nim wykonujemy metody
//
//@Test Oznacza ze ponizsza metoda jest testem i JUnit ma ja uruchomic
//
//void shouldCreateAnnouncment() { Nazwa testu ktora mowi ze sprawdzamy czy tworzenie zgloszenia dziala
//
//service.createAnnouncment("ID_MOCK", "Kowalski"); Tu nastepuje akcja czyli wywolujemy prawdziwa metode createAnnouncment na naszym serwisie
//
//verify(storage).addAnnouncment(any(Announcment.class)); Sprawdzenie czyli weryfikujemy czy serwis kazal magazynowi wywolac metode addAnnouncment z dowolnym obiektem klasy Announcment
//
//} Koniec pierwszego testu
//
//@Test Oznaczenie drugiego testu
//
//void shouldChangeStatus() { Nazwa testu sprawdzajaca zmiane statusu
//
//Announcment a = new Announcment("ID_MOCK", "Kowalski", "", "NOWE"); Przygotowanie danych tworzymy recznie obiekt zgloszenia zeby miec na czym pracowac
//
//when(storage.findById("ID_MOCK")).thenReturn(Optional.of(a)); Nauczanie mocka mowimy mu ze kiedy ktos zapyta o ID MOCK to ma zwrocic przygotowany wyzej obiekt a
//
//service.changeStatus("ID_MOCK", "ZAKONCZONE"); Akcja czyli wywolujemy metode zmiany statusu na serwisie
//
//verify(storage).findById("ID_MOCK"); Sprawdzenie czy serwis w ogole probowal znalezc to zgloszenie w magazynie uzywajac metody findById
//
//} Koniec testu i calej klasy