(function(){var P$=Clazz.newPackage("edge"),I$=[[0,'javax.swing.Timer',['edge.GameTimer','.GameTick']]],I$0=I$[0],$I$=function(i,n){return((i=(I$[i]||(I$[i]=Clazz.load(I$0[i])))),!n&&i.$load$&&Clazz.load(i,2),i)};
/*c*/var C$=Clazz.newClass(P$, "GameTimer", function(){
Clazz.newInstance(this, arguments,0,C$);
});
C$.$classes$=[['GameTick',26]];

C$.$clinit$=2;

Clazz.newMeth(C$, '$init$', function () {
},1);

C$.$fields$=[['O',['canvas','edge.c','timer','javax.swing.Timer']]]

Clazz.newMeth(C$, 'c$$edge_c',  function (canvas) {
;C$.$init$.apply(this);
this.canvas=canvas;
}, 1);

Clazz.newMeth(C$, 'start$',  function () {
this.scheduleNext$J(0);
});

Clazz.newMeth(C$, 'scheduleNext$J',  function (delayMs) {
if (this.timer != null ) {
this.timer.stop$();
}var delay=Long.$ival(Math.min$J$J(Math.max$J$J(delayMs, 0), 2147483647));
this.timer=Clazz.new_([delay, Clazz.new_($I$(2,1).c$$edge_c,[this.canvas])],$I$(1,1).c$$I$java_awt_event_ActionListener);
this.timer.setRepeats$Z(false);
this.timer.start$();
});

Clazz.newMeth(C$, 'stop$',  function () {
if (this.timer != null ) {
this.timer.stop$();
this.timer=null;
}});

Clazz.newMeth(C$, 'computeFrameDelayMs$Z$I$Z$J$I',  function (edgeConfigB, configSleepMs, skipRepaint, workMs, frameBudgetMs) {
if (edgeConfigB) {
return configSleepMs;
} else if (!skipRepaint && Long.$le(workMs,frameBudgetMs ) ) {
return Long.$sub(frameBudgetMs,workMs);
} else if (!skipRepaint) {
return 1;
} else {
return 0;
}}, 1);
;
(function(){/*c*/var C$=Clazz.newClass(P$.GameTimer, "GameTick", function(){
Clazz.newInstance(this, arguments[0],false,C$);
}, null, 'java.awt.event.ActionListener');

C$.$clinit$=2;

Clazz.newMeth(C$, '$init$', function () {
},1);

C$.$fields$=[['O',['canvas','edge.c']]]

Clazz.newMeth(C$, 'c$$edge_c',  function (canvas) {
;C$.$init$.apply(this);
this.canvas=canvas;
}, 1);

Clazz.newMeth(C$, 'actionPerformed$java_awt_event_ActionEvent',  function (e) {
this.canvas.tickFrame$();
});

Clazz.newMeth(C$);
})()

Clazz.newMeth(C$);
})();
;Clazz.setTVer('3.3.1-v5');//Created 2026-06-24 21:53:17 Java2ScriptVisitor version 3.3.1-v5 net.sf.j2s.core.jar version 3.3.1-v5
