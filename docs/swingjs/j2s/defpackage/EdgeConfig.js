(function(){var P$=Clazz.newPackage("defpackage"),I$=[[0,['.','.EdgeConfig'],['.','.CGame'],'StringBuffer','java.util.Hashtable','javax.microedition.media.Player','javax.microedition.media.Manager','javax.microedition.lcdui.Font']],I$0=I$[0],$I$=function(i,n,m){return m?$I$(i)[n].apply(null,m):((i=(I$[i]||(I$[i]=Clazz.load(I$0[i])))),!n&&i.$load$&&Clazz.load(i,2),i)};
/*c*/var C$=Clazz.newClass(P$, "EdgeConfig");

C$.$clinit$=2;

Clazz.newMeth(C$, '$init$', function () {
},1);

C$.$fields$=[[]
,['Z',['f16a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z','A','B','C','D','E','F','G','H','I','K','L','M','N','O','P','J','Q','R'],'I',['f17b','f18c','f19d','f20e','f21f','f22g','f23h','f24i','f25j','f26k','f27l','f28m','a','f31n','f37o'],'J',['f39b','f40a'],'S',['f14a'],'O',['f15a','java.util.Hashtable','f33a','javax.microedition.media.Player[]','f34a','String[]','+f35b','f36a','boolean[]','f29a','int[][]','f30a','int[]','+f32b','f38c','String[]']]]

Clazz.newMeth(C$, 'a$I$I',  function (i2, i3) {
var strM12a;
return ($I$(1).f15a == null  || (strM12a=$I$(1).m12a$I$I(i2, i3)) == null   || strM12a.equals$O("") ) ? false : true;
}, 1);

Clazz.newMeth(C$, 'm11a$I$I',  function (i2, i3) {
var strM12a;
if ($I$(1).f15a == null  || (strM12a=$I$(1).m12a$I$I(i2, i3)) == null   || strM12a.equals$O("") ) {
return -999;
}return Integer.valueOf$S(strM12a).intValue$();
}, 1);

Clazz.newMeth(C$, 'm12a$I$I',  function (i2, i3) {
if ($I$(1).f15a == null ) {
return null;
}if ($I$(1).a != i2) {
$I$(1).f14a=$I$(1).f15a.get$O( new Integer(i2));
if ($I$(1).f14a == null ) {
$I$(1).a=-1;
return null;
}$I$(1).a=i2;
}return $I$(1,"a$S$I$C",[$I$(1).f14a, i3, ","]);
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
} while ($I$(1).m12a$I$I(i2, i3) != null );
return i4 - 1;
}, 1);

Clazz.newMeth(C$, 'a$',  function () {
System.out.println$S("processInfVariables");
$I$(1).f16a=$I$(1).a$I$I(1, 0);
$I$(1).b=$I$(1).a$I$I(2, 0);
$I$(1).f17b=$I$(1).m11a$I$I(2, 1);
$I$(1).c=$I$(1).a$I$I(3, 0);
$I$(1).d=$I$(1).a$I$I(11, 0);
$I$(1).f18c=$I$(1).m11a$I$I(11, 1);
$I$(1).e=$I$(1).a$I$I(12, 0);
$I$(1).f=$I$(1).a$I$I(13, 0);
$I$(1).g=$I$(1).a$I$I(21, 0);
$I$(1).f19d=$I$(1).m11a$I$I(21, 1);
$I$(1).f20e=$I$(1).m11a$I$I(21, 2);
$I$(1).h=$I$(1).a$I$I(23, 0);
$I$(1).f21f=$I$(1).m11a$I$I(23, 1);
$I$(1).i=$I$(1).a$I$I(41, 0);
if ($I$(1).i) {
for (var i2=0; i2 < $I$(1).f29a.length; i2++) {
var strM12a=$I$(1).m12a$I$I(41, i2 + 1);
if (strM12a != null ) {
var i3=0;
while ($I$(1).a$S$I$C(strM12a, i3, ":") != null ){
++i3;
}
if (i3 > 0) {
$I$(1).f29a[i2]=Clazz.array(Integer.TYPE, [i3]);
for (var i4=0; i4 < $I$(1).f29a[i2].length; i4++) {
try {
$I$(1).f29a[i2][i4]=Integer.parseInt$S($I$(1).a$S$I$C(strM12a, i4, ":"));
} catch (e2) {
if (Clazz.exceptionOf(e2,"NumberFormatException")){
$I$(1).f29a[i2][i4]=-999;
} else {
throw e2;
}
}
}
}}}
}if ($I$(1).a$I$I(228, 0)) {
var iA=$I$(1).a$I(228);
$I$(1).f30a=Clazz.array(Integer.TYPE, [iA]);
for (var i5=0; i5 < iA; i5++) {
$I$(1).f30a[i5]=$I$(1).m11a$I$I(228, 1 + i5);
}
}$I$(1).j=$I$(1).a$I$I(42, 0);
$I$(1).k=$I$(1).a$I$I(60, 0);
$I$(1).l=$I$(1).a$I$I(61, 0);
$I$(1).f22g=$I$(1).m11a$I$I(61, 1);
$I$(1).m=$I$(1).a$I$I(63, 0);
$I$(1).f23h=$I$(1).m11a$I$I(63, 1);
$I$(1).n=$I$(1).a$I$I(68, 0);
$I$(1).f24i=$I$(1).m11a$I$I(68, 1);
$I$(1).f25j=$I$(1).m11a$I$I(68, 2);
$I$(1).f26k=$I$(1).m11a$I$I(68, 3);
$I$(1).f27l=$I$(1).m11a$I$I(68, 4);
$I$(1).o=$I$(1).a$I$I(73, 0);
$I$(1).p=$I$(1).a$I$I(74, 0);
$I$(1).f28m=$I$(1).m11a$I$I(74, 1);
$I$(1).q=$I$(1).a$I$I(76, 0);
$I$(1).r=$I$(1).a$I$I(77, 0);
$I$(1).s=$I$(1).a$I$I(78, 0);
$I$(1).t=$I$(1).a$I$I(79, 0);
$I$(1).u=$I$(1).a$I$I(80, 0);
$I$(1).v=$I$(1).a$I$I(81, 0);
$I$(1).w=$I$(1).a$I$I(82, 0);
$I$(1).x=$I$(1).a$I$I(83, 0);
$I$(1).y=$I$(1).a$I$I(102, 0);
$I$(1).D=$I$(1).a$I$I(201, 0);
$I$(1).E=$I$(1).a$I$I(202, 0);
$I$(1).G=$I$(1).a$I$I(203, 0);
$I$(1).F=$I$(1).a$I$I(227, 0);
$I$(1).z=$I$(1).a$I$I(131, 0);
$I$(1).A=$I$(1).m11a$I$I(131, 1) == 1;
$I$(1).B=$I$(1).m11a$I$I(131, 1) == 2;
$I$(1).C=$I$(1).m11a$I$I(131, 1) == 3;
$I$(1).I=$I$(1).a$I$I(208, 0);
$I$(1).J=$I$(1).a$I$I(241, 0);
$I$(1).f31n=$I$(1).m11a$I$I(248, 0);
if ($I$(1).f31n == -999) {
$I$(1).f31n=4096;
}$I$(1).K=$I$(1).a$I$I(247, 0);
$I$(1).L=$I$(1).a$I$I(225, 0);
$I$(1).M=$I$(1).a$I$I(249, 0);
$I$(1).N=$I$(1).a$I$I(250, 0);
$I$(1).O=$I$(1).a$I$I(251, 0);
$I$(1).P=$I$(1).a$I$I(252, 0);
$I$(1).H=$I$(1).a$I$I(245, 0);
$I$(1).J=true;
}, 1);

Clazz.newMeth(C$, 'm13a$',  function () {
System.out.println$S("[Edge load] boxal.inf (game configuration)");
try {
var resourceAsStream=Clazz.getClass($I$(2)).getResourceAsStream$S("/assets/boxal.inf");
if (resourceAsStream == null ) {
System.out.println$S("no stream");
return false;
}try {
var stringBuffer=Clazz.new_($I$(3,1));
$I$(1).f15a=Clazz.new_($I$(4,1));
while (true){
var i2=resourceAsStream.read$();
if (i2 == -1) {
resourceAsStream.close$();
$I$(1).a$();
$I$(1).f15a=null;
return true;
}var c2=String.fromCharCode(i2);
if (c2 == "\n") {
var string=stringBuffer.toString();
var iIndexOf=string.indexOf$I(44);
if (iIndexOf == -1) {
iIndexOf=string.length$() - 1;
}$I$(1).f15a.put$O$O( new Integer(Integer.parseInt$S(string.substring$I$I(0, iIndexOf))), string);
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
$I$(1).f34a=strArr;
$I$(1).f36a=zArr;
for (var i2=0; i2 < $I$(1).f34a.length; i2++) {
if ($I$(1).f34a[i2] != null  && $I$(1).f34a[i2].length$() < 1 ) {
$I$(1).f34a[i2]=null;
}if ($I$(1).f34a[i2] != null  && $I$(1).f34a[i2].charAt$I(0) != "/" ) {
$I$(1).f34a[i2]=Clazz.new_($I$(3,1)).append$S("/").append$S($I$(1).f34a[i2]).toString();
}}
if ($I$(1).n) {
return;
}$I$(1).f35b=Clazz.array(String, [$I$(1).f34a.length]);
var i3=$I$(1).f23h - 1;
for (var i4=0; i4 < $I$(1).f35b.length; i4++) {
if ($I$(1).f34a[i4] != null ) {
var lowerCase=$I$(1).f34a[i4].toLowerCase$();
for (var i5=0; i5 < ($I$(1).f38c.length/2|0); i5++) {
var iIndexOf=lowerCase.indexOf$S($I$(1).f38c[i5 * 2]);
if (iIndexOf > -1) {
if ($I$(1).f36a == null  || !$I$(1).f36a[i4]  || i3 >= 3  || !$I$(1).m ) {
$I$(1).f35b[i4]=$I$(1).f38c[(i5 * 2) + 1];
} else {
$I$(1).f34a[i4]=Clazz.new_($I$(3,1)).append$S($I$(1).f34a[i4].substring$I$I(0, iIndexOf)).append$S($I$(1).f38c[i3 * 2]).toString();
$I$(1).f35b[i4]=$I$(1).f38c[(i3 * 2) + 1];
}}}
}}
if ($I$(1).u) {
$I$(1).f33a=Clazz.array($I$(5), [1]);
} else {
$I$(1).f33a=Clazz.array($I$(5), [$I$(1).f34a.length]);
for (var i6=0; i6 < $I$(1).f33a.length; i6++) {
$I$(1).b$I(i6);
}
}} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
System.out.println$S(Clazz.new_($I$(3,1)).append$S("sound error").append$S(e2.toString()).toString());
} else {
throw e2;
}
}
}, 1);

Clazz.newMeth(C$, 'b$I',  function (i2) {
var i3=i2;
if ($I$(1).n) {
return;
}if ($I$(1).u) {
i3=0;
}if ($I$(1).f34a[i2] == null ) {
return;
}try {
$I$(1).f33a[i3]=$I$(6,"createPlayer$java_io_InputStream$S",[$I$(1,"a$S",[$I$(1).f34a[i2]]), $I$(1).f35b[i2]]);
} catch (th) {
System.out.println$S(Clazz.new_($I$(3,1)).append$S("unable to load ").append$S($I$(1).f34a[i2]).append$S("mime ").append$S($I$(1).f35b[i2]).toString());
}
}, 1);

Clazz.newMeth(C$, 'a$I$I$I',  function (i2, i3, i4) {
if (i2 > $I$(1).f25j) {
i2=$I$(1).f25j;
}if (i2 < $I$(1).f24i) {
i2=$I$(1).f24i;
}if (i3 < $I$(1).f26k) {
i3=$I$(1).f26k;
}if (i4 > $I$(1).f27l) {
i4=$I$(1).f27l;
}try {
$I$(6).playTone$I$I$I(i2, i3, i4);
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
if ($I$(1).n) {
if (i2 % 2 == 1) {
$I$(1).a$I$I$I(40, 200, 80);
return;
} else {
$I$(1).a$I$I$I(50, 120, 70);
return;
}}if ($I$(1).f33a == null ) {
return;
}if ($I$(1).f36a != null ) {
if (!$I$(1).f36a[i2] && !$I$(1).l ) {
return;
}if ($I$(1).f36a[i2] && !$I$(1).m ) {
return;
}}if ($I$(1).w) {
$I$(1).m15a$I(i2);
}var i4=i2;
if ($I$(1).u) {
if ($I$(1).f37o != i2 || $I$(1).v ) {
$I$(1).b$I(i2);
}i4=0;
$I$(1).f37o=i2;
}if ($I$(1).f33a[i4] == null ) {
return;
}if ($I$(1).s) {
$I$(1).f33a[i4].realize$();
}if ($I$(1).r) {
$I$(1).f33a[i4].prefetch$();
}if ($I$(1).p) {
try {
var control=$I$(1).f33a[i4].getControl$S("javax.microedition.media.control.VolumeControl");
if (control != null ) {
control.setLevel$I($I$(1).f28m);
}} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
} else {
throw e2;
}
}
}if ($I$(1).x && i3 == -1 ) {
$I$(1).f33a[i4].setLoopCount$I(999);
} else {
$I$(1).f33a[i4].setLoopCount$I(i3);
}$I$(1).f33a[i4].start$();
} catch (th) {
System.out.println$S(Clazz.new_($I$(3,1)).append$S("play error").append$S(th.toString()).toString());
}
}, 1);

Clazz.newMeth(C$, 'm15a$I',  function (i2) {
if ($I$(1).n || $I$(1).f33a == null  ) {
return;
}var i3=i2;
if ($I$(1).u) {
i3=0;
$I$(1).f37o=-1;
}if ($I$(1).f33a[i3] == null ) {
return;
}if ($I$(1).p) {
try {
var control=$I$(1).f33a[i3].getControl$S("javax.microedition.media.control.VolumeControl");
if (control != null ) {
control.setLevel$I(0);
}} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
} else {
throw e2;
}
}
}try {
$I$(1).f33a[i3].stop$();
if ($I$(1).t) {
$I$(1).f33a[i3].deallocate$();
}if ($I$(1).u && $I$(1).v ) {
$I$(1).f33a[i3].close$();
$I$(1).f33a[i3]=null;
$I$(1).f37o=-1;
}} catch (e3) {
if (Clazz.exceptionOf(e3,"Exception")){
} else {
throw e3;
}
}
}, 1);

Clazz.newMeth(C$, 'b$',  function () {
if ($I$(1).f33a == null ) {
return;
}for (var i2=0; i2 < $I$(1).f33a.length; i2++) {
$I$(1).m15a$I(i2);
}
}, 1);

Clazz.newMeth(C$, 'm16b$',  function () {
if (!$I$(1).d) {
return false;
}if (Long.$ne($I$(1).f39b,0 )) {
$I$(1).f40a=Long.$sub(System.currentTimeMillis$(),$I$(1).f39b);
if (Long.$gt($I$(1).f40a,$I$(1).f18c ) && !$I$(1).Q ) {
$I$(1).f39b=System.currentTimeMillis$();
return true;
}}$I$(1).f39b=System.currentTimeMillis$();
$I$(1).Q=false;
return false;
}, 1);

Clazz.newMeth(C$, 'a$javax_microedition_lcdui_Canvas$I',  function (canvas, i2) {
if ($I$(1).f30a != null ) {
for (var i3=0; i3 < $I$(1).f30a.length; i3++) {
if (i2 == $I$(1).f30a[i3]) {
return -999;
}}
}if ($I$(1).i) {
if ($I$(1).f32b == null ) {
$I$(1).f32b=Clazz.array(Integer.TYPE, -1, [1000, 1001, canvas.getKeyCode$I(8), canvas.getKeyCode$I(1), canvas.getKeyCode$I(6), canvas.getKeyCode$I(2), canvas.getKeyCode$I(5), 49, 50, 51, 52, 53, 54, 55, 56, 57, 42, 48, 35]);
}for (var i4=0; i4 < $I$(1).f32b.length; i4++) {
if ($I$(1).f29a[i4] == null ) {
continue;
}for (var i5=0; i5 < $I$(1).f29a[i4].length; i5++) {
if ($I$(1).f29a[i4][i5] == i2 || ((Math.abs($I$(1).f29a[i4][i5]) == 21 || Math.abs($I$(1).f29a[i4][i5]) == 22 ) && $I$(1).f29a[i4][i5] == (-i2) ) ) {
return $I$(1).f32b[i4];
}}
}
}if (i2 == -6) {
return 1000;
}if (i2 == -7) {
return 1001;
}return i2;
}, 1);

Clazz.newMeth(C$, 'a$javax_microedition_lcdui_Canvas$javax_microedition_lcdui_Graphics',  function (canvas, graphics) {
if (!$I$(1).z) {
return false;
}var z2=canvas.getWidth$() < canvas.getHeight$();
if ((!z2 && $I$(1).A ) || (z2 && $I$(1).B ) ) {
$I$(1).R=true;
} else if ((z2 && $I$(1).A ) || (!z2 && $I$(1).B ) ) {
$I$(1).R=false;
}var strArr=Clazz.array(String, -1, ["PLEASE REORIENTATE HANDSET SCREEN", "R\u00c9ORIENTEZ L\'\u00c9CRAN S\'IL VOUS PLA\u00ceT", "BITTE RICHTE DISPLAY NEU AUS", "RIPOSIZIONA SCHERMO", "REORIENTA LA PANTALLA DEL M\u00d3VIL"]);
if ($I$(1).R) {
graphics.getFont$();
graphics.setFont$javax_microedition_lcdui_Font($I$(7).getFont$I$I$I(0, 0, 8));
graphics.setColor$I(0);
graphics.fillRect$I$I$I$I(0, 0, canvas.getWidth$(), canvas.getHeight$());
graphics.setColor$I(-1);
var height=(canvas.getHeight$() - (strArr.length * 20)) >> 1;
for (var str, $str = 0, $$str = strArr; $str<$$str.length&&((str=($$str[$str])),1);$str++) {
graphics.drawString$S$I$I$I(str, 7, height, 20);
height+=20;
}
}return $I$(1).R;
}, 1);

Clazz.newMeth(C$, 'a$S',  function (str) {
if (str == null  || str.isEmpty$() ) {
return null;
}var path=str.startsWith$S("/") ? str : "/" + str;
var $in;
if (path.startsWith$S("/assets/")) {
$in=Clazz.getClass($I$(2)).getResourceAsStream$S(path);
} else {
var tail=path.startsWith$S("/") ? path.substring$I(1) : path;
$in=Clazz.getClass($I$(2)).getResourceAsStream$S("/assets/" + tail);
}return $in;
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
;Clazz.setTVer('3.3.1-v5');//Created 2026-03-31 21:43:33 Java2ScriptVisitor version 3.3.1-v5 net.sf.j2s.core.jar version 3.3.1-v5
