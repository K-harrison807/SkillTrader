import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/** Application entry point for Campus SkillTrader. */
public class Skilltrader {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override public void run() {
                try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
                catch (Exception ignored) { }
                new CampusSkillTrader().setVisible(true);
            }
        });
    }
}
