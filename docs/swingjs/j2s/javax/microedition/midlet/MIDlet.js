(function(){var P$=Clazz.newPackage("javax.microedition.midlet"),I$=[[0,'java.util.jar.Manifest','javax.microedition.lcdui.Display','java.awt.Desktop',['java.awt.Desktop','.Action'],'java.net.URI']],I$0=I$[0],$I$=function(i,n){return((i=(I$[i]||(I$[i]=Clazz.load(I$0[i])))),!n&&i.$load$&&Clazz.load(i,2),i)};
/*c*/var C$=Clazz.newClass(P$, "MIDlet");

C$.$clinit$=2;

Clazz.newMeth(C$, '$init$', function () {
},1);

C$.$fields$=[['O',['cachedManifest','java.util.jar.Manifest']]]

Clazz.newMeth(C$, 'getAppProperty$S',  function (key) {
if (key == null ) {
return null;
}try {
if (this.cachedManifest == null ) {
var $in=this.getClass$().getResourceAsStream$S("/META-INF/MANIFEST.MF");
if ($in != null ) {
try {
this.cachedManifest=Clazz.new_($I$(1,1).c$$java_io_InputStream,[$in]);
} finally {
$in.close$();
}
}}if (this.cachedManifest != null ) {
var main=this.cachedManifest.getMainAttributes$();
var v=main.getValue$S(key);
if (v != null ) {
return v;
}}} catch (ignored) {
if (Clazz.exceptionOf(ignored,"java.io.IOException")){
} else {
throw ignored;
}
}
return System.getProperty$S("midlet." + key.replace$C$C("-", "_"));
});

Clazz.newMeth(C$, 'notifyDestroyed$',  function () {
$I$(2).shutdown$();
System.exit$I(0);
});

Clazz.newMeth(C$, 'notifyPaused$',  function () {
});

Clazz.newMeth(C$, 'platformRequest$S',  function (url) {
if (url == null  || url.isEmpty$() ) {
return false;
}try {
if ($I$(3).isDesktopSupported$()) {
var d=$I$(3).getDesktop$();
if (d.isSupported$java_awt_Desktop_Action($I$(4).BROWSE)) {
d.browse$java_net_URI(Clazz.new_($I$(5,1).c$$S,[url]));
return true;
}}} catch (ignored) {
if (Clazz.exceptionOf(ignored,"Exception")){
} else {
throw ignored;
}
}
return false;
});

Clazz.newMeth(C$);
})();
;Clazz.setTVer('3.3.1-v5');//Created 2026-06-24 21:53:17 Java2ScriptVisitor version 3.3.1-v5 net.sf.j2s.core.jar version 3.3.1-v5
