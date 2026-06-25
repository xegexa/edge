(function(){var P$=Clazz.newPackage("javax.microedition.rms"),I$=[];
/*c*/var C$=Clazz.newClass(P$, "RecordEnumerationImpl", null, null, 'javax.microedition.rms.RecordEnumeration');

C$.$clinit$=2;

Clazz.newMeth(C$, '$init$', function () {
},1);

C$.$fields$=[['I',['nextIndex'],'O',['store','javax.microedition.rms.RecordStore']]]

Clazz.newMeth(C$, 'c$$javax_microedition_rms_RecordStore',  function (store) {
;C$.$init$.apply(this);
this.store=store;
this.nextIndex=0;
}, 1);

Clazz.newMeth(C$, 'destroy$',  function () {
this.nextIndex=this.store.getNumRecords$();
});

Clazz.newMeth(C$, 'hasNextElement$',  function () {
return this.nextIndex < this.store.getNumRecords$();
});

Clazz.newMeth(C$, 'nextRecordId$',  function () {
if (!this.hasNextElement$()) {
throw Clazz.new_(Clazz.load('IllegalStateException'));
}++this.nextIndex;
return this.nextIndex;
});

Clazz.newMeth(C$);
})();
;Clazz.setTVer('3.3.1-v5');//Created 2026-06-24 21:53:17 Java2ScriptVisitor version 3.3.1-v5 net.sf.j2s.core.jar version 3.3.1-v5
