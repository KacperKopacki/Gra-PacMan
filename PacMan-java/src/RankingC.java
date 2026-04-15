public class RankingC {
    private final RankingM model;
    private final RankingW view;

    public RankingC(RankingM model, RankingW view) {
        this.model = model;
        this.view = view;
        view.ustawW(model.getWyniki());
    }

    public void dodajW(String imie, int punkty){
        model.dodajWynik(new Wynik(imie, punkty));
        view.ustawW(model.getWyniki());
        view.setVisible(true);
    }
}
