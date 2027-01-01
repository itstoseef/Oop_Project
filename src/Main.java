import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
import java.awt.BorderLayout;
import java.awt.GraphicsEnvironment;

public class Main {
    public static void main(String[] args) {
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("UniVerse requires a graphical desktop to open its window.");
            return;
        }
        SwingUtilities.invokeLater(Main::openWindow);
    }

    private static void openWindow() {
        JFrame frame = new JFrame("UniVerse");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        JPanel content = new JPanel(new BorderLayout(0, 12));
        content.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        JLabel title = new JLabel("UniVerse");
        title.setFont(title.getFont().deriveFont(26f));
        content.add(title, BorderLayout.NORTH);
        content.add(new JLabel("Smart University Students Services Management System"), BorderLayout.CENTER);
        content.add(new JLabel("Foundation build — account screens are planned for the next phase."), BorderLayout.SOUTH);
        frame.setContentPane(content);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
