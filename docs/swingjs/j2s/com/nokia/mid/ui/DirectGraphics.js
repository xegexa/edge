(function(){var P$=Clazz.newPackage("com.nokia.mid.ui"),I$=[[0,'javax.microedition.lcdui.Graphics']],I$0=I$[0],$I$=function(i,n){return((i=(I$[i]||(I$[i]=Clazz.load(I$0[i])))),!n&&i.$load$&&Clazz.load(i,2),i)};
/*c*/var C$=Clazz.newClass(P$, "DirectGraphics", null, 'javax.microedition.lcdui.Graphics');

C$.$clinit$=2;

Clazz.newMeth(C$, '$init$', function () {
},1);

Clazz.newMeth(C$, 'c$$java_awt_Graphics2D',  function (g2d) {
;C$.superclazz.c$$java_awt_Graphics2D$Z.apply(this,[g2d, false]);C$.$init$.apply(this);
}, 1);

Clazz.newMeth(C$, 'drawImage$javax_microedition_lcdui_Image$I$I$I$I',  function (img, x, y, anchor, transform) {
var w=img.buf.getWidth$();
var h=img.buf.getHeight$();
var flipHorizontal=(transform & 8192) != 0;
var flipVertical=(transform & 16384) != 0;
var rot=transform;
if (flipVertical) {
rot-=16384;
}if (flipHorizontal) {
rot-=8192;
}var rw=(rot == 90 || rot == 270 ) ? h : w;
var rh=(rot == 90 || rot == 270 ) ? w : h;
var tl=$I$(1).anchorTopLeft$I$I$I$I$I(x, y, rw, rh, anchor);
var ax=tl[0];
var ay=tl[1];
var cx=ax + rw / 2.0;
var cy=ay + rh / 2.0;
var old=this.g2d.getTransform$();
try {
this.g2d.translate$D$D(cx, cy);
this.g2d.rotate$D(Math.toRadians(rot));
if (flipVertical) {
this.g2d.scale$D$D(1, -1);
}if (flipHorizontal) {
this.g2d.scale$D$D(-1, 1);
}this.g2d.translate$D$D(-w / 2.0, -h / 2.0);
this.g2d.drawImage$java_awt_Image$I$I$java_awt_image_ImageObserver(img.buf, 0, 0, null);
} finally {
this.g2d.setTransform$java_awt_geom_AffineTransform(old);
}
});

Clazz.newMeth(C$);
})();
;Clazz.setTVer('3.3.1-v5');//Created 2026-06-24 21:53:17 Java2ScriptVisitor version 3.3.1-v5 net.sf.j2s.core.jar version 3.3.1-v5
