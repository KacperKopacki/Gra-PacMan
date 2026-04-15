public class Gracz {

    private int x;
    private int y;

    private final Komorka[][] plansza;
    private boolean zjadaPuntk = false;

    public Gracz(int x, int y, Komorka[][] plansza) {
        this.x = x;
        this.y = y;
        this.plansza = plansza;
    }

    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }

    //ruchy normalne
    public void ruchG(){
        if(!plansza[x][y].top && x > 0){
            x--;
        }
    }

    public void ruchD(){
        if(!plansza[x][y].bottom && x < plansza.length - 1){
            x++;
        }
    }

    public void ruchL(){
        if(!plansza[x][y].left && y > 0){
            y--;
        }
    }

    public void ruchP(){
        if(!plansza[x][y].right && y < plansza[0].length - 1){
            y++;
        }
    }

    //ruchy do umiejetnosci
    public void ruchGN(){
        x--;
    }

    public void ruchDN(){
        x++;
    }

    public void ruchLN(){
        y--;
    }

    public void ruchPN(){
        y++;
    }

    //reset pozycji
    public void reset(){
        this.x = 0;
        this.y = 0;
    }

    public boolean czyZjada(){
        return zjadaPuntk;
    }

    //zjadanie punktu
    public void zjadlPunkt(){
        zjadaPuntk = true;
        new Thread(() -> {
            try{
                Thread.sleep(200);
            }catch(InterruptedException e){
                e.printStackTrace();
            }
            zjadaPuntk = false;
        }).start();
    }
}
