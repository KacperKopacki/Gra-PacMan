import javax.swing.border.Border;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class CellRenderer extends DefaultTableCellRenderer {
    private final Komorka[][] plansza;
    private final Gracz gracz;
    private final List<Przeciwnik> przeciwnicy;
    private final List<Ulepszenie> ulepszenia;
    private final List<Punkt> punkty;
    private final int komorkaS;
    private int klatka = 0;
    private final ImageIcon[] duchKlatki;
    private final ImageIcon pacman1Obraz;
    private final ImageIcon pacman2Obraz;
    private final ImageIcon duch1Obraz;
    private final ImageIcon duch2Obraz;
    private final ImageIcon punktObraz;
    private final ImageIcon ulepszenie1Obraz;
    private final ImageIcon ulepszenie2Obraz;
    private final ImageIcon ulepszenie3Obraz;
    private final ImageIcon ulepszenie4Obraz;
    private final ImageIcon ulepszenie5Obraz;
    private int ukryci;

    //konstruktor
    public CellRenderer(Komorka[][] plansza, Gracz gracz, List<Przeciwnik> przeciwnicy, List<Ulepszenie> ulepszenia, List<Punkt> punkty, int komorkaS, int ukryci) {
        this.plansza = plansza;
        this.gracz = gracz;
        this.przeciwnicy = przeciwnicy;
        this.ulepszenia = ulepszenia;
        this.punkty = punkty;
        this.komorkaS = komorkaS;
        this.ukryci = ukryci;

        pacman1Obraz = new ImageIcon(Obrazy.pacman1.getScaledInstance(komorkaS, komorkaS , Image.SCALE_SMOOTH));
        pacman2Obraz = new ImageIcon(Obrazy.pacman2.getScaledInstance(komorkaS , komorkaS, Image.SCALE_SMOOTH));
        duchKlatki = new ImageIcon[]{
                duch1Obraz = new ImageIcon(Obrazy.duch1.getScaledInstance(komorkaS, komorkaS, Image.SCALE_SMOOTH)),
                duch2Obraz = new ImageIcon(Obrazy.duch2.getScaledInstance(komorkaS, komorkaS, Image.SCALE_SMOOTH))
        };
        punktObraz = new ImageIcon(Obrazy.punkt.getScaledInstance(komorkaS, komorkaS, Image.SCALE_SMOOTH));
        ulepszenie1Obraz = new ImageIcon(Obrazy.ulepszenie.getScaledInstance(komorkaS, komorkaS, Image.SCALE_SMOOTH));
        ulepszenie2Obraz = new ImageIcon(Obrazy.ulepszenie1.getScaledInstance(komorkaS, komorkaS, Image.SCALE_SMOOTH));
        ulepszenie3Obraz = new ImageIcon(Obrazy.ulepszenie2.getScaledInstance(komorkaS, komorkaS, Image.SCALE_SMOOTH));
        ulepszenie4Obraz = new ImageIcon(Obrazy.ulepszenie3.getScaledInstance(komorkaS, komorkaS, Image.SCALE_SMOOTH));
        ulepszenie5Obraz = new ImageIcon(Obrazy.ulepszenie4.getScaledInstance(komorkaS, komorkaS, Image.SCALE_SMOOTH));

    }
    //metoda rysujaca komorki
    @Override
    public Component getTableCellRendererComponent(JTable table, Object val, boolean sel, boolean focus, int row, int column) {

        JLabel label = new JLabel();
        label.setOpaque(true);
        label.setBackground(Color.BLACK);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setVerticalAlignment(SwingConstants.CENTER);

        Komorka k = plansza[row][column];

        //ustawianie scian
        Border sciany = new MatteBorder(
                k.top ? 2 : 0,
                k.left ? 2 : 0,
                k.bottom ? 2 : 0,
                k.right ? 2 : 0,
                Color.MAGENTA
        );
        label.setBorder(sciany);

        //gracz
        if(gracz.getX() == row && gracz.getY() == column) {
            label.setIcon(gracz.czyZjada() ? pacman1Obraz : pacman2Obraz);
            return label;
        }
        //duchy
        if(ukryci == 0) {
            for (Przeciwnik p : przeciwnicy) {
                if (p.getX() == row && p.getY() == column) {
                    label.setIcon(duchKlatki[klatka]);
                    return label;
                }
            }
        }

        //punkty
        for(Punkt punkt : punkty){
            if(punkt.getX() == row && punkt.getY() == column) {
                label.setIcon(punktObraz);
                return label;
            }
        }

        //ulepszenia
        for(Ulepszenie u : ulepszenia) {
            if(u.getX() == row && u.getY() == column) {
                if(u.getTyp().equals(TypyUlepszen.Szybkosc)){
                    label.setIcon(ulepszenie1Obraz);
                }else if(u.getTyp().equals(TypyUlepszen.Niewidka)){
                    label.setIcon(ulepszenie2Obraz);
                }else if(u.getTyp().equals(TypyUlepszen.Zycie)){
                    label.setIcon(ulepszenie3Obraz);
                }else if(u.getTyp().equals(TypyUlepszen.NieS)){
                    label.setIcon(ulepszenie4Obraz);
                }else if(u.getTyp().equals(TypyUlepszen.UsunP)){
                    label.setIcon(ulepszenie5Obraz);
                }
                return label;

            }
        }
        return label;
    }
    //zmiana klatek
    public void zmienK(){
        klatka = (klatka + 1) % 2;
    }

    public void setUkryci(int ukryci){
        this.ukryci=ukryci;
    }
}
