(function(){var P$=Clazz.newPackage("defpackage"),I$=[[0,'java.util.Random',['.','.EdgeConfig'],['.','.CGame'],'Thread','.','javax.microedition.lcdui.Display','java.io.ByteArrayOutputStream','javax.microedition.rms.RecordStore','java.io.ByteArrayInputStream','StringBuffer','javax.microedition.lcdui.Image']],I$0=I$[0],$I$=function(i,n,m){return m?$I$(i)[n].apply(null,m):((i=(I$[i]||(I$[i]=Clazz.load(I$0[i])))),!n&&i.$load$&&Clazz.load(i,2),i)};
/*c*/var C$=Clazz.newClass(P$, "CGame", null, 'javax.microedition.midlet.MIDlet');

C$.$clinit$=2;

Clazz.newMeth(C$, '$init$', function () {
},1);

C$.$fields$=[[]
,['I',['d','e','f','f0a','b'],'S',['f4a'],'O',['f3a','_.CGame','f8d','byte[]','f11a','short[]','a','java.util.Random','f1a','c','f2a','Thread','f5a','byte[]','+f6b','+f7c','+f9e','+f10f','+g','+h','+i','+j']]]

Clazz.newMeth(C$, 'a$',  function () {
if ($I$(2).c) {
return;
}$I$(3).a$I(10);
}, 1);

Clazz.newMeth(C$, 'a$I',  function (i2) {
if ($I$(2).c) {
return;
}try {
System.gc$();
$I$(4).sleep$J(i2);
} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
} else {
throw e2;
}
}
}, 1);

Clazz.newMeth(C$, 'm1a$I',  function (i2) {
return Math.abs($I$(3).a.nextInt$() % i2);
}, 1);

Clazz.newMeth(C$, 'c$',  function () {
Clazz.super_(C$, this);
if ($I$(2).c) {
return;
}System.gc$();
}, 1);

Clazz.newMeth(C$, 'startApp$',  function () {
if ($I$(3).f1a != null ) {
return;
}System.out.println$S("[Edge load] Edge \u2014 starting MIDlet");
$I$(2).m13a$();
$I$(3).f3a=this;
$I$(3).d=0;
$I$(3).f1a=Clazz.new_($I$(5,1));
$I$(6).getDisplay$javax_microedition_midlet_MIDlet(this).setCurrent$javax_microedition_lcdui_Displayable($I$(3).f1a);
$I$(5).b$();
if ($I$(2).f16a) {
$I$(6).getDisplay$javax_microedition_midlet_MIDlet(this).callSerially$Runnable($I$(3).f1a);
} else {
$I$(3).f2a=Clazz.new_([$I$(3).f1a],$I$(4,1).c$$Runnable);
$I$(3).f2a.start$();
}$I$(5).d$();
});

Clazz.newMeth(C$, 'pauseApp$',  function () {
if ($I$(3).f1a == null  || !$I$(2).f ) {
return;
}$I$(3).f1a.a$Z(false);
});

Clazz.newMeth(C$, 'destroyApp$Z',  function (z) {
$I$(2).b$();
$I$(3).f1a=null;
$I$(3).f2a=null;
$I$(6).getDisplay$javax_microedition_midlet_MIDlet(this).setCurrent$javax_microedition_lcdui_Displayable(null);
if ($I$(3).f4a != null ) {
try {
$I$(3).f3a.platformRequest$S($I$(3).f4a);
} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
} else {
throw e2;
}
}
}this.notifyDestroyed$();
});

Clazz.newMeth(C$, 'b$',  function () {
$I$(3).d=69;
this.destroyApp$Z(true);
});

Clazz.newMeth(C$, 'b$I',  function (i2) {
$I$(3).a$I$I(i2, 100);
}, 1);

Clazz.newMeth(C$, 'a$I$I',  function (i2, i3) {
if ($I$(2).y) {
return;
}var cVar=$I$(3).f1a;
if ($I$(5).f59c == 0) {
return;
}try {
$I$(6,"getDisplay$javax_microedition_midlet_MIDlet",[$I$(3).f3a]).vibrate$I((i2 * $I$(2).f31n) >> 12);
} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
} else {
throw e2;
}
}
}, 1);

Clazz.newMeth(C$, 'c$$',  function () {
$I$(5).j=$I$(5).f422g.length;
$I$(5).f63d=Clazz.array(Integer.TYPE, [$I$(5).f422g.length]);
$I$(5).f64e=Clazz.array(Integer.TYPE, [$I$(5).f422g.length]);
$I$(5).f65f=Clazz.array(Integer.TYPE, [$I$(5).f422g.length]);
for (var i2=0; i2 < $I$(5).f422g.length; i2++) {
$I$(5).f63d[i2]=0;
$I$(5).f64e[i2]=0;
$I$(5).f65f[i2]=0;
}
if ($I$(2).J) {
$I$(5).f405j=0;
} else {
$I$(5).f405j=1;
}$I$(5).f57a=1;
$I$(5).f58b=0;
$I$(5).f59c=1;
$I$(5).f61h=0;
$I$(5).f56g=0;
$I$(5).f60d=1;
$I$(5).f62i=0;
$I$(3).d$();
}, 1);

Clazz.newMeth(C$, 'm2a$',  function () {
$I$(5).j=$I$(5).f422g.length;
$I$(5).f63d=Clazz.array(Integer.TYPE, [$I$(5).f422g.length]);
$I$(5).f64e=Clazz.array(Integer.TYPE, [$I$(5).f422g.length]);
$I$(5).f65f=Clazz.array(Integer.TYPE, [$I$(5).f422g.length]);
for (var i2=0; i2 < $I$(5).f422g.length; i2++) {
$I$(5).f63d[i2]=0;
$I$(5).f64e[i2]=0;
$I$(5).f65f[i2]=0;
}
var inputStreamA=$I$(3).a$S("edge");
if (inputStreamA == null ) {
return false;
}$I$(5).f405j=($b$[0] = $I$(3).m4a$java_io_InputStream(inputStreamA), $b$[0]);
if ($I$(2).J) {
$I$(5).f405j=0;
}$I$(5).f59c=($b$[0] = $I$(3).m4a$java_io_InputStream(inputStreamA), $b$[0]);
$I$(5).f60d=($b$[0] = $I$(3).m4a$java_io_InputStream(inputStreamA), $b$[0]);
if ($I$(5).f60d >= 5) {
$I$(5).f60d=4;
}if ($I$(5).f50c) {
$I$(5).f56g=0;
} else {
$I$(5).f61h=$I$(3).m5a$java_io_InputStream(inputStreamA);
$I$(5).f56g=$I$(3).b$java_io_InputStream(inputStreamA);
$I$(5).f62i=$I$(3).m5a$java_io_InputStream(inputStreamA);
$I$(5).j=$I$(3).m5a$java_io_InputStream(inputStreamA);
if ($I$(5).j == $I$(5).f422g.length) {
for (var i3=0; i3 < $I$(5).f422g.length; i3++) {
$I$(5).f63d[i3]=$I$(3).m5a$java_io_InputStream(inputStreamA);
$I$(5).f64e[i3]=$I$(3).m5a$java_io_InputStream(inputStreamA);
$I$(5).f65f[i3]=$I$(3).m5a$java_io_InputStream(inputStreamA);
}
} else {
$I$(5).j=$I$(5).f422g.length;
$I$(5).f56g=0;
}$I$(5).k=$I$(3).m5a$java_io_InputStream(inputStreamA);
}$I$(3).a$java_io_InputStream(inputStreamA);
return true;
}, 1);

Clazz.newMeth(C$, 'd$',  function () {
var byteArrayOutputStreamM3a=$I$(3).m3a$();
if ($I$(2).J) {
$I$(5).f405j=0;
}$I$(3,"a$B$java_io_ByteArrayOutputStream",[$I$(5).f405j, byteArrayOutputStreamM3a]);
$I$(3,"a$B$java_io_ByteArrayOutputStream",[$I$(5).f59c, byteArrayOutputStreamM3a]);
$I$(3,"a$B$java_io_ByteArrayOutputStream",[$I$(5).f60d, byteArrayOutputStreamM3a]);
$I$(3,"a$I$java_io_ByteArrayOutputStream",[$I$(5).f61h, byteArrayOutputStreamM3a]);
$I$(3,"a$H$java_io_ByteArrayOutputStream",[($s$[0] = $I$(5).f56g, $s$[0]), byteArrayOutputStreamM3a]);
$I$(3,"a$I$java_io_ByteArrayOutputStream",[$I$(5).f62i, byteArrayOutputStreamM3a]);
$I$(3,"a$I$java_io_ByteArrayOutputStream",[$I$(5).j, byteArrayOutputStreamM3a]);
for (var i2=0; i2 < $I$(5).j; i2++) {
$I$(3,"a$I$java_io_ByteArrayOutputStream",[$I$(5).f63d[i2], byteArrayOutputStreamM3a]);
$I$(3,"a$I$java_io_ByteArrayOutputStream",[$I$(5).f64e[i2], byteArrayOutputStreamM3a]);
$I$(3,"a$I$java_io_ByteArrayOutputStream",[$I$(5).f65f[i2], byteArrayOutputStreamM3a]);
}
$I$(3,"a$I$java_io_ByteArrayOutputStream",[$I$(5).k, byteArrayOutputStreamM3a]);
$I$(3).a$S$java_io_ByteArrayOutputStream("edge", byteArrayOutputStreamM3a);
$I$(3).a$java_io_ByteArrayOutputStream(byteArrayOutputStreamM3a);
}, 1);

Clazz.newMeth(C$, 'm3a$',  function () {
var byteArrayOutputStream=null;
try {
var byteArrayOutputStream2=Clazz.new_($I$(7,1));
byteArrayOutputStream=byteArrayOutputStream2;
return byteArrayOutputStream2;
} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
return byteArrayOutputStream;
} else {
throw e2;
}
}
}, 1);

Clazz.newMeth(C$, 'a$S',  function (str) {
try {
var recordStoreOpenRecordStore=$I$(8).openRecordStore$S$Z(str, false);
var recordEnumerationEnumerateRecords=recordStoreOpenRecordStore.enumerateRecords$javax_microedition_rms_RecordFilter$javax_microedition_rms_RecordComparator$Z(null, null, false);
var byteArrayInputStream=recordEnumerationEnumerateRecords.hasNextElement$() ? Clazz.new_([recordStoreOpenRecordStore.getRecord$I(recordEnumerationEnumerateRecords.nextRecordId$())],$I$(9,1).c$$BA) : null;
recordStoreOpenRecordStore.closeRecordStore$();
recordEnumerationEnumerateRecords.destroy$();
return byteArrayInputStream;
} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
return null;
} else {
throw e2;
}
}
}, 1);

Clazz.newMeth(C$, 'b$S',  function (str) {
try {
var name=str.startsWith$S("/") ? str.substring$I(1) : str;
return Clazz.getClass($I$(3)).getResourceAsStream$S("/assets/" + name);
} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
return null;
} else {
throw e2;
}
}
}, 1);

Clazz.newMeth(C$, 'a$java_io_ByteArrayOutputStream',  function (byteArrayOutputStream) {
if (byteArrayOutputStream != null ) {
try {
byteArrayOutputStream.close$();
} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
} else {
throw e2;
}
}
}}, 1);

Clazz.newMeth(C$, 'a$java_io_InputStream',  function (inputStream) {
if (inputStream != null ) {
try {
inputStream.close$();
} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
} else {
throw e2;
}
}
}}, 1);

Clazz.newMeth(C$, 'a$S$java_io_ByteArrayOutputStream',  function (str, byteArrayOutputStream) {
try {
var byteArray=byteArrayOutputStream.toByteArray$();
var recordStoreOpenRecordStore=$I$(8).openRecordStore$S$Z(str, true);
if (recordStoreOpenRecordStore.getNumRecords$() > 0) {
recordStoreOpenRecordStore.setRecord$I$BA$I$I(1, byteArray, 0, byteArray.length);
} else {
recordStoreOpenRecordStore.addRecord$BA$I$I(byteArray, 0, byteArray.length);
}recordStoreOpenRecordStore.closeRecordStore$();
} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
} else {
throw e2;
}
}
}, 1);

Clazz.newMeth(C$, 'a$B$java_io_ByteArrayOutputStream',  function (b2, byteArrayOutputStream) {
try {
byteArrayOutputStream.write$I(b2);
} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
} else {
throw e2;
}
}
}, 1);

Clazz.newMeth(C$, 'a$H$java_io_ByteArrayOutputStream',  function (s, byteArrayOutputStream) {
try {
byteArrayOutputStream.write$I(s & 255);
byteArrayOutputStream.write$I((s >> 8) & 255);
} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
} else {
throw e2;
}
}
}, 1);

Clazz.newMeth(C$, 'a$I$java_io_ByteArrayOutputStream',  function (i2, byteArrayOutputStream) {
try {
byteArrayOutputStream.write$I(i2 & 255);
byteArrayOutputStream.write$I((i2 >> 8) & 255);
byteArrayOutputStream.write$I((i2 >> 16) & 255);
byteArrayOutputStream.write$I((i2 >> 24) & 255);
} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
} else {
throw e2;
}
}
}, 1);

Clazz.newMeth(C$, 'a$BA$java_io_InputStream',  function (bArr, inputStream) {
try {
var i2=inputStream.read$BA$I$I(bArr, 0, bArr.length);
while (i2 < bArr.length){
var i3=i2;
++i2;
bArr[i3]=(inputStream.read$()|0);
}
} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
} else {
throw e2;
}
}
}, 1);

Clazz.newMeth(C$, 'm4a$java_io_InputStream',  function (inputStream) {
try {
inputStream.read$BA($I$(3).f5a);
} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
} else {
throw e2;
}
}
$I$(3).f=$I$(3).f5a[0] < 0 ? $I$(3).f5a[0] + 256 : $I$(3).f5a[0];
return ($s$[0] = $I$(3).f, $s$[0]);
}, 1);

Clazz.newMeth(C$, 'b$java_io_InputStream',  function (inputStream) {
try {
var i2=inputStream.read$BA$I$I($I$(3).f6b, 0, $I$(3).f6b.length);
while (i2 < 2){
var i3=i2;
++i2;
$I$(3).f6b[i3]=(inputStream.read$()|0);
}
} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
} else {
throw e2;
}
}
$I$(3).f=($I$(3).f6b[1] << 8) + $I$(3).f6b[0];
if ($I$(3).f6b[0] < 0) {
$I$(3).f+=256;
}return ($s$[0] = $I$(3).f, $s$[0]);
}, 1);

Clazz.newMeth(C$, 'm5a$java_io_InputStream',  function (inputStream) {
try {
var i2=inputStream.read$BA$I$I($I$(3).f7c, 0, $I$(3).f7c.length);
while (i2 < 4){
var i3=i2;
++i2;
$I$(3).f7c[i3]=(inputStream.read$()|0);
}
} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
} else {
throw e2;
}
}
$I$(3).f=(($I$(3).f7c[3] & 255) << 24) | (($I$(3).f7c[2] & 255) << 16) | (($I$(3).f7c[1] & 255) << 8) | ($I$(3).f7c[0] & 255) ;
return $I$(3).f;
}, 1);

Clazz.newMeth(C$, 'a$I$java_io_InputStream',  function (i2, inputStream) {
$I$(3).f8d=null;
if (inputStream == null ) {
return null;
}var str=null;
try {
$I$(3).f8d=Clazz.array(Byte.TYPE, [i2]);
inputStream.read$BA$I$I($I$(3).f8d, 0, i2);
str= String.instantialize($I$(3).f8d);
$I$(3).f8d=null;
} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
} else {
throw e2;
}
}
return str;
}, 1);

Clazz.newMeth(C$, 'm6a$I$java_io_InputStream',  function (i2, inputStream) {
try {
inputStream.skip$J(i2);
} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
} else {
throw e2;
}
}
}, 1);

Clazz.newMeth(C$, 'c$I',  function (i2) {
$I$(5,"m0loadLog$S",[Clazz.new_($I$(10,1)).append$S("0.spr (vector sprite bank ").append$I(i2).append$S(")").toString()]);
var inputStreamB=$I$(3).b$S("0.spr");
var hdr=$I$(3).a$I$java_io_InputStream(3, inputStreamB);
if (hdr == null  || !hdr.equals$O("SPR") ) {
return;
}var iB=$I$(3).b$java_io_InputStream(inputStreamB);
$I$(5).f261h[i2]=Clazz.array(Short.TYPE, [iB]);
$I$(5).f262i[i2]=Clazz.array(Short.TYPE, [iB]);
$I$(5).f264a[i2]=Clazz.array(Byte.TYPE, [iB]);
$I$(5).f266a[i2]=Clazz.array(Short.TYPE, [iB, null]);
$I$(5).f265d[i2]=Clazz.array(Byte.TYPE, [iB, null]);
$I$(5).f267a[i2]=Clazz.array(Byte.TYPE, [iB, null, null]);
$I$(5).f268b[i2]=Clazz.array(Byte.TYPE, [iB, null, null]);
$I$(5).f269c[i2]=Clazz.array(Byte.TYPE, [iB, null, null]);
for (var i3=0; i3 < iB; i3++) {
var sB=$I$(3).b$java_io_InputStream(inputStreamB);
var sB2=$I$(3).b$java_io_InputStream(inputStreamB);
$I$(5).f261h[i2][i3]=sB;
$I$(5).f262i[i2][i3]=sB2;
var iM4a=($b$[0] = $I$(3).m4a$java_io_InputStream(inputStreamB), $b$[0]);
$I$(5).f264a[i2][i3]=(iM4a|0);
$I$(5).f265d[i2][i3]=Clazz.array(Byte.TYPE, [iM4a]);
$I$(5).f266a[i2][i3]=Clazz.array(Short.TYPE, [iM4a]);
$I$(5).f267a[i2][i3]=Clazz.array(Byte.TYPE, [iM4a, null]);
$I$(5).f268b[i2][i3]=Clazz.array(Byte.TYPE, [iM4a, null]);
$I$(5).f269c[i2][i3]=Clazz.array(Byte.TYPE, [iM4a, null]);
for (var i4=0; i4 < iM4a; i4++) {
var sM4a=$I$(3).m4a$java_io_InputStream(inputStreamB);
$I$(5).f265d[i2][i3][i4]=((sM4a & 15)|0);
var i5=(sM4a >> 4) & 15;
var sM4a2=$I$(3).m4a$java_io_InputStream(inputStreamB);
$I$(5).f266a[i2][i3][i4]=sM4a2;
$I$(5).f267a[i2][i3][i4]=Clazz.array(Byte.TYPE, [sM4a2]);
$I$(5).f268b[i2][i3][i4]=Clazz.array(Byte.TYPE, [sM4a2]);
$I$(5).f269c[i2][i3][i4]=Clazz.array(Byte.TYPE, [sM4a2]);
if (i5 == 1) {
$I$(5).f268b[i2][i3][i4][0]=($I$(3).m4a$java_io_InputStream(inputStreamB)|0);
}for (var i6=0; i6 < sM4a2; i6++) {
$I$(5).f267a[i2][i3][i4][i6]=($I$(3).m4a$java_io_InputStream(inputStreamB)|0);
$I$(5).f269c[i2][i3][i4][i6]=($I$(3).m4a$java_io_InputStream(inputStreamB)|0);
if (i5 == 0) {
$I$(5).f268b[i2][i3][i4][i6]=($I$(3).m4a$java_io_InputStream(inputStreamB)|0);
} else if (i6 > 0) {
$I$(5).f268b[i2][i3][i4][i6]=(($I$(5).f268b[i2][i3][i4][i6 - 1] + 1)|0);
}}
}
}
var sB3=$I$(3).b$java_io_InputStream(inputStreamB);
$I$(5).f291W[i2]=sB3;
$I$(5).f292j[i2]=Clazz.array(Short.TYPE, [sB3]);
$I$(5).f293b[i2]=Clazz.array(Short.TYPE, [sB3, null]);
$I$(5).f294c[i2]=Clazz.array(Short.TYPE, [sB3, null]);
$I$(5).f295d[i2]=Clazz.array(Short.TYPE, [sB3, null]);
for (var i7=0; i7 < sB3; i7++) {
var sB4=$I$(3).b$java_io_InputStream(inputStreamB);
$I$(5).f292j[i2][i7]=sB4;
$I$(5).f293b[i2][i7]=Clazz.array(Short.TYPE, [sB4]);
$I$(5).f294c[i2][i7]=Clazz.array(Short.TYPE, [sB4]);
$I$(5).f295d[i2][i7]=Clazz.array(Short.TYPE, [sB4]);
for (var i8=0; i8 < sB4; i8++) {
$I$(5).f293b[i2][i7][i8]=$I$(3).b$java_io_InputStream(inputStreamB);
$I$(5).f294c[i2][i7][i8]=$I$(3).b$java_io_InputStream(inputStreamB);
$I$(5).f295d[i2][i7][i8]=$I$(3).b$java_io_InputStream(inputStreamB);
}
}
$I$(5).f253v[i2]=true;
$I$(3).a$java_io_InputStream(inputStreamB);
}, 1);

Clazz.newMeth(C$, 'd$I',  function (i2) {
var str="";
if (i2 == 1) {
str="shadow.spr";
} else if (i2 == 2) {
str="shadowall_01.spr";
} else if (i2 == 3) {
str="shadowall_02.spr";
} else if (i2 == 4) {
str="shadowall_03.spr";
} else if (i2 == 5) {
str="shadowall_04.spr";
} else if (i2 == 6) {
str="bumpers.spr";
} else if (i2 == 7) {
str="prism_big.spr";
} else if (i2 == 8) {
str="galaxia.spr";
} else if (i2 == 9) {
str="ventilo.spr";
} else if (i2 == 10) {
str="plateform.spr";
} else if (i2 == 11) {
str="plateform_big.spr";
} else if (i2 == 12) {
str="to_mini.spr";
} else if (i2 == 13) {
str="intro.spr";
} else if (i2 == 14) {
str="pff.spr";
} else if (i2 == 16) {
str="switch_on.spr";
} else if (i2 == 15) {
str="switch_off.spr";
} else if (i2 == 17) {
str="star.spr";
} else if (i2 == 18) {
str="star_2.spr";
} else if (i2 == 19) {
str="star_3.spr";
} else if (i2 == 20) {
str="horizontal.spr";
} else if (i2 == 21) {
str="vertical.spr";
} else if (i2 == 22) {
str="holo_switch.spr";
}if (str.length$() > 0) {
$I$(5,"m0loadLog$S",[Clazz.new_($I$(10,1)).append$S("SPR ").append$S(str).toString()]);
}var inputStreamB=$I$(3).b$S(str);
var hdr=$I$(3).a$I$java_io_InputStream(3, inputStreamB);
if (hdr == null  || !hdr.equals$O("SPR") ) {
return;
}var iM4a=$I$(3).m4a$java_io_InputStream(inputStreamB);
var iM4a2=($b$[0] = $I$(3).m4a$java_io_InputStream(inputStreamB), $b$[0]);
var bArr=Clazz.array(Byte.TYPE, [iM4a2, null]);
var bArr2=Clazz.array(Byte.TYPE, [iM4a2, null]);
var iArr=Clazz.array(Integer.TYPE, [iM4a2]);
var iArr2=Clazz.array(Integer.TYPE, [iM4a2]);
for (var i3=0; i3 < iM4a2; i3++) {
bArr[i3]=Clazz.array(Byte.TYPE, [iM4a * 3]);
bArr2[i3]=Clazz.array(Byte.TYPE, [iM4a]);
for (var i4=0; i4 < iM4a; i4++) {
bArr[i3][0 + (i4 * 3)]=($I$(3).m4a$java_io_InputStream(inputStreamB)|0);
bArr[i3][1 + (i4 * 3)]=($I$(3).m4a$java_io_InputStream(inputStreamB)|0);
bArr[i3][2 + (i4 * 3)]=($I$(3).m4a$java_io_InputStream(inputStreamB)|0);
bArr2[i3][i4]=($I$(3).m4a$java_io_InputStream(inputStreamB)|0);
}
iArr[i3]=$I$(3).m5a$java_io_InputStream(inputStreamB);
iArr2[i3]=$I$(3).m5a$java_io_InputStream(inputStreamB);
}
var iB=$I$(3).b$java_io_InputStream(inputStreamB);
$I$(5).f258c[i2]=Clazz.array(Byte.TYPE, [iB, null]);
$I$(5).f259c[i2]=Clazz.array(Integer.TYPE, [iB]);
$I$(5).f261h[i2]=Clazz.array(Short.TYPE, [iB]);
$I$(5).f262i[i2]=Clazz.array(Short.TYPE, [iB]);
$I$(5).f263d[i2]=Clazz.array(Integer.TYPE, [iB]);
$I$(5).f260a[i2]=Clazz.array($I$(11), [iB]);
for (var i5=0; i5 < iB; i5++) {
var sB=$I$(3).b$java_io_InputStream(inputStreamB);
var sB2=$I$(3).b$java_io_InputStream(inputStreamB);
var iM5a=$I$(3).m5a$java_io_InputStream(inputStreamB);
var bArr3=Clazz.array(Byte.TYPE, [$I$(3).b$java_io_InputStream(inputStreamB)]);
$I$(3).a$BA$java_io_InputStream(bArr3, inputStreamB);
var iM5a2=$I$(3).m5a$java_io_InputStream(inputStreamB);
$I$(5).f258c[i2][i5]=bArr3;
$I$(5).f259c[i2][i5]=iM5a2;
$I$(5).f261h[i2][i5]=sB;
$I$(5).f262i[i2][i5]=sB2;
$I$(5).f263d[i2][i5]=iM5a;
}
var sB3=$I$(3).b$java_io_InputStream(inputStreamB);
$I$(5).f291W[i2]=sB3;
if (sB3 > 0) {
$I$(5).f292j[i2]=Clazz.array(Short.TYPE, [sB3]);
$I$(5).f293b[i2]=Clazz.array(Short.TYPE, [sB3, null]);
$I$(5).f294c[i2]=Clazz.array(Short.TYPE, [sB3, null]);
$I$(5).f295d[i2]=Clazz.array(Short.TYPE, [sB3, null]);
$I$(5).f296e[i2]=Clazz.array(Short.TYPE, [sB3, null]);
}for (var i6=0; i6 < sB3; i6++) {
var sB4=$I$(3).b$java_io_InputStream(inputStreamB);
$I$(5).f292j[i2][i6]=sB4;
$I$(5).f293b[i2][i6]=Clazz.array(Short.TYPE, [sB4]);
$I$(5).f294c[i2][i6]=Clazz.array(Short.TYPE, [sB4]);
$I$(5).f295d[i2][i6]=Clazz.array(Short.TYPE, [sB4]);
$I$(5).f296e[i2][i6]=Clazz.array(Short.TYPE, [sB4]);
for (var i7=0; i7 < sB4; i7++) {
$I$(5).f295d[i2][i6][i7]=$I$(3).b$java_io_InputStream(inputStreamB);
if ($I$(5).f295d[i2][i6][i7] != -1) {
$I$(5).f293b[i2][i6][i7]=$I$(3).b$java_io_InputStream(inputStreamB);
$I$(5).f294c[i2][i6][i7]=$I$(3).b$java_io_InputStream(inputStreamB);
$I$(5).f296e[i2][i6][i7]=$I$(3).b$java_io_InputStream(inputStreamB);
} else {
$I$(5).f296e[i2][i6][i7]=(60|0);
}}
}
$I$(5).f253v[i2]=true;
$I$(5).f254a[i2]=bArr;
$I$(5).f255a[i2]=iArr;
$I$(5).f256b[i2]=bArr2;
$I$(5).f257b[i2]=iArr2;
$I$(3).a$java_io_InputStream(inputStreamB);
}, 1);

Clazz.newMeth(C$, 'e$I',  function (i2) {
$I$(3).a$I$Z(i2, false);
}, 1);

Clazz.newMeth(C$, 'a$I$Z',  function (i2, z) {
if ($I$(5).f258c[i2] != null ) {
for (var i3=0; i3 < $I$(5).f258c[i2].length; i3++) {
$I$(5).f258c[i2][i3]=null;
if (z) {
$I$(5).f260a[i2][i3]=null;
}}
$I$(5).f258c[i2]=null;
}$I$(5).f259c[i2]=null;
$I$(5).f263d[i2]=null;
$I$(5).f253v[i2]=false;
$I$(5).f254a[i2]=null;
$I$(5).f255a[i2]=null;
$I$(5).f256b[i2]=null;
$I$(5).f257b[i2]=null;
if (z) {
$I$(5).f261h[i2]=null;
$I$(5).f262i[i2]=null;
if ($I$(5).f292j[i2] != null ) {
for (var i4=0; i4 < $I$(5).f292j[i2].length; i4++) {
$I$(5).f293b[i2][i4]=null;
$I$(5).f294c[i2][i4]=null;
$I$(5).f295d[i2][i4]=null;
$I$(5).f296e[i2][i4]=null;
}
$I$(5).f292j[i2]=null;
$I$(5).f293b[i2]=null;
$I$(5).f294c[i2]=null;
$I$(5).f295d[i2]=null;
$I$(5).f296e[i2]=null;
}if ($I$(5).f260a[i2] != null ) {
for (var i5=0; i5 < $I$(5).f260a[i2].length; i5++) {
$I$(5).f260a[i2][i5]=null;
}
$I$(5).f260a[i2]=null;
}}}, 1);

Clazz.newMeth(C$, 'a$BA$I$I',  function (bArr, i2, i3) {
var i4=i2 + 1;
bArr[i2]=(((i3 & (-16777216)) >> 24)|0);
var i5=i4 + 1;
bArr[i4]=(((i3 & 16711680) >> 16)|0);
var i6=i5 + 1;
bArr[i5]=(((i3 & 65280) >> 8)|0);
var i7=i6 + 1;
bArr[i6]=((i3 & 255)|0);
return 4;
}, 1);

Clazz.newMeth(C$, 'a$I$I$I',  function (i2, i3, i4) {
if (!$I$(5).f253v[i3]) {
$I$(3).d$I(i3);
}var bArr=Clazz.array(Byte.TYPE, [45 + $I$(5).f254a[i3][i2].length + 12 + $I$(5).f256b[i3][i2].length + 12 + $I$(5).f258c[i3][i4].length + 12 ]);
System.arraycopy$O$I$O$I$I($I$(3).f9e, 0, bArr, 0, $I$(3).f9e.length);
var length=0 + $I$(3).f9e.length;
var iA=length + $I$(3).a$BA$I$I(bArr, length, 13);
System.arraycopy$O$I$O$I$I($I$(3).f10f, 0, bArr, iA, $I$(3).f10f.length);
var length2=iA + $I$(3).f10f.length;
var iA2=length2 + $I$(3,"a$BA$I$I",[bArr, length2, $I$(5).f261h[i3][i4]]);
var iA3=iA2 + $I$(3,"a$BA$I$I",[bArr, iA2, $I$(5).f262i[i3][i4]]);
var i5=iA3 + 1;
bArr[iA3]=(8|0);
var i6=i5 + 1;
bArr[i5]=(3|0);
var i7=i6 + 1;
bArr[i6]=(0|0);
var i8=i7 + 1;
bArr[i7]=(0|0);
var i9=i8 + 1;
bArr[i8]=(0|0);
var iA4=i9 + $I$(3,"a$BA$I$I",[bArr, i9, $I$(5).f263d[i3][i4]]);
var iA5=iA4 + $I$(3,"a$BA$I$I",[bArr, iA4, $I$(5).f254a[i3][i2].length]);
System.arraycopy$O$I$O$I$I($I$(3).g, 0, bArr, iA5, $I$(3).g.length);
var length3=iA5 + $I$(3).g.length;
System.arraycopy$O$I$O$I$I($I$(5).f254a[i3][i2], 0, bArr, length3, $I$(5).f254a[i3][i2].length);
var length4=length3 + $I$(5).f254a[i3][i2].length;
var iA6=length4 + $I$(3,"a$BA$I$I",[bArr, length4, $I$(5).f255a[i3][i2]]);
var iA7=iA6 + $I$(3,"a$BA$I$I",[bArr, iA6, $I$(5).f256b[i3][i2].length]);
System.arraycopy$O$I$O$I$I($I$(3).h, 0, bArr, iA7, $I$(3).h.length);
var length5=iA7 + $I$(3).h.length;
System.arraycopy$O$I$O$I$I($I$(5).f256b[i3][i2], 0, bArr, length5, $I$(5).f256b[i3][i2].length);
var length6=length5 + $I$(5).f256b[i3][i2].length;
var iA8=length6 + $I$(3,"a$BA$I$I",[bArr, length6, $I$(5).f257b[i3][i2]]);
var iA9=iA8 + $I$(3,"a$BA$I$I",[bArr, iA8, $I$(5).f258c[i3][i4].length]);
System.arraycopy$O$I$O$I$I($I$(3).i, 0, bArr, iA9, $I$(3).i.length);
var length7=iA9 + $I$(3).i.length;
System.arraycopy$O$I$O$I$I($I$(5).f258c[i3][i4], 0, bArr, length7, $I$(5).f258c[i3][i4].length);
var length8=length7 + $I$(5).f258c[i3][i4].length;
var iA10=length8 + $I$(3,"a$BA$I$I",[bArr, length8, $I$(5).f259c[i3][i4]]);
System.arraycopy$O$I$O$I$I($I$(3).j, 0, bArr, iA10, $I$(3).j.length);
var length9=iA10 + $I$(3).j.length;
var imageCreateImage=null;
try {
imageCreateImage=$I$(11).createImage$BA$I$I(bArr, 0, bArr.length);
} catch (e2) {
if (Clazz.exceptionOf(e2,"Exception")){
} else {
throw e2;
}
}
return imageCreateImage;
}, 1);

Clazz.newMeth(C$, 'm7b$I',  function (i2) {
return $I$(3).m8c$I(90 - i2);
}, 1);

Clazz.newMeth(C$, 'm8c$I',  function (i2) {
var i3=i2 % 360;
if (i3 < 0) {
i3=360 + i3;
}if (i3 >= 0 && i3 <= 180 ) {
return $I$(3).f11a[i3];
}return $I$(3).f11a[180 - (i3 - 180)];
}, 1);

Clazz.newMeth(C$, 'a$J',  function (j2) {
var j3=Long.$div((Long.$add(j2,4096)),2);
for (var i2=0; i2 < 12; i2++) {
j3=Long.$sr((Long.$add(j3,(Long.$div((Long.$sl(j2,12)),j3)))),1);
}
return Long.$ival(j3);
}, 1);

C$.$static$=function(){C$.$static$=0;
C$.a=Clazz.new_($I$(1,1));
C$.f0a=1;
C$.b=1;
C$.f1a=null;
C$.f2a=null;
C$.f4a=null;
C$.f5a=Clazz.array(Byte.TYPE, [1]);
C$.f6b=Clazz.array(Byte.TYPE, [2]);
C$.f7c=Clazz.array(Byte.TYPE, [4]);
C$.f9e=Clazz.array(Byte.TYPE, -1, [-119, 80, 78, 71, 13, 10, 26, 10]);
C$.f10f=Clazz.array(Byte.TYPE, -1, [73, 72, 68, 82]);
C$.g=Clazz.array(Byte.TYPE, -1, [80, 76, 84, 69]);
C$.h=Clazz.array(Byte.TYPE, -1, [116, 82, 78, 83]);
C$.i=Clazz.array(Byte.TYPE, -1, [73, 68, 65, 84]);
C$.j=Clazz.array(Byte.TYPE, -1, [0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126]);
};
var $b$ = new Int8Array(1);
var $s$ = new Int16Array(1);
})();
;Clazz.setTVer('3.3.1-v5');//Created 2026-03-31 21:43:33 Java2ScriptVisitor version 3.3.1-v5 net.sf.j2s.core.jar version 3.3.1-v5
