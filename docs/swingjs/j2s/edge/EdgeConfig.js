(function(){var P$=Clazz.newPackage("edge"),I$=[[0,'edge.CGame','StringBuffer','java.util.Hashtable','javax.microedition.media.Player','javax.microedition.media.Manager','javax.microedition.lcdui.Font']],I$0=I$[0],$I$=function(i,n,m){return m?$I$(i)[n].apply(null,m):((i=(I$[i]||(I$[i]=Clazz.load(I$0[i])))),!n&&i.$load$&&Clazz.load(i,2),i)};
/*c*/var C$=Clazz.newClass(P$, "EdgeConfig");

C$.$clinit$=2;

Clazz.newMeth(C$, '$init$', function () {
},1);

C$.$fields$=[[]
,['Z',['f16a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z','A','B','C','D','E','F','G','H','I','K','L','M','N','O','P','J','Q','R'],'I',['f17b','f18c','f19d','f20e','f21f','f22g','f23h','f24i','f25j','f26k','f27l','f28m','a','f31n','f37o'],'J',['f39b','f40a'],'S',['f14a'],'O',['f15a','java.util.Hashtable','f33a','javax.microedition.media.Player[]','f34a','String[]','+f35b','f36a','boolean[]','f29a','int[][]','f30a','int[]','+f32b','f38c','String[]']]]

Clazz.newMeth(C$, 'a$I$I',  function (i2, i3) {
var strM12a;
return (C$.f15a == null  || (strM12a=C$.m12a$I$I(i2, i3)) == null   || strM12a.equals$O("") ) ? false : true;
}, 1);

Clazz.newMeth(C$, 'm11a$I$I',  function (i2, i3) {
var strM12a;
if (C$.f15a == null  || (strM12a=C$.m12a$I$I(i2, i3)) == null   || strM12a.equals$O("") ) {
return -999;
}return Integer.valueOf$S(strM12a).intValue$();
}, 1);

Clazz.newMeth(C$, 'm12a$I$I',  function (i2, i3) {
if (C$.f15a == null ) {
return null;
}if (C$.a != i2) {
C$.f14a=C$.f15a.get$O( new Integer(i2));
if (C$.f14a == null ) {
C$.a=-1;
return null;
}C$.a=i2;
}return C$.a$S$I$C(C$.f14a, i3, ",");
}, 1);

Clazz.newMeth(C$, 'a$S$I$C',  function (str, i2, c2) {
var iIndexOf=-1;
for (var i3=0; i3 < i2; i3++) {
iIndexOf=str.indexOf$I$I(c2, iIndexOf + 1);
if (iIndexOf == -1) {
return null;
}}
var iIndexOf2=str.indexOf$I$I(c2, iIndexOf + 1);
return iIndexOf2 == -1 ? str.substring$I(iIndexOf + 1).trim$() : str.substring$I$I(iIndexOf + 1, iIndexOf2).trim$();
}, 1);

Clazz.newMeth(C$, 'a$I',  function (i2) {
var i3;
var i4=0;
do {
i3=i4;
++i4;
} while (C$.m12a$I$I(i2, i3) != null );
return i4 - 1;
}, 1);

Clazz.newMeth(C$, 'a$',  function () {
System.out.println$S("processInfVariables");
C$.f16a=C$.a$I$I(1, 0);
C$.b=C$.a$I$I(2, 0);
C$.f17b=C$.m11a$I$I(2, 1);
C$.c=C$.a$I$I(3, 0);
C$.d=C$.a$I$I(11, 0);
C$.f18c=C$.m11a$I$I(11, 1);
C$.e=C$.a$I$I(12, 0);
C$.f=C$.a$I$I(13, 0);
C$.g=C$.a$I$I(21, 0);
C$.f19d=C$.m11a$I$I(21, 1);
C$.f20e=C$.m11a$I$I(21, 2);
C$.h=C$.a$I$I(23, 0);
C$.f21f=C$.m11a$I$I(23, 1);
C$.i=C$.a$I$I(41, 0);
if (C$.i) {
for (var i2=0; i2 < C$.f29a.length; i2++) {
var strM12a=C$.m12a$I$I(41, i2 + 1);
if (strM12a != null ) {
var i3=0;
while (C$.a$S$I$C(strM12a, i3, ":") != null ){
++i3;
}
if (i3 > 0) {
C$.f29a[i2]=Clazz.array(Integer.TYPE, [i3]);
for (var i4=0; i4 < C$.f29a[i2].length; i4++) {
try {
C$.f29a[i2][i4]=Integer.parseInt$S(C$.a$S$I$C(strM12a, i4, ":"));
} catch (e2) {
if (Clazz.exceptionOf(e2,"NumberFormatException")){
C$.f29a[i2][i4]=-999;
} else {
throw e2;
}
}
}
}}}
}if (C$.a$I$I(228, 0)) {
var iA=C$.a$I(228);
C$.f30a=Clazz.array(Integer.TYPE, [iA]);
for (var i5=0; i5 < iA; i5++) {
C$.f30a[i5]=C$.m11a$I$I(228, 1 + i5);
}
}C$.j=C$.a$I$I(42, 0);
C$.k=C$.a$I$I(60, 0);
C$.l=C$.a$I$I(61, 0);
C$.f22g=C$.m11a$I$I(61, 1);
C$.m=C$.a$I$I(63, 0);
C$.f23h=C$.m11a$I$I(63, 1);
C$.n=C$.a$I$I(68, 0);
C$.f24i=C$.m11a$I$I(68, 1);
C$.f25j=C$.m11a$I$I(68, 2);
C$.f26k=C$.m11a$I$I(68, 3);
C$.f27l=C$.m11a$I$I(68, 4);
C$.o=C$.a$I$I(73, 0);
C$.p=C$.a$I$I(74, 0);
C$.f28m=C$.m11a$I$I(74, 1);
C$.q=C$.a$I$I(76, 0);
C$.r=C$.a$I$I(77, 0);
C$.s=C$.a$I$I(78, 0);
C$.t=C$.a$I$I(79, 0);
C$.u=C$.a$I$I(80, 0);
C$.v=C$.a$I$I(81, 0);
C$.w=C$.a$I$I(82, 0);
C$.x=C$.a$I$I(83, 0);
C$.y=C$.a$I$I(102, 0);
C$.D=C$.a$I$I(201, 0);
C$.E=C$.a$I$I(202, 0);
C$.G=C$.a$I$I(203, 0);
C$.F=C$.a$I$I(227, 0);
C$.z=C$.a$I$I(131, 0);
C$.A=C$.m11a$I$I(131, 1) == 1;
C$.B=C$.m11a$I$I(131, 1) == 2;
C$.C=C$.m11a$I$I(131, 1) == 3;
C$.I=C$.a$I$I(208, 0);
C$.J=C$.a$I$I(241, 0);
C$.f31n=C$.m11a$I$I(248, 0);
if (C$.f31n == -999) {
C$.f31n=4096;
}C$.K=C$.a$I$I(247, 0);
C$.L=C$.a$I$I(225, 0);
C$.M=C$.a$I$I(249, 0);
C$.N=C$.a$I$I(250, 0);
C$.O=C$.a$I$I(251, 0);
C$.P=C$.a$I$I(252, 0);
C$.H=C$.a$I$I(245, 0);
C$.J=true;
}, 1);

Clazz.newMeth(C$, 'm13a$',  function () {
System.out.println$S("[Edge load] boxal.inf (game configuration)");
try {
var resourceAsStream=Clazz.getClass($I$(1)).getResourceAsStream$S("/assets/boxal.inf");
if (resourceAsStream == null ) {
System.out.println$S("no stream");
return false;
}try {
var stringBuffer=Clazz.new_($I$(2,1));
C$.f15a=Clazz.new_($I$(3,1));
while (true){
var i2=resourceAsStream.read$();
if (i2 == -1) {
resourceAsStream.close$();
C$.a$();
C$.f15a=null;
return true;
}var c2=String.fromCharCode(i2);
if (c2 == "\n") {
var string=stringBuffer.toString();
var iIndexOf=string.indexOf$I(44);
if (iIndexOf == -1) {
iIndexOf=string.length$() - 1;
}C$.f15a.put$O$O( new Integer(Integer.parseInt$S(string.substring$I$I(0, iIndexOf))), string);
stringBuffer.delete$I$I(0, stringBuffer.length$());
} else {
stringBuffer.append$C(c2);
}}
} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
System.out.println$S(e2.toString());
return false;
} else {
throw e2;
}
}
} catch (e3) {
if (Clazz.exceptionOf(e3,"Exception")){
System.out.println$S(e3.toString());
return false;
} else {
throw e3;
}
}
}, 1);

Clazz.newMeth(C$, 'a$SA$ZA',  function (strArr, zArr) {
try {
C$.f34a=strArr;
C$.f36a=zArr;
for (var i2=0; i2 < C$.f34a.length; i2++) {
if (C$.f34a[i2] != null  && C$.f34a[i2].length$() < 1 ) {
C$.f34a[i2]=null;
}if (C$.f34a[i2] != null  && C$.f34a[i2].charAt$I(0) != "/" ) {
C$.f34a[i2]=Clazz.new_($I$(2,1)).append$S("/").append$S(C$.f34a[i2]).toString();
}}
if (C$.n) {
return;
}C$.f35b=Clazz.array(String, [C$.f34a.length]);
var i3=C$.f23h - 1;
for (var i4=0; i4 < C$.f35b.length; i4++) {
if (C$.f34a[i4] != null ) {
var lowerCase=C$.f34a[i4].toLowerCase$();
for (var i5=0; i5 < (C$.f38c.length/2|0); i5++) {
var iIndexOf=lowerCase.indexOf$S(C$.f38c[i5 * 2]);
if (iIndexOf > -1) {
if (C$.f36a == null  || !C$.f36a[i4]  || i3 >= 3  || !C$.m ) {
C$.f35b[i4]=C$.f38c[(i5 * 2) + 1];
} else {
C$.f34a[i4]=Clazz.new_($I$(2,1)).append$S(C$.f34a[i4].substring$I$I(0, iIndexOf)).append$S(C$.f38c[i3 * 2]).toString();
C$.f35b[i4]=C$.f38c[(i3 * 2) + 1];
}}}
}}
if (C$.u) {
C$.f33a=Clazz.array($I$(4), [1]);
} else {
C$.f33a=Clazz.array($I$(4), [C$.f34a.length]);
for (var i6=0; i6 < C$.f33a.length; i6++) {
C$.b$I(i6);
}
}} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
System.out.println$S(Clazz.new_($I$(2,1)).append$S("sound error").append$S(e2.toString()).toString());
} else {
throw e2;
}
}
}, 1);

Clazz.newMeth(C$, 'b$I',  function (i2) {
var i3=i2;
if (C$.n) {
return;
}if (C$.u) {
i3=0;
}if (C$.f34a[i2] == null ) {
return;
}try {
C$.f33a[i3]=$I$(5,"createPlayer$java_io_InputStream$S",[C$.a$S(C$.f34a[i2]), C$.f35b[i2]]);
} catch (th) {
System.out.println$S(Clazz.new_($I$(2,1)).append$S("unable to load ").append$S(C$.f34a[i2]).append$S("mime ").append$S(C$.f35b[i2]).toString());
}
}, 1);

Clazz.newMeth(C$, 'a$I$I$I',  function (i2, i3, i4) {
if (i2 > C$.f25j) {
i2=C$.f25j;
}if (i2 < C$.f24i) {
i2=C$.f24i;
}if (i3 < C$.f26k) {
i3=C$.f26k;
}if (i4 > C$.f27l) {
i4=C$.f27l;
}try {
$I$(5).playTone$I$I$I(i2, i3, i4);
} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
} else {
throw e2;
}
}
}, 1);

Clazz.newMeth(C$, 'm14a$I$I',  function (i2, i3) {
if (i2 < 0) {
return;
}try {
if (C$.n) {
if (i2 % 2 == 1) {
C$.a$I$I$I(40, 200, 80);
return;
} else {
C$.a$I$I$I(50, 120, 70);
return;
}}if (C$.f33a == null ) {
return;
}if (C$.f36a != null ) {
if (!C$.f36a[i2] && !C$.l ) {
return;
}if (C$.f36a[i2] && !C$.m ) {
return;
}}if (C$.w) {
C$.m15a$I(i2);
}var i4=i2;
if (C$.u) {
if (C$.f37o != i2 || C$.v ) {
C$.b$I(i2);
}i4=0;
C$.f37o=i2;
}if (C$.f33a[i4] == null ) {
return;
}if (C$.s) {
C$.f33a[i4].realize$();
}if (C$.r) {
C$.f33a[i4].prefetch$();
}if (C$.p) {
try {
var control=C$.f33a[i4].getControl$S("javax.microedition.media.control.VolumeControl");
if (control != null ) {
control.setLevel$I(C$.f28m);
}} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
} else {
throw e2;
}
}
}if (C$.x && i3 == -1 ) {
C$.f33a[i4].setLoopCount$I(999);
} else {
C$.f33a[i4].setLoopCount$I(i3);
}C$.f33a[i4].start$();
} catch (th) {
System.out.println$S(Clazz.new_($I$(2,1)).append$S("play error").append$S(th.toString()).toString());
}
}, 1);

Clazz.newMeth(C$, 'm15a$I',  function (i2) {
if (C$.n || C$.f33a == null  ) {
return;
}var i3=i2;
if (C$.u) {
i3=0;
C$.f37o=-1;
}if (C$.f33a[i3] == null ) {
return;
}if (C$.p) {
try {
var control=C$.f33a[i3].getControl$S("javax.microedition.media.control.VolumeControl");
if (control != null ) {
control.setLevel$I(0);
}} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
} else {
throw e2;
}
}
}try {
C$.f33a[i3].stop$();
if (C$.t) {
C$.f33a[i3].deallocate$();
}if (C$.u && C$.v ) {
C$.f33a[i3].close$();
C$.f33a[i3]=null;
C$.f37o=-1;
}} catch (e3) {
if (Clazz.exceptionOf(e3,"Exception")){
} else {
throw e3;
}
}
}, 1);

Clazz.newMeth(C$, 'b$',  function () {
if (C$.f33a == null ) {
return;
}for (var i2=0; i2 < C$.f33a.length; i2++) {
C$.m15a$I(i2);
}
}, 1);

Clazz.newMeth(C$, 'm16b$',  function () {
if (!C$.d) {
return false;
}if (Long.$ne(C$.f39b,0 )) {
C$.f40a=Long.$sub(System.currentTimeMillis$(),C$.f39b);
if (Long.$gt(C$.f40a,C$.f18c ) && !C$.Q ) {
C$.f39b=System.currentTimeMillis$();
return true;
}}C$.f39b=System.currentTimeMillis$();
C$.Q=false;
return false;
}, 1);

Clazz.newMeth(C$, 'a$javax_microedition_lcdui_Canvas$I',  function (canvas, i2) {
if (C$.f30a != null ) {
for (var i3=0; i3 < C$.f30a.length; i3++) {
if (i2 == C$.f30a[i3]) {
return -999;
}}
}if (C$.i) {
if (C$.f32b == null ) {
C$.f32b=Clazz.array(Integer.TYPE, -1, [1000, 1001, canvas.getKeyCode$I(8), canvas.getKeyCode$I(1), canvas.getKeyCode$I(6), canvas.getKeyCode$I(2), canvas.getKeyCode$I(5), 49, 50, 51, 52, 53, 54, 55, 56, 57, 42, 48, 35]);
}for (var i4=0; i4 < C$.f32b.length; i4++) {
if (C$.f29a[i4] == null ) {
continue;
}for (var i5=0; i5 < C$.f29a[i4].length; i5++) {
if (C$.f29a[i4][i5] == i2 || ((Math.abs(C$.f29a[i4][i5]) == 21 || Math.abs(C$.f29a[i4][i5]) == 22 ) && C$.f29a[i4][i5] == (-i2) ) ) {
return C$.f32b[i4];
}}
}
}if (i2 == -6) {
return 1000;
}if (i2 == -7) {
return 1001;
}return i2;
}, 1);

Clazz.newMeth(C$, 'a$javax_microedition_lcdui_Canvas$javax_microedition_lcdui_Graphics',  function (canvas, graphics) {
if (!C$.z) {
return false;
}var z2=canvas.getWidth$() < canvas.getHeight$();
if ((!z2 && C$.A ) || (z2 && C$.B ) ) {
C$.R=true;
} else if ((z2 && C$.A ) || (!z2 && C$.B ) ) {
C$.R=false;
}var strArr=Clazz.array(String, -1, ["PLEASE REORIENTATE HANDSET SCREEN", "R\u00c9ORIENTEZ L\'\u00c9CRAN S\'IL VOUS PLA\u00ceT", "BITTE RICHTE DISPLAY NEU AUS", "RIPOSIZIONA SCHERMO", "REORIENTA LA PANTALLA DEL M\u00d3VIL"]);
if (C$.R) {
graphics.getFont$();
graphics.setFont$javax_microedition_lcdui_Font($I$(6).getFont$I$I$I(0, 0, 8));
graphics.setColor$I(0);
graphics.fillRect$I$I$I$I(0, 0, canvas.getWidth$(), canvas.getHeight$());
graphics.setColor$I(-1);
var height=(canvas.getHeight$() - (strArr.length * 20)) >> 1;
for (var str, $str = 0, $$str = strArr; $str<$$str.length&&((str=($$str[$str])),1);$str++) {
graphics.drawString$S$I$I$I(str, 7, height, 20);
height+=20;
}
}return C$.R;
}, 1);

Clazz.newMeth(C$, 'a$S',  function (str) {
if (str == null  || str.isEmpty$() ) {
return null;
}var path=str.startsWith$S("/") ? str : "/" + str;
if (path.startsWith$S("/assets/")) {
return Clazz.getClass($I$(1)).getResourceAsStream$S(path);
}var tail=path.startsWith$S("/") ? path.substring$I(1) : path;
return Clazz.getClass($I$(1)).getResourceAsStream$S("/assets/" + tail);
}, 1);

C$.$static$=function(){C$.$static$=0;
C$.a=-1;
C$.f29a=Clazz.array(Integer.TYPE, [19, null]);
C$.f30a=null;
C$.J=true;
C$.f31n=4096;
C$.f32b=null;
C$.f37o=-1;
C$.f38c=Clazz.array(String, -1, ["mid", "audio/midi", "wav", "audio/x-wav", "amr", "audio/amr"]);
C$.f39b=0;
C$.f40a=0;
C$.Q=false;
C$.R=false;
};

Clazz.newMeth(C$);
})();
;Clazz.setTVer('3.3.1-v5');//Created 2026-06-24 21:53:17 Java2ScriptVisitor version 3.3.1-v5 net.sf.j2s.core.jar version 3.3.1-v5
