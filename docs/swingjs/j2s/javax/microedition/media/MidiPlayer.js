(function(){var P$=Clazz.newPackage("javax.microedition.media"),I$=[[0,'java.util.Objects']],I$0=I$[0],$I$=function(i,n){return((i=(I$[i]||(I$[i]=Clazz.load(I$0[i])))),!n&&i.$load$&&Clazz.load(i,2),i)};
/*c*/var C$=Clazz.newClass(P$, "MidiPlayer", null, null, 'javax.microedition.media.Player');

C$.$clinit$=2;

Clazz.newMeth(C$, '$init$', function () {
this.state=100;
this.volumeLevel=100;
this.volumeControl=((P$.MidiPlayer$1||
(function(){/*a*/var C$=Clazz.newClass(P$, "MidiPlayer$1", function(){Clazz.newInstance(this, arguments[0],1,C$);}, null, 'javax.microedition.media.control.VolumeControl', 1);

C$.$clinit$=2;

Clazz.newMeth(C$, '$init$', function () {
},1);

C$.$fields$=[[]]

Clazz.newMeth(C$, 'setLevel$I',  function (level) {
this.b$['javax.microedition.media.MidiPlayer'].volumeLevel=Math.max(0, Math.min(100, level));
});
})()
), Clazz.new_(P$.MidiPlayer$1.$init$,[this, null]));
},1);

C$.$fields$=[['I',['state','loopCount','volumeLevel'],'O',['volumeControl','javax.microedition.media.control.VolumeControl']]]

Clazz.newMeth(C$, 'c$$BA',  function (data) {
;C$.$init$.apply(this);
$I$(1).requireNonNull$O(data);
}, 1);

Clazz.newMeth(C$, 'realize$',  function () {
if (this.state == 0) {
return;
}this.state=200;
});

Clazz.newMeth(C$, 'prefetch$',  function () {
if (this.state != 0) {
this.state=300;
}});

Clazz.newMeth(C$, 'start$',  function () {
if (this.state == 0) {
return;
}if (this.state == 100) {
this.realize$();
}this.state=400;
});

Clazz.newMeth(C$, 'stop$',  function () {
if (this.state == 400) {
this.state=300;
}});

Clazz.newMeth(C$, 'deallocate$',  function () {
try {
this.stop$();
} catch (ignored) {
if (Clazz.exceptionOf(ignored,"javax.microedition.media.MediaException")){
} else {
throw ignored;
}
}
this.state=200;
});

Clazz.newMeth(C$, 'close$',  function () {
try {
this.deallocate$();
} catch (ignored) {
}
this.state=0;
});

Clazz.newMeth(C$, 'setLoopCount$I',  function (count) {
this.loopCount=count;
});

Clazz.newMeth(C$, 'getState$',  function () {
return this.state;
});

Clazz.newMeth(C$, 'getControl$S',  function (controlType) {
if (controlType != null  && (controlType.equals$O("VolumeControl") || controlType.endsWith$S(".VolumeControl") ) ) {
return this.volumeControl;
}return null;
});

Clazz.newMeth(C$);
})();
;Clazz.setTVer('3.3.1-v5');//Created 2026-06-24 21:53:17 Java2ScriptVisitor version 3.3.1-v5 net.sf.j2s.core.jar version 3.3.1-v5
