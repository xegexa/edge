package edge;
import javax.swing.SwingUtilities;

public class Edge {
  public static void main(String[] args) {
    SwingUtilities.invokeLater(
        () -> {
          CGame game = new CGame();
          game.startApp();
        });
  }
}
