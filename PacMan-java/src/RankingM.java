import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class RankingM {
    private final List<Wynik> wyniki = new ArrayList<Wynik>();
    private final String plik = "ranking.txt";

    public RankingM() {
        wczytajP();
    }

    public void dodajWynik(Wynik wynik) {
        wyniki.add(wynik);
        sort();
        zapiszP();
    }

    public List<Wynik> getWyniki() {
        return new ArrayList<>(wyniki);
    }

    private void sort(){
        for(int i = 0; i<wyniki.size() - 1; i++){
            for(int j = i+1; j<wyniki.size(); j++){
                if(wyniki.get(j).getPunkty() > wyniki.get(i).getPunkty()){
                    Wynik temp = wyniki.get(i);
                    wyniki.set(i, wyniki.get(j));
                    wyniki.set(j, temp);
                }
            }
        }
    }

    private void zapiszP(){
        try(PrintWriter out = new PrintWriter(new FileWriter(plik))){
            for (Wynik w : wyniki) {
                out.println(w.getNazwa() + " " + w.getPunkty());
            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    private void wczytajP(){
        wyniki.clear();
        File f = new File(plik);
        if(!f.exists()){
            return;
        }
        try(BufferedReader br = new BufferedReader(new FileReader(f))){
            String line;
            while ((line = br.readLine()) != null){
                String[] split = line.split(" ");
                if(split.length == 2){
                    String nazwa = split[0];
                    int punkty = Integer.parseInt(split[1]);
                    wyniki.add(new Wynik(nazwa, punkty));
                }
            }
            sort();
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
