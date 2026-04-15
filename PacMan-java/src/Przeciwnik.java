import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Przeciwnik implements Runnable {
    private int x;
    private int y;
    private final Komorka[][] plansza;
    private boolean dziala = true;
    private final List<Ulepszenie> ulepszenia;
    private final GraW gra;
    private final Gracz gracz;

    public Przeciwnik(int x, int y, Komorka[][] plansza, List<Ulepszenie> ulepszenia, GraW gra, Gracz gracz) {
        this.x = x;
        this.y = y;
        this.plansza = plansza;
        this.ulepszenia = ulepszenia;
        this.gra = gra;
        this.gracz = gracz;
    }

    public int getX(){
        return x;
    }
    public int getY(){
        return y;
    }

    //ruchy
    private void losowyRuch(){
        List<Runnable> ruchy = new ArrayList<>();

        if(!plansza[x][y].top && x > 0){
            ruchy.add(() -> x--);
        }
        if(!plansza[x][y].left && y > 0){
            ruchy.add(() -> y--);
        }
        if(!plansza[x][y].right && y < plansza.length - 1){
            ruchy.add(() -> y++);
        }
        if(!plansza[x][y].bottom && x < plansza.length - 1){
            ruchy.add(() -> x++);
        }

        if(!ruchy.isEmpty()){
            int index = new java.util.Random().nextInt(ruchy.size());
            ruchy.get(index).run();
        }
    }


    //ruchy
    @Override
    public void run() {
        while (dziala){
            try{
                Thread.sleep(500);
            }catch(InterruptedException e){
                e.printStackTrace();
            }

            losowyRuch();

            if(x == gracz.getX() && y == gracz.getY()){
                if(!gra.czyNiesmier()) {
                    gracz.reset();
                    gra.zmniejszZycie();
                }
            }

        }
    }
    public void stop() {
        dziala = false;
    }
}
