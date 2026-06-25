package edge;

import java.io.InputStream;
import java.util.Hashtable;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

public class EdgeConfig {

    static String f14a;

    static Hashtable f15a;

    public static boolean f16a;
    public static boolean b;

    public static int f17b;
    public static boolean c;
    public static boolean d;

    public static int f18c;
    public static boolean e;
    public static boolean f;
    public static boolean g;

    public static int f19d;

    public static int f20e;
    public static boolean h;

    public static int f21f;
    public static boolean i;
    public static boolean j;
    public static boolean k;
    public static boolean l;

    public static int f22g;
    public static boolean m;

    public static int f23h;
    public static boolean n;

    public static int f24i;

    public static int f25j;

    public static int f26k;

    public static int f27l;
    public static boolean o;
    public static boolean p;

    public static int f28m;
    public static boolean q;
    public static boolean r;
    public static boolean s;
    public static boolean t;
    public static boolean u;
    public static boolean v;
    public static boolean w;
    public static boolean x;
    public static boolean y;
    public static boolean z;
    public static boolean A;
    public static boolean B;
    public static boolean C;
    public static boolean D;
    public static boolean E;
    public static boolean F;
    public static boolean G;
    public static boolean H;
    public static boolean I;
    public static boolean K;
    public static boolean L;
    public static boolean M;
    public static boolean N;
    public static boolean O;
    public static boolean P;

    private static Player[] f33a;

    private static String[] f34a;

    private static String[] f35b;

    private static boolean[] f36a;
    static int a = -1;

    public static int[][] f29a = new int[19][];

    public static int[] f30a = null;
    public static boolean J = true;

    public static int f31n = 4096;

    public static int[] f32b = null;

    private static int f37o = -1;

    private static final String[] f38c = {"mid", "audio/midi", "wav", "audio/x-wav", "amr", "audio/amr"};

    private static long f39b = 0;

    public static long f40a = 0;
    public static boolean Q = false;
    private static boolean R = false;

    static boolean a(int i2, int i3) {
        String strM12a;
        return (f15a == null || (strM12a = m12a(i2, i3)) == null || strM12a.equals("")) ? false : true;
    }

    static int m11a(int i2, int i3) {
        String strM12a;
        if (f15a == null || (strM12a = m12a(i2, i3)) == null || strM12a.equals("")) {
            return -999;
        }
        return Integer.valueOf(strM12a).intValue();
    }

    static String m12a(int i2, int i3) {
        if (f15a == null) {
            return null;
        }
        if (a != i2) {
            f14a = (String) f15a.get(new Integer(i2));
            if (f14a == null) {
                a = -1;
                return null;
            }
            a = i2;
        }
        return a(f14a, i3, ',');
    }

    static String a(String str, int i2, char c2) {
        int iIndexOf = -1;
        for (int i3 = 0; i3 < i2; i3++) {
            iIndexOf = str.indexOf(c2, iIndexOf + 1);
            if (iIndexOf == -1) {
                return null;
            }
        }
        int iIndexOf2 = str.indexOf(c2, iIndexOf + 1);
        return iIndexOf2 == -1 ? str.substring(iIndexOf + 1).trim() : str.substring(iIndexOf + 1, iIndexOf2).trim();
    }

    static int a(int i2) {
        int i3;
        int i4 = 0;
        do {
            i3 = i4;
            i4++;
        } while (m12a(i2, i3) != null);
        return i4 - 1;
    }

    public static void a() {
        System.out.println("processInfVariables");
        f16a = a(1, 0);
        b = a(2, 0);
        f17b = m11a(2, 1);
        c = a(3, 0);
        d = a(11, 0);
        f18c = m11a(11, 1);
        e = a(12, 0);
        f = a(13, 0);
        g = a(21, 0);
        f19d = m11a(21, 1);
        f20e = m11a(21, 2);
        h = a(23, 0);
        f21f = m11a(23, 1);
        i = a(41, 0);
        if (i) {
            for (int i2 = 0; i2 < f29a.length; i2++) {
                String strM12a = m12a(41, i2 + 1);
                if (strM12a != null) {
                    int i3 = 0;
                    while (a(strM12a, i3, ':') != null) {
                        i3++;
                    }
                    if (i3 > 0) {
                        f29a[i2] = new int[i3];
                        for (int i4 = 0; i4 < f29a[i2].length; i4++) {
                            try {
                                f29a[i2][i4] = Integer.parseInt(a(strM12a, i4, ':'));
                            } catch (NumberFormatException e2) {
                                f29a[i2][i4] = -999;
                            }
                        }
                    }
                }
            }
        }
        if (a(228, 0)) {
            int iA = a(228);
            f30a = new int[iA];
            for (int i5 = 0; i5 < iA; i5++) {
                f30a[i5] = m11a(228, 1 + i5);
            }
        }
        j = a(42, 0);
        k = a(60, 0);
        l = a(61, 0);
        f22g = m11a(61, 1);
        m = a(63, 0);
        f23h = m11a(63, 1);
        n = a(68, 0);
        f24i = m11a(68, 1);
        f25j = m11a(68, 2);
        f26k = m11a(68, 3);
        f27l = m11a(68, 4);
        o = a(73, 0);
        p = a(74, 0);
        f28m = m11a(74, 1);
        q = a(76, 0);
        r = a(77, 0);
        s = a(78, 0);
        t = a(79, 0);
        u = a(80, 0);
        v = a(81, 0);
        w = a(82, 0);
        x = a(83, 0);
        y = a(102, 0);
        D = a(201, 0);
        E = a(202, 0);
        G = a(203, 0);
        F = a(227, 0);
        z = a(131, 0);
        A = m11a(131, 1) == 1;
        B = m11a(131, 1) == 2;
        C = m11a(131, 1) == 3;
        I = a(208, 0);
        J = a(241, 0);
        f31n = m11a(248, 0);
        if (f31n == -999) {
            f31n = 4096;
        }
        K = a(247, 0);
        L = a(225, 0);
        M = a(249, 0);
        N = a(250, 0);
        O = a(251, 0);
        P = a(252, 0);
        H = a(245, 0);
        /* Java SE desktop port: accelerometer is not used; arrow / WASD / numpad control only. */
        J = true;
    }

    public static boolean m13a() {
        System.out.println("[Edge load] boxal.inf (game configuration)");
        try {
            InputStream resourceAsStream = CGame.class.getResourceAsStream("/assets/boxal.inf");
            if (resourceAsStream == null) {
                System.out.println("no stream");
                return false;
            }
            try {
                StringBuffer stringBuffer = new StringBuffer();
                f15a = new Hashtable();
                while (true) {
                    int i2 = resourceAsStream.read();
                    if (i2 == -1) {
                        resourceAsStream.close();
                        a();
                        f15a = null;
                        return true;
                    }
                    char c2 = (char) i2;
                    if (c2 == '\n') {
                        String string = stringBuffer.toString();
                        int iIndexOf = string.indexOf(44);
                        if (iIndexOf == -1) {
                            iIndexOf = string.length() - 1;
                        }
                        f15a.put(new Integer(Integer.parseInt(string.substring(0, iIndexOf))), string);
                        stringBuffer.delete(0, stringBuffer.length());
                    } else {
                        stringBuffer.append(c2);
                    }
                }
            } catch (Exception e2) {
                System.out.println(e2.toString());
                return false;
            }
        } catch (Exception e3) {
            System.out.println(e3.toString());
            return false;
        }
    }

    public static final void a(String[] strArr, boolean[] zArr) {
        try {
            f34a = strArr;
            f36a = zArr;
            for (int i2 = 0; i2 < f34a.length; i2++) {
                if (f34a[i2] != null && f34a[i2].length() < 1) {
                    f34a[i2] = null;
                }
                if (f34a[i2] != null && f34a[i2].charAt(0) != '/') {
                    f34a[i2] = new StringBuffer().append("/").append(f34a[i2]).toString();
                }
            }
            if (n) {
                return;
            }
            f35b = new String[f34a.length];
            int i3 = f23h - 1;
            for (int i4 = 0; i4 < f35b.length; i4++) {
                if (f34a[i4] != null) {
                    String lowerCase = f34a[i4].toLowerCase();
                    for (int i5 = 0; i5 < f38c.length / 2; i5++) {
                        int iIndexOf = lowerCase.indexOf(f38c[i5 * 2]);
                        if (iIndexOf > -1) {
                            if (f36a == null || !f36a[i4] || i3 >= 3 || !m) {
                                f35b[i4] = f38c[(i5 * 2) + 1];
                            } else {
                                f34a[i4] = new StringBuffer().append(f34a[i4].substring(0, iIndexOf)).append(f38c[i3 * 2]).toString();
                                f35b[i4] = f38c[(i3 * 2) + 1];
                            }
                        }
                    }
                }
            }
            if (u) {
                f33a = new Player[1];
            } else {
                f33a = new Player[f34a.length];
                for (int i6 = 0; i6 < f33a.length; i6++) {
                    b(i6);
                }
            }
        } catch (Exception e2) {
            System.out.println(new StringBuffer().append("sound error").append(e2.toString()).toString());
        }
    }

    private static final void b(int i2) {
        int i3 = i2;
        if (n) {
            return;
        }
        if (u) {
            i3 = 0;
        }
        if (f34a[i2] == null) {
            return;
        }
        try {
            f33a[i3] = Manager.createPlayer(a(f34a[i2]), f35b[i2]);
        } catch (Throwable th) {
            System.out.println(new StringBuffer().append("unable to load ").append(f34a[i2]).append("mime ").append(f35b[i2]).toString());
        }
    }

    private static final void a(int i2, int i3, int i4) {
        if (i2 > f25j) {
            i2 = f25j;
        }
        if (i2 < f24i) {
            i2 = f24i;
        }
        if (i3 < f26k) {
            i3 = f26k;
        }
        if (i4 > f27l) {
            i4 = f27l;
        }
        try {
            Manager.playTone(i2, i3, i4);
        } catch (Exception e2) {
        }
    }

    public static final void m14a(int i2, int i3) {
        if (i2 < 0) {
            return;
        }
        try {
            if (n) {
                if (i2 % 2 == 1) {
                    a(40, 200, 80);
                    return;
                } else {
                    a(50, 120, 70);
                    return;
                }
            }
            if (f33a == null) {
                return;
            }
            if (f36a != null) {
                if (!f36a[i2] && !l) {
                    return;
                }
                if (f36a[i2] && !m) {
                    return;
                }
            }
            if (w) {
                m15a(i2);
            }
            int i4 = i2;
            if (u) {
                if (f37o != i2 || v) {
                    b(i2);
                }
                i4 = 0;
                f37o = i2;
            }
            if (f33a[i4] == null) {
                return;
            }
            if (s) {
                f33a[i4].realize();
            }
            if (r) {
                f33a[i4].prefetch();
            }
            if (p) {
                try {
                    VolumeControl control =
                        (VolumeControl) f33a[i4].getControl("javax.microedition.media.control.VolumeControl");
                    if (control != null) {
                        control.setLevel(f28m);
                    }
                } catch (Exception e2) {
                }
            }
            if (x && i3 == -1) {
                f33a[i4].setLoopCount(999);
            } else {
                f33a[i4].setLoopCount(i3);
            }
            f33a[i4].start();
        } catch (Throwable th) {
            System.out.println(new StringBuffer().append("play error").append(th.toString()).toString());
        }
    }

    public static final void m15a(int i2) {
        if (n || f33a == null) {
            return;
        }
        int i3 = i2;
        if (u) {
            i3 = 0;
            f37o = -1;
        }
        if (f33a[i3] == null) {
            return;
        }
        if (p) {
            try {
                VolumeControl control =
                    (VolumeControl) f33a[i3].getControl("javax.microedition.media.control.VolumeControl");
                if (control != null) {
                    control.setLevel(0);
                }
            } catch (Exception e2) {
            }
        }
        try {
            f33a[i3].stop();
            if (t) {
                f33a[i3].deallocate();
            }
            if (u && v) {
                f33a[i3].close();
                f33a[i3] = null;
                f37o = -1;
            }
        } catch (Exception e3) {
        }
    }

    public static final void b() {
        if (f33a == null) {
            return;
        }
        for (int i2 = 0; i2 < f33a.length; i2++) {
            m15a(i2);
        }
    }

    public static final boolean m16b() {
        if (!d) {
            return false;
        }
        if (f39b != 0) {
            f40a = System.currentTimeMillis() - f39b;
            if (f40a > f18c && !Q) {
                f39b = System.currentTimeMillis();
                return true;
            }
        }
        f39b = System.currentTimeMillis();
        Q = false;
        return false;
    }

    public static final int a(Canvas canvas, int i2) {
        if (f30a != null) {
            for (int i3 = 0; i3 < f30a.length; i3++) {
                if (i2 == f30a[i3]) {
                    return -999;
                }
            }
        }
        if (i) {
            if (f32b == null) {
                f32b = new int[]{1000, 1001, canvas.getKeyCode(8), canvas.getKeyCode(1), canvas.getKeyCode(6), canvas.getKeyCode(2), canvas.getKeyCode(5), 49, 50, 51, 52, 53, 54, 55, 56, 57, 42, 48, 35};
            }
            for (int i4 = 0; i4 < f32b.length; i4++) {
                if (f29a[i4] == null) {
                    continue;
                }
                for (int i5 = 0; i5 < f29a[i4].length; i5++) {
                    if (f29a[i4][i5] == i2 || ((Math.abs(f29a[i4][i5]) == 21 || Math.abs(f29a[i4][i5]) == 22) && f29a[i4][i5] == (-i2))) {
                        return f32b[i4];
                    }
                }
            }
        }
        /* MIDP soft keys: desktop Canvas maps Esc / Backspace / F2 to KEY_SOFT2 (-7); game expects 1001. */
        if (i2 == -6) {
            return 1000;
        }
        if (i2 == -7) {
            return 1001;
        }
        return i2;
    }

    public static final boolean a(Canvas canvas, Graphics graphics) {
        if (!z) {
            return false;
        }
        boolean z2 = canvas.getWidth() < canvas.getHeight();
        if ((!z2 && A) || (z2 && B)) {
            R = true;
        } else if ((z2 && A) || (!z2 && B)) {
            R = false;
        }
        String[] strArr = {"PLEASE REORIENTATE HANDSET SCREEN", "RÉORIENTEZ L'ÉCRAN S'IL VOUS PLAÎT", "BITTE RICHTE DISPLAY NEU AUS", "RIPOSIZIONA SCHERMO", "REORIENTA LA PANTALLA DEL MÓVIL"};
        if (R) {
            graphics.getFont();
            graphics.setFont(Font.getFont(0, 0, 8));
            graphics.setColor(0);
            graphics.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
            graphics.setColor(-1);
            int height = (canvas.getHeight() - (strArr.length * 20)) >> 1;
            for (String str : strArr) {
                graphics.drawString(str, 7, height, 20);
                height += 20;
            }
        }
        return R;
    }

    public static InputStream a(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        String path = str.startsWith("/") ? str : "/" + str;
        if (path.startsWith("/assets/")) {
            return CGame.class.getResourceAsStream(path);
        }
        String tail = path.startsWith("/") ? path.substring(1) : path;
        return CGame.class.getResourceAsStream("/assets/" + tail);
    }
}
