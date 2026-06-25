(function(){var P$=Clazz.newPackage("edge"),I$=[[0,'java.util.concurrent.CountDownLatch','javax.swing.Timer','Thread']],I$0=I$[0],$I$=function(i,n){return((i=(I$[i]||(I$[i]=Clazz.load(I$0[i])))),!n&&i.$load$&&Clazz.load(i,2),i)};
/*c*/var C$=Clazz.newClass(P$, "GameTick");

C$.$clinit$=2;

Clazz.newMeth(C$, '$init$', function () {
},1);

Clazz.newMeth(C$, 'c$',  function () {
;C$.$init$.apply(this);
}, 1);

Clazz.newMeth(C$, 'elapsedMs$J$I',  function (startTick, nowTick) {
return Long.$mul((Long.$sub(nowTick,startTick)),45);
}, 1);

Clazz.newMeth(C$, 'ticksPerSecond$',  function () {
return Math.max(1, 22);
}, 1);

Clazz.newMeth(C$, 'ticksForWallMs$I',  function (wallMs) {
return Math.max(1, ((wallMs + 45 - 1)/45|0));
}, 1);

Clazz.newMeth(C$, 'frameWaitMs$I',  function (delayMs) {
if (delayMs <= 0) {
return;
}var latch=Clazz.new_($I$(1,1).c$$I,[1]);
var t=Clazz.new_([delayMs, ((P$.GameTick$lambda1||
(function(){/*m*/var C$=Clazz.newClass(P$, "GameTick$lambda1", function(){Clazz.newInstance(this, arguments[0],1,C$);}, null, 'java.awt.event.ActionListener', 1);

C$.$clinit$=2;

Clazz.newMeth(C$, '$init$', function () {
},1);
/*lambda_E*/
Clazz.newMeth(C$, ['actionPerformed$java_awt_event_ActionEvent','actionPerformed$O'],  function (e) {
(e.getSource$()).stop$();
this.$finals$.latch.countDown$();
});
})()
), Clazz.new_(P$.GameTick$lambda1.$init$,[this, {latch:latch}]))],$I$(2,1).c$$I$java_awt_event_ActionListener);
t.setRepeats$Z(false);
t.start$();
try {
latch.await$();
} catch (ie) {
if (Clazz.exceptionOf(ie,"InterruptedException")){
$I$(3).currentThread$().interrupt$();
} else {
throw ie;
}
}
}, 1);
})();
;Clazz.setTVer('3.3.1-v5');//Created 2026-03-31 22:30:34 Java2ScriptVisitor version 3.3.1-v5 net.sf.j2s.core.jar version 3.3.1-v5
