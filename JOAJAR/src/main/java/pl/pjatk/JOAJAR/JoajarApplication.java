package pl.pjatk.JOAJAR;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class JoajarApplication {

	public static void main(String[] args) {
		SpringApplication.run(JoajarApplication.class, args);
	}

	// TO JEST TA NOWA CZĘŚĆ - "SCENARIUSZ TESTOWY"
	// Spring automatycznie poda Ci tutaj Twój gotowy 'helpdeskService'
	@Bean
	public CommandLineRunner demo(HelpdeskService helpdeskService) {
		return (args) -> {
			System.out.println("--- START APLIKACJI ---");

			// 1. Tworzymy zgłoszenia
			helpdeskService.createAnnouncment("ID_1", "Jan Kowalski");
			helpdeskService.createAnnouncment("ID_2", "Anna Nowak");

			// 2. Wypisujemy, żeby sprawdzić czy są (status domyślny NOWE)
			System.out.println("\n--- PO UTWORZENIU ---");
			helpdeskService.printAnnouncment("ID_1");

			// 3. Zmieniamy status i pracownika
			System.out.println("\n--- ZMIANY ---");
			helpdeskService.changeStatus("ID_1", "W TOKU");
			helpdeskService.changeWorker("ID_1", "Serwisant Marek");

			// 4. Sprawdzamy efekt końcowy
			System.out.println("\n--- EFEKT KOŃCOWY ---");
			helpdeskService.printAnnouncment("ID_1");

			System.out.println("--- KONIEC ---");
		};
	}
}