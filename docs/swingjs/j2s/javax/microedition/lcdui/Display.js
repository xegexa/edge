(function(){var P$=Clazz.newPackage("javax.microedition.lcdui"),I$=[[0,'javax.swing.JFrame','java.awt.event.WindowAdapter','javax.swing.JMenuBar','javax.swing.JMenu','javax.swing.JMenuItem','javax.swing.JComboBox','javax.swing.JPanel','javax.swing.JLabel','javax.swing.JOptionPane','javax.swing.SwingUtilities']],I$0=I$[0],$I$=function(i,n){return((i=(I$[i]||(I$[i]=Clazz.load(I$0[i])))),!n&&i.$load$&&Clazz.load(i,2),i)};
/*c*/var C$=Clazz.newClass(P$, "Display");

C$.$clinit$=2;

Clazz.newMeth(C$, '$init$', function () {
},1);

C$.$fields$=[['O',['frame','javax.swing.JFrame','current','javax.microedition.lcdui.Displayable']]
,['O',['instance','javax.microedition.lcdui.Display']]]

Clazz.newMeth(C$, 'c$',  function () {
;C$.$init$.apply(this);
this.frame=Clazz.new_($I$(1,1).c$$S,["Edge"]);
this.frame.setDefaultCloseOperation$I(3);
this.frame.setResizable$Z(false);
this.frame.setUndecorated$Z(true);
this.frame.addWindowFocusListener$java_awt_event_WindowFocusListener(((P$.Display$1||
(function(){/*a*/var C$=Clazz.newClass(P$, "Display$1", function(){Clazz.newInstance(this, arguments[0],1,C$);}, Clazz.load('java.awt.event.WindowAdapter'), null, 1);

C$.$clinit$=2;

Clazz.newMeth(C$, '$init$', function () {
},1);

Clazz.newMeth(C$, 'windowGainedFocus$java_awt_event_WindowEvent',  function (e) {
if (Clazz.instanceOf(this.b$['javax.microedition.lcdui.Display'].current, "javax.microedition.lcdui.Canvas")) {
(this.b$['javax.microedition.lcdui.Display'].current).requestFocus$();
}});
})()
), Clazz.new_($I$(2,1),[this, null],P$.Display$1)));
this.frame.addWindowListener$java_awt_event_WindowListener(((P$.Display$2||
(function(){/*a*/var C$=Clazz.newClass(P$, "Display$2", function(){Clazz.newInstance(this, arguments[0],1,C$);}, Clazz.load('java.awt.event.WindowAdapter'), null, 1);

C$.$clinit$=2;

Clazz.newMeth(C$, '$init$', function () {
},1);

Clazz.newMeth(C$, 'windowActivated$java_awt_event_WindowEvent',  function (e) {
if (Clazz.instanceOf(this.b$['javax.microedition.lcdui.Display'].current, "javax.microedition.lcdui.Canvas")) {
(this.b$['javax.microedition.lcdui.Display'].current).requestFocus$();
}});
})()
), Clazz.new_($I$(2,1),[this, null],P$.Display$2)));
}, 1);

Clazz.newMeth(C$, 'setupGameMenu$java_util_function_IntConsumer$java_util_function_IntSupplier',  function (loadLevel, currentLevel1Based) {
var bar=Clazz.new_($I$(3,1));
var gameMenu=Clazz.new_($I$(4,1).c$$S,["Game"]);
gameMenu.setMnemonic$C("G");
var loadItem=Clazz.new_($I$(5,1).c$$S,["Load level\u2026"]);
loadItem.setMnemonic$C("L");
loadItem.addActionListener$java_awt_event_ActionListener(((P$.Display$lambda1||
(function(){/*m*/var C$=Clazz.newClass(P$, "Display$lambda1", function(){Clazz.newInstance(this, arguments[0],1,C$);}, null, 'java.awt.event.ActionListener', 1);

C$.$clinit$=2;

Clazz.newMeth(C$, '$init$', function () {
},1);
/*lambda_E*/
Clazz.newMeth(C$, ['actionPerformed$java_awt_event_ActionEvent','actionPerformed$O'],  function (e) {
var levels=Clazz.array(Integer, [21]);
for (var i=0; i < 21; i++) {
levels[i]=Integer.valueOf$I(i + 1);
}
var combo=Clazz.new_($I$(6,1).c$$OA,[levels]);
var cur=this.$finals$.currentLevel1Based.getAsInt$();
if (cur < 1) {
cur=1;
}if (cur > 21) {
cur=21;
}combo.setSelectedIndex$I(cur - 1);
var panel=Clazz.new_($I$(7,1));
panel.add$java_awt_Component(Clazz.new_($I$(8,1).c$$S,["Level:"]));
panel.add$java_awt_Component(combo);
var result=$I$(9).showConfirmDialog$java_awt_Component$O$S$I$I(this.b$['javax.microedition.lcdui.Display'].frame, panel, "Load level", 2, -1);
if (result == 0) {
var lvl=combo.getSelectedItem$();
if (lvl != null ) {
this.$finals$.loadLevel.accept$I(lvl.intValue$());
}}});
})()
), Clazz.new_(P$.Display$lambda1.$init$,[this, {loadLevel:loadLevel,currentLevel1Based:currentLevel1Based}])));
gameMenu.add$javax_swing_JMenuItem(loadItem);
bar.add$javax_swing_JMenu(gameMenu);
this.frame.setJMenuBar$javax_swing_JMenuBar(bar);
this.frame.pack$();
this.frame.setLocationRelativeTo$java_awt_Component(null);
});

Clazz.newMeth(C$, 'getDisplay$javax_microedition_midlet_MIDlet',  function (m) {
if (C$.instance == null ) {
C$.instance=Clazz.new_(C$);
}return C$.instance;
}, 1);

Clazz.newMeth(C$, 'shutdown$',  function () {
if (C$.instance != null  && C$.instance.frame != null  ) {
C$.instance.frame.dispose$();
C$.instance=null;
}}, 1);

Clazz.newMeth(C$, 'setCurrent$javax_microedition_lcdui_Displayable',  function (d) {
if (Clazz.instanceOf(this.current, "javax.microedition.lcdui.Canvas")) {
(this.current).hideNotifyInternal$();
}this.current=d;
this.frame.getContentPane$().removeAll$();
if (d == null ) {
this.frame.pack$();
return;
}if (Clazz.instanceOf(d, "javax.microedition.lcdui.Canvas")) {
var c=d;
this.frame.add$java_awt_Component(c.getPanel$());
this.frame.pack$();
this.frame.setLocationRelativeTo$java_awt_Component(null);
this.frame.setVisible$Z(true);
c.showNotifyInternal$();
c.requestFocus$();
}});

Clazz.newMeth(C$, 'getCurrent$',  function () {
return this.current;
});

Clazz.newMeth(C$, 'callSerially$Runnable',  function (r) {
$I$(10).invokeLater$Runnable(r);
});

Clazz.newMeth(C$, 'vibrate$I',  function (durationMillis) {
});
})();
;Clazz.setTVer('3.3.1-v5');//Created 2026-06-24 21:53:17 Java2ScriptVisitor version 3.3.1-v5 net.sf.j2s.core.jar version 3.3.1-v5
