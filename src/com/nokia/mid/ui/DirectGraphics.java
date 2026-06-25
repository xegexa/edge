package com.nokia.mid.ui;

import java.awt.geom.AffineTransform;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class DirectGraphics extends Graphics {
  DirectGraphics(java.awt.Graphics2D g2d) {
    super(g2d, false);
  }

  public void drawImage(Image img, int x, int y, int anchor, int transform) {
    int w = img.buf.getWidth();
    int h = img.buf.getHeight();
    // Nokia UI: FLIP_HORIZONTAL = 0x2000, FLIP_VERTICAL = 0x4000 (see DirectGraphics javadoc)
    boolean flipHorizontal = (transform & 0x2000) != 0;
    boolean flipVertical = (transform & 0x4000) != 0;
    int rot = transform;
    if (flipVertical) {
      rot -= 0x4000;
    }
    if (flipHorizontal) {
      rot -= 0x2000;
    }
    // Axis-aligned bounds after rotation (flips do not change size); anchor is applied after
    // manipulation, so the rotation center must use these dimensions.
    int rw = (rot == 90 || rot == 270) ? h : w;
    int rh = (rot == 90 || rot == 270) ? w : h;
    int[] tl = Graphics.anchorTopLeft(x, y, rw, rh, anchor);
    double ax = tl[0];
    double ay = tl[1];
    double cx = ax + rw / 2.0;
    double cy = ay + rh / 2.0;
    AffineTransform old = g2d.getTransform();
    try {
      // Concatenate as translate → rotate → flips → center offset. (Ordering flips before
      // rotate matches Nokia’s math on paper but does not match Graphics2D’s post-multiply
      // stack and regressed several sprites including the horizontal large ring.)
      g2d.translate(cx, cy);
      g2d.rotate(Math.toRadians(rot));
      if (flipVertical) {
        g2d.scale(1, -1);
      }
      if (flipHorizontal) {
        g2d.scale(-1, 1);
      }
      g2d.translate(-w / 2.0, -h / 2.0);
      g2d.drawImage(img.buf, 0, 0, null);
    } finally {
      g2d.setTransform(old);
    }
  }
}
