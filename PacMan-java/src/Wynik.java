import java.io.Serializable;

public class Wynik implements Serializable {
    private String nazwa;
    private int punkty;

    public Wynik(String nazwa, int punkty) {
        this.nazwa = nazwa;
        this.punkty = punkty;
    }

    public String getNazwa() {
        return nazwa;
    }
    public int getPunkty() {
        return punkty;
    }

    public String toString() {
        return nazwa + " " + punkty + " punktow";
    }
}
