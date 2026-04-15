public class MapSelC {
    private final MapSelW mapsel;

    public MapSelC() {
        mapsel = new MapSelW();
        nasluch();
    }

    public void pokaz(){
        mapsel.setVisible(true);
    }

    private void nasluch(){
        mapsel.getPrzyciskS().addActionListener(e -> startGry());
    }
    private void startGry(){
        int wiersze = mapsel.getLW();
        int kolumny = mapsel.getLK();
        mapsel.dispose();

        GraC gra = new GraC(wiersze, kolumny);
        gra.start();
    }
}
