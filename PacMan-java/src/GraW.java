import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GraW extends JFrame {

    private JTable tabela;
    private PlanszaM model;
    private Gracz gracz;
    private Komorka[][] plansza;
    private List<Przeciwnik> przeciwnicy = new ArrayList<>();
    private List<Thread> watkiPrzeciwnikow = new ArrayList<>();
    private List<Ulepszenie> ulepszenia = new ArrayList<>();
    private List<Punkt> lPunktow = new ArrayList<>();
    private int zycia = 3;
    private int punkty = 0;
    private JLabel infoL;
    private CellRenderer cellRenderer;
    private Boolean czyN = false;
    private int  scianki = 0;
    private int niesmiertelnosc = 0;
    private int ukryci = 0;
    private int czasGry = 0;

//konstruktor  (tworzenie gry)
    public GraW(Komorka[][] plansza) {
        setTitle("Gra");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.plansza = plansza;
        this.gracz = new Gracz(0, 0, plansza);

        int wiersze = plansza.length;
        int kolumny = plansza[0].length;
        int liczbaP = ((wiersze + kolumny) * 3) / 20;

        //rozmieszczenie przeciwnikow
        Random rand = new Random();

        int graczX = gracz.getX();
        int graczY = gracz.getY();
        int dodani = 0;

        while(dodani < liczbaP) {
            int x = rand.nextInt(wiersze);
            int y = rand.nextInt(kolumny);

            int odleglosc = Math.abs(x - graczX) + Math.abs(y - graczY);

            if(odleglosc >= 5){
                Przeciwnik p = new Przeciwnik(x, y ,plansza, ulepszenia, this, gracz);
                przeciwnicy.add(p);
                dodani++;
            }
        }
        // urochomienie watkow przeciwnikow
        for(Przeciwnik p : przeciwnicy){
            Thread t = new Thread(p);
            t.start();
            watkiPrzeciwnikow.add(t);
        }
        //rozmieszczenie punktow
        genPunkty();
        //rozmieszczenie ulepszen
        Random random = new Random();
        int liczbaU = 3;
        while (ulepszenia.size() < liczbaU) {
            int x = random.nextInt(wiersze);
            int y = random.nextInt(kolumny);

            if(x == gracz.getX() && y == gracz.getY()) continue;
            boolean kolizjaP = false;
            for(Punkt p : lPunktow){
                if(p.getX() == x && p.getY() == y){
                    kolizjaP = true;
                    break;
                }
            }
            if(kolizjaP) continue;

            String typ;
            int los = random.nextInt(5);
            if(los == 0) {
                typ = TypyUlepszen.Niewidka;
            }else if(los == 1) {
                typ = TypyUlepszen.Szybkosc;
            }else if(los == 2) {
                typ = TypyUlepszen.Zycie;
            }else if(los == 3) {
                typ = TypyUlepszen.NieS;
            }else {
                typ = TypyUlepszen.UsunP;
            }
            ulepszenia.add(new Ulepszenie(x, y, typ));
        }

        //model planszy
        model = new PlanszaM(plansza, przeciwnicy, ulepszenia, lPunktow);
        model.setGracz(gracz);
        tabela = new JTable(model);
        int komorkaS = tabela.getRowHeight();
        cellRenderer = new CellRenderer(plansza, gracz, przeciwnicy, ulepszenia, lPunktow, komorkaS, ukryci);
        tabela.setDefaultRenderer(Object.class, cellRenderer);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int szerokoscK = screenSize.width / kolumny;
        int wyskoscK = screenSize.height / wiersze;

        tabela.setRowHeight(wyskoscK);
        for(int i = 0; i < tabela.getColumnModel().getColumnCount(); i++) {
            tabela.getColumnModel().getColumn(i).setPreferredWidth(szerokoscK);
        }
        //panel z statysykami
        infoL = new JLabel();
        infoL.setFont(new Font("Arial", Font.BOLD, 20));
        infoL.setForeground(Color.WHITE);
        infoL.setHorizontalAlignment(SwingConstants.CENTER);
        infoL.setBackground(Color.GRAY);
        infoL.setOpaque(true);
        odswiezInfo();
        add(infoL, BorderLayout.NORTH);

        //plansza gry
        tabela.setTableHeader(null);
        tabela.setFillsViewportHeight(true);
        add(tabela, BorderLayout.CENTER);

        // klawisze
        tabela.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if(!czyN){
                    switch (e.getKeyCode()) {
                        case KeyEvent.VK_UP:
                            gracz.ruchG();
                            break;
                        case KeyEvent.VK_DOWN:
                            gracz.ruchD();
                            break;
                        case KeyEvent.VK_LEFT:
                            gracz.ruchL();
                            break;
                        case KeyEvent.VK_RIGHT:
                            gracz.ruchP();
                            break;
                    }

                }else {
                    switch (e.getKeyCode()) {
                        case KeyEvent.VK_UP:
                            gracz.ruchGN();
                            scianki++;
                            if (scianki == 5) {
                                czyN = false;
                            }
                            break;
                        case KeyEvent.VK_DOWN:
                            gracz.ruchDN();
                            scianki++;
                            if (scianki == 5) {
                                czyN = false;
                            }
                            break;
                        case KeyEvent.VK_LEFT:
                            gracz.ruchLN();
                            scianki++;
                            if (scianki == 5) {
                                czyN = false;
                            }
                            break;
                        case KeyEvent.VK_RIGHT:
                            gracz.ruchPN();
                            scianki++;
                            if (scianki == 5) {
                                czyN = false;
                            }
                            break;
                    }
                }
                synchronized (ulepszenia) {
                    ulepszenia.removeIf(u -> {
                        if (u.getX() == gracz.getX() && u.getY() == gracz.getY()) {
                            switch (u.getTyp()) {
                                case TypyUlepszen.Szybkosc -> {
                                    punkty += 500;
                                    odswiezInfo();
                                }
                                case TypyUlepszen.Niewidka -> {
                                    czyN = true;
                                    scianki = 0;
                                }
                                case TypyUlepszen.Zycie -> {
                                    zycia++;
                                    odswiezInfo();
                                }
                                case TypyUlepszen.NieS -> {
                                    niesmiertelnosc = 10;
                                }
                                case TypyUlepszen.UsunP -> {
                                    ukryci = 10;
                                    niesmiertelnosc = 10;
                                }
                            }
                            return true;
                        }
                        return false;
                    });
                }
                synchronized (lPunktow) {
                    lPunktow.removeIf(p -> {
                        if (p.getX() == gracz.getX() && p.getY() == gracz.getY()) {
                            gracz.zjadlPunkt();
                            punkty += 100;
                            odswiezInfo();
                            return true;
                        }
                        return false;
                    });
                }

                if(lPunktow.isEmpty()){
                    genPunkty();
                }
                if(niesmiertelnosc == 0) {
                    for (Przeciwnik p : przeciwnicy) {
                        if (p.getX() == gracz.getX() && p.getY() == gracz.getY()) {
                            zycia--;
                            if(zycia <= 0){
                                zakonczGre();
                                return;
                            }
                            odswiezInfo();
                            gracz.reset();
                            break;
                        }
                    }
                }

                if(niesmiertelnosc > 0) {
                    niesmiertelnosc--;
                }
                if(ukryci > 0){
                    ukryci--;
                    cellRenderer.setUkryci(ukryci);
                }
                tabela.repaint();
            }
        });
        // wyjscie
        InputMap im = tabela.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = tabela.getActionMap();

        KeyStroke zakonczG = KeyStroke.getKeyStroke(KeyEvent.VK_Q, KeyEvent.CTRL_DOWN_MASK | KeyEvent.SHIFT_DOWN_MASK);

        im.put(zakonczG, "zakoncz");
        am.put("zakoncz", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                zakonczGre();
            }
        });

        tabela.setFocusable(true);
        tabela.requestFocusInWindow();

        // okno
        setPreferredSize(new Dimension(800,800));
        pack();
        setLocationRelativeTo(null);

        // zmiany okna (rozmiar)
        this.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                int szer = tabela.getWidth() / tabela.getColumnCount();
                int wys = tabela.getHeight() / tabela.getRowCount();

                tabela.setRowHeight(wys);
                for (int i = 0; i < tabela.getColumnModel().getColumnCount(); i++) {
                    tabela.getColumnModel().getColumn(i).setPreferredWidth(szer);
                }
            }
        });

        // watki
        new Thread(() -> {
            while (tabela.isVisible()) {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                tabela.repaint();
            }
        }).start();

        new Thread(() -> {
            while (tabela.isEnabled()) {
                try {
                    Thread.sleep(300);
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
                cellRenderer.zmienK();
                tabela.repaint();
            }
        }).start();

        new Thread(() -> {
            while(tabela.isEnabled()){
                try{
                    Thread.sleep(1000);
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
                czasGry++;
                SwingUtilities.invokeLater(this::odswiezInfo);
            }
        }).start();

        new Thread(() ->{
            Random rd = new Random();
            while (tabela.isEnabled()){
                try{
                    Thread.sleep(5000);
                }catch (InterruptedException e){
                    e.printStackTrace();
                }

                synchronized (ulepszenia) {
                    for(Przeciwnik p : przeciwnicy) {
                        if (Math.random() < 0.25) {
                            int x = p.getX();
                            int y = p.getY();

                            boolean kolizja = false;
                            for (Ulepszenie u : ulepszenia){
                                if (u.getX() == x && u.getY() == y) {
                                    kolizja = true;
                                    break;
                                }
                            }
                            if (x == gracz.getX() && y == gracz.getY()) {
                                kolizja = true;
                            }
                            for (Punkt pun : lPunktow) {
                                if (pun.getX() == x && pun.getY() == y) {
                                    kolizja = true;
                                    break;
                                }
                            }

                            if (!kolizja) {
                                String typ;
                                int los = rd.nextInt(5);
                                if(los == 0){
                                    typ = TypyUlepszen.Szybkosc;
                                }else if(los == 1){
                                    typ = TypyUlepszen.Niewidka;
                                }else if(los == 2){
                                    typ = TypyUlepszen.Zycie;
                                }else if(los == 3){
                                    typ = TypyUlepszen.NieS;
                                }else{
                                    typ = TypyUlepszen.UsunP;
                                }
                                ulepszenia.add(new Ulepszenie(x, y, typ));
                            }
                        }
                    }
                }
                SwingUtilities.invokeLater(this::odswiezInfo);
            }
        }).start();
    }

    private void genPunkty(){
        lPunktow.clear();
        Random random1 = new Random();
        int liczbaPunktow = (plansza.length * plansza[0].length) / 2;

        while(lPunktow.size() < liczbaPunktow) {
            int x = random1.nextInt(plansza.length);
            int y = random1.nextInt(plansza[0].length);

            boolean zderzenie = x == gracz.getX() && y == gracz.getY();
            if(!zderzenie){
                lPunktow.add(new Punkt(x, y));
            }
        }
    }

    private void odswiezInfo(){
        infoL.setText("Zycia: " + zycia + "    " + "Punkty: " + punkty + "                       " + "Czas " + czasGry + " sekund");
    }

    private void zakonczGre(){
        tabela.setEnabled(false);
        String nazwa = JOptionPane.showInputDialog(this, "podaj nazwe");
        if(nazwa != null && !nazwa.isBlank()){
            RankingM model = new RankingM();
            RankingW view = new RankingW();
            RankingC con = new RankingC(model, view);
            con.dodajW(nazwa, punkty);
            for(Przeciwnik p : przeciwnicy){
                p.stop();
            }
        }
        dispose();
    }
    public void zmniejszZycie(){
        zycia--;
        odswiezInfo();
        if(zycia <= 0){
            zakonczGre();
        }
    }
    public boolean czyNiesmier(){
        return niesmiertelnosc > 0;
    }

    public void pokaz(){
        setVisible(true);
    }
}
