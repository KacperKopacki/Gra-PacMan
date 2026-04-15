import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;


public class MenuW extends JFrame {

    private final JButton nowaGra = new JButton("New Game");
    private final JButton wyniki = new JButton("High Scores");
    private final JButton exit = new JButton("Exit");

    public MenuW() {
        setTitle("PacMan");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(Color.BLACK);

        ImageIcon pacman = new ImageIcon(Obrazy.pacman1.getScaledInstance(150, 150, Image.SCALE_SMOOTH));
        JLabel pacmanLabel = new JLabel(pacman);
        pacmanLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.setBackground(Color.BLACK);
        Font czcionka = new Font("Monospaced", Font.BOLD, 20);
        List<JButton> buttons = List.of(nowaGra, wyniki, exit);

        for(JButton button : buttons) {
            button.setFont(czcionka);
            button.setBackground(Color.BLACK);
            button.setForeground(Color.MAGENTA);
            button.setFocusPainted(false);
            button.setBorder(BorderFactory.createLineBorder(Color.MAGENTA, 2));
            panel.add(button);
        }
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(Color.BLACK);
        main.add(pacmanLabel, BorderLayout.NORTH);
        main.add(panel, BorderLayout.CENTER);
        add(main);
    }

    public JButton getNowaGra() {
        return nowaGra;
    }
    public JButton getWyniki() {
        return wyniki;
    }
    public JButton getExit() {
        return exit;
    }

}
