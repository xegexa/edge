package edge;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Random;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;
import javax.microedition.rms.RecordComparator;
import javax.microedition.rms.RecordEnumeration;
import javax.microedition.rms.RecordFilter;
import javax.microedition.rms.RecordStore;

public class CGame extends MIDlet {

    static CGame f3a;
    static int d;
    static int e;
    static int f;

    static byte[] f8d;

    static short[] f11a;
    static Random a = new Random();

    static int f0a = 1;
    static int b = 1;

    static c f1a = null;

    static Thread f2a = null;

    static String f4a = null;

    static byte[] f5a = new byte[1];

    static byte[] f6b = new byte[2];

    static byte[] f7c = new byte[4];

    static byte[] f9e = {-119, 80, 78, 71, 13, 10, 26, 10};

    static byte[] f10f = {73, 72, 68, 82};
    static byte[] g = {80, 76, 84, 69};
    static byte[] h = {116, 82, 78, 83};
    static byte[] i = {73, 68, 65, 84};
    static byte[] j = {0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};

    static void a() {
        if (EdgeConfig.c) {
            return;
        }
        a(10);
    }

    static void a(int i2) {
        if (EdgeConfig.c) {
            return;
        }
    }

    static int m1a(int i2) {
        return Math.abs(a.nextInt() % i2);
    }

    public CGame() {
        if (EdgeConfig.c) {
            return;
        }
        System.gc();
    }

    public void startApp() {
        if (f1a != null) {
            return;
        }
        System.out.println("[Edge load] Edge — starting MIDlet");
        EdgeConfig.m13a();
        f3a = this;
        d = 0;
        f1a = new c();
        Display.getDisplay(this).setCurrent(f1a);
        c.b();
        if (EdgeConfig.f16a) {
            Display.getDisplay(this).callSerially(f1a);
        } else {
            f2a = new Thread(f1a);
            f2a.start();
        }
        c.d();
    }

    public void pauseApp() {
        if (f1a == null || !EdgeConfig.f) {
            return;
        }
        f1a.a(false);
    }

    public void destroyApp(boolean z) {
        EdgeConfig.b();
        f1a = null;
        f2a = null;
        Display.getDisplay(this).setCurrent((Displayable) null);
        if (f4a != null) {
            try {
                f3a.platformRequest(f4a);
            } catch (Exception e2) {
            }
        }
        notifyDestroyed();
    }

    void b() {
        d = 69;
        destroyApp(true);
    }

    static void b(int i2) {
        a(i2, 100);
    }

    static void a(int i2, int i3) {
        if (EdgeConfig.y) {
            return;
        }
        c cVar = f1a;
        if (c.f59c == 0) {
            return;
        }
        try {
            Display.getDisplay(f3a).vibrate((i2 * EdgeConfig.f31n) >> 12);
        } catch (Exception e2) {
        }
    }

    static void c() {
        c.j = c.f422g.length;
        c.f63d = new int[c.f422g.length];
        c.f64e = new int[c.f422g.length];
        c.f65f = new int[c.f422g.length];
        for (int i2 = 0; i2 < c.f422g.length; i2++) {
            c.f63d[i2] = 0;
            c.f64e[i2] = 0;
            c.f65f[i2] = 0;
        }
        if (EdgeConfig.J) {
            c.f405j = (byte) 0;
        } else {
            c.f405j = (byte) 1;
        }
        c.f57a = (byte) 1;
        c.f58b = (byte) 0;
        c.f59c = (byte) 1;
        c.f61h = 0;
        c.f56g = 0;
        c.f60d = (byte) 1;
        c.f62i = 0;
        d();
    }

    static boolean m2a() {
        c.j = c.f422g.length;
        c.f63d = new int[c.f422g.length];
        c.f64e = new int[c.f422g.length];
        c.f65f = new int[c.f422g.length];
        for (int i2 = 0; i2 < c.f422g.length; i2++) {
            c.f63d[i2] = 0;
            c.f64e[i2] = 0;
            c.f65f[i2] = 0;
        }
        InputStream inputStreamA = a("edge");
        if (inputStreamA == null) {
            return false;
        }
        c.f405j = (byte) m4a(inputStreamA);
        if (EdgeConfig.J) {
            c.f405j = (byte) 0;
        }
        c.f59c = (byte) m4a(inputStreamA);
        c.f60d = (byte) m4a(inputStreamA);
        if (c.f60d >= 5) {
            c.f60d = (byte) 4;
        }
        if (c.f50c) {
            c.f56g = 0;
        } else {
            c.f61h = m5a(inputStreamA);
            c.f56g = b(inputStreamA);
            c.f62i = m5a(inputStreamA);
            c.j = m5a(inputStreamA);
            if (c.j == c.f422g.length) {
                for (int i3 = 0; i3 < c.f422g.length; i3++) {
                    c.f63d[i3] = m5a(inputStreamA);
                    c.f64e[i3] = m5a(inputStreamA);
                    c.f65f[i3] = m5a(inputStreamA);
                }
            } else {
                c.j = c.f422g.length;
                c.f56g = 0;
            }
            c.k = m5a(inputStreamA);
        }
        a(inputStreamA);
        return true;
    }

    static void d() {
        ByteArrayOutputStream byteArrayOutputStreamM3a = m3a();
        if (EdgeConfig.J) {
            c.f405j = (byte) 0;
        }
        a(c.f405j, byteArrayOutputStreamM3a);
        a(c.f59c, byteArrayOutputStreamM3a);
        a(c.f60d, byteArrayOutputStreamM3a);
        a(c.f61h, byteArrayOutputStreamM3a);
        a((short) c.f56g, byteArrayOutputStreamM3a);
        a(c.f62i, byteArrayOutputStreamM3a);
        a(c.j, byteArrayOutputStreamM3a);
        for (int i2 = 0; i2 < c.j; i2++) {
            a(c.f63d[i2], byteArrayOutputStreamM3a);
            a(c.f64e[i2], byteArrayOutputStreamM3a);
            a(c.f65f[i2], byteArrayOutputStreamM3a);
        }
        a(c.k, byteArrayOutputStreamM3a);
        a("edge", byteArrayOutputStreamM3a);
        a(byteArrayOutputStreamM3a);
    }

    static ByteArrayOutputStream m3a() {
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            byteArrayOutputStream = byteArrayOutputStream2;
            return byteArrayOutputStream2;
        } catch (Exception e2) {
            return byteArrayOutputStream;
        }
    }

    static InputStream a(String str) {
        try {
            RecordStore recordStoreOpenRecordStore = RecordStore.openRecordStore(str, false);
            RecordEnumeration recordEnumerationEnumerateRecords = recordStoreOpenRecordStore.enumerateRecords((RecordFilter) null, (RecordComparator) null, false);
            ByteArrayInputStream byteArrayInputStream = recordEnumerationEnumerateRecords.hasNextElement() ? new ByteArrayInputStream(recordStoreOpenRecordStore.getRecord(recordEnumerationEnumerateRecords.nextRecordId())) : null;
            recordStoreOpenRecordStore.closeRecordStore();
            recordEnumerationEnumerateRecords.destroy();
            return byteArrayInputStream;
        } catch (Exception e2) {
            return null;
        }
    }

    /** Loads binary resources (levels, sprites, fonts) from {@code /assets/} only. */
    static InputStream b(String str) {
        try {
            String name = str.startsWith("/") ? str.substring(1) : str;
            return CGame.class.getResourceAsStream("/assets/" + name);
        } catch (Exception e2) {
            return null;
        }
    }

    static void a(ByteArrayOutputStream byteArrayOutputStream) {
        if (byteArrayOutputStream != null) {
            try {
                byteArrayOutputStream.close();
            } catch (Exception e2) {
            }
        }
    }

    static void a(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception e2) {
            }
        }
    }

    static void a(String str, ByteArrayOutputStream byteArrayOutputStream) {
        try {
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            RecordStore recordStoreOpenRecordStore = RecordStore.openRecordStore(str, true);
            if (recordStoreOpenRecordStore.getNumRecords() > 0) {
                recordStoreOpenRecordStore.setRecord(1, byteArray, 0, byteArray.length);
            } else {
                recordStoreOpenRecordStore.addRecord(byteArray, 0, byteArray.length);
            }
            recordStoreOpenRecordStore.closeRecordStore();
        } catch (Exception e2) {
        }
    }

    static void a(byte b2, ByteArrayOutputStream byteArrayOutputStream) {
        try {
            byteArrayOutputStream.write(b2);
        } catch (Exception e2) {
        }
    }

    static void a(short s, ByteArrayOutputStream byteArrayOutputStream) {
        try {
            byteArrayOutputStream.write(s & 255);
            byteArrayOutputStream.write((s >> 8) & 255);
        } catch (Exception e2) {
        }
    }

    static void a(int i2, ByteArrayOutputStream byteArrayOutputStream) {
        try {
            byteArrayOutputStream.write(i2 & 255);
            byteArrayOutputStream.write((i2 >> 8) & 255);
            byteArrayOutputStream.write((i2 >> 16) & 255);
            byteArrayOutputStream.write((i2 >> 24) & 255);
        } catch (Exception e2) {
        }
    }

    static void a(byte[] bArr, InputStream inputStream) {
        try {
            int i2 = inputStream.read(bArr, 0, bArr.length);
            while (i2 < bArr.length) {
                int i3 = i2;
                i2++;
                bArr[i3] = (byte) inputStream.read();
            }
        } catch (Exception e2) {
        }
    }

    static short m4a(InputStream inputStream) {
        try {
            inputStream.read(f5a);
        } catch (Exception e2) {
        }
        f = f5a[0] < 0 ? f5a[0] + 256 : f5a[0];
        return (short) f;
    }

    static short b(InputStream inputStream) {
        try {
            int i2 = inputStream.read(f6b, 0, f6b.length);
            while (i2 < 2) {
                int i3 = i2;
                i2++;
                f6b[i3] = (byte) inputStream.read();
            }
        } catch (Exception e2) {
        }
        f = (f6b[1] << 8) + f6b[0];
        if (f6b[0] < 0) {
            f += 256;
        }
        return (short) f;
    }

    static int m5a(InputStream inputStream) {
        try {
            int i2 = inputStream.read(f7c, 0, f7c.length);
            while (i2 < 4) {
                int i3 = i2;
                i2++;
                f7c[i3] = (byte) inputStream.read();
            }
        } catch (Exception e2) {
        }
        f = ((f7c[3] & 255) << 24) | ((f7c[2] & 255) << 16) | ((f7c[1] & 255) << 8) | (f7c[0] & 255);
        return f;
    }

    static String a(int i2, InputStream inputStream) {
        f8d = null;
        if (inputStream == null) {
            return null;
        }
        String str = null;
        try {
            f8d = new byte[i2];
            inputStream.read(f8d, 0, i2);
            str = new String(f8d);
            f8d = null;
        } catch (Exception e2) {
        }
        return str;
    }

    static void m6a(int i2, InputStream inputStream) {
        try {
            inputStream.skip(i2);
        } catch (Exception e2) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static void c(int i2) {
        c.m0loadLog(new StringBuffer().append("0.spr (vector sprite bank ").append(i2).append(")").toString());
        InputStream inputStreamB = b("0.spr");
        String hdr = a(3, inputStreamB);
        if (hdr == null || !hdr.equals("SPR")) {
            return;
        }
        int iB = b(inputStreamB);
        c.f261h[i2] = new short[iB];
        c.f262i[i2] = new short[iB];
        c.f264a[i2] = new byte[iB];
        c.f266a[i2] = new short[iB][];
        c.f265d[i2] = new byte[iB][];
        c.f267a[i2] = new byte[iB][][];
        c.f268b[i2] = new byte[iB][][];
        c.f269c[i2] = new byte[iB][][];
        for (int i3 = 0; i3 < iB; i3++) {
            short sB = b(inputStreamB);
            short sB2 = b(inputStreamB);
            c.f261h[i2][i3] = sB;
            c.f262i[i2][i3] = sB2;
            int iM4a = (byte) m4a(inputStreamB);
            c.f264a[i2][i3] = (byte) iM4a;
            c.f265d[i2][i3] = new byte[iM4a];
            c.f266a[i2][i3] = new short[iM4a];
            c.f267a[i2][i3] = new byte[iM4a][];
            c.f268b[i2][i3] = new byte[iM4a][];
            c.f269c[i2][i3] = new byte[iM4a][];
            for (int i4 = 0; i4 < iM4a; i4++) {
                short sM4a = m4a(inputStreamB);
                c.f265d[i2][i3][i4] = (byte) (sM4a & 15);
                int i5 = (sM4a >> 4) & 15;
                short sM4a2 = m4a(inputStreamB);
                c.f266a[i2][i3][i4] = sM4a2;
                c.f267a[i2][i3][i4] = new byte[sM4a2];
                c.f268b[i2][i3][i4] = new byte[sM4a2];
                c.f269c[i2][i3][i4] = new byte[sM4a2];
                if (i5 == 1) {
                    c.f268b[i2][i3][i4][0] = (byte) m4a(inputStreamB);
                }
                for (int i6 = 0; i6 < sM4a2; i6++) {
                    c.f267a[i2][i3][i4][i6] = (byte) m4a(inputStreamB);
                    c.f269c[i2][i3][i4][i6] = (byte) m4a(inputStreamB);
                    if (i5 == 0) {
                        c.f268b[i2][i3][i4][i6] = (byte) m4a(inputStreamB);
                    } else if (i6 > 0) {
                        c.f268b[i2][i3][i4][i6] = (byte) (c.f268b[i2][i3][i4][i6 - 1] + 1);
                    }
                }
            }
        }
        short sB3 = b(inputStreamB);
        c.f291W[i2] = sB3;
        c.f292j[i2] = new short[sB3];
        c.f293b[i2] = new short[sB3][];
        c.f294c[i2] = new short[sB3][];
        c.f295d[i2] = new short[sB3][];
        for (int i7 = 0; i7 < sB3; i7++) {
            short sB4 = b(inputStreamB);
            c.f292j[i2][i7] = sB4;
            c.f293b[i2][i7] = new short[sB4];
            c.f294c[i2][i7] = new short[sB4];
            c.f295d[i2][i7] = new short[sB4];
            for (int i8 = 0; i8 < sB4; i8++) {
                c.f293b[i2][i7][i8] = b(inputStreamB);
                c.f294c[i2][i7][i8] = b(inputStreamB);
                c.f295d[i2][i7][i8] = b(inputStreamB);
            }
        }
        c.f253v[i2] = true;
        a(inputStreamB);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static void d(int i2) {
        String str = "";
        if (i2 == 1) {
            str = "shadow.spr";
        } else if (i2 == 2) {
            str = "shadowall_01.spr";
        } else if (i2 == 3) {
            str = "shadowall_02.spr";
        } else if (i2 == 4) {
            str = "shadowall_03.spr";
        } else if (i2 == 5) {
            str = "shadowall_04.spr";
        } else if (i2 == 6) {
            str = "bumpers.spr";
        } else if (i2 == 7) {
            str = "prism_big.spr";
        } else if (i2 == 8) {
            str = "galaxia.spr";
        } else if (i2 == 9) {
            str = "ventilo.spr";
        } else if (i2 == 10) {
            str = "plateform.spr";
        } else if (i2 == 11) {
            str = "plateform_big.spr";
        } else if (i2 == 12) {
            str = "to_mini.spr";
        } else if (i2 == 13) {
            str = "intro.spr";
        } else if (i2 == 14) {
            str = "pff.spr";
        } else if (i2 == 16) {
            str = "switch_on.spr";
        } else if (i2 == 15) {
            str = "switch_off.spr";
        } else if (i2 == 17) {
            str = "star.spr";
        } else if (i2 == 18) {
            str = "star_2.spr";
        } else if (i2 == 19) {
            str = "star_3.spr";
        } else if (i2 == 20) {
            str = "horizontal.spr";
        } else if (i2 == 21) {
            str = "vertical.spr";
        } else if (i2 == 22) {
            str = "holo_switch.spr";
        }
        if (str.length() > 0) {
            c.m0loadLog(new StringBuffer().append("SPR ").append(str).toString());
        }
        InputStream inputStreamB = b(str);
        String hdr = a(3, inputStreamB);
        if (hdr == null || !hdr.equals("SPR")) {
            return;
        }
        int iM4a = m4a(inputStreamB);
        int iM4a2 = (byte) m4a(inputStreamB);
        byte[][] bArr = new byte[iM4a2][];
        byte[][] bArr2 = new byte[iM4a2][];
        int[] iArr = new int[iM4a2];
        int[] iArr2 = new int[iM4a2];
        for (int i3 = 0; i3 < iM4a2; i3++) {
            bArr[i3] = new byte[iM4a * 3];
            bArr2[i3] = new byte[iM4a];
            for (int i4 = 0; i4 < iM4a; i4++) {
                bArr[i3][0 + (i4 * 3)] = (byte) m4a(inputStreamB);
                bArr[i3][1 + (i4 * 3)] = (byte) m4a(inputStreamB);
                bArr[i3][2 + (i4 * 3)] = (byte) m4a(inputStreamB);
                bArr2[i3][i4] = (byte) m4a(inputStreamB);
            }
            iArr[i3] = m5a(inputStreamB);
            iArr2[i3] = m5a(inputStreamB);
        }
        int iB = b(inputStreamB);
        c.f258c[i2] = new byte[iB][];
        c.f259c[i2] = new int[iB];
        c.f261h[i2] = new short[iB];
        c.f262i[i2] = new short[iB];
        c.f263d[i2] = new int[iB];
        c.f260a[i2] = new Image[iB];
        for (int i5 = 0; i5 < iB; i5++) {
            short sB = b(inputStreamB);
            short sB2 = b(inputStreamB);
            int iM5a = m5a(inputStreamB);
            byte[] bArr3 = new byte[b(inputStreamB)];
            a(bArr3, inputStreamB);
            int iM5a2 = m5a(inputStreamB);
            c.f258c[i2][i5] = bArr3;
            c.f259c[i2][i5] = iM5a2;
            c.f261h[i2][i5] = sB;
            c.f262i[i2][i5] = sB2;
            c.f263d[i2][i5] = iM5a;
        }
        short sB3 = b(inputStreamB);
        c.f291W[i2] = sB3;
        if (sB3 > 0) {
            c.f292j[i2] = new short[sB3];
            c.f293b[i2] = new short[sB3][];
            c.f294c[i2] = new short[sB3][];
            c.f295d[i2] = new short[sB3][];
            c.f296e[i2] = new short[sB3][];
        }
        for (int i6 = 0; i6 < sB3; i6++) {
            short sB4 = b(inputStreamB);
            c.f292j[i2][i6] = sB4;
            c.f293b[i2][i6] = new short[sB4];
            c.f294c[i2][i6] = new short[sB4];
            c.f295d[i2][i6] = new short[sB4];
            c.f296e[i2][i6] = new short[sB4];
            for (int i7 = 0; i7 < sB4; i7++) {
                c.f295d[i2][i6][i7] = b(inputStreamB);
                if (c.f295d[i2][i6][i7] != -1) {
                    c.f293b[i2][i6][i7] = b(inputStreamB);
                    c.f294c[i2][i6][i7] = b(inputStreamB);
                    c.f296e[i2][i6][i7] = b(inputStreamB);
                } else {
                    c.f296e[i2][i6][i7] = 60;
                }
            }
        }
        c.f253v[i2] = true;
        c.f254a[i2] = bArr;
        c.f255a[i2] = iArr;
        c.f256b[i2] = bArr2;
        c.f257b[i2] = iArr2;
        a(inputStreamB);
    }

    static void e(int i2) {
        a(i2, false);
    }

    static void a(int i2, boolean z) {
        if (c.f258c[i2] != null) {
            for (int i3 = 0; i3 < c.f258c[i2].length; i3++) {
                c.f258c[i2][i3] = null;
                if (z) {
                    c.f260a[i2][i3] = null;
                }
            }
            c.f258c[i2] = (byte[][]) null;
        }
        c.f259c[i2] = null;
        c.f263d[i2] = null;
        c.f253v[i2] = false;
        c.f254a[i2] = (byte[][]) null;
        c.f255a[i2] = null;
        c.f256b[i2] = (byte[][]) null;
        c.f257b[i2] = null;
        if (z) {
            c.f261h[i2] = null;
            c.f262i[i2] = null;
            if (c.f292j[i2] != null) {
                for (int i4 = 0; i4 < c.f292j[i2].length; i4++) {
                    c.f293b[i2][i4] = null;
                    c.f294c[i2][i4] = null;
                    c.f295d[i2][i4] = null;
                    c.f296e[i2][i4] = null;
                }
                c.f292j[i2] = null;
                c.f293b[i2] = (short[][]) null;
                c.f294c[i2] = (short[][]) null;
                c.f295d[i2] = (short[][]) null;
                c.f296e[i2] = (short[][]) null;
            }
            if (c.f260a[i2] != null) {
                for (int i5 = 0; i5 < c.f260a[i2].length; i5++) {
                    c.f260a[i2][i5] = null;
                }
                c.f260a[i2] = null;
            }
        }
    }

    static int a(byte[] bArr, int i2, int i3) {
        int i4 = i2 + 1;
        bArr[i2] = (byte) ((i3 & (-16777216)) >> 24);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i3 & 16711680) >> 16);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((i3 & 65280) >> 8);
        int i7 = i6 + 1;
        bArr[i6] = (byte) (i3 & 255);
        return 4;
    }

    static Image a(int i2, int i3, int i4) {
        if (!c.f253v[i3]) {
            d(i3);
        }
        byte[] bArr = new byte[45 + c.f254a[i3][i2].length + 12 + c.f256b[i3][i2].length + 12 + c.f258c[i3][i4].length + 12];
        System.arraycopy(f9e, 0, bArr, 0, f9e.length);
        int length = 0 + f9e.length;
        int iA = length + a(bArr, length, 13);
        System.arraycopy(f10f, 0, bArr, iA, f10f.length);
        int length2 = iA + f10f.length;
        int iA2 = length2 + a(bArr, length2, c.f261h[i3][i4]);
        int iA3 = iA2 + a(bArr, iA2, c.f262i[i3][i4]);
        int i5 = iA3 + 1;
        bArr[iA3] = 8;
        int i6 = i5 + 1;
        bArr[i5] = 3;
        int i7 = i6 + 1;
        bArr[i6] = 0;
        int i8 = i7 + 1;
        bArr[i7] = 0;
        int i9 = i8 + 1;
        bArr[i8] = 0;
        int iA4 = i9 + a(bArr, i9, c.f263d[i3][i4]);
        int iA5 = iA4 + a(bArr, iA4, c.f254a[i3][i2].length);
        System.arraycopy(g, 0, bArr, iA5, g.length);
        int length3 = iA5 + g.length;
        System.arraycopy(c.f254a[i3][i2], 0, bArr, length3, c.f254a[i3][i2].length);
        int length4 = length3 + c.f254a[i3][i2].length;
        int iA6 = length4 + a(bArr, length4, c.f255a[i3][i2]);
        int iA7 = iA6 + a(bArr, iA6, c.f256b[i3][i2].length);
        System.arraycopy(h, 0, bArr, iA7, h.length);
        int length5 = iA7 + h.length;
        System.arraycopy(c.f256b[i3][i2], 0, bArr, length5, c.f256b[i3][i2].length);
        int length6 = length5 + c.f256b[i3][i2].length;
        int iA8 = length6 + a(bArr, length6, c.f257b[i3][i2]);
        int iA9 = iA8 + a(bArr, iA8, c.f258c[i3][i4].length);
        System.arraycopy(i, 0, bArr, iA9, i.length);
        int length7 = iA9 + i.length;
        System.arraycopy(c.f258c[i3][i4], 0, bArr, length7, c.f258c[i3][i4].length);
        int length8 = length7 + c.f258c[i3][i4].length;
        int iA10 = length8 + a(bArr, length8, c.f259c[i3][i4]);
        System.arraycopy(j, 0, bArr, iA10, j.length);
        int length9 = iA10 + j.length;
        Image imageCreateImage = null;
        try {
            imageCreateImage = Image.createImage(bArr, 0, bArr.length);
        } catch (Exception e2) {
        }
        return imageCreateImage;
    }

    public static int m7b(int i2) {
        return m8c(90 - i2);
    }

    public static int m8c(int i2) {
        int i3 = i2 % 360;
        if (i3 < 0) {
            i3 = 360 + i3;
        }
        if (i3 >= 0 && i3 <= 180) {
            return f11a[i3];
        }
        return f11a[180 - (i3 - 180)];
    }

    public static int a(long j2) {
        long j3 = (j2 + 4096) / 2;
        for (int i2 = 0; i2 < 12; i2++) {
            j3 = (j3 + ((j2 << 12) / j3)) >> 1;
        }
        return (int) j3;
    }
}
