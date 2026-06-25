(function(){var P$=Clazz.newPackage("javax.microedition.media"),I$=[[0,'javax.sound.sampled.AudioSystem','java.io.ByteArrayInputStream']],I$0=I$[0],$I$=function(i,n,m){return m?$I$(i)[n].apply(null,m):((i=(I$[i]||(I$[i]=Clazz.load(I$0[i])))),!n&&i.$load$&&Clazz.load(i,2),i)};
/*c*/var C$=Clazz.newClass(P$, "WavPlayer", null, null, 'javax.microedition.media.Player');

C$.$clinit$=2;

Clazz.newMeth(C$, '$init$', function () {
this.state=100;
this.volumeLevel=100;
this.volumeControl=((P$.WavPlayer$1||
(function(){/*a*/var C$=Clazz.newClass(P$, "WavPlayer$1", function(){Clazz.newInstance(this, arguments[0],1,C$);}, null, 'javax.microedition.media.control.VolumeControl', 1);

C$.$clinit$=2;

Clazz.newMeth(C$, '$init$', function () {
},1);

C$.$fields$=[[]]

Clazz.newMeth(C$, 'setLevel$I',  function (level) {
this.b$['javax.microedition.media.WavPlayer'].volumeLevel=Math.max(0, Math.min(100, level));
});
})()
), Clazz.new_(P$.WavPlayer$1.$init$,[this, null]));
},1);

C$.$fields$=[['I',['state','loopCount','volumeLevel'],'O',['data','byte[]','clip','javax.sound.sampled.Clip','volumeControl','javax.microedition.media.control.VolumeControl']]]

Clazz.newMeth(C$, 'c$$BA',  function (data) {
;C$.$init$.apply(this);
this.data=data;
}, 1);

Clazz.newMeth(C$, 'realize$',  function () {
if (this.state == 0) {
return;
}try {
if (this.clip == null ) {
this.clip=$I$(1).getClip$();
this.clip.open$javax_sound_sampled_AudioInputStream($I$(1,"getAudioInputStream$java_io_InputStream",[Clazz.new_($I$(2,1).c$$BA,[this.data])]));
}this.state=200;
} catch (e) {
if (Clazz.exceptionOf(e,"java.io.IOException") || Clazz.exceptionOf(e,"javax.sound.sampled.UnsupportedAudioFileException") || Clazz.exceptionOf(e,"javax.sound.sampled.LineUnavailableException")){
throw Clazz.new_(Clazz.load('javax.microedition.media.MediaException').c$$S,[e.getMessage$()]);
} else {
throw e;
}
}
});

Clazz.newMeth(C$, 'prefetch$',  function () {
if (this.state != 0) {
this.state=300;
}});

Clazz.newMeth(C$, 'start$',  function () {
if (this.state == 0) {
return;
}if (this.clip == null ) {
this.realize$();
}try {
this.clip.setFramePosition$I(0);
if (this.loopCount == -1 || this.loopCount >= 999 ) {
this.clip.loop$I(-1);
} else if (this.loopCount > 1) {
this.clip.loop$I(this.loopCount - 1);
}this.clip.start$();
this.state=400;
} catch (e) {
if (Clazz.exceptionOf(e,"Exception")){
throw Clazz.new_(Clazz.load('javax.microedition.media.MediaException').c$$S,[e.getMessage$()]);
} else {
throw e;
}
}
});

Clazz.newMeth(C$, 'stop$',  function () {
if (this.clip != null  && this.clip.isRunning$() ) {
this.clip.stop$();
this.clip.setFramePosition$I(0);
}if (this.state == 400) {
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
if (this.clip != null  && this.clip.isOpen$() ) {
this.clip.close$();
this.clip=null;
}this.state=200;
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
if (controlType != null  && controlType.endsWith$S("VolumeControl") ) {
return this.volumeControl;
}return null;
});

Clazz.newMeth(C$);
})();
;Clazz.setTVer('3.3.1-v5');//Created 2026-06-24 21:53:17 Java2ScriptVisitor version 3.3.1-v5 net.sf.j2s.core.jar version 3.3.1-v5
