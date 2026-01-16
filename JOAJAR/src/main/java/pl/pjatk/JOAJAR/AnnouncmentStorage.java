package pl.pjatk.JOAJAR;

import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class AnnouncmentStorage {

    // POPRAWKA 1: Tworzymy listę OD RAZU tutaj.
    // Dzięki temu powstaje raz i jest gotowa na przyjmowanie danych.
    private List<Announcment> announcements = new ArrayList<>();

    // POPRAWKA 2: Metoda musi przyjmować "coś" (Announcment a), żeby to dodać.
    public void addAnnouncment(Announcment a) {
        announcements.add(a);
    }

    // To musisz dodać, żeby Service mógł potem szukać zgłoszeń
    public List<Announcment> getAll() {
        return announcements;
    }

    // I to (kopiuj-wklej), żeby dało się znaleźć po ID
    public Optional<Announcment> findById(String id) {
        return announcements.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst();
    }

    public void addAnouncment(Announcment nowe) {
        announcements.add(nowe);
    }


}

