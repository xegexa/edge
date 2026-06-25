package javax.microedition.lcdui;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.AlphaComposite;
import java.awt.image.BufferedImage;
public class Graphics {
  public static final int HCENTER = 1;
  public static final int VCENTER = 2;
  public static final int LEFT = 4;
  public static final int RIGHT = 8;
  public static final int TOP = 16;
  public static final int BOTTOM = 32;
  public static final int BASELINE = 64;

  public final Graphics2D g2d;
  private final boolean disposeG2d;
  private Font font;

  public Graphics(Graphics2D g2d, boolean disposeG2d) {
    this.g2d = g2d;
    this.disposeG2d = disposeG2d;
    this.font = Font.getDefaultFont();
    g2d.setFont(font.getAwtFont());
    g2d.setComposite(AlphaComposite.SrcOver);
    g2d.setRenderingHint(
        RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
    g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_SPEED);
    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
  }

  public void dispose() {
    if (disposeG2d) {
      g2d.dispose();
    }
  }

  public void setColor(int rgb) {
    g2d.setColor(new Color((rgb >> 16) & 0xFF, (rgb >> 8) & 0xFF, rgb & 0xFF));
  }

  public void setColor(int r, int gg, int bb) {
    g2d.setColor(new Color(r & 0xFF, gg & 0xFF, bb & 0xFF));
  }

  public void setGrayScale(int gray) {
    int g = Math.max(0, Math.min(255, gray));
    g2d.setColor(new Color(g, g, g));
  }

  public int getColor() {
    Color c = g2d.getColor();
    return (c.getRed() << 16) | (c.getGreen() << 8) | c.getBlue();
  }

  public void setFont(Font f) {
    this.font = f;
    g2d.setFont(f.getAwtFont());
  }

  public Font getFont() {
    return font;
  }

  private static final int DEFAULT_W = 176;
  private static final int DEFAULT_H = 220;

  private Rectangle clipBounds() {
    Rectangle r = g2d.getClipBounds();
    if (r == null) {
      return new Rectangle(0, 0, DEFAULT_W, DEFAULT_H);
    }
    return r;
  }

  public int getClipX() {
    return clipBounds().x;
  }

  public int getClipY() {
    return clipBounds().y;
  }

  public int getClipWidth() {
    return clipBounds().width;
  }

  public int getClipHeight() {
    return clipBounds().height;
  }

  public void setClip(int x, int y, int width, int height) {
    g2d.setClip(x, y, width, height);
  }

  public void clipRect(int x, int y, int width, int height) {
    g2d.clipRect(x, y, width, height);
  }

  public void translate(int dx, int dy) {
    g2d.translate(dx, dy);
  }

  public void fillRect(int x, int y, int w, int h) {
    g2d.fillRect(x, y, w, h);
  }

  public void drawRect(int x, int y, int w, int h) {
    g2d.drawRect(x, y, w, h);
  }

  public void fillRoundRect(int x, int y, int w, int h, int aw, int ah) {
    g2d.fillRoundRect(x, y, w, h, aw, ah);
  }

  public void drawRoundRect(int x, int y, int w, int h, int aw, int ah) {
    g2d.drawRoundRect(x, y, w, h, aw, ah);
  }

  public void drawLine(int x1, int y1, int x2, int y2) {
    g2d.drawLine(x1, y1, x2, y2);
  }

  public void drawImage(Image img, int x, int y, int anchor) {
    int w = img.getWidth();
    int h = img.getHeight();
    int[] tl = anchorTopLeft(x, y, w, h, anchor);
    int rw = img.buf.getWidth();
    int rh = img.buf.getHeight();
    if (rw == w && rh == h) {
      g2d.drawImage(img.buf, tl[0], tl[1], null);
    } else {
      g2d.drawImage(img.buf, tl[0], tl[1], tl[0] + w, tl[1] + h, 0, 0, rw, rh, null);
    }
  }

  public static int[] anchorTopLeft(int x, int y, int w, int h, int anchor) {
    int left = x;
    int top = y;
    if ((anchor & LEFT) != 0) {
      left = x;
    } else if ((anchor & HCENTER) != 0) {
      left = x - w / 2;
    } else if ((anchor & RIGHT) != 0) {
      left = x - w;
    }
    if ((anchor & TOP) != 0) {
      top = y;
    } else if ((anchor & VCENTER) != 0) {
      top = y - h / 2;
    } else if ((anchor & BOTTOM) != 0) {
      top = y - h;
    } else if ((anchor & BASELINE) != 0) {
      top = y;
    }
    return new int[] {left, top};
  }

  public void drawString(String str, int x, int y, int anchor) {
    if (str == null) {
      return;
    }
    java.awt.FontMetrics fm = g2d.getFontMetrics();
    int sw = fm.stringWidth(str);
    int sh = fm.getHeight();
    int ascent = fm.getAscent();
    int bx = x;
    int by = y;
    if ((anchor & LEFT) != 0) {
      bx = x;
    } else if ((anchor & HCENTER) != 0) {
      bx = x - sw / 2;
    } else if ((anchor & RIGHT) != 0) {
      bx = x - sw;
    }
    if ((anchor & TOP) != 0) {
      by = y + ascent;
    } else if ((anchor & VCENTER) != 0) {
      by = y + ascent - sh / 2;
    } else if ((anchor & BOTTOM) != 0) {
      by = y - (sh - ascent);
    } else if ((anchor & BASELINE) != 0) {
      by = y;
    } else {
      by = y + ascent;
    }
    g2d.drawString(str, bx, by);
  }

  public void drawSubstring(String str, int offset, int len, int x, int y, int anchor) {
    if (str == null || offset < 0 || len < 0 || offset + len > str.length()) {
      return;
    }
    drawString(str.substring(offset, offset + len), x, y, anchor);
  }

  public void fillTriangle(int x1, int y1, int x2, int y2, int x3, int y3) {
    int[] xs = {x1, x2, x3};
    int[] ys = {y1, y2, y3};
    g2d.fillPolygon(xs, ys, 3);
  }

  public void drawRGB(
      int[] rgbData, int offset, int scanlength, int x, int y, int width, int height, boolean processAlpha) {
    if (rgbData == null || width <= 0 || height <= 0) {
      return;
    }
    BufferedImage tmp =
        new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
    tmp.setRGB(0, 0, width, height, rgbData, offset, scanlength);
    g2d.drawImage(tmp, x, y, null);
  }

  public void drawRegion(
      Image src, int sx, int sy, int sw, int sh, int transform, int dx, int dy, int anchor) {
    if (src == null || sw <= 0 || sh <= 0) {
      return;
    }
    int rw = sw;
    int rh = sh;
    int[] tl = anchorTopLeft(dx, dy, rw, rh, anchor);
    if (transform == 0) {
      g2d.drawImage(src.buf, tl[0], tl[1], tl[0] + rw, tl[1] + rh, sx, sy, sx + sw, sy + sh, null);
    } else {
      g2d.drawImage(src.buf, tl[0], tl[1], tl[0] + rw, tl[1] + rh, sx, sy, sx + sw, sy + sh, null);
    }
  }
}
