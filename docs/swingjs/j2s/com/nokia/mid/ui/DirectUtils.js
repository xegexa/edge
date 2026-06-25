(function(){var P$=Clazz.newPackage("com.nokia.mid.ui"),I$=[[0,'com.nokia.mid.ui.DirectGraphics','java.awt.image.BufferedImage','java.awt.AlphaComposite','javax.microedition.lcdui.Image','java.awt.Color']],I$0=I$[0],$I$=function(i,n){return((i=(I$[i]||(I$[i]=Clazz.load(I$0[i])))),!n&&i.$load$&&Clazz.load(i,2),i)};
/*c*/var C$=Clazz.newClass(P$, "DirectUtils");

C$.$clinit$=2;

Clazz.newMeth(C$, '$init$', function () {
},1);

Clazz.newMeth(C$, 'c$',  function () {
;C$.$init$.apply(this);
}, 1);

Clazz.newMeth(C$, 'getDirectGraphics$javax_microedition_lcdui_Graphics',  function (g) {
return Clazz.new_($I$(1,1).c$$java_awt_Graphics2D,[g.g2d]);
}, 1);

Clazz.newMeth(C$, 'createImage$I$I$I',  function (width, height, argb) {
if (argb == -1) {
var b=Clazz.new_($I$(2,1).c$$I$I$I,[width, height, 2]);
var g=b.createGraphics$();
g.setComposite$java_awt_Composite($I$(3).Clear);
g.fillRect$I$I$I$I(0, 0, width, height);
g.dispose$();
return $I$(4).fromBufferedImage$java_awt_image_BufferedImage(b);
}var b=Clazz.new_($I$(2,1).c$$I$I$I,[width, height, 1]);
var g=b.createGraphics$();
g.setColor$java_awt_Color(Clazz.new_($I$(5,1).c$$I,[argb & 16777215]));
g.fillRect$I$I$I$I(0, 0, width, height);
g.dispose$();
return $I$(4).fromBufferedImage$java_awt_image_BufferedImage(b);
}, 1);
})();
;Clazz.setTVer('3.3.1-v5');//Created 2026-06-24 21:53:17 Java2ScriptVisitor version 3.3.1-v5 net.sf.j2s.core.jar version 3.3.1-v5
