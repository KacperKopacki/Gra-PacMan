

public class MenuC {
    private final MenuW menu;

    public MenuC() {
        menu = new MenuW();
        nasluch();

    }

    public void pokazM(){
        menu.setVisible(true);
    }

    private void nasluch(){
        menu.getNowaGra().addActionListener(e -> startNowaGra());
        menu.getWyniki().addActionListener(e -> pokazRanking());
        menu.getExit().addActionListener(e -> System.exit(0));
    }

    public void startNowaGra(){
        menu.dispose();
        MapSelC mapC = new MapSelC();
        mapC.pokaz();
    }

    public void pokazRanking() {
        menu.dispose();

        RankingM model = new RankingM();
        RankingW view = new RankingW();
        RankingC con = new RankingC(model, view);
        view.setVisible(true);

    }

}
