package com.nokia.mid.ui;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class DirectUtils {
  private DirectUtils() {}

  public static DirectGraphics getDirectGraphics(Graphics g) {
    return new DirectGraphics(g.g2d);
  }

  public static Image createImage(int width, int height, int argb) {
    if (argb == -1) {
      BufferedImage b = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
      Graphics2D g = b.createGraphics();
      g.setComposite(AlphaComposite.Clear);
      g.fillRect(0, 0, width, height);
      g.dispose();
      return Image.fromBufferedImage(b);
    }
    BufferedImage b = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
    Graphics2D g = b.createGraphics();
    g.setColor(new Color(argb & 0xFFFFFF));
    g.fillRect(0, 0, width, height);
    g.dispose();
    return Image.fromBufferedImage(b);
  }
}
