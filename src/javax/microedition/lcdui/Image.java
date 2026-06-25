package javax.microedition.lcdui;

import java.awt.AlphaComposite;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;

public class Image {
  public final BufferedImage buf;
  private final int logicalW;
  private final int logicalH;

  private Image(BufferedImage buf) {
    this(buf, -1, -1);
  }

  private Image(BufferedImage buf, int logicalW, int logicalH) {
    this.buf = buf;
    this.logicalW = logicalW;
    this.logicalH = logicalH;
  }

  public static Image fromBufferedImage(BufferedImage buf) {
    return new Image(toArgb(buf));
  }

  public static Image fromBufferedImage(BufferedImage buf, int logicalW, int logicalH) {
    return new Image(toArgb(buf), logicalW, logicalH);
  }

  public static Image createImage(byte[] data, int offset, int len) {
    try {
      BufferedImage bi = ImageIO.read(new ByteArrayInputStream(data, offset, len));
      if (bi == null) {
        throw new IllegalArgumentException("bad image");
      }
      bi = toArgb(bi);
      return new Image(bi);
    } catch (IOException e) {
      throw new IllegalArgumentException(e);
    }
  }

  /** Normalize to INT_ARGB so alpha and indexed PNGs blend correctly with SrcOver. */
  static BufferedImage toArgb(BufferedImage src) {
    if (src.getType() == BufferedImage.TYPE_INT_ARGB || src.getType() == BufferedImage.TYPE_INT_ARGB_PRE) {
      return src;
    }
    BufferedImage dst =
        new BufferedImage(src.getWidth(), src.getHeight(), BufferedImage.TYPE_INT_ARGB);
    Graphics2D g = dst.createGraphics();
    g.setComposite(java.awt.AlphaComposite.Src);
    g.drawImage(src, 0, 0, null);
    g.dispose();
    return dst;
  }

  public static Image createImage(int width, int height) {
    BufferedImage bi = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
    return new Image(bi);
  }

  /**
   * Loads an image from {@code /assets/} only (project {@code src/assets}). Callers may pass
   * {@code /frame_0.png} or {@code /assets/frame_0.png}; both resolve under {@code /assets/}.
   * If the file is missing or invalid, returns a 1×1 placeholder.
   */
  public static Image createImage(String path) {
    String p = path.startsWith("/") ? path : "/" + path;
    InputStream in =
        p.startsWith("/assets/")
            ? Image.class.getResourceAsStream(p)
            : Image.class.getResourceAsStream(
                "/assets/" + (p.startsWith("/") ? p.substring(1) : p));
    if (in == null) {
      return createImage(1, 1);
    }
    try {
      BufferedImage bi = ImageIO.read(in);
      if (bi == null) {
        return createImage(1, 1);
      }
      return new Image(toArgb(bi));
    } catch (IOException e) {
      return createImage(1, 1);
    } finally {
      try {
        in.close();
      } catch (IOException ignored) {
      }
    }
  }

  public static Image createImage(Image source) {
    int rw = source.buf.getWidth();
    int rh = source.buf.getHeight();
    BufferedImage bi = new BufferedImage(rw, rh, BufferedImage.TYPE_INT_ARGB);
    Graphics2D g = bi.createGraphics();
    g.drawImage(source.buf, 0, 0, null);
    g.dispose();
    return new Image(bi, source.logicalW, source.logicalH);
  }

  public int getWidth() {
    return logicalW >= 0 ? logicalW : buf.getWidth();
  }

  public int getHeight() {
    return logicalH >= 0 ? logicalH : buf.getHeight();
  }

  public Graphics getGraphics() {
    Graphics2D g2 = buf.createGraphics();
    return new Graphics(g2, true);
  }

  public void getRGB(int[] rgbData, int offset, int scanlength, int x, int y, int width, int height) {
    buf.getRGB(x, y, width, height, rgbData, offset, scanlength);
  }
}
