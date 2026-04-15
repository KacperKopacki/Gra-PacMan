import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;


public class RankingW extends JFrame {
    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> listaR = new JList<>(listModel);

    public RankingW() {
        setTitle("Ranking");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        listaR.setFont(new Font("Monospaced", Font.BOLD, 18));
        listaR.setBackground(Color.BLACK);
        listaR.setForeground(Color.MAGENTA);
        listaR.setSelectionBackground(Color.LIGHT_GRAY);
        listaR.setSelectionForeground(Color.YELLOW);
        listaR.setFixedCellHeight(30);
        JScrollPane scrollPane = new JScrollPane(listaR);
        add(scrollPane, BorderLayout.CENTER);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                new MenuC().pokazM();
            }
        });
    }

    public void ustawW(List<Wynik> wyniki){
        listModel.clear();
        int i = 1;
        for(Wynik w : wyniki){
            listModel.addElement(i++ + " " + w);
        }
    }
}
