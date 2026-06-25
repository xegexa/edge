package javax.microedition.lcdui;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;

public final class Display {
  private static final int LEVEL_COUNT = 21;

  private static Display instance;
  private final JFrame frame;
  private Displayable current;

  private Display() {
    frame = new JFrame("Edge");
    frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    frame.setResizable(false);
    frame.setUndecorated(true);
    // SwingJS activates the JFrame on focus return but never re-focuses the inner JPanel,
    // so key events stop reaching the canvas after the user clicks out and back in.
    frame.addWindowFocusListener(new WindowAdapter() {
      @Override
      public void windowGainedFocus(WindowEvent e) {
        if (current instanceof Canvas) {
          ((Canvas) current).requestFocus();
        }
      }
    });
    frame.addWindowListener(new WindowAdapter() {
      @Override
      public void windowActivated(WindowEvent e) {
        if (current instanceof Canvas) {
          ((Canvas) current).requestFocus();
        }
      }
    });
  }

  public void setupGameMenu(IntConsumer loadLevel, IntSupplier currentLevel1Based) {
    JMenuBar bar = new JMenuBar();
    JMenu gameMenu = new JMenu("Game");
    gameMenu.setMnemonic('G');
    JMenuItem loadItem = new JMenuItem("Load level…");
    loadItem.setMnemonic('L');
    loadItem.addActionListener(
        e -> {
          Integer[] levels = new Integer[LEVEL_COUNT];
          for (int i = 0; i < LEVEL_COUNT; i++) {
            levels[i] = i + 1;
          }
          JComboBox<Integer> combo = new JComboBox<>(levels);
          int cur = currentLevel1Based.getAsInt();
          if (cur < 1) {
            cur = 1;
          }
          if (cur > LEVEL_COUNT) {
            cur = LEVEL_COUNT;
          }
          combo.setSelectedIndex(cur - 1);
          JPanel panel = new JPanel();
          panel.add(new JLabel("Level:"));
          panel.add(combo);
          int result =
              JOptionPane.showConfirmDialog(
                  frame,
                  panel,
                  "Load level",
                  JOptionPane.OK_CANCEL_OPTION,
                  JOptionPane.PLAIN_MESSAGE);
          if (result == JOptionPane.OK_OPTION) {
            Integer lvl = (Integer) combo.getSelectedItem();
            if (lvl != null) {
              loadLevel.accept(lvl.intValue());
            }
          }
        });
    gameMenu.add(loadItem);
    bar.add(gameMenu);
    frame.setJMenuBar(bar);
    frame.pack();
    frame.setLocationRelativeTo(null);
  }

  public static Display getDisplay(javax.microedition.midlet.MIDlet m) {
    if (instance == null) {
      instance = new Display();
    }
    return instance;
  }

  public static void shutdown() {
    if (instance != null && instance.frame != null) {
      instance.frame.dispose();
      instance = null;
    }
  }

  public void setCurrent(Displayable d) {
    if (current instanceof Canvas) {
      ((Canvas) current).hideNotifyInternal();
    }
    current = d;
    frame.getContentPane().removeAll();
    if (d == null) {
      frame.pack();
      return;
    }
    if (d instanceof Canvas) {
      Canvas c = (Canvas) d;
      frame.add(c.getPanel());
      frame.pack();
      frame.setLocationRelativeTo(null);
      frame.setVisible(true);
      c.showNotifyInternal();
      c.requestFocus();
    }
  }

  public Displayable getCurrent() {
    return current;
  }

  public void callSerially(Runnable r) {
    SwingUtilities.invokeLater(r);
  }

  public void vibrate(int durationMillis) {}
}
