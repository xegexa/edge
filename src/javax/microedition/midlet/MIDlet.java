package javax.microedition.midlet;

import java.awt.Desktop;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.jar.Attributes;
import java.util.jar.Manifest;

public abstract class MIDlet {
  private Manifest cachedManifest;

  public String getAppProperty(String key) {
    if (key == null) {
      return null;
    }
    try {
      if (cachedManifest == null) {
        InputStream in = getClass().getResourceAsStream("/META-INF/MANIFEST.MF");
        if (in != null) {
          try {
            cachedManifest = new Manifest(in);
          } finally {
            in.close();
          }
        }
      }
      if (cachedManifest != null) {
        Attributes main = cachedManifest.getMainAttributes();
        String v = main.getValue(key);
        if (v != null) {
          return v;
        }
      }
    } catch (IOException ignored) {
    }
    return System.getProperty("midlet." + key.replace('-', '_'));
  }
  protected abstract void startApp();

  protected abstract void pauseApp();

  protected abstract void destroyApp(boolean unconditional);

  protected final void notifyDestroyed() {
    javax.microedition.lcdui.Display.shutdown();
    System.exit(0);
  }

  protected final void notifyPaused() {}

  public final boolean platformRequest(String url) {
    if (url == null || url.isEmpty()) {
      return false;
    }
    try {
      if (Desktop.isDesktopSupported()) {
        Desktop d = Desktop.getDesktop();
        if (d.isSupported(Desktop.Action.BROWSE)) {
          d.browse(new URI(url));
          return true;
        }
      }
    } catch (Exception ignored) {
    }
    return false;
  }
}
