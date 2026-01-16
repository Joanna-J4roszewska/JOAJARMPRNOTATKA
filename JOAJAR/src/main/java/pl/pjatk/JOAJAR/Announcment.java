package pl.pjatk.JOAJAR;

public class Announcment {
    private String id;
    private String zglaszajacy;
    private String pracownik;
    private String status;

    public Announcment(String id, String zglaszajacy, String pracownik, String status) {
        this.id = id;
        this.zglaszajacy = zglaszajacy;
        this.pracownik = pracownik;
        this.status = status;
    }
    public String getId() {
        return id;
    }
    public String getZglaszajacy() {
        return zglaszajacy;}

    public String getStatus(){
        return status;
    }
    public String getPracownik(){
        return pracownik;
    }
    // POPRAWKA 2: Settery TYLKO do tego, co się zmienia w czasie "podróży paczki".
    // Numeru paczki i adresata nie zmieniamy, więc tamtych setterów nie piszemy.
    public void setStatus(String status){
        this.status = status;
    }
    public void setPracownik(String pracownik){
        this.pracownik = pracownik;
    }
}
//Konstruktor = Służy do stworzenia ("urodzenia") obiektu. Tam podajemy wszystkie dane na start.
//
//Getter = Służy do podglądania danych (używasz zawsze dla wszystkich pól).
//
//Setter = Służy do edycji. Robisz go tylko dla tych pól, które w trakcie działania programu mogą się zmienić (np. status, przypisany pracownik).
//Czego NIE setterować na egzaminie?
//
//ID / VIN / Numer Przesyłki – bo jak to zmienisz w połowie działania programu, to system "zgubi" ten obiekt w bazie.
//
//Daty utworzenia – bo czasu nie cofniesz.