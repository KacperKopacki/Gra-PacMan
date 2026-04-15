public class GraC {

    private GraW graw;
    private Generator generator;

    public GraC(int wiersze, int kolumny) {
        generator = new Generator(wiersze, kolumny);
        Komorka[][] plansza = generator.getKomorki();
        graw = new GraW(plansza);
    }

    public void start(){
        graw.pokaz();
    }
}
