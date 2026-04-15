import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

//odwzorowanie planszy w Jtable
public class PlanszaM extends AbstractTableModel {

    private final int wiersze;
    private final int kolumny;
    private final Komorka[][] plansza;

    private Gracz gracz;
    private final List<Przeciwnik> przeciwnicy;
    private final List<Ulepszenie> ulepszenia;
    private final List<Punkt> punkty;

    public PlanszaM(Komorka[][] plansza, List<Przeciwnik> przeciwnicy, List<Ulepszenie> ulepszenia, List<Punkt> punkty) {
        this.plansza = plansza;
        this.wiersze = plansza.length;
        this.kolumny = plansza[0].length;
        this.przeciwnicy = przeciwnicy;
        this.ulepszenia = ulepszenia;
        this.punkty = punkty;
    }
    public void setGracz(Gracz gracz) {
        this.gracz = gracz;
    }

    @Override
    public int getRowCount() {
        return wiersze;
    }

    @Override
    public int getColumnCount() {
        return kolumny;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        if(gracz != null && gracz.getX() == rowIndex && gracz.getY() == columnIndex){
            return "G";
        }
        for(Przeciwnik p : przeciwnicy){
            if(p.getX() == rowIndex && p.getY() == columnIndex){
                return "P";
            }
        }

        for(Ulepszenie u : ulepszenia){
            if(u.getX() == rowIndex && u.getY() == columnIndex){
                return "U";
            }
        }

        for(Punkt p : punkty){
            if(p.getX() == rowIndex && p.getY() == columnIndex){
                return "p";
            }
        }
        Komorka komorka = plansza[rowIndex][columnIndex];
        StringBuilder cell = new StringBuilder();

        if(!komorka.top) cell.append("1");
        if(!komorka.bottom) cell.append("2");
        if(!komorka.right) cell.append("3");
        if(!komorka.left) cell.append("4");

        if(cell.length() == 0) return "0";

        return cell.toString();

    }

}
