import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Generator {
    private final int wiersze;
    private final int kolumny;
    private Komorka[][] komorki;

    public Generator(int wiersze, int kolumny) {
        this.wiersze = wiersze;
        this.kolumny = kolumny;
        this.komorki = new Komorka[wiersze][kolumny];

        for (int i = 0; i < wiersze; i++) {
            for (int j = 0; j < kolumny; j++) {
                komorki[i][j] = new Komorka();
            }
        }
        //tworzenie labiryntu
        dfsRekurencyjny(0, 0);
        //tworzenie przejsc
        przejscia((wiersze * kolumny) / 6);
    }

    //zwraca plansze
    public Komorka[][] getKomorki() {
        return komorki;
    }

    //dfs rekurencyjny tworzy nabirynt
    private void dfsRekurencyjny(int x, int y) {
        komorki[x][y].odwiedzona = true;
        int[] kierunki = {0, 1, 2, 3};
        Random rand = new Random();

        // mieszanie kierunkow
        for (int i = 0; i < kierunki.length; i++) {
            int los = rand.nextInt(kierunki.length);
            int temp = kierunki[i];
            kierunki[i] = kierunki[los];
            kierunki[los] = temp;
        }

        // przejscie w jakims kierunku
        for (int dir : kierunki) {
            int nx = x, ny = y;

            switch (dir) {
                case 0 -> nx = x - 1;
                case 1 -> ny = y + 1;
                case 2 -> nx = x + 1;
                case 3 -> ny = y - 1;
            }

            if (nx >= 0 && nx < wiersze && ny >= 0 && ny < kolumny && !komorki[nx][ny].odwiedzona) {
                if (dir == 0) {
                    komorki[x][y].top = false;
                    komorki[nx][ny].bottom = false;
                } else if (dir == 1) {
                    komorki[x][y].right = false;
                    komorki[nx][ny].left = false;
                } else if (dir == 2) {
                    komorki[x][y].bottom = false;
                    komorki[nx][ny].top = false;
                } else if (dir == 3) {
                    komorki[x][y].left = false;
                    komorki[nx][ny].right = false;
                }
                dfsRekurencyjny(nx, ny);
            }
        }
    }

    //losowe przejscia
    private void przejscia(int ile) {
        Random rand = new Random();
        int zrobione = 0;

        while (zrobione < ile) {
            int x = rand.nextInt(wiersze);
            int y = rand.nextInt(kolumny);
            int[] kierunki = {0, 1, 2, 3};

            for (int i = 0; i < kierunki.length; i++) {
                int los = rand.nextInt(kierunki.length);
                int temp = kierunki[i];
                kierunki[i] = kierunki[los];
                kierunki[los] = temp;
            }

            for (int dir : kierunki) {
                int nx = x, ny = y;

                switch (dir) {
                    case 0 -> nx = x - 1;
                    case 1 -> ny = y + 1;
                    case 2 -> nx = x + 1;
                    case 3 -> ny = y - 1;
                }

                if (nx >= 0 && nx < wiersze && ny >= 0 && ny < kolumny) {
                    if (!czyP(x, y, nx, ny)) {
                        if (dir == 0) {
                            komorki[x][y].top = false;
                            komorki[nx][ny].bottom = false;
                        } else if (dir == 1) {
                            komorki[x][y].right = false;
                            komorki[nx][ny].left = false;
                        } else if (dir == 2) {
                            komorki[x][y].bottom = false;
                            komorki[nx][ny].top = false;
                        } else if (dir == 3) {
                            komorki[x][y].left = false;
                            komorki[nx][ny].right = false;
                        }
                        zrobione++;
                        break;
                    }
                }
            }
        }
    }

    //sprawdza czy sa juz przejscia
    private boolean czyP(int x1, int y1, int x2, int y2) {
        if (x1 == x2) {
            if (y1 < y2) {
                return !komorki[x1][y1].right && !komorki[x2][y2].left;
            } else {
                return !komorki[x1][y1].left && !komorki[x2][y2].right;
            }
        } else if (y1 == y2) {
            if (x1 < x2) {
                return !komorki[x1][y1].bottom && !komorki[x2][y2].top;
            } else {
                return !komorki[x1][y1].top && !komorki[x2][y2].bottom;
            }
        }
        return false;
    }
}
