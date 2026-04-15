import javax.swing.*;
import java.awt.*;


public class MapSelW extends JFrame {
    private final JLabel etykietaW = new JLabel("Wiersze (10 - 100) ");
    private final JLabel etykietaK = new JLabel("Kolumny (10 - 100) ");

    private final JSpinner spinerW;
    private final JSpinner spinerK;

    private final JButton przyciskS = new JButton("Start");

    public MapSelW() {
        setTitle("Wybor mapy");
        setSize(400,200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        etykietaW.setForeground(Color.MAGENTA);
        etykietaK.setForeground(Color.MAGENTA);

        SpinnerNumberModel modelW = new SpinnerNumberModel(10, 10, 100, 1);
        SpinnerNumberModel modelK = new SpinnerNumberModel(10, 10, 100, 1);

        spinerW = new JSpinner(modelW);
        spinerK = new JSpinner(modelK);

        spinerW.setForeground(Color.MAGENTA);
        spinerW.setBackground(Color.BLACK);
        spinerK.setForeground(Color.MAGENTA);
        przyciskS.setBackground(Color.BLACK);

        przyciskS.setForeground(Color.MAGENTA);
        przyciskS.setBackground(Color.BLACK);
        przyciskS.setFocusable(false);
        przyciskS.setBorder(BorderFactory.createLineBorder(Color.MAGENTA, 2));

        JPanel panel = new JPanel(new GridLayout(3,2, 10, 10));
        panel.setBackground(Color.BLACK);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.add(etykietaW);
        panel.add(etykietaK);
        panel.add(spinerW);
        panel.add(spinerK);
        panel.add(new JLabel());
        panel.add(przyciskS);
        add(panel);
    }

    public JButton getPrzyciskS() {
        return przyciskS;
    }

    public int getLW() {
        return (int)spinerW.getValue();
    }
    public int getLK() {
        return (int)spinerK.getValue();
    }
}
