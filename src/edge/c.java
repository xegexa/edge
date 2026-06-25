package edge;

import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.media.Player;
import javax.microedition.media.PlayerListener;

final class c extends Canvas implements Runnable, PlayerListener {
    static c a;

    static boolean f42a;

    static String f43a;

    static String f44b;
    static int c;
    static boolean e;
    static boolean f;

    static int f51d;

    static int f52e;

    static int f53f;
    static boolean h;

    static int[] f54b;

    static int[] f55c;
    static boolean i;
    /** Console load tracing: true until {@link #b()} finishes initial startup. */
    static boolean fLoadingStartup = true;

    static int fLoadLastPrintedPct = -9999;
    static int j;

    static int[] f63d;

    static int[] f64e;

    static int[] f65f;
    static int n;
    static int o;
    static int p;
    static int q;

    static boolean f66j;
    static int r;
    static int s;
    static int t;
    static int u;
    static int v;
    static int w;

    static String[] f68b;

    static String[] f69c;
    static int x;
    static int y;
    static int z;
    static int A;
    static int B;
    static int C;

    static boolean f70l;

    static byte f71e;
    static int H;
    static int I;

    static short[][] f72a;

    static short[] f73a;
    static int J;
    static int K;
    static int L;

    static boolean f74m;
    static int M;
    static int N;
    static int O;
    static int P;
    static int Q;
    static int R;

    static String[] f75d;
    static int S;
    static int T;
    static int U;
    static int V;
    static int W;
    static int X;
    static int Y;
    static int Z;

    static boolean f76n;
    static int aa;
    static int ab;
    static int ac;

    static boolean f77o;

    static int[] f78g;

    static Image f79a;

    static Graphics f80a;

    static Image f81b;

    static Graphics f82b;
    static int ad;
    static int ae;
    static int af;
    static int ag;
    static int ah;
    static int ai;
    static int aj;
    static int ak;

    static Image f83c;

    static Image f84d;

    static Image f85e;

    static Image f86f;

    static Image f87g;

    static Image f88h;

    static Image f89i;

    static Image f90j;

    static Image f91k;

    static Image f92l;

    static Image f93m;

    static Image f94n;

    static Image f95o;

    static Image f96p;
    static int al;
    static int am;

    static Image[] f97a;

    static Image[] f98b;

    static int[] f99h;

    static int[] f100i;
    static int an;
    static int ao;
    static int ap;
    static int aq;

    static boolean f101p;

    static long f102c;

    static long f103d;
    static int au;
    static int av;

    static long f104e;

    static short[] f105b;

    static short[] f106c;

    static short[] f107d;

    static int[] f108j;

    static int[] f109k;

    static int[] f110l;

    static int[] f111m;

    static int[] f112n;

    static int[] f113o;

    static int[] f114p;

    static int[] f115q;

    static int[] f116r;

    static int[] f117s;

    static int[] f118t;

    static int[] f119u;

    static int[] f120v;

    static int[] f121w;

    static int[] f122x;

    static int[] f123y;

    static boolean[] f124a;

    static boolean[] f125b;

    static int[] f126z;

    static int[] f127A;

    static int[][][] f128a;

    static boolean[] f129c;

    static boolean[] f130d;

    static boolean[] f131e;

    static boolean[] f132f;

    static boolean[] f133g;

    static boolean[] f134h;

    static boolean[] f135i;

    static boolean[] f136j;

    static boolean[] f137k;

    static boolean[] f138l;

    static boolean[] f139m;

    static boolean[] f140n;

    static boolean[] f141o;

    static boolean[] f142p;

    static short[] f143e;

    static short f144a;

    static byte[] f145a;

    static short[] f146f;

    static short[] f147g;
    static int aw;

    static int[] f148B;

    static int[] f149C;

    static int[] f150D;

    static byte[] f151b;

    static byte[] f152c;

    static byte[] f153d;

    static byte[] f154e;

    static byte[] f155f;

    static short[] f156h;

    static short[] f157i;

    static byte[] f158g;

    static byte[] f159h;

    static boolean[] f160q;

    static short[] f161j;

    static short[][] f162b;

    static byte[] f163i;
    static int ax;

    static int[] f164E;

    static int[] f165F;

    static int[] f166G;

    static short[] f167k;

    static short[] f168l;
    static int ay;
    static int az;
    static int aA;

    static short[] f169m;

    static byte[] f170j;

    static byte[] f171k;

    static byte[] f172l;

    static byte[] f173m;

    static short[][] f174c;

    static short[][] f175d;

    static short[][] f176e;

    static short[] f177n;

    static short[] f178o;

    static short[] f179p;

    static short[] f180q;

    static short[] f181r;

    static short[] f182s;

    static int[] f183H;

    static int[] f184I;

    static int[] f185J;

    static short[] f186t;

    static short[] f187u;

    static short[] f188v;

    static byte[] f189n;

    static byte[] f190o;

    static short[] f191w;

    static byte[] f192p;

    static byte[] f193q;

    static byte[] f194r;

    static short[] f195x;

    static short[][] f196f;

    static short[][] f197g;

    static short f198b;

    static int[] f199K;

    static short f200c;
    static int aB;

    static int[] f201L;

    static int[] f202M;

    static int[] f203N;

    static int[] f204O;

    static int[] f205P;

    static int[] f206Q;

    static int[] f207R;

    static boolean[] f208r;
    static int aC;

    static int[] f209S;

    static int[] f210T;

    static int[] f211U;

    static byte[] f212s;

    static byte[] f213t;

    static byte[] f214u;

    static short[] f215y;
    static int aD;

    static int[] f216V;

    static int[] f217W;

    static int[] f218X;

    static int[] f219Y;

    static int[] f220Z;

    static int[] f221aa;

    static int[] f222ab;

    static int[] f223ac;
    static int aE;

    static short[] f224z;

    static short[] f225A;

    static short[] f226B;

    static short[] f227C;

    static byte[] f228v;

    static byte[] f229w;
    static int aF;
    static int aG;

    static int[] f230ad;

    static int[] f231ae;

    static int[] f232af;

    static byte[] f233x;

    static int[] f234ag;

    static boolean[] f235s;

    static byte[] f236y;
    static int aH;
    static int aI;
    static int aJ;
    static int aK;

    static boolean[] f237t;

    static int[] f238ah;

    static byte[] f239z;

    static short[] f240D;

    static byte[] f241A;

    static int[] f242ai;

    static int[] f243aj;

    static int[] f244ak;

    static byte[] f245B;

    static short[] f246E;

    static byte[] f247C;

    static int[] f248al;

    static int[] f249am;

    static boolean[] f250u;

    static byte[] f251D;

    static boolean[] f253v;

    static byte[][][] f254a;

    static int[][] f255a;

    static byte[][][] f256b;

    static int[][] f257b;

    static byte[][][] f258c;

    static int[][] f259c;

    static Image[][] f260a;

    static short[][] f261h;

    static short[][] f262i;

    static int[][] f263d;

    static byte[][] f264a;

    static byte[][][] f265d;

    static short[][][] f266a;

    static byte[][][][] f267a;

    static byte[][][][] f268b;

    static byte[][][][] f269c;

    static int[] f270an;

    static int[][] f271e;

    static short[] f272F;

    static short[] f273G;

    static short[] f274H;

    static short[] f275I;

    static short[] f276J;

    static short[] f277K;

    static short[] f278L;

    static short[] f279M;

    static short[] f280N;

    static short[] f281O;

    static short[] f282P;

    static int[] f283ao;

    static short[] f284Q;

    static short[] f285R;

    static short[] f286S;

    static short[] f287T;

    static short[] f288U;

    static short[] f289V;

    static short f290d;

    static short[] f291W;

    static short[][] f292j;

    static short[][][] f293b;

    static short[][][] f294c;

    static short[][][] f295d;

    static short[][][] f296e;

    static byte[][] f297b;

    static byte[][] f298c;

    static byte[][] f299d;

    static byte[][] f300e;

    static byte[][] f301f;

    static short f302e;

    static short f303f;

    static short f304g;

    static short f305h;

    static short f306i;

    static short f307j;

    static byte f308f;

    static byte[][] f309g;

    static byte[] f310E;

    static byte f311g;

    static short f312k;

    static short f313l;

    static short f314m;

    static short f315n;

    static short f316o;
    static int aL;
    static int aM;
    static int aO;
    static int aP;
    static int aQ;
    static int aR;
    static int aS;
    static int aT;
    static int aU;

    static short f317p;
    static int aV;

    static boolean f318r;
    static int aW;
    static int aX;
    static int aY;
    static int aZ;
    static int ba;
    static int bb;
    static int bc;
    static int bd;

    static int[] f319ap;

    static int[] f320aq;

    static int[] f321ar;

    static int[] f322as;

    static int[] f323at;

    static boolean[] f324w;

    static int[] f325au;

    static int[] f326av;

    static int[] f327aw;

    static int[] f328ax;

    static int[] f329ay;

    static boolean[] f330x;

    static int[] f331az;

    static boolean[] f332y;

    static int[] f333aA;

    static int[] f334aB;

    static int[] f335aC;

    static int[] f336aD;

    static int[] f337aE;

    static int[] f338aF;

    static int[] f339aG;

    static int[] f340aH;

    static int[] f341aI;

    static int[] f344aL;

    static int[] f345aM;
    static int bf;
    static int bg;

    static int[] f346aN;

    static int[] f347aO;

    static int[] f348aP;

    static int[] f349aQ;
    static int bh;

    static int[] f350aR;

    static int[] f351aS;

    static int[] f352aT;

    static boolean f353s;

    static boolean f354t;

    static boolean f355u;
    static int bi;
    static int bj;
    static int bl;
    static int bm;
    static int bn;
    static int bo;
    static int bp;
    static int bq;
    static int br;
    static int bs;
    static int bt;
    static int bu;
    static int bv;
    static int bw;
    static int bx;

    static boolean f368w;
    static int bz;
    static int bB;

    static Image f378q;

    static Image f379r;

    static int[] f382aY;

    static int[] f383aZ;

    static int[] f386ba;

    static int[] f387bb;

    static String f390c;

    static byte f391h;

    static byte f392i;

    static short f393q;

    static byte[] f394H;

    static byte[][] f395i;

    static byte[][] f396j;

    static byte[][] f397k;

    static byte[][] f398l;
    static int bE;
    static int bF;
    static int bG;
    static int bH;
    static int bI;
    static int bJ;

    static int bM;
    static int bN;

    static int[] f404bc;
    static int bO;
    static int bP;
    static int bQ;
    static int bR;
    static int bS;
    static int bT;
    static int bW;
    static int bX;
    static int bY;
    static int bZ;

    static boolean f406J;
    static int ca;

    static long f410i;
    static int cf;

    public boolean f413K = false;

    public boolean f414L = true;

    public boolean f415M = true;
    static int cl;
    static int cm;
    static int cn;
    static int co;
    static int cp;
    static int cq;
    static int cr;
    static int cs;
    static int ct;
    static int cu;
    static int cv;
    static int cw;
    static int cx;
    static int cy;
    static int cz;
    static int cA;
    static int cB;
    static int cC;
    static int cD;
    static int cE;
    static int cF;
    static int cG;
    static int cH;
    static int cI;
    static int cJ;
    static int cK;
    static int cL;

    static boolean f416N;

    static boolean f417O;
    static int cM;
    static int cN;

    static int[] f418be;

    static String[] f419f;

    static short[] f420Y;

    static short[] f421Z;

    static int f41a = 290;
    static int b = 600;

    static String[] f45a = {"fr-FR", "en-GB", "de-DE", "es-ES", "it-IT"};

    static int[] f46a = new int[5];

    static long f47a = 0;

    static boolean f48b = false;

    static long f49b = 120000;

    static boolean f50c = false;
    static boolean d = false;
    static boolean g = false;

    static int f56g = 0;

    static byte f57a = 0;

    static byte f58b = 0;

    static byte f59c = 1;

    static byte f60d = 1;

    static int f61h = 0;

    static int f62i = 0;
    static int k = 0;
    static int l = 0;
    static int m = 0;

    static boolean f67k = false;
    static int D = -1;
    static int E = -1;
    static int F = -1;
    static int G = 0;
    static int ar = 0;
    static int as = 0;
    static int at = 0;

    static boolean f252q = false;
    static int aN = -1;

    static int[] f342aJ = {8192, 8192};

    static int[] f343aK = {1024, 26};
    static int be = 128;

    static boolean f356v = false;
    static int bk = 0;

    static int[] f357aU = {16740746, 16736222, 14768383, 12087039, 8229119, 5351167, 4177151, 915338, 4652882, 8257343, 13434624, 16760638, 16750401};

    static int[] f358aV = {16689590, 16687083, 15638014, 13871614, 11910910, 10604542, 9886462, 4061341, 8454021, 11403098, 15659548, 16765557, 16760196};

    static byte[] f359F = {-1, -1, -1, 2, 3, 0, 1, 0, 1, 2, 3, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 1, 1, 1, 1, -1, -1, -1, -1, -1, -1, -1, -1, 2, 2, 2, 2, 3, 3, 3, 3, 2, 2, 2, 2, 3, 3, 3, 3, -1, -1, -1, -1, -1, -1, -1, -1};

    static byte[] f360G = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 4, 5, 6, 7, 8, 9, 10, 11, 4, 5, 6, 7, 8, 9, 10, 11, 7, 7, 7, 6, 6, 5, 7, 7, 7, 6, 6, 5, 11, 11, 11, 10, 10, 9, 11, 11, 11, 10, 10, 9, -1, -1, -1, -1, -1, -1, -1, -1, 4, 5, 6, 7, 8, 9, 10, 11, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 4, 5, 6, 7, 8, 9, 10, 11, -1, -1, -1, -1, -1, -1, -1, -1};

    static byte[][] f361h = {new byte[]{0, 0, 3, 1, 0, 1, 1, 3, 2, 1, 1, 3, 0, 4, 3, 1}, new byte[]{1, 0, 1, 1, 2, 0, 1, 5}, new byte[]{0, 0, 2, 1, 2, 0, 1, 3, 0, 2, 2, 1, 0, 3, 1, 2, 1, 4, 2, 1}, new byte[]{0, 0, 2, 1, 2, 0, 1, 5, 1, 2, 1, 1, 0, 4, 2, 1}, new byte[]{0, 0, 1, 3, 1, 2, 1, 1, 2, 0, 1, 5}, new byte[]{0, 0, 3, 1, 0, 1, 1, 1, 0, 2, 3, 1, 2, 3, 1, 1, 0, 4, 3, 1}, new byte[]{0, 0, 1, 5, 1, 0, 2, 1, 1, 2, 2, 1, 2, 3, 1, 1, 1, 4, 2, 1}, new byte[]{0, 0, 3, 1, 2, 1, 1, 4}, new byte[]{0, 0, 1, 5, 2, 0, 1, 5, 1, 0, 1, 1, 1, 2, 1, 1, 1, 4, 1, 1}, new byte[]{0, 0, 1, 3, 2, 0, 1, 5, 1, 0, 1, 1, 1, 2, 1, 1, 0, 4, 2, 1}, new byte[]{0, 0, 1, 6, 1, 0, 1, 5, 2, 0, 1, 4}};

    static Font f362a = Font.getFont(32, 0, 8);

    static Font f363b = Font.getFont(32, 1, 8);

    static Font f364c = Font.getFont(32, 0, 0);

    static Font f365d = Font.getFont(32, 1, 0);

    static Font f366e = Font.getFont(32, 0, 16);

    static Font f367f = Font.getFont(32, 1, 16);
    static int by = 8;

    static int[] f369aW = {39, 68, 0, 0, 0, 12, 6, 12, 6, 0, 6, 12, 12, 12, 12, 0, 64, 51, 0, 0, 0, 6, 0, 9, 6, 9, 12, 9, 12, 6, 12, 0, 99, 28, 0, 0, 0, 12, 12, 12, 12, 0, 6, 0, 6, 3, 6, 6, 130, 8, 0, 0, 0, 12, 6, 12, 6, 0, 6, 12, 12, 12, 12, 0};

    static int[] f370aX = {2236962, 3289650, 4934475, 7237230, 10855845, 7895160, 0, 10855845};

    static String[] f371e = {"Français", "English", "Deutsch", "Español", "Italiano"};

    static Graphics f372c = null;

    static boolean f373x = false;

    static boolean f374y = true;

    static boolean f375z = false;

    static long f376f = 0;

    static long f377g = 0;
    static int bA = 0;

    static boolean f380A = false;

    static boolean f381B = false;
    static int bC = 0;

    static boolean f384C = false;

    static boolean f385D = false;

    static boolean f388E = false;

    static boolean f389F = false;
    static int bD = 4;

    static boolean f399G = false;

    static long f400h = 0;

    static boolean f401H = false;

    static boolean f402I = true;
    static int bK = 99;
    static int bL = 99;

    static byte f405j = 1;
    static int bU = 0;
    static int bV = 0;
    static int cb = -1;
    static int cc = 0;
    static int cd = 6;
    static int ce = 2;

    private static int[] f407bf = new int[3];

    private static String[] f408i = new String[3];

    static short[] f411X = {0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7, 7, 7, 8, 8, 8, 8, 8, 9, 9, 9, 9, 10, 10, 10, 10, 11, 11, 11, 11, 11, 12, 12, 12, 12, 13, 13, 13, 13, 14, 14, 14, 14, 14, 15, 15, 15, 15, 16, 16, 16, 16, 17, 17, 17, 17, 17, 18, 18, 18, 18, 19, 19, 19, 19, 20, 20, 20, 20, 21, 21, 21, 21, 22, 22, 22, 22, 22, 23, 23, 23, 23, 24, 24, 24, 24, 25, 25, 25, 25, 26, 26, 26, 26, 27, 27, 27, 27, 28, 28, 28, 28, 29, 29, 29, 30, 30, 30, 30, 31, 31, 31, 31, 32, 32, 32, 32, 33, 33, 33, 33, 34, 34, 34, 35, 35, 35, 35, 36, 36, 36, 36, 37, 37, 37, 38, 38, 38, 38, 39, 39, 39, 40, 40, 40, 41, 41, 41, 41, 42, 42, 42, 43, 43, 43, 44, 44, 44, 44, 45, 45, 45, 46, 46, 46, 47, 47, 47, 48, 48, 48, 49, 49, 49, 50, 50, 51, 51, 51, 52, 52, 52, 53, 53, 53, 54, 54, 55, 55, 55, 56, 56, 57, 57, 57, 58, 58, 59, 59, 60, 60, 61, 61, 61, 62, 62, 63, 63, 64, 64, 65, 66, 66, 67, 67, 68, 69, 69, 70, 70, 71, 72, 73, 73, 74, 75, 76, 77, 78, 79, 81, 82, 84, 90};
    static int cg = 3;
    static int ch = 0;
    static int ci = 0;
    static int cj = 0;
    static int ck = 0;

    static int[] f412bd = {5263440, 5526612, 5789784, 6052956, 6316128, 6579300, 6842472, 7105644, 7368816, 7631988, 7895160, 8158332, 8421504};

    static String[] f422g = {"level309.bin", "level300.bin", "level310.bin", "level36.bin", "level201.bin", "level37.bin", "level311.bin", "level38.bin", "level59.bin", "level301.bin", "level40.bin", "level43.bin", "level206.bin", "level312.bin", "level44.bin", "level42.bin", "level315.bin", "level45.bin", "level46.bin", "level60.bin", "level307.bin", "level48.bin", "level202.bin", "level305.bin", "level41.bin", "level303.bin", "level49.bin", "level302.bin", "level204.bin", "level304.bin", "level52.bin", "level308.bin", "level50.bin", "level306.bin", "level51.bin", "level313.bin", "level47.bin", "level314.bin", "level53.bin", "level54.bin", "level317.bin", "level319.bin", "level318.bin", "level222.bin", "level221.bin", "level220.bin"};

    static byte[] f423I = {3, 4, 5, 6};

    static byte[] f424J = {7, 8, 9, 10};

    static byte[] f425K = null;
    static int cO = 0;

    static boolean f426P = false;
    static int cP = -100;

    static String[] f427h = {"select.mid", "00_menus.mid", "01_braintonik.mid", "02_cube_dance.mid", "03_essai_2.mid", "04_essai_01.mid", "05_test.mid", "06_mysterycube.mid", "07_03_EDGE.mid", "08_jungle.mid", "09_RetardTonic.mid", "10_oldschool_simon.mid", "11_planant.mid"};
    public static int cQ = -1;
    public static int cR = -1;

    public void playerUpdate(Player player, String str, Object obj) {
    }

    private GameTimer fGameTimer;
    private boolean fGameTickStop;

    c() {
        a = this;
        setFullScreenMode(true);
        p((Graphics) null);
        CGame.d = 0;
        bB = 1;
        try {
            e();
            f83c = Image.createImage("/frame_0.png");
            f378q = Image.createImage("/m.png");
            f379r = Image.createImage("/logo_C2M.png");
            if (!EdgeConfig.K) {
                f382aY = new int[f378q.getWidth() * f378q.getHeight()];
                f383aZ = new int[f378q.getWidth() * f378q.getHeight()];
                f378q.getRGB(f382aY, 0, f378q.getWidth(), 0, 0, f378q.getWidth(), f378q.getHeight());
                f378q.getRGB(f383aZ, 0, f378q.getWidth(), 0, 0, f378q.getWidth(), f378q.getHeight());
                f387bb = new int[f379r.getWidth() * f379r.getHeight()];
                f386ba = new int[f379r.getWidth() * f379r.getHeight()];
                f379r.getRGB(f386ba, 0, f379r.getWidth(), 0, 0, f379r.getWidth(), f379r.getHeight());
                f379r.getRGB(f387bb, 0, f379r.getWidth(), 0, 0, f379r.getWidth(), f379r.getHeight());
            }
        } catch (Exception e2) {
        }
    }

    public void a(boolean z2) {
        if (z2 || !(CGame.d == 0 || CGame.d == 69)) {
            f373x = true;
            V();
            if (CGame.d == 3) {
                ab(6);
            } else if (CGame.d == 17) {
                d = true;
            }
        }
    }

    public void a() {
        f373x = false;
        h = true;
        U();
    }

    protected void hideNotify() {
        if (EdgeConfig.e) {
            return;
        }
        a(false);
    }

    protected void showNotify() {
    }

    @Override
    public void run() {
        fGameTickStop = false;
        fGameTimer = new GameTimer(this);
        fGameTimer.start();
    }

    void tickFrame() {
        if (CGame.d == 69 || fGameTickStop) {
            pGameLoopFinished();
            return;
        }
        if (f376f != 0) {
            f377g = System.currentTimeMillis() - f376f;
        }
        f376f = System.currentTimeMillis();
        long delayMs = 1L;
        try {
            f102c = System.currentTimeMillis();
            m25d(cf, cg);
            cg = 3;
            a(bK, bI, bJ);
            if (!f252q) {
                if (f373x) {
                    f375z = false;
                } else {
                    C();
                }
                if (!f375z) {
                    a.repaint();
                    a.serviceRepaints();
                    at = as;
                }
            }
            f103d = System.currentTimeMillis() - f102c;
            int i2 = 45;
            if (f354t) {
                i2 = f355u ? 0 : 33;
            }
            boolean skipRepaint = f375z;
            delayMs = GameTimer.computeFrameDelayMs(EdgeConfig.b, EdgeConfig.f17b, skipRepaint, f103d, i2);
            if (System.currentTimeMillis() - f104e > 1000) {
                f104e = System.currentTimeMillis();
                au = av;
                av = 0;
            }
            f375z = false;
            av++;
            as++;
        } catch (Exception e3) {
            CGame.a();
        }
        if (EdgeConfig.f16a) {
            fGameTickStop = true;
        }
        if (CGame.d == 69 || fGameTickStop) {
            pGameLoopFinished();
            return;
        }
        if (fGameTimer != null) {
            fGameTimer.scheduleNext(delayMs);
        }
    }

    private void pGameLoopFinished() {
        if (fGameTimer != null) {
            fGameTimer.stop();
            fGameTimer = null;
        }
        if (CGame.d == 69) {
            CGame.f3a.b();
        } else if (EdgeConfig.f16a) {
            Display.getDisplay(CGame.f3a).callSerially(this);
        }
    }

    static void m0loadLog(String str) {
        if (!fLoadingStartup) {
            return;
        }
        System.out.println(new StringBuffer().append("[Edge load] ").append(str).toString());
    }

    /** Console trace while a level binary is parsed ({@link #a(InputStream, boolean)} with {@code z2}). */
    static void m0loadLevelLog(String str) {
        System.out.println(new StringBuffer().append("[Edge level] ").append(str).toString());
    }

    static String m0levelPhaseName(int i2) {
        switch (i2) {
            case 0:
                return "start";
            case 2:
                return "map dimensions / layers";
            case 4:
                return "tile pixel size";
            case 5:
                return "occupied-tile bitmask";
            case 8:
                return "cell height buffers";
            case 11:
                return "cells allocated";
            case 15:
                return "layer stack bitmaps";
            case 18:
                return "layers + R()";
            case 20:
                return "spawn / player anchor";
            case 25:
                return "movable entities";
            case 30:
                return "collectibles / targets (aB)";
            case 35:
                return "prism links (aE)";
            case 37:
                return "padding";
            case 40:
                return "switches (aG)";
            case 43:
                return "extra byte";
            case 45:
                return "prism definitions (f144a)";
            case 48:
                return "prism state links";
            case 49:
                return "waypoints (ax)";
            case 50:
                return "moving cubes (aC)";
            case 51:
                return "checkpoint stream";
            case 55:
                return "physics scratch (p)";
            case 56:
                return "tileset / sprites (56%)";
            case 60:
                return "tileset PNGs + shadow.spr";
            case 66:
                return "platform / bumper sprites";
            case 76:
                return "more world sprites";
            case 86:
                return "holo / stars";
            case 94:
                return "sprite bank finalize";
            case 95:
                return "post-tileset";
            case 96:
                return "arrays (120)";
            case 97:
                return "collision slots";
            case 98:
                return "reset counters";
            case 99:
                return "level ready";
            case 100:
                return "done";
            default:
                if (i2 >= 59 && i2 <= 92 && (i2 - 56) % 3 == 0) {
                    return new StringBuffer().append("tile decode (").append(i2).append("%)").toString();
                }
                return new StringBuffer().append("step ").append(i2).toString();
        }
    }

    static void a(int i2) {
        bA = i2;
        if (fLoadingStartup && i2 != fLoadLastPrintedPct) {
            fLoadLastPrintedPct = i2;
            m0loadLog(new StringBuffer().append("progress ").append(i2).append("%").toString());
        }
        try {
            f102c = System.currentTimeMillis();
            a.repaint();
            a.serviceRepaints();
            f103d = System.currentTimeMillis() - f102c;
        } catch (Exception e2) {
        }
    }

    static void a(Graphics graphics) {
        graphics.setClip(0, 0, cQ, cR);
        graphics.setColor(16777215);
        graphics.fillRect(0, 0, cQ, cR);
        graphics.setColor(16777215);
        graphics.fillRect(0, f83c.getHeight(), cQ, cR - f83c.getHeight());
        graphics.drawImage(f83c, cQ / 2, 0, 17);
        if (EdgeConfig.K) {
            if (f380A) {
                graphics.drawImage(f378q, (cQ / 2) - (f378q.getWidth() / 2), (cR / 2) - (f378q.getHeight() / 2), 20);
            }
            if (f381B) {
                graphics.drawImage(f379r, (cQ / 2) - (f379r.getWidth() / 2), (cR / 2) - (f379r.getHeight() / 2), 20);
            }
        } else {
            if (f384C) {
                for (int i2 = 0; i2 < f378q.getWidth() * f378q.getHeight(); i2++) {
                    if ((f383aZ[i2] >> 24) != 0) {
                        f382aY[i2] = (bC << 24) | (f383aZ[i2] & 16777215);
                    }
                }
            } else if (f385D) {
                for (int i3 = 0; i3 < f378q.getWidth() * f378q.getHeight(); i3++) {
                    if ((f383aZ[i3] >> 24) != 0) {
                        f382aY[i3] = (bC << 24) | (f383aZ[i3] & 16777215);
                    }
                }
            }
            if ((f380A || f384C || f385D) && f378q != null) {
                graphics.drawRGB(f382aY, 0, f378q.getWidth(), (cQ / 2) - (f378q.getWidth() / 2), (cR / 2) - (f378q.getHeight() / 2), f378q.getWidth(), f378q.getHeight(), true);
            }
            if (f388E) {
                for (int i4 = 0; i4 < f379r.getWidth() * f379r.getHeight(); i4++) {
                    if ((f387bb[i4] >> 24) != 0) {
                        f386ba[i4] = (bC << 24) | (f387bb[i4] & 16777215);
                    }
                }
            } else if (f389F) {
                for (int i5 = 0; i5 < f379r.getWidth() * f379r.getHeight(); i5++) {
                    if ((f387bb[i5] >> 24) != 0) {
                        f386ba[i5] = (bC << 24) | (f387bb[i5] & 16777215);
                    }
                }
            }
            if ((f381B || f388E || f389F) && f379r != null) {
                graphics.drawRGB(f386ba, 0, f379r.getWidth(), (cQ / 2) - (f379r.getWidth() / 2), (cR / 2) - (f379r.getHeight() / 2), f379r.getWidth(), f379r.getHeight(), true);
            }
            if (f388E) {
                return;
            }
        }
        int i6 = 250 - ((190 * bA) / 100);
        graphics.setColor(i6, i6, i6);
        if (cR > 160) {
            a(graphics, new StringBuffer().append(bA).append("%").toString(), 25, cR - 2, 4096, 4096, 72);
        }
        graphics.fillRect(0, cR - ((9 * cR) / 220), (bA * cQ) / 100, (bB * cR) / 220);
    }

    static void b() {
        m0loadLog("startup: splash, version, save check");
        f50c = m66b();
        f390c = CGame.f3a.getAppProperty("MIDlet-Version");
        if (EdgeConfig.K) {
            f381B = true;
            f380A = false;
        } else {
            for (int i2 = 0; i2 < 15; i2++) {
                a(0);
            }
            f388E = true;
            for (int i3 = 0; i3 < 25; i3++) {
                bC = (255 * ((i3 + 1) * 4)) / 100;
                a(0);
            }
            f388E = false;
            f381B = true;
        }
        a(1);
        if (CGame.m2a()) {
            i = false;
            m0loadLog("save data found (edge store)");
        } else {
            i = true;
            m0loadLog("no save — first run");
        }
        a(5);
        m0loadLog("allocating sprite bank tables");
        Z(23);
        m0loadLog("H() — player / session state arrays");
        H();
        f97a = new Image[4];
        f98b = new Image[4];
        a(7);
        m0loadLog("P() — all level*.bin (names, par times, …)");
        P();
        a(10);
        for (int i4 = 0; i4 < f421Z.length; i4++) {
            l += f421Z[i4];
        }
        try {
            m0loadLog("PNG assets: frames, menu, joystick, arrows, directions, buttons");
            f84d = Image.createImage("/frame_last.png");
            a(11);
            f85e = Image.createImage("/menu.png");
            f94n = Image.createImage("/joystick.png");
            f86f = Image.createImage("/arrow_left.png");
            f87g = Image.createImage("/arrow_up.png");
            f88h = Image.createImage("/arrow_right.png");
            f89i = Image.createImage("/arrow_down.png");
            f90j = Image.createImage("/direction_left.png");
            f91k = Image.createImage("/direction_up.png");
            f92l = Image.createImage("/direction_right.png");
            f93m = Image.createImage("/direction_down.png");
            f95o = Image.createImage("/button-off.png");
            f96p = Image.createImage("/button-on.png");
        } catch (Error e2) {
        } catch (Exception e3) {
        }
        a(27);
        CGame.c(0);
        a(29);
        a(30);
        m0loadLog("SPR packs: intro + theme sprites");
        CGame.d(13);
        CGame.d(20);
        CGame.d(21);
        f270an = new int[16];
        a(40);
        if (EdgeConfig.K) {
            f381B = false;
            f380A = true;
        } else {
            f381B = false;
            f389F = true;
            for (int i5 = 0; i5 < 10; i5++) {
                bC = (255 * (100 - ((i5 + 1) * 10))) / 100;
                a(40 + i5);
            }
            f389F = false;
            f384C = true;
            for (int i6 = 0; i6 < 10; i6++) {
                bC = (255 * ((i6 + 1) * 10)) / 100;
                a(50 + i6);
            }
            f384C = false;
            f380A = true;
        }
        a(65);
        for (int i7 = 0; i7 < f260a[20].length; i7++) {
            f260a[20][i7] = CGame.a(0, 20, i7);
        }
        a(67);
        for (int i8 = 0; i8 < f260a[21].length; i8++) {
            f260a[21][i8] = CGame.a(0, 21, i8);
        }
        for (int i9 = 0; i9 < f260a[13].length; i9++) {
            f260a[13][i9] = CGame.a(0, 13, i9);
        }
        CGame.e(13);
        CGame.e(20);
        CGame.e(21);
        a(70);
        a(75);
        a(80);
        for (int i10 = 80; i10 <= 85; i10++) {
            a(i10);
        }
        m0loadLog("cos.bin (lookup table)");
        InputStream inputStreamB = CGame.b("cos.bin");
        CGame.f11a = new short[181];
        for (int i11 = 0; i11 <= 180; i11++) {
            CGame.f11a[i11] = CGame.b(inputStreamB);
        }
        CGame.a(inputStreamB);
        f43a = m64b();
        if (f43a != null) {
            f42a = true;
        }
        if (!m65a(true)) {
            f42a = false;
        }
        a(100);
        m0loadLog("finalize: language, text.bin, first screen");
        c();
        fLoadingStartup = false;
    }

    static void c() {
        if (!EdgeConfig.K) {
            f380A = false;
            f385D = true;
            for (int i2 = 0; i2 < 20; i2++) {
                bC = (255 * (100 - ((i2 + 1) * 5))) / 100;
                a(100);
            }
            f385D = false;
        }
        for (int i3 = 2; i3 <= (9 * cR) / 220; i3++) {
            bB = i3;
            a(100);
        }
        Y();
        m0loadLog("language list resolved");
        if (!i) {
            ac(f60d);
            if (f405j != 1 || EdgeConfig.J) {
                ab(13);
                return;
            } else {
                ab(19);
                return;
            }
        }
        if (c > 1) {
            m0loadLog("entering language selection (state 18)");
            ab(18);
            return;
        }
        f60d = (byte) f46a[0];
        ac(f60d);
        if (f405j != 1 || EdgeConfig.J) {
            ab(2);
        } else {
            ab(19);
        }
    }

    static void d() {
        f378q = null;
        f379r = null;
        if (EdgeConfig.K) {
            return;
        }
        f382aY = null;
        f383aZ = null;
        f386ba = null;
        f387bb = null;
    }

    static void e() {
        InputStream inputStreamB = CGame.b("font.bin");
        f391h = (byte) CGame.m4a(inputStreamB);
        f392i = (byte) CGame.m4a(inputStreamB);
        f393q = CGame.b(inputStreamB);
        bD = f391h;
        f394H = new byte[f393q];
        f395i = new byte[f393q][];
        f396j = new byte[f393q][];
        f397k = new byte[f393q][];
        f398l = new byte[f393q][];
        for (int i2 = 0; i2 < f393q; i2++) {
            int iM4a = (byte) CGame.m4a(inputStreamB);
            f394H[i2] = (byte) CGame.m4a(inputStreamB);
            f395i[i2] = new byte[iM4a];
            f396j[i2] = new byte[iM4a];
            f397k[i2] = new byte[iM4a];
            f398l[i2] = new byte[iM4a];
            for (int i3 = 0; i3 < iM4a; i3++) {
                f395i[i2][i3] = (byte) CGame.m4a(inputStreamB);
                f396j[i2][i3] = (byte) CGame.m4a(inputStreamB);
                f397k[i2][i3] = (byte) CGame.m4a(inputStreamB);
                f398l[i2][i3] = (byte) CGame.m4a(inputStreamB);
            }
        }
        CGame.a(inputStreamB);
    }

    static int a(char c2) {
        int i2 = (c2 < 'A' || c2 > 'Z') ? (c2 < 'a' || c2 > 'z') ? (c2 < '0' || c2 > '9') ? c2 == '%' ? 62 : c2 == ',' ? 72 : c2 == '.' ? 73 : c2 == '?' ? 74 : c2 == '!' ? 75 : c2 == ':' ? 76 : c2 == '\'' ? 77 : c2 == '(' ? 78 : c2 == ')' ? 79 : c2 == '_' ? 80 : c2 == '-' ? 81 : c2 == '=' ? 82 : c2 == '+' ? 83 : c2 == '@' ? 84 : c2 == '/' ? 85 : c2 == '\"' ? 86 : c2 == 231 ? 87 : c2 == 223 ? 88 : (c2 == 224 || c2 == 225 || c2 == 227) ? 89 : c2 == 228 ? 90 : (c2 == 233 || c2 == 232) ? 91 : c2 == 235 ? 92 : c2 == 239 ? 93 : (c2 == 236 || c2 == 237) ? 94 : (c2 == 244 || c2 == 243 || c2 == 242) ? 95 : c2 == 246 ? 96 : (c2 == 249 || c2 == 251 || c2 == 250) ? 97 : c2 == 252 ? 98 : c2 == '>' ? 99 : c2 == '<' ? 100 : c2 == '[' ? 101 : c2 == ']' ? 102 : c2 == 241 ? 103 : -1 : ('4' + c2) - 48 : (26 + c2) - 97 : c2 - 'A';
        return i2;
    }

    static int a(Graphics graphics, char c2, int i2, int i3, int i4, int i5, int i6, int i7) {
        int iA = a(c2);
        if (iA == -1) {
            return -1;
        }
        for (int i8 = 0; i8 < f395i[iA].length; i8++) {
            int i9 = i2 + (((f395i[iA][i8] * i4) + 4095) >> 12);
            int i10 = i3 + (((f396j[iA][i8] * i5) + 4095) >> 12);
            graphics.fillRect(i9, i10, ((i2 + ((((f395i[iA][i8] + f397k[iA][i8]) * i4) + 4095) >> 12)) - i9) + i6, ((i3 + ((((f396j[iA][i8] + f398l[iA][i8]) * i5) + 4095) >> 12)) - i10) + i7);
        }
        return iA;
    }

    static int a(Graphics graphics, String str, int i2, int i3, int i4, int i5, int i6) {
        return a(graphics, str, i2, i3, i4, i5, 0, 0, i6);
    }

    static int a(String str, int i2, int i3) {
        int i4 = 0;
        for (int i5 = 0; i5 < str.length(); i5++) {
            int iA = a(str.charAt(i5));
            if (iA != -1) {
                i4 += (((f394H[iA] * i2) + 4095) >> 12) + i3;
                if (i5 != str.length() - 1) {
                    i4 += (i2 + 4095) >> 12;
                }
            } else {
                i4 += (((bD * i2) + 4095) >> 12) + i3;
            }
        }
        return i4;
    }

    static int a(Graphics graphics, String str, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = 1;
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (str.charAt(i10) == '\n') {
                i9++;
            }
        }
        int[] iArr = new int[i9];
        int i11 = 0;
        if ((i8 & 1) == 1 || (i8 & 8) == 8) {
            int i12 = 0;
            for (int i13 = 0; i13 < str.length(); i13++) {
                if (str.charAt(i13) == '\n') {
                    if ((i8 & 8) == 8) {
                        iArr[i11] = i12;
                    } else if ((i8 & 1) == 1) {
                        iArr[i11] = i12 / 2;
                    }
                    i12 = 0;
                    i11++;
                } else {
                    int iA = a(str.charAt(i13));
                    if (iA != -1) {
                        i12 += (((f394H[iA] * i4) + 4095) >> 12) + i6;
                        if (i13 != str.length() - 1) {
                            i12 += (i4 + 4095) >> 12;
                        }
                    } else {
                        i12 += (((bD * i4) + 4095) >> 12) + i6;
                    }
                }
            }
            if (i11 < i9) {
                if ((i8 & 8) == 8) {
                    iArr[i11] = i12;
                } else if ((i8 & 1) == 1) {
                    iArr[i11] = i12 / 2;
                }
            }
        }
        int i14 = 0;
        int i15 = i2 - iArr[0];
        if ((i8 & 2) == 2) {
            i3 -= ((((((f392i * i5) * i9) + 4095) >> 12) + i7) - (((2 * i5) + 4095) >> 12)) / 2;
        } else if ((i8 & 32) == 32) {
            i3 -= ((((f392i * i5) * i9) + 4095) >> 12) + i7;
        } else if ((i8 & 64) == 64) {
            i3 = (i3 - (((((f392i * i5) * i9) + 4095) >> 12) + i7)) + (((2 * i5) + 4095) >> 12);
        }
        for (int i16 = 0; i16 < str.length(); i16++) {
            if (str.charAt(i16) == '\n') {
                i14++;
                i15 = i2 - iArr[i14];
                i3 += ((f392i + 2) * i5) >> 12;
            } else {
                int iA2 = a(graphics, str.charAt(i16), i15, i3, i4, i5, i6, i7);
                i15 = iA2 != -1 ? i15 + (((f394H[iA2] * i4) + 4095) >> 12) + ((i4 + 4095) >> 12) + i6 : i15 + (((bD * i4) + 4095) >> 12) + i6;
            }
        }
        return i15 - i2;
    }

    static boolean a(int i2, int i3, int i4, int i5, int i6, int i7) {
        return i2 >= i4 && i2 < i4 + i6 && i3 >= i5 && i3 < i5 + i7;
    }

    static int a(int i2, int i3) {
        int i4 = 0;
        while (i4 < 4) {
            if (a(i2, i3, 1, ((134 + (15 * (i4 == 3 ? 4 : i4))) * cR) / 220, cQ - 2, (11 * cR) / 220)) {
                if (i4 == 3) {
                    bz = Q - 1;
                    return i4;
                }
                bz = R + i4;
                return i4;
            }
            i4++;
        }
        return -1;
    }

    static int b(int i2, int i3) {
        if (S < 5 || T >= 0) {
            return -1;
        }
        int i4 = 7;
        int i5 = 5;
        int i6 = 6;
        if (EdgeConfig.J) {
            i4 = 7 - 1;
            int i7 = 3 - 1;
            int i8 = 4 - 1;
            i5 = 5 - 1;
            i6 = 6 - 1;
        }
        if (EdgeConfig.y) {
            i4--;
            int i9 = i5 - 1;
            int i10 = i6 - 1;
        }
        for (int i11 = 0; i11 < i4; i11++) {
            if (a(i2, i3, (1 * cQ) / 176, ((39 + (12 * i11)) * cR) / 220, (174 * cQ) / 176, (11 * cR) / 220)) {
                bz = i11;
                return i11;
            }
        }
        return -1;
    }

    static int c(int i2, int i3) {
        for (int i4 = 0; i4 < 2; i4++) {
            if (a(i2, i3, 0, ((93 + (15 * i4)) * cR) / 220, cQ - 2, (11 * cR) / 220)) {
                bz = i4;
                return i4;
            }
        }
        return -1;
    }

    static int d(int i2, int i3) {
        for (int i4 = 0; i4 < 2; i4++) {
            if (a(i2, i3, 0, cR - (((59 + (15 * i4)) * cR) / 220), cQ - 2, (11 * cR) / 220)) {
                bz = i4;
                return i4;
            }
        }
        return -1;
    }

    static int e(int i2, int i3) {
        if (a(i2, i3, (13 * cQ) / 176, (96 * cR) / 220, (37 * cQ) / 176, (19 * cR) / 220)) {
            bz = 0;
            return 0;
        }
        if (!a(i2, i3, (126 * cQ) / 176, (96 * cR) / 220, (37 * cQ) / 176, (19 * cR) / 220)) {
            return -1;
        }
        bz = 1;
        return 1;
    }

    static int f(int i2, int i3) {
        if (a(i2, i3, (13 * cQ) / 176, (96 * cR) / 220, (37 * cQ) / 176, (19 * cR) / 220)) {
            bz = 0;
            return 0;
        }
        if (!a(i2, i3, (126 * cQ) / 176, (96 * cR) / 220, (37 * cQ) / 176, (19 * cR) / 220)) {
            return -1;
        }
        bz = 1;
        return 1;
    }

    static int g(int i2, int i3) {
        for (int i4 = 0; i4 < 5; i4++) {
            if (a(i2, i3, 0, ((93 + (15 * i4)) * cR) / 220, cQ, (11 * cR) / 220)) {
                bz = i4;
                return i4;
            }
        }
        return -1;
    }

    static int h(int i2, int i3) {
        for (int i4 = 0; i4 < 2; i4++) {
            if (a(i2, i3, 0, ((134 + (15 * i4)) * cR) / 220, cQ, (11 * cR) / 220)) {
                bz = i4;
                return i4;
            }
        }
        return -1;
    }

    static int i(int i2, int i3) {
        int i4 = 6;
        int i5 = 3;
        int i6 = 4;
        int i7 = 5;
        if (EdgeConfig.J) {
            i4 = 6 - 1;
            int i8 = 1 - 1;
            int i9 = 2 - 1;
            i5 = 3 - 1;
            i6 = 4 - 1;
            i7 = 5 - 1;
        }
        if (EdgeConfig.y) {
            i4--;
            int i10 = i5 - 1;
            int i11 = i6 - 1;
            i7--;
        }
        int i12 = i4 - 1;
        int i13 = i7 - 1;
        int i14 = 0;
        while (i14 < i12) {
            if (a(i2, i3, 1, ((i14 == i13 ? 188 : 93 + (15 * i14)) * cR) / 220, cQ - 2, (11 * cR) / 220)) {
                bz = i14;
                return i14;
            }
            i14++;
        }
        return -1;
    }

    static int j(int i2, int i3) {
        int i4 = 3;
        if (f56g > 0) {
            i4 = 3 + 1;
        }
        int i5 = 0;
        while (i5 < i4) {
            if (a(i2, i3, 0, ((((f56g <= 0 || i5 != 3) && !(f56g == 0 && i5 == 2)) ? 93 + (15 * i5) : 188) * cR) / 220, cQ, (11 * cR) / 220)) {
                bz = i5;
                return i5;
            }
            i5++;
        }
        return -1;
    }

    static int k(int i2, int i3) {
        int i4;
        int i5;
        for (int i6 = 0; i6 < f422g.length; i6++) {
            if (i6 <= f56g) {
                if (i6 < f422g.length - 1) {
                    i4 = 33 + ((i6 % 5) * 23);
                    i5 = 31 + ((i6 / 5) * 21);
                } else {
                    i4 = 148;
                    i5 = 31 + (((i6 - 1) / 5) * 21);
                }
                if (a(i2, i3, ((i4 + 1) * cQ) / 176, ((i5 + 1) * cR) / 220, (17 * cQ) / 176, (15 * cR) / 220)) {
                    if (i6 != bz) {
                        V = -3;
                        if (bz >= 0 && bz < f422g.length) {
                            f54b[bz] = 15;
                            f55c[bz] = m30a(f358aV[at % f358aV.length], 16777215, 30);
                        }
                    }
                    bz = i6;
                    return i6;
                }
            }
        }
        if (a(i2, i3, 0, (188 * cR) / 220, cQ, (11 * cR) / 220)) {
            bz = f422g.length;
            return bz;
        }
        if (a(i2, i3, (cQ - ((15 * cQ) / 176)) - 5, ((27 * cR) / 220) - 5, ((10 * cQ) / 176) + 10, ((10 * cR) / 220) + 10)) {
            boolean z2 = f76n;
            int i7 = ab;
            int i8 = ac;
            int i9 = aa;
            f76n = true;
            ab = 0;
            ac = 0;
            aa = 1;
            E();
            f76n = z2;
            ab = i7;
            ac = i8;
            aa = i9;
        }
        if (!a(i2, i3, (cQ - ((15 * cQ) / 176)) - 5, ((115 * cR) / 220) - 5, ((10 * cQ) / 176) + 10, ((10 * cR) / 220) + 10)) {
            return -1;
        }
        boolean z3 = f76n;
        int i10 = ab;
        int i11 = ac;
        int i12 = aa;
        f76n = true;
        ab = 0;
        ac = 0;
        aa = 6;
        E();
        f76n = z3;
        ab = i10;
        ac = i11;
        aa = i12;
        return -1;
    }

    static void m18a(int i2, int i3) {
        f399G = true;
        f401H = true;
        bG = i2;
        bH = i3;
        bE = i2;
        bF = i3;
        f400h = System.currentTimeMillis();
        switch (CGame.d) {
            case 2:
                if (S >= 6) {
                    int i4 = f42a ? 6 : 6 - 1;
                    if (a(i2, i3, (95 * cQ) / 176, (76 * cR) / 220, (80 * cQ) / 176, (70 * cR) / 220)) {
                        bz = ((bz - 1) + i4) % i4;
                        if (bz == Q - 2) {
                            R = (Q - 3) - 1;
                        } else if (bz < Q - 3) {
                            R = bz;
                        }
                    } else if (!a(i2, i3, (95 * cQ) / 176, (172 * cR) / 220, (80 * cQ) / 176, (70 * cR) / 220)) {
                        a(i2, i3);
                    } else {
                        bz = (bz + 1) % i4;
                        if (bz == 0) {
                            R = 0;
                        } else if (bz < Q - 3) {
                            R = bz;
                        }
                    }
                    break;
                }
                break;
            case 3:
                if (i3 < 2 * ((10 * cR) / 220) && i2 > (cQ / 2) - (2 * ((20 * cQ) / 176)) && i2 < (cQ / 2) + (2 * ((20 * cQ) / 176))) {
                    ab(6);
                    f399G = false;
                } else {
                    if (!f402I) {
                        if (i2 < cQ / 2 && i3 < cR / 2) {
                            c(0);
                        } else if (i2 < cQ / 2 && i3 > cR / 2) {
                            f(0);
                        } else if (i2 > cQ / 2 && i3 < cR / 2) {
                            e(0);
                        } else if (i2 > cQ / 2 && i3 > cR / 2) {
                            d(0);
                        }
                    }
                    if (f354t) {
                        f355u = true;
                    }
                }
                break;
            case 4:
                j(i2, i3);
                break;
            case 5:
                k(i2, i3);
                break;
            case 6:
                b(i2, i3);
                break;
            case 8:
                i(i2, i3);
                break;
            case 9:
                u = 5;
                b(i2, i3);
                break;
            case 12:
                if (e) {
                    f52e = 10000;
                }
                break;
            case 13:
                h(i2, i3);
                break;
            case 18:
                g(i2, i3);
                break;
            case 19:
                f();
                bV = bX;
                bU = bW;
                aa(13);
                break;
            case 20:
                c(i2, i3);
                break;
            case 21:
                e(i2, i3);
                break;
            case 22:
                f(i2, i3);
                break;
            case 23:
                f();
                bV = bX;
                bU = bW;
                aa(8);
                CGame.d();
                break;
            case 24:
                f();
                bV = bX;
                bU = bW;
                aa(6);
                CGame.d();
                break;
            case 28:
                d(i2, i3);
                break;
        }
    }

    static void m19b(int i2, int i3) {
        if (f399G) {
            f399G = false;
            switch (CGame.d) {
                case 2:
                    int i4 = 2;
                    int i5 = 3;
                    int i6 = 4;
                    int i7 = 5;
                    if (!f42a) {
                        int i8 = 6 - 1;
                        i4 = -1;
                        i5 = 3 - 1;
                        i6 = 4 - 1;
                        i7 = 5 - 1;
                    }
                    if (a(i2, i3) != -1) {
                        if (bz == 0) {
                            aa(4);
                        } else if (bz == 1) {
                            aa(8);
                        } else if (bz == i4) {
                            aa(28);
                        } else if (bz == i5) {
                            aa(10);
                        } else if (bz == i6) {
                            aa(7);
                        } else if (bz == i7) {
                            aa(20);
                        }
                    }
                    break;
                case 3:
                    f346aN[ci] = 0;
                    f335aC[ci] = 0;
                    f53f = 0;
                    f355u = false;
                    break;
                case 4:
                    if (f56g > 0) {
                        int i9 = 3 + 1;
                    }
                    if (j(i2, i3) != -1) {
                        G();
                    }
                    break;
                case 5:
                    if (k(i2, i3) != -1) {
                        if (bz >= 0 && bz < f422g.length) {
                            aM = bz + 1;
                            aa(17);
                        } else if (bz == f422g.length) {
                            aa(4);
                        }
                    }
                    break;
                case 6:
                    int i10 = 7;
                    int i11 = 2;
                    int i12 = 3;
                    int i13 = 4;
                    int i14 = 5;
                    int i15 = 6;
                    if (EdgeConfig.J) {
                        i10 = 7 - 1;
                        i12 = 3 - 1;
                        i13 = 4 - 1;
                        i14 = 5 - 1;
                        i15 = 6 - 1;
                        i11 = -1;
                    }
                    if (EdgeConfig.y) {
                        int i16 = i10 - 1;
                        i14--;
                        i15--;
                        i13 = -1;
                    }
                    if (b(i2, i3) != -1) {
                        if (bz == i12) {
                            W();
                            break;
                        } else if (bz == i13) {
                            X();
                            break;
                        } else if (bz == 0) {
                            aa(3);
                            T = 4;
                            break;
                        } else if (bz == 1) {
                            b(aL, false);
                            ab(3);
                            break;
                        } else if (bz == i14) {
                            CGame.d = 21;
                            bz = 0;
                            break;
                        } else if (bz == i15) {
                            CGame.d = 22;
                            bz = 0;
                            break;
                        } else if (bz == i11 && !EdgeConfig.J) {
                            if (f405j != 1) {
                                f405j = (byte) 1;
                                ab(24);
                            } else {
                                f405j = (byte) 0;
                                CGame.d();
                            }
                            break;
                        }
                    }
                    break;
                case 7:
                    if (a(i2, i3, ((20 * cQ) / 176) - 5, ((189 * cR) / 220) - 5, ((a(f68b[2], 4096, 1) * cQ) / 176) + 10, ((((f392i * 4096) >> 12) + 10) * cR) / 220)) {
                        aa(2);
                    }
                    break;
                case 8:
                    int i17 = 6;
                    int i18 = 0;
                    int i19 = 1;
                    int i20 = 2;
                    int i21 = 3;
                    int i22 = 4;
                    int i23 = 5;
                    if (EdgeConfig.J) {
                        i17 = 6 - 1;
                        i18 = -1;
                        i19 = 1 - 1;
                        i20 = 2 - 1;
                        i21 = 3 - 1;
                        i22 = 4 - 1;
                        i23 = 5 - 1;
                    }
                    if (EdgeConfig.y) {
                        i17--;
                        i20 = -1;
                        i21--;
                        int i24 = i22 - 1;
                        i23--;
                    }
                    int i25 = i17 - 1;
                    int i26 = i23 - 1;
                    if (i(i2, i3) != -1) {
                        if (bz == i19) {
                            W();
                            break;
                        } else if (bz == i20) {
                            X();
                            break;
                        } else if (bz == i21) {
                            ad(i2 >= 142 ? 1 : -1);
                            break;
                        } else if (bz == -1) {
                            aa(7);
                            break;
                        } else if (bz == i25 - 1) {
                            aa(2);
                            break;
                        } else if (bz == i18 && !EdgeConfig.J) {
                            if (f405j != 1) {
                                f405j = (byte) 1;
                                aa(23);
                            } else {
                                f405j = (byte) 0;
                                CGame.d();
                            }
                            break;
                        }
                    }
                    break;
                case 9:
                    u = 1;
                    if (t >= 137) {
                        if (a(i2, i3, ((22 * cQ) / 176) - 10, (((217 * cR) / 220) - 10) - ((((f392i * 4096) >> 12) * cR) / 220), ((a(f68b[29], 4096, 1) * cQ) / 176) + 20, ((((f392i * 4096) >> 12) * cR) / 220) + 20)) {
                            b(aL, false);
                            ab(3);
                        } else if (a(i2, i3, (((155 * cQ) / 176) - 10) - ((a(f68b[28], 4096, 1) * cQ) / 176), (((217 * cR) / 220) - 10) - ((((f392i * 4096) >> 12) * cR) / 220), ((a(f68b[28], 4096, 1) * cQ) / 176) + 20, ((((f392i * 4096) >> 12) * cR) / 220) + 20)) {
                            if (aL == f422g.length) {
                                ab(12);
                            } else if (aL == f422g.length - 1 && f56g < aL) {
                                ab(12);
                            } else {
                                aM = aL + 1;
                                aa(17);
                            }
                        }
                    }
                    break;
                case 10:
                    if (a(i2, i3, 0, ((189 * cR) / 220) - 5, cQ / 2, cR - (((189 * cR) / 220) - 5))) {
                        if (bz == 0) {
                            aa(2);
                        } else {
                            bz--;
                            if (bz == 0) {
                                w = -5;
                            }
                        }
                    }
                    if (a(i2, i3, cQ / 2, ((189 * cR) / 220) - 5, cQ / 2, cR - (((189 * cR) / 220) - 5)) && bz < 3) {
                        al = 0;
                        bz++;
                        break;
                    }
                    break;
                case 11:
                    int length = 66 * (((((2 + f422g.length) + 3) - 1) / 3) - 2);
                    if (a(i2, i3, ((20 * cQ) / 176) - 5, ((201 * cR) / 220) - 5, ((a(f68b[2], 4096, 1) * cQ) / 176) + 10, ((((f392i * 4096) >> 12) * cR) / 220) + 10)) {
                        aa(4);
                        break;
                    } else if (a(i2, i3, ((73 * cQ) / 176) - 5, (((23 - ((at / 2) % 3)) * cR) / 220) - 5, ((20 * cQ) / 176) + 10, ((13 * cR) / 220) + 10)) {
                        q = -1;
                        if (n == o && o - 66 >= 0) {
                            o -= 66;
                            break;
                        }
                    } else if (!a(i2, i3, ((73 * cQ) / 176) - 5, (((193 - ((at / 2) % 3)) * cR) / 220) - 5, ((20 * cQ) / 176) + 10, ((13 * cR) / 220) + 10)) {
                        if (i3 - bF >= 0) {
                            o = (n - 65) / 66;
                            o *= 66;
                        } else {
                            o = (n + 65) / 66;
                            o *= 66;
                        }
                        break;
                    } else {
                        q = 1;
                        if (n == o && o + 66 <= length) {
                            o += 66;
                            break;
                        }
                    }
                    break;
                case 12:
                    if (aL != f422g.length) {
                        if (!f50c) {
                            if (a(i2, i3, ((20 * cQ) / 176) - 10, ((135 * cR) / 220) - 10, ((a(f68b[33], 4096, 1) * cQ) / 176) + 20, ((f392i * 4096) >> 12) + 20)) {
                                ab(2);
                            }
                        } else if (!f42a) {
                            if (a(i2, i3, cQ / 2, cR / 2, cQ / 2, cR / 2)) {
                                ab(69);
                            }
                        } else if (a(i2, i3, 0, cR / 2, cQ / 2, cR / 2)) {
                            ab(69);
                        } else if (a(i2, i3, cQ / 2, cR / 2, cQ / 2, cR / 2)) {
                            CGame.f4a = f43a;
                            ab(69);
                        }
                    } else if (!e) {
                        if (a(i2, i3, ((20 * cQ) / 176) - 10, ((189 * cR) / 220) - 10, ((a(f68b[33], 4096, 1) * cQ) / 176) + 20, ((((f392i * 4096) >> 12) * cR) / 220) + 20)) {
                            e = true;
                        }
                    } else if (!f) {
                        f52e = 2000;
                    } else if (System.currentTimeMillis() - f400h < 1500) {
                        ab(2);
                    }
                    break;
                case 13:
                    if (h(i2, i3) != -1) {
                        if (bz == 0) {
                            f57a = (byte) 1;
                        } else {
                            f58b = (byte) 0;
                            f57a = (byte) 0;
                        }
                        aa(2);
                    }
                    break;
                case 18:
                    if (g(i2, i3) != -1) {
                        f60d = (byte) f46a[bz];
                        CGame.d();
                        ac(f60d);
                        aa(13);
                    }
                    break;
                case 20:
                    if (c(i2, i3) != -1) {
                        if (bz != 0) {
                            aa(2);
                        } else {
                            ab(69);
                        }
                    }
                    break;
                case 21:
                    if (e(i2, i3) != -1) {
                        if (bz != 0) {
                            CGame.d = 6;
                            bz = 0;
                        } else {
                            ab(2);
                        }
                    }
                    break;
                case 22:
                    if (f(i2, i3) != -1) {
                        if (bz != 0) {
                            CGame.d = 6;
                            bz = 0;
                        } else {
                            ab(69);
                        }
                    }
                    break;
                case 28:
                    if (d(i2, i3) != -1) {
                        if (bz != 0) {
                            aa(2);
                        } else {
                            try {
                                CGame.f3a.platformRequest(f43a);
                                break;
                            } catch (Exception e2) {
                            }
                            CGame.a(2000);
                            ab(69);
                        }
                    }
                    break;
            }
        }
    }

    static void m20c(int i2, int i3) {
        if (f399G) {
            switch (CGame.d) {
                case 2:
                    a(i2, i3);
                    break;
                case 3:
                    if (f402I && (i2 != bE || i3 != bF)) {
                        int i4 = i2 - bE;
                        int i5 = i3 - bF;
                        int i6 = (i4 * i4) + (i5 * i5);
                        if ((f401H && i6 >= 25) || (!f401H && i6 >= 64)) {
                            int u = i4 + i5;
                            int v = i4 - i5;
                            if (Math.abs(u) >= Math.abs(v)) {
                                if (u < 0) {
                                    if (f348aP[0] != 2 || f349aQ[0] != -1 || f401H) {
                                        c(0);
                                    }
                                } else if (u > 0 && (f348aP[0] != 2 || f349aQ[0] != 1 || f401H)) {
                                    d(0);
                                }
                            } else {
                                if (v > 0) {
                                    if (f348aP[0] != 1 || f349aQ[0] != 1 || f401H) {
                                        e(0);
                                    }
                                } else if (v < 0 && (f348aP[0] != 1 || f349aQ[0] != -1 || f401H)) {
                                    f(0);
                                }
                            }
                            f401H = false;
                        }
                    }
                    break;
                case 4:
                    j(i2, i3);
                    break;
                case 5:
                    k(i2, i3);
                    break;
                case 6:
                    b(i2, i3);
                    break;
                case 8:
                    i(i2, i3);
                    break;
                case 9:
                    u = 5 + ((Math.abs(i2 - bE) + Math.abs(i3 - bF)) / 2);
                    break;
                case 10:
                    if (bz == 3) {
                        int i7 = i3 - bF;
                        if (Math.abs(i7) > 4) {
                            int iAbs = ((Math.abs(i7) - 4) / 5) + 1;
                            if (i7 <= 0) {
                                int i8 = ((cR - 24) - (cR - 201)) / ((f392i * 3686) >> 12);
                                al += iAbs;
                                if (al >= ((f69c.length - iAbs) - i8) + 2) {
                                    al = ((f69c.length - iAbs) - i8) + 2;
                                }
                            } else {
                                al -= iAbs;
                                if (al < 0) {
                                    al = 0;
                                }
                            }
                        }
                    }
                    break;
                case 11:
                    if (i3 > 41 && i3 < 190) {
                        n += bF - i3;
                        int length = 66 * (((((2 + f422g.length) + 3) - 1) / 3) - 2);
                        if (n > length) {
                            n = length;
                        } else if (n < 0) {
                            n = 0;
                        }
                        o = n;
                    }
                    break;
                case 12:
                    if (e) {
                        int iAbs2 = (((Math.abs(i2 - bG) + Math.abs(i3 - bH)) << 12) / 15) + 10000;
                        if (iAbs2 > 10000) {
                            f52e = iAbs2;
                        }
                    }
                    break;
                case 13:
                    h(i2, i3);
                    break;
                case 18:
                    g(i2, i3);
                    break;
                case 20:
                    c(i2, i3);
                    break;
                case 21:
                    e(i2, i3);
                    break;
                case 22:
                    f(i2, i3);
                    break;
                case 28:
                    d(i2, i3);
                    break;
            }
            bE = i2;
            bF = i3;
        }
    }

    static void a(int i2, int i3, int i4) {
        synchronized (a) {
            if (i2 == 0) {
                m18a(i3, i4);
            } else if (i2 == 4) {
                m18a(i3, i4);
                m20c(i3, i4);
            } else if (i2 == 1) {
                m19b(i3, i4);
            } else if (i2 == 2) {
                m18a(i3, i4);
                m19b(i3, i4);
            } else if (i2 == 3) {
                m20c(i3, i4);
            }
            if (bK != 99) {
                bL = bK;
            }
            bK = 99;
        }
    }

    protected void pointerPressed(int i2, int i3) {
        if (f373x) {
            a();
            return;
        }
        if (EdgeConfig.j) {
            return;
        }
        g = true;
        if (CGame.d == 0) {
            return;
        }
        bK = 0;
        bI = i2;
        bJ = i3;
    }

    protected void pointerReleased(int i2, int i3) {
        if (EdgeConfig.j || CGame.d == 0) {
            return;
        }
        if (bK == 0) {
            bK = 2;
        } else {
            bK = 1;
        }
        bI = i2;
        bJ = i3;
    }

    protected void pointerDragged(int i2, int i3) {
        if (EdgeConfig.j || CGame.d == 0) {
            return;
        }
        if (bL == 99 || bL == 1 || bK == 0) {
            bK = 4;
        } else {
            bK = 3;
        }
        bI = i2;
        bJ = i3;
    }

    static void f() {
        if (bO == 0 && bP == 0 && bQ == 0) {
            return;
        }
        long j2 = bO;
        long j3 = bP;
        long j4 = bQ;
        f410i = (j2 * j2) + (j3 * j3) + (j4 * j4);
        f410i = CGame.a(f410i << 12);
        long j5 = (j2 << 24) / f410i;
        long j6 = (j3 << 24) / f410i;
        long j7 = (j4 << 24) / f410i;
        bX = m21a((int) (j5 >> 4));
        bW = m21a((int) (j6 >> 4));
        if (bQ < 0) {
            if (bX < 0) {
                bX = (-180) - bX;
            } else {
                bX = 180 - bX;
            }
            if (bW < 0) {
                bW = (-180) - bW;
            } else {
                bW = 180 - bW;
            }
        }
        if (bW >= 90) {
            if (bX > 0) {
                bX = 180 - bX;
            } else if (bX < 0) {
                bX = Math.abs(bX) - 180;
            }
        } else if (bW <= -90) {
            if (bX > 0) {
                bX -= 180;
            } else if (bX < 0) {
                bX = 180 + bX;
            }
        }
        if (bX < -90 && bV > 90) {
            bZ = 180 + bX + (180 - bV);
        } else if (bX <= 90 || bV >= -90) {
            bZ = bX - bV;
        } else {
            bZ = (bX - 180) + ((-180) - bV);
        }
        if (bW < -90 && bU > 90) {
            bY = 180 + bW + (180 - bU);
        } else if (bW <= 90 || bU >= -90) {
            bY = bW - bU;
        } else {
            bY = (bW - 180) + ((-180) - bU);
        }
    }

    /** Former accelerometer callback; unused in the desktop keyboard build. */
    public void b(int i2, int i3, int i4) {
    }

    static int m21a(int i2) {
        int i3 = f411X[Math.abs(i2)];
        if (i2 < 0) {
            i3 = -i3;
        }
        return i3;
    }

    public int b(int i2) {
        if (i2 == 1000 || i2 == 1001) {
            return 0;
        }
        try {
            return getGameAction(i2);
        } catch (Exception e2) {
            return 0;
        }
    }

    static boolean m22a(int i2) {
        if (i2 < 48 || i2 > 57) {
            return false;
        }
        ch = (ch * 10) + (i2 - 48);
        ch %= 100000000;
        return ch % 10000 == 3343 || ch % 100000 == 32843 || ch % 1000000 == 227653;
    }

    static void m23b(int i2) {
        switch (CGame.d) {
            case 3:
                if (f405j != 1 || ci != 0 || EdgeConfig.J) {
                    f346aN[ci] = 0;
                    f335aC[ci] = 0;
                    f53f = 0;
                    f355u = false;
                }
                break;
            case 5:
                f76n = false;
                break;
            case 9:
                u = 1;
                break;
            case 11:
                f76n = false;
                break;
            case 12:
                if (e) {
                    f52e = 2000;
                }
                break;
        }
    }

    static void c(int i2) {
        f335aC[i2] = f338aF[i2];
        f346aN[i2] = 2;
        f347aO[i2] = -1;
        if (i2 == 0 && f346aN[i2] == f348aP[i2] && f349aQ[i2] == f347aO[i2] && f350aR[i2] == 2 && !f70l) {
            a((byte) 1);
        }
    }

    static void d(int i2) {
        f335aC[i2] = f338aF[i2];
        f346aN[i2] = 2;
        f347aO[i2] = 1;
        if (i2 == 0 && f346aN[i2] == f348aP[i2] && f349aQ[i2] == f347aO[i2] && f350aR[i2] == 2 && !f70l) {
            a((byte) 0);
        }
    }

    static void e(int i2) {
        f335aC[i2] = f338aF[i2];
        f346aN[i2] = 1;
        f347aO[i2] = 1;
        if (i2 == 0 && f346aN[i2] == f348aP[i2] && f349aQ[i2] == f347aO[i2] && f350aR[i2] == 2 && !f70l) {
            a((byte) 0);
        }
    }

    static void f(int i2) {
        f335aC[i2] = f338aF[i2];
        f346aN[i2] = 1;
        f347aO[i2] = -1;
        if (i2 == 0 && f346aN[i2] == f348aP[i2] && f349aQ[i2] == f347aO[i2] && f350aR[i2] == 2 && !f70l) {
            a((byte) 1);
        }
    }

    static void g(int i2) {
        f53f = 0;
        if (f354t && i2 != 1000 && i2 != 1001) {
            f355u = true;
        }
        switch (i2) {
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 55:
            default:
                switch (a.b(i2)) {
                    case 1:
                        if (f405j != 1 || ci != 0 || EdgeConfig.J) {
                            e(ci);
                        }
                        break;
                    case 2:
                        if (f405j != 1 || ci != 0 || EdgeConfig.J) {
                            c(ci);
                        }
                        break;
                    case 3:
                    case 4:
                    default:
                        if (i2 == 1000) {
                            ab(6);
                        }
                        break;
                    case 5:
                        if (f405j != 1 || ci != 0 || EdgeConfig.J) {
                            d(ci);
                        }
                        break;
                    case 6:
                        if (f405j != 1 || ci != 0 || EdgeConfig.J) {
                            f(ci);
                        }
                        break;
                }
                break;
            case 49:
                if (f405j != 1 || ci != 0 || EdgeConfig.J) {
                    c(ci);
                }
                break;
            case 50:
                break;
            case 51:
                if (f405j != 1 || ci != 0 || EdgeConfig.J) {
                    e(ci);
                }
                break;
            case 52:
                if (f405j != 1 || ci != 0 || EdgeConfig.J) {
                    f(ci);
                }
                break;
            case 53:
                break;
            case 54:
                if (f405j != 1 || ci != 0 || EdgeConfig.J) {
                    d(ci);
                }
                break;
            case 56:
                break;
        }
    }

    static void h(int i2) {
        switch (CGame.d) {
            case 2:
                if (m22a(i2)) {
                    CGame.c();
                    CGame.b(20);
                }
                if (S >= 6) {
                    int i3 = 6;
                    int i4 = 2;
                    int i5 = 3;
                    int i6 = 4;
                    int i7 = 5;
                    if (!f42a) {
                        i3 = 6 - 1;
                        i4 = -1;
                        i5 = 3 - 1;
                        i6 = 4 - 1;
                        i7 = 5 - 1;
                    }
                    if (T == -1) {
                        switch (a.b(i2)) {
                            case 1:
                                bz = ((bz - 1) + i3) % i3;
                                if (bz == Q - 2) {
                                    R = (Q - 3) - 1;
                                } else if (bz < Q - 3) {
                                    R = bz;
                                }
                                break;
                            case 6:
                                bz = (bz + 1) % i3;
                                if (bz == 0) {
                                    R = 0;
                                } else if (bz < Q - 3) {
                                    R = bz;
                                }
                                break;
                        }
                    }
                    if (i2 == 1001 || a.b(i2) == 8) {
                        if (P < 0) {
                            P = 0;
                        }
                        if (S < 8) {
                            S = 8;
                        }
                        if (bz == 0) {
                            aa(4);
                        } else if (bz == 1) {
                            aa(8);
                        } else if (bz == i4) {
                            aa(28);
                        } else if (bz == i5) {
                            aa(10);
                        } else if (bz == i6) {
                            aa(7);
                        } else if (bz == i7) {
                            aa(20);
                        }
                    }
                    break;
                }
                break;
            case 4:
                if (m22a(i2) && f56g < f422g.length) {
                    f56g++;
                }
                int i8 = f56g > 0 ? 3 + 1 : 3;
                switch (a.b(i2)) {
                    case 1:
                        bz = ((bz - 1) + i8) % i8;
                        break;
                    case 6:
                        bz = (bz + 1) % i8;
                        break;
                    default:
                        if (i2 == 1000) {
                            aa(2);
                        } else if (i2 == 1001 || a.b(i2) == 8) {
                            G();
                        }
                        break;
                }
                break;
            case 5:
                if (m22a(i2)) {
                    if (f56g < (f422g.length - 3) - 1) {
                        f56g = (f422g.length - 3) - 1;
                    } else {
                        f56g = f422g.length - 1;
                        for (int i9 = 0; i9 < f422g.length - 1; i9++) {
                            f64e[i9] = f421Z[i9];
                        }
                        m = 0;
                        for (int i10 = 0; i10 < f422g.length - 1; i10++) {
                            m += f64e[i10];
                        }
                    }
                }
                switch (a.b(i2)) {
                    case 1:
                        f76n = true;
                        aa = 1;
                        ac = 8;
                        ab = 0;
                        break;
                    case 2:
                        f76n = true;
                        aa = 2;
                        ac = 8;
                        ab = 0;
                        break;
                    case 5:
                        f76n = true;
                        aa = 5;
                        ac = 8;
                        ab = 0;
                        break;
                    case 6:
                        f76n = true;
                        aa = 6;
                        ac = 8;
                        ab = 0;
                        break;
                }
                int length = f422g.length + 1;
                if (i2 == 1000) {
                    aa(4);
                } else if (i2 != 1001 && a.b(i2) != 8) {
                    E();
                } else if (bz == length - 1) {
                    aa(4);
                } else {
                    aM = bz + 1;
                    aa(17);
                }
                break;
            case 6:
                int i11 = 7;
                int i12 = 2;
                int i13 = 3;
                int i14 = 4;
                int i15 = 5;
                int i16 = 6;
                if (EdgeConfig.J) {
                    i11 = 7 - 1;
                    i13 = 3 - 1;
                    i14 = 4 - 1;
                    i15 = 5 - 1;
                    i16 = 6 - 1;
                    i12 = -1;
                }
                if (EdgeConfig.y) {
                    i11--;
                    i15--;
                    i16--;
                    i14 = -1;
                }
                switch (a.b(i2)) {
                    case 1:
                        bz = ((bz - 1) + i11) % i11;
                        break;
                    case 2:
                    case 5:
                    case 8:
                        if (bz == i13) {
                            W();
                        } else if (bz == i14) {
                            X();
                        } else if (bz == i12 && !EdgeConfig.J) {
                            if (f405j == 1) {
                                f405j = (byte) 0;
                                CGame.d();
                            } else {
                                f405j = (byte) 1;
                                ab(24);
                            }
                        }
                        break;
                    case 6:
                        bz = (bz + 1) % i11;
                        break;
                }
                if (i2 == 1000) {
                    aa(3);
                    T = 4;
                } else if (i2 == 1001 || a.b(i2) == 8) {
                    if (bz == 0) {
                        aa(3);
                        T = 4;
                    } else if (bz == 1) {
                        b(aL, false);
                        ab(3);
                    } else if (bz == i15) {
                        CGame.d = 21;
                        bz = 0;
                    } else if (bz == i16) {
                        CGame.d = 22;
                        bz = 0;
                    }
                }
                break;
            case 7:
                if (i2 == 1000) {
                    aa(2);
                }
                break;
            case 8:
                int i17 = 1;
                int i18 = 6;
                int i19 = 0;
                int i20 = 1;
                int i21 = 2;
                int i22 = 3;
                int i23 = 4;
                int i24 = 5;
                if (EdgeConfig.J) {
                    i18 = 6 - 1;
                    i19 = -1;
                    i20 = 1 - 1;
                    i21 = 2 - 1;
                    i22 = 3 - 1;
                    i23 = 4 - 1;
                    i24 = 5 - 1;
                }
                if (EdgeConfig.y) {
                    i18--;
                    i21 = -1;
                    i22--;
                    int i25 = i23 - 1;
                    i24--;
                }
                int i26 = i18 - 1;
                int i27 = i24 - 1;
                switch (a.b(i2)) {
                    case 1:
                        bz = ((bz - 1) + i26) % i26;
                        break;
                    case 2:
                        i17 = -1;
                    case 5:
                    case 8:
                        if (bz != i20) {
                            if (bz == i21) {
                                X();
                            } else if (bz == i22) {
                                ad(i17);
                            } else if (bz == i19 && !EdgeConfig.J) {
                                if (f405j == 1) {
                                    f405j = (byte) 0;
                                    CGame.d();
                                } else {
                                    f405j = (byte) 1;
                                    aa(23);
                                }
                            }
                            break;
                        } else {
                            W();
                            break;
                        }
                    case 3:
                    case 4:
                    case 7:
                    default:
                        if (i2 == 1000) {
                            aa(2);
                        } else if (i2 == 1001 || a.b(i2) == 8) {
                            if (bz == -1) {
                                aa(7);
                            } else if (bz == i26 - 1) {
                                aa(2);
                            }
                        }
                        break;
                    case 6:
                        bz = (bz + 1) % i26;
                        break;
                }
                break;
            case 9:
                if (t < 137 || !(i2 == 1001 || a.b(i2) == 8)) {
                    if (t < 137 || i2 != 1000) {
                        u = 5;
                    } else {
                        b(aL, false);
                        ab(3);
                    }
                } else if (aL == f422g.length) {
                    ab(12);
                } else if (aL != f422g.length - 3 || m32a() >= m33b()) {
                    aM = aL + 1;
                    aa(17);
                } else {
                    ab(12);
                }
                break;
            case 10:
                if (i2 != 1000) {
                    int i28 = ((cR - 24) - (cR - 201)) / ((f392i * 3686) >> 12);
                    if (bz > 0 && (a.b(i2) == 2 || a.b(i2) == 1)) {
                        if (bz != 3 || al <= 0) {
                            w = -5;
                            bz--;
                        } else {
                            al--;
                            if (al < 0) {
                                al = 0;
                            }
                        }
                    }
                    if (i2 == 1001 || a.b(i2) == 6 || a.b(i2) == 5) {
                        if (bz == 3) {
                            al++;
                            if (al >= ((f69c.length - 1) - i28) + 2) {
                                al = ((f69c.length - 1) - i28) + 2;
                            }
                        }
                        if (bz < 3) {
                            bz++;
                            al = 0;
                        }
                    }
                } else if (bz == 0) {
                    aa(2);
                } else {
                    bz--;
                    if (bz == 0) {
                        w = -5;
                    }
                }
                break;
            case 11:
                if (m22a(i2)) {
                    f64e[f56g] = f421Z[f56g];
                    if (f56g < f422g.length) {
                        f56g++;
                    }
                    m = 0;
                    for (int i29 = 0; i29 < f56g; i29++) {
                        m += f64e[i29];
                    }
                }
                switch (a.b(i2)) {
                    case 1:
                        f76n = true;
                        aa = 1;
                        ac = 8;
                        ab = 0;
                        break;
                    case 2:
                        p = ((p - (p % 100)) + 100) - 8;
                        break;
                    case 5:
                        p = ((p - (p % 100)) + 100) - 8;
                        break;
                    case 6:
                        f76n = true;
                        aa = 6;
                        ac = 8;
                        ab = 0;
                        break;
                }
                F();
                if (i2 == 1000) {
                    aa(4);
                }
                break;
            case 12:
                if (e) {
                    f52e = 10000;
                }
                if (!f50c) {
                    if (i2 == 1000 || i2 == 1001 || a.b(i2) == 8) {
                        if (aL != f422g.length) {
                            ab(2);
                        } else if (!e) {
                            e = true;
                        } else if (f) {
                            ab(2);
                        }
                    }
                    break;
                } else if (!f42a) {
                    if (i2 == 1001 || a.b(i2) == 8) {
                        ab(69);
                    }
                    break;
                } else if (i2 == 1001 || a.b(i2) == 8) {
                    CGame.f4a = f43a;
                    ab(69);
                    break;
                } else if (i2 == 1000) {
                    ab(69);
                    break;
                }
                break;
            case 13:
                switch (a.b(i2)) {
                    case 1:
                        bz = ((bz - 1) + 2) % 2;
                        break;
                    case 6:
                        bz = (bz + 1) % 2;
                        break;
                    default:
                        if (i2 == 1000 || i2 == 1001 || a.b(i2) == 8) {
                            if (bz == 0) {
                                f57a = (byte) 1;
                            } else {
                                f58b = (byte) 0;
                                f57a = (byte) 0;
                            }
                            aa(2);
                        }
                        break;
                }
                break;
            case 18:
                int i30 = c;
                switch (a.b(i2)) {
                    case 1:
                        bz = ((bz - 1) + i30) % i30;
                        break;
                    case 6:
                        bz = (bz + 1) % i30;
                        break;
                    default:
                        if (i2 == 1000 || i2 == 1001 || a.b(i2) == 8) {
                            f60d = (byte) f46a[bz];
                            CGame.d();
                            ac(f60d);
                            if (f405j != 1 || EdgeConfig.J) {
                                aa(13);
                            } else {
                                aa(19);
                            }
                        }
                        break;
                }
                break;
            case 19:
                f();
                bV = bX;
                bU = bW;
                aa(13);
                break;
            case 20:
                if (T == -1) {
                    switch (a.b(i2)) {
                        case 1:
                            bz = ((bz - 1) + 2) % 2;
                            break;
                        case 6:
                            bz = (bz + 1) % 2;
                            break;
                    }
                }
                if (i2 == 1001 || a.b(i2) == 8) {
                    if (bz == 0) {
                        ab(69);
                    } else {
                        aa(2);
                    }
                }
                break;
            case 21:
                switch (a.b(i2)) {
                    case 1:
                    case 2:
                        bz = ((bz - 1) + 2) % 2;
                        break;
                    case 3:
                    case 4:
                    default:
                        if (i2 == 1001 || a.b(i2) == 8) {
                            if (bz == 0) {
                                ab(2);
                            } else {
                                CGame.d = 6;
                                bz = 0;
                            }
                        }
                        break;
                    case 5:
                    case 6:
                        bz = (bz + 1) % 2;
                        break;
                }
                break;
            case 22:
                switch (a.b(i2)) {
                    case 1:
                    case 2:
                        bz = ((bz - 1) + 2) % 2;
                        break;
                    case 3:
                    case 4:
                    default:
                        if (i2 == 1001 || a.b(i2) == 8) {
                            if (bz == 0) {
                                ab(69);
                            } else {
                                CGame.d = 6;
                                bz = 0;
                            }
                        }
                        break;
                    case 5:
                    case 6:
                        bz = (bz + 1) % 2;
                        break;
                }
                break;
            case 23:
                f();
                bV = bX;
                bU = bW;
                aa(8);
                CGame.d();
                break;
            case 24:
                f();
                bV = bX;
                bU = bW;
                aa(6);
                CGame.d();
                break;
            case 28:
                if (T == -1) {
                    switch (a.b(i2)) {
                        case 1:
                            bz = ((bz - 1) + 2) % 2;
                            break;
                        case 6:
                            bz = (bz + 1) % 2;
                            break;
                    }
                }
                if (i2 == 1001 || a.b(i2) == 8) {
                    if (bz == 0) {
                        CGame.f4a = f43a;
                        ab(69);
                    } else {
                        aa(2);
                    }
                }
                if (i2 == 1000) {
                    aa(2);
                }
                break;
        }
    }

    static void i(int i2) {
        if (i2 == 35) {
        }
        if (CGame.d == 3) {
            g(i2);
        } else {
            h(i2);
        }
    }

    static int m24c(int i2) {
        if (i2 == 0) {
            return 49;
        }
        if (i2 == 1) {
            return 54;
        }
        if (i2 == 2) {
            return 51;
        }
        return i2 == 3 ? 52 : -1;
    }

    static void m25d(int i2, int i3) {
        synchronized (a) {
            if (i3 == 0) {
                i(i2);
            } else if (i3 == 1) {
                m23b(i2);
            } else if (i3 == 2) {
                i(i2);
                m23b(i2);
            }
        }
    }

    public void keyPressed(int i2) {
        if (f373x) {
            a();
        } else {
            if (CGame.d == 0) {
                return;
            }
            int iA = EdgeConfig.a(a, i2);
            cg = 0;
            cf = iA;
        }
    }

    public void keyReleased(int i2) {
        if (CGame.d == 0) {
            return;
        }
        int iA = EdgeConfig.a(a, i2);
        if (cg == 0) {
            cg = 2;
        } else {
            cg = 1;
        }
        cf = iA;
    }

    static boolean a(Graphics graphics, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        short s2;
        boolean z2 = false;
        if (f275I[i2] == 0 || f275I[i2] == 14) {
            short s3 = f284Q[i2];
            short s4 = f285R[i2];
            short s5 = f53f >= 100 ? (short) 8 : (short) 0;
            i3 = (s3 - s5) / 18;
            i4 = s4 / 11;
            if (f282P[i2] < 30) {
                i5 = (s3 + (f288U[i2] + (2 * s5))) / 18;
                i6 = (s4 + f289V[i2]) / 11;
            } else {
                i5 = ((s3 + (f288U[i2] - 1)) + (2 * s5)) / 18;
                i6 = (s4 + (f289V[i2] - 1)) / 11;
            }
            if (i3 < 0) {
                i3 = 0;
            }
            if (i4 < 0) {
                i4 = 0;
            }
            if (i5 > f304g) {
                i5 = f304g;
            }
            if (i6 > f305h) {
                i6 = f305h;
            }
            i7 = f277K[i2];
            i8 = f278L[i2];
            s2 = f279M[i2];
            if (f119u[0] > 0) {
                if (f348aP[f272F[i2]] == 1) {
                    i8 += (f349aQ[f272F[i2]] * 30) / 2;
                } else if (f348aP[f272F[i2]] == 2) {
                    i7 -= (f349aQ[f272F[i2]] * 30) / 2;
                }
            }
        } else {
            short s6 = f284Q[i2];
            short s7 = f285R[i2];
            i3 = s6 / 18;
            i4 = s7 / 11;
            i5 = (s6 + (f288U[i2] - 1)) / 18;
            i6 = (s7 + (f289V[i2] - 1)) / 11;
            if (i3 < 0) {
                i3 = 0;
            }
            if (i4 < 0) {
                i4 = 0;
            }
            if (i5 > f304g) {
                i5 = f304g;
            }
            if (i6 > f305h) {
                i6 = f305h;
            }
            i7 = f277K[i2];
            i8 = f278L[i2];
            s2 = f279M[i2];
        }
        for (int i9 = i3; i9 <= i5; i9++) {
            for (int i10 = i4; i10 <= i6; i10++) {
                int i11 = (i9 / f311g) + ((i10 / f311g) * f306i);
                if (((f310E[i11 / 8] >> (8 - ((i11 % 8) + 1))) & 1) == 1) {
                    int i12 = (i9 % f311g) + ((i10 % f311g) * f311g);
                    char c2 = 0;
                    int i13 = ((f301f[i11][i12] >> 4) & 15) * 30;
                    int i14 = (f301f[i11][i12] & 15) * 30;
                    if (i13 > s2) {
                        int i15 = (f299d[i11][i12 * 2] + 1) * 30;
                        if (i8 < (f300e[i11][i12 * 2] + 1) * 30 && i7 < i15) {
                            c2 = 1;
                        }
                    }
                    boolean z3 = c2 > 0;
                    if (i14 > s2) {
                        int i16 = (f299d[i11][(i12 * 2) + 1] + 1) * 30;
                        if (i8 < (f300e[i11][(i12 * 2) + 1] + 1) * 30 && i7 < i16) {
                            c2 = 4;
                        }
                    }
                    boolean z4 = c2 >= 4;
                    if (c2 > 0) {
                        z2 = true;
                        byte b2 = f297b[i11][i12];
                        byte b3 = f360G[b2];
                        byte b4 = f359F[b2];
                        if (z3 && z4) {
                            graphics.drawRegion(f97a[aN], (b2 % 7) * 18, (b2 / 7) * 11, 18, 11, 0, ((i9 * 18) - aW) + 0, (i10 * 11) - aX, 20);
                        } else if (z3 && b3 != -1) {
                            graphics.drawRegion(f98b[aN], (b3 % 4) * 18, (b3 / 4) * 11, 18, 11, 0, ((i9 * 18) - aW) + 0, (i10 * 11) - aX, 20);
                        } else if (z4 && b4 != -1) {
                            graphics.drawRegion(f98b[aN], (b4 % 4) * 18, (b4 / 4) * 11, 18, 11, 0, ((i9 * 18) - aW) + 0, (i10 * 11) - aX, 20);
                        }
                    }
                }
            }
        }
        return z2;
    }

    static int a(int i2, int i3, int i4, int i5, int i6) {
        int i7 = i2 / 18;
        int i8 = i3 / 11;
        int i9 = 0;
        int i10 = i7;
        while (i10 <= i7 + 1) {
            for (int i11 = i8; i11 <= i8 + 1; i11++) {
                int i12 = (i10 / f311g) + ((i11 / f311g) * f306i);
                if (((f310E[i12 / 8] >> (8 - ((i12 % 8) + 1))) & 1) == 1) {
                    int i13 = (i10 % f311g) + ((i11 % f311g) * f311g);
                    int i14 = (f301f[i12][i13] >> 4) & 15;
                    int i15 = f301f[i12][i13] & 15;
                    if (i11 == i8 + 1 && i14 > i6) {
                        int i16 = f299d[i12][i13 * 2] + 1;
                        if (i5 < f300e[i12][i13 * 2] + 1 && i4 < i16) {
                            i9 = i10 == i7 ? i9 | 1 : i9 | 2;
                        }
                    }
                    if (i11 == i8 && i15 > i6) {
                        int i17 = f299d[i12][(i13 * 2) + 1] + 1;
                        if (i5 < f300e[i12][(i13 * 2) + 1] + 1 && i4 < i17) {
                            i9 = i10 == i7 ? i9 | 1 : i9 | 2;
                        }
                    }
                }
            }
            i10++;
        }
        return i9;
    }

    static void a(Graphics graphics, int i2, int i3) {
        if (f74m || i3 == 3) {
            return;
        }
        if ((i3 & 1) > 0) {
            graphics.setClip((f286S[i2] - aW) + 18, f287T[i2] - aX, 18, 22);
        } else if ((i3 & 2) > 0) {
            graphics.setClip(f286S[i2] - aW, f287T[i2] - aX, 18, 22);
        }
        graphics.drawImage(f260a[1][f272F[i2]], f284Q[i2] - aW, f285R[i2] - aX, 20);
        graphics.setClip(0, 0, cQ, cR);
    }

    static void i() {
        int[] iArr = aN <= 1 ? f358aV : f357aU;
        if (f354t) {
            int length = at % iArr.length;
            int i2 = 0;
            while (i2 < f270an.length) {
                int i3 = i2 < 11 ? (((10 - i2) + 1) * 100) / 11 : i2 > 11 ? ((-70) * (i2 - 11)) / 5 : 0;
                if (at % 2 == 0) {
                    i3 += 50;
                }
                int i4 = ((iArr[length] >> 16) & 255) + i3;
                if (i4 > 255) {
                    i4 = 255;
                } else if (i4 < 0) {
                    i4 = 0;
                }
                int i5 = ((iArr[length] >> 8) & 255) + i3;
                if (i5 > 255) {
                    i5 = 255;
                } else if (i5 < 0) {
                    i5 = 0;
                }
                int i6 = (iArr[length] & 255) + i3;
                if (i6 > 255) {
                    i6 = 255;
                } else if (i6 < 0) {
                    i6 = 0;
                }
                f270an[i2] = (i4 << 16) | (i5 << 8) | i6;
                i2++;
            }
            return;
        }
        int i7 = 22 - f344aL[0];
        if (i7 < 0) {
            i7 = 0;
        }
        bk += ((i7 << 12) / 22) + 256;
        int i8 = 11;
        int i9 = 100;
        int i10 = 14;
        int i11 = 60;
        if (aN == 0) {
            i8 = 9;
            i9 = 50;
            i10 = 10;
            i11 = 60;
        } else if (aN == 1) {
            i8 = 8;
            i9 = 50;
            i10 = 10;
            i11 = 60;
        } else if (aN == 2) {
            i8 = 11;
            i9 = 100;
            i10 = 12;
            i11 = 50;
        } else if (aN == 3) {
            i8 = 10;
            i9 = 90;
            i10 = 10;
            i11 = 45;
        }
        int i12 = 0;
        while (i12 < f270an.length) {
            int length2 = (bk >> 12) % iArr.length;
            int length3 = (length2 + 1) % iArr.length;
            int i13 = i12 < i8 ? ((i8 - i12) * i9) / i8 : i12 > i8 ? (-i10) * (i12 - i8) : 0;
            boolean z2 = false;
            if (bg > 0) {
                if (bg > 50 && at % 2 == 0) {
                    z2 = true;
                } else if (bg > 25 && bg <= 50 && at % 3 == 0) {
                    z2 = true;
                } else if (bg <= 25 && at % 5 == 0) {
                    z2 = true;
                }
                if (z2) {
                    i13 += i11;
                }
            }
            int i14 = bk % 4096;
            int i15 = (iArr[length2] >> 16) & 255;
            int i16 = i15 + (((((iArr[length3] >> 16) & 255) - i15) * i14) / 4096) + i13;
            if (i16 > 255) {
                i16 = 255;
            } else if (i16 < 0) {
                i16 = 0;
            }
            int i17 = (iArr[length2] >> 8) & 255;
            int i18 = i17 + (((((iArr[length3] >> 8) & 255) - i17) * i14) / 4096) + i13;
            if (i18 > 255) {
                i18 = 255;
            } else if (i18 < 0) {
                i18 = 0;
            }
            int i19 = iArr[length2] & 255;
            int i20 = i19 + ((((iArr[length3] & 255) - i19) * i14) / 4096) + i13;
            if (i20 > 255) {
                i20 = 255;
            } else if (i20 < 0) {
                i20 = 0;
            }
            f270an[i12] = (i16 << 16) | (i18 << 8) | i20;
            i12++;
        }
    }

    static boolean b(Graphics graphics, int i2) {
        short s2 = f295d[0][f105b[1]][f107d[1]];
        short s3 = f284Q[i2];
        short s4 = f285R[i2];
        boolean z2 = CGame.m1a(10) == 0;
        if (at % 50 == 0 || at % 51 == 0 || at % 52 == 0 || at % 53 == 0) {
            z2 = true;
        }
        if (az > 0 || aA > 0) {
            z2 = false;
        }
        for (int i3 = 0; i3 < f264a[0][s2]; i3++) {
            graphics.setColor(m30a(f270an[f265d[0][s2][i3]], 16777215, (at % 5) * 2));
            for (int i4 = 0; i4 < f266a[0][s2][i3]; i4++) {
                int iM8c = f77o ? 0 + ((CGame.m8c((((f109k[1] + 33) + s4) + 0) + (at * 10)) * 10) >> 8) : 0;
                if (z2) {
                    iM8c = (CGame.m8c((f268b[0][s2][i3][i4] * 10) + (at * 15)) * (((f262i[0][s2] - f268b[0][s2][i3][i4]) * 8) / f262i[0][s2])) >> 8;
                }
                int i5 = ((f269c[0][s2][i3][i4] - f269c[0][s2][i3][i4]) << 12) / f121w[0];
                int i6 = 4096;
                if (f74m && az > 0) {
                    i6 = ((4 - az) << 12) / 4;
                } else if (!f74m && aA > 0) {
                    i6 = (aA << 12) / 3;
                }
                int i7 = i6;
                int i8 = (f261h[0][s2] << 12) / f121w[1];
                int i9 = (((i8 * i7) >> 12) - i8) / 2;
                if (at % 3 == 0) {
                    iM8c *= -1;
                    if (f268b[0][s2][i3][i4] % 2 == 0) {
                        continue;
                    }
                } else if (at % 3 == 1 && f268b[0][s2][i3][i4] % 2 == 1) {
                    continue;
                }
                graphics.fillRect((((((f267a[0][s2][i3][i4] * i7) / f121w[0]) - aW) + s3) + iM8c) - i9, (((f268b[0][s2][i3][i4] << 12) / f121w[0]) - aX) + s4 + 0, ((((f269c[0][s2][i3][i4] - f267a[0][s2][i3][i4]) + 1) * i7) >> 12) + 1, 1);
            }
        }
        return false;
    }

    static void a(Graphics graphics, int i2, int i3, int i4, int i5, int i6) {
        graphics.setColor(i6);
        graphics.fillRect(i2, i3, i4, i5);
    }

    static boolean c(Graphics graphics, int i2) {
        short s2 = f295d[0][f105b[0]][f107d[0]];
        short s3 = f284Q[i2];
        short s4 = f285R[i2];
        i();
        boolean z2 = false;
        if (bf == 0) {
            z2 = true;
            graphics.setColor(16777215);
            graphics.fillRect(0, 0, cQ, cR);
        }
        if (f354t) {
            int i3 = (((bi * 2867) % 245760) / 3) + 4096;
            int i4 = 4096 - (bi * 90);
            for (int i5 = 0; i5 < f264a[0][s2]; i5++) {
                graphics.setColor(f270an[f265d[0][s2][i5]]);
                for (int i6 = 0; i6 < f266a[0][s2][i5]; i6++) {
                    int iM8c = ((CGame.m8c((f268b[0][s2][i5][i6] * 5) + (at * 15)) * (((f262i[0][s2] - f268b[0][s2][i5][i6]) * 30) / f262i[0][s2])) * (i3 / 3)) >> 20;
                    int i7 = (((((((f109k[0] + f268b[0][s2][i5][i6]) << 12) / f121w[0]) - aX) + s4) + 0) * i3) >> 12;
                    int i8 = (f261h[0][s2] << 12) / f121w[0];
                    int i9 = (((i8 * i4) >> 12) - i8) / 2;
                    int i10 = (f262i[0][s2] << 12) / f121w[0];
                    int i11 = (i10 * i3) >> 12;
                    int i12 = (i11 - i10) / 2;
                    graphics.fillRect((((((f267a[0][s2][i5][i6] * i4) / f121w[0]) - aW) + s3) + iM8c) - i9, (((((((f268b[0][s2][i5][i6] * i3) / f121w[0]) - aX) + s4) + 0) - i11) + (f262i[0][s2] / f122x[0])) - (i3 >> 12), ((((f269c[0][s2][i5][i6] - f267a[0][s2][i5][i6]) + 1) * i4) >> 12) + 1, (i3 >> 12) + 1);
                }
            }
        } else {
            int i13 = s3 + (-aW);
            int i14 = s4 + (-aX);
            boolean z3 = false;
            int iM8c2 = 0;
            if (f57a == 1 && f53f > 100 && at % 36 >= 0 && at % 36 < 8) {
                z3 = true;
            }
            for (int i15 = 0; i15 < f264a[0][s2]; i15++) {
                graphics.setColor(f270an[f265d[0][s2][i15]]);
                for (int i16 = 0; i16 < f266a[0][s2][i15]; i16++) {
                    if (z3) {
                        iM8c2 = (CGame.m8c((f268b[0][s2][i15][i16] * 10) + (at * 20)) * (((f262i[0][s2] - f268b[0][s2][i15][i16]) * (8 - (at % 36))) / f262i[0][s2])) >> 8;
                    }
                    graphics.fillRect(iM8c2 + ((f267a[0][s2][i15][i16] << 12) / f121w[0]) + i13, ((f268b[0][s2][i15][i16] << 12) / f121w[0]) + i14, (((f269c[0][s2][i15][i16] << 12) / f121w[0]) - ((f267a[0][s2][i15][i16] << 12) / f121w[0])) + 1, 1);
                }
            }
        }
        bf--;
        return z2;
    }

    static void b(Graphics graphics, int i2, int i3, int i4, int i5, int i6) {
        graphics.setColor(6316128);
        for (int i7 = 0; i7 < f361h[i2].length / 4; i7++) {
            graphics.fillRect(i3 + (f361h[i2][i7 * 4] * i5) + 1, i4 + (f361h[i2][(i7 * 4) + 1] * i5) + 1, i5 * f361h[i2][(i7 * 4) + 2], i5 * f361h[i2][(i7 * 4) + 3]);
        }
        graphics.setColor(i6);
        for (int i8 = 0; i8 < f361h[i2].length / 4; i8++) {
            graphics.fillRect(i3 + (f361h[i2][i8 * 4] * i5), i4 + (f361h[i2][(i8 * 4) + 1] * i5), i5 * f361h[i2][(i8 * 4) + 2], i5 * f361h[i2][(i8 * 4) + 3]);
        }
    }

    static void b(Graphics graphics) {
        if (f70l) {
            short s2 = f284Q[f290d - 1];
            short s3 = f285R[f290d - 1];
            int i2 = (100 * (H % 22)) / 22;
            int i3 = f122x[0] == 1 ? f71e == 0 ? 18 : -50 : f71e == 0 ? 36 : -33;
            int i4 = 3;
            if (H > 10) {
                if (H % 22 <= 1) {
                    i4 = 5;
                } else if (H % 22 <= 2) {
                    i4 = 4;
                }
            }
            if (at % 1 == 0 && I < 20) {
                I++;
            }
            int i5 = H / 22;
            int i6 = f358aV[at % f358aV.length];
            if (H % 22 == 0) {
                i6 = 16777215;
            }
            b(graphics, i5 % 10, (((s2 - aW) - i3) - 2) - (i4 * 3), ((((s3 - aX) - I) + 16) - (i4 * 5)) - (-10), i4, i6);
            if (i5 >= 10) {
                b(graphics, i5 / 10, (((((s2 - aW) - i3) - 2) - (i4 * 3)) - (i4 * 3)) - 2, ((((s3 - aX) - I) + 16) - (i4 * 5)) - (-10), i4, i6);
            }
            if (i5 >= 100) {
                b(graphics, i5 / 100, ((((s2 - aW) - i3) - 2) - (i4 * 3)) - (((i4 * 3) - 2) * 2), ((((s3 - aX) - I) + 16) - (i4 * 5)) - (-10), i4, i6);
            }
            b(graphics, 10, ((s2 - aW) - i3) + 0, ((s3 - aX) - I) - (-10), 1, i6);
            if (i2 < 10) {
                b(graphics, 0, ((s2 - aW) - i3) + 5, (((s3 - aX) - I) - (-10)) + 1, 2, i6);
                b(graphics, i2, ((s2 - aW) - i3) + 13, (((s3 - aX) - I) - (-10)) + 1, 2, i6);
            } else {
                b(graphics, i2 / 10, ((s2 - aW) - i3) + 5, (((s3 - aX) - I) - (-10)) + 1, 2, i6);
                b(graphics, i2 % 10, ((s2 - aW) - i3) + 13, (((s3 - aX) - I) - (-10)) + 1, 2, i6);
            }
        }
    }

    static void m26a(Graphics graphics, int i2) {
        graphics.drawImage(f260a[f276J[i2]][f273G[i2]], f284Q[i2] - aW, f285R[i2] - aX, 20);
        short s2 = f272F[i2];
        if (f275I[i2] == 1) {
            if (f189n[s2] != 0) {
                if (f189n[s2] == 1) {
                    a(f372c, i2);
                    return;
                }
                return;
            } else if (a(f372c, i2)) {
                f189n[s2] = 1;
                return;
            } else {
                f189n[s2] = 2;
                return;
            }
        }
        if (f275I[i2] == 10) {
            if (f155f[s2] == 1) {
                f163i[s2] = f189n[f156h[s2]];
            }
            if (f163i[s2] != 0) {
                if (f163i[s2] == 1) {
                    a(f372c, i2);
                    return;
                }
                return;
            } else if (a(f372c, i2)) {
                f163i[s2] = 1;
                return;
            } else {
                f163i[s2] = 2;
                return;
            }
        }
        if (f275I[i2] != 8) {
            if (f275I[i2] != 3) {
                a(f372c, i2);
            }
        } else if (f236y[s2] != 0) {
            if (f236y[s2] == 1) {
                a(f372c, i2);
            }
        } else if (a(f372c, i2)) {
            f236y[s2] = 1;
        } else {
            f236y[s2] = 2;
        }
    }

    static void c(Graphics graphics) {
        d(graphics);
        g(f372c);
        h(f372c);
    }

    static void d(Graphics graphics) {
        int i2;
        j();
        int i3 = ad % af;
        while (true) {
            i2 = i3;
            if (i2 >= 0) {
                break;
            } else {
                i3 = i2 + af;
            }
        }
        int i4 = af - i2;
        int i5 = ae % ag;
        while (true) {
            int i6 = i5;
            if (i6 >= 0) {
                int i7 = i2 * 18;
                int i8 = i4 * 18;
                int i9 = i6 * 11;
                int i10 = (ag - i6) * 11;
                int i11 = (ad * 18) - aW;
                int i12 = (ae * 11) - aX;
                graphics.drawRegion(f81b, i7, i9, i8, i10, 0, i11, i12, 20);
                graphics.drawRegion(f81b, 0, i9, i7, i10, 0, i11 + i8, i12, 20);
                graphics.drawRegion(f81b, i7, 0, i8, i9, 0, i11, i12 + i10, 20);
                graphics.drawRegion(f81b, 0, 0, i7, i9, 0, i11 + i8, i12 + i10, 20);
                return;
            }
            i5 = i6 + ag;
        }
    }

    static void j() {
        int i2 = aW >= 0 ? aW / 18 : ((aW - 18) + 1) / 18;
        int i3 = aX >= 0 ? aX / 11 : ((aX - 11) + 1) / 11;
        if (Math.abs(i2 - ad) > af) {
            ad = i2 - af;
        }
        if (Math.abs(i3 - ae) > ag) {
            ae = i3 - ag;
        }
        f82b.setColor(0);
        if (ad < i2) {
            while (ad < i2) {
                f82b.fillRect(((ad + ah) % af) * 18, 0, 18, ak);
                int i4 = ad + af;
                if (i4 >= 0) {
                    m27a(i4, ae, 1, ag, i4, ae);
                }
                ad++;
            }
        } else {
            while (ad > i2) {
                ad--;
                f82b.fillRect(((ad + ah) % af) * 18, 0, 18, ak);
                if (ad >= 0) {
                    m27a(ad, ae, 1, ag, ad, ae);
                }
            }
        }
        if (ae >= i3) {
            while (ae > i3) {
                ae--;
                f82b.fillRect(0, ((ae + ai) % ag) * 11, aj, 11);
                if (ae >= 0) {
                    m27a(ad, ae, af, 1, ad, ae);
                }
            }
            return;
        }
        while (ae < i3) {
            f82b.fillRect(0, ((ae + ai) % ag) * 11, aj, 11);
            int i5 = ae + ag;
            if (i5 >= 0) {
                m27a(ad, i5, af, 1, ad, i5);
            }
            ae++;
        }
    }

    static void m27a(int i2, int i3, int i4, int i5, int i6, int i7) {
        for (int i8 = i2; i8 < i2 + i4 && i8 < f304g; i8++) {
            if (i8 >= 0) {
                int i9 = ((i6 + (i8 - i2)) % af) * 18;
                for (int i10 = i3; i10 < i3 + i5 && i10 < f305h; i10++) {
                    if (i10 >= 0) {
                        int i11 = (i8 / f311g) + ((i10 / f311g) * f306i);
                        if (((f310E[i11 / 8] >> (8 - ((i11 % 8) + 1))) & 1) == 1) {
                            byte b2 = f297b[i11] != null ? f297b[i11][(i8 % f311g) + ((i10 % f311g) * f311g)] : (byte) 0;
                            if (b2 > 2) {
                                f82b.drawRegion(f97a[aN], (b2 % 7) * 18, (b2 / 7) * 11, 18, 11, 0, i9, ((i7 + (i10 - i3)) % ag) * 11, 20);
                            }
                        }
                    }
                }
            }
        }
    }

    static void j(int i2) {
        if (f283ao[i2] != -1) {
            return;
        }
        f283ao[i2] = 0;
        int i3 = 1;
        int i4 = 1;
        if (f275I[i2] == 8 || f275I[i2] == 10 || f275I[i2] == 13) {
            i3 = ((36 - f288U[i2]) / 2) + 1;
            if (i3 < 1) {
                i3 = 1;
            }
            i4 = ((22 - f289V[i2]) / 2) + 1;
            if (i4 < 1) {
                i4 = 1;
            }
        } else if (f275I[i2] == 12) {
            i3 = 0;
            i4 = 0;
        }
        for (int i5 = 0; i5 < f290d; i5++) {
            boolean z2 = false;
            if (i5 != i2) {
                if (f275I[i5] == 8 || f275I[i5] == 10 || f275I[i5] == 13) {
                    i3 = (36 - f288U[i5]) / 2;
                    if (i3 < 1) {
                        i3 = 1;
                    }
                    i4 = (22 - f289V[i5]) / 2;
                    if (i4 < 1) {
                        i4 = 1;
                    }
                } else if (f275I[i5] == 12) {
                    i3 = 0;
                    i4 = 0;
                }
                if (f284Q[i5] + f288U[i5] >= f284Q[i2] - i3 && f284Q[i5] <= f284Q[i2] + f288U[i2] + i3 && f285R[i5] + f289V[i5] >= f285R[i2] - i4 && f285R[i5] <= f285R[i2] + f289V[i2] + i4) {
                    if (f279M[i2] > f279M[i5] + f282P[i5]) {
                        z2 = true;
                    } else if (((f277K[i5] + f280N[i5] <= f277K[i2] && f278L[i5] < f278L[i2] + f281O[i2]) || (f277K[i5] < f277K[i2] + f280N[i2] && f278L[i5] + f281O[i5] <= f278L[i2])) && f279M[i2] + f282P[i2] > f279M[i5]) {
                        z2 = true;
                    } else if (f277K[i2] + f280N[i2] > f277K[i5] && f278L[i2] + f281O[i2] > f278L[i5] && f279M[i2] + f282P[i2] >= f279M[i5] + f282P[i5]) {
                        z2 = true;
                    }
                    if (z2) {
                        int[] iArr = f283ao;
                        iArr[i2] = iArr[i2] + 1;
                        if (f283ao[i5] == -1) {
                            j(i5);
                        }
                        int[] iArr2 = f283ao;
                        iArr2[i2] = iArr2[i2] + f283ao[i5];
                    }
                }
            }
        }
    }

    static int a(short[] sArr, int i2, int i3) {
        int i4 = i2;
        int i5 = f283ao[f274H[i2]];
        for (int i6 = i2 + 1; i6 <= i3; i6++) {
            if (f283ao[f274H[i6]] < i5) {
                i4++;
                short s2 = sArr[i4];
                sArr[i4] = sArr[i6];
                sArr[i6] = s2;
            }
        }
        short s3 = sArr[i2];
        sArr[i2] = sArr[i4];
        sArr[i4] = s3;
        return i4;
    }

    static void m28a(short[] sArr, int i2, int i3) {
        if (i2 < i3) {
            int iA = a(sArr, i2, i3);
            m28a(sArr, i2, iA - 1);
            m28a(sArr, iA + 1, i3);
        }
    }

    static void k() {
        for (int i2 = 0; i2 < f290d; i2++) {
            f283ao[i2] = -1;
        }
        for (int i3 = 0; i3 < f290d; i3++) {
            j(i3);
        }
        if (f354t) {
            f283ao[f290d - 1] = 999999999;
        }
        m28a(f274H, 0, f290d - 1);
    }

    static void e(Graphics graphics) {
        for (int i2 = 0; i2 < f290d; i2++) {
            short s2 = f274H[i2];
            short s3 = f272F[s2];
            if (f275I[s2] == 0) {
                if (c(graphics, (int) s2)) {
                    return;
                } else {
                    a(graphics, (int) s2);
                }
            } else if (f275I[s2] == 4) {
                a(graphics, s2, 2);
            } else if (f275I[s2] == 5) {
                a(graphics, s2, 1);
            } else if (f275I[s2] == 6) {
                a(graphics, s2, 0);
            } else if (f275I[s2] != 14) {
                m26a(graphics, (int) s2);
            } else if (b(graphics, (int) s2)) {
                return;
            } else {
                a(graphics, (int) s2);
            }
        }
    }

    static void f(Graphics graphics) {
        int i2;
        int i3;
        graphics.setColor(f270an[at % f270an.length]);
        if (at % 16 == 0) {
            i3 = 1;
            i2 = 1;
        } else if (at % 16 == 1) {
            i3 = 2;
            i2 = 2;
        } else {
            i2 = 0;
            i3 = 0;
        }
        graphics.drawRGB(f99h, 0, an, 2, 2, an, ao, true);
        graphics.fillRect(((2 + (an / 2)) - (((ap + 1) / 2) + i3)) - 1, ((2 + (ao / 2)) - (((ap + 1) / 2) + i2)) - 1, ap + (i3 * 2) + 1, ap + (i2 * 2) + 1);
        graphics.setColor(f412bd[at % f412bd.length]);
        graphics.drawLine(2, 2, (2 + an) - 1, 2);
        graphics.drawLine((2 + an) - 1, 2, (2 + an) - 1, (2 + ao) - 1);
        graphics.drawLine((2 + an) - 1, (2 + ao) - 1, 2, (2 + ao) - 1);
        graphics.drawLine(2, (2 + ao) - 1, 2, 2);
    }

    static boolean a(int i2, int i3, int i4, int i5) {
        if (CGame.d != 3 && CGame.d != 6) {
            return true;
        }
        int i6 = i2 / 18;
        int i7 = i3 / 11;
        int i8 = ((i2 + i4) / 18) - i6;
        int i9 = ((i3 + i5) / 11) - i7;
        int i10 = i8 >= 1 ? 1 : 0;
        int i11 = i9 >= 1 ? 1 : 0;
        for (int i12 = 0; i12 <= i10; i12++) {
            for (int i13 = 0; i13 <= i11; i13++) {
                if (i6 + (i12 * i8) >= 0 && i6 < f304g && i7 + (i13 * i9) >= 0 && i7 < f305h && i6 + (i12 * i8) < f304g && i7 + (i13 * i9) < f305h) {
                    int i14 = ((i6 + (i12 * i8)) / f311g) + (((i7 + (i13 * i9)) / f311g) * f306i);
                    if (((f310E[i14 / 8] >> (8 - ((i14 % 8) + 1))) & 1) != 0) {
                        if ((f297b[i14] != null ? f297b[i14][((i6 + (i12 * i8)) % f311g) + (((i7 + (i13 * i9)) % f311g) * f311g)] : (byte) 0) > 2) {
                            return false;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return true;
    }

    static void c(int i2, int i3, int i4) {
        f319ap[i4] = i2;
        f320aq[i4] = i3;
        int iM1a = CGame.m1a(100);
        if (iM1a < 8) {
            f321ar[i4] = 3;
        } else if (iM1a < 13) {
            f321ar[i4] = 2;
        } else if (iM1a < 29) {
            f321ar[i4] = 1;
        } else {
            f321ar[i4] = 0;
        }
        f322as[i4] = CGame.m1a(10);
        f323at[i4] = 1;
        f325au[i4] = 0;
    }

    static void g(Graphics graphics) {
        for (int i2 = 0; i2 < 100; i2++) {
            int i3 = f319ap[i2] - ((aW * 819) >> 12);
            int i4 = f320aq[i2] - ((aX * 819) >> 12);
            if (i3 < 0) {
                c((((aW * 819) >> 12) + cQ) - 1, CGame.m1a(cR) + ((aX * 819) >> 12), i2);
            } else if (i3 >= cQ) {
                c((aW * 819) >> 12, CGame.m1a(cR) + ((aX * 819) >> 12), i2);
            } else if (i4 < 0) {
                c(CGame.m1a(cQ) + ((aW * 819) >> 12), (((aX * 819) >> 12) + cR) - 1, i2);
            } else if (i4 >= cR) {
                c(CGame.m1a(cQ) + ((aW * 819) >> 12), (aX * 819) >> 12, i2);
            }
            if (a(i3 + aW, i4 + aX, 1, 1)) {
                f324w[i2] = true;
                if (f321ar[i2] == 0) {
                    if (at % 2 == 0) {
                        graphics.setColor(f370aX[0]);
                    } else {
                        graphics.setColor(f370aX[1]);
                    }
                } else if (f321ar[i2] == 1) {
                    if (at % 2 == 0) {
                        graphics.setColor(f370aX[2]);
                    } else {
                        graphics.setColor(f370aX[3]);
                    }
                } else if (f321ar[i2] == 2) {
                    if (at % 2 == 0) {
                        graphics.setColor(f370aX[4]);
                    } else {
                        graphics.setColor(f370aX[5]);
                    }
                } else if (f321ar[i2] == 3) {
                    graphics.setColor(m30a(f370aX[6], f370aX[7], (100 * f322as[i2]) / 10));
                    int[] iArr = f322as;
                    int i5 = i2;
                    iArr[i5] = iArr[i5] + f323at[i2];
                    if (f322as[i2] == 10) {
                        f323at[i2] = -1;
                    } else if (f322as[i2] == 0) {
                        f323at[i2] = 1;
                    }
                }
                if (f101p) {
                    graphics.fillRect(i3, i4, 2, 2);
                } else {
                    graphics.fillRect(i3, i4, 1, 1);
                }
            } else {
                f324w[i2] = false;
                int[] iArr2 = f325au;
                int i6 = i2;
                iArr2[i6] = iArr2[i6] + 1;
            }
        }
    }

    static void d(int i2, int i3, int i4) {
        f326av[i4] = i2;
        f327aw[i4] = i3;
        f329ay[i4] = 0;
        f330x[i4] = true;
        f331az[i4] = 0;
        int iM1a = CGame.m1a(100);
        for (int i5 = 1; i5 < 12; i5++) {
            int i6 = i5 + i4;
            if (iM1a < 15) {
                f326av[i6] = f326av[i4] + (3 * ((i5 % 2) - (i5 / 2)));
                f327aw[i6] = f327aw[i4] + (2 * ((i5 % 2) + (i5 / 2)));
                if (i5 >= 4) {
                    f330x[i6] = false;
                } else {
                    f329ay[i4] = 0;
                    if (CGame.m1a(3) == 0) {
                        f330x[i6] = false;
                    } else {
                        f330x[i6] = true;
                    }
                    f331az[i4] = 0;
                }
            } else if (iM1a < 28) {
                f326av[i6] = f326av[i4] + (3 * ((i5 % 4) - (i5 / 4)));
                f327aw[i6] = f327aw[i4] + (2 * ((i5 % 4) + (i5 / 4)));
                if (i5 >= 8) {
                    f330x[i6] = false;
                }
            } else if (iM1a < 40) {
                f326av[i6] = f326av[i4] - (3 * ((i5 % 4) - (i5 / 4)));
                f327aw[i6] = f327aw[i4] + (2 * ((i5 % 4) + (i5 / 4)));
                if (i5 >= 8) {
                    f330x[i6] = false;
                }
            } else if (iM1a < 60) {
                f326av[i6] = f326av[i4] + (3 * ((i5 % 3) - (i5 / 3)));
                f327aw[i6] = f327aw[i4] + (2 * ((i5 % 3) + (i5 / 3)));
                if (i5 >= 9) {
                    f330x[i6] = false;
                }
            } else if (iM1a < 65) {
                f326av[i6] = f326av[i4] + (3 * ((i5 % 5) - (i5 / 5)));
                f327aw[i6] = f327aw[i4] + (2 * ((i5 % 5) + (i5 / 5)));
                if (i5 >= 10) {
                    f330x[i6] = false;
                }
            } else if (iM1a < 70) {
                f326av[i6] = f326av[i4] + (3 * ((i5 % 6) - (i5 / 6)));
                f327aw[i6] = f327aw[i4] + (2 * ((i5 % 6) + (i5 / 6)));
                if (i5 >= 12) {
                    f330x[i6] = false;
                }
            } else if (iM1a < 75) {
                f326av[i6] = f326av[i4] - (3 * ((i5 % 5) - (i5 / 5)));
                f327aw[i6] = f327aw[i4] + (2 * ((i5 % 5) + (i5 / 5)));
                if (i5 >= 10) {
                    f330x[i6] = false;
                }
            } else if (iM1a < 80) {
                f326av[i6] = f326av[i4] - (3 * ((i5 % 6) - (i5 / 6)));
                f327aw[i6] = f327aw[i4] + (2 * ((i5 % 6) + (i5 / 6)));
                if (i5 >= 12) {
                    f330x[i6] = false;
                }
            } else if (iM1a < 100) {
                f326av[i6] = f326av[i4] + (3 * ((i5 % 4) - (i5 / 4)));
                f327aw[i6] = f327aw[i4] + (2 * ((i5 % 4) + (i5 / 4)));
                if (i5 >= 12) {
                    f330x[i6] = false;
                }
            }
        }
    }

    static void h(Graphics graphics) {
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < 12; i8++) {
                int i9 = i8 + (i2 * 12);
                if (f330x[i9]) {
                    i3++;
                    int i10 = f326av[i9] - ((aW * 1239) >> 12);
                    int i11 = f327aw[i9] - ((aX * 1239) >> 12);
                    if (i10 < -4) {
                        i4++;
                    } else if (i10 >= cQ + 4) {
                        i6++;
                    }
                    if (i11 < -9) {
                        i5++;
                    } else if (i11 >= cR + 9) {
                        i7++;
                    }
                    int i12 = !a(i10 + aW, (i11 + aX) - 0, 4, 9 + 0) ? -1 : !a((i10 + aW) - 2, ((i11 + aX) - 2) - 0, 8, 13 + 0) ? 2 : !a((i10 + aW) - 5, ((i11 + aX) - 5) - 0, 14, 19 + 0) ? 1 : 0;
                    if (i12 != -1) {
                        graphics.drawImage(f260a[17 + i12][0], i10, i11, 20);
                    }
                }
            }
            if (i4 == i3) {
                d((((aW * 1239) >> 12) + cQ) - 1, CGame.m1a(cR) + ((aX * 1239) >> 12), i2 * 12);
            } else if (i6 == i3) {
                d(((aW * 1239) >> 12) - 20, CGame.m1a(cR) + ((aX * 1239) >> 12), i2 * 12);
            } else if (i5 == i3) {
                d(CGame.m1a(cQ) + ((aW * 1239) >> 12), (((aX * 1239) >> 12) + cR) - 1, i2 * 12);
            } else if (i7 == i3) {
                d(CGame.m1a(cQ) + ((aW * 1239) >> 12), ((aX * 1239) >> 12) - 20, i2 * 12);
            }
        }
    }

    static void i(Graphics graphics) {
        m29b(graphics, (9 * cR) / 220);
    }

    static void m29b(Graphics graphics, int i2) {
        graphics.setClip(0, 0, cQ, cR - i2);
        for (int i3 = 0; i3 < 1; i3++) {
            graphics.drawImage(f260a[20][(at + 4) % f292j[20][0]], 0, i3, 20);
            graphics.drawImage(f260a[20][(at + 6) % f292j[20][0]], 0, ((cR - 1) - i2) - i3, 20);
            graphics.drawImage(f260a[21][(at + 8) % f292j[21][0]], i3, 1, 20);
            graphics.drawImage(f260a[21][(at + 2) % f292j[21][0]], (cQ - 1) - i3, 1, 20);
            if (220 < cR) {
                graphics.drawImage(f260a[21][(at + 8) % f292j[21][0]], i3, 220 - i2, 20);
                graphics.drawImage(f260a[21][(at + 2) % f292j[21][0]], (cQ - 1) - i3, 220 - i2, 20);
            }
            if (176 < cQ) {
                graphics.drawImage(f260a[20][(at + 4) % f292j[20][0]], 176, i3, 20);
                graphics.drawImage(f260a[20][(at + 6) % f292j[20][0]], 176, ((cR - 1) - i2) - i3, 20);
            }
            if (440 - i2 < cR) {
                graphics.drawImage(f260a[21][(at + 8) % f292j[21][0]], i3, 440 - (2 * i2), 20);
                graphics.drawImage(f260a[21][(at + 2) % f292j[21][0]], (cQ - 1) - i3, 440 - (2 * i2), 20);
            }
            if (352 < cQ) {
                graphics.drawImage(f260a[20][(at + 4) % f292j[20][0]], 352, i3, 20);
                graphics.drawImage(f260a[20][(at + 6) % f292j[20][0]], 352, ((cR - 1) - i2) - i3, 20);
            }
        }
        graphics.setClip(0, 0, cQ, cR);
    }

    static int m30a(int i2, int i3, int i4) {
        if (i4 == 100) {
            return i3;
        }
        int i5 = (i2 >> 16) & 255;
        int i6 = (i2 >> 8) & 255;
        int i7 = i2 & 255;
        int i8 = i5 + (((((i3 >> 16) & 255) - i5) * i4) / 100);
        int i9 = i6 + (((((i3 >> 8) & 255) - i6) * i4) / 100);
        return (i8 << 16) | (i9 << 8) | (i7 + ((((i3 & 255) - i7) * i4) / 100));
    }

    static void a(Graphics graphics, int i2, int i3, int i4) {
        if (i4 == 4) {
            graphics.setClip(i2, i3, 13, 20);
            graphics.drawImage(f85e, i2 - 22, i3 - 20, 20);
        } else if (i4 == 16) {
            graphics.setClip(i2, i3, 20, 13);
            graphics.drawImage(f85e, i2 - 0, i3 - 26, 20);
        } else if (i4 == 8) {
            graphics.setClip(i2, i3, 13, 20);
            graphics.drawImage(f85e, i2 - 22, i3 - 0, 20);
        } else if (i4 == 32) {
            graphics.setClip(i2, i3, 20, 13);
            graphics.drawImage(f85e, i2 - 0, i3 - 13, 20);
        }
        graphics.setClip(0, 0, cQ, cR);
    }

    static void c(Graphics graphics, int i2, int i3, int i4, int i5, int i6) {
        if (i4 == 4) {
            for (int i7 = 0; i7 < i6; i7++) {
                graphics.fillRect(i2 - i7, i3 + i7, 1, i5 - (2 * i7));
            }
            return;
        }
        if (i4 == 16) {
            for (int i8 = 0; i8 < i6; i8++) {
                graphics.fillRect(i2 + i8, i3 - i8, i5 - (2 * i8), 1);
            }
            return;
        }
        if (i4 == 8) {
            for (int i9 = 0; i9 < i6; i9++) {
                graphics.fillRect(i2 + i9, i3 + i9, 1, i5 - (2 * i9));
            }
            return;
        }
        if (i4 == 32) {
            for (int i10 = 0; i10 < i6; i10++) {
                graphics.fillRect(i2 + i10, i3 + i10, i5 - (2 * i10), 1);
            }
        }
    }

    static void m31c(Graphics graphics, int i2) {
        int width = (cQ - f83c.getWidth()) / 2;
        if (!f368w) {
            bn++;
            bm += bn;
            int i3 = f369aW[(bo * by * 2) + 1];
            int i4 = ((bp + bq) * 4641) >> 12;
            if (bm > i3) {
                bm = i3;
                f368w = true;
            }
        }
        if (f368w) {
            int i5 = bo * by * 2;
            if (br == 0) {
                if (bv <= 1) {
                    bx = bv + 1;
                } else if (bv >= by - 1) {
                    bx = bv - 1;
                } else if (bw < bv && CGame.m1a(10) > 1) {
                    bx = bv + 1;
                } else if ((bw <= bv || CGame.m1a(10) <= 1) && CGame.m1a(2) != 0) {
                    bx = bv + 1;
                } else {
                    bx = bv - 1;
                }
                int i6 = f369aW[i5 + (bx * 2)] - f369aW[i5 + (bv * 2)];
                int i7 = f369aW[(i5 + (bx * 2)) + 1] - f369aW[(i5 + (bv * 2)) + 1];
                if (i6 < 0) {
                    br = 2;
                    bs = -1;
                    bt = 3;
                } else if (i6 > 0) {
                    br = 2;
                    bs = 1;
                    bt = 4;
                } else if (i7 < 0) {
                    br = 1;
                    bs = -1;
                    bt = 1;
                } else if (i7 > 0) {
                    br = 1;
                    bs = 1;
                    bt = 2;
                }
                bu = 0;
            } else {
                int i8 = f369aW[i5 + (bx * 2)];
                int i9 = f369aW[i5 + (bx * 2) + 1];
                if (bp == i8 && bq == i9) {
                    br = 0;
                    bw = bv;
                    bv = bx;
                } else {
                    short s2 = f292j[0][bt];
                    bu += 5;
                    if (bu >= s2) {
                        if (br == 2 && bs == -1) {
                            bp--;
                        } else if (br == 2 && bs == 1) {
                            bp++;
                        } else if (br == 1 && bs == -1) {
                            bq--;
                        } else if (br == 1 && bs == 1) {
                            bq++;
                        }
                        bu = 0;
                    }
                }
            }
        } else {
            bt = 0;
            bu = 0;
        }
        int i10 = width + bl + (((bp - bq) * 7099) >> 12);
        int i11 = bm + i2 + (((bp + bq) * 4641) >> 12);
        int i12 = bt;
        int i13 = bu;
        short s3 = f295d[0][i12][i13];
        int i14 = i10 + ((f293b[0][i12][i13] << 12) / 45056);
        int i15 = i11 + ((f294c[0][i12][i13] << 12) / 45056);
        for (int i16 = 0; i16 < f264a[0][s3]; i16++) {
            f344aL[0] = 22;
            f354t = false;
            aN = 0;
            bg = 0;
            i();
            f372c.setColor(m30a(16777215, f270an[f265d[0][s3][i16]], 50));
            for (int i17 = 0; i17 < f266a[0][s3][i16]; i17++) {
                graphics.drawLine(((f267a[0][s3][i16][i17] << 12) / 45056) + i14, ((f268b[0][s3][i16][i17] << 12) / 45056) + i15, ((f269c[0][s3][i16][i17] << 12) / 45056) + i14, ((f268b[0][s3][i16][i17] << 12) / 45056) + i15);
            }
        }
    }

    protected void paint(Graphics graphics) {
        int height;
        if (this.f414L) {
            this.f414L = false;
            p(graphics);
        }
        if (EdgeConfig.m16b()) {
            a(false);
        }
        if (EdgeConfig.a(this, graphics)) {
            if (!this.f413K) {
                a(false);
            }
            this.f413K = true;
            return;
        }
        if (this.f415M) {
            this.f415M = false;
            p(graphics);
        }
        this.f413K = false;
        f372c = graphics;
        if (f373x && f372c != f80a) {
            System.out.println("pause");
            f372c.setColor(16777215);
            f372c.fillRect(0, 0, cQ, cR);
            f372c.setColor(0);
            a(f372c, f68b[70], cQ / 2, cR / 2, (3686 * cQ) / 176, (3686 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 3);
            return;
        }
        if (CGame.d != 3) {
            o(f372c);
        } else {
            if (f354t && f355u && at % 2 == 0) {
                return;
            }
            c(f372c);
            k();
            e(f372c);
            f(f372c);
            b(f372c);
            if (!f74m || at % 2 == 0) {
            }
            int length = f358aV.length * 10;
            int length2 = length / f358aV.length;
            int i2 = at % length;
            int length3 = (f358aV.length * i2) / length;
            graphics.setColor(m30a(f358aV[length3], f358aV[(length3 + 1) % f358aV.length], (100 * (i2 - (length3 * length2))) / length2));
            c(f372c, cQ / 2, 0, 32, (10 * cQ) / 176, (5 * cR) / 220);
        }
        if (f101p) {
            f372c.setColor(16711935);
            f372c.drawString(new StringBuffer().append("").append(au).toString(), cQ - 2, 2, 24);
        }
        if (EdgeConfig.g && EdgeConfig.L && (height = super/*javax.microedition.lcdui.Displayable*/.getHeight() - EdgeConfig.f20e) > 0) {
            f372c.setColor(0);
            f372c.setClip(0, 0, super/*javax.microedition.lcdui.Displayable*/.getWidth(), super/*javax.microedition.lcdui.Displayable*/.getHeight());
            f372c.fillRect(0, EdgeConfig.f20e, super/*javax.microedition.lcdui.Displayable*/.getWidth(), height);
        }
    }

    static void j(Graphics graphics) {
        if (r <= 10) {
            int i2 = (255 * (10 - r)) / 10;
            f372c.setColor(255 - i2, 255 - i2, 255 - i2);
            f372c.fillRect(0, 0, cQ, cR);
            r++;
            return;
        }
        int i3 = 100;
        int i4 = 16777215;
        if (s <= 15) {
            i3 = (100 * (15 - (15 - s))) / 15;
            s++;
        }
        if (s > 15 && r > 10) {
            t += u;
        }
        if (T >= 0) {
            i4 = 0;
            i3 = (100 * T) / 8;
        }
        f372c.setColor(m30a(i4, 3881787, i3));
        f372c.fillRect((0 * cQ) / 176, (0 * cR) / 220, (176 * cQ) / 176, (43 * cR) / 220);
        int i5 = 0 + 1;
        f372c.setColor(m30a(i4, f358aV[(t + 0) % f358aV.length], i3));
        a(f372c, f68b[18], (13 * cQ) / 176, (14 * cR) / 220, (6144 * cQ) / 176, (6144 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 68);
        if (t >= 1) {
            if (T >= 0) {
                i5++;
                f372c.setColor(m30a(i4, f358aV[(t + i5) % f358aV.length], i3));
            } else if (t < 11) {
                i5++;
                f372c.setColor(m30a(3881787, f358aV[(t + i5) % f358aV.length], (100 * (t - 1)) / 10));
            } else {
                i5++;
                f372c.setColor(f358aV[(t + i5) % f358aV.length]);
            }
            a(f372c, new StringBuffer().append("").append(aL < 10 ? new StringBuffer().append("0").append(aL).toString() : new StringBuffer().append("").append(aL).toString()).toString(), (13 * cQ) / 176, (35 * cR) / 220, (12288 * cQ) / 176, (12288 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 68);
        }
        if (t >= 7) {
            if (T >= 0) {
                int i6 = i5;
                i5++;
                f372c.setColor(m30a(i4, f358aV[(t + i6) % f358aV.length], i3));
            } else if (t < 17) {
                int i7 = i5;
                i5++;
                f372c.setColor(m30a(3881787, f358aV[(t + i7) % f358aV.length], (100 * (t - 7)) / 10));
            } else {
                int i8 = i5;
                i5++;
                f372c.setColor(f358aV[(t + i8) % f358aV.length]);
            }
            a(f372c, f68b[19], (172 * cQ) / 176, (39 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 72);
        }
        f372c.setColor(m30a(i4, 16777215, i3));
        f372c.fillRect((0 * cQ) / 176, (43 * cR) / 220, (176 * cQ) / 176, (52 * cR) / 220);
        if (t >= 13) {
            if (T >= 0) {
                f372c.setColor(m30a(i4, 3881787, i3));
            } else if (t < 23) {
                f372c.setColor(m30a(16777215, 3881787, (100 * (t - 13)) / 10));
            } else {
                f372c.setColor(3881787);
            }
            a(f372c, new StringBuffer().append(f68b[21]).append(":").toString(), (3 * cQ) / 176, (46 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
        }
        if (t >= 19) {
            if (T >= 0) {
                f372c.setColor(m30a(i4, 10592673, i3));
            } else if (t < 29) {
                f372c.setColor(m30a(16777215, 10592673, (100 * (t - 19)) / 10));
            } else {
                f372c.setColor(10592673);
            }
            int i9 = (z / 22) / 60;
            int i10 = (z / 22) % 60;
            int i11 = (100 * (z % 22)) / 22;
            a(f372c, new StringBuffer().append("").append(i9 < 10 ? new StringBuffer().append("0").append(i9).toString() : new StringBuffer().append("").append(i9).toString()).append("' ").append(i10 < 10 ? new StringBuffer().append("0").append(i10).toString() : new StringBuffer().append("").append(i10).toString()).append("\" ").append(i11 < 10 ? new StringBuffer().append("0").append(i11).toString() : new StringBuffer().append("").append(i11).toString()).toString(), (172 * cQ) / 176, (65 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 72);
        }
        if (t >= 25) {
            if (T >= 0) {
                f372c.setColor(m30a(i4, 10592673, i3));
            } else if (t < 35) {
                f372c.setColor(m30a(16777215, 10592673, (100 * (t - 25)) / 10));
            } else {
                f372c.setColor(10592673);
            }
            a(f372c, new StringBuffer().append(f68b[20]).append(":").toString(), (3 * cQ) / 176, (72 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
            int i12 = y / 22;
            int i13 = (100 * (y % 22)) / 22;
            if (y > 0) {
                if (T >= 0) {
                    int i14 = i5;
                    i5++;
                    f372c.setColor(m30a(i4, f358aV[(t + i14) % f358aV.length], i3));
                } else if (t < 35) {
                    int i15 = i5;
                    i5++;
                    f372c.setColor(m30a(16777215, f358aV[(t + i15) % f358aV.length], (100 * (t - 25)) / 10));
                } else {
                    int i16 = i5;
                    i5++;
                    f372c.setColor(f358aV[(t + i16) % f358aV.length]);
                }
            } else if (T >= 0) {
                f372c.setColor(m30a(i4, 10592673, i3));
            } else if (t < 35) {
                f372c.setColor(m30a(16777215, 10592673, (100 * (t - 25)) / 10));
            } else {
                f372c.setColor(10592673);
            }
            a(f372c, new StringBuffer().append(y > 0 ? "-" : "").append(i12).append(",").append(i13 < 10 ? new StringBuffer().append("0").append(i13).toString() : new StringBuffer().append("").append(i13).toString()).toString(), (172 * cQ) / 176, (79 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 72);
        }
        if (t >= 31) {
            if (T >= 0) {
                int i17 = i5;
                i5++;
                f372c.setColor(m30a(i4, f358aV[(t + i17) % f358aV.length], i3));
            } else if (t < 41) {
                int i18 = i5;
                i5++;
                f372c.setColor(m30a(16777215, f358aV[(t + i18) % f358aV.length], (100 * (t - 31)) / 10));
            } else {
                int i19 = i5;
                i5++;
                f372c.setColor(f358aV[(t + i19) % f358aV.length]);
            }
            f372c.fillRect((0 * cQ) / 176, (83 * cR) / 220, (176 * cQ) / 176, (12 * cR) / 220);
            int i20 = (A / 22) / 60;
            int i21 = (A / 22) % 60;
            int i22 = (100 * (A % 22)) / 22;
            if (T >= 0) {
                f372c.setColor(m30a(i4, 3881787, i3));
            } else if (t < 41) {
                f372c.setColor(m30a(16777215, 3881787, (100 * (t - 31)) / 10));
            } else {
                f372c.setColor(3881787);
            }
            a(f372c, new StringBuffer().append("").append(i20 < 10 ? new StringBuffer().append("0").append(i20).toString() : new StringBuffer().append("").append(i20).toString()).append("' ").append(i21 < 10 ? new StringBuffer().append("0").append(i21).toString() : new StringBuffer().append("").append(i21).toString()).append("\" ").append(i22 < 10 ? new StringBuffer().append("0").append(i22).toString() : new StringBuffer().append("").append(i22).toString()).toString(), (172 * cQ) / 176, (92 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 72);
        }
        f372c.setColor(m30a(i4, 10592673, i3));
        f372c.fillRect(0, (70 * cR) / 220, cQ, 1);
        f372c.fillRect(0, (82 * cR) / 220, cQ, 1);
        f372c.setColor(m30a(i4, 13816530, i3));
        f372c.fillRect((0 * cQ) / 176, (107 * cR) / 220, (176 * cQ) / 176, (102 * cR) / 220);
        f372c.setColor(m30a(i4, 3881787, i3));
        f372c.fillRect((0 * cQ) / 176, (95 * cR) / 220, (176 * cQ) / 176, (12 * cR) / 220);
        if (t >= 78) {
            int i23 = ((-74) * (10 - ((t <= 88 ? t : 88) - 78))) / 10;
            f372c.fillRect(((0 + i23) * cQ) / 176, (107 * cR) / 220, (52 * cQ) / 176, (13 * cR) / 220);
            f372c.fillTriangle(((i23 + 52) * cQ) / 176, (107 * cR) / 220, (((i23 + 52) + 22) * cQ) / 176, (107 * cR) / 220, ((i23 + 52) * cQ) / 176, (120 * cR) / 220);
            f372c.setColor(m30a(i4, 16777215, i3));
            a(f372c, f68b[22], ((3 + i23) * cQ) / 176, (108 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
        }
        if (f66j && t >= 52) {
            if (T >= 0) {
                int i24 = i5;
                i5++;
                f372c.setColor(m30a(i4, f358aV[(t + i24) % f358aV.length], i3));
            } else if (t < 62) {
                int i25 = i5;
                i5++;
                f372c.setColor(m30a(3881787, f358aV[(t + i25) % f358aV.length], (100 * (t - 52)) / 10));
            } else {
                int i26 = i5;
                i5++;
                f372c.setColor(f358aV[(t + i26) % f358aV.length]);
            }
            int i27 = 4096 + ((40960 * (10 - ((t <= 62 ? t : 62) - 52))) / 10);
            int i28 = t < 62 ? (cQ / 2) + 10 : ((cQ / 2) + 10) - (((t - 62) * 4) % ((cQ / 2) + (10 * f391h)));
            a(f372c, f68b[30], i28, (97 * cR) / 220, (i27 * cQ) / 176, (4096 * cR) / 220, 17);
            a(f372c, f68b[30], i28 + (cQ / 2) + (10 * ((f391h * cQ) / 176)), (97 * cR) / 220, (i27 * cQ) / 176, (4096 * cR) / 220, 17);
        }
        if (t >= 92) {
            int i29 = (66 * ((t <= 102 ? t : 102) - 92)) / 10;
            if (i29 < 10) {
                i29 = 10;
            }
            int i30 = 145 - (i29 / 2);
            f372c.setColor(m30a(i4, 10592673, i3));
            f372c.fillRect((86 * cQ) / 176, (i30 * cR) / 220, (79 * cQ) / 176, (i29 * cR) / 220);
            f372c.setColor(m30a(i4, 16777215, i3));
            f372c.fillRect((88 * cQ) / 176, ((i30 + 2) * cR) / 220, (75 * cQ) / 176, ((i29 - 4) * cR) / 220);
            if (t >= 98) {
                if (t < 113) {
                    int i31 = (((((f391h * 16384) + 5) + 3) * ((t <= 113 ? t : 113) - 98)) / 15) >> 12;
                    f372c.setColor(3881787);
                    f372c.fillRect(((125 - (i31 / 2)) * cQ) / 176, (145 * cR) / 220, (i31 * cQ) / 176, (1 * cR) / 220);
                } else {
                    int i32 = (t <= 119 ? t : 119) - 109;
                    int i33 = (12288 * i32) / 10;
                    if (i33 < 4096 / f392i) {
                        i33 = 4096 / f392i;
                    }
                    int i34 = (3 * i32) / 10;
                    int i35 = (3 * i32) / 10;
                    int i36 = (100 * i32) / 10;
                    String str = "";
                    if (C == 0) {
                        str = "D";
                    } else if (C == 1) {
                        str = "C";
                    } else if (C == 2) {
                        str = "B";
                    } else if (C == 3) {
                        str = "A";
                    } else if (C == 4) {
                        str = "S";
                    } else if (C == 5) {
                        str = "S+";
                    }
                    if (T >= 0) {
                        if (str == "S" || str == "S+") {
                            f372c.setColor(m30a(i4, 5395026, i3));
                        } else {
                            f372c.setColor(m30a(i4, 13619151, i3));
                        }
                    } else if (str == "S" || str == "S+") {
                        f372c.setColor(m30a(i4, 5395026, i36));
                    } else {
                        f372c.setColor(m30a(i4, 13619151, i36));
                    }
                    if (str == "S+") {
                        a(f372c, "S", ((125 - i35) * cQ) / 176, ((145 + i35) * cR) / 220, (16384 * cQ) / 176, (i33 * cR) / 220, (i34 * cQ) / 176, (i34 * cR) / 220, 3);
                    } else {
                        a(f372c, str, ((125 - i35) * cQ) / 176, ((145 + i35) * cR) / 220, (16384 * cQ) / 176, (i33 * cR) / 220, (i34 * cQ) / 176, (i34 * cR) / 220, 3);
                    }
                    if (T >= 0) {
                        if (str == "S" || str == "S+") {
                            int i37 = i5;
                            int i38 = i5 + 1;
                            f372c.setColor(m30a(0, f358aV[(t + i37) % f358aV.length], i3));
                        } else {
                            f372c.setColor(0);
                        }
                    } else if (str == "S" || str == "S+") {
                        int i39 = i5 + 1;
                        int i40 = i39 + 1;
                        f372c.setColor(m30a(0, f358aV[(t + i39) % f358aV.length], i36));
                    } else if (t >= 119) {
                        int i41 = 50;
                        if (str == "A") {
                            i41 = 2;
                        } else if (str == "B") {
                            i41 = 8;
                        } else if (str == "C") {
                            i41 = 20;
                        }
                        int i42 = t - 119;
                        if (i42 % i41 < i41 / 2) {
                            f372c.setColor(m30a(0, 16777215, (100 * (i42 % (i41 / 2))) / (i41 / 2)));
                        } else {
                            f372c.setColor(m30a(16777215, 0, (100 * ((i42 - (i41 / 2)) % (i41 / 2))) / (i41 / 2)));
                        }
                    } else {
                        f372c.setColor(0);
                    }
                    if (str == "S+") {
                        int iA = a(f372c, "S", (125 * cQ) / 176, (145 * cR) / 220, (16384 * cQ) / 176, (i33 * cR) / 220, (i34 * cQ) / 176, (i34 * cR) / 220, 3);
                        a(f372c, "+", (((125 + iA) + (iA / 4)) * cQ) / 176, (145 * cR) / 220, (8192 * cQ) / 176, ((i33 / 2) * cR) / 220, ((i34 / 2) * cQ) / 176, ((i34 / 2) * cR) / 220, 3);
                    } else {
                        a(f372c, str, (125 * cQ) / 176, (145 * cR) / 220, (16384 * cQ) / 176, (i33 * cR) / 220, (i34 * cQ) / 176, (i34 * cR) / 220, 3);
                    }
                }
            }
        }
        f372c.setColor(m30a(i4, 16777215, i3));
        f372c.fillRect((0 * cQ) / 176, (184 * cR) / 220, (176 * cQ) / 176, (23 * cR) / 220);
        f372c.setColor(m30a(i4, 10592673, i3));
        f372c.fillRect(0, (183 * cR) / 220, cQ, 1);
        f372c.fillRect(0, (195 * cR) / 220, cQ, 1);
        f372c.fillRect(0, (207 * cR) / 220, cQ, 1);
        if (t >= 115) {
            if (T >= 0) {
                f372c.setColor(m30a(i4, 3881787, i3));
            } else if (t < 125) {
                f372c.setColor(m30a(16777215, 3881787, (100 * (t - 115)) / 10));
            } else {
                f372c.setColor(3881787);
            }
            a(f372c, new StringBuffer().append(f68b[23]).append(":").toString(), (7 * cQ) / 176, (185 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
            a(f372c, new StringBuffer().append("").append(x).toString(), (131 * cQ) / 176, (185 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 24);
        }
        if (t >= 121) {
            if (T >= 0) {
                f372c.setColor(m30a(i4, 3881787, i3));
            } else if (t < 131) {
                f372c.setColor(m30a(16777215, 3881787, (100 * (t - 121)) / 10));
            } else {
                f372c.setColor(3881787);
            }
            a(f372c, new StringBuffer().append(f68b[24]).append(":").toString(), (7 * cQ) / 176, (197 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
            a(f372c, new StringBuffer().append("").append(B).toString(), (131 * cQ) / 176, (197 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 24);
            a(f372c, new StringBuffer().append("/").append((int) f421Z[aL - 1]).toString(), (160 * cQ) / 176, (197 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 24);
        }
        f372c.setColor(m30a(i4, 3881787, i3));
        f372c.fillRect((0 * cQ) / 176, (209 * cR) / 220, (176 * cQ) / 176, (11 * cR) / 220);
        if (t >= 127) {
            if (T >= 0) {
                f372c.setColor(m30a(i4, 3881787, i3));
            } else if (t < 137) {
                f372c.setColor(m30a(3881787, 16777215, (100 * (t - 127)) / 10));
            } else {
                f372c.setColor(16777215);
            }
            a(f372c, f68b[28], (155 * cQ) / 176, (217 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 72);
            a(f372c, f68b[29], (22 * cQ) / 176, (217 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 68);
            if (T >= 0) {
                f372c.setColor(i4);
            } else if (t >= 137) {
                int i43 = t - 137;
                if (i43 % 20 < 10) {
                    f372c.setColor(m30a(16777215, 3881787, (100 * (i43 % 10)) / 10));
                } else {
                    f372c.setColor(m30a(3881787, 16777215, (100 * ((i43 - 10) % 10)) / 10));
                }
            }
            c(f372c, (163 * cQ) / 176, (211 * cR) / 220, 32, (11 * cQ) / 176, (6 * cR) / 220);
            c(f372c, (3 * cQ) / 176, (211 * cR) / 220, 32, (11 * cQ) / 176, (6 * cR) / 220);
        }
    }

    static void k(Graphics graphics) {
        int i2 = EdgeConfig.J ? 0 - 12 : 0;
        if (EdgeConfig.y) {
            i2 -= 12;
        }
        f372c.drawImage(f79a, 0, 0, 20);
        int i3 = S < 5 ? (100 * (5 - S)) / 5 : 0;
        if (T >= 0) {
            i3 = (100 * (4 - T)) / 4;
        }
        int i4 = CGame.e != 24 ? ((-i3) * 123) / 100 : 0;
        f372c.setColor(3881787);
        f372c.fillRect(0, (((0 + i4) + i2) * cR) / 220, cQ - 0, (123 * cR) / 220);
        f372c.setColor(f358aV[(at + 1) % f358aV.length]);
        a(f372c, f68b[27], (18 * cQ) / 176, ((14 + i4) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 68);
        f372c.setColor(f358aV[(at + 2) % f358aV.length]);
        a(f372c, new StringBuffer().append("").append(aL < 10 ? new StringBuffer().append("0").append(aL).toString() : new StringBuffer().append("").append(aL).toString()).toString(), (18 * cQ) / 176, ((32 + i4) * cR) / 220, (12288 * cQ) / 176, (12288 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 68);
        for (int i5 = 0; i5 < f421Z[aL - 1]; i5++) {
            int i6 = 9 - (i5 % 10);
            int i7 = i5 / 10;
            if (B > i5) {
                f372c.setColor(f358aV[(at - i5) % f358aV.length]);
            } else {
                f372c.setColor(8224125);
            }
            f372c.fillRect(((80 + (i6 * 9)) * cQ) / 176, (((16 + (i7 * 9)) + i4) * cR) / 220, (5 * cQ) / 176, (5 * cR) / 220);
        }
        int i8 = -1;
        byte b2 = -1;
        byte b3 = 2;
        if (!EdgeConfig.J) {
            b3 = (byte) (2 + 1);
            i8 = 2;
        }
        byte b4 = b3;
        byte b5 = (byte) (b3 + 1);
        if (!EdgeConfig.y) {
            b2 = b5;
            b5 = (byte) (b5 + 1);
        }
        String[] strArr = new String[2 + b5];
        byte b6 = (byte) (0 + 1);
        strArr[0] = f68b[31];
        byte b7 = (byte) (b6 + 1);
        strArr[b6] = f68b[29];
        if (i8 > 0) {
            b7 = (byte) (b7 + 1);
            strArr[b7] = f68b[53];
        }
        if (b4 > 0) {
            byte b8 = b7;
            b7 = (byte) (b7 + 1);
            strArr[b8] = f68b[10];
        }
        if (b2 > 0) {
            byte b9 = b7;
            b7 = (byte) (b7 + 1);
            strArr[b9] = f68b[15];
        }
        byte b10 = (byte) (b7 + 1);
        strArr[b7] = f68b[33];
        strArr[b10] = f68b[32];
        for (int i9 = 0; i9 < strArr.length; i9++) {
            int i10 = 12 * i9;
            int i11 = 0;
            if (bz == i9) {
                i11 = 11;
                f372c.setColor(f358aV[((at + 3) + i9) % f358aV.length]);
            } else {
                f372c.setColor(16777215);
            }
            f372c.fillRect(1, (((39 + i4) + i10) * cR) / 220, cQ - 2, (11 * cR) / 220);
            if (bz == i9) {
                f372c.setColor(3881787);
            } else {
                f372c.setColor(5592405);
            }
            a(f372c, strArr[i9], ((18 - i11) * cQ) / 176, (((47 + i4) + i10) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 68);
            if (i9 == i8) {
                a(f372c, f405j == 1 ? f68b[16] : f68b[17], (134 * cQ) / 176, (((47 + i4) + i10) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 68);
            }
            if (i9 == b4) {
                a(f372c, f57a == 1 ? f68b[16] : f68b[17], (134 * cQ) / 176, (((47 + i4) + i10) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 68);
            }
            if (i9 == b2) {
                a(f372c, f59c == 1 ? f68b[16] : f68b[17], (134 * cQ) / 176, (((47 + i4) + i10) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 68);
            }
        }
        if (CGame.e != 24 || i3 <= 0) {
            return;
        }
        a(f372c, 0, 0, cQ, cR, 16777215 | (((i3 * 255) / 100) << 24));
    }

    static void l(Graphics graphics) {
        int iM30a;
        boolean z2;
        int i2;
        int i3;
        int i4 = 100;
        if (S < 8) {
            i4 = (100 * S) / 8;
        } else if (T >= 0) {
            i4 = (100 * T) / 8;
        }
        int iM30a2 = 3881787;
        int iM30a3 = 8224125;
        int iM30a4 = 16777215;
        m30a(16777215, 8421504, i4);
        int iM30a5 = m30a(16777215, 0, i4);
        int iM30a6 = f358aV[at % f358aV.length];
        int iM30a7 = 11119017;
        int iM30a8 = 3881787;
        int iM30a9 = 14869218;
        int iM30a10 = 13553358;
        if (S < 8) {
            m30a(16777215, f358aV[at % f358aV.length], i4);
            m30a(16777215, f358aV[at % f358aV.length], i4);
            m30a(16777215, 8421504, i4);
            iM30a = m30a(16777215, 3881787, i4);
            iM30a5 = m30a(16777215, 0, i4);
            iM30a2 = m30a(8421504, 3881787, i4);
            iM30a3 = m30a(16777215, 8421504, i4);
            iM30a4 = m30a(8421504, 16777215, i4);
            m30a(16777215, 13290186, i4);
            iM30a7 = m30a(16777215, 11119017, i4);
            iM30a8 = m30a(16777215, 3881787, i4);
            iM30a9 = m30a(16777215, 14869218, i4);
            iM30a6 = m30a(16777215, f358aV[at % f358aV.length], i4);
            iM30a10 = m30a(16777215, 13553358, i4);
        } else if (T >= 0) {
            m30a(16777215, f358aV[at % f358aV.length], i4);
            iM30a = m30a(16777215, 3881787, i4);
            iM30a2 = m30a(8421504, 3881787, i4);
            iM30a3 = m30a(16777215, 8421504, i4);
            iM30a4 = m30a(8421504, 16777215, i4);
            m30a(16777215, 13290186, i4);
            iM30a7 = m30a(16777215, 11119017, i4);
            iM30a8 = m30a(16777215, 3881787, i4);
            iM30a9 = m30a(16777215, 14869218, i4);
            iM30a6 = m30a(16777215, f358aV[at % f358aV.length], i4);
            iM30a10 = m30a(16777215, 13553358, i4);
        } else {
            m30a(16777215, f358aV[at % f358aV.length], i4);
            iM30a = m30a(16777215, 3881787, i4);
        }
        f372c.setColor(16777215);
        f372c.fillRect(0, 0, cQ, cR);
        f372c.setColor(iM30a2);
        f372c.fillRect(1, 1, (cQ - 6) + 4, ((11 * cR) / 220) + 4);
        f372c.setColor(iM30a3);
        f372c.fillRect(3, 3, cQ - 6, (11 * cR) / 220);
        f372c.setColor(iM30a4);
        a(f372c, f68b[13], (20 * cQ) / 176, (4 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
        f372c.setClip((2 * cQ) / 176, (41 * cR) / 220, (170 * cQ) / 176, (149 * cR) / 220);
        f372c.setColor(iM30a9);
        f372c.fillRect((8 * cQ) / 176, ((46 - n) * cR) / 220, (103 * cQ) / 176, (55 * cR) / 220);
        f372c.setColor(16777215);
        f372c.fillRect(((8 * cQ) / 176) + 3, (((46 * cR) / 220) + 3) - ((n * cR) / 220), (89 * cQ) / 176, ((55 * cR) / 220) - 6);
        f372c.setColor(iM30a9);
        f372c.fillTriangle((100 * cQ) / 176, ((48 - n) * cR) / 220, (100 * cQ) / 176, ((99 - n) * cR) / 220, (50 * cQ) / 176, ((99 - n) * cR) / 220);
        int i5 = at % f292j[7][0];
        graphics.drawImage(f260a[7][i5], ((1 * cQ) / 176) + f293b[7][0][i5], (((43 * cR) / 220) + f294c[7][0][i5]) - ((n * cR) / 220), 20);
        f372c.setColor(iM30a8);
        a(f372c, "X", (45 * cQ) / 176, ((72 - n) * cR) / 220, (2048 * cQ) / 176, (2048 * cR) / 220, (1 * cQ) / 176, (1 * cR) / 220, 3);
        a(f372c, new StringBuffer().append("").append(m).toString(), (63 * cQ) / 176, ((70 - n) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 65);
        a(f372c, new StringBuffer().append("").append(l).toString(), (76 * cQ) / 176, ((86 - n) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 68);
        for (int i6 = 0; i6 < 7; i6++) {
            f372c.fillRect(((68 + i6) * cQ) / 176, (((79 - i6) - n) * cR) / 220, (2 * cQ) / 176, (2 * cR) / 220);
        }
        for (int i7 = 0; i7 < f422g.length; i7++) {
            int i8 = 4096;
            int i9 = p - i7;
            if (i9 % 200 < 100) {
                z2 = false;
                if (i9 > 8 && i9 % 200 < 8) {
                    i8 = (4096 * (i9 % 200)) / 8;
                } else if (i9 % 200 >= 100 - 8) {
                    i8 = (4096 * (100 - ((i9 % 200) + 1))) / 8;
                }
            } else {
                z2 = true;
                if (i9 % 200 < 100 + 8) {
                    i8 = (4096 * ((i9 % 200) - 100)) / 8;
                } else if (i9 % 200 >= 200 - 8) {
                    i8 = (4096 * (200 - ((i9 % 200) + 1))) / 8;
                }
            }
            int i10 = i8;
            if (i8 < (4096 / 8) / 2) {
                i8 = (4096 / 8) / 2;
            }
            if (i10 < 1000) {
                i10 = 0;
            }
            boolean z3 = f65f[i7] >= 4;
            if (i7 < 1) {
                int i11 = i7 + 2;
                i2 = 3 + (57 * (i11 % 3));
                i3 = 42 + (66 * (i11 / 3));
            } else {
                int i12 = (i7 - 1) + 3;
                i2 = 3 + (57 * (i12 % 3));
                i3 = 42 + (66 * (i12 / 3));
            }
            int i13 = i2 + 26;
            int i14 = i3 - n;
            if ((i14 * cR) / 220 > ((-66) * cR) / 220 && (i14 * cR) / 220 <= (190 * cR) / 220) {
                if (z3) {
                    for (int i15 = 0; i15 < 1; i15++) {
                        f372c.clipRect((((i13 - (((i13 - i2) * i8) >> 12)) * cQ) / 176) - 1, ((i14 * cR) / 220) - 1, ((((53 * cQ) / 176) + 2) * i8) >> 12, ((61 * cR) / 220) + 2);
                        graphics.drawImage(f260a[20][(at + 3) % f292j[20][0]], (i2 * cQ) / 176, (((i14 - 1) * cR) / 220) - i15, 20);
                        graphics.drawImage(f260a[20][(at + 7) % f292j[20][0]], (i2 * cQ) / 176, (((i14 + 61) * cR) / 220) + i15, 20);
                        graphics.drawImage(f260a[21][(at + 9) % f292j[21][0]], (((i13 - (((i13 - (i2 - 1)) * i8) >> 12)) * cQ) / 176) - i15, ((i14 * cR) / 220) - 1, 20);
                        graphics.drawImage(f260a[21][at % f292j[21][0]], (((i13 - (((i13 - (i2 + 53)) * i8) >> 12)) * cQ) / 176) + i15, ((i14 * cR) / 220) - 1, 20);
                        f372c.setClip((2 * cQ) / 176, (41 * cR) / 220, (170 * cQ) / 176, (149 * cR) / 220);
                    }
                } else {
                    f372c.setColor(iM30a7);
                    if (f56g > i7) {
                        f372c.fillRect(((i13 - (((i13 - (i2 + 2)) * i8) >> 12)) * cQ) / 176, ((i14 + 2) * cR) / 220, (((53 * i8) >> 12) * cQ) / 176, (61 * cR) / 220);
                    } else {
                        f372c.fillRect(((i2 + 2) * cQ) / 176, ((i14 + 2) * cR) / 220, (53 * cQ) / 176, (61 * cR) / 220);
                    }
                }
                if (f56g > i7) {
                    f372c.setColor(iM30a8);
                    f372c.fillRect(((i13 - (((i13 - i2) * i8) >> 12)) * cQ) / 176, (i14 * cR) / 220, (((53 * i8) >> 12) * cQ) / 176, (61 * cR) / 220);
                    if (z3) {
                        f372c.setColor(iM30a6);
                        f372c.fillRect(((i13 - (((i13 - (i2 + 1)) * i8) >> 12)) * cQ) / 176, ((i14 + 1) * cR) / 220, (((51 * i8) >> 12) * cQ) / 176, (14 * cR) / 220);
                    }
                    if (z3) {
                        f372c.setColor(iM30a8);
                    } else {
                        f372c.setColor(iM30a7);
                    }
                    if (f60d != 0) {
                        a(f372c, f68b[27], ((i13 - (((i13 - (i2 + 3)) * i8) >> 12)) * cQ) / 176, ((i14 + 13) * cR) / 220, (((2048 * i10) >> 12) * cQ) / 176, (4096 * cR) / 220, (((1 * i10) >> 12) * cQ) / 176, (0 * cR) / 220, 68);
                    }
                    a(f372c, i7 + 1 < 10 ? new StringBuffer().append("0").append(i7 + 1).toString() : new StringBuffer().append("").append(i7 + 1).toString(), ((i13 - (((i13 - (i2 + 35)) * i8) >> 12)) * cQ) / 176, ((i14 + 13) * cR) / 220, (((3276 * i10) >> 12) * cQ) / 176, (8192 * cR) / 220, (((1 * i10) >> 12) * cQ) / 176, (0 * cR) / 220, 68);
                    if (z2) {
                        f372c.setColor(iM30a7);
                        f372c.fillRect(((i13 - (((i13 - (i2 + 1)) * i8) >> 12)) * cQ) / 176, ((i14 + 17) * cR) / 220, (((51 * i8) >> 12) * cQ) / 176, (43 * cR) / 220);
                        for (int i16 = 0; i16 < f421Z[i7]; i16++) {
                            int i17 = (i16 % 5) * 10;
                            int i18 = (i16 / 5) * 9;
                            if (T >= 0) {
                                if (f64e[i7] > i16) {
                                    f372c.setColor(iM30a6);
                                } else {
                                    f372c.setColor(iM30a8);
                                }
                            } else if (f64e[i7] > i16) {
                                f372c.setColor(f358aV[((at - i16) - i7) % f358aV.length]);
                            } else {
                                f372c.setColor(iM30a3);
                            }
                            f372c.fillRect(((i13 - (((i13 - ((i2 + i17) + 4)) * i8) >> 12)) * cQ) / 176, (((i14 + i18) + 21) * cR) / 220, (((6 * i8) >> 12) * cQ) / 176, (6 * cR) / 220);
                        }
                    } else {
                        f372c.setColor(16777215);
                        f372c.fillRect(((i13 - (((i13 - (i2 + 1)) * i8) >> 12)) * cQ) / 176, ((i14 + 17) * cR) / 220, (((51 * i8) >> 12) * cQ) / 176, (12 * cR) / 220);
                        if (z3) {
                            f372c.setColor(16777215);
                        } else {
                            f372c.setColor(iM30a9);
                        }
                        f372c.fillRect(((i13 - (((i13 - (i2 + 1)) * i8) >> 12)) * cQ) / 176, ((i14 + 31) * cR) / 220, (((51 * i8) >> 12) * cQ) / 176, (29 * cR) / 220);
                        int i19 = (f63d[i7] / 22) / 60;
                        int i20 = (f63d[i7] / 22) % 60;
                        int i21 = (100 * (f63d[i7] % 22)) / 22;
                        f372c.setColor(iM30a8);
                        a(f372c, new StringBuffer().append("").append(i19 < 10 ? new StringBuffer().append("0").append(i19).toString() : new StringBuffer().append("").append(i19).toString()).toString(), ((i13 - (((i13 - (i2 + 3)) * i8) >> 12)) * cQ) / 176, ((i14 + 27) * cR) / 220, (((2457 * i10) >> 12) * cQ) / 176, (6144 * cR) / 220, (((1 * i10) >> 12) * cQ) / 176, (0 * cR) / 220, 68);
                        f372c.setColor(iM30a7);
                        a(f372c, ":", ((i13 - (((i13 - ((i2 + 3) + 14)) * i8) >> 12)) * cQ) / 176, ((i14 + 27) * cR) / 220, (((4096 * i10) >> 12) * cQ) / 176, (4096 * cR) / 220, (((1 * i10) >> 12) * cQ) / 176, (1 * cR) / 220, 68);
                        f372c.setColor(iM30a8);
                        a(f372c, i20 < 10 ? new StringBuffer().append("0").append(i20).toString() : new StringBuffer().append("").append(i20).toString(), ((i13 - (((i13 - ((i2 + 3) + 17)) * i8) >> 12)) * cQ) / 176, ((i14 + 27) * cR) / 220, (((2457 * i10) >> 12) * cQ) / 176, (6144 * cR) / 220, (((1 * i10) >> 12) * cQ) / 176, (0 * cR) / 220, 68);
                        f372c.setColor(iM30a7);
                        a(f372c, ":", ((i13 - (((i13 - ((i2 + 3) + 31)) * i8) >> 12)) * cQ) / 176, ((i14 + 27) * cR) / 220, (((4096 * i10) >> 12) * cQ) / 176, (4096 * cR) / 220, (((1 * i10) >> 12) * cQ) / 176, (1 * cR) / 220, 68);
                        f372c.setColor(iM30a8);
                        a(f372c, i21 < 10 ? new StringBuffer().append("0").append(i21).toString() : new StringBuffer().append("").append(i21).toString(), ((i13 - (((i13 - ((i2 + 3) + 34)) * i8) >> 12)) * cQ) / 176, ((i14 + 27) * cR) / 220, (((2457 * i10) >> 12) * cQ) / 176, (6144 * cR) / 220, (((1 * i10) >> 12) * cQ) / 176, (0 * cR) / 220, 68);
                        f372c.setColor(iM30a7);
                        a(f372c, f68b[26], ((i13 - (((i13 - (i2 + 3)) * i8) >> 12)) * cQ) / 176, ((i14 + 32) * cR) / 220, (((2048 * i10) >> 12) * cQ) / 176, (4096 * cR) / 220, (((1 * i10) >> 12) * cQ) / 176, (0 * cR) / 220, 20);
                        String str = "";
                        if (f65f[i7] == 0) {
                            str = "D.";
                        } else if (f65f[i7] == 1) {
                            str = "C.";
                        } else if (f65f[i7] == 2) {
                            str = "B.";
                        } else if (f65f[i7] == 3) {
                            str = "A.";
                        } else if (f65f[i7] == 4) {
                            str = "S";
                        } else if (f65f[i7] == 5) {
                            str = "S+";
                        }
                        if (str == "S+") {
                            f372c.setColor(iM30a7);
                            int iA = a(f372c, "S", ((i13 - (((i13 - ((i2 + 15) + 2)) * i8) >> 12)) * cQ) / 176, (((i14 + 57) + 2) * cR) / 220, (((10240 * i10) >> 12) * cQ) / 176, (8192 * cR) / 220, (((2 * i10) >> 12) * cQ) / 176, (2 * cR) / 220, 68);
                            f372c.setColor(iM30a6);
                            a(f372c, "S", ((i13 - (((i13 - (i2 + 15)) * i8) >> 12)) * cQ) / 176, ((i14 + 57) * cR) / 220, (((10240 * i10) >> 12) * cQ) / 176, (8192 * cR) / 220, (((2 * i10) >> 12) * cQ) / 176, (2 * cR) / 220, 68);
                            f372c.setColor(iM30a6);
                            a(f372c, "+", ((i13 - (((i13 - ((i2 + 15) + iA)) * i8) >> 12)) * cQ) / 176, ((i14 + 57) * cR) / 220, (((6144 * i10) >> 12) * cQ) / 176, (6144 * cR) / 220, (((1 * i10) >> 12) * cQ) / 176, (1 * cR) / 220, 68);
                        } else if (str == "S") {
                            f372c.setColor(iM30a7);
                            a(f372c, str, ((i13 - (((i13 - ((i2 + 15) + 2)) * i8) >> 12)) * cQ) / 176, (((i14 + 57) + 2) * cR) / 220, (((10240 * i10) >> 12) * cQ) / 176, (8192 * cR) / 220, (((2 * i10) >> 12) * cQ) / 176, (2 * cR) / 220, 68);
                            f372c.setColor(iM30a6);
                            a(f372c, str, ((i13 - (((i13 - (i2 + 15)) * i8) >> 12)) * cQ) / 176, ((i14 + 57) * cR) / 220, (((10240 * i10) >> 12) * cQ) / 176, (8192 * cR) / 220, (((2 * i10) >> 12) * cQ) / 176, (2 * cR) / 220, 68);
                        } else {
                            f372c.setColor(iM30a8);
                            a(f372c, str, ((i13 - (((i13 - (i2 + 4)) * i8) >> 12)) * cQ) / 176, ((i14 + 57) * cR) / 220, (((4096 * i10) >> 12) * cQ) / 176, (6144 * cR) / 220, (((1 * i10) >> 12) * cQ) / 176, (0 * cR) / 220, 68);
                        }
                    }
                    f372c.setColor(iM30a8);
                    f372c.drawLine(((i13 - (((i13 - i2) * i8) >> 12)) * cQ) / 176, (i14 * cR) / 220, ((i13 - (((i13 - ((i2 + 53) - 1)) * i8) >> 12)) * cQ) / 176, (i14 * cR) / 220);
                    f372c.drawLine(((i13 - (((i13 - ((i2 + 53) - 1)) * i8) >> 12)) * cQ) / 176, (i14 * cR) / 220, ((i13 - (((i13 - ((i2 + 53) - 1)) * i8) >> 12)) * cQ) / 176, (((i14 + 61) - 1) * cR) / 220);
                    f372c.drawLine(((i13 - (((i13 - ((i2 + 53) - 1)) * i8) >> 12)) * cQ) / 176, (((i14 + 61) - 1) * cR) / 220, ((i13 - (((i13 - i2) * i8) >> 12)) * cQ) / 176, (((i14 + 61) - 1) * cR) / 220);
                    f372c.drawLine(((i13 - (((i13 - i2) * i8) >> 12)) * cQ) / 176, (((i14 + 61) - 1) * cR) / 220, ((i13 - (((i13 - i2) * i8) >> 12)) * cQ) / 176, (i14 * cR) / 220);
                } else {
                    f372c.setColor(iM30a10);
                    f372c.fillRect(((i2 + 4) * cQ) / 176, ((i14 + 4) * cR) / 220, (49 * cQ) / 176, (57 * cR) / 220);
                    f372c.setColor(iM30a7);
                    if (f60d != 0) {
                        a(f372c, f68b[27], (((i2 + 2) + 3) * cQ) / 176, (((i14 + 2) + 13) * cR) / 220, (2048 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 68);
                    }
                    a(f372c, i7 + 1 < 10 ? new StringBuffer().append("0").append(i7 + 1).toString() : new StringBuffer().append("").append(i7 + 1).toString(), (((i2 + 2) + 35) * cQ) / 176, (((i14 + 2) + 13) * cR) / 220, (3276 * cQ) / 176, (8192 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 68);
                    f372c.fillTriangle((((i2 + 2) + 1) * cQ) / 176, (((i14 + 2) + 15) * cR) / 220, (((i2 + 2) + 47) * cQ) / 176, (((i14 + 2) + 15) * cR) / 220, (((i2 + 2) + 1) * cQ) / 176, (((i14 + 2) + 61) * cR) / 220);
                }
            }
        }
        f372c.setClip(0, 0, cQ, cR);
        f372c.setColor(iM30a);
        a(f372c, f68b[2], (20 * cQ) / 176, (201 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
        f372c.setColor(iM30a5);
        c(f372c, (6 * cQ) / 176, (201 * cR) / 220, 32, (11 * cQ) / 176, (6 * cR) / 220);
        m(f372c);
        i(f372c);
        a(f372c, (73 * cQ) / 176, ((23 - ((at / 2) % 3)) * cR) / 220, 16);
        a(f372c, (73 * cQ) / 176, ((193 + ((at / 2) % 3)) * cR) / 220, 32);
    }

    static void a(String str, int i2, int i3, int i4) {
        int iA = 0;
        int i5 = 0;
        int i6 = 0;
        Vector vector = new Vector();
        int i7 = 0;
        while (i7 < str.length()) {
            if (str.charAt(i7) == ' ' || str.charAt(i7) == '\n') {
                i6 = i7;
            }
            iA = iA + a(str.substring(i7, i7 + 1), i3, i4) + ((i3 + 4095) >> 12);
            if (iA >= i2 || str.charAt(i7) == '\n') {
                if (i6 == i5) {
                    vector.addElement(str.substring(i5, i7));
                    i6 = i7 + 1;
                    i5 = i6;
                    iA = 0;
                } else {
                    vector.addElement(str.substring(i5, i6));
                    i7 = i6;
                    i6++;
                    i5 = i6;
                    iA = 0;
                }
            }
            i7++;
        }
        if (iA != 0) {
            vector.addElement(str.substring(i5, i7));
        }
        f69c = new String[vector.size()];
        for (int i8 = 0; i8 < vector.size(); i8++) {
            f69c[i8] = (String) vector.elementAt(i8);
        }
        vector.removeAllElements();
    }

    static void m(Graphics graphics) {
        b(graphics, 3947580, 12566463);
    }

    static void b(Graphics graphics, int i2, int i3) {
        graphics.setColor(i2);
        graphics.fillRect(0, cR - ((9 * cR) / 220), cQ, (9 * cR) / 220);
        graphics.setColor(i3);
        a(f372c, f50c ? "demo version - mobigame 2009" : "mobigame 2009", (cQ + 10) - (v % (cQ + ((f50c ? (byte) 10 : (byte) 5) * f391h))), cR - ((9 * cR) / 220), (4096 * cQ) / 176, (4096 * cR) / 220, 20);
        if (v > cQ / 2) {
            a(f372c, f50c ? "demo version - mobigame 2009" : "mobigame 2009", (cQ + 10) - ((v % (cQ + ((f50c ? (byte) 10 : (byte) 5) * f391h))) + (cQ + ((f50c ? (byte) 10 : (byte) 5) * f391h))), cR - ((9 * cR) / 220), (4096 * cQ) / 176, (4096 * cR) / 220, 20);
        }
        v++;
    }

    static void d(Graphics graphics, int i2, int i3, int i4, int i5, int i6) {
        boolean z2;
        int iM30a = m30a(i5, 11119017, i4);
        int iM30a2 = m30a(i5, 3881787, i4);
        int iM30a3 = m30a(i5, 14869218, i4);
        int iM30a4 = m30a(i5, f358aV[at % f358aV.length], i4);
        int iM30a5 = m30a(i5, 13553358, i4);
        int iM30a6 = m30a(i5, 16777215, i4);
        int i7 = 4096;
        int i8 = p - i6;
        if (i8 % 200 < 100) {
            z2 = false;
            if (i8 > 8 && i8 % 200 < 8) {
                i7 = (4096 * (i8 % 200)) / 8;
            } else if (i8 % 200 >= 100 - 8) {
                i7 = (4096 * (100 - ((i8 % 200) + 1))) / 8;
            }
        } else {
            z2 = true;
            if (i8 % 200 < 100 + 8) {
                i7 = (4096 * ((i8 % 200) - 100)) / 8;
            } else if (i8 % 200 >= 200 - 8) {
                i7 = (4096 * (200 - ((i8 % 200) + 1))) / 8;
            }
        }
        int i9 = i7;
        if (i7 < (4096 / 8) / 2) {
            i7 = (4096 / 8) / 2;
        }
        if (i9 < 1000) {
            i9 = 0;
        }
        int i10 = i2 + 26;
        boolean z3 = f65f[i6] >= 4;
        if (z3 && i4 == 100) {
            for (int i11 = 0; i11 < 1; i11++) {
                graphics.clipRect(i10 - (((i10 - (i2 - 1)) * i7) >> 12), i3 - 1, ((((53 * cQ) / 176) + 2) * i7) >> 12, ((61 * cR) / 220) + 2);
                graphics.drawImage(f260a[20][(at + 3) % f292j[20][0]], i2, (i3 - 1) - i11, 20);
                graphics.drawImage(f260a[20][(at + 7) % f292j[20][0]], i2, i3 + ((61 * cR) / 220) + i11, 20);
                graphics.drawImage(f260a[21][(at + 9) % f292j[21][0]], i10 - (((i10 - ((i2 - 1) - i11)) * i7) >> 12), i3 - ((1 * cR) / 220), 20);
                graphics.drawImage(f260a[21][at % f292j[21][0]], i10 - (((i10 - ((i2 + ((53 * cQ) / 176)) + i11)) * i7) >> 12), i3 - ((1 * cR) / 220), 20);
                graphics.setClip(0, 0, cQ, cR);
            }
        } else {
            int i12 = 0;
            int i13 = 0;
            if (0 == 0) {
                i12 = -2;
                i13 = -2;
            }
            graphics.setColor(iM30a);
            if (f56g > i6) {
                graphics.fillRect(i10 - (((i10 - ((i2 + 2) + i12)) * i7) >> 12), i3 + 2 + i13, (((53 * cQ) / 176) * i7) >> 12, (61 * cR) / 220);
            } else {
                graphics.fillRect(i2 + 2 + i12, i3 + 2 + i13, (53 * cQ) / 176, (61 * cR) / 220);
            }
        }
        if (f56g > i6) {
            graphics.setColor(iM30a2);
            graphics.fillRect(i10 - (((i10 - i2) * i7) >> 12), i3, (((53 * cQ) / 176) * i7) >> 12, (61 * cR) / 220);
            if (z3) {
                graphics.setColor(iM30a4);
                graphics.fillRect(i10 - (((i10 - (i2 + 1)) * i7) >> 12), i3 + 1, (((51 * cQ) / 176) * i7) >> 12, (14 * cR) / 220);
            }
            if (z3) {
                graphics.setColor(iM30a2);
            } else {
                graphics.setColor(iM30a);
            }
            if (f60d != 0) {
                a(graphics, f68b[27], i10 - (((i10 - (i2 + ((3 * cQ) / 176))) * i7) >> 12), i3 + ((13 * cR) / 220), (((2048 * cQ) / 176) * i9) >> 12, (4096 * cR) / 220, (((1 * cQ) / 176) * i9) >> 12, (0 * cR) / 220, 68);
            }
            a(graphics, i6 + 1 < 10 ? new StringBuffer().append("0").append(i6 + 1).toString() : new StringBuffer().append("").append(i6 + 1).toString(), i10 - (((i10 - (i2 + ((35 * cQ) / 176))) * i7) >> 12), i3 + ((13 * cR) / 220), (((3276 * cQ) / 176) * i9) >> 12, (8192 * cR) / 220, (((1 * cQ) / 176) * i9) >> 12, (0 * cR) / 220, 68);
            if (z2) {
                graphics.setColor(iM30a3);
                graphics.fillRect(i10 - (((i10 - (i2 + ((1 * cQ) / 176))) * i7) >> 12), i3 + ((17 * cR) / 220), (((51 * cQ) / 176) * i7) >> 12, (43 * cR) / 220);
                for (int i14 = 0; i14 < f421Z[i6]; i14++) {
                    int i15 = (i14 % 5) * 10;
                    int i16 = (i14 / 5) * 9;
                    if (T >= 0) {
                        if (f64e[i6] > i14) {
                            graphics.setColor(iM30a4);
                        } else {
                            graphics.setColor(iM30a);
                        }
                    } else if (f64e[i6] > i14) {
                        graphics.setColor(f358aV[((at - i14) - i6) % f358aV.length]);
                    } else {
                        graphics.setColor(8224125);
                    }
                    graphics.fillRect(i10 - (((i10 - (i2 + (((i15 + 4) * cQ) / 176))) * i7) >> 12), i3 + (((i16 + 21) * cR) / 220), (((6 * cQ) / 176) * i7) >> 12, (6 * cR) / 220);
                }
            } else {
                graphics.setColor(iM30a6);
                graphics.fillRect(i10 - (((i10 - (i2 + ((1 * cQ) / 176))) * i7) >> 12), i3 + ((17 * cR) / 220), (((51 * cQ) / 176) * i7) >> 12, (12 * cR) / 220);
                if (z3) {
                    graphics.setColor(iM30a6);
                } else {
                    graphics.setColor(iM30a3);
                }
                graphics.fillRect(i10 - (((i10 - (i2 + ((1 * cQ) / 176))) * i7) >> 12), i3 + ((31 * cR) / 220), (((51 * cQ) / 176) * i7) >> 12, (29 * cR) / 220);
                int i17 = (f63d[i6] / 22) / 60;
                int i18 = (f63d[i6] / 22) % 60;
                int i19 = (100 * (f63d[i6] % 22)) / 22;
                graphics.setColor(iM30a2);
                a(graphics, new StringBuffer().append("").append(i17 < 10 ? new StringBuffer().append("0").append(i17).toString() : new StringBuffer().append("").append(i17).toString()).toString(), i10 - (((i10 - (i2 + ((3 * cQ) / 176))) * i7) >> 12), i3 + ((27 * cR) / 220), (((2457 * cQ) / 176) * i9) >> 12, (6144 * cR) / 220, (((1 * cQ) / 176) * i9) >> 12, (0 * cR) / 220, 68);
                graphics.setColor(iM30a);
                a(graphics, ":", i10 - (((i10 - (i2 + ((17 * cQ) / 176))) * i7) >> 12), i3 + ((27 * cR) / 220), (((4096 * cQ) / 176) * i9) >> 12, (4096 * cR) / 220, (((1 * cQ) / 176) * i9) >> 12, (1 * cR) / 220, 68);
                graphics.setColor(iM30a2);
                a(graphics, i18 < 10 ? new StringBuffer().append("0").append(i18).toString() : new StringBuffer().append("").append(i18).toString(), i10 - (((i10 - (i2 + ((20 * cQ) / 176))) * i7) >> 12), i3 + ((27 * cR) / 220), (((2457 * cQ) / 176) * i9) >> 12, (6144 * cR) / 220, (((1 * cQ) / 176) * i9) >> 12, (0 * cR) / 220, 68);
                graphics.setColor(iM30a);
                a(graphics, ":", i10 - (((i10 - (i2 + ((34 * cQ) / 176))) * i7) >> 12), i3 + ((27 * cR) / 220), (((4096 * cQ) / 176) * i9) >> 12, (4096 * cR) / 220, (((1 * cQ) / 176) * i9) >> 12, (1 * cR) / 220, 68);
                graphics.setColor(iM30a2);
                a(graphics, i19 < 10 ? new StringBuffer().append("0").append(i19).toString() : new StringBuffer().append("").append(i19).toString(), i10 - (((i10 - (i2 + ((37 * cQ) / 176))) * i7) >> 12), i3 + ((27 * cR) / 220), (((2457 * cQ) / 176) * i9) >> 12, (6144 * cR) / 220, (((1 * cQ) / 176) * i9) >> 12, (0 * cR) / 220, 68);
                graphics.setColor(iM30a);
                a(graphics, f68b[26], i10 - (((i10 - (i2 + ((3 * cQ) / 176))) * i7) >> 12), i3 + ((32 * cR) / 220), (((2048 * cQ) / 176) * i9) >> 12, (4096 * cR) / 220, (((1 * cQ) / 176) * i9) >> 12, (0 * cR) / 220, 20);
                String str = "";
                if (f65f[i6] == 0) {
                    str = "D.";
                } else if (f65f[i6] == 1) {
                    str = "C.";
                } else if (f65f[i6] == 2) {
                    str = "B.";
                } else if (f65f[i6] == 3) {
                    str = "A.";
                } else if (f65f[i6] == 4) {
                    str = "S";
                } else if (f65f[i6] == 5) {
                    str = "S+";
                }
                if (str == "S+") {
                    graphics.setColor(iM30a4);
                    int iA = a(graphics, "S", i10 - (((i10 - (i2 + ((15 * cQ) / 176))) * i7) >> 12), i3 + ((57 * cR) / 220), (((10240 * cQ) / 176) * i9) >> 12, (8192 * cR) / 220, (((2 * cQ) / 176) * i9) >> 12, (2 * cR) / 220, 68);
                    graphics.setColor(iM30a4);
                    a(graphics, "+", i10 - (((i10 - (i2 + (((15 + iA) * cQ) / 176))) * i7) >> 12), i3 + ((57 * cR) / 220), (((6144 * cQ) / 176) * i9) >> 12, (6144 * cR) / 220, (((1 * cQ) / 176) * i9) >> 12, (1 * cR) / 220, 68);
                } else if (str == "S") {
                    graphics.setColor(iM30a);
                    a(graphics, str, i10 - (((i10 - (i2 + ((17 * cQ) / 176))) * i7) >> 12), i3 + ((59 * cR) / 220), (((10240 * cQ) / 176) * i9) >> 12, (8192 * cR) / 220, (((2 * cQ) / 176) * i9) >> 12, (2 * cR) / 220, 68);
                    graphics.setColor(iM30a4);
                    a(graphics, str, i10 - (((i10 - (i2 + ((15 * cQ) / 176))) * i7) >> 12), i3 + ((57 * cR) / 220), (((10240 * cQ) / 176) * i9) >> 12, (8192 * cR) / 220, (((2 * cQ) / 176) * i9) >> 12, (2 * cR) / 220, 68);
                } else {
                    graphics.setColor(iM30a2);
                    a(graphics, str, i10 - (((i10 - (i2 + ((4 * cQ) / 176))) * i7) >> 12), i3 + ((57 * cR) / 220), (((4096 * cQ) / 176) * i9) >> 12, (6144 * cR) / 220, (((1 * cQ) / 176) * i9) >> 12, (0 * cR) / 220, 68);
                }
            }
            graphics.setColor(iM30a2);
            graphics.drawLine(i10 - (((i10 - i2) * i7) >> 12), i3, i10 - (((i10 - ((i2 + ((53 * cQ) / 176)) - 1)) * i7) >> 12), i3);
            graphics.drawLine(i10 - (((i10 - ((i2 + ((53 * cQ) / 176)) - 1)) * i7) >> 12), i3, i10 - (((i10 - ((i2 + ((53 * cQ) / 176)) - 1)) * i7) >> 12), (i3 + ((61 * cR) / 220)) - 1);
            graphics.drawLine(i10 - (((i10 - ((i2 + ((53 * cQ) / 176)) - 1)) * i7) >> 12), (i3 + ((61 * cR) / 220)) - 1, i10 - (((i10 - i2) * i7) >> 12), (i3 + ((61 * cR) / 220)) - 1);
            graphics.drawLine(i10 - (((i10 - i2) * i7) >> 12), (i3 + ((61 * cR) / 220)) - 1, i10 - (((i10 - i2) * i7) >> 12), i3);
        } else {
            int i20 = 0;
            int i21 = 0;
            if (0 == 0) {
                i20 = -2;
                i21 = -2;
            }
            graphics.setColor(iM30a5);
            graphics.fillRect(i2 + (((4 + i20) * cQ) / 176), i3 + (((4 + i21) * cR) / 220), (49 * cQ) / 176, (57 * cR) / 220);
            graphics.setColor(iM30a);
            if (f60d != 0) {
                a(graphics, f68b[27], i2 + (((5 + i20) * cQ) / 176), i3 + (((15 + i21) * cR) / 220), (2048 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 68);
            }
            a(graphics, i6 + 1 < 10 ? new StringBuffer().append("0").append(i6 + 1).toString() : new StringBuffer().append("").append(i6 + 1).toString(), i2 + (((37 + i20) * cQ) / 176), i3 + (((15 + i21) * cR) / 220), (3276 * cQ) / 176, (8192 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 68);
            f372c.fillTriangle(i2 + (((3 + i20) * cQ) / 176), i3 + (((17 + i21) * cR) / 220), i2 + (((49 + i20) * cQ) / 176), i3 + (((17 + i21) * cR) / 220), i2 + (((3 + i20) * cQ) / 176), i3 + (((63 + i21) * cR) / 220));
        }
        graphics.setClip(0, 0, cQ, cR);
    }

    static void n(Graphics graphics) {
        graphics.setColor(16777215);
        graphics.fillRect(0, 0, cQ, cR);
        graphics.drawImage(f83c, cQ / 2, 0, 17);
    }

    static void o(Graphics graphics) {
        int iM30a;
        int iM30a2;
        int iM30a3;
        int iM30a4;
        int iM30a5;
        int iM30a6;
        int i2;
        int iM30a7;
        int iM30a8;
        int iM30a9;
        int iM30a10;
        int iM30a11;
        int iM30a12;
        int iM30a13;
        int iM30a14;
        int iM30a15;
        int iM30a16;
        int i3;
        int iM30a17;
        int iM30a18;
        int iM30a19;
        switch (CGame.d) {
            case 0:
                a(graphics);
                break;
            case 2:
                int[] iArr = f42a ? new int[]{0, 0, 0, 1, 2, 4} : new int[]{0, 0, 1, 2, 4};
                int i4 = 0;
                if (T >= 0 && T < 4) {
                    i4 = ((3 - (134 + (15 * iArr[bz]))) * (100 - ((100 * T) / 4))) / 100;
                } else if (S < 4 && CGame.e != 0 && CGame.e != 19 && CGame.e != 18 && CGame.e != 13 && CGame.e != 6 && CGame.e != 21 && CGame.e != 12) {
                    i4 = 3 + (((3 - (134 + (15 * iArr[bz]))) * (100 - ((100 * S) / 4))) / 100);
                }
                n(f372c);
                if ((CGame.e != 0 && CGame.e != 19 && CGame.e != 18 && CGame.e != 13 && CGame.e != 6 && CGame.e != 21 && CGame.e != 12 && S >= 8 && P >= 0) || ((CGame.e == 0 || CGame.e == 19 || CGame.e == 18 || CGame.e == 13 || CGame.e == 12 || CGame.e == 6 || CGame.e == 21) && P >= 0)) {
                    if (am < f292j[13][0]) {
                        f372c.drawImage(f260a[13][f295d[13][0][am]], ((cQ - f83c.getWidth()) / 2) + 0 + f293b[13][0][am], i4 + 8 + f294c[13][0][am], 20);
                        am++;
                    } else {
                        f372c.drawImage(f84d, ((cQ - f83c.getWidth()) / 2) + 15, 8 + i4, 20);
                        m31c(f372c, i4);
                    }
                }
                if ((CGame.e == 0 || CGame.e == 13 || CGame.e == 18 || CGame.e == 19) && P <= f292j[13][0] + 5) {
                    graphics.setColor(3947580);
                    graphics.fillRect(0, cR - ((9 * cR) / 220), cQ, (9 * cR) / 220);
                } else {
                    int i5 = 100;
                    if (S < 8) {
                        if (CGame.e == 0 || CGame.e == 18 || CGame.e == 19 || CGame.e == 13 || CGame.e == 12 || CGame.e == 6 || CGame.e == 21) {
                            i5 = (100 * S) / 8;
                        } else if (S > 4 && S < 8) {
                            i5 = (100 * (S - 4)) / 4;
                        }
                    } else if (T >= 0) {
                        i5 = T >= 4 ? (100 * (T - 4)) / 4 : 0;
                    }
                    boolean z2 = true;
                    int iM30a20 = m30a(16777215, 8421504, i5);
                    if (S < 8) {
                        if (CGame.e == 0 || CGame.e == 18 || CGame.e == 19 || CGame.e == 13 || CGame.e == 12 || CGame.e == 6 || CGame.e == 21) {
                            iM30a17 = m30a(16777215, f358aV[at % f358aV.length], i5);
                            iM30a18 = m30a(16777215, f358aV[at % f358aV.length], i5);
                            iM30a20 = m30a(16777215, 8421504, i5);
                            iM30a19 = m30a(16777215, 3881787, i5);
                        } else if (S <= 4) {
                            iM30a17 = 8421504;
                            iM30a18 = 16777215;
                            iM30a19 = 8421504;
                            z2 = false;
                        } else {
                            iM30a17 = m30a(8421504, 16777215, i5);
                            iM30a18 = m30a(16777215, f358aV[at % f358aV.length], i5);
                            iM30a20 = m30a(16777215, 8421504, i5);
                            iM30a19 = m30a(8421504, 3881787, i5);
                        }
                    } else if (T < 0) {
                        iM30a17 = m30a(16777215, f358aV[at % f358aV.length], i5);
                        iM30a18 = iM30a17;
                        iM30a19 = m30a(16777215, 3881787, i5);
                    } else if (T >= 4) {
                        iM30a17 = at % 2 == 0 ? 8421504 : 16777215;
                        iM30a18 = at % 2 == 1 ? 8421504 : 16777215;
                        iM30a19 = at % 2 == 0 ? 8421504 : 16777215;
                    } else {
                        iM30a17 = 8421504;
                        iM30a18 = 16777215;
                        iM30a19 = 8421504;
                        z2 = false;
                    }
                    int length = f75d.length;
                    int i6 = iArr[bz];
                    if (cR < 140) {
                        f372c.setColor(-1);
                        f372c.fillRect(0, (135 * cR) / 220, cQ, 10);
                    }
                    int i7 = R;
                    int i8 = bz == Q - 1 ? 4 : bz - R;
                    if (iM30a18 != iM30a17) {
                        f372c.setColor(iM30a17);
                        f372c.fillRect(1, ((((i4 + 134) + (15 * i8)) * cR) / 220) - 2, cQ - 2, ((11 * cR) / 220) + 4);
                        f372c.setColor(iM30a18);
                        f372c.fillRect(3, (((i4 + 134) + (15 * i8)) * cR) / 220, (cQ - 2) - 4, (11 * cR) / 220);
                    } else {
                        f372c.setColor(iM30a18);
                        f372c.fillRect(1, ((134 + (15 * i8)) * cR) / 220, cQ - 2, (11 * cR) / 220);
                    }
                    int i9 = 0;
                    int i10 = i7;
                    while (i10 < i7 + 3) {
                        if (bz == i10 || z2) {
                            f372c.setColor(bz == i10 ? iM30a19 : iM30a20);
                            a(f372c, f75d[i10], (20 * cQ) / 176, (((135 + (15 * i9)) + (bz == i10 ? i4 : 0)) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                        }
                        i9++;
                        i10++;
                    }
                    if (T < 0) {
                        f372c.setColor(m30a(iM30a18, 16777215, 40));
                        if (R > 0) {
                            c(f372c, (150 * cQ) / 176, (131 * cR) / 220, 16, (20 * cQ) / 176, (10 * cR) / 220);
                        }
                        if (R < (Q - 1) - 3) {
                            c(f372c, (150 * cQ) / 176, (177 * cR) / 220, 32, (20 * cQ) / 176, (10 * cR) / 220);
                        }
                    }
                    if (bz == Q - 1 || z2) {
                        f372c.setColor(bz == Q - 1 ? iM30a19 : iM30a20);
                        a(f372c, f68b[7], (20 * cQ) / 176, ((195 + (bz == Q - 1 ? i4 : 0)) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                    }
                    m(f372c);
                    i(f372c);
                }
                break;
            case 4:
                int i11 = 0;
                if (T >= 0 && T < 4 && U != 2) {
                    i11 = ((3 - (93 + (15 * bz))) * (100 - ((100 * T) / 4))) / 100;
                } else if (S < 4 && CGame.e != 2) {
                    i11 = 3 + (((3 - (93 + (15 * bz))) * (100 - ((100 * S) / 4))) / 100);
                }
                int i12 = 100;
                int i13 = 16777215;
                if (S < 8) {
                    if (CGame.e == 2) {
                        i12 = (100 * S) / 8;
                    } else if (S > 4 && S < 8) {
                        i12 = (100 * (S - 4)) / 4;
                    }
                } else if (T >= 0) {
                    if (U == 2) {
                        i12 = (100 * T) / 8;
                    } else if (U == 17) {
                        i11 = 0;
                        i12 = T >= 4 ? 100 : (100 * T) / 4;
                        i13 = 0;
                    } else {
                        i12 = T >= 4 ? (100 * (T - 4)) / 4 : 0;
                    }
                }
                int iM30a21 = 3881787;
                int iM30a22 = 8224125;
                int iM30a23 = 16777215;
                boolean z3 = true;
                int iM30a24 = m30a(i13, 8421504, i12);
                int iM30a25 = m30a(i13, 0, i12);
                if (S < 8) {
                    if (CGame.e == 2) {
                        iM30a14 = m30a(16777215, f358aV[at % f358aV.length], i12);
                        iM30a15 = m30a(16777215, f358aV[at % f358aV.length], i12);
                        iM30a24 = m30a(16777215, 8421504, i12);
                        iM30a16 = m30a(16777215, 3881787, i12);
                        iM30a25 = m30a(16777215, 0, i12);
                        iM30a21 = m30a(8421504, 3881787, i12);
                        iM30a22 = m30a(16777215, 8421504, i12);
                        iM30a23 = m30a(8421504, 16777215, i12);
                    } else if (S <= 4) {
                        iM30a14 = 8421504;
                        iM30a15 = 16777215;
                        iM30a16 = 8421504;
                        z3 = false;
                        iM30a21 = 16777215;
                        iM30a22 = 16777215;
                        iM30a23 = 16777215;
                    } else {
                        iM30a14 = m30a(8421504, 16777215, i12);
                        iM30a15 = m30a(16777215, f358aV[at % f358aV.length], i12);
                        iM30a24 = m30a(16777215, 8421504, i12);
                        iM30a25 = m30a(16777215, 0, i12);
                        iM30a16 = m30a(8421504, 3881787, i12);
                        iM30a21 = m30a(16777215, 3881787, i12);
                        iM30a22 = m30a(16777215, 8224125, i12);
                        iM30a23 = 16777215;
                    }
                } else if (T < 0) {
                    iM30a14 = m30a(16777215, f358aV[at % f358aV.length], i12);
                    iM30a15 = iM30a14;
                    iM30a16 = m30a(16777215, 3881787, i12);
                } else if (U == 2) {
                    iM30a14 = m30a(16777215, f358aV[at % f358aV.length], i12);
                    iM30a15 = iM30a14;
                    iM30a16 = m30a(16777215, 3881787, i12);
                    iM30a21 = m30a(8421504, 3881787, i12);
                    iM30a22 = m30a(16777215, 8421504, i12);
                    iM30a23 = m30a(8421504, 16777215, i12);
                } else if (U == 17) {
                    iM30a14 = m30a(i13, at % 2 == 0 ? 8421504 : 16777215, i12);
                    iM30a15 = m30a(i13, at % 2 == 1 ? 8421504 : 16777215, i12);
                    iM30a16 = m30a(i13, 3881787, i12);
                    iM30a21 = m30a(i13, 3881787, i12);
                    iM30a22 = m30a(i13, 8421504, i12);
                    iM30a23 = m30a(i13, 16777215, i12);
                } else if (T >= 4) {
                    iM30a14 = at % 2 == 0 ? 8421504 : 16777215;
                    iM30a15 = at % 2 == 1 ? 8421504 : 16777215;
                    iM30a16 = at % 2 == 0 ? 8421504 : 16777215;
                    iM30a21 = m30a(16777215, 3881787, i12);
                    iM30a22 = m30a(16777215, 8421504, i12);
                    iM30a23 = 16777215;
                } else {
                    iM30a14 = 8421504;
                    iM30a15 = 16777215;
                    iM30a16 = 8421504;
                    z3 = false;
                    iM30a21 = 16777215;
                    iM30a22 = 16777215;
                    iM30a23 = 16777215;
                }
                if (T < 0 || U != 17) {
                    f372c.setColor(16777215);
                } else {
                    f372c.setColor(m30a(i13, 16777215, i12));
                }
                f372c.fillRect(0, 0, cQ, cR);
                f372c.setColor(iM30a21);
                f372c.fillRect(1, 1, (cQ - 6) + 4, ((11 * cR) / 220) + 4);
                f372c.setColor(iM30a22);
                f372c.fillRect(3, 3, cQ - 6, (11 * cR) / 220);
                f372c.setColor(iM30a23);
                a(f372c, f68b[6], (20 * cQ) / 176, (4 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                f372c.setColor(m30a(i13, f358aV[at % f358aV.length], i12));
                int i14 = bz == (f56g > 0 ? 3 + 1 : 3) - 1 ? 188 : 93 + (15 * bz);
                if (iM30a15 != iM30a14) {
                    f372c.setColor(iM30a14);
                    f372c.fillRect(1, (((i11 + i14) * cR) / 220) - 2, cQ - 2, ((11 * cR) / 220) + 4);
                    f372c.setColor(iM30a15);
                    f372c.fillRect(3, ((i11 + i14) * cR) / 220, (cQ - 2) - 4, (11 * cR) / 220);
                } else {
                    f372c.setColor(iM30a15);
                    f372c.fillRect(1, (i14 * cR) / 220, cQ - 2, (11 * cR) / 220);
                }
                if (f56g > 0) {
                    if (bz == 0 || z3) {
                        f372c.setColor(bz == 0 ? iM30a16 : iM30a24);
                        a(f372c, f68b[4], (20 * cQ) / 176, (94 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                    }
                    if (bz == 1 || z3) {
                        f372c.setColor(bz == 1 ? iM30a16 : iM30a24);
                        a(f372c, f68b[3], (20 * cQ) / 176, ((109 + (bz == 1 ? i11 : 0)) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                    }
                    i3 = 2;
                } else {
                    if (bz == 0 || z3) {
                        f372c.setColor(bz == 0 ? iM30a16 : iM30a24);
                        a(f372c, f68b[11], (20 * cQ) / 176, (94 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                    }
                    i3 = 1;
                }
                if (bz == i3 || z3) {
                    f372c.setColor(bz == i3 ? iM30a16 : iM30a24);
                    a(f372c, f68b[13], (20 * cQ) / 176, (((94 + (15 * i3)) + (bz == i3 ? i11 : 0)) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                }
                int i15 = i3 + 1;
                if (bz == i15 || z3) {
                    f372c.setColor(bz == i15 ? iM30a16 : iM30a24);
                    a(f372c, f68b[2], (20 * cQ) / 176, (189 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                }
                if (z3) {
                    f372c.setColor(iM30a25);
                    c(f372c, (6 * cQ) / 176, (201 * cR) / 220, 32, (11 * cQ) / 176, (6 * cR) / 220);
                }
                if (T < 0 || U != 17) {
                    m(f372c);
                    i(f372c);
                } else {
                    b(f372c, m30a(i13, 3947580, i12), m30a(i13, 12566463, i12));
                }
                break;
            case 5:
                int i16 = 100;
                int i17 = 16777215;
                if (S < 8) {
                    i16 = (100 * S) / 8;
                } else if (T >= 0) {
                    if (U == 4) {
                        i16 = (100 * T) / 8;
                    } else {
                        i17 = 0;
                        i16 = (100 * T) / 8;
                    }
                }
                int iM30a26 = 3881787;
                int iM30a27 = 8224125;
                int iM30a28 = 16777215;
                int iM30a29 = m30a(i17, 8421504, i16);
                int iM30a30 = m30a(i17, 0, i16);
                int iM30a31 = 8224125;
                int iM30a32 = 16777215;
                int iM30a33 = 12566463;
                int iM30a34 = 0;
                int iM30a35 = 14869218;
                int iM30a36 = 12566463;
                if (S < 8) {
                    m30a(i17, f358aV[at % f358aV.length], i16);
                    iM30a5 = m30a(i17, f358aV[at % f358aV.length], i16);
                    iM30a29 = m30a(i17, 8421504, i16);
                    iM30a6 = m30a(i17, 3881787, i16);
                    iM30a30 = m30a(i17, 0, i16);
                    iM30a26 = m30a(8421504, 3881787, i16);
                    iM30a27 = m30a(i17, 8421504, i16);
                    iM30a28 = m30a(8421504, 16777215, i16);
                    iM30a31 = m30a(i17, 8224125, i16);
                    iM30a32 = m30a(i17, 16777215, i16);
                    iM30a33 = m30a(i17, 12566463, i16);
                    iM30a34 = m30a(i17, 0, i16);
                    iM30a35 = m30a(i17, 14869218, i16);
                    iM30a36 = m30a(i17, 12566463, i16);
                } else if (T >= 0) {
                    if (U == 17) {
                        iM30a26 = m30a(i17, 3881787, i16);
                        iM30a28 = m30a(i17, 16777215, i16);
                    } else {
                        iM30a26 = m30a(8421504, 3881787, i16);
                        iM30a28 = m30a(8421504, 16777215, i16);
                    }
                    iM30a5 = m30a(i17, f358aV[at % f358aV.length], i16);
                    iM30a6 = m30a(i17, 3881787, i16);
                    iM30a27 = m30a(i17, 8421504, i16);
                    iM30a31 = m30a(i17, 8224125, i16);
                    iM30a32 = m30a(i17, 16777215, i16);
                    iM30a33 = m30a(i17, 12566463, i16);
                    iM30a34 = m30a(i17, 0, i16);
                    iM30a35 = m30a(i17, 14869218, i16);
                    iM30a36 = m30a(i17, 12566463, i16);
                } else {
                    iM30a5 = m30a(i17, f358aV[at % f358aV.length], i16);
                    iM30a6 = m30a(i17, 3881787, i16);
                }
                f372c.setColor(m30a(i17, 16777215, i16));
                f372c.fillRect(0, 0, cQ, cR);
                f372c.setColor(iM30a26);
                f372c.fillRect(1, 1, (cQ - 6) + 4, ((11 * cR) / 220) + 4);
                f372c.setColor(iM30a27);
                f372c.fillRect(3, 3, cQ - 6, (11 * cR) / 220);
                f372c.setColor(iM30a28);
                a(f372c, f68b[3], (20 * cQ) / 176, (4 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                f372c.setColor(f358aV[at % f358aV.length]);
                f372c.setClip(0, (27 * cR) / 220, cQ, (88 * cR) / 220);
                for (int i18 = 0; i18 < f422g.length; i18++) {
                    int i19 = 33 + ((i18 % 5) * 23);
                    int i20 = (-X) + 31 + ((i18 / 5) * 21);
                    f372c.setColor(iM30a33);
                    f372c.fillRect(((i19 * cQ) / 176) + 1, ((i20 * cR) / 220) + 1, (17 * cQ) / 176, (15 * cR) / 220);
                    boolean z4 = false;
                    if (i18 >= f422g.length - 3 && m32a() < m33b()) {
                        z4 = true;
                    }
                    if (i18 > f56g || z4) {
                        f372c.setColor(iM30a35);
                        f372c.fillRect(((i19 * cQ) / 176) + 1 + 1, ((i20 * cR) / 220) + 1 + 1, ((17 * cQ) / 176) - 2, ((15 * cR) / 220) - 2);
                        graphics.setColor(iM30a36);
                    } else {
                        if (i18 == bz) {
                            f372c.setColor(iM30a5);
                            f372c.fillRect((i19 * cQ) / 176, (i20 * cR) / 220, (17 * cQ) / 176, (15 * cR) / 220);
                        } else {
                            f372c.setColor(iM30a31);
                            f372c.fillRect((i19 * cQ) / 176, (i20 * cR) / 220, (17 * cQ) / 176, (15 * cR) / 220);
                            if (f54b[i18] <= 0 || T >= 0) {
                                f372c.setColor(iM30a32);
                            } else {
                                f372c.setColor(m30a(i17, f55c[i18], (100 * f54b[i18]) / 15));
                            }
                            f372c.fillRect(((i19 * cQ) / 176) + 1, ((i20 * cR) / 220) + 1, ((17 * cQ) / 176) - 2, ((15 * cR) / 220) - 2);
                        }
                        graphics.setColor(iM30a34);
                    }
                    a(f372c, new StringBuffer().append("").append(i18 + 1).toString(), (((i19 + 8) * cQ) / 176) + 1, ((((i20 + 7) - 1) * cR) / 220) + 1, (2457 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 3);
                }
                f372c.setClip(0, 0, cQ, cR);
                if (bz == (f422g.length + 1) - 1) {
                    f372c.setColor(iM30a5);
                    f372c.fillRect(1, (188 * cR) / 220, cQ - 2, (11 * cR) / 220);
                }
                if (bz != f422g.length && V >= 0) {
                    int i21 = (100 * V) / 7;
                    int i22 = (100 * V) / 5;
                    if (i22 > 100) {
                        i22 = 100;
                    }
                    if (T >= 0) {
                        i21 = i16;
                    }
                    int iM30a37 = m30a(i17, 12566463, i21);
                    int iM30a38 = m30a(i17, 14869218, i21);
                    int iM30a39 = m30a(i17, 16777215, i21);
                    f372c.setColor(iM30a37);
                    f372c.fillRect((1 * cQ) / 176, (123 * cR) / 220, (174 * cQ) / 176, (32 * cR) / 220);
                    f372c.setColor(iM30a38);
                    f372c.fillRect((1 * cQ) / 176, (155 * cR) / 220, (174 * cQ) / 176, (30 * cR) / 220);
                    f372c.setColor(iM30a39);
                    if (((8 + a(f419f[bz], (4096 * cQ) / 176, (1 * cR) / 220)) * cQ) / 176 >= (122 * cQ) / 176) {
                        int iIndexOf = 0;
                        String string = new StringBuffer().append(f419f[bz]).append(" ").toString();
                        do {
                            i2 = iIndexOf;
                            iIndexOf = string.indexOf(" ", iIndexOf + 1);
                        } while (((8 + a(string.substring(0, iIndexOf), (4096 * cQ) / 176, (1 * cQ) / 176)) * cQ) / 176 < (122 * cQ) / 176);
                        a(f372c, f419f[bz].substring(0, i2), (8 * cQ) / 176, (134 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 68);
                        a(f372c, f419f[bz].substring(i2 + 1, f419f[bz].length()), (8 * cQ) / 176, ((((((f392i + 5) * 4096) >> 12) + 123) + 11) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 68);
                    } else {
                        a(f372c, f419f[bz], (8 * cQ) / 176, (134 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 68);
                    }
                    f372c.setColor(0);
                    int i23 = ((i22 * 172) / 100) - 50;
                    d(f372c, (i23 * cQ) / 176, (123 * cR) / 220, i21, i17, bz);
                    for (int i24 = 0; i24 < f421Z[bz]; i24++) {
                        int i25 = 9 - (i24 % 10);
                        int i26 = i24 / 10;
                        if (i23 >= 12 + (i25 * 10) + 6) {
                            if (f64e[bz] > i24) {
                                f372c.setColor(m30a(i17, f358aV[(at - i24) % f358aV.length], i21));
                            } else {
                                f372c.setColor(m30a(i17, 8224125, i21));
                            }
                            f372c.fillRect(((12 + (i25 * 10)) * cQ) / 176, ((161 + (i26 * 11)) * cR) / 220, (6 * cQ) / 176, (6 * cR) / 220);
                        }
                    }
                }
                if (bz == f422g.length || 1 != 0) {
                    f372c.setColor(bz == f422g.length ? iM30a6 : iM30a29);
                    a(f372c, f68b[2], (20 * cQ) / 176, (189 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                }
                f372c.setColor(iM30a6);
                c(f372c, cQ - ((15 * cQ) / 176), (27 * cR) / 220, 16, (10 * cQ) / 176, (10 * cR) / 220);
                c(f372c, cQ - ((15 * cQ) / 176), (115 * cR) / 220, 32, (10 * cQ) / 176, (10 * cR) / 220);
                if (1 != 0) {
                    f372c.setColor(iM30a30);
                    c(f372c, (6 * cQ) / 176, (201 * cR) / 220, 32, (11 * cQ) / 176, (6 * cR) / 220);
                }
                if (T < 0 || U != 17) {
                    m(f372c);
                    i(f372c);
                } else {
                    b(f372c, m30a(i17, 3947580, i16), m30a(i17, 12566463, i16));
                }
                break;
            case 6:
                k(f372c);
                break;
            case 7:
                int i27 = 100;
                if (S < 8) {
                    i27 = (100 * S) / 8;
                } else if (T >= 0) {
                    i27 = (100 * T) / 8;
                }
                int iM30a40 = 3881787;
                int iM30a41 = 8224125;
                int iM30a42 = 16777215;
                int iM30a43 = m30a(16777215, 8421504, i27);
                int iM30a44 = m30a(16777215, 0, i27);
                if (S < 8) {
                    m30a(16777215, f358aV[at % f358aV.length], i27);
                    m30a(16777215, f358aV[at % f358aV.length], i27);
                    iM30a43 = m30a(16777215, 8421504, i27);
                    iM30a = m30a(16777215, 3881787, i27);
                    iM30a44 = m30a(16777215, 0, i27);
                    iM30a40 = m30a(8421504, 3881787, i27);
                    iM30a41 = m30a(16777215, 8421504, i27);
                    iM30a42 = m30a(8421504, 16777215, i27);
                    m30a(16777215, 13290186, i27);
                } else if (T >= 0) {
                    m30a(16777215, f358aV[at % f358aV.length], i27);
                    iM30a = m30a(16777215, 3881787, i27);
                    iM30a40 = m30a(8421504, 3881787, i27);
                    iM30a41 = m30a(16777215, 8421504, i27);
                    iM30a42 = m30a(8421504, 16777215, i27);
                    m30a(16777215, 13290186, i27);
                } else {
                    m30a(16777215, f358aV[at % f358aV.length], i27);
                    iM30a = m30a(16777215, 3881787, i27);
                }
                f372c.setColor(16777215);
                f372c.fillRect(0, 0, cQ, cR);
                f372c.setColor(iM30a40);
                f372c.fillRect(1, 1, (cQ - 6) + 4, ((11 * cR) / 220) + 4);
                f372c.setColor(iM30a41);
                f372c.fillRect(3, 3, cQ - 6, (11 * cR) / 220);
                f372c.setColor(iM30a42);
                a(f372c, f68b[5], (20 * cQ) / 176, (4 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                f372c.setColor(iM30a43);
                Graphics graphics2 = f372c;
                int i28 = (28 * cR) / 220;
                int i29 = cQ;
                int i30 = ((187 * cR) / 220) - ((28 * cR) / 220);
                String[] strArr = new String[13];
                strArr[0] = "Code / Prod.";
                strArr[1] = "David Papazian";
                strArr[2] = "Graphics";
                strArr[3] = "Game design";
                strArr[4] = "Matthieu Malot";
                strArr[5] = "Sound design";
                strArr[6] = "Nino Mojo";
                strArr[7] = "Simon Perin";
                strArr[8] = "Publisher";
                strArr[9] = "Connect2Media";
                strArr[10] = new StringBuffer().append("version:").append(f390c).append(f50c ? " demo" : "").toString();
                strArr[11] = "Contact";
                strArr[12] = "edge@mobigame.net";
                a(graphics2, 0, i28, i29, i30, strArr, new int[]{iM30a43, iM30a, iM30a43, iM30a43, iM30a, iM30a43, iM30a, iM30a, iM30a43, iM30a, iM30a43, iM30a43, iM30a}, (12 * cR) / 220, System.currentTimeMillis() - f47a);
                f372c.setColor(iM30a);
                a(f372c, f68b[2], (20 * cQ) / 176, (189 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                f372c.setColor(iM30a44);
                c(f372c, (6 * cQ) / 176, (201 * cR) / 220, 32, (11 * cQ) / 176, (6 * cR) / 220);
                m(f372c);
                i(f372c);
                break;
            case 8:
                int i31 = 0;
                if (U != 23 && T >= 0 && T < 4 && U != 2) {
                    i31 = ((3 - (94 + (15 * bz))) * (100 - ((100 * T) / 4))) / 100;
                } else if (S < 4 && CGame.e != 2 && CGame.e != 23) {
                    i31 = 3 + (((3 - (93 + (15 * bz))) * (100 - ((100 * S) / 4))) / 100);
                }
                int i32 = 100;
                if (S < 8) {
                    if (CGame.e == 2 || CGame.e == 23) {
                        i32 = (100 * S) / 8;
                    } else if (S > 4 && S < 8) {
                        i32 = (100 * (S - 4)) / 4;
                    }
                } else if (T >= 0) {
                    i32 = U == 2 ? (100 * T) / 8 : T >= 4 ? (100 * (T - 4)) / 4 : 0;
                }
                int iM30a45 = 3881787;
                int iM30a46 = 8224125;
                int iM30a47 = 16777215;
                boolean z5 = true;
                int iM30a48 = m30a(16777215, 8421504, i32);
                int iM30a49 = m30a(16777215, 0, i32);
                if (S < 8) {
                    if (CGame.e == 2) {
                        iM30a11 = m30a(16777215, f358aV[at % f358aV.length], i32);
                        iM30a12 = m30a(16777215, f358aV[at % f358aV.length], i32);
                        iM30a48 = m30a(16777215, 8421504, i32);
                        iM30a13 = m30a(16777215, 3881787, i32);
                        iM30a49 = m30a(16777215, 0, i32);
                        iM30a45 = m30a(8421504, 3881787, i32);
                        iM30a46 = m30a(16777215, 8421504, i32);
                        iM30a47 = m30a(8421504, 16777215, i32);
                        m30a(16777215, 13290186, i32);
                    } else if (CGame.e == 23) {
                        iM30a11 = m30a(16777215, f358aV[at % f358aV.length], i32);
                        iM30a12 = m30a(16777215, f358aV[at % f358aV.length], i32);
                        iM30a48 = m30a(16777215, 8421504, i32);
                        iM30a13 = m30a(16777215, 3881787, i32);
                        iM30a49 = m30a(16777215, 0, i32);
                        iM30a45 = m30a(16777215, 3881787, i32);
                        iM30a46 = m30a(16777215, 8421504, i32);
                        iM30a47 = m30a(16777215, 16777215, i32);
                        m30a(16777215, 13290186, i32);
                    } else if (S <= 4) {
                        iM30a11 = 8421504;
                        iM30a12 = 16777215;
                        iM30a13 = 8421504;
                        z5 = false;
                        iM30a45 = 16777215;
                        iM30a46 = 16777215;
                        iM30a47 = 16777215;
                    } else {
                        iM30a11 = m30a(8421504, 16777215, i32);
                        iM30a12 = m30a(16777215, f358aV[at % f358aV.length], i32);
                        iM30a48 = m30a(16777215, 8421504, i32);
                        iM30a49 = m30a(16777215, 0, i32);
                        iM30a13 = m30a(8421504, 3881787, i32);
                        iM30a45 = m30a(16777215, 3881787, i32);
                        iM30a46 = m30a(16777215, 8224125, i32);
                        iM30a47 = 16777215;
                        m30a(16777215, 13290186, i32);
                    }
                } else if (T < 0) {
                    iM30a11 = m30a(16777215, f358aV[at % f358aV.length], i32);
                    iM30a12 = iM30a11;
                    iM30a13 = m30a(16777215, 3881787, i32);
                } else if (U == 2) {
                    iM30a11 = m30a(16777215, f358aV[at % f358aV.length], i32);
                    iM30a12 = iM30a11;
                    iM30a13 = m30a(16777215, 3881787, i32);
                    iM30a45 = m30a(8421504, 3881787, i32);
                    iM30a46 = m30a(16777215, 8421504, i32);
                    iM30a47 = m30a(8421504, 16777215, i32);
                } else if (T >= 4) {
                    iM30a11 = at % 2 == 0 ? 8421504 : 16777215;
                    iM30a12 = at % 2 == 1 ? 8421504 : 16777215;
                    iM30a13 = at % 2 == 0 ? 8421504 : 16777215;
                    iM30a45 = m30a(16777215, 3881787, i32);
                    iM30a46 = m30a(16777215, 8421504, i32);
                    iM30a47 = 16777215;
                } else if (U == 23) {
                    iM30a11 = m30a(16777215, f358aV[at % f358aV.length], i32);
                    iM30a12 = iM30a11;
                    iM30a13 = m30a(16777215, 3881787, i32);
                    iM30a45 = m30a(16777215, 3881787, i32);
                    iM30a46 = m30a(16777215, 8421504, i32);
                    iM30a47 = m30a(16777215, 16777215, i32);
                } else {
                    iM30a11 = 8421504;
                    iM30a12 = 16777215;
                    iM30a13 = 8421504;
                    z5 = false;
                    iM30a45 = 16777215;
                    iM30a46 = 16777215;
                    iM30a47 = 16777215;
                }
                f372c.setColor(16777215);
                f372c.fillRect(0, 0, cQ, cR);
                f372c.setColor(iM30a45);
                f372c.fillRect(1, 1, (cQ - 6) + 4, ((11 * cR) / 220) + 4);
                f372c.setColor(iM30a46);
                f372c.fillRect(3, 3, cQ - 6, (11 * cR) / 220);
                f372c.setColor(iM30a47);
                a(f372c, f68b[12], (20 * cQ) / 176, (4 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                f372c.setColor(f358aV[at % f358aV.length]);
                int i33 = 6;
                int i34 = 0;
                int i35 = 1;
                int i36 = 2;
                int i37 = 3;
                int i38 = 4;
                int i39 = 5;
                if (EdgeConfig.J) {
                    i33 = 6 - 1;
                    i34 = -1;
                    i35 = 1 - 1;
                    i36 = 2 - 1;
                    i37 = 3 - 1;
                    i38 = 4 - 1;
                    i39 = 5 - 1;
                }
                if (EdgeConfig.y) {
                    i33--;
                    i36 = -1;
                    i37--;
                    int i40 = i38 - 1;
                    i39--;
                }
                int i41 = i39 - 1;
                int i42 = bz == (i33 + (-1)) - 1 ? 188 : 93 + (15 * bz);
                if (iM30a12 != iM30a11) {
                    f372c.setColor(iM30a11);
                    f372c.fillRect(1, (-2) + (((i31 + i42) * cR) / 220), cQ - 2, ((11 * cR) / 220) + 4);
                    f372c.setColor(iM30a12);
                    f372c.fillRect(3, ((i31 + i42) * cR) / 220, (cQ - 2) - 4, (11 * cR) / 220);
                } else {
                    f372c.setColor(iM30a12);
                    f372c.fillRect(1, (i42 * cR) / 220, cQ - 2, (11 * cR) / 220);
                }
                if (S >= 8 && T == -1 && (bz == i35 || bz == i36 || bz == i37 || bz == i34)) {
                    a(f372c, ((105 - ((at / 2) % 3)) * cQ) / 176, ((((93 + (15 * bz)) + 5) * cR) / 220) - 10, 4);
                    a(f372c, ((152 + ((at / 2) % 3)) * cQ) / 176, ((((93 + (15 * bz)) + 5) * cR) / 220) - 10, 8);
                }
                if (!EdgeConfig.J && (bz == i34 || z5)) {
                    f372c.setColor(bz == i34 ? iM30a13 : iM30a48);
                    a(f372c, f68b[53], (20 * cQ) / 176, ((94 + (15 * i34)) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                    a(f372c, f405j == 1 ? f68b[16] : f68b[17], (125 * cQ) / 176, ((94 + (15 * i34)) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                }
                if (bz == i35 || z5) {
                    f372c.setColor(bz == i35 ? iM30a13 : iM30a48);
                    a(f372c, f68b[10], (20 * cQ) / 176, ((94 + (15 * i35)) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                    a(f372c, f57a == 1 ? f68b[16] : f68b[17], (125 * cQ) / 176, ((94 + (15 * i35)) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                }
                if (!EdgeConfig.y && (bz == i36 || z5)) {
                    f372c.setColor(bz == i36 ? iM30a13 : iM30a48);
                    a(f372c, f68b[15], (20 * cQ) / 176, ((94 + (15 * i36)) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cQ) / 176, 20);
                    a(f372c, f59c == 1 ? f68b[16] : f68b[17], (125 * cQ) / 176, ((94 + (15 * i36)) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                }
                if (bz == i37 || z5) {
                    f372c.setColor(bz == i37 ? iM30a13 : iM30a48);
                    a(f372c, f68b[9], (20 * cQ) / 176, ((94 + (15 * i37)) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                    a(f372c, f68b[0], (125 * cQ) / 176, ((94 + (15 * i37)) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                }
                if (bz == i41 || z5) {
                    f372c.setColor(bz == i41 ? iM30a13 : iM30a48);
                    a(f372c, f68b[2], (20 * cQ) / 176, (189 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                }
                if (z5) {
                    f372c.setColor(iM30a49);
                    c(f372c, (6 * cQ) / 176, (201 * cR) / 220, 32, (11 * cQ) / 176, (6 * cR) / 220);
                }
                m(f372c);
                i(f372c);
                break;
            case 9:
                j(f372c);
                break;
            case 10:
                int i43 = 100;
                if (S < 8) {
                    i43 = (100 * S) / 8;
                } else if (T >= 0) {
                    i43 = (100 * T) / 8;
                }
                int iM30a50 = 3881787;
                int iM30a51 = 8224125;
                int iM30a52 = 16777215;
                m30a(16777215, 8421504, i43);
                int iM30a53 = m30a(16777215, 0, i43);
                if (S < 8) {
                    iM30a2 = m30a(16777215, 3881787, i43);
                    iM30a3 = m30a(16777215, 8224125, i43);
                    m30a(16777215, 8421504, i43);
                    iM30a4 = m30a(16777215, 3881787, i43);
                    iM30a53 = m30a(16777215, 0, i43);
                    iM30a50 = m30a(8421504, 3881787, i43);
                    iM30a51 = m30a(16777215, 8421504, i43);
                    iM30a52 = m30a(8421504, 16777215, i43);
                    m30a(16777215, 13290186, i43);
                } else if (T >= 0) {
                    iM30a2 = m30a(16777215, 3881787, i43);
                    iM30a3 = m30a(16777215, 8224125, i43);
                    iM30a4 = m30a(16777215, 3881787, i43);
                    iM30a50 = m30a(8421504, 3881787, i43);
                    iM30a51 = m30a(16777215, 8421504, i43);
                    iM30a52 = m30a(8421504, 16777215, i43);
                    m30a(16777215, 13290186, i43);
                } else {
                    iM30a2 = m30a(16777215, 3881787, i43);
                    iM30a3 = m30a(16777215, 8224125, i43);
                    iM30a4 = m30a(16777215, 3881787, i43);
                }
                f372c.setColor(16777215);
                f372c.fillRect(0, 0, cQ, cR);
                f372c.setColor(iM30a50);
                f372c.fillRect(1, 1, (cQ - 6) + 4, ((11 * cR) / 220) + 4);
                f372c.setColor(iM30a51);
                f372c.fillRect(3, 3, cQ - 6, (11 * cR) / 220);
                f372c.setColor(iM30a52);
                a(f372c, f68b[8], (20 * cQ) / 176, (4 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                f372c.setColor(iM30a4);
                if (bz == 0) {
                    char c2 = 0;
                    int i44 = 0;
                    int i45 = w % 240;
                    int i46 = 0;
                    f372c.setColor(iM30a2);
                    f372c.fillRect((1 * cQ) / 176, (16 * cR) / 220, (174 * cQ) / 176, (38 * cR) / 220);
                    f372c.setColor(iM30a3);
                    f372c.fillRect((3 * cQ) / 176, (18 * cR) / 220, (170 * cQ) / 176, (34 * cR) / 220);
                    f372c.setColor(16777215);
                    boolean z6 = EdgeConfig.D;
                    boolean z7 = EdgeConfig.E;
                    boolean z8 = g;
                    boolean z9 = f405j == 1 && !EdgeConfig.J;
                    if (z9) {
                        z6 = false;
                        z7 = false;
                        z8 = false;
                    }
                    int i47 = z6 ? 1 + 1 : 1;
                    if (z7) {
                        i47++;
                    }
                    if (z8) {
                        i47++;
                    }
                    if (z9) {
                        i47++;
                    }
                    int[] iArr2 = new int[i47 * 2];
                    iArr2[0 * 2] = 65;
                    iArr2[(0 * 2) + 1] = (240 / i47) * (0 + 1);
                    int i48 = 0 + 1;
                    if (z6) {
                        iArr2[i48 * 2] = 66;
                        iArr2[(i48 * 2) + 1] = (240 / i47) * (i48 + 1);
                        i48++;
                    }
                    if (z7) {
                        iArr2[i48 * 2] = 67;
                        iArr2[(i48 * 2) + 1] = (240 / i47) * (i48 + 1);
                        i48++;
                    }
                    if (z8) {
                        iArr2[i48 * 2] = 68;
                        iArr2[(i48 * 2) + 1] = (240 / i47) * (i48 + 1);
                        i48++;
                    }
                    if (z9) {
                        iArr2[i48 * 2] = 69;
                        iArr2[(i48 * 2) + 1] = (240 / i47) * (i48 + 1);
                        i48++;
                    }
                    for (int i49 = 0; i49 < i47; i49++) {
                        if (i45 < iArr2[(i49 * 2) + 1]) {
                            i48 = i49;
                            break;
                        }
                    }
                    a(f372c, f68b[iArr2[i48 * 2]], (10 * cQ) / 176, (20 * cR) / 220, (3686 * cQ) / 176, (3686 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 20);
                    f372c.drawImage(f86f, (56 * cQ) / 176, (63 * cR) / 220, 20);
                    f372c.drawImage(f88h, (102 * cQ) / 176, (95 * cR) / 220, 20);
                    f372c.drawImage(f87g, (101 * cQ) / 176, (63 * cR) / 220, 20);
                    f372c.drawImage(f89i, (56 * cQ) / 176, (95 * cR) / 220, 20);
                    if (z6) {
                        f372c.drawImage(f94n, (70 * cQ) / 176, (106 * cR) / 220, 20);
                    }
                    if (i45 % 240 >= 0 && i45 % 240 < 30) {
                        c2 = 1;
                        i44 = i45 % 240 < 25 ? i45 % f292j[0][1] : 25;
                        i46 = 3;
                    } else if (i45 % 240 >= 30 && i45 % 240 < 60) {
                        c2 = 1;
                        i44 = i45 % 240 < 55 ? (55 - i45) % f292j[0][1] : 0;
                    } else if (i45 % 240 >= 60 && i45 % 240 < 90) {
                        c2 = 4;
                        i44 = i45 % 240 < 85 ? (i45 - 60) % f292j[0][4] : 25;
                        i46 = 6;
                    } else if (i45 % 240 >= 90 && i45 % 240 < 120) {
                        c2 = 4;
                        i44 = i45 % 240 < 115 ? (115 - i45) % f292j[0][4] : 0;
                    } else if (i45 % 240 >= 120 && i45 % 240 < 150) {
                        c2 = 2;
                        i44 = i45 % 240 < 145 ? (i45 - 120) % f292j[0][2] : 25;
                        i46 = 4;
                    } else if (i45 % 240 >= 150 && i45 % 240 < 180) {
                        c2 = 2;
                        i44 = i45 % 240 < 175 ? (175 - i45) % f292j[0][2] : 0;
                    } else if (i45 % 240 >= 180 && i45 % 240 < 210) {
                        c2 = 3;
                        i44 = i45 % 240 < 205 ? (i45 - 180) % f292j[0][3] : 25;
                        i46 = 1;
                    } else if (i45 % 240 >= 210 && i45 % 240 < 240) {
                        c2 = 3;
                        i44 = i45 % 240 < 235 ? (235 - i45) % f292j[0][3] : 0;
                    }
                    if (z6) {
                        if (i46 == 3) {
                            f372c.drawImage(f91k, ((70 * cQ) / 176) - (-7), ((106 * cR) / 220) - 0, 20);
                        } else if (i46 == 4) {
                            f372c.drawImage(f93m, ((70 * cQ) / 176) - (-7), ((106 * cR) / 220) - (-21), 20);
                        } else if (i46 == 1) {
                            f372c.drawImage(f90j, ((70 * cQ) / 176) - (-1), ((106 * cR) / 220) - (-5), 20);
                        } else if (i46 == 6) {
                            f372c.drawImage(f92l, ((70 * cQ) / 176) - (-20), ((106 * cR) / 220) - (-5), 20);
                        }
                    }
                    short s2 = f295d[0][c2][i44];
                    int i50 = ((70 + f293b[0][c2][i44]) * cQ) / 176;
                    int i51 = ((57 + f294c[0][c2][i44]) * cR) / 220;
                    int i52 = 720896 / cQ;
                    int i53 = 901120 / cR;
                    for (int i54 = 0; i54 < f264a[0][s2]; i54++) {
                        f344aL[0] = 22;
                        f354t = false;
                        aN = 3;
                        bg = 0;
                        i();
                        f372c.setColor(m30a(16777215, f270an[f265d[0][s2][i54]], i43));
                        for (int i55 = 0; i55 < f266a[0][s2][i54]; i55++) {
                            graphics.drawLine(((f267a[0][s2][i54][i55] << 12) / i52) + i50, ((f268b[0][s2][i54][i55] << 12) / i53) + i51, ((f269c[0][s2][i54][i55] << 12) / i52) + i50, ((f268b[0][s2][i54][i55] << 12) / i53) + i51);
                            graphics.drawLine(((f267a[0][s2][i54][i55] << 12) / i52) + i50, ((f268b[0][s2][i54][i55] << 12) / i53) + i51 + 1, ((f269c[0][s2][i54][i55] << 12) / i52) + i50, ((f268b[0][s2][i54][i55] << 12) / i53) + i51 + 1);
                            if (330 < cR) {
                                graphics.drawLine(((f267a[0][s2][i54][i55] << 12) / i52) + i50, ((f268b[0][s2][i54][i55] << 12) / i53) + i51 + 2, ((f269c[0][s2][i54][i55] << 12) / i52) + i50, ((f268b[0][s2][i54][i55] << 12) / i53) + i51 + 2);
                            }
                        }
                    }
                    if (z7) {
                        for (int i56 = 0; i56 < 9; i56++) {
                            if (i56 / 3 < 3) {
                                int i57 = (i56 % 3) * 32;
                                int i58 = (i56 / 3) * 19;
                                if (i56 == i46 - 1) {
                                    f372c.drawImage(f96p, ((41 + i57) * cQ) / 176, ((143 + i58) * cR) / 220, 20);
                                    f372c.setColor(m30a(16777215, 16777215, i43));
                                } else {
                                    f372c.drawImage(f95o, ((41 + i57) * cQ) / 176, ((143 + i58) * cR) / 220, 20);
                                    f372c.setColor(m30a(16777215, 3881787, i43));
                                }
                                a(f372c, new StringBuffer().append("").append(i56 + 1).toString(), (((41 + i57) * cQ) / 176) + (f95o.getWidth() / 2), ((((143 + i58) * cR) / 220) + (f95o.getHeight() / 2)) - 2, 3686, 3686, 0, 0, 3);
                            }
                        }
                    }
                    f372c.setColor(iM30a4);
                    a(f372c, ">1/4", (170 * cQ) / 176, (201 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 24);
                } else if (bz == 1) {
                    f372c.setColor(iM30a2);
                    f372c.fillRect((1 * cQ) / 176, (16 * cR) / 220, (174 * cQ) / 176, (57 * cR) / 220);
                    f372c.setColor(iM30a3);
                    f372c.fillRect((3 * cQ) / 176, (18 * cR) / 220, (170 * cQ) / 176, (53 * cR) / 220);
                    f372c.setColor(16777215);
                    a(f372c, f68b[39], (8 * cQ) / 176, (22 * cR) / 220, (3686 * cQ) / 176, (3686 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 20);
                    f372c.setColor(iM30a4);
                    a(f372c, new StringBuffer().append(f68b[26]).append(":").toString(), (8 * cQ) / 176, (87 * cR) / 220, (3686 * cQ) / 176, (3686 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 68);
                    f372c.setColor(12566207);
                    f372c.fillRect((1 * cQ) / 176, (99 * cR) / 220, (174 * cQ) / 176, (1 * cR) / 220);
                    f372c.setColor(14540253);
                    f372c.fillRect((1 * cQ) / 176, (100 * cR) / 220, (174 * cQ) / 176, (14 * cR) / 220);
                    f372c.setColor(iM30a4);
                    a(f372c, "d", (9 * cQ) / 176, (112 * cR) / 220, (6144 * cQ) / 176, (6144 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 68);
                    f372c.setColor(iM30a4);
                    a(f372c, "-", (31 * cQ) / 176, (110 * cR) / 220, (3686 * cQ) / 176, (3686 * cR) / 220, (3 * cQ) / 176, (0 * cR) / 220, 68);
                    f372c.setColor(iM30a4);
                    a(f372c, f68b[40], (47 * cQ) / 176, (111 * cR) / 220, (3686 * cQ) / 176, (3686 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 68);
                    int i59 = 0 + 15;
                    f372c.setColor(12764099);
                    f372c.fillRect((1 * cQ) / 176, ((99 + i59) * cR) / 220, (174 * cQ) / 176, (1 * cR) / 220);
                    f372c.setColor(15198183);
                    f372c.fillRect((1 * cQ) / 176, ((100 + i59) * cR) / 220, (174 * cQ) / 176, (14 * cR) / 220);
                    f372c.setColor(iM30a4);
                    a(f372c, "c", (9 * cQ) / 176, ((112 + i59) * cR) / 220, (6144 * cQ) / 176, (6144 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 68);
                    f372c.setColor(iM30a4);
                    a(f372c, "-", (31 * cQ) / 176, ((110 + i59) * cR) / 220, (3686 * cQ) / 176, (3686 * cR) / 220, (3 * cQ) / 176, (0 * cR) / 220, 68);
                    f372c.setColor(iM30a4);
                    a(f372c, f68b[41], (47 * cQ) / 176, ((111 + i59) * cR) / 220, (3686 * cQ) / 176, (3686 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 68);
                    int i60 = i59 + 15;
                    f372c.setColor(13092808);
                    f372c.fillRect((1 * cQ) / 176, ((99 + i60) * cR) / 220, (174 * cQ) / 176, (1 * cR) / 220);
                    f372c.setColor(15856113);
                    f372c.fillRect((1 * cQ) / 176, ((100 + i60) * cR) / 220, (174 * cQ) / 176, (14 * cR) / 220);
                    f372c.setColor(iM30a4);
                    a(f372c, "b", (9 * cQ) / 176, ((112 + i60) * cR) / 220, (6144 * cQ) / 176, (6144 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 68);
                    f372c.setColor(iM30a4);
                    a(f372c, "-", (31 * cQ) / 176, ((110 + i60) * cR) / 220, (3686 * cQ) / 176, (3686 * cR) / 220, (3 * cQ) / 176, (0 * cR) / 220, 68);
                    f372c.setColor(iM30a4);
                    a(f372c, f68b[42], (47 * cQ) / 176, ((111 + i60) * cR) / 220, (3686 * cQ) / 176, (3686 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 68);
                    int i61 = i60 + 15;
                    f372c.setColor(13487566);
                    f372c.fillRect((1 * cQ) / 176, ((99 + i61) * cR) / 220, (174 * cQ) / 176, (1 * cR) / 220);
                    f372c.setColor(16053492);
                    f372c.fillRect((1 * cQ) / 176, ((100 + i61) * cR) / 220, (174 * cQ) / 176, (14 * cR) / 220);
                    f372c.setColor(iM30a4);
                    a(f372c, "a", (9 * cQ) / 176, ((112 + i61) * cR) / 220, (6144 * cQ) / 176, (6144 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 68);
                    f372c.setColor(iM30a4);
                    a(f372c, "-", (31 * cQ) / 176, ((110 + i61) * cR) / 220, (3686 * cQ) / 176, (3686 * cR) / 220, (3 * cQ) / 176, (0 * cR) / 220, 68);
                    f372c.setColor(iM30a4);
                    a(f372c, f68b[43], (47 * cQ) / 176, ((111 + i61) * cR) / 220, (3686 * cQ) / 176, (3686 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 68);
                    int i62 = i61 + 15;
                    f372c.setColor(13882323);
                    f372c.fillRect((1 * cQ) / 176, ((99 + i62) * cR) / 220, (174 * cQ) / 176, (1 * cR) / 220);
                    f372c.setColor(16316664);
                    f372c.fillRect((1 * cQ) / 176, ((100 + i62) * cR) / 220, (174 * cQ) / 176, (14 * cR) / 220);
                    f372c.setColor(f358aV[at % f358aV.length]);
                    a(f372c, "s", (9 * cQ) / 176, ((112 + i62) * cR) / 220, (6144 * cQ) / 176, (6144 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 68);
                    f372c.setColor(iM30a4);
                    a(f372c, "-", (31 * cQ) / 176, ((110 + i62) * cR) / 220, (3686 * cQ) / 176, (3686 * cR) / 220, (3 * cQ) / 176, (0 * cR) / 220, 68);
                    f372c.setColor(iM30a4);
                    a(f372c, f68b[44], (47 * cQ) / 176, ((111 + i62) * cR) / 220, (3686 * cQ) / 176, (3686 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 68);
                    int i63 = i62 + 15;
                    f372c.setColor(14277081);
                    f372c.fillRect((1 * cQ) / 176, ((99 + i63) * cR) / 220, (174 * cQ) / 176, (1 * cR) / 220);
                    f372c.setColor(16777215);
                    f372c.fillRect((1 * cQ) / 176, ((100 + i63) * cR) / 220, (174 * cQ) / 176, (14 * cR) / 220);
                    f372c.setColor(f358aV[(at + 1) % f358aV.length]);
                    a(f372c, "s", (9 * cQ) / 176, ((112 + i63) * cR) / 220, (6144 * cQ) / 176, (6144 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 68);
                    a(f372c, "+", (((9 + a("s", 6144, 0)) + 1) * cQ) / 176, ((112 + i63) * cR) / 220, (3686 * cQ) / 176, (3686 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 68);
                    f372c.setColor(iM30a4);
                    a(f372c, f68b[45], (47 * cQ) / 176, ((111 + i63) * cR) / 220, (3686 * cQ) / 176, (3686 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 68);
                    f372c.setColor(14474461);
                    f372c.fillRect((1 * cQ) / 176, ((99 + (i63 + 15)) * cR) / 220, (174 * cQ) / 176, (1 * cR) / 220);
                    f372c.setColor(iM30a4);
                    a(f372c, ">2/4", (170 * cQ) / 176, (201 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 24);
                } else if (bz == 2) {
                    f372c.setColor(iM30a2);
                    f372c.fillRect((1 * cQ) / 176, (73 * cR) / 220, (174 * cQ) / 176, (77 * cR) / 220);
                    f372c.setColor(iM30a3);
                    f372c.fillRect((3 * cQ) / 176, (75 * cR) / 220, (170 * cQ) / 176, (73 * cR) / 220);
                    f372c.setColor(f358aV[at % f358aV.length]);
                    a(f372c, f68b[46], (7 * cQ) / 176, (24 * cR) / 220, (3686 * cQ) / 176, (3686 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 20);
                    f372c.setColor(16777215);
                    a(f372c, f68b[47], (8 * cQ) / 176, (94 * cR) / 220, (3686 * cQ) / 176, (3686 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 20);
                    f372c.setColor(iM30a4);
                    a(f372c, ">3/4", (170 * cQ) / 176, (201 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 24);
                } else if (bz == 3) {
                    f372c.setColor(iM30a4);
                    int i64 = al;
                    int i65 = ((cR - 24) - (cR - 201)) / ((f392i * 3686) >> 12);
                    for (int i66 = i64; i66 < f69c.length; i66++) {
                        a(f372c, f69c[i66], (7 * cQ) / 176, ((24 + ((i66 - i64) * ((f392i * 3686) >> 12))) * cR) / 220, (3686 * cQ) / 176, (3686 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 20);
                        if (i66 - i64 >= i65 - 1) {
                            f372c.setColor(iM30a4);
                            a(f372c, ">4/4", (170 * cQ) / 176, (201 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 24);
                        }
                    }
                    f372c.setColor(iM30a4);
                    a(f372c, ">4/4", (170 * cQ) / 176, (201 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 24);
                }
                f372c.setColor(iM30a4);
                a(f372c, f68b[2], (20 * cQ) / 176, (201 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                f372c.setColor(iM30a53);
                c(f372c, (6 * cQ) / 176, (201 * cR) / 220, 32, (11 * cQ) / 176, (6 * cR) / 220);
                m(f372c);
                i(f372c);
                break;
            case 11:
                l(f372c);
                break;
            case 12:
                if (!e) {
                    f372c.setColor(16777215);
                    f372c.fillRect(0, 0, cQ, cR);
                    int i67 = (14 * cR) / 220;
                    int[] iArr3 = new int[f69c.length];
                    for (int i68 = 0; i68 < iArr3.length; i68++) {
                        iArr3[i68] = f358aV[(at + i68) % f358aV.length];
                    }
                    a(f372c, 0, (28 * cR) / 220, cQ, ((187 * cR) / 220) - ((28 * cR) / 220), f69c, iArr3, (12 * cR) / 220, System.currentTimeMillis() - f47a);
                    if (!f50c) {
                        f372c.setColor(0);
                        a(f372c, f68b[33], (20 * cQ) / 176, (189 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                        f372c.setColor(0);
                        c(f372c, (6 * cQ) / 176, (201 * cR) / 220, 32, (11 * cQ) / 176, (6 * cR) / 220);
                    } else if (f42a) {
                        f372c.setColor(0);
                        a(f372c, f68b[38], (20 * cQ) / 176, (189 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                        a(f372c, f68b[37], cQ - ((20 * cQ) / 176), (189 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 24);
                        f372c.setColor(0);
                        c(f372c, (6 * cQ) / 176, (201 * cR) / 220, 32, (11 * cQ) / 176, (6 * cR) / 220);
                        c(f372c, (cQ - ((11 * cQ) / 176)) - ((6 * cQ) / 176), (201 * cR) / 220, 32, (11 * cQ) / 176, (6 * cR) / 220);
                    } else {
                        f372c.setColor(0);
                        a(f372c, "ok", cQ - ((20 * cQ) / 176), (189 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 24);
                        f372c.setColor(0);
                        c(f372c, (cQ - ((11 * cQ) / 176)) - ((6 * cQ) / 176), (201 * cR) / 220, 32, (11 * cQ) / 176, (6 * cR) / 220);
                    }
                    m(f372c);
                    i(f372c);
                } else if ((f51d >> 12) < 8) {
                    f372c.setColor(m30a(16777215, 0, (100 * (f51d >> 12)) / 8));
                    f372c.fillRect(0, 0, cQ, cR);
                } else {
                    f372c.setColor(0);
                    f372c.fillRect(0, 0, cQ, cR);
                    g(f372c);
                    h(f372c);
                    f372c.setColor(16777215);
                    int i69 = cR - (f51d >> 12);
                    a(f372c, "credits", cQ / 2, i69, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 17);
                    int i70 = i69 + ((120 * cR) / 220);
                    f372c.setColor(16777215);
                    a(f372c, "game design", cQ / 2, i70, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 17);
                    int i71 = i70 + (2 * ((12 * cR) / 220));
                    int i72 = 0 + 1;
                    f372c.setColor(f358aV[((f51d >> 12) + 0) % f358aV.length]);
                    a(f372c, "Matthieu Malot", cQ / 2, i71, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 17);
                    int i73 = i71 + (5 * ((12 * cR) / 220));
                    f372c.setColor(16777215);
                    a(f372c, "code", cQ / 2, i73, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 17);
                    int i74 = i73 + (2 * ((12 * cR) / 220));
                    int i75 = i72 + 1;
                    f372c.setColor(f358aV[((f51d >> 12) + i72) % f358aV.length]);
                    a(f372c, "David Papazian", cQ / 2, i74, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 17);
                    int i76 = i74 + (5 * ((12 * cR) / 220));
                    f372c.setColor(16777215);
                    a(f372c, "gfx", cQ / 2, i76, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 17);
                    int i77 = i76 + (2 * ((12 * cR) / 220));
                    int i78 = i75 + 1;
                    f372c.setColor(f358aV[((f51d >> 12) + i75) % f358aV.length]);
                    a(f372c, "Matthieu Malot", cQ / 2, i77, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 17);
                    int i79 = i77 + (5 * ((12 * cR) / 220));
                    f372c.setColor(16777215);
                    a(f372c, "sfx", cQ / 2, i79, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 17);
                    int i80 = i79 + (2 * ((12 * cR) / 220));
                    int i81 = i78 + 1;
                    f372c.setColor(f358aV[((f51d >> 12) + i78) % f358aV.length]);
                    a(f372c, "Ninomojo", cQ / 2, i80, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 17);
                    int i82 = i80 + (2 * ((12 * cR) / 220));
                    int i83 = i81 + 1;
                    f372c.setColor(f358aV[((f51d >> 12) + i81) % f358aV.length]);
                    a(f372c, "Simon Perin", cQ / 2, i82, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 17);
                    int i84 = i82 + (5 * ((12 * cR) / 220));
                    f372c.setColor(16777215);
                    a(f372c, "Special Thanks", cQ / 2, i84, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 17);
                    int i85 = i84 + (2 * ((12 * cR) / 220));
                    int i86 = i83 + 1;
                    f372c.setColor(f358aV[((f51d >> 12) + i83) % f358aV.length]);
                    a(f372c, "Etienne Perin", cQ / 2, i85, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 17);
                    int i87 = i85 + (2 * ((12 * cR) / 220));
                    int i88 = i86 + 1;
                    f372c.setColor(f358aV[((f51d >> 12) + i86) % f358aV.length]);
                    a(f372c, "Kevin Delbrayelle", cQ / 2, i87, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 17);
                    int i89 = i87 + (2 * ((12 * cR) / 220));
                    int i90 = i88 + 1;
                    f372c.setColor(f358aV[((f51d >> 12) + i88) % f358aV.length]);
                    a(f372c, "Laurent Herledan", cQ / 2, i89, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 17);
                    int i91 = i89 + (2 * ((12 * cR) / 220));
                    int i92 = i90 + 1;
                    f372c.setColor(f358aV[((f51d >> 12) + i90) % f358aV.length]);
                    a(f372c, "Eric Lafortune", cQ / 2, i91, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 17);
                    int i93 = i91 + (10 * ((12 * cR) / 220));
                    if (i93 <= cR / 3) {
                        f = true;
                    }
                    int i94 = i92 + 1;
                    f372c.setColor(f358aV[((at / 2) + i92) % f358aV.length]);
                    a(f372c, "thanks for playing!", cQ / 2, i93, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 17);
                    int i95 = i93 + (6 * ((12 * cR) / 220));
                    int i96 = i94 + 1;
                    f372c.setColor(f358aV[((at / 2) + i94) % f358aV.length]);
                    a(f372c, "www.mobigame.net", cQ / 2, i95, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 17);
                }
                break;
            case 13:
                n(f372c);
                int i97 = 100;
                if (S < 8) {
                    i97 = (100 * S) / 8;
                } else if (T >= 0) {
                    i97 = (100 * T) / 8;
                }
                int iM30a54 = 8421504;
                int iM30a55 = 3881787;
                m30a(16777215, 0, i97);
                int iM30a56 = f358aV[at % f358aV.length];
                if (S < 8) {
                    iM30a54 = m30a(16777215, 8421504, i97);
                    iM30a55 = m30a(16777215, 3881787, i97);
                    m30a(16777215, 0, i97);
                    iM30a56 = m30a(16777215, f358aV[at % f358aV.length], i97);
                } else if (T >= 0) {
                    iM30a54 = m30a(16777215, 13290186, (i97 * i97) / 100);
                    iM30a55 = m30a(16777215, 13290186, (i97 * i97) / 100);
                    m30a(16777215, 0, i97);
                    iM30a56 = m30a(16777215, f358aV[at % f358aV.length], i97 / 3);
                }
                if (i97 > 0) {
                    f372c.setColor(iM30a56);
                    f372c.fillRect(0, ((134 + (15 * bz)) * cR) / 220, cQ, (11 * cR) / 220);
                    f372c.setColor(iM30a55);
                    a(f372c, f68b[34], 10, cR / 4, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                    f372c.setColor(bz == 0 ? iM30a55 : iM30a54);
                    a(f372c, f68b[37], cQ / 2, (135 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 17);
                    f372c.setColor(bz == 1 ? iM30a55 : iM30a54);
                    a(f372c, f68b[38], cQ / 2, (150 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 17);
                }
                graphics.setColor(3947580);
                graphics.fillRect(0, cR - ((9 * cR) / 220), cQ, (9 * cR) / 220);
                break;
            case 16:
                if (at % 2 == 0) {
                    f372c.setColor(0);
                } else {
                    f372c.setColor(16777215);
                }
                a(f372c, "This demo is", cQ / 2, 20, 4096, 4096, 1, 0, 17);
                int i98 = 20 + 12;
                a(f372c, "ended", cQ / 2, i98, 4096, 4096, 1, 0, 17);
                a(f372c, "edge@mobigame.net", cQ / 2, i98 + 12 + 12, 4096, 4096, 1, 0, 17);
                m(f372c);
                i(f372c);
                break;
            case 17:
                f372c.setColor(0);
                f372c.fillRect(0, 0, cQ, cR);
                int i99 = -31;
                if (S >= 0) {
                    i99 = S <= 3 ? ((-31) * (3 - (S - 0))) / 3 : 0;
                }
                int i100 = T >= 0 ? (100 * T) / 8 : 100;
                f372c.setColor(m30a(0, 8224125, i100));
                f372c.fillRect(1, ((1 + i99) * cR) / 220, cQ - 2, (30 * cR) / 220);
                f372c.setColor(m30a(0, 16777215, i100));
                a(f372c, f68b[27], (16 * cQ) / 176, ((11 + i99) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 68);
                a(f372c, new StringBuffer().append("").append(aM < 10 ? new StringBuffer().append("0").append(aM).toString() : new StringBuffer().append("").append(aM).toString()).toString(), (16 * cQ) / 176, ((28 + i99) * cR) / 220, (12288 * cQ) / 176, (12288 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 68);
                f372c.setColor(m30a(0, 16777215, T >= 0 ? (100 * T) / 8 : S >= 6 ? S > 14 ? 100 : (100 * (S - 6)) / 8 : 0));
                a(f372c, f419f[aM - 1], (88 * cQ) / 176, ((88 + i99) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 65);
                int i101 = T >= 0 ? (100 * T) / 8 : S >= 14 ? S > 17 ? 100 : (100 * (S - 14)) / 3 : 0;
                f372c.setColor(m30a(0, 9671571, i101));
                a(f372c, f68b[71], 3, (cR - 14) + i99, 4096, 4096, 1, 0, 68);
                if (Z >= 0) {
                    f372c.setClip(0, cR - 8, (cQ * Z) / 100, 1);
                    if (T > 0) {
                        f372c.setColor(m30a(0, f358aV[at % f358aV.length], i101));
                        f372c.fillRect(0, cR - 8, cQ, 1);
                    } else {
                        for (int i102 = 0; i102 < 1; i102++) {
                            graphics.drawImage(f260a[20][at % f292j[20][0]], 0, (cR - 8) + i102, 20);
                            if (cQ > 176) {
                                graphics.drawImage(f260a[20][at % f292j[20][0]], 176, (cR - 8) + i102, 20);
                            }
                        }
                    }
                    f372c.setClip(0, 0, cQ, cR);
                }
                break;
            case 18:
                n(f372c);
                int i103 = 100;
                if (S < 8) {
                    i103 = (100 * S) / 8;
                } else if (T >= 0) {
                    i103 = (100 * T) / 8;
                }
                int iM30a57 = 8421504;
                int iM30a58 = 3881787;
                m30a(16777215, 0, i103);
                int iM30a59 = f358aV[at % f358aV.length];
                if (S < 8) {
                    iM30a57 = m30a(16777215, 8421504, i103);
                    iM30a58 = m30a(16777215, 3881787, i103);
                    m30a(16777215, 0, i103);
                    iM30a59 = m30a(16777215, f358aV[at % f358aV.length], i103);
                } else if (T >= 0) {
                    iM30a57 = m30a(16777215, 13290186, i103);
                    iM30a58 = m30a(16777215, 13290186, i103);
                    m30a(16777215, 0, i103);
                    iM30a59 = m30a(16777215, f358aV[at % f358aV.length], i103 / 2);
                }
                f372c.setColor(iM30a59);
                f372c.fillRect(0, ((93 + (15 * bz)) * cR) / 220, cQ, (11 * cR) / 220);
                int i104 = 0;
                while (i104 < c) {
                    f372c.setColor(bz == i104 ? iM30a58 : iM30a57);
                    a(f372c, f371e[f46a[i104]], cQ / 2, ((94 + (i104 * 15)) * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 17);
                    i104++;
                }
                graphics.setColor(3947580);
                graphics.fillRect(0, cR - ((9 * cR) / 220), cQ, (9 * cR) / 220);
                break;
            case 19:
            case 23:
            case 24:
                int iM30a60 = 21760;
                int iM30a61 = 13750737;
                int iM30a62 = 0;
                int iBlend = 0;
                if (S == 8) {
                    for (int i105 = 0; i105 < f404bc.length; i105++) {
                        f404bc[i105] = (-16777216) | f404bc[i105];
                    }
                }
                if (S < 8) {
                    iBlend = (100 * S) / 8;
                    iM30a60 = m30a(16777215, 21760, iBlend);
                    iM30a61 = m30a(16777215, 13750737, iBlend);
                    iM30a62 = m30a(16777215, 0, iBlend);
                    for (int i106 = 0; i106 < f404bc.length; i106++) {
                        f404bc[i106] = f404bc[i106] & 16777215;
                        f404bc[i106] = f404bc[i106] | (((iBlend * 255) / 100) << 24);
                    }
                } else if (T >= 0) {
                    iBlend = T <= 8 - 5 ? (100 * T) / (8 - 5) : 100;
                    if (iBlend != 100) {
                        for (int i107 = 0; i107 < f404bc.length; i107++) {
                            f404bc[i107] = f404bc[i107] & 16777215;
                            f404bc[i107] = f404bc[i107] | (((iBlend * 255) / 100) << 24);
                        }
                    }
                    if (at % 2 != 0 || T <= 8 - 5) {
                        iM30a60 = m30a(16777215, 85, iBlend);
                        iM30a61 = m30a(16777215, 3026478, iBlend);
                        iM30a62 = m30a(16777215, 16777215, iBlend);
                    } else {
                        iM30a60 = m30a(16777215, 21760, iBlend);
                        iM30a61 = m30a(16777215, 13750737, iBlend);
                        iM30a62 = m30a(16777215, 0, iBlend);
                    }
                }
                graphics.setColor(16777215);
                graphics.fillRect(0, 0, cQ, cR);
                graphics.setGrayScale(((100 - iBlend) * 255) / 100);
                int i108 = (cQ / 2) - (bM / 2);
                graphics.fillRect(0, 0, cQ, (51 * cR) / 220);
                graphics.fillRect(0, ((51 * cR) / 220) + bN, cQ, cR - (((51 * cR) / 220) + bN));
                graphics.fillRect(0, (51 * cR) / 220, i108, bN);
                graphics.fillRect(i108 + bM, (51 * cR) / 220, (cQ - i108) - bM, bN);
                graphics.setColor(iM30a60);
                graphics.fillRect((10 * cQ) / 176, (7 * cR) / 220, cQ - (2 * ((10 * cQ) / 176)), (45 * cR) / 220);
                graphics.setColor(iM30a61);
                graphics.fillRect(((10 * cQ) / 176) + 1, ((7 * cR) / 220) + 1, (cQ - (2 * ((10 * cQ) / 176))) - 2, ((45 * cR) / 220) - 2);
                graphics.setColor(iM30a62);
                a(f372c, f68b[52], cQ / 2, (15 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 17);
                graphics.setColor(16777215);
                a(f372c, f68b[54], (24 * cQ) / 176, (148 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                graphics.drawRGB(f404bc, 0, bM, i108, (51 * cR) / 220, bM, bN, true);
                if (CGame.d == 19 || CGame.d == 23) {
                    graphics.setColor(3947580);
                    graphics.fillRect(0, cR - ((9 * cR) / 220), cQ, (9 * cR) / 220);
                }
                break;
            case 20:
                int i109 = 100;
                if (S < 8) {
                    i109 = (100 * S) / 8;
                } else if (T >= 0) {
                    i109 = (100 * T) / 8;
                }
                int iM30a63 = 3881787;
                int iM30a64 = 8224125;
                int iM30a65 = 16777215;
                int iM30a66 = m30a(16777215, 8421504, i109);
                m30a(16777215, 0, i109);
                if (S < 8) {
                    m30a(16777215, f358aV[at % f358aV.length], i109);
                    iM30a9 = m30a(16777215, f358aV[at % f358aV.length], i109);
                    iM30a66 = m30a(16777215, 8421504, i109);
                    iM30a10 = m30a(16777215, 3881787, i109);
                    m30a(16777215, 0, i109);
                    iM30a63 = m30a(8421504, 3881787, i109);
                    iM30a64 = m30a(16777215, 8421504, i109);
                    iM30a65 = m30a(8421504, 16777215, i109);
                    m30a(16777215, 13290186, i109);
                } else if (T >= 0) {
                    iM30a9 = m30a(16777215, f358aV[at % f358aV.length], i109);
                    iM30a10 = m30a(16777215, 3881787, i109);
                    iM30a63 = m30a(8421504, 3881787, i109);
                    iM30a64 = m30a(16777215, 8421504, i109);
                    iM30a65 = m30a(8421504, 16777215, i109);
                } else {
                    iM30a9 = m30a(16777215, f358aV[at % f358aV.length], i109);
                    iM30a10 = m30a(16777215, 3881787, i109);
                }
                f372c.setColor(16777215);
                f372c.fillRect(0, 0, cQ, cR);
                f372c.setColor(iM30a63);
                f372c.fillRect(1, 1, (cQ - 6) + 4, ((11 * cR) / 220) + 4);
                f372c.setColor(iM30a64);
                f372c.fillRect(3, 3, cQ - 6, (11 * cR) / 220);
                f372c.setColor(iM30a65);
                a(f372c, f68b[7], (20 * cQ) / 176, (4 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                f372c.setColor(f358aV[at % f358aV.length]);
                f372c.setColor(iM30a9);
                f372c.fillRect(1, ((93 + (15 * bz)) * cR) / 220, cQ - 2, (11 * cR) / 220);
                f372c.setColor(bz == 0 ? iM30a10 : iM30a66);
                a(f372c, f68b[37], (20 * cQ) / 176, (94 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                f372c.setColor(bz == 1 ? iM30a10 : iM30a66);
                a(f372c, f68b[38], (20 * cQ) / 176, (109 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                m(f372c);
                i(f372c);
                break;
            case 21:
                f372c.drawImage(f79a, 0, 0, 20);
                f372c.setColor(16777215);
                f372c.fillRect((5 * cQ) / 176, (56 * cR) / 220, (166 * cQ) / 176, (65 * cR) / 220);
                f372c.setClip((5 * cQ) / 176, (56 * cR) / 220, (166 * cQ) / 176, (65 * cR) / 220);
                for (int i110 = 0; i110 < 1; i110++) {
                    f372c.drawImage(f260a[20][at % f292j[20][0]], (5 * cQ) / 176, ((56 * cR) / 220) + i110, 20);
                }
                for (int i111 = 0; i111 < 1; i111++) {
                    f372c.drawImage(f260a[21][(at + 3) % f292j[21][0]], (((171 * cQ) / 176) - 1) + i111, (56 * cR) / 220, 20);
                }
                for (int i112 = 0; i112 < 1; i112++) {
                    f372c.drawImage(f260a[20][(at + 6) % f292j[20][0]], (5 * cQ) / 176, (((121 * cR) / 220) - 1) + i112, 20);
                }
                for (int i113 = 0; i113 < 1; i113++) {
                    f372c.drawImage(f260a[21][(at + 9) % f292j[21][0]], ((5 * cQ) / 176) + i113, (56 * cR) / 220, 20);
                }
                f372c.setClip(0, 0, cQ, cR);
                if (bz == 0) {
                    f372c.setColor(f358aV[at % f358aV.length]);
                    f372c.fillRect((13 * cQ) / 176, (96 * cR) / 220, (37 * cQ) / 176, (19 * cR) / 220);
                    f372c.setColor(3881787);
                } else {
                    f372c.setColor(5592405);
                }
                a(f372c, f68b[37], (31 * cQ) / 176, (104 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 3);
                if (bz == 1) {
                    f372c.setColor(f358aV[at % f358aV.length]);
                    f372c.fillRect((126 * cQ) / 176, (96 * cR) / 220, (37 * cQ) / 176, (19 * cR) / 220);
                    f372c.setColor(3881787);
                } else {
                    f372c.setColor(5592405);
                }
                a(f372c, f68b[38], (144 * cQ) / 176, (104 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 3);
                a(f372c, f68b[50], (88 * cQ) / 176, (76 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 3);
                break;
            case 22:
                f372c.drawImage(f79a, 0, 0, 20);
                f372c.setColor(16777215);
                f372c.fillRect((5 * cQ) / 176, (56 * cR) / 220, (166 * cQ) / 176, (65 * cR) / 220);
                f372c.setClip((5 * cQ) / 176, (56 * cR) / 220, (166 * cQ) / 176, (65 * cR) / 220);
                for (int i114 = 0; i114 < 1; i114++) {
                    f372c.drawImage(f260a[20][at % f292j[20][0]], (5 * cQ) / 176, ((56 * cR) / 220) + i114, 20);
                }
                for (int i115 = 0; i115 < 1; i115++) {
                    f372c.drawImage(f260a[21][(at + 3) % f292j[21][0]], (((171 * cQ) / 176) - 1) + i115, (56 * cR) / 220, 20);
                }
                for (int i116 = 0; i116 < 1; i116++) {
                    f372c.drawImage(f260a[20][(at + 6) % f292j[20][0]], (5 * cQ) / 176, (((121 * cR) / 220) - 1) + i116, 20);
                }
                for (int i117 = 0; i117 < 1; i117++) {
                    f372c.drawImage(f260a[21][(at + 9) % f292j[21][0]], ((5 * cQ) / 176) + i117, (56 * cR) / 220, 20);
                }
                f372c.setClip(0, 0, cQ, cR);
                if (bz == 0) {
                    f372c.setColor(f358aV[at % f358aV.length]);
                    f372c.fillRect((13 * cQ) / 176, (96 * cR) / 220, (37 * cQ) / 176, (19 * cR) / 220);
                    f372c.setColor(3881787);
                } else {
                    f372c.setColor(5592405);
                }
                a(f372c, f68b[37], (31 * cQ) / 176, (104 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 3);
                if (bz == 1) {
                    f372c.setColor(f358aV[at % f358aV.length]);
                    f372c.fillRect((126 * cQ) / 176, (96 * cR) / 220, (37 * cQ) / 176, (19 * cR) / 220);
                    f372c.setColor(3881787);
                } else {
                    f372c.setColor(5592405);
                }
                a(f372c, f68b[38], (144 * cQ) / 176, (104 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 3);
                a(f372c, f68b[51], (88 * cQ) / 176, (76 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 3);
                break;
            case 28:
                int i118 = 100;
                if (S < 8) {
                    i118 = (100 * S) / 8;
                } else if (T >= 0) {
                    i118 = (100 * T) / 8;
                }
                int iM30a67 = 3881787;
                int iM30a68 = 8224125;
                int iM30a69 = 16777215;
                int iM30a70 = m30a(16777215, 8421504, i118);
                m30a(16777215, 0, i118);
                if (S < 8) {
                    m30a(16777215, f358aV[at % f358aV.length], i118);
                    iM30a7 = m30a(16777215, f358aV[at % f358aV.length], i118);
                    iM30a70 = m30a(16777215, 8421504, i118);
                    iM30a8 = m30a(16777215, 3881787, i118);
                    m30a(16777215, 0, i118);
                    iM30a67 = m30a(8421504, 3881787, i118);
                    iM30a68 = m30a(16777215, 8421504, i118);
                    iM30a69 = m30a(8421504, 16777215, i118);
                    m30a(16777215, 13290186, i118);
                } else if (T >= 0) {
                    iM30a7 = m30a(16777215, f358aV[at % f358aV.length], i118);
                    iM30a8 = m30a(16777215, 3881787, i118);
                    iM30a67 = m30a(8421504, 3881787, i118);
                    iM30a68 = m30a(16777215, 8421504, i118);
                    iM30a69 = m30a(8421504, 16777215, i118);
                } else {
                    iM30a7 = m30a(16777215, f358aV[at % f358aV.length], i118);
                    iM30a8 = m30a(16777215, 3881787, i118);
                }
                f372c.setColor(16777215);
                f372c.fillRect(0, 0, cQ, cR);
                f372c.setColor(iM30a67);
                f372c.fillRect(1, 1, (cQ - 6) + 4, ((11 * cR) / 220) + 4);
                f372c.setColor(iM30a68);
                f372c.fillRect(3, 3, cQ - 6, (11 * cR) / 220);
                f372c.setColor(iM30a69);
                a(f372c, f44b, (20 * cQ) / 176, (4 * cR) / 220, (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                f372c.setColor(f358aV[at % f358aV.length]);
                f372c.setColor(iM30a70);
                a(f372c, f50c ? f68b[f42a ? ':' : ';'] : f68b[57], (4 * cQ) / 176, (19 * cR) / 220, (3686 * cQ) / 176, (3686 * cR) / 220, (0 * cQ) / 176, (0 * cR) / 220, 20);
                if (f42a) {
                    f372c.setColor(iM30a7);
                    f372c.fillRect(1, ((cR - ((60 * cR) / 220)) + (((-1) * cR) / 220)) - (((15 * bz) * cR) / 220), cQ - 2, (11 * cR) / 220);
                    f372c.setColor(bz == 0 ? iM30a8 : iM30a70);
                    a(f372c, f68b[37], (20 * cQ) / 176, cR - ((60 * cR) / 220), (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                    f372c.setColor(bz == 1 ? iM30a8 : iM30a70);
                    a(f372c, f68b[38], (20 * cQ) / 176, cR - ((75 * cR) / 220), (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cR) / 220, 20);
                }
                m(f372c);
                i(f372c);
                break;
        }
    }

    static void a(Graphics graphics, int i2, int i3, int i4, int i5, String[] strArr, int[] iArr, int i6, long j2) {
        long length;
        long j3 = i5 / i6;
        int i7 = 0;
        if (((long) strArr.length) - j3 > 0) {
            length = j2 % ((((long) strArr.length) + j3) * 1000);
            i7 = (int) ((length / 1000) - j3);
        } else {
            length = 0;
        }
        graphics.setClip(i2, i3, i4, i5);
        for (int i8 = i7; i8 < Math.min(strArr.length, ((long) i7) + j3 + 2); i8++) {
            if (i8 >= 0 && i8 < strArr.length) {
                f372c.setColor(iArr[i8]);
                a(f372c, strArr[i8], cQ / 2, (int) (((long) (i3 + ((i8 - i7) * i6))) - ((((long) i6) * (length % 1000)) / 1000)), (4096 * cQ) / 176, (4096 * cR) / 220, (1 * cQ) / 176, (0 * cQ) / 176, 17);
            }
        }
        f372c.setClip(0, 0, cQ, cR);
    }

    static int m32a() {
        int i2 = 0;
        for (int i3 = 0; i3 < f64e.length; i3++) {
            i2 += f64e[i3];
        }
        return i2;
    }

    static int m33b() {
        int i2 = 0;
        for (int i3 = 0; i3 < f421Z.length - 3; i3++) {
            i2 += f421Z[i3];
        }
        return i2;
    }

    static boolean m34a() {
        return f284Q[f290d] + f288U[f290d] > ba && f284Q[f290d] < bc && f285R[f290d] + f289V[f290d] > bb && f285R[f290d] < bd;
    }

    static void m35e(int i2, int i3) {
        O = i3;
        J = f72a[i2].length / 3;
        f73a = f72a[i2];
        K = f72a[i2][(J - 1) * 3];
        N = i2;
        L = 0;
        M = 1;
        f74m = true;
        m60a(1, (int) f72a[i2][0], (int) f72a[i2][1], (int) f72a[i2][2]);
        az = 4;
        aA = 0;
    }

    static void l() {
        f74m = false;
        aA = 3;
    }

    static void a(byte b2) {
        f71e = b2;
        f70l = true;
        H = 0;
        I = 0;
    }

    static void m() {
        if (f406J) {
            cb = 0;
        }
        f406J = false;
        f70l = false;
        y += H;
        if (H > f61h) {
            f61h = H;
        }
    }

    static void m36f(int i2, int i3) {
        for (int i4 = 0; i4 < f290d; i4++) {
            short s2 = f274H[i4];
            if (f275I[s2] == 1) {
                int i5 = (f277K[s2] / 30) - f110l[0];
                int i6 = (f278L[s2] / 30) - f111m[0];
                int i7 = (f279M[s2] / 30) + 1;
                int i8 = -1;
                while (i8 < ap) {
                    int i9 = -1;
                    while (i9 < ap) {
                        int i10 = (i8 == -1 || i8 == ap - 1 || i9 == -1 || i9 == ap - 1) ? -277778063 : 16777215 | (-654311424);
                        int i11 = i2 + (i5 * ap) + i8;
                        int i12 = i3 + (i6 * ap) + i9;
                        int i13 = i11 + (i12 * an);
                        if (i11 > 1 && i11 < an - 1 && i12 > 1 && i12 < ao - 2) {
                            f99h[i13] = i10;
                        }
                        i9++;
                    }
                    i8++;
                }
            } else if (f275I[s2] == 8) {
                int i14 = (f277K[s2] / 30) - f110l[0];
                int i15 = (f278L[s2] / 30) - f111m[0];
                int i16 = f279M[s2] / 30;
                int i17 = -1;
                while (i17 <= 1) {
                    int i18 = -1;
                    while (i18 <= 1) {
                        int i19 = (i17 == -1 || i17 == 1 || i18 == -1 || i18 == 1) ? f358aV[at % f358aV.length] | (-385875968) : f358aV[(at + 1) % f358aV.length] | (-419430400);
                        int i20 = (((i2 + (i14 * ap)) + (ap / 2)) + i17) - 1;
                        int i21 = (((i3 + (i15 * ap)) + (ap / 2)) + i18) - 1;
                        int i22 = i20 + (i21 * an);
                        if (i20 > 1 && i20 < an - 1 && i21 > 1 && i21 < ao - 2) {
                            f99h[i22] = i19;
                        }
                        i18++;
                    }
                    i17++;
                }
            }
        }
    }

    static void b(boolean z2) {
        /* Level transition nulls f309g (see N()) before the new map is allocated; the
         * game timer can fire C() in that window and crash on f309g[i8][...]. */
        if (f309g == null) {
            return;
        }
        if (z2 || (!f375z && at - aq >= 8)) {
            aq = at;
            System.arraycopy(f100i, 0, f99h, 0, f100i.length);
            int i2 = an / ap;
            int i3 = ao / ap;
            int i4 = (an / 2) - ((ap + 1) / 2);
            int i5 = (ao / 2) - ((ap + 1) / 2);
            for (int i6 = (-i2) / 2; i6 < (i2 / 2) + 1; i6++) {
                for (int i7 = (-i3) / 2; i7 < (i3 / 2) + 1; i7++) {
                    if (f110l[0] + i6 >= 0 && f110l[0] + i6 < f302e && f111m[0] + i7 >= 0 && f111m[0] + i7 < f303f) {
                        int i8 = f308f;
                        while (true) {
                            if (i8 < 1) {
                                break;
                            }
                            if (((i8 <= 0 || i8 > f308f || (f110l[0] + i6) + ((f111m[0] + i7) * f302e) < 0 || (f110l[0] + i6) + ((f111m[0] + i7) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[i8][f110l[0] + i6 + ((f111m[0] + i7) * f302e)]) > 0) {
                                int i9 = -1;
                                while (i9 < ap) {
                                    int i10 = -1;
                                    while (i10 < ap) {
                                        int i11 = (i9 == -1 || i9 == ap - 1 || i10 == -1 || i10 == ap - 1) ? -277778063 : (i8 == 1 ? 9145227 : i8 == 2 ? 11250603 : i8 == 3 ? 13487565 : 15066597) | (-654311424);
                                        int i12 = i4 + (i6 * ap) + i9;
                                        int i13 = i5 + (i7 * ap) + i10;
                                        int i14 = i12 + (i13 * an);
                                        if (i12 > 1 && i12 < an - 1 && i13 > 1 && i13 < ao - 2) {
                                            f99h[i14] = i11;
                                        }
                                        i10++;
                                    }
                                    i9++;
                                }
                                /* Top-down scan: once we draw this layer, done for this grid cell (else loop never advances i8). */
                                break;
                            } else {
                                i8--;
                            }
                        }
                    }
                }
            }
            m36f(i4, i5);
        }
    }

    static void m37g(int i2, int i3) {
        short s2 = f105b[i2];
        if (i3 <= 0) {
            i3 = 0;
        } else if (i3 >= f292j[0][s2]) {
            i3 = f292j[0][s2] - 1;
        }
        int i4 = i3 - f107d[i2];
        f108j[i2] = f293b[0][s2][i3];
        f109k[i2] = f294c[0][s2][i3];
    }

    static void n() {
        short s2 = f295d[0][f105b[0]][f107d[0]];
        if (f115q[0] >= 0) {
            aY = (f284Q[f290d - 1] - (cQ / 2)) + ((f261h[0][s2] << 12) / (2 * f121w[0]));
            aZ = ((f285R[f290d - 1] - (cR / 2)) + ((f262i[0][s2] << 12) / (2 * f121w[0]))) - 15;
        }
        if (aZ > aX) {
            aX += ((aZ - aX) + 3) / 4;
        } else {
            aX += ((aZ - aX) - 3) / 4;
        }
        if (aY > aW) {
            aW += ((aY - aW) + 3) / 4;
        } else {
            aW += ((aY - aW) - 3) / 4;
        }
        ba = aW;
        bb = aX;
        bc = aW + cQ + 1;
        bd = aX + cR + 1;
    }

    static void a(int i2, int i3, int i4, boolean z2) {
        aY = ((((i2 - i3) + f312k) * 18) - (cQ / 2)) + 18;
        aZ = ((((i2 + i3) + f313l) * 11) - (cR / 2)) - (i4 * 22);
        if (z2) {
            aW += ((-aW) + aY) / 4;
            aX += ((-aX) + aZ) / 4;
        } else {
            aW = aY;
            aX = aZ;
        }
        ba = aW;
        bb = aX;
        bc = aW + cQ + 1;
        bd = aX + cR + 1;
    }

    static boolean m38a(int i2, int i3) {
        f126z[i2] = -1;
        for (int i4 = 0; i4 < f198b; i4++) {
            if ((f113o[i2] < f177n[i4] + 30 && f113o[i2] + f120v[i2] > f177n[i4] && f114p[i2] < f178o[i4] + 30 && f114p[i2] + f120v[i2] > f178o[i4]) && ((f115q[i2] == f179p[i4] && i3 == 0 && f182s[i4] == 0) || ((i3 < 0 && f115q[i2] <= f179p[i4] && f115q[i2] - i3 >= f179p[i4] - f182s[i4]) || ((i3 == 0 && f182s[i4] > 0 && f115q[i2] <= f179p[i4] && f115q[i2] >= f179p[i4] - f182s[i4]) || (i3 == 0 && f182s[i4] < 0 && f115q[i2] <= f179p[i4] - f182s[i4] && f115q[i2] >= f179p[i4]))))) {
                f126z[i2] = i4;
                return true;
            }
        }
        return false;
    }

    static int l(int i2, int i3) {
        for (int i4 = 0; i4 < f200c; i4++) {
            if (f203N[f199K[i4]] / 30 == f110l[i2] && f204O[f199K[i4]] / 30 == f111m[i2] && f205P[f199K[i4]] > -600 && ((f115q[i2] == f205P[f199K[i4]] && i3 == 0) || (i3 < 0 && f115q[i2] <= f205P[f199K[i4]] && f115q[i2] - i3 > f205P[f199K[i4]]))) {
                if (f207R[f199K[i4]] != 1) {
                    f207R[f199K[i4]] = 1;
                }
                return i4;
            }
        }
        return -1;
    }

    static int m(int i2, int i3) {
        for (int i4 = 0; i4 < aD; i4++) {
            if (f217W[i4] / 30 == f110l[i2] && f218X[i4] / 30 == f111m[i2] && ((f115q[i2] == f219Y[i4] + 30 && i3 == 0) || (i3 < 0 && f115q[i2] <= f219Y[i4] + 30 && f115q[i2] - i3 > f219Y[i4] + 30))) {
                return i4;
            }
        }
        return -1;
    }

    static void m39h(int i2, int i3) {
        boolean z2 = false;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        short s2 = f105b[i2];
        short s3 = f107d[i2];
        short s4 = f292j[0][s2];
        if (f350aR[i2] == 1) {
            if (f117s[i2] < 0) {
                z2 = false;
                i4 = f128a[i2][i3][0];
                i6 = f128a[i2][i3][2];
                i7 = (90 * s3) / s4;
            } else if (f117s[i2] > 0) {
                z2 = false;
                i4 = f128a[i2][i3][3];
                i6 = f128a[i2][i3][5];
                i7 = ((-90) * s3) / s4;
            } else if (f118t[i2] < 0) {
                z2 = true;
                i5 = f128a[i2][i3][1];
                i6 = f128a[i2][i3][2];
                i7 = (90 * s3) / s4;
            } else if (f118t[i2] > 0) {
                z2 = true;
                i5 = f128a[i2][i3][7];
                i6 = f128a[i2][i3][8];
                i7 = ((-90) * s3) / s4;
            }
        } else if (f350aR[i2] == 2) {
            if (f348aP[i2] == 2 && f349aQ[i2] == -1) {
                z2 = false;
                i4 = f128a[i2][i3][12];
                i6 = f128a[i2][i3][14];
                i7 = (90 * s3) / s4;
            } else if (f348aP[i2] == 2 && f349aQ[i2] == 1) {
                z2 = false;
                i4 = f128a[i2][i3][15];
                i6 = f128a[i2][i3][17];
                i7 = ((-90) * s3) / s4;
            } else if (f348aP[i2] == 1 && f349aQ[i2] == 1) {
                z2 = true;
                i5 = f128a[i2][i3][13];
                i6 = f128a[i2][i3][14];
                i7 = (90 * s3) / s4;
            } else if (f348aP[i2] == 1 && f349aQ[i2] == -1) {
                z2 = true;
                i5 = f128a[i2][i3][19];
                i6 = f128a[i2][i3][20];
                i7 = ((-90) * s3) / s4;
            }
        }
        if (i7 != 0) {
            for (int i8 = 0; i8 < 8; i8++) {
                int i9 = f128a[i2][i3][i8 * 3];
                int i10 = f128a[i2][i3][(i8 * 3) + 1];
                int i11 = f128a[i2][i3][(i8 * 3) + 2];
                if (z2) {
                    int iM8c = ((i10 - i5) * CGame.m8c(i7)) - ((i11 - i6) * CGame.m7b(i7));
                    int iM7b = ((i10 - i5) * CGame.m7b(i7)) + ((i11 - i6) * CGame.m8c(i7));
                    f128a[i2][i3][(i8 * 3) + 1] = (iM8c >> 8) + i5;
                    f128a[i2][i3][(i8 * 3) + 2] = (iM7b >> 8) + i6;
                } else {
                    int iM8c2 = ((i9 - i4) * CGame.m8c(i7)) - ((i11 - i6) * CGame.m7b(i7));
                    int iM7b2 = ((i9 - i4) * CGame.m7b(i7)) + ((i11 - i6) * CGame.m8c(i7));
                    f128a[i2][i3][i8 * 3] = (iM8c2 >> 8) + i4;
                    f128a[i2][i3][(i8 * 3) + 2] = (iM7b2 >> 8) + i6;
                }
            }
        }
    }

    static void m40i(int i2, int i3) {
        f128a[i2][i3][0] = f113o[i2];
        f128a[i2][i3][0 + 1] = f114p[i2];
        f128a[i2][i3][0 + 2] = f115q[i2];
        int i4 = 0 + 3;
        f128a[i2][i3][i4] = (f113o[i2] + f120v[i2]) - 1;
        f128a[i2][i3][i4 + 1] = f114p[i2];
        f128a[i2][i3][i4 + 2] = f115q[i2];
        int i5 = i4 + 3;
        f128a[i2][i3][i5] = (f113o[i2] + f120v[i2]) - 1;
        f128a[i2][i3][i5 + 1] = (f114p[i2] + f120v[i2]) - 1;
        f128a[i2][i3][i5 + 2] = f115q[i2];
        int i6 = i5 + 3;
        f128a[i2][i3][i6] = f113o[i2];
        f128a[i2][i3][i6 + 1] = (f114p[i2] + f120v[i2]) - 1;
        f128a[i2][i3][i6 + 2] = f115q[i2];
        int i7 = i6 + 3;
        f128a[i2][i3][i7] = f113o[i2];
        f128a[i2][i3][i7 + 1] = f114p[i2];
        f128a[i2][i3][i7 + 2] = (f115q[i2] + f120v[i2]) - 1;
        int i8 = i7 + 3;
        f128a[i2][i3][i8] = (f113o[i2] + f120v[i2]) - 1;
        f128a[i2][i3][i8 + 1] = f114p[i2];
        f128a[i2][i3][i8 + 2] = (f115q[i2] + f120v[i2]) - 1;
        int i9 = i8 + 3;
        f128a[i2][i3][i9] = (f113o[i2] + f120v[i2]) - 1;
        f128a[i2][i3][i9 + 1] = (f114p[i2] + f120v[i2]) - 1;
        f128a[i2][i3][i9 + 2] = (f115q[i2] + f120v[i2]) - 1;
        int i10 = i9 + 3;
        f128a[i2][i3][i10] = f113o[i2];
        f128a[i2][i3][i10 + 1] = (f114p[i2] + f120v[i2]) - 1;
        f128a[i2][i3][i10 + 2] = (f115q[i2] + f120v[i2]) - 1;
        m39h(i2, i3);
    }

    static boolean b(int i2, int i3, int i4, int i5) {
        if ((i3 + i5) / 30 < f302e && (i3 + i5) / 30 >= 0) {
            if ((i4 + i5) / 30 < f303f && (i4 + i5) / 30 >= 0) {
                if (((i2 <= 0 || i2 > f308f || ((i3 + i5) / 30) + (((i4 + i5) / 30) * f302e) < 0 || ((i3 + i5) / 30) + (((i4 + i5) / 30) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[i2][((i3 + i5) / 30) + (((i4 + i5) / 30) * f302e)]) != 0) {
                    return false;
                }
            }
            if (i4 / 30 < f303f && i4 / 30 >= 0) {
                if (((i2 <= 0 || i2 > f308f || ((i3 + i5) / 30) + ((i4 / 30) * f302e) < 0 || ((i3 + i5) / 30) + ((i4 / 30) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[i2][((i3 + i5) / 30) + ((i4 / 30) * f302e)]) != 0) {
                    return false;
                }
            }
        }
        if (i3 / 30 >= f302e || i3 / 30 < 0) {
            return true;
        }
        if ((i4 + i5) / 30 < f303f && (i4 + i5) / 30 >= 0) {
            if (((i2 <= 0 || i2 > f308f || (i3 / 30) + (((i4 + i5) / 30) * f302e) < 0 || (i3 / 30) + (((i4 + i5) / 30) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[i2][(i3 / 30) + (((i4 + i5) / 30) * f302e)]) != 0) {
                return false;
            }
        }
        if (i4 / 30 >= f303f || i4 / 30 < 0) {
            return true;
        }
        return ((i2 <= 0 || i2 > f308f || (i3 / 30) + ((i4 / 30) * f302e) < 0 || (i3 / 30) + ((i4 / 30) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[i2][(i3 / 30) + ((i4 / 30) * f302e)]) == 0;
    }

    static void a(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        for (int i9 = 0; i9 < aD; i9++) {
            int i10 = (f217W[i9] - f113o[i2]) / 30;
            int i11 = (f218X[i9] - f114p[i2]) / 30;
            int i12 = (f219Y[i9] - f115q[i2]) / 30;
            if ((i10 * i10) + (i11 * i11) + (i12 * i12) < 6) {
                if (f132f[i2] && f115q[i2] + i8 >= f219Y[i9] && f115q[i2] + i8 + f120v[i2] <= f219Y[i9] + 30 && ((i4 + i7 == f218X[i9] || ((i4 + i7 > f218X[i9] && i4 + i7 < f218X[i9] + 30) || (i4 + i7 + f120v[i2] > f218X[i9] && i4 + i7 + f120v[i2] < f218X[i9] + 30))) && (i3 + i6 == f217W[i9] || ((i3 + i6 > f217W[i9] && i3 + i6 < f217W[i9] + 30) || (i3 + i6 + f120v[i2] > f217W[i9] && i3 + i6 + f120v[i2] < f217W[i9] + 30))))) {
                    f132f[i2] = false;
                    if (f115q[i2] % f120v[i2] == 0 && f113o[i2] % f120v[i2] == 0 && f114p[i2] % f120v[i2] == 0) {
                        f133g[i2] = true;
                        f135i[i2] = true;
                    }
                }
                if (f136j[i2] && f115q[i2] >= f219Y[i9] && f115q[i2] + f120v[i2] <= f219Y[i9] + 30 && ((i6 != 0 || i7 != 0) && ((i4 - i7 == f218X[i9] || ((i4 - i7 > f218X[i9] && i4 - i7 < f218X[i9] + 30) || ((i4 - i7) + f120v[i2] > f218X[i9] && (i4 - i7) + f120v[i2] < f218X[i9] + 30))) && (i3 - i6 == f217W[i9] || ((i3 - i6 > f217W[i9] && i3 - i6 < f217W[i9] + 30) || ((i3 - i6) + f120v[i2] > f217W[i9] && (i3 - i6) + f120v[i2] < f217W[i9] + 30)))))) {
                    f136j[i2] = false;
                }
                if (!f129c[i2] && f115q[i2] + f120v[i2] == f219Y[i9] && ((f114p[i2] == f218X[i9] || ((f114p[i2] > f218X[i9] && f114p[i2] < f218X[i9] + 30) || (f114p[i2] + f120v[i2] > f218X[i9] && f114p[i2] + f120v[i2] < f218X[i9] + 30))) && (f113o[i2] == f217W[i9] || ((f113o[i2] > f217W[i9] && f113o[i2] < f217W[i9] + 30) || (f113o[i2] + f120v[i2] > f217W[i9] && f113o[i2] + f120v[i2] < f217W[i9] + 30))))) {
                    f129c[i2] = true;
                }
                if (!f137k[i2] && ((f114p[i2] == f218X[i9] || ((f114p[i2] > f218X[i9] && f114p[i2] < f218X[i9] + 30) || (f114p[i2] + f120v[i2] > f218X[i9] && f114p[i2] + f120v[i2] < f218X[i9] + 30))) && ((f113o[i2] == f217W[i9] || ((f113o[i2] > f217W[i9] && f113o[i2] < f217W[i9] + 30) || (f113o[i2] + f120v[i2] > f217W[i9] && f113o[i2] + f120v[i2] < f217W[i9] + 30))) && f219Y[i9] + 30 == f115q[i2]))) {
                    f137k[i2] = true;
                }
            }
        }
    }

    static void b(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        for (int i9 = 0; i9 < f198b; i9++) {
            int i10 = (f177n[i9] - f113o[i2]) / 30;
            int i11 = (f178o[i9] - f114p[i2]) / 30;
            int i12 = (f179p[i9] - f115q[i2]) / 30;
            if ((i10 * i10) + (i11 * i11) + (i12 * i12) < 6) {
                if (f132f[i2] && (((f115q[i2] + i8 >= f179p[i9] - 30 && f115q[i2] + i8 < f179p[i9]) || (f115q[i2] + i8 + f120v[i2] > f179p[i9] - 30 && f115q[i2] + i8 + f120v[i2] < f179p[i9])) && i4 + i7 + f120v[i2] > f178o[i9] && i4 + i7 < f178o[i9] + 30 && i3 + i6 + f120v[i2] > f177n[i9] && i3 + i6 < f177n[i9] + 30)) {
                    f132f[i2] = false;
                    if (f115q[i2] >= f179p[i9] - 30 && f115q[i2] + f120v[i2] <= f179p[i9] && ((i6 > 0 && i3 + f120v[i2] == f177n[i9]) || ((i6 < 0 && i3 == f177n[i9] + 30) || ((i7 > 0 && i4 + f120v[i2] == f178o[i9]) || (i7 < 0 && i4 == f178o[i9] + 30))))) {
                        f133g[i2] = true;
                        f134h[i2] = true;
                        f138l[i2] = true;
                    }
                }
                if (f136j[i2] && ((i6 != 0 || i7 != 0) && f115q[i2] >= f179p[i9] - 30 && f115q[i2] + f120v[i2] <= f179p[i9] && (i4 - i7) + f120v[i2] > f178o[i9] && i4 - i7 < f178o[i9] + 30 && (i3 - i6) + f120v[i2] > f177n[i9] && i3 - i6 < f177n[i9] + 30)) {
                    f136j[i2] = false;
                }
                if (!f129c[i2] && f115q[i2] + f120v[i2] == f179p[i9] - 30 && f114p[i2] + f120v[i2] > f178o[i9] && f114p[i2] < f178o[i9] + 30 && f113o[i2] + f120v[i2] > f177n[i9] && f113o[i2] < f177n[i9] + 30) {
                    f129c[i2] = true;
                }
                if (!f130d[i2] && f115q[i2] + f120v[i2] == f179p[i9] - 30 && i4 + i7 + f120v[i2] > f178o[i9] && i4 + i7 < f178o[i9] + 30 && i3 + i6 + f120v[i2] > f177n[i9] && i3 + i6 < f177n[i9] + 30) {
                    f130d[i2] = true;
                    if ((i6 > 0 && i3 + f120v[i2] == f177n[i9]) || ((i6 < 0 && i3 == f177n[i9] + 30) || ((i7 > 0 && i4 + f120v[i2] == f178o[i9]) || (i7 < 0 && i4 == f178o[i9] + 30)))) {
                        f133g[i2] = true;
                        f134h[i2] = true;
                    }
                }
                if (!f137k[i2] && f114p[i2] + f120v[i2] > f178o[i9] && f114p[i2] < f178o[i9] + 30 && f113o[i2] + f120v[i2] > f177n[i9] && f113o[i2] < f177n[i9] + 30 && f179p[i9] == f115q[i2]) {
                    f137k[i2] = true;
                }
            }
        }
    }

    static void c(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        cl = i3 / 30;
        cm = i4 / 30;
        cn = i5;
        if (cn % 30 != 0) {
            cn += 30 - (cn % 30);
        }
        cn /= 30;
        co = i3 % f120v[i2];
        cp = i4 % f120v[i2];
        cq = i5 % f120v[i2];
        cr = (i3 - i6) / 30;
        cs = (i4 - i7) / 30;
        ct = (i5 - i8) / 30;
        cu = (i3 + i6) / 30;
        cv = (i4 + i7) / 30;
        cw = (i5 + i8) / 30;
        cx = i5 + f120v[i2];
        if (cx % 30 != 0) {
            cx += 30 - (cx % 30);
        }
        cx /= 30;
        cy = i5 + (2 * f120v[i2]);
        if (cy % 30 != 0) {
            cy += 30 - (cy % 30);
        }
        cy /= 30;
        f129c[i2] = false;
        f130d[i2] = false;
        f131e[i2] = false;
        f132f[i2] = false;
        f133g[i2] = false;
        f134h[i2] = false;
        f135i[i2] = false;
        f136j[i2] = false;
        f137k[i2] = false;
        f141o[i2] = false;
        f142p[i2] = false;
        cz = cu + (cv * f302e);
        cA = cr + (cs * f302e);
        cB = cl + (cm * f302e);
    }

    static void d(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (cu >= f302e || cv >= f303f || cu < 0 || cv < 0) {
            f141o[i2] = true;
        }
        if (cr >= f302e || cs >= f303f || cr < 0 || cs < 0) {
            f142p[i2] = true;
        }
    }

    static void e(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        c(i2, i3, i4, i5, i6, i7, i8);
        d(i2, i3, i4, i5, i6, i7, i8);
        if ((cx <= f308f || cn <= f308f) && !f141o[i2]) {
            f132f[i2] = b(cx, i3 + i6, i4 + i7, f120v[i2] - 1);
            if (f115q[i2] % f120v[i2] != 0 && cn <= f308f && !b(cn, i3 + i6, i4 + i7, f120v[i2] - 1)) {
                f132f[i2] = false;
            }
        } else {
            f132f[i2] = true;
        }
        if (co != 0 || cp != 0 || cx > f308f || f142p[i2]) {
            f136j[i2] = true;
        } else {
            if (((cx <= 0 || cx > f308f || cA < 0 || cA >= f302e * f303f) ? (byte) 0 : f309g[cx][cA]) == 0) {
                f136j[i2] = true;
            }
        }
        if (co == 0 && cp == 0 && cy <= f308f && !f141o[i2] && !b(cy, i3 + i6, i4 + i7, f120v[i2] - 1)) {
            f130d[i2] = true;
        }
        if ((!f132f[i2] || f130d[i2]) && f115q[i2] % f120v[i2] == 0 && f113o[i2] % f120v[i2] == 0 && f114p[i2] % f120v[i2] == 0) {
            f133g[i2] = true;
        }
        if (!b(cy, i3 - i6, i4 - i7, f120v[i2] - 1)) {
            f131e[i2] = true;
        }
        if (!b(cy, i3, i4, f120v[i2] - 1)) {
            f129c[i2] = true;
        }
        if (!b(cn, f113o[i2], f114p[i2], f120v[i2] - 1)) {
            f137k[i2] = true;
        }
        a(i2, i3, i4, i5, i6, i7, i8);
        b(i2, i3, i4, i5, i6, i7, i8);
    }

    static void k(int i2) {
        if (f350aR[i2] != 0) {
            return;
        }
        if (f346aN[i2] == 1) {
            m45a(i2, 0, (-f120v[i2]) * f347aO[i2], 0, 1, f347aO[i2], 0);
        } else if (f346aN[i2] == 2) {
            m45a(i2, f120v[i2] * f347aO[i2], 0, 0, 2, f347aO[i2], 0);
        }
    }

    static void l(int i2) {
        if (f350aR[i2] != 5) {
            return;
        }
        if (f340aH[i2] == 1) {
            m45a(i2, 0, (-f120v[i2]) * f341aI[i2], 0, 1, f341aI[i2], 0);
        } else if (f340aH[i2] == 2) {
            m45a(i2, f120v[i2] * f341aI[i2], 0, 0, 2, f341aI[i2], 0);
        }
    }

    static void m(int i2) {
        short s2 = f107d[i2];
        short s3 = f105b[i2];
        if (s2 >= 0 && s2 < (f292j[0][s3] / 2) - 1) {
            f334aB[i2] = f334aB[i2] - bh;
        } else {
            if (s3 == 0 || s2 < (f292j[0][s3] / 2) - 1) {
                return;
            }
            f334aB[i2] = f334aB[i2] + bh;
        }
    }

    static void n(int i2) {
        int i3 = bh;
        boolean z2 = false;
        if (f139m[i2]) {
            int i4 = f113o[i2];
            int i5 = f114p[i2];
            if (f348aP[i2] == 1 && f349aQ[i2] == 1) {
                i5 = f114p[i2] - f120v[i2];
            } else if (f348aP[i2] == 1 && f349aQ[i2] == -1) {
                i5 = f114p[i2] + f120v[i2];
            } else if (f348aP[i2] == 2 && f349aQ[i2] == 1) {
                i4 = f113o[i2] + f120v[i2];
            } else if (f348aP[i2] == 2 && f349aQ[i2] == -1) {
                i4 = f113o[i2] - f120v[i2];
            }
            if (f138l[i2]) {
                z2 = true;
            } else {
                if (((f112n[i2] + 2 <= 0 || f112n[i2] + 2 > f308f || (i4 / 30) + ((i5 / 30) * f302e) < 0 || (i4 / 30) + ((i5 / 30) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2] + 2][(i4 / 30) + ((i5 / 30) * f302e)]) > 0) {
                    z2 = true;
                }
            }
        }
        if (!f139m[i2] || (f139m[i2] && !z2)) {
            if (f140n[i2]) {
                z2 = true;
            } else if (f113o[i2] % f120v[i2] == 0 && f114p[i2] % f120v[i2] == 0) {
                if (f348aP[i2] == 1 && f349aQ[i2] == 1) {
                    if (((f112n[i2] + 1 <= 0 || f112n[i2] + 1 > f308f || f110l[i2] + ((f111m[i2] - 1) * f302e) < 0 || f110l[i2] + ((f111m[i2] - 1) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2] + 1][f110l[i2] + ((f111m[i2] - 1) * f302e)]) == 0) {
                        if (((f112n[i2] + 2 <= 0 || f112n[i2] + 2 > f308f || f110l[i2] + ((f111m[i2] - 1) * f302e) < 0 || f110l[i2] + ((f111m[i2] - 1) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2] + 2][f110l[i2] + ((f111m[i2] - 1) * f302e)]) != 0) {
                            z2 = true;
                        }
                    } else {
                        z2 = true;
                    }
                } else if (f348aP[i2] == 1 && f349aQ[i2] == -1) {
                    if (((f112n[i2] + 1 <= 0 || f112n[i2] + 1 > f308f || f110l[i2] + ((f111m[i2] + 1) * f302e) < 0 || f110l[i2] + ((f111m[i2] + 1) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2] + 1][f110l[i2] + ((f111m[i2] + 1) * f302e)]) == 0) {
                        if (((f112n[i2] + 2 <= 0 || f112n[i2] + 2 > f308f || f110l[i2] + ((f111m[i2] + 1) * f302e) < 0 || f110l[i2] + ((f111m[i2] + 1) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2] + 2][f110l[i2] + ((f111m[i2] + 1) * f302e)]) != 0) {
                            z2 = true;
                        }
                    } else {
                        z2 = true;
                    }
                } else if (f348aP[i2] == 2 && f349aQ[i2] == 1) {
                    if (((f112n[i2] + 1 <= 0 || f112n[i2] + 1 > f308f || (f110l[i2] + 1) + (f111m[i2] * f302e) < 0 || (f110l[i2] + 1) + (f111m[i2] * f302e) >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2] + 1][f110l[i2] + 1 + (f111m[i2] * f302e)]) == 0) {
                        if (((f112n[i2] + 2 <= 0 || f112n[i2] + 2 > f308f || (f110l[i2] + 1) + (f111m[i2] * f302e) < 0 || (f110l[i2] + 1) + (f111m[i2] * f302e) >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2] + 2][f110l[i2] + 1 + (f111m[i2] * f302e)]) != 0) {
                            z2 = true;
                        }
                    } else {
                        z2 = true;
                    }
                } else if (f348aP[i2] == 2 && f349aQ[i2] == -1) {
                    if (((f112n[i2] + 1 <= 0 || f112n[i2] + 1 > f308f || (f110l[i2] - 1) + (f111m[i2] * f302e) < 0 || (f110l[i2] - 1) + (f111m[i2] * f302e) >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2] + 1][(f110l[i2] - 1) + (f111m[i2] * f302e)]) != 0) {
                        z2 = true;
                    } else {
                        if (((f112n[i2] + 2 <= 0 || f112n[i2] + 2 > f308f || (f110l[i2] - 1) + (f111m[i2] * f302e) < 0 || (f110l[i2] - 1) + (f111m[i2] * f302e) >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2] + 2][(f110l[i2] - 1) + (f111m[i2] * f302e)]) != 0) {
                            z2 = true;
                        }
                    }
                }
            }
        }
        if (!z2) {
            short s2 = f105b[i2];
            short s3 = f107d[i2];
            short s4 = f292j[0][s2];
            i3 = s3 > s4 / 2 ? i3 * 10 : s3 > s4 / 3 ? i3 * 5 : i3 * 3;
        }
        if (f107d[i2] >= 0 || f346aN[i2] == 0) {
            if (f405j == 1 && f70l && f406J && !EdgeConfig.J) {
                int[] iArr = f334aB;
                iArr[i2] = iArr[i2] - (i3 / 2);
            } else {
                int[] iArr2 = f334aB;
                iArr2[i2] = iArr2[i2] - i3;
            }
        }
    }

    static void o(int i2) {
        J(i2);
        n(i2, 0);
        int i3 = f352aT[i2] - f115q[i2];
        if (i3 > 120) {
            i3 = 120;
        }
        int i4 = 20 + ((20 * i3) / 120);
        if (i4 <= 0 || i2 == 1) {
            return;
        }
        CGame.b(i4 / (f122x[i2] == 3 ? 2 : 1));
    }

    static boolean m41b(int i2, int i3) {
        if (f113o[i2] >= 0 && f113o[i2] < f302e * 30 && f114p[i2] >= 0 && f114p[i2] < f303f * 30) {
            if (((i3 <= 0 || i3 > f308f || (f113o[i2] / 30) + ((f114p[i2] / 30) * f302e) < 0 || (f113o[i2] / 30) + ((f114p[i2] / 30) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[i3][(f113o[i2] / 30) + ((f114p[i2] / 30) * f302e)]) > 0) {
                return true;
            }
        }
        if ((f113o[i2] + f120v[i2]) - 1 >= 0 && (f113o[i2] + f120v[i2]) - 1 < f302e * 30 && (f114p[i2] + f120v[i2]) - 1 >= 0 && (f114p[i2] + f120v[i2]) - 1 < f303f * 30) {
            if (((i3 <= 0 || i3 > f308f || (((f113o[i2] + f120v[i2]) - 1) / 30) + ((((f114p[i2] + f120v[i2]) - 1) / 30) * f302e) < 0 || (((f113o[i2] + f120v[i2]) - 1) / 30) + ((((f114p[i2] + f120v[i2]) - 1) / 30) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[i3][(((f113o[i2] + f120v[i2]) - 1) / 30) + ((((f114p[i2] + f120v[i2]) - 1) / 30) * f302e)]) > 0) {
                return true;
            }
        }
        if ((f113o[i2] + f120v[i2]) - 1 >= 0 && (f113o[i2] + f120v[i2]) - 1 < f302e * 30 && f114p[i2] >= 0 && f114p[i2] < f303f * 30) {
            if (((i3 <= 0 || i3 > f308f || (((f113o[i2] + f120v[i2]) - 1) / 30) + ((f114p[i2] / 30) * f302e) < 0 || (((f113o[i2] + f120v[i2]) - 1) / 30) + ((f114p[i2] / 30) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[i3][(((f113o[i2] + f120v[i2]) - 1) / 30) + ((f114p[i2] / 30) * f302e)]) > 0) {
                return true;
            }
        }
        if (f113o[i2] < 0 || f113o[i2] >= f302e * 30 || (f114p[i2] + f120v[i2]) - 1 < 0 || (f114p[i2] + f120v[i2]) - 1 >= f303f * 30) {
            return false;
        }
        return ((i3 <= 0 || i3 > f308f || (f113o[i2] / 30) + ((((f114p[i2] + f120v[i2]) - 1) / 30) * f302e) < 0 || (f113o[i2] / 30) + ((((f114p[i2] + f120v[i2]) - 1) / 30) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[i3][(f113o[i2] / 30) + ((((f114p[i2] + f120v[i2]) - 1) / 30) * f302e)]) > 0;
    }

    static void p(int i2) {
        int[] iArr = f119u;
        iArr[i2] = iArr[i2] - 2;
        if (f119u[i2] >= 30) {
            f119u[i2] = 29;
        } else if (f119u[i2] <= -30) {
            f119u[i2] = -29;
        }
        int i3 = f115q[i2];
        int i4 = f112n[i2];
        boolean z2 = false;
        int[] iArr2 = f115q;
        iArr2[i2] = iArr2[i2] + f119u[i2];
        f112n[i2] = f115q[i2] / 30;
        int i5 = f126z[i2];
        if (!f125b[i2]) {
            if (i4 > f112n[i2] && i4 > 0 && i4 <= f308f && m41b(i2, i4)) {
                f112n[i2] = i4;
                f115q[i2] = f112n[i2] * 30;
                f119u[i2] = 0;
                z2 = true;
            } else if (m38a(i2, f115q[i2] - i3)) {
                f115q[i2] = f179p[f126z[i2]];
                f112n[i2] = f115q[i2] / 30;
                f119u[i2] = 0;
                if (f126z[i2] != i5) {
                    z2 = true;
                }
            } else {
                int iM = m(i2, f115q[i2] - i3);
                if (iM != -1) {
                    f115q[i2] = f219Y[iM] + 30;
                    f112n[i2] = f115q[i2] / 30;
                    f119u[i2] = 0;
                    z2 = true;
                } else {
                    int iL = l(i2, f115q[i2] - i3);
                    if (iL != -1) {
                        f115q[i2] = f205P[iL] + 30;
                        f112n[i2] = f115q[i2] / 30;
                        f119u[i2] = 0;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
            }
        }
        if (z2) {
            o(i2);
        } else if (f115q[i2] > f352aT[i2]) {
            f352aT[i2] = f115q[i2];
        }
    }

    static void q(int i2) {
        if (f350aR[i2] == 1) {
            m(i2);
        } else if (f350aR[i2] == 2) {
            n(i2);
        } else if (f350aR[i2] == 3) {
            p(i2);
        }
    }

    static void r(int i2) {
        if (f348aP[i2] != f346aN[i2]) {
            if (f339aG[i2] == 0) {
                f334aB[i2] = (f334aB[i2] * 80) / 100;
                return;
            }
            return;
        }
        if (i2 == 1) {
            int[] iArr = f335aC;
            iArr[i2] = iArr[i2] + f343aK[1];
        } else if (f122x[i2] == 1) {
            int i3 = 22 - f344aL[i2];
            if (i3 < 0) {
                i3 = 0;
            }
            int i4 = f342aJ[1] + (((f342aJ[0] - f342aJ[1]) * i3) / 22);
            if (f350aR[i2] == 1) {
                f335aC[i2] = f335aC[i2] + f343aK[1] + (((f343aK[0] - f343aK[1]) * i3) / 22);
            }
            if (f405j == 1 && !EdgeConfig.J) {
                int iAbs = (Math.abs(bZ) + Math.abs(bY)) / 2;
                int i5 = iAbs - cd;
                int i6 = (1 + iAbs) - cd;
                if (f350aR[i2] == 2) {
                    if (f70l && f406J) {
                        if (i5 < 4) {
                            f335aC[i2] = (bh / 2) + ((i6 * 64) / 5);
                        } else if (i5 < 8) {
                            f335aC[i2] = (bh / 2) + ((i6 * 128) / 5);
                        } else if (i5 < 12) {
                            f335aC[i2] = (bh / 2) + ((i6 * 256) / 5);
                        } else if (i5 < 16) {
                            f335aC[i2] = (bh / 2) + ((i6 * 256) / 3);
                        } else if (i5 < 16) {
                            f335aC[i2] = bh + ((i6 * 256) / 3);
                        } else {
                            f335aC[i2] = bh + (i6 * 256);
                        }
                    } else if (i5 < 4) {
                        f335aC[i2] = bh + ((i6 * 64) / 4);
                    } else if (i5 < 8) {
                        f335aC[i2] = bh + ((i6 * 128) / 4);
                    } else if (i5 < 12) {
                        f335aC[i2] = bh + ((i6 * 256) / 4);
                    } else if (i5 < 16) {
                        f335aC[i2] = bh + ((i6 * 256) / 3);
                    } else if (i5 < 20) {
                        f335aC[i2] = bh + ((i6 * 256) / 2);
                    } else {
                        f335aC[i2] = bh + (i6 * 256);
                    }
                } else if (i5 < 4) {
                    f335aC[i2] = bh + (i6 * 64);
                } else if (i5 < 8) {
                    f335aC[i2] = bh + (i6 * 128);
                } else {
                    f335aC[i2] = bh + (i6 * 256);
                }
            }
            if (f335aC[i2] > i4) {
                f335aC[i2] = i4;
            }
        } else {
            f335aC[i2] = f342aJ[0] * 2;
        }
        if (f349aQ[i2] == f347aO[i2]) {
            if (f334aB[i2] + f335aC[i2] < 61440) {
                f334aB[i2] = f334aB[i2] + f335aC[i2];
            }
        } else if (f334aB[i2] - f335aC[i2] > -61440) {
            f334aB[i2] = f334aB[i2] - f335aC[i2];
        }
    }

    static int m42d(int i2) {
        f117s[i2] = 0;
        f118t[i2] = 0;
        f119u[i2] = 0;
        f333aA[i2] = 0;
        f334aB[i2] = 0;
        f339aG[i2] = 0;
        n(i2, 0);
        m61n(i2, 0);
        if (i2 != 0 || !f70l) {
            return 0;
        }
        m();
        return 0;
    }

    static int m43e(int i2) {
        int i3 = f333aA[i2] >> 12;
        if (i2 == 0 && f70l && f350aR[i2] != 2) {
            m();
        }
        int iM45a = f334aB[i2] > 61440 ? i3 >= 2 * f292j[0][f105b[i2]] ? 1 : i3 % f292j[0][f105b[i2]] : 0;
        if (i2 == 0 && bg <= 0) {
            int[] iArr = f344aL;
            iArr[i2] = iArr[i2] + 1;
        }
        int[] iArr2 = f345aM;
        iArr2[i2] = iArr2[i2] + 1;
        if (f351aS[i2] == 2 && f350aR[i2] != 2) {
            int[] iArr3 = f334aB;
            iArr3[i2] = iArr3[i2] / 6;
        } else if (f350aR[i2] != 2) {
            f334aB[i2] = f334aB[i2] / 10;
        }
        int[] iArr4 = f113o;
        iArr4[i2] = iArr4[i2] + f117s[i2];
        int[] iArr5 = f114p;
        iArr5[i2] = iArr5[i2] + f118t[i2];
        int[] iArr6 = f115q;
        iArr6[i2] = iArr6[i2] + f119u[i2];
        f110l[i2] = f113o[i2] / 30;
        f111m[i2] = f114p[i2] / 30;
        f116r[i2] = f112n[i2];
        f112n[i2] = f115q[i2] / 30;
        J(i2);
        if (i2 != 1 && f119u[i2] == 0
                && ((f112n[i2] > 0 && f112n[i2] <= f308f && f113o[i2] >= 0 && f110l[i2] < f302e && f114p[i2] >= 0 && f111m[i2] < f303f
                        && (((f112n[i2] <= 0 || f112n[i2] > f308f || f110l[i2] + (f111m[i2] * f302e) < 0 || f110l[i2] + (f111m[i2] * f302e) >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2]][f110l[i2] + (f111m[i2] * f302e)]) != 0))
                        || m38a(0, 0) || m(0, 0) != -1 || l(0, 0) != -1)) {
            CGame.b(f122x[i2] == 3 ? 12 : 20);
        }
        f117s[i2] = 0;
        f118t[i2] = 0;
        f119u[i2] = 0;
        if (f348aP[i2] == 1) {
            iM45a = m45a(i2, 0, (-f120v[i2]) * f349aQ[i2], 0, 1, f349aQ[i2], iM45a);
        } else if (f348aP[i2] == 2) {
            iM45a = m45a(i2, f120v[i2] * f349aQ[i2], 0, 0, 2, f349aQ[i2], iM45a);
        }
        if (iM45a == 0 && f351aS[i2] == 2 && f350aR[i2] == 1) {
            iM45a = 1;
        }
        f333aA[i2] = iM45a << 12;
        return iM45a;
    }

    static void s(int i2) {
        if (i2 == 0) {
            bg--;
        }
        if (f350aR[i2] == 1 || f350aR[i2] == 2) {
            if (f339aG[i2] > 0) {
                int[] iArr = f334aB;
                iArr[i2] = iArr[i2] + f339aG[i2];
            }
            r(i2);
            int[] iArr2 = f333aA;
            iArr2[i2] = iArr2[i2] + f334aB[i2];
            int iM43e = f333aA[i2] >> 12;
            if (f350aR[i2] == 1 || f350aR[i2] == 2) {
                if (f333aA[i2] <= 0) {
                    if (f350aR[i2] == 2 && f143e[i2] == -1) {
                        m59g(i2);
                    }
                    iM43e = m42d(i2);
                } else if (f292j[0][f105b[i2]] > 1 && iM43e >= f292j[0][f105b[i2]]) {
                    iM43e = m43e(i2);
                }
            }
            int i3 = iM43e % f292j[0][f105b[i2]];
            m37g(i2, i3);
            f107d[i2] = (short) i3;
        } else if (f350aR[i2] == 3) {
            f334aB[i2] = (f334aB[i2] * 100) / 100;
        } else {
            f334aB[i2] = 0;
        }
        if (f339aG[i2] > 0) {
            f339aG[i2] = (f339aG[i2] * 3276) >> 12;
        }
    }

    static void e(int i2, int i3, int i4) {
        if (i3 == 1) {
            if (i4 > 0) {
                m62b(i2, 5, 1);
            } else {
                m62b(i2, 6, 1);
            }
        } else if (i3 == 2) {
            if (i4 > 0) {
                m62b(i2, 8, 1);
            } else {
                m62b(i2, 7, 1);
            }
        }
        n(i2, 2);
    }

    static void f(int i2, int i3, int i4) {
        if (i3 == 1) {
            if (i4 > 0) {
                m62b(i2, 1, 1);
            } else {
                m62b(i2, 2, 1);
            }
        } else if (i3 == 2) {
            if (i4 > 0) {
                m62b(i2, 4, 1);
            } else {
                m62b(i2, 3, 1);
            }
        }
        n(i2, 1);
    }

    static void t(int i2) {
        for (int i3 = 0; i3 < aB; i3++) {
            if (f205P[i3] / 30 == f112n[i2] + 1 && f203N[i3] <= f113o[i2] + f120v[i2] && f203N[i3] + 30 >= f113o[i2] && f204O[i3] <= f114p[i2] + f120v[i2] && f204O[i3] + 30 >= f114p[i2]) {
                f207R[i3] = 1;
                return;
            }
        }
    }

    static void m44a(int i2, int i3, int i4, int i5, int i6) {
        int i7 = ((f113o[i2] + i3) / 30) + (((f114p[i2] + i4) / 30) * f302e);
        byte tile = (f112n[i2] + 1 <= 0 || f112n[i2] + 1 > f308f || i7 < 0 || i7 >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2] + 1][i7];
        if (tile == 8 || tile == 13) {
            t(i2);
        }
        if (f134h[i2]) {
            f139m[i2] = true;
        } else {
            f126z[i2] = -1;
            f139m[i2] = false;
        }
        if (f135i[i2]) {
            f140n[i2] = true;
        } else {
            f140n[i2] = false;
        }
        e(i2, i5, i6);
        f348aP[i2] = i5;
        f349aQ[i2] = i6;
        f117s[i2] = 0;
        f118t[i2] = 0;
        f119u[i2] = 30 / (f121w[i2] >> 12);
    }

    static void u(int i2) {
        n(i2, 0);
        m61n(i2, 0);
        f348aP[i2] = 0;
        f334aB[i2] = 0;
        f117s[i2] = 0;
        f118t[i2] = 0;
        f119u[i2] = 0;
    }

    static int m45a(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        e(i2, f113o[i2], f114p[i2], f115q[i2], i3, i4, i5);
        if (f132f[i2] && !f130d[i2] && !f129c[i2]) {
            f(i2, i6, i7);
            f348aP[i2] = i6;
            f349aQ[i2] = i7;
            f117s[i2] = i3;
            f118t[i2] = i4;
            f119u[i2] = i5;
            return i8;
        }
        if ((f126z[i2] == -1 || f182s[f126z[i2]] <= 0) && ((f130d[i2] || !f132f[i2]) && !f131e[i2] && f133g[i2] && !f129c[i2] && f136j[i2] && (f137k[i2] || (f121w[i2] >> 12) > 1))) {
            m44a(i2, i3, i4, i6, i7);
            return i8;
        }
        u(i2);
        return 0;
    }

    static boolean m46b(int i2) {
        if (f112n[i2] <= 0 || f112n[i2] > f308f || f113o[i2] < 0 || f110l[i2] >= f302e || f114p[i2] < 0 || f111m[i2] >= f303f || f115q[i2] % 30 != 0) {
            return false;
        }
        if (((f112n[i2] <= 0 || f112n[i2] > f308f || (f113o[i2] / 30) + ((f114p[i2] / 30) * f302e) < 0 || (f113o[i2] / 30) + ((f114p[i2] / 30) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2]][(f113o[i2] / 30) + ((f114p[i2] / 30) * f302e)]) > 0) {
            return true;
        }
        if (((f112n[i2] <= 0 || f112n[i2] > f308f || (((f113o[i2] + f120v[i2]) - 1) / 30) + ((((f114p[i2] + f120v[i2]) - 1) / 30) * f302e) < 0 || (((f113o[i2] + f120v[i2]) - 1) / 30) + ((((f114p[i2] + f120v[i2]) - 1) / 30) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2]][(((f113o[i2] + f120v[i2]) - 1) / 30) + ((((f114p[i2] + f120v[i2]) - 1) / 30) * f302e)]) > 0) {
            return true;
        }
        if (((f112n[i2] <= 0 || f112n[i2] > f308f || (((f113o[i2] + f120v[i2]) - 1) / 30) + ((f114p[i2] / 30) * f302e) < 0 || (((f113o[i2] + f120v[i2]) - 1) / 30) + ((f114p[i2] / 30) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2]][(((f113o[i2] + f120v[i2]) - 1) / 30) + ((f114p[i2] / 30) * f302e)]) > 0) {
            return true;
        }
        return ((f112n[i2] <= 0 || f112n[i2] > f308f || (f113o[i2] / 30) + ((((f114p[i2] + f120v[i2]) - 1) / 30) * f302e) < 0 || (f113o[i2] / 30) + ((((f114p[i2] + f120v[i2]) - 1) / 30) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2]][(f113o[i2] / 30) + ((((f114p[i2] + f120v[i2]) - 1) / 30) * f302e)]) > 0;
    }

    static void v(int i2) {
        if (f350aR[i2] != 3 && f350aR[i2] != 2 && (f350aR[i2] != 1 || f351aS[i2] != 2)) {
            if (f107d[i2] == 0
                    && (f113o[i2] % f120v[i2] != 0
                            || f114p[i2] % f120v[i2] != 0
                            || f115q[i2] % 30 != 0
                            || f112n[i2] <= 0
                            || f113o[i2] < 0
                            || f114p[i2] < 0
                            || f110l[i2] >= f302e
                            || f111m[i2] >= f303f
                            || (((f112n[i2] <= 0 || f112n[i2] > f308f || f110l[i2] + (f111m[i2] * f302e) < 0 || f110l[i2] + (f111m[i2] * f302e) >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2]][f110l[i2] + (f111m[i2] * f302e)]) <= 0))) {
                if (l(i2, 0) == -1 && !m38a(i2, 0) && m(i2, 0) == -1) {
                    if (m46b(i2)) {
                        f124a[i2] = true;
                    } else {
                        n(i2, 3);
                        f119u[i2] = 0;
                        f348aP[i2] = 0;
                        f117s[i2] = 0;
                        f118t[i2] = 0;
                        if (i2 == 0 && f70l) {
                            m();
                        }
                        f352aT[i2] = f115q[i2];
                        if (f405j == 0 && f351aS[i2] == 2 && !EdgeConfig.J) {
                            f346aN[i2] = 0;
                        }
                    }
                }
            } else {
                m38a(i2, 0);
            }
        }
    }

    static void w(int i2) {
        boolean z2 = false;
        short s2 = f105b[i2];
        short s3 = f107d[i2];
        short s4 = f292j[0][s2];
        if (f126z[i2] != -1 || s3 > s4 / 2) {
            if (f126z[i2] == -1 || s3 > s4 / 4) {
                int i3 = ((f113o[i2] + f117s[i2]) / 30) + (((f114p[i2] + f118t[i2]) / 30) * f302e);
                if (f112n[i2] <= 0 || f112n[i2] > f308f) {
                    return;
                }
                if (((f112n[i2] <= 0 || f112n[i2] > f308f || i3 < 0 || i3 >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2]][i3]) > 0) {
                    return;
                }
                for (int i4 = 0; i4 < f198b; i4++) {
                    if (i4 != f126z[i2] && f179p[i4] == f115q[i2]) {
                        int i5 = f113o[i2] + f117s[i2];
                        int i6 = f114p[i2] + f118t[i2];
                        if (i5 == f177n[i4]) {
                            if (f181r[i4] >= 0) {
                                if (i6 >= f178o[i4] && i6 <= f178o[i4] + f181r[i4]) {
                                    f126z[i2] = i4;
                                    z2 = true;
                                }
                            } else if (f181r[i4] < 0 && i6 <= f178o[i4] && i6 >= f178o[i4] + f181r[i4]) {
                                f126z[i2] = i4;
                                z2 = true;
                            }
                        } else if (i6 == f178o[i4]) {
                            if (f180q[i4] >= 0) {
                                if (i5 >= f177n[i4] && i5 <= f177n[i4] + f180q[i4]) {
                                    f126z[i2] = i4;
                                    z2 = true;
                                }
                            } else if (f180q[i4] < 0 && i5 <= f177n[i4] && i5 >= f177n[i4] + f180q[i4]) {
                                f126z[i2] = i4;
                                z2 = true;
                            }
                        }
                        if (z2) {
                            return;
                        }
                    }
                }
            }
        }
    }

    static void x(int i2) {
        boolean z2 = false;
        int i3 = f113o[i2];
        int i4 = f114p[i2];
        if (f348aP[i2] == 1 && f349aQ[i2] == 1) {
            i4 = f114p[i2] - f120v[i2];
        } else if (f348aP[i2] == 1 && f349aQ[i2] == -1) {
            i4 = f114p[i2] + f120v[i2];
        } else if (f348aP[i2] == 2 && f349aQ[i2] == 1) {
            i3 = f113o[i2] + f120v[i2];
        } else if (f348aP[i2] == 2 && f349aQ[i2] == -1) {
            i3 = f113o[i2] - f120v[i2];
        }
        f138l[i2] = false;
        for (int i5 = 0; i5 < f198b; i5++) {
            if ((f350aR[i2] == 2 && f115q[i2] + f120v[i2] >= f179p[i5] - 30 && f115q[i2] + f120v[i2] <= f179p[i5]) || (f350aR[i2] == 1 && f351aS[i2] == 2 && f115q[i2] == f179p[i5])) {
                if (!f138l[i2] && i3 + f120v[i2] > f177n[i5] + f180q[i5] && i3 < f177n[i5] + f180q[i5] + 30 && i4 + f120v[i2] > f178o[i5] + f181r[i5] && i4 < f178o[i5] + f181r[i5] + 30) {
                    f138l[i2] = true;
                }
                if (i5 == f126z[i2]) {
                    continue;
                } else {
                    if (i3 < f177n[i5] || i3 + f120v[i2] > f177n[i5] + 30) {
                        if (i4 >= f178o[i5] && i4 + f120v[i2] <= f178o[i5] + 30) {
                            if (f180q[i5] >= 0) {
                                if (i3 >= f177n[i5] && i3 + f120v[i2] <= f177n[i5] + f180q[i5] + 30) {
                                    f126z[i2] = i5;
                                    z2 = true;
                                }
                            } else if (f180q[i5] < 0 && i3 + f120v[i2] <= f177n[i5] + 30 && i3 >= f177n[i5] + f180q[i5]) {
                                f126z[i2] = i5;
                                z2 = true;
                            }
                        }
                    } else if (f181r[i5] >= 0) {
                        if (i4 >= f178o[i5] && i4 + f120v[i2] <= f178o[i5] + f181r[i5] + 30) {
                            f126z[i2] = i5;
                            z2 = true;
                        }
                    } else if (f181r[i5] < 0 && i4 + f120v[i2] <= f178o[i5] + 30 && i4 >= f178o[i5] + f181r[i5]) {
                        f126z[i2] = i5;
                        z2 = true;
                    }
                    if (z2) {
                        f138l[i2] = true;
                        return;
                    }
                }
            }
        }
    }

    static void y(int i2) {
        if (f350aR[i2] == 1 && f351aS[i2] != 2) {
            w(i2);
        } else if (f350aR[i2] == 2 || (f350aR[i2] == 1 && f351aS[i2] == 2)) {
            x(i2);
        }
    }

    static boolean m47a(int i2, int i3, int i4, int i5, int i6) {
        int i7 = i2 / 18;
        int i8 = i3 / 11;
        if (i6 > f308f) {
            return false;
        }
        for (int i9 = i8; i9 <= i8 + 1; i9++) {
            int i10 = (i7 / f311g) + ((i9 / f311g) * f306i);
            if (((f310E[i10 / 8] >> (8 - ((i10 % 8) + 1))) & 1) == 1) {
                int i11 = (i7 % f311g) + ((i9 % f311g) * f311g);
                int i12 = (f301f[i10][i11] >> 4) & 15;
                int i13 = f301f[i10][i11] & 15;
                if (i9 == i8 + 1 && i12 >= i6) {
                    int i14 = f299d[i10][i11 * 2] + 1;
                    if (i5 < f300e[i10][i11 * 2] + 1 && i4 < i14) {
                        return false;
                    }
                }
                if (i9 == i8 && i13 >= i6) {
                    int i15 = f299d[i10][(i11 * 2) + 1] + 1;
                    if (i5 < f300e[i10][(i11 * 2) + 1] + 1 && i4 < i15) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    static void z(int i2) {
        if (f112n[i2] > 0 && f113o[i2] % f120v[i2] == 0 && f114p[i2] % f120v[i2] == 0) {
            if (f107d[i2] == 0 && f350aR[i2] == 1) {
                return;
            }
            int i3 = f110l[i2];
            int i4 = f111m[i2];
            boolean z2 = false;
            boolean z3 = false;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            boolean z4 = false;
            boolean z5 = false;
            if (f350aR[i2] == 1 && f117s[i2] > 0 && f118t[i2] == 0) {
                i3 += f117s[i2] / 30;
                z2 = true;
                i5 = f112n[i2] - 1;
                i6 = 1;
                i7 = 0;
            } else if (f350aR[i2] == 1 && f117s[i2] == 0 && f118t[i2] > 0) {
                i4 += f118t[i2] / 30;
                z3 = true;
                i5 = f112n[i2] - 1;
                i6 = 0;
                i7 = 1;
            } else if (f351aS[i2] == 2 && f350aR[i2] == 1 && f117s[i2] < 0 && f118t[i2] == 0) {
                z2 = true;
                i5 = f112n[i2] - 1;
                i6 = 0;
                i7 = 0;
            } else if (f351aS[i2] == 2 && f350aR[i2] == 1 && f117s[i2] == 0 && f118t[i2] < 0) {
                z3 = true;
                i5 = f112n[i2] - 1;
                i6 = 0;
                i7 = 0;
            } else if (f350aR[i2] == 3 || f350aR[i2] == 2 || f350aR[i2] == 0) {
                z2 = true;
                z3 = true;
                i5 = f112n[i2];
                i6 = 0;
                i7 = 0;
            }
            if (z2) {
                for (int i8 = i5; i8 >= 0; i8--) {
                    if (i8 + 1 <= f308f) {
                        if (i6 == 0) {
                            if (((i8 + 1 <= 0 || i8 + 1 > f308f || (f110l[i2] - 1) + (f111m[i2] * f302e) < 0 || (f110l[i2] - 1) + (f111m[i2] * f302e) >= f302e * f303f) ? (byte) 0 : f309g[i8 + 1][(f110l[i2] - 1) + (f111m[i2] * f302e)]) == 0) {
                                if (z4) {
                                    break;
                                }
                            }
                        }
                        if (((i8 + 1 <= 0 || i8 + 1 > f308f || i3 + (i4 * f302e) < 0 || i3 + (i4 * f302e) >= f302e * f303f) ? (byte) 0 : f309g[i8 + 1][i3 + (i4 * f302e)]) != 0) {
                            break;
                        }
                        if (f117s[i2] > 0) {
                            if (((i8 + 1 <= 0 || i8 + 1 > f308f || f110l[i2] + (f111m[i2] * f302e) < 0 || f110l[i2] + (f111m[i2] * f302e) >= f302e * f303f) ? (byte) 0 : f309g[i8 + 1][f110l[i2] + (f111m[i2] * f302e)]) == 0) {
                                break;
                            }
                        }
                        z4 = true;
                        int i9 = ((f110l[i2] - f111m[i2]) + f312k) * 18;
                        int i10 = ((f110l[i2] + f111m[i2] + f313l + i6) * 11) + ((f308f - (i8 + 1)) * 22) + 1;
                        if (m47a(i9 + (i6 * 18), i10, f110l[i2] + i6, f111m[i2], i8 + 1) && f290d < 119) {
                            f276J[f290d] = (short) (2 + aN);
                            f273G[f290d] = (short) ((16 - (i8 * 2)) - 2);
                            f274H[f290d] = f290d;
                            f275I[f290d] = 3;
                            f277K[f290d] = (short) ((f113o[i2] + (i6 * 30)) - 1);
                            f278L[f290d] = (short) f114p[i2];
                            f279M[f290d] = (short) ((i8 * 30) - 1);
                            f280N[f290d] = 1;
                            f281O[f290d] = 30;
                            f282P[f290d] = 30;
                            f284Q[f290d] = (short) (i9 + (i6 * 18));
                            f285R[f290d] = (short) i10;
                            f288U[f290d] = 18;
                            f289V[f290d] = 22;
                            f290d = (short) (f290d + 1);
                        }
                        if (m47a(i9 + (i6 * 18), i10 + 11, f110l[i2] + i6, f111m[i2], i8 + 1) && f290d < 119) {
                            f276J[f290d] = (short) (2 + aN);
                            f273G[f290d] = (short) ((16 - (i8 * 2)) - 1);
                            f274H[f290d] = f290d;
                            f275I[f290d] = 3;
                            f277K[f290d] = (short) ((f113o[i2] + (i6 * 30)) - 1);
                            f278L[f290d] = (short) f114p[i2];
                            f279M[f290d] = (short) ((i8 * 30) - 2);
                            f280N[f290d] = 1;
                            f281O[f290d] = 30;
                            f282P[f290d] = 30;
                            f284Q[f290d] = (short) (i9 + (i6 * 18));
                            f285R[f290d] = (short) (i10 + 11);
                            f288U[f290d] = 18;
                            f289V[f290d] = 22;
                            f290d = (short) (f290d + 1);
                        }
                    }
                }
            }
            if (z3) {
                for (int i11 = i5; i11 >= 0; i11--) {
                    if (i11 + 1 <= f308f) {
                        if (i7 != 0) {
                            z5 = true;
                            if (((i11 + 1 <= 0 || i11 + 1 > f308f || i3 + (i4 * f302e) < 0 || i3 + (i4 * f302e) >= f302e * f303f) ? (byte) 0 : f309g[i11 + 1][i3 + (i4 * f302e)]) != 0) {
                                return;
                            }
                            if (f118t[i2] > 0) {
                                if (((i11 + 1 <= 0 || i11 + 1 > f308f || f110l[i2] + (f111m[i2] * f302e) < 0 || f110l[i2] + (f111m[i2] * f302e) >= f302e * f303f) ? (byte) 0 : f309g[i11 + 1][f110l[i2] + (f111m[i2] * f302e)]) == 0) {
                                    return;
                                }
                            }
                            int i12 = ((f110l[i2] - f111m[i2]) + f312k) * 18;
                            int i13 = ((f110l[i2] + f111m[i2] + f313l + i7) * 11) + ((f308f - (i11 + 1)) * 22) + 1;
                            if (m47a(i12 - ((i7 - 1) * 18), i13, f110l[i2], f111m[i2] + i7, i11 + 1) && f290d < 119) {
                                f276J[f290d] = (short) (2 + aN);
                                f273G[f290d] = (short) ((8 - (i11 * 2)) - 2);
                                f274H[f290d] = f290d;
                                f275I[f290d] = 3;
                                f277K[f290d] = (short) f113o[i2];
                                f278L[f290d] = (short) ((f114p[i2] + (i7 * 30)) - 1);
                                f279M[f290d] = (short) ((i11 * 30) - 1);
                                f280N[f290d] = 30;
                                f281O[f290d] = 1;
                                f282P[f290d] = 30;
                                f284Q[f290d] = (short) (i12 - ((i7 - 1) * 18));
                                f285R[f290d] = (short) i13;
                                f288U[f290d] = 18;
                                f289V[f290d] = 22;
                                f290d = (short) (f290d + 1);
                            }
                            if (m47a(i12 - ((i7 - 1) * 18), i13 + 11, f110l[i2], f111m[i2] + i7, i11 + 1) && f290d < 119) {
                                f276J[f290d] = (short) (2 + aN);
                                f273G[f290d] = (short) ((8 - (i11 * 2)) - 1);
                                f274H[f290d] = f290d;
                                f275I[f290d] = 3;
                                f277K[f290d] = (short) f113o[i2];
                                f278L[f290d] = (short) ((f114p[i2] + (i7 * 30)) - 1);
                                f279M[f290d] = (short) ((i11 * 30) - 2);
                                f280N[f290d] = 30;
                                f281O[f290d] = 1;
                                f282P[f290d] = 30;
                                f284Q[f290d] = (short) ((i12 - ((i7 - 1) * 18)) + f293b[2 + aN][0][(8 - (i11 * 2)) - 1]);
                                f285R[f290d] = (short) (i13 + 11);
                                f288U[f290d] = 18;
                                f289V[f290d] = 22;
                                f290d = (short) (f290d + 1);
                            }
                        } else if (((i11 + 1 <= 0 || i11 + 1 > f308f || f110l[i2] + ((f111m[i2] - 1) * f302e) < 0 || f110l[i2] + ((f111m[i2] - 1) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[i11 + 1][f110l[i2] + ((f111m[i2] - 1) * f302e)]) == 0) {
                            if (z5) {
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    static void A(int i2) {
        if (f110l[i2] >= 0 && f110l[i2] < f302e && f111m[i2] >= 0 && f111m[i2] < f303f) {
            while (true) {
                if (cC <= f308f) {
                    if (cC > 0) {
                        if (((cC <= 0 || cC > f308f || f110l[i2] + (f111m[i2] * f302e) < 0 || f110l[i2] + (f111m[i2] * f302e) >= f302e * f303f) ? (byte) 0 : f309g[cC][f110l[i2] + (f111m[i2] * f302e)]) != 0) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                cC--;
            }
            byte b2 = (cC <= 0 || cC > f308f || f110l[i2] + (f111m[i2] * f302e) < 0 || f110l[i2] + (f111m[i2] * f302e) >= f302e * f303f) ? (byte) 0 : f309g[cC][f110l[i2] + (f111m[i2] * f302e)];
            byte b3 = (cC + 1 <= 0 || cC + 1 > f308f || cE + (cF * f302e) < 0 || cE + (cF * f302e) >= f302e * f303f) ? (byte) 0 : f309g[cC + 1][cE + (cF * f302e)];
            if (cC > 0 && ((b2 == 14 || b2 == 1) && ((cE == f110l[i2] && cF == f111m[i2]) || cC == f112n[i2] || cC > f308f || b3 == 14 || b3 == 1))) {
                f417O = true;
            }
        }
        cG = ((18 * (f113o[i2] - f114p[i2])) / 30) + f314m;
        cH = (((((11 * ((f114p[i2] + f113o[i2]) + 30)) / 30) + f315n) + ((f308f - cC) * 22)) - 11) + 1;
        cI = ((f111m[i2] + f110l[i2] + 1 + f313l) * 11) + f316o;
    }

    static void B(int i2) {
        if (cE >= 0 && cE < f302e && cF >= 0 && cF < f303f) {
            while (true) {
                if (cD <= f308f) {
                    if (cD > 0) {
                        if (((cD <= 0 || cD > f308f || cE + (cF * f302e) < 0 || cE + (cF * f302e) >= f302e * f303f) ? (byte) 0 : f309g[cD][cE + (cF * f302e)]) != 0) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                cD--;
            }
            byte b2 = (cD <= 0 || cD > f308f || cE + (cF * f302e) < 0 || cE + (cF * f302e) >= f302e * f303f) ? (byte) 0 : f309g[cD][cE + (cF * f302e)];
            byte b3 = (cD + 1 <= 0 || cD + 1 > f308f || f110l[i2] + (f111m[i2] * f302e) < 0 || f110l[i2] + (f111m[i2] * f302e) >= f302e * f303f) ? (byte) 0 : f309g[cD + 1][f110l[i2] + (f111m[i2] * f302e)];
            if (cD > 0 && ((b2 == 14 || b2 == 1) && (cD == f112n[i2] || cD > f308f || b3 == 14 || b3 == 1))) {
                f416N = true;
            }
        }
        cJ = ((cE - cF) + f312k) * 18;
        cK = ((((((cE + cF) + 1) + f313l) * 11) + ((f308f - cD) * 22)) - 11) + 1;
        cL = ((cF + cE + 1 + f313l) * 11) + (f308f * 22);
    }

    static void C(int i2) {
        cM = 0;
        cN = 0;
        if (f348aP[i2] == 1 && f349aQ[i2] == 1) {
            cM = 3;
            cN = 4;
            return;
        }
        if (f348aP[i2] == 1 && f349aQ[i2] == -1) {
            cM = 7;
            cN = 8;
        } else if (f348aP[i2] == 2 && f349aQ[i2] == 1) {
            cM = 5;
            cN = 6;
        } else if (f348aP[i2] == 2 && f349aQ[i2] == -1) {
            cM = 1;
            cN = 2;
        }
    }

    static void g(int i2, int i3, int i4) {
        short s2 = f293b[1][cN][i3];
        short s3 = f294c[1][cN][i3];
        f272F[f290d] = (short) i4;
        f274H[f290d] = f290d;
        f277K[f290d] = (short) f113o[i2];
        f278L[f290d] = (short) f114p[i2];
        f279M[f290d] = (short) (cC * 30);
        f280N[f290d] = 30;
        f281O[f290d] = 30;
        f282P[f290d] = 1;
        f286S[f290d] = (short) cG;
        f287T[f290d] = (short) cH;
        f284Q[f290d] = (short) (cG + s2);
        f285R[f290d] = (short) (cH + s3);
        f288U[f290d] = 36;
        f289V[f290d] = 22;
        f290d = (short) (f290d + 1);
    }

    static void h(int i2, int i3, int i4) {
        int iA = a(cG, cH, f110l[i2], f111m[i2], cC);
        if (iA != 3) {
            if ((iA & 1) > 0) {
                f275I[f290d] = 5;
            } else if ((iA & 2) > 0) {
                f275I[f290d] = 4;
            } else {
                f275I[f290d] = 6;
            }
            g(i2, i3, i4);
        }
    }

    static void i(int i2, int i3, int i4) {
        short s2 = f293b[1][cM][i3];
        short s3 = f294c[1][cM][i3];
        f272F[f290d] = (short) i4;
        f274H[f290d] = f290d;
        f277K[f290d] = (short) (f113o[i2] + f117s[i2]);
        f278L[f290d] = (short) (f114p[i2] + f118t[i2]);
        f279M[f290d] = (short) (cD * 30);
        f280N[f290d] = 30;
        f281O[f290d] = 30;
        f282P[f290d] = 1;
        f286S[f290d] = (short) cJ;
        f287T[f290d] = (short) cK;
        f284Q[f290d] = (short) (cJ + s2);
        f285R[f290d] = (short) (cK + s3);
        f288U[f290d] = 36;
        f289V[f290d] = 22;
        f290d = (short) (f290d + 1);
    }

    static void j(int i2, int i3, int i4) {
        int iA = a(cJ, cK, cE, cF, cD);
        if (iA != 3) {
            if ((iA & 1) > 0) {
                f275I[f290d] = 5;
            } else if ((iA & 2) > 0) {
                f275I[f290d] = 4;
            } else {
                f275I[f290d] = 6;
            }
            i(i2, i3, i4);
        }
    }

    static void D(int i2) {
        f272F[f290d] = f295d[1][0][0];
        f274H[f290d] = f290d;
        f277K[f290d] = (short) f113o[i2];
        f278L[f290d] = (short) f114p[i2];
        f279M[f290d] = (short) (cC * 30);
        f280N[f290d] = 30;
        f281O[f290d] = 30;
        f282P[f290d] = 1;
        f286S[f290d] = (short) cG;
        f287T[f290d] = (short) cH;
        f284Q[f290d] = (short) cG;
        f285R[f290d] = (short) cH;
        f288U[f290d] = 36;
        f289V[f290d] = 22;
        f290d = (short) (f290d + 1);
    }

    static void E(int i2) {
        int iA = a(cG, cH, f110l[i2], f111m[i2], cC);
        if (iA != 3) {
            if ((iA & 1) > 0) {
                f275I[f290d] = 5;
            } else if ((iA & 2) > 0) {
                f275I[f290d] = 4;
            } else {
                f275I[f290d] = 6;
            }
            D(i2);
        }
    }

    static void F(int i2) {
        if (!f375z && f112n[i2] > 0 && f113o[i2] % f120v[i2] == 0 && f114p[i2] % f120v[i2] == 0) {
            short s2 = f105b[i2];
            short s3 = f107d[i2];
            short s4 = f292j[0][s2];
            if (f107d[i2] == 0 && f350aR[i2] == 1 && f351aS[i2] != 2) {
                return;
            }
            f416N = false;
            f417O = false;
            cC = f112n[i2];
            cD = f112n[i2];
            cE = f110l[i2] + (f117s[i2] / 30);
            cF = f111m[i2] + (f118t[i2] / 30);
            A(i2);
            B(i2);
            C(i2);
            int i3 = (s3 * f292j[1][cM]) / s4;
            if (f350aR[i2] == 1) {
                if (f416N && f290d < 119) {
                    j(i2, i3, f295d[1][cM][i3]);
                }
                if (!f417O || f290d >= 119) {
                    return;
                }
                h(i2, i3, f295d[1][cN][i3]);
                return;
            }
            if (f350aR[i2] != 0) {
                if ((f417O || f416N) && f290d < 119) {
                    E(i2);
                }
            }
        }
    }

    static void o() {
        if (aF == -1) {
            m60a(0, aO, aP, aQ);
        } else {
            m60a(0, f224z[aF] / 30, f225A[aF] / 30, f227C[aF] / 30);
        }
        f344aL[0] = aH;
        f345aM[0] = aI;
        f122x[0] = aJ;
        f121w[0] = f122x[0] << 12;
        f120v[0] = 30 / f122x[0];
        B = aK;
        System.arraycopy(f249am, 0, f207R, 0, aB);
        System.arraycopy(f248al, 0, f205P, 0, aB);
        for (int i2 = 0; i2 < aB; i2++) {
            if (f207R[i2] == 0) {
                f202M[i2] = f201L[i2];
                f206Q[i2] = 0;
                if (!f208r[i2]) {
                    f309g[f205P[i2] / 30][(f203N[i2] / 30) + ((f204O[i2] / 30) * f302e)] = 8;
                }
            }
        }
        System.arraycopy(f237t, 0, f235s, 0, aG);
        System.arraycopy(f238ah, 0, f216V, 0, aD);
        System.arraycopy(f239z, 0, f170j, 0, f198b);
        System.arraycopy(f240D, 0, f169m, 0, f198b);
        System.arraycopy(f241A, 0, f173m, 0, f198b);
        System.arraycopy(f242ai, 0, f183H, 0, f198b);
        System.arraycopy(f243aj, 0, f184I, 0, f198b);
        System.arraycopy(f244ak, 0, f185J, 0, f198b);
        System.arraycopy(f245B, 0, f194r, 0, f198b);
        System.arraycopy(f246E, 0, f195x, 0, f198b);
        System.arraycopy(f247C, 0, f192p, 0, f198b);
        for (int i3 = 0; i3 < f198b; i3++) {
            f177n[i3] = (short) (f183H[i3] >> 12);
            f178o[i3] = (short) (f184I[i3] >> 12);
            f179p[i3] = (short) (f185J[i3] >> 12);
        }
        System.arraycopy(f250u, 0, f160q, 0, aw);
        System.arraycopy(f251D, 0, f153d, 0, aw);
    }

    static void p() {
        aH = f344aL[0];
        aI = f345aM[0];
        aJ = f122x[0];
        aK = B;
        System.arraycopy(f235s, 0, f237t, 0, aG);
        System.arraycopy(f216V, 0, f238ah, 0, aD);
        System.arraycopy(f170j, 0, f239z, 0, f198b);
        System.arraycopy(f169m, 0, f240D, 0, f198b);
        System.arraycopy(f173m, 0, f241A, 0, f198b);
        System.arraycopy(f183H, 0, f242ai, 0, f198b);
        System.arraycopy(f184I, 0, f243aj, 0, f198b);
        System.arraycopy(f185J, 0, f244ak, 0, f198b);
        System.arraycopy(f194r, 0, f245B, 0, f198b);
        System.arraycopy(f195x, 0, f246E, 0, f198b);
        System.arraycopy(f192p, 0, f247C, 0, f198b);
        System.arraycopy(f207R, 0, f249am, 0, aB);
        System.arraycopy(f205P, 0, f248al, 0, aB);
        System.arraycopy(f153d, 0, f251D, 0, aw);
        System.arraycopy(f160q, 0, f250u, 0, aw);
    }

    static void G(int i2) {
        if (i2 != 0) {
            return;
        }
        for (int i3 = 0; i3 < aE; i3++) {
            int i4 = f224z[i3] / 30;
            int i5 = f225A[i3] / 30;
            int i6 = f226B[i3] / 30;
            if (f110l[i2] >= i4 - f228v[i3] && f111m[i2] >= i5 - f229w[i3] && f110l[i2] <= i4 + f228v[i3] && f111m[i2] <= i5 + f229w[i3] && f226B[i3] / 30 == f112n[i2]) {
                if (i3 > aF) {
                    aF = i3;
                    p();
                    return;
                }
                return;
            }
        }
    }

    static void H(int i2) {
        if (i2 == 1) {
            return;
        }
        for (int i3 = 0; i3 < aB; i3++) {
            if (f203N[i3] / 30 == f110l[i2] && f204O[i3] / 30 == f111m[i2] && f205P[i3] / 30 == f112n[i2]) {
                f207R[i3] = 1;
                return;
            }
        }
    }

    static void f(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        for (int i9 = 0; i9 < aG; i9++) {
            if (f235s[i9]) {
                int i10 = (f230ad[i9] - f113o[i2]) / 30;
                int i11 = (f231ae[i9] - f114p[i2]) / 30;
                int i12 = (f232af[i9] - f115q[i2]) / 30;
                if ((i10 * i10) + (i11 * i11) + (i12 * i12) < 6) {
                    int i13 = f230ad[i9] + (30 / 4);
                    int i14 = f231ae[i9] + (30 / 4);
                    int i15 = f232af[i9] + (30 / 4);
                    int i16 = f230ad[i9] + (((4 - 1) * 30) / 4);
                    int i17 = f231ae[i9] + (((4 - 1) * 30) / 4);
                    int i18 = f232af[i9] + (((4 - 1) * 30) / 4);
                    if (f120v[i2] != 30) {
                        int i19 = f230ad[i9] + (30 / 2);
                        i16 = i19;
                        i13 = i19;
                        int i20 = f231ae[i9] + (30 / 2);
                        i17 = i20;
                        i14 = i20;
                        int i21 = f232af[i9] + 1;
                        i18 = i21;
                        i15 = i21;
                    }
                    if ((i13 > i3 && i13 < i6 && i14 > i4 && i14 < i7 && i15 > i5 && i15 < i8) || (i16 > i3 && i16 < i6 && i17 > i4 && i17 < i7 && i18 > i5 && i18 < i8)) {
                        f344aL[i2] = 0;
                        bf = 0;
                        bg = 100;
                        f235s[i9] = false;
                        B++;
                        T();
                    }
                }
            }
        }
    }

    static void I(int i2) {
        if (i2 != 0) {
            return;
        }
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < 8; i9++) {
            if (i9 == 0) {
                i3 = f128a[i2][0][i9 * 3];
                i4 = f128a[i2][0][(i9 * 3) + 1];
                i5 = f128a[i2][0][(i9 * 3) + 2];
                i6 = f128a[i2][0][i9 * 3];
                i7 = f128a[i2][0][(i9 * 3) + 1];
                i8 = f128a[i2][0][(i9 * 3) + 2];
            } else {
                if (f128a[i2][0][i9 * 3] < i3) {
                    i3 = f128a[i2][0][i9 * 3];
                } else if (f128a[i2][0][i9 * 3] > i6) {
                    i6 = f128a[i2][0][i9 * 3];
                }
                if (f128a[i2][0][(i9 * 3) + 1] < i4) {
                    i4 = f128a[i2][0][(i9 * 3) + 1];
                } else if (f128a[i2][0][(i9 * 3) + 1] > i7) {
                    i7 = f128a[i2][0][(i9 * 3) + 1];
                }
                if (f128a[i2][0][(i9 * 3) + 2] < i5) {
                    i5 = f128a[i2][0][(i9 * 3) + 2];
                } else if (f128a[i2][0][(i9 * 3) + 2] > i8) {
                    i8 = f128a[i2][0][(i9 * 3) + 2];
                }
            }
        }
        f(i2, i3, i4, i5, i6, i7, i8);
    }

    static void J(int i2) {
        if (i2 == 0) {
            ay = -1;
        }
        G(i2);
        m59g(i2);
        if (f112n[i2] <= 0 || f112n[i2] > f308f || f110l[i2] < 0 || f110l[i2] >= f302e || f111m[i2] < 0 || f111m[i2] >= f303f) {
            return;
        }
        switch ((f112n[i2] <= 0 || f112n[i2] > f308f || f110l[i2] + (f111m[i2] * f302e) < 0 || f110l[i2] + (f111m[i2] * f302e) >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2]][f110l[i2] + (f111m[i2] * f302e)]) {
            case 8:
                H(i2);
                break;
            case 11:
                f354t = true;
                bi = 0;
                n(i2, 0);
                m61n(i2, 0);
                f335aC[i2] = 0;
                f334aB[i2] = 0;
                f348aP[i2] = 0;
                break;
            case 14:
                X(i2);
                break;
        }
    }

    static void K(int i2) {
        if (!f125b[i2] && f107d[i2] == 0) {
            int i3 = (((f115q[i2] + f120v[i2]) + 30) - 1) / 30;
            if (f110l[i2] < 0 || f110l[i2] >= f302e || f111m[i2] < 0 || f111m[i2] >= f303f || i3 <= 0 || i3 > f308f || b(i3, f113o[i2], f114p[i2], f120v[i2] - 1)) {
                return;
            }
            f125b[i2] = true;
            n(i2, 3);
            f119u[i2] = 0;
            f348aP[i2] = 0;
            f117s[i2] = 0;
            f118t[i2] = 0;
            if (i2 == 0 && f70l) {
                m();
            }
            f352aT[i2] = f115q[i2];
            if (f351aS[i2] == 2) {
                f346aN[i2] = 0;
            }
        }
    }

    static boolean m48c(int i2) {
        for (int i3 = 0; i3 < f198b; i3++) {
            if (f179p[i3] - 30 == f115q[i2] && f113o[i2] < f177n[i3] + 30 && f113o[i2] + f120v[i2] > f177n[i3] && f114p[i2] < f178o[i3] + 30 && f114p[i2] + f120v[i2] > f178o[i3]) {
                return true;
            }
        }
        return false;
    }

    static void L(int i2) {
        int i3 = f113o[i2] % f120v[i2];
        int i4 = f114p[i2] % f120v[i2];
        int i5 = f115q[i2] % f120v[i2];
        if (i3 == 0 && i4 == 0 && i5 == 0) {
            f124a[i2] = false;
            return;
        }
        int i6 = f113o[i2];
        int i7 = f114p[i2];
        if (i3 != 0) {
            if (i3 > f120v[i2] / 2) {
                f113o[i2] = (((f113o[i2] + f113o[i2]) + (f120v[i2] - (f113o[i2] % f120v[i2]))) + 1) / 2;
            } else {
                f113o[i2] = (((f113o[i2] + f113o[i2]) - (f113o[i2] % f120v[i2])) - 1) / 2;
            }
        }
        if (i4 != 0) {
            if (i4 > f120v[i2] / 2) {
                f114p[i2] = (((f114p[i2] + f114p[i2]) + (f120v[i2] - (f114p[i2] % f120v[i2]))) + 1) / 2;
            } else {
                f114p[i2] = (((f114p[i2] + f114p[i2]) - (f114p[i2] % f120v[i2])) - 1) / 2;
            }
        }
        if ((i3 != 0 || i4 != 0) && m48c(i2)) {
            f113o[i2] = i6;
            f114p[i2] = i7;
        }
        f110l[i2] = f113o[i2] / 30;
        f111m[i2] = f114p[i2] / 30;
        f112n[i2] = f115q[i2] / 30;
        if (f113o[i2] % f120v[i2] == 0 && f114p[i2] % f120v[i2] == 0) {
            J(i2);
        }
    }

    static void q() {
        int i2 = bi;
        bi = i2 + 1;
        if (i2 > 50) {
            A = z - y;
            if (B == f421Z[aL - 1] && A <= f420Y[(aL - 1) * 5]) {
                C = 5;
            } else if (B == f421Z[aL - 1] && A <= f420Y[((aL - 1) * 5) + 1]) {
                C = 4;
            } else if (A <= f420Y[((aL - 1) * 5) + 2]) {
                C = 3;
            } else if (A <= f420Y[((aL - 1) * 5) + 3]) {
                C = 2;
            } else if (A <= f420Y[((aL - 1) * 5) + 4]) {
                C = 1;
            } else {
                C = 0;
            }
            boolean z2 = false;
            f66j = false;
            if (B > f64e[aL - 1]) {
                f64e[aL - 1] = B;
                f63d[aL - 1] = A;
                f65f[aL - 1] = C;
                f66j = true;
                z2 = true;
            }
            if (B == f64e[aL - 1] && (f63d[aL - 1] == 0 || (A < f63d[aL - 1] && C >= f65f[aL - 1]))) {
                f64e[aL - 1] = B;
                f63d[aL - 1] = A;
                f65f[aL - 1] = C;
                f66j = true;
                z2 = true;
            }
            if (f56g < aL && !f50c) {
                f56g = aL;
                z2 = true;
            }
            if (z2) {
                CGame.d();
            }
            ab(9);
        }
    }

    static void M(int i2) {
        f272F[f290d] = (short) i2;
        f274H[f290d] = f290d;
        if (i2 == 0) {
            f275I[f290d] = 0;
        } else {
            f275I[f290d] = 14;
        }
        int i3 = 0;
        int i4 = f117s[i2];
        int i5 = f118t[i2];
        if (f350aR[i2] == 2) {
            i3 = 1;
        }
        f277K[f290d] = (short) (f113o[i2] + (i4 / 2));
        f278L[f290d] = (short) (f114p[i2] + (i5 / 2));
        f279M[f290d] = (short) (f115q[i2] + i3);
        f280N[f290d] = (short) f120v[i2];
        f281O[f290d] = (short) f120v[i2];
        if (f350aR[i2] == 1 || f350aR[i2] == 2) {
            f282P[f290d] = (short) (f120v[i2] + 1);
        } else {
            f282P[f290d] = (short) f120v[i2];
        }
        int i6 = f113o[i2];
        int i7 = f114p[i2];
        int i8 = 18 - (73728 / f121w[i2]);
        int i9 = ((-90112) / f121w[i2]) + 1;
        if (f350aR[i2] == 6) {
            i6 = f113o[i2] + ((10 * (f121w[i2] - 4096)) / 8192);
            i7 = f114p[i2] + ((10 * (f121w[i2] - 4096)) / 8192);
        } else if (f350aR[i2] == 7) {
            int i10 = f113o[i2] % 30;
            int i11 = f114p[i2] % 30;
            i6 = f113o[i2] - ((i10 * (12288 - f121w[i2])) / 8192);
            i7 = f114p[i2] - ((i11 * (12288 - f121w[i2])) / 8192);
        }
        f284Q[f290d] = (short) ((f108j[i2] / f122x[i2]) + ((18 * (i6 - i7)) / 30) + f314m + i8);
        f285R[f290d] = (short) ((((((f109k[i2] / f122x[i2]) + ((11 * (i6 + i7)) / 30)) + f315n) + f316o) - ((22 * f115q[i2]) / 30)) + i9);
        f288U[f290d] = (short) ((f261h[0][f295d[0][f105b[i2]][f107d[i2]]] << 12) / f121w[i2]);
        f289V[f290d] = (short) ((f262i[0][f295d[0][f105b[i2]][f107d[i2]]] << 12) / f121w[i2]);
        if (i2 == 1) {
            short[] sArr = f288U;
            short s2 = f290d;
            sArr[s2] = (short) (sArr[s2] + 8);
        }
        f290d = (short) (f290d + 1);
    }

    static void N(int i2) {
        if (f115q[i2] % 30 == 0 && f110l[i2] >= 0 && f111m[i2] >= 0 && f112n[i2] >= 1 && f110l[i2] < f302e && f111m[i2] < f303f && f112n[i2] <= f308f) {
            if (f121w[i2] != 12288) {
                if (((f112n[i2] <= 0 || f112n[i2] > f308f || f110l[i2] + (f111m[i2] * f302e) < 0 || f110l[i2] + (f111m[i2] * f302e) >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2]][f110l[i2] + (f111m[i2] * f302e)]) == 5) {
                    n(i2, 6);
                }
            } else if (f121w[i2] != 4096) {
                if (((f112n[i2] <= 0 || f112n[i2] > f308f || f110l[i2] + (f111m[i2] * f302e) < 0 || f110l[i2] + (f111m[i2] * f302e) >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2]][f110l[i2] + (f111m[i2] * f302e)]) == 6) {
                    n(i2, 7);
                    f117s[i2] = 0;
                    f118t[i2] = 0;
                    f119u[i2] = 0;
                }
            }
        }
        if (f350aR[i2] == 6) {
            int[] iArr = f121w;
            iArr[i2] = iArr[i2] + 819;
            if (f121w[i2] > 12288) {
                int[] iArr2 = f113o;
                iArr2[i2] = iArr2[i2] + 10;
                int[] iArr3 = f114p;
                iArr3[i2] = iArr3[i2] + 10;
                f121w[i2] = 12288;
                f122x[i2] = f121w[i2] >> 12;
                f120v[i2] = 30 / f122x[i2];
                n(i2, 0);
                return;
            }
            return;
        }
        if (f350aR[i2] == 7) {
            int[] iArr4 = f121w;
            iArr4[i2] = iArr4[i2] - 819;
            if (f121w[i2] < 4096) {
                int[] iArr5 = f113o;
                iArr5[i2] = iArr5[i2] - (f113o[i2] % 30);
                int[] iArr6 = f114p;
                iArr6[i2] = iArr6[i2] - (f114p[i2] % 30);
                f121w[i2] = 4096;
                f122x[i2] = f121w[i2] >> 12;
                f120v[i2] = 30 / f122x[i2];
                n(i2, 0);
            }
        }
    }

    static void O(int i2) {
        K(i2);
        if (i2 == 0 || aA == 0) {
            if (i2 == 0 && f354t) {
                q();
            } else {
                if (i2 == 0 && f70l && H < 999) {
                    H++;
                }
                if (f124a[i2]) {
                    L(i2);
                }
                N(i2);
                short s2 = f107d[i2];
                short s3 = f105b[i2];
                k(i2);
                l(i2);
                q(i2);
                s(i2);
                v(i2);
                y(i2);
                if (f121w[i2] == 4096
                        && f126z[i2] == -1
                        && (!f138l[i2] || (f350aR[i2] != 2 && (f350aR[i2] != 1 || f351aS[i2] != 2)))
                        && (f350aR[i2] != 1
                                || (((f112n[i2] <= 0 || f112n[i2] > f308f || f110l[i2] + (f111m[i2] * f302e) < 0 || f110l[i2] + (f111m[i2] * f302e) >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2]][f110l[i2] + (f111m[i2] * f302e)]) != 0)
                                || (((f112n[i2] <= 0 || f112n[i2] > f308f || ((f113o[i2] + f117s[i2]) / 30) + (((f114p[i2] + f118t[i2]) / 30) * f302e) < 0 || ((f113o[i2] + f117s[i2]) / 30) + (((f114p[i2] + f118t[i2]) / 30) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2]][((f113o[i2] + f117s[i2]) / 30) + (((f114p[i2] + f118t[i2]) / 30) * f302e)]) != 0))) {
                    z(i2);
                    F(i2);
                }
            }
        }
        M(i2);
    }

    static void P(int i2) {
        boolean z2 = false;
        boolean z3 = false;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < f198b; i5++) {
            int i6 = (f177n[i5] - f113o[i2]) / 30;
            int i7 = (f178o[i5] - f114p[i2]) / 30;
            int i8 = (f179p[i5] - f115q[i2]) / 30;
            if ((i6 * i6) + (i7 * i7) + (i8 * i8) < 6) {
                int i9 = f110l[i2];
                int i10 = f111m[i2];
                int i11 = f112n[i2];
                short s2 = f171k[i5] == 0 ? (short) 15 : (short) 30;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                for (int i12 = 0; i12 < 8; i12++) {
                    z4 = false;
                    z5 = false;
                    z6 = false;
                    int i13 = f128a[i2][0][i12 * 3];
                    int i14 = f128a[i2][0][(i12 * 3) + 1];
                    int i15 = f128a[i2][0][(i12 * 3) + 2];
                    if (f180q[i5] != 0 && i14 >= f178o[i5] - f181r[i5] && i14 < (f178o[i5] - f181r[i5]) + 30 && i15 >= (f179p[i5] - f182s[i5]) - s2 && i15 < f179p[i5] - f182s[i5]) {
                        if (f180q[i5] > 0 && i13 >= (f177n[i5] - f180q[i5]) + 15 && i13 <= f177n[i5] + 30) {
                            z4 = true;
                        } else if (f180q[i5] < 0 && i13 <= (f177n[i5] - f180q[i5]) + 15 && i13 >= f177n[i5]) {
                            z4 = true;
                        }
                    }
                    if (f181r[i5] != 0 && i13 >= f177n[i5] - f180q[i5] && i13 < (f177n[i5] - f180q[i5]) + 30 && i15 >= (f179p[i5] - f182s[i5]) - s2 && i15 < f179p[i5] - f182s[i5]) {
                        if (f181r[i5] > 0 && i14 >= (f178o[i5] - f181r[i5]) + 15 && i14 <= f178o[i5] + 30) {
                            z5 = true;
                        } else if (f181r[i5] < 0 && i14 <= (f178o[i5] - f181r[i5]) + 15 && i14 >= f178o[i5]) {
                            z5 = true;
                        }
                    }
                    if (f182s[i5] != 0 && i13 >= f177n[i5] - f180q[i5] && i13 < (f177n[i5] - f180q[i5]) + 30 && i14 >= f178o[i5] - f181r[i5] && i14 < (f178o[i5] - f181r[i5]) + 30) {
                        if (f182s[i5] > 0 && i15 > (f179p[i5] - f182s[i5]) - s2 && i15 < f179p[i5]) {
                            z6 = true;
                        }
                        if (f182s[i5] < 0 && i15 > f179p[i5] - s2 && i15 < f179p[i5] - f182s[i5]) {
                            z6 = true;
                        }
                    }
                    if (z4) {
                        if (f180q[i5] > 0) {
                            if (!z2 || i3 < f177n[i5] + 30) {
                                f113o[i2] = f177n[i5] + 30;
                                i3 = f177n[i5] + 30;
                            }
                        } else if (!z2 || i3 > f177n[i5] - f120v[i2]) {
                            f113o[i2] = f177n[i5] - f120v[i2];
                            i3 = f177n[i5] - f120v[i2];
                        }
                        f110l[i2] = f113o[i2] / 30;
                        f124a[i2] = false;
                        if (f117s[i2] != 0) {
                            f117s[i2] = 0;
                            n(i2, 0);
                            m61n(i2, 0);
                            f334aB[i2] = 0;
                            f348aP[i2] = 0;
                        }
                        z2 = true;
                    } else if (z5) {
                        if (f181r[i5] > 0) {
                            if (!z3 || i4 < f178o[i5] + 30) {
                                f114p[i2] = f178o[i5] + 30;
                                i4 = f178o[i5] + 30;
                            }
                        } else if (!z3 || i4 > f178o[i5] - f120v[i2]) {
                            f114p[i2] = f178o[i5] - f120v[i2];
                            i4 = f178o[i5] - f120v[i2];
                        }
                        f111m[i2] = f114p[i2] / 30;
                        f124a[i2] = false;
                        if (f118t[i2] != 0) {
                            f118t[i2] = 0;
                            n(i2, 0);
                            m61n(i2, 0);
                            f334aB[i2] = 0;
                            f348aP[i2] = 0;
                        }
                        z3 = true;
                    } else if (z6) {
                        boolean z7 = false;
                        if (f182s[i5] > 0 && ((f177n[i5] == f113o[i2] && f178o[i5] == f114p[i2]) || f113o[i2] % f120v[i2] != 0 || f114p[i2] % f120v[i2] != 0)) {
                            f115q[i2] = f179p[i5];
                            f112n[i2] = f115q[i2] / 30;
                            z7 = true;
                        }
                        f124a[i2] = false;
                        if (!z7) {
                            if (i2 == 0 && f70l) {
                                m();
                            }
                            f117s[i2] = 0;
                            f118t[i2] = 0;
                            f119u[i2] = 0;
                            n(i2, 0);
                            m61n(i2, 0);
                            f334aB[i2] = 0;
                            f348aP[i2] = 0;
                        }
                    }
                }
                if (z5 || z4 || z6) {
                    m40i(i2, 1);
                    for (int i16 = 4; i16 < 8; i16++) {
                        int i17 = f128a[i2][1][i16 * 3] / 30;
                        int i18 = f128a[i2][1][(i16 * 3) + 1] / 30;
                        int i19 = ((f128a[i2][1][(i16 * 3) + 2] + f120v[i2]) - 1) / 30;
                        if (((i19 <= 0 || i19 > f308f || i17 + (i18 * f302e) < 0 || i17 + (i18 * f302e) >= f302e * f303f) ? (byte) 0 : f309g[i19][i17 + (i18 * f302e)]) != 0) {
                            if (i2 == 0 && f70l) {
                                m();
                            }
                            f118t[i2] = 0;
                            f117s[i2] = 0;
                            f119u[i2] = 0;
                            n(i2, 0);
                            m61n(i2, 0);
                            f334aB[i2] = 0;
                            f348aP[i2] = 0;
                        }
                    }
                }
                if (i9 != f110l[i2] || i10 != f111m[i2] || i11 != f112n[i2]) {
                    J(i2);
                }
            }
        }
    }

    static boolean m49a(int i2, int i3, int i4) {
        if (f117s[i2] == 0 || f113o[i2] % f120v[i2] != 0) {
            return false;
        }
        if (i4 != 0 && ((f181r[f126z[i2]] <= 0 || i4 <= (f114p[i2] + f181r[f126z[i2]]) % f120v[i2]) && (f181r[f126z[i2]] >= 0 || i4 >= (f114p[i2] + f181r[f126z[i2]]) % f120v[i2]))) {
            return false;
        }
        int i5 = f114p[i2];
        if (i4 != 0) {
            i5 = i4 > f120v[i2] / 2 ? i5 + (f120v[i2] - i4) : i5 - i4;
        }
        if (f112n[i2] <= 0 || f112n[i2] > f308f) {
            return false;
        }
        if (((f112n[i2] <= 0 || f112n[i2] > f308f || (f110l[i2] + (f117s[i2] / 18)) + ((i5 / 30) * f302e) < 0 || (f110l[i2] + (f117s[i2] / 18)) + ((i5 / 30) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2]][f110l[i2] + (f117s[i2] / 18) + ((i5 / 30) * f302e)]) <= 0) {
            return false;
        }
        f114p[i2] = i5;
        f126z[i2] = -1;
        f111m[i2] = f114p[i2] / 30;
        return true;
    }

    static boolean m50b(int i2, int i3, int i4) {
        if (f118t[i2] == 0 || f114p[i2] % f120v[i2] != 0) {
            return false;
        }
        if (i3 != 0 && ((f180q[f126z[i2]] <= 0 || i3 <= (f113o[i2] + f180q[f126z[i2]]) % f120v[i2]) && (f180q[f126z[i2]] >= 0 || i3 >= (f113o[i2] + f180q[f126z[i2]]) % f120v[i2]))) {
            return false;
        }
        int i5 = f113o[i2];
        if (i3 != 0) {
            i5 = i3 > f120v[i2] / 2 ? i5 + (f120v[i2] - i3) : i5 - i3;
        }
        if (f112n[i2] <= 0 || f112n[i2] > f308f) {
            return false;
        }
        if (((f112n[i2] <= 0 || f112n[i2] > f308f || (i5 / 30) + ((f111m[i2] + (f118t[i2] / 18)) * f302e) < 0 || (i5 / 30) + ((f111m[i2] + (f118t[i2] / 18)) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[f112n[i2]][(i5 / 30) + ((f111m[i2] + (f118t[i2] / 18)) * f302e)]) <= 0) {
            return false;
        }
        f113o[i2] = i5;
        f126z[i2] = -1;
        f110l[i2] = f113o[i2] / 30;
        return true;
    }

    static boolean m51d(int i2) {
        short s2 = f105b[i2];
        short s3 = f107d[i2];
        if (((s3 <= f292j[0][s2] / 4 || f115q[i2] % 30 != 0) && (s3 < 0 || f115q[i2] % 30 != 0 || f182s[f126z[i2]] >= 0)) || b(f112n[i2], f113o[i2] + f117s[i2], f114p[i2] + f118t[i2], f120v[i2] - 1)) {
            return false;
        }
        int i3 = f113o[i2] % f120v[i2];
        int i4 = f114p[i2] % f120v[i2];
        return m49a(i2, i3, i4) || m50b(i2, i3, i4);
    }

    static boolean m52e(int i2) {
        if (f113o[i2] == f177n[f126z[i2]] && f114p[i2] == f178o[f126z[i2]] && f182s[f126z[i2]] == 0) {
            return false;
        }
        if ((f180q[f126z[i2]] < 0 || f113o[i2] < f177n[f126z[i2]] - f180q[f126z[i2]] || f113o[i2] + f120v[i2] > f177n[f126z[i2]] + 30) && (f180q[f126z[i2]] > 0 || f113o[i2] < f177n[f126z[i2]] || f113o[i2] + f120v[i2] > (f177n[f126z[i2]] - f180q[f126z[i2]]) + 30)) {
            return false;
        }
        if ((f181r[f126z[i2]] < 0 || f114p[i2] < f178o[f126z[i2]] - f181r[f126z[i2]] || f114p[i2] + f120v[i2] > f178o[f126z[i2]] + 30) && (f181r[f126z[i2]] > 0 || f114p[i2] < f178o[f126z[i2]] || f114p[i2] + f120v[i2] > (f178o[f126z[i2]] - f181r[f126z[i2]]) + 30)) {
            return false;
        }
        if (f350aR[i2] != 1 || ((f117s[i2] == 0 && f118t[i2] == 0) || !(f130d[i2] || f129c[i2]))) {
            int i3 = f113o[i2] - (f177n[f126z[i2]] - f180q[f126z[i2]]);
            int i4 = f114p[i2] - (f178o[f126z[i2]] - f181r[f126z[i2]]);
            int i5 = f115q[i2] - (f179p[f126z[i2]] - f182s[f126z[i2]]);
            f113o[i2] = f177n[f126z[i2]] + i3;
            f114p[i2] = f178o[f126z[i2]] + i4;
            f115q[i2] = f179p[f126z[i2]] + i5;
            f110l[i2] = f113o[i2] / 30;
            f111m[i2] = f114p[i2] / 30;
            f112n[i2] = f115q[i2] / 30;
            return true;
        }
        if ((f117s[i2] != 0 && f180q[f126z[i2]] != 0) || (f118t[i2] != 0 && f181r[f126z[i2]] != 0)) {
            n(i2, 0);
            m61n(i2, 0);
            f335aC[i2] = 0;
            f334aB[i2] = 0;
            f348aP[i2] = 0;
            f117s[i2] = 0;
            f118t[i2] = 0;
        }
        f126z[i2] = -1;
        return true;
    }

    static boolean m53f(int i2) {
        if (f115q[i2] != f179p[f126z[i2]] && f115q[i2] != f179p[f126z[i2]] - f182s[f126z[i2]]) {
            return false;
        }
        if ((f117s[i2] > 0 && f113o[i2] + f117s[i2] + f180q[f126z[i2]] == f177n[f126z[i2]]) || (f117s[i2] < 0 && f113o[i2] + f180q[f126z[i2]] == f177n[f126z[i2]] + 30)) {
            if (f350aR[i2] != 1 || ((f117s[i2] == 0 && f118t[i2] == 0) || !(f130d[i2] || f129c[i2]))) {
                if (f117s[i2] < 0) {
                    f113o[i2] = (short) ((f183H[f126z[i2]] + 122880) >> 12);
                } else {
                    f113o[i2] = (short) ((f183H[f126z[i2]] - (f117s[i2] << 12)) >> 12);
                }
                int i3 = 0;
                if (f122x[i2] != 1) {
                    i3 = f114p[i2] - (f178o[f126z[i2]] - f181r[f126z[i2]]);
                }
                f114p[i2] = ((short) (f184I[f126z[i2]] >> 12)) + i3;
                f115q[i2] = (short) (f185J[f126z[i2]] >> 12);
                f110l[i2] = f113o[i2] / 30;
                f111m[i2] = f114p[i2] / 30;
                f112n[i2] = f115q[i2] / 30;
                return true;
            }
            if ((f117s[i2] != 0 && f180q[f126z[i2]] != 0) || (f118t[i2] != 0 && f181r[f126z[i2]] != 0)) {
                n(i2, 0);
                m61n(i2, 0);
                f335aC[i2] = 0;
                f334aB[i2] = 0;
                f348aP[i2] = 0;
                f117s[i2] = 0;
                f118t[i2] = 0;
            }
            f126z[i2] = -1;
            return true;
        }
        if ((f118t[i2] <= 0 || f114p[i2] + f118t[i2] + f181r[f126z[i2]] != f178o[f126z[i2]]) && (f118t[i2] >= 0 || f114p[i2] + f181r[f126z[i2]] != f178o[f126z[i2]] + 30)) {
            return true;
        }
        if (f350aR[i2] != 1 || ((f117s[i2] == 0 && f118t[i2] == 0) || !(f130d[i2] || f129c[i2]))) {
            int i4 = 0;
            if (f122x[i2] != 1) {
                i4 = f113o[i2] - (f177n[f126z[i2]] - f180q[f126z[i2]]);
            }
            f113o[i2] = ((short) (f183H[f126z[i2]] >> 12)) + i4;
            if (f118t[i2] < 0) {
                f114p[i2] = (short) ((f184I[f126z[i2]] + 122880) >> 12);
            } else {
                f114p[i2] = (short) ((f184I[f126z[i2]] - (f118t[i2] << 12)) >> 12);
            }
            f115q[i2] = (short) (f185J[f126z[i2]] >> 12);
            f110l[i2] = f113o[i2] / 30;
            f111m[i2] = f114p[i2] / 30;
            f112n[i2] = f115q[i2] / 30;
            return true;
        }
        if ((f117s[i2] != 0 && f180q[f126z[i2]] != 0) || (f118t[i2] != 0 && f181r[f126z[i2]] != 0)) {
            n(i2, 0);
            m61n(i2, 0);
            f335aC[i2] = 0;
            f334aB[i2] = 0;
            f348aP[i2] = 0;
            f117s[i2] = 0;
            f118t[i2] = 0;
        }
        f126z[i2] = -1;
        return true;
    }

    static void Q(int i2) {
        if (f350aR[i2] == 2) {
            boolean z2 = false;
            if (f137k[i2]) {
                z2 = true;
            } else if (f112n[i2] > 0 && (f115q[i2] + f182s[f126z[i2]]) / 30 == 0 && !b(f112n[i2], f113o[i2], f114p[i2], f120v[i2] - 1)) {
                z2 = true;
            }
            if (f130d[i2] || (f182s[f126z[i2]] < 0 && z2)) {
                f126z[i2] = -1;
                return;
            }
            if (f115q[i2] + f120v[i2] == (f179p[f126z[i2]] - 30) - f182s[f126z[i2]]) {
                f139m[i2] = true;
                f115q[i2] = (f179p[f126z[i2]] - 30) - f120v[i2];
            } else if (f115q[i2] == (f179p[f126z[i2]] - 30) - f182s[f126z[i2]]) {
                f139m[i2] = true;
                f115q[i2] = f179p[f126z[i2]] - 30;
            }
            if (f348aP[i2] == 1 && f349aQ[i2] == 1) {
                f139m[i2] = true;
                if (f122x[i2] != 1) {
                    f113o[i2] = f177n[f126z[i2]] + (f113o[i2] - (f177n[f126z[i2]] - f180q[f126z[i2]]));
                } else {
                    f113o[i2] = f177n[f126z[i2]];
                }
                f114p[i2] = f178o[f126z[i2]] + 30;
            } else if (f348aP[i2] == 1 && f349aQ[i2] == -1) {
                f139m[i2] = true;
                if (f122x[i2] != 1) {
                    f113o[i2] = f177n[f126z[i2]] + (f113o[i2] - (f177n[f126z[i2]] - f180q[f126z[i2]]));
                } else {
                    f113o[i2] = f177n[f126z[i2]];
                }
                f114p[i2] = f178o[f126z[i2]] - f120v[i2];
            } else if (f348aP[i2] == 2 && f349aQ[i2] == 1) {
                f139m[i2] = true;
                if (f122x[i2] != 1) {
                    f114p[i2] = f178o[f126z[i2]] + (f114p[i2] - (f178o[f126z[i2]] - f181r[f126z[i2]]));
                } else {
                    f114p[i2] = f178o[f126z[i2]];
                }
                f113o[i2] = f177n[f126z[i2]] - f120v[i2];
            } else if (f348aP[i2] == 2 && f349aQ[i2] == -1) {
                f139m[i2] = true;
                if (f122x[i2] != 1) {
                    f114p[i2] = f178o[f126z[i2]] + (f114p[i2] - (f178o[f126z[i2]] - f181r[f126z[i2]]));
                } else {
                    f114p[i2] = f178o[f126z[i2]];
                }
                f113o[i2] = f177n[f126z[i2]] + 30;
            }
            f110l[i2] = f113o[i2] / 30;
            f111m[i2] = f114p[i2] / 30;
            f112n[i2] = f115q[i2] / 30;
        }
    }

    static void R(int i2) {
        if (f126z[i2] != -1 && f180q[f126z[i2]] == 0 && f181r[f126z[i2]] == 0 && f182s[f126z[i2]] == 0) {
            return;
        }
        if (f126z[i2] != -1 && f350aR[i2] != 4) {
            e(i2, f113o[i2], f114p[i2], f115q[i2], f180q[f126z[i2]] + f117s[i2], f181r[f126z[i2]] + f118t[i2], f182s[f126z[i2]] + f119u[i2]);
            if (f132f[i2]) {
                e(i2, f113o[i2], f114p[i2], f115q[i2], f180q[f126z[i2]], f181r[f126z[i2]], f182s[f126z[i2]]);
                if (f132f[i2]) {
                    int i3 = f110l[i2];
                    int i4 = f111m[i2];
                    int i5 = f112n[i2];
                    if (m51d(i2)) {
                        return;
                    }
                    if (!m52e(i2) && !m53f(i2)) {
                        Q(i2);
                    }
                    if (i3 != f110l[i2] || i4 != f111m[i2] || i5 != f112n[i2]) {
                        J(i2);
                    }
                } else {
                    f126z[i2] = -1;
                }
            } else {
                f126z[i2] = -1;
            }
        }
        if (f143e[i2] == -1) {
            m59g(i2);
        } else {
            Y(i2);
        }
    }

    static void S(int i2) {
        if (f375z || f290d >= 119 || Math.abs(f177n[i2] - f113o[0]) > f41a || Math.abs(f178o[i2] - f114p[0]) > b) {
            return;
        }
        char c2 = f171k[i2] == 0 ? '\n' : (char) 11;
        f288U[f290d] = f261h[c2][0];
        f289V[f290d] = f262i[c2][0];
        f284Q[f290d] = (short) (((18 * (f177n[i2] - f178o[i2])) / 30) + f314m);
        f285R[f290d] = (short) ((((((11 * (f177n[i2] + f178o[i2])) / 30) + f315n) + f316o) - ((22 * f179p[i2]) / 30)) + 1);
        if (m34a()) {
            if (f186t[i2] != f177n[i2] || f187u[i2] != f178o[i2] || f188v[i2] != f179p[i2]) {
                f189n[i2] = 0;
            }
            f186t[i2] = f177n[i2];
            f187u[i2] = f178o[i2];
            f188v[i2] = f179p[i2];
            f276J[f290d] = (short) (f171k[i2] == 0 ? 10 : 11);
            f272F[f290d] = (short) i2;
            if (f291W[10] <= 0 || f292j[10][0] <= 1) {
                f273G[f290d] = 0;
            } else {
                f273G[f290d] = f190o[i2];
            }
            f274H[f290d] = f290d;
            f275I[f290d] = 1;
            f277K[f290d] = f177n[i2];
            f278L[f290d] = f178o[i2];
            f279M[f290d] = (short) (f179p[i2] - (f171k[i2] == 0 ? (short) 15 : (short) 30));
            f280N[f290d] = 30;
            f281O[f290d] = 30;
            f282P[f290d] = (short) ((f171k[i2] == 0 ? 15 : 30) - 1);
            f290d = (short) (f290d + 1);
        }
    }

    static void T(int i2) {
        if (f291W[10] <= 0 || f292j[10][0] <= 1 || f190o[i2] < 0) {
            return;
        }
        if (f191w[i2] >= f296e[10][0][f190o[i2]]) {
            f190o[i2] = (byte) ((f190o[i2] + 1) % f292j[10][0]);
            if (f190o[i2] == 0 && f292j[10][0] > 1) {
                f190o[i2] = 1;
            }
            f191w[i2] = 0;
        }
        short[] sArr = f191w;
        sArr[i2] = (short) (sArr[i2] + 60);
    }

    static void r() {
        for (int i2 = f198b - 1; i2 >= 0; i2--) {
            int i3 = f183H[i2];
            int i4 = f184I[i2];
            int i5 = f185J[i2];
            byte b2 = f192p[i2];
            f180q[i2] = 0;
            f181r[i2] = 0;
            f182s[i2] = 0;
            if (f194r[i2] == 0 || f170j[i2] == 0) {
                f190o[i2] = 0;
            } else if (f195x[i2] == 0) {
                T(i2);
                byte length = b2 == f193q[i2] - 1 ? f172l[i2] == 0 ? b2 : (byte) (f172l[i2] - 1) : (byte) ((b2 + 1) % f174c[i2].length);
                if (length != -1) {
                    int i6 = (f174c[i2][length] * 30) << 12;
                    int i7 = (f175d[i2][length] * 30) << 12;
                    int i8 = (f176e[i2][length] * 30) << 12;
                    int i9 = (f174c[i2][b2] * 30) << 12;
                    int i10 = (f175d[i2][b2] * 30) << 12;
                    int i11 = (f176e[i2][b2] * 30) << 12;
                    if (f197g[i2][length] != 0) {
                        f183H[i2] = i9 + ((f169m[i2] * (i6 - i9)) / f197g[i2][length]);
                        f184I[i2] = i10 + ((f169m[i2] * (i7 - i10)) / f197g[i2][length]);
                        f185J[i2] = i11 + ((f169m[i2] * (i8 - i11)) / f197g[i2][length]);
                        f180q[i2] = f177n[i2];
                        f181r[i2] = f178o[i2];
                        f182s[i2] = f179p[i2];
                        f177n[i2] = (short) (f183H[i2] >> 12);
                        f178o[i2] = (short) (f184I[i2] >> 12);
                        f179p[i2] = (short) (f185J[i2] >> 12);
                        f180q[i2] = (short) (f177n[i2] - f180q[i2]);
                        f181r[i2] = (short) (f178o[i2] - f181r[i2]);
                        f182s[i2] = (short) (f179p[i2] - f182s[i2]);
                    }
                    if (f173m[i2] == 1 && f169m[i2] < f197g[i2][length]) {
                        short[] sArr = f169m;
                        int i12 = i2;
                        sArr[i12] = (short) (sArr[i12] + 1);
                    } else if (f173m[i2] == -1 && f169m[i2] > 0) {
                        short[] sArr2 = f169m;
                        int i13 = i2;
                        sArr2[i13] = (short) (sArr2[i13] - 1);
                    }
                    if (f173m[i2] == 1) {
                        if (i6 == f183H[i2] && i7 == f184I[i2] && i8 == f185J[i2]) {
                            if (f194r[i2] > 0) {
                                byte[] bArr = f194r;
                                int i14 = i2;
                                bArr[i14] = (byte) (bArr[i14] - 1);
                            }
                            f192p[i2] = length;
                            f190o[i2] = 0;
                            f195x[i2] = f196f[i2][length];
                            if (f192p[i2] == f193q[i2] - 1 && (f194r[i2] == 0 || f172l[i2] == 0)) {
                                f170j[i2] = 0;
                            }
                            f169m[i2] = 1;
                        }
                    } else if (i9 == f183H[i2] && i10 == f184I[i2] && i11 == f185J[i2]) {
                        if (f194r[i2] > 0) {
                            byte[] bArr2 = f194r;
                            int i15 = i2;
                            bArr2[i15] = (byte) (bArr2[i15] - 1);
                        }
                        f195x[i2] = f196f[i2][b2];
                        if (f192p[i2] > 0) {
                            f169m[i2] = f197g[i2][f192p[i2]];
                        } else {
                            f169m[i2] = 1;
                        }
                        if (b2 > 0) {
                            f192p[i2] = (byte) (b2 - 1);
                        } else {
                            f170j[i2] = 0;
                        }
                        f190o[i2] = 0;
                    }
                }
            } else {
                f180q[i2] = 0;
                f181r[i2] = 0;
                f182s[i2] = 0;
                f190o[i2] = 0;
                if (f195x[i2] > 0) {
                    short[] sArr3 = f195x;
                    int i16 = i2;
                    sArr3[i16] = (short) (sArr3[i16] - 1);
                    if (f195x[i2] == 0) {
                        if (f173m[i2] == 1) {
                            if (f192p[i2] < f193q[i2] - 1 && f183H[i2] == ((f174c[i2][f192p[i2] + 1] * 30) << 12) && f184I[i2] == ((f175d[i2][f192p[i2] + 1] * 30) << 12) && f185J[i2] == ((f176e[i2][f192p[i2] + 1] * 30) << 12)) {
                                byte[] bArr3 = f192p;
                                int i17 = i2;
                                bArr3[i17] = (byte) (bArr3[i17] + 1);
                                f169m[i2] = 1;
                            } else {
                                f169m[i2] = 1;
                            }
                        } else if (f183H[i2] != ((f174c[i2][f192p[i2]] * 30) << 12) || f184I[i2] != ((f175d[i2][f192p[i2]] * 30) << 12) || f185J[i2] != ((f176e[i2][f192p[i2]] * 30) << 12)) {
                            f169m[i2] = f197g[i2][f192p[i2] + 1];
                        } else if (f192p[i2] > 0) {
                            byte[] bArr4 = f192p;
                            int i18 = i2;
                            bArr4[i18] = (byte) (bArr4[i18] - 1);
                            f169m[i2] = f197g[i2][f192p[i2] + 1];
                        } else {
                            f169m[i2] = 1;
                        }
                        if (f291W[10] > 0 && f292j[10][0] > 1) {
                            f190o[i2] = 1;
                        }
                        f191w[i2] = 0;
                    }
                }
            }
            S(i2);
        }
    }

    static void s() {
        for (int i2 = 0; i2 < aB; i2++) {
            if (f207R[i2] == 1) {
                int[] iArr = f202M;
                int i3 = i2;
                int i4 = iArr[i3];
                iArr[i3] = i4 - 1;
                if (i4 <= 0 && f205P[i2] > -600) {
                    if (f206Q[i2] == 0 && !f208r[i2]) {
                        f309g[f205P[i2] / 30][(f203N[i2] / 30) + ((f204O[i2] / 30) * f302e)] = 0;
                    }
                    int[] iArr2 = f206Q;
                    int i5 = i2;
                    iArr2[i5] = iArr2[i5] + 3;
                    int[] iArr3 = f205P;
                    int i6 = i2;
                    iArr3[i6] = iArr3[i6] - f206Q[i2];
                }
            }
            if (!f375z && f290d < 119 && f205P[i2] > -600 && Math.abs(f203N[i2] - f113o[0]) <= f41a && Math.abs(f204O[i2] - f114p[0]) <= b) {
                f288U[f290d] = f261h[14][0];
                f289V[f290d] = f262i[14][0];
                f284Q[f290d] = (short) (((18 * (f203N[i2] - f204O[i2])) / 30) + f314m);
                f285R[f290d] = (short) ((((((11 * (f203N[i2] + f204O[i2])) / 30) + f315n) + f316o) - ((22 * f205P[i2]) / 30)) + 1);
                if (m34a()) {
                    f276J[f290d] = 14;
                    f273G[f290d] = 0;
                    f272F[f290d] = (short) i2;
                    f274H[f290d] = f290d;
                    f275I[f290d] = 7;
                    f277K[f290d] = (short) f203N[i2];
                    f278L[f290d] = (short) f204O[i2];
                    f279M[f290d] = (short) (f205P[i2] - 2);
                    f280N[f290d] = 30;
                    f281O[f290d] = 30;
                    f282P[f290d] = 2;
                    f290d = (short) (f290d + 1);
                }
            }
        }
    }

    static void b(int i2, int i3, int i4, int i5, int i6, int i7) {
        f117s[i2] = 0;
        f118t[i2] = 0;
        f119u[i2] = 0;
        f113o[i2] = i5;
        f114p[i2] = i6;
        f115q[i2] = i7;
        f110l[i2] = i5 / 30;
        f111m[i2] = i6 / 30;
        f112n[i2] = i7 / 30;
        f339aG[i2] = 61440;
        f340aH[i2] = i3;
        f341aI[i2] = i4;
        n(i2, 5);
        if (i2 != 1) {
            CGame.b(f122x[i2] == 3 ? 15 : 25);
        }
    }

    static void U(int i2) {
        for (int i3 = 0; i3 < aD; i3++) {
            for (int i4 = 0; i4 < 4; i4++) {
                if ((f216V[i3] == 1 || f223ac[(i3 * 4) + i4] > 0) && f222ab[(i3 * 4) + i4] >= 0 && f221aa[(i3 * 4) + i4] <= 0 && f223ac[(i3 * 4) + i4] == 2 && f115q[i2] == f219Y[i3]) {
                    if (i4 == 0) {
                        if (f113o[i2] == f217W[i3] && f114p[i2] + 30 == f218X[i3]) {
                            b(i2, 1, 1, f217W[i3], f218X[i3] - 30, f219Y[i3]);
                        }
                    } else if (i4 == 1) {
                        if (f113o[i2] - 30 == f217W[i3] && f114p[i2] == f218X[i3]) {
                            b(i2, 2, 1, f217W[i3] + 30, f218X[i3], f219Y[i3]);
                        }
                    } else if (i4 == 2) {
                        if (f113o[i2] == f217W[i3] && f114p[i2] - 30 == f218X[i3]) {
                            b(i2, 1, -1, f217W[i3], f218X[i3] + 30, f219Y[i3]);
                        }
                    } else if (i4 == 3 && f113o[i2] + 30 == f217W[i3] && f114p[i2] == f218X[i3]) {
                        b(i2, 2, -1, f217W[i3] - 30, f218X[i3], f219Y[i3]);
                    }
                }
            }
        }
    }

    static int m54f(int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < 4; i4++) {
            if ((f216V[i2] == 1 || f223ac[(i2 * 4) + i4] > 0) && f222ab[(i2 * 4) + i4] >= 0 && f221aa[(i2 * 4) + i4] <= 0) {
                int[] iArr = f223ac;
                int i5 = (i2 * 4) + i4;
                iArr[i5] = iArr[i5] + 1;
                if (f223ac[(i2 * 4) + i4] == f292j[6][3]) {
                    f223ac[(i2 * 4) + i4] = 0;
                    f221aa[(i2 * 4) + i4] = f222ab[(i2 * 4) + i4];
                }
            }
            if (f223ac[(i2 * 4) + i4] > i3) {
                i3 = f223ac[(i2 * 4) + i4] + 1;
            }
            if (f216V[i2] == 1) {
                int[] iArr2 = f221aa;
                int i6 = (i2 * 4) + i4;
                iArr2[i6] = iArr2[i6] - 1;
            }
        }
        return i3;
    }

    static void m55j(int i2, int i3) {
        if (f290d < 119) {
            if ((f219Y[i3] / 30) + 2 <= f308f) {
                if ((((f219Y[i3] / 30) + 2 <= 0 || (f219Y[i3] / 30) + 2 > f308f || (f217W[i3] / 30) + ((f218X[i3] / 30) * f302e) < 0 || (f217W[i3] / 30) + ((f218X[i3] / 30) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[(f219Y[i3] / 30) + 2][(f217W[i3] / 30) + ((f218X[i3] / 30) * f302e)]) != 0) {
                    return;
                }
            }
            if (f295d[6][2][i2] != -1) {
                f288U[f290d] = f261h[6][2];
                f289V[f290d] = f261h[6][2];
                f284Q[f290d] = (short) ((((f217W[i3] - f218X[i3]) / 30) + f312k) * 18);
                f285R[f290d] = (short) ((((1 + ((((f217W[i3] + f218X[i3]) / 30) + f313l) * 11)) + (f308f * 22)) - ((f219Y[i3] / 30) * 22)) - 22);
                if (m34a()) {
                    f276J[f290d] = 6;
                    f272F[f290d] = (short) i3;
                    f273G[f290d] = f295d[6][2][i2];
                    f274H[f290d] = f290d;
                    f275I[f290d] = 2;
                    f277K[f290d] = (short) f217W[i3];
                    f278L[f290d] = (short) f218X[i3];
                    f279M[f290d] = (short) f219Y[i3];
                    f280N[f290d] = 30;
                    f281O[f290d] = 30;
                    f282P[f290d] = 30;
                    f290d = (short) (f290d + 1);
                }
            }
        }
    }

    static void m56k(int i2, int i3) {
        for (int i4 = 0; i4 < 4; i4++) {
            if (f290d < 119) {
                if ((f216V[i3] == 1 || f223ac[(i3 * 4) + i4] > 0) && f222ab[(i3 * 4) + i4] >= 0 && f221aa[(i3 * 4) + i4] <= 0 && f295d[6][i4 + 3][f223ac[(i3 * 4) + i4]] != -1) {
                    short s2 = 0;
                    short s3 = 0;
                    if (f295d[6][i4 + 3][f223ac[(i3 * 4) + i4]] != -1) {
                        s2 = f261h[6][f295d[6][i4 + 3][f223ac[(i3 * 4) + i4]]];
                        s3 = f262i[6][f295d[6][i4 + 3][f223ac[(i3 * 4) + i4]]];
                    }
                    f288U[f290d] = s2;
                    f289V[f290d] = s3;
                    f284Q[f290d] = (short) (((((f217W[i3] - f218X[i3]) / 30) + f312k) * 18) + f293b[6][i4 + 3][f223ac[(i3 * 4) + i4]]);
                    f285R[f290d] = (short) (((((1 + ((((f217W[i3] + f218X[i3]) / 30) + f313l) * 11)) + (f308f * 22)) - ((f219Y[i3] / 30) * 22)) + f294c[6][i4 + 3][f223ac[(i3 * 4) + i4]]) - 22);
                    if (m34a()) {
                        int i5 = 0;
                        int i6 = 0;
                        if (i4 == 0) {
                            i6 = -30;
                        } else if (i4 == 1) {
                            i5 = 30;
                        } else if (i4 == 2) {
                            i6 = 30;
                        } else {
                            i5 = -30;
                        }
                        f276J[f290d] = 6;
                        f272F[f290d] = (short) i3;
                        f273G[f290d] = f295d[6][i4 + 3][f223ac[(i3 * 4) + i4]];
                        f274H[f290d] = f290d;
                        f275I[f290d] = 2;
                        f277K[f290d] = (short) (f217W[i3] + i5);
                        f278L[f290d] = (short) (f218X[i3] + i6);
                        f279M[f290d] = (short) f219Y[i3];
                        f280N[f290d] = 15;
                        f281O[f290d] = 15;
                        f282P[f290d] = 15;
                        f290d = (short) (f290d + 1);
                    }
                } else if (i4 != 1) {
                    if (i4 == 2) {
                        if ((f219Y[i3] / 30) + 1 <= f308f) {
                            if ((((f219Y[i3] / 30) + 1 <= 0 || (f219Y[i3] / 30) + 1 > f308f || (f217W[i3] / 30) + (((f218X[i3] / 30) + 1) * f302e) < 0 || (f217W[i3] / 30) + (((f218X[i3] / 30) + 1) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[(f219Y[i3] / 30) + 1][(f217W[i3] / 30) + (((f218X[i3] / 30) + 1) * f302e)]) == 0) {
                            }
                        } else if (f295d[6][0][i2] != -1) {
                            f288U[f290d] = f261h[6][1];
                            f289V[f290d] = f262i[6][1];
                            f284Q[f290d] = (short) ((((f217W[i3] - f218X[i3]) / 30) + f312k) * 18);
                            f285R[f290d] = (short) ((((1 + ((((f217W[i3] + f218X[i3]) / 30) + f313l) * 11)) + (f308f * 22)) - ((f219Y[i3] / 30) * 22)) - 11);
                            if (m34a()) {
                                f276J[f290d] = 6;
                                f272F[f290d] = (short) i3;
                                f273G[f290d] = f295d[6][0][i2];
                                f274H[f290d] = f290d;
                                f275I[f290d] = 2;
                                f277K[f290d] = (short) f217W[i3];
                                f278L[f290d] = (short) ((f218X[i3] + 30) - 1);
                                f279M[f290d] = (short) f219Y[i3];
                                f280N[f290d] = 30;
                                f281O[f290d] = 1;
                                f282P[f290d] = 30;
                                f290d = (short) (f290d + 1);
                            }
                        }
                    }
                } else if ((f219Y[i3] / 30) + 1 <= f308f) {
                    if ((((f219Y[i3] / 30) + 1 <= 0 || (f219Y[i3] / 30) + 1 > f308f || ((f217W[i3] / 30) + 1) + ((f218X[i3] / 30) * f302e) < 0 || ((f217W[i3] / 30) + 1) + ((f218X[i3] / 30) * f302e) >= f302e * f303f) ? (byte) 0 : f309g[(f219Y[i3] / 30) + 1][(f217W[i3] / 30) + 1 + ((f218X[i3] / 30) * f302e)]) == 0) {
                    }
                } else if (f295d[6][1][i2] != -1) {
                    f288U[f290d] = f261h[6][0];
                    f289V[f290d] = f262i[6][0];
                    f284Q[f290d] = (short) (((((f217W[i3] - f218X[i3]) / 30) + f312k) * 18) + 18);
                    f285R[f290d] = (short) ((((1 + ((((f217W[i3] + f218X[i3]) / 30) + f313l) * 11)) + (f308f * 22)) - ((f219Y[i3] / 30) * 22)) - 11);
                    if (m34a()) {
                        f276J[f290d] = 6;
                        f272F[f290d] = (short) i3;
                        f273G[f290d] = f295d[6][1][i2];
                        f274H[f290d] = f290d;
                        f275I[f290d] = 2;
                        f277K[f290d] = (short) ((f217W[i3] + 30) - 1);
                        f278L[f290d] = (short) f218X[i3];
                        f279M[f290d] = (short) f219Y[i3];
                        f280N[f290d] = 1;
                        f281O[f290d] = 30;
                        f282P[f290d] = 30;
                        f290d = (short) (f290d + 1);
                    }
                }
            }
        }
    }

    static void t() {
        for (int i2 = 0; i2 < aD; i2++) {
            int iM54f = m54f(i2);
            if (!f375z && Math.abs(f217W[i2] - f113o[0]) <= f41a && Math.abs(f218X[i2] - f114p[0]) <= b) {
                m55j(iM54f, i2);
                m56k(iM54f, i2);
            }
        }
    }

    static void u() {
        if (f375z) {
            return;
        }
        for (int i2 = 0; i2 < aG; i2++) {
            if (f235s[i2] && f290d < 119 && Math.abs(f230ad[i2] - f113o[0]) <= f41a && Math.abs(f231ae[i2] - f114p[0]) <= b) {
                short s2 = f295d[7][0][f234ag[i2]];
                f288U[f290d] = f261h[7][s2];
                f289V[f290d] = f262i[7][s2];
                f284Q[f290d] = (short) ((-11) + f293b[7][0][f234ag[i2]] + ((18 * (f230ad[i2] - f231ae[i2])) / 30) + f314m);
                f285R[f290d] = (short) (((((((-5) + f294c[7][0][f234ag[i2]]) + ((11 * (f230ad[i2] + f231ae[i2])) / 30)) + f315n) + f316o) - ((f232af[i2] * 22) / 30)) - 22);
                if (m34a()) {
                    f276J[f290d] = 7;
                    f272F[f290d] = (short) i2;
                    f273G[f290d] = s2;
                    f274H[f290d] = f290d;
                    f275I[f290d] = 8;
                    f277K[f290d] = (short) f230ad[i2];
                    f278L[f290d] = (short) f231ae[i2];
                    f279M[f290d] = (short) f232af[i2];
                    f280N[f290d] = 20;
                    f281O[f290d] = 20;
                    f282P[f290d] = 20;
                    f290d = (short) (f290d + 1);
                }
            }
            f234ag[i2] = (f234ag[i2] + 1) % f292j[7][0];
        }
    }

    static void v() {
        if (Math.abs((aR * 30) - f113o[0]) > 2 * f41a || Math.abs((aS * 30) - f114p[0]) > 2 * b) {
            return;
        }
        if (f317p >= 60) {
            aU += aV;
            if (aU >= f292j[8][0]) {
                aU = 0;
            }
            f317p = (short) 0;
        } else {
            f317p = (short) (f317p + 60);
        }
        f288U[f290d] = f261h[8][aU];
        f289V[f290d] = f262i[8][aU];
        f284Q[f290d] = (short) ((-36) + (((aR - aS) + f312k) * 18));
        f285R[f290d] = (short) ((-32) + ((aR + aS + f313l) * 11) + ((f308f - aT) * 22) + 11);
        if (m34a()) {
            f276J[f290d] = 8;
            f273G[f290d] = (short) aU;
            f274H[f290d] = f290d;
            f275I[f290d] = 12;
            f277K[f290d] = (short) ((aR - 1) * 30);
            f278L[f290d] = (short) ((aS - 1) * 30);
            f279M[f290d] = (short) (aT * 30);
            f280N[f290d] = 90;
            f281O[f290d] = 90;
            f282P[f290d] = 1;
            f290d = (short) (f290d + 1);
        }
    }

    static void w() {
        for (int i2 = 0; i2 < aC; i2++) {
            if (f212s[i2] != 0) {
                if (!f375z && f290d < 119) {
                    short s2 = f295d[12][0][f214u[i2]];
                    f288U[f290d] = f261h[12][s2];
                    f289V[f290d] = f262i[12][s2];
                    f284Q[f290d] = (short) (f293b[12][0][f214u[i2]] + ((((f209S[i2] - f210T[i2]) / 30) + f312k) * 18));
                    f285R[f290d] = (short) ((((1 + f294c[12][0][f214u[i2]]) + ((((f209S[i2] + f210T[i2]) / 30) + f313l) * 11)) + (f308f * 22)) - ((f211U[i2] / 30) * 22));
                    if (m34a()) {
                        f276J[f290d] = 12;
                        f272F[f290d] = (short) i2;
                        f273G[f290d] = s2;
                        f274H[f290d] = f290d;
                        f275I[f290d] = 11;
                        f277K[f290d] = (short) f209S[i2];
                        f278L[f290d] = (short) f210T[i2];
                        f279M[f290d] = (short) f211U[i2];
                        f280N[f290d] = 30;
                        f281O[f290d] = 30;
                        f282P[f290d] = 1;
                        f290d = (short) (f290d + 1);
                    }
                }
                if (f215y[i2] >= f296e[12][0][f214u[i2]]) {
                    if (f213t[i2] == 0) {
                        f214u[i2] = (byte) ((f214u[i2] + 1) % f292j[12][0]);
                    } else {
                        f214u[i2] = (byte) (((f214u[i2] - 1) + f292j[12][0]) % f292j[12][0]);
                    }
                    f215y[i2] = 0;
                }
                short[] sArr = f215y;
                int i3 = i2;
                sArr[i3] = (short) (sArr[i3] + 60);
            }
        }
    }

    static void V(int i2) {
        if (f145a[i2] == 0) {
            short s2 = f146f[i2];
            if (f192p[s2] < f193q[s2] - 1) {
                f170j[s2] = 2;
            }
            if (f173m[s2] == -1) {
                f173m[s2] = 1;
                f194r[s2] = -1;
                return;
            }
            return;
        }
        if (f145a[i2] != 1) {
            if (f145a[i2] == 2) {
                f356v = true;
            }
        } else if (f147g[i2] == 1) {
            f216V[f146f[i2]] = 1;
        } else {
            f216V[f146f[i2]] = 0;
        }
    }

    static void W(int i2) {
        if (f145a[i2] == 0) {
            short s2 = f146f[i2];
            if (f192p[s2] > 0) {
                f170j[s2] = 2;
            }
            if (f173m[s2] == 1) {
                f173m[s2] = -1;
                f194r[s2] = -1;
                return;
            }
            return;
        }
        if (f145a[i2] != 1) {
            if (f145a[i2] == 2) {
                f356v = false;
            }
        } else if (f147g[i2] == 1) {
            f216V[f146f[i2]] = 0;
        } else {
            f216V[f146f[i2]] = 1;
        }
    }

    static void m57l(int i2, int i3) {
        if (f145a[i2] == 0) {
            short s2 = f146f[i2];
            f170j[s2] = 2;
            if (f291W[10] <= 0 || f292j[10][0] <= 1) {
                f190o[s2] = 0;
            } else {
                f190o[s2] = 1;
            }
            f191w[s2] = 0;
            if (f147g[i2] == 0) {
                f194r[f146f[i2]] = -1;
            } else if (f194r[f146f[i2]] == -1) {
                f194r[f146f[i2]] = (byte) f147g[i2];
            } else {
                byte[] bArr = f194r;
                short s3 = f146f[i2];
                bArr[s3] = (byte) (bArr[s3] + f147g[i2]);
            }
            if (f173m[s2] == -1) {
                f173m[s2] = 1;
                f194r[s2] = -1;
                return;
            }
            return;
        }
        if (f145a[i2] != 1) {
            if (f145a[i2] == 2) {
                f356v = !f356v;
                return;
            }
            if (f145a[i2] == 3) {
                short s4 = f146f[i2];
                if (f160q[s4]) {
                    if (f152c[s4] == 0 || f153d[s4] < f152c[s4]) {
                        f160q[s4] = false;
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i3 != 1) {
            f216V[f146f[i2]] = f147g[i2];
        } else if (f216V[f146f[i2]] == 1) {
            f216V[f146f[i2]] = 0;
        } else {
            f216V[f146f[i2]] = 1;
        }
        for (int i4 = f146f[i2] * 4; i4 < (f146f[i2] * 4) + 4; i4++) {
            if (f222ab[i4] >= 0) {
                f221aa[i4] = f220Z[i4];
                if (f222ab[i4] >= 0) {
                    f223ac[i4] = 1;
                } else {
                    f223ac[i4] = 0;
                }
            }
        }
    }

    static void m58m(int i2, int i3) {
        if (f154e[i3] == 0) {
            int i4 = f157i[i3] == -1 ? i3 : f157i[i3];
            for (int i5 = 0; i5 < f161j[i4]; i5++) {
                W(f162b[i4][i5]);
            }
        }
    }

    static boolean m59g(int i2) {
        short s2;
        short s3 = f143e[i2];
        f143e[i2] = -1;
        short s4 = 0;
        while (true) {
            s2 = s4;
            if (s2 >= aw) {
                f143e[i2] = -1;
                if (s3 == -1) {
                    return false;
                }
                m58m(i2, (int) s3);
                return false;
            }
            if ((f350aR[i2] != 2 || (f333aA[i2] >> 12) <= 1) && !f160q[s2] && f110l[i2] == f148B[s2] / 30 && f111m[i2] == f149C[s2] / 30 && f115q[i2] == f150D[s2] && (i2 != 1 || f154e[s2] == 0)) {
                break;
            }
            s4 = (short) (s2 + 1);
        }
        f160q[s2] = true;
        byte[] bArr = f153d;
        bArr[s2] = (byte) (bArr[s2] + 1);
        f143e[i2] = s2;
        short s5 = f157i[s2] == -1 ? s2 : f157i[s2];
        int i3 = f159h[s5] + 1;
        boolean z2 = false;
        if (i3 > 0) {
            int i4 = 0;
            for (int i5 = 0; i5 < aw; i5++) {
                if (i5 == s5 || f157i[i5] == s5) {
                    if (f160q[i5]) {
                        i4++;
                    } else if (i5 < s2 && f158g[s5] == 1) {
                        for (int i6 = 0; i6 < aw; i6++) {
                            if (i6 == s5 || f157i[i6] == s5) {
                                f160q[i6] = false;
                            }
                        }
                        break;
                    }
                }
                if (i4 == i3) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = true;
        }
        if (z2) {
            for (int i7 = 0; i7 < f161j[s5]; i7++) {
                if (s3 != f143e[i2]) {
                    m57l((int) f162b[s5][i7], (int) f154e[s2]);
                }
            }
        }
        if (s3 != -1 && s2 != s3) {
            m58m(i2, (int) s3);
        }
        if (f154e[s2] == 2) {
            return true;
        }
        f160q[s2] = false;
        return true;
    }

    static void X(int i2) {
        short s2 = 0;
        while (true) {
            short s3 = s2;
            if (s3 >= ax) {
                return;
            }
            if (f110l[i2] == f164E[s3] / 30 && f111m[i2] == f165F[s3] / 30 && f115q[i2] == f166G[s3]) {
                ay = s3;
                m35e((int) f167k[s3], (int) f168l[s3]);
                return;
            }
            s2 = (short) (s3 + 1);
        }
    }

    static void x() {
        for (int i2 = 0; i2 < aw; i2++) {
            if (f155f[i2] == 1) {
                f148B[i2] = f177n[f156h[i2]];
                f149C[i2] = f178o[f156h[i2]];
                f150D[i2] = f179p[f156h[i2]];
            }
            if (f151b[i2] != 0 && ((f151b[i2] != 2 || CGame.m1a(100) < 20 || at % (i2 * 50) == 0 || at % (i2 * 50) == 1 || at % (i2 * 50) == 2) && !f375z && f290d < 119 && Math.abs(f148B[i2] - f113o[0]) <= f41a && Math.abs(f149C[i2] - f114p[0]) <= b)) {
                int i3 = 7;
                int i4 = 24;
                int i5 = 0;
                if (f160q[i2]) {
                    i5 = 1;
                    i3 = 8;
                    i4 = 27;
                }
                f288U[f290d] = f261h[15 + i5][0];
                f289V[f290d] = f262i[15 + i5][0];
                f284Q[f290d] = (short) (i3 + ((((f148B[i2] - f149C[i2]) + (f312k * 30)) * 18) / 30));
                f285R[f290d] = (short) ((((i4 + ((((f148B[i2] + f149C[i2]) + (f313l * 30)) * 11) / 30)) + (f308f * 22)) - ((f150D[i2] * 22) / 30)) - 22);
                if (m34a()) {
                    f276J[f290d] = (short) (15 + i5);
                    f272F[f290d] = (short) i2;
                    f273G[f290d] = 0;
                    f274H[f290d] = f290d;
                    f275I[f290d] = 10;
                    f277K[f290d] = (short) f148B[i2];
                    f278L[f290d] = (short) f149C[i2];
                    f279M[f290d] = (short) f150D[i2];
                    f280N[f290d] = 20;
                    f281O[f290d] = 20;
                    f282P[f290d] = (short) (f160q[i2] ? 1 : 20);
                    f290d = (short) (f290d + 1);
                }
            }
        }
    }

    static void y() {
        if (ay == -1) {
            return;
        }
        if ((f333aA[0] >> 12) > 3) {
            if (f74m) {
                l();
            }
        } else {
            if (f74m || aA != 0) {
                return;
            }
            m35e((int) f167k[ay], (int) f168l[ay]);
        }
    }

    static void Y(int i2) {
        if (f143e[i2] == -1 || f154e[f143e[i2]] != 0) {
            return;
        }
        short s2 = f157i[f143e[i2]] == -1 ? f143e[i2] : f157i[f143e[i2]];
        char c2 = 0;
        if (f110l[i2] != f148B[f143e[i2]] / 30 || f111m[i2] != f149C[f143e[i2]] / 30 || f115q[i2] != f150D[f143e[i2]]) {
            c2 = 2;
        } else if ((f350aR[i2] == 1 || f350aR[i2] == 0) && (f333aA[i2] >> 12) <= 1) {
            c2 = 1;
        } else if ((f350aR[i2] == 2 || f350aR[i2] == 1 || f350aR[i2] == 0) && (f333aA[i2] >> 12) > 3) {
            c2 = 2;
        }
        for (int i3 = 0; i3 < f161j[s2]; i3++) {
            if (c2 == 1) {
                V(f162b[s2][i3]);
            } else if (c2 == 2) {
                W(f162b[s2][i3]);
            }
        }
    }

    static void z() {
        for (int i2 = 0; i2 < ax; i2++) {
            if (!f375z && f290d < 119) {
                f288U[f290d] = f261h[22][0];
                f289V[f290d] = f262i[22][0];
                f284Q[f290d] = (short) (12 + ((((f164E[i2] - f165F[i2]) + (f312k * 30)) * 18) / 30));
                f285R[f290d] = (short) ((((28 + ((((f164E[i2] + f165F[i2]) + (f313l * 30)) * 11) / 30)) + (f308f * 22)) - ((f166G[i2] * 22) / 30)) - 22);
                if (m34a()) {
                    int i3 = ((at / 2) % (f292j[22][0] + 2)) - 2;
                    if (i3 < 0) {
                        i3 = 0;
                    }
                    f276J[f290d] = 22;
                    f272F[f290d] = (short) i2;
                    f273G[f290d] = (short) i3;
                    f274H[f290d] = f290d;
                    f275I[f290d] = 13;
                    f277K[f290d] = (short) f164E[i2];
                    f278L[f290d] = (short) f165F[i2];
                    f279M[f290d] = (short) f166G[i2];
                    f280N[f290d] = 20;
                    f281O[f290d] = 20;
                    f282P[f290d] = 20;
                    f290d = (short) (f290d + 1);
                }
            }
        }
    }

    static void A() {
        if (!f74m) {
            if (aA > 0) {
                aA--;
                return;
            }
            return;
        }
        if (az != 0) {
            az--;
            return;
        }
        if (O != -1) {
            if (O != -1 && f169m[O] == 1 && f192p[O] == 0 && f195x[O] == f196f[O][0]) {
                O = -1;
                return;
            }
            return;
        }
        if (M <= J && f73a[M * 3] == L) {
            ci = 1;
            m25d(m24c((int) f73a[(M * 3) + 1]), (int) f73a[(M * 3) + 2]);
            ci = 0;
            M++;
        }
        L++;
        if (L >= K) {
            l();
        }
    }

    static void B() {
        for (int i2 = 1; i2 >= 0; i2--) {
            if (i2 != 1 || f74m || aA != 0) {
                if (!f125b[i2]) {
                    U(i2);
                    m40i(i2, 0);
                    R(i2);
                    I(i2);
                    P(i2);
                    Y(i2);
                }
                O(i2);
            }
        }
    }

    static void C() {
        if (CGame.d != 3) {
            D();
            return;
        }
        /* Level transitions null f309g (and related arrays) until the new map finishes
         * loading; the timer can fire C() in that window. Skip the frame to avoid
         * NPEs in t/r/s/x/z/u/w/v/y/B/b which all index into f309g. */
        if (f309g == null) {
            return;
        }
        if (f50c) {
            if (f377g > 0) {
                f49b -= f377g;
            } else {
                f377g -= 100;
            }
            if (f49b <= 0) {
                ab(12);
                return;
            }
        }
        if (d) {
            ab(6);
            d = false;
            return;
        }
        f53f++;
        if (f334aB[0] != 0 || f117s[0] != 0 || f118t[0] != 0 || f119u[0] != 0) {
            f53f = 0;
        }
        if (!f353s && f112n[0] < 0) {
            f353s = true;
            x++;
        } else if (f112n[0] >= 0) {
            f353s = false;
        }
        if (f353s && f115q[0] < -600) {
            o();
            return;
        }
        A();
        z++;
        f290d = (short) 0;
        t();
        r();
        s();
        x();
        z();
        u();
        w();
        v();
        y();
        B();
        b(false);
        n();
    }

    static void D() {
        switch (CGame.d) {
            case 2:
                if (S < 8) {
                    if ((CGame.e == 0 || CGame.e == 18 || CGame.e == 19 || CGame.e == 13 || CGame.e == 6) && P >= f292j[13][0] + 5) {
                        S++;
                    } else if (CGame.e != 0 && CGame.e != 18 && CGame.e != 19 && CGame.e != 13 && CGame.e != 6) {
                        S++;
                    }
                }
                P++;
                if (T >= 0) {
                    int i2 = T;
                    T = i2 - 1;
                    if (i2 == 0) {
                        ab(U);
                    }
                }
                break;
            case 4:
                if (S < 8) {
                    S++;
                }
                if (T >= 0) {
                    int i3 = T;
                    T = i3 - 1;
                    if (i3 == 0) {
                        ab(U);
                    }
                }
                break;
            case 5:
                E();
                break;
            case 6:
                if (S < 5) {
                    S++;
                }
                if (T > 0) {
                    T--;
                    if (T == 0) {
                        CGame.d = 3;
                    }
                }
                break;
            case 7:
                if (S < 8) {
                    S++;
                }
                if (T >= 0) {
                    int i4 = T;
                    T = i4 - 1;
                    if (i4 == 0) {
                        ab(U);
                    }
                }
                break;
            case 8:
                if (S < 8) {
                    S++;
                }
                if (T >= 0) {
                    int i5 = T;
                    T = i5 - 1;
                    if (i5 == 0) {
                        ab(U);
                    }
                }
                break;
            case 9:
                if (T > 0) {
                    T--;
                    if (T == 0) {
                        ab(U);
                    }
                }
                break;
            case 10:
                if (S < 8) {
                    S++;
                } else if (bz == 0) {
                    w++;
                }
                if (T >= 0) {
                    int i6 = T;
                    T = i6 - 1;
                    if (i6 == 0) {
                        ab(U);
                    }
                }
                break;
            case 11:
                if (S < 8) {
                    S++;
                }
                if (T >= 0) {
                    int i7 = T;
                    T = i7 - 1;
                    if (i7 == 0) {
                        ab(U);
                    }
                }
                F();
                p++;
                break;
            case 12:
                if (S < 5) {
                    S++;
                } else if (e) {
                    if (!f) {
                        f51d += f52e;
                        aX -= (f52e * 3) >> 12;
                    } else {
                        aX -= (f52e * 3) >> 12;
                    }
                }
                break;
            case 13:
                if (S < 8) {
                    S++;
                }
                if (T >= 0) {
                    int i8 = T;
                    T = i8 - 1;
                    if (i8 == 0) {
                        ab(U);
                    }
                }
                break;
            case 17:
                S++;
                if (T == -1 && S > 17) {
                    b(aM, true);
                    CGame.a(100);
                    T = 8;
                } else if (T > 0) {
                    T--;
                    if (T == 0) {
                        ab(3);
                        C();
                    }
                }
                break;
            case 18:
                if (S < 8) {
                    S++;
                }
                if (T >= 0) {
                    int i9 = T;
                    T = i9 - 1;
                    if (i9 == 0) {
                        ab(U);
                    }
                }
                break;
            case 19:
            case 23:
            case 24:
                if (S < 8) {
                    S++;
                }
                if (T >= 0) {
                    int i10 = T;
                    T = i10 - 1;
                    if (i10 == 0) {
                        ab(U);
                    }
                }
                break;
            case 20:
                if (S < 8) {
                    S++;
                }
                if (T >= 0) {
                    int i11 = T;
                    T = i11 - 1;
                    if (i11 == 0) {
                        ab(U);
                    }
                }
                break;
            case 28:
                if (S < 8) {
                    S++;
                }
                if (T >= 0) {
                    int i12 = T;
                    T = i12 - 1;
                    if (i12 == 0) {
                        ab(U);
                    }
                }
                break;
        }
    }

    static void E() {
        if (f76n) {
            if (ab == 0 || ac == 0) {
                int i2 = bz;
                int i3 = f56g;
                if (i3 == f422g.length - 1 && m32a() < m33b()) {
                    i3 -= 3;
                }
                int length = f422g.length + 1;
                switch (aa) {
                    case 1:
                        if (bz == length - 1) {
                            bz = f422g.length - 1;
                        } else if (bz == 0) {
                            bz = length - 1;
                        } else if (bz < 5) {
                            bz = 0;
                        } else {
                            bz -= 5;
                        }
                        if (bz < 0) {
                            bz = length - 1;
                        }
                        while (bz != length - 1 && bz > i3) {
                            bz--;
                        }
                        break;
                    case 2:
                        do {
                            bz = ((bz - 1) + length) % length;
                            if (bz == length - 1) {
                                break;
                            }
                        } while (bz > i3);
                        break;
                    case 5:
                        do {
                            bz = (bz + 1) % length;
                            if (bz == length - 1) {
                                break;
                            }
                        } while (bz > i3);
                        break;
                    case 6:
                        if (bz < i3 - 5) {
                            bz += 5;
                        } else if (bz < i3) {
                            bz = i3;
                        } else if (bz == length - 1) {
                            bz = 0;
                        } else if (bz == i3) {
                            bz = length - 1;
                        }
                        break;
                }
                if (bz != i2) {
                    V = -3;
                    if (i2 >= 0 && i2 < f422g.length) {
                        f54b[i2] = 15;
                        f55c[i2] = m30a(f358aV[at % f358aV.length], 16777215, 30);
                    }
                    int i4 = bz / 5;
                    int i5 = i2 / 5;
                    int length2 = ((f422g.length + 5) - 1) / 5;
                    int i6 = (((i3 + 1) + 5) - 1) / 5;
                    int i7 = 0;
                    if (bz != length - 1 && i4 != Y) {
                        if (i4 == 0) {
                            i7 = 0;
                        } else if (i4 == length2 - 1) {
                            i7 = 21 * (i4 - 3);
                        } else if (i4 < Y) {
                            i7 = i4 < length2 - 2 ? 21 * (i4 - 1) : 21 * (i4 - 2);
                        } else if (i4 > Y) {
                            i7 = i4 > 2 ? 21 * (i4 - 2) : 21 * (i4 - 1);
                        }
                        Y = i4;
                        W = i7;
                    }
                }
                ab++;
                if (ac == 0) {
                    ac = 1;
                }
            } else {
                ac--;
            }
        }
        int i8 = Math.abs(X - W) > 21 ? 1 : 4;
        if (X < W) {
            X += 21 / i8;
            if (X > W) {
                X = W;
            }
        } else if (X > W) {
            X -= 21 / i8;
            if (X < W) {
                X = W;
            }
        }
        if (S < 8) {
            S++;
        }
        for (int i9 = 0; i9 < f422g.length; i9++) {
            if (f54b[i9] > 0) {
                int[] iArr = f54b;
                int i10 = i9;
                iArr[i10] = iArr[i10] - 1;
            }
        }
        if (V < 7) {
            V++;
        }
        if (T >= 0) {
            int i11 = T;
            T = i11 - 1;
            if (i11 == 0) {
                ab(U);
            }
        }
    }

    static void F() {
        int length = 66 * (((((2 + f422g.length) + 3) - 1) / 3) - 2);
        if (!f76n) {
            q = 0;
        } else if (ab == 0 || ac == 0) {
            int i2 = bz;
            int length2 = f422g.length + 1;
            switch (aa) {
                case 1:
                    q = -1;
                    if (n == o && o - 66 >= 0) {
                        o -= 66;
                    }
                    break;
                case 6:
                    q = 1;
                    if (n == o && o + 66 <= length) {
                        o += 66;
                    }
                    break;
            }
            ab++;
            if (ac == 0) {
                ac = 1;
            }
        } else {
            ac--;
        }
        int i3 = ab > 7 ? 16 : ab > 4 ? 12 : 8;
        if (n < o) {
            n += i3;
            if (n > o) {
                n = o;
                return;
            }
            return;
        }
        if (n > o) {
            n -= i3;
            if (n < o) {
                n = o;
            }
        }
    }

    static void G() {
        int i2;
        int i3;
        int i4;
        int i5;
        if (f56g > 0) {
            i5 = -1;
            int i6 = 0 + 1;
            i2 = 0;
            i4 = i6 + 1;
            i3 = i6;
        } else {
            i2 = -1;
            i3 = -1;
            i4 = 0 + 1;
            i5 = 0;
        }
        int i7 = i4;
        int i8 = i4 + 1;
        int i9 = i8 + 1;
        if (bz == i2) {
            aM = k;
            aa(17);
            return;
        }
        if (bz == i3) {
            aa(5);
            return;
        }
        if (bz == i7) {
            aa(11);
            return;
        }
        if (bz == i8) {
            aa(2);
        } else if (bz == i5) {
            aM = f56g + 1;
            aa(17);
        }
    }

    static void H() {
        f110l = new int[2];
        f111m = new int[2];
        f112n = new int[2];
        f113o = new int[2];
        f114p = new int[2];
        f115q = new int[2];
        f116r = new int[2];
        f117s = new int[2];
        f118t = new int[2];
        f119u = new int[2];
        f120v = new int[2];
        f121w = new int[2];
        f122x = new int[2];
        f123y = new int[2];
        f124a = new boolean[2];
        f125b = new boolean[2];
        f126z = new int[2];
        f127A = new int[2];
        f128a = new int[2][2][24];
        f129c = new boolean[2];
        f130d = new boolean[2];
        f131e = new boolean[2];
        f132f = new boolean[2];
        f133g = new boolean[2];
        f134h = new boolean[2];
        f135i = new boolean[2];
        f136j = new boolean[2];
        f137k = new boolean[2];
        f138l = new boolean[2];
        f139m = new boolean[2];
        f140n = new boolean[2];
        f141o = new boolean[2];
        f142p = new boolean[2];
        f143e = new short[2];
        f332y = new boolean[2];
        f333aA = new int[2];
        f334aB = new int[2];
        f335aC = new int[2];
        f336aD = new int[2];
        f337aE = new int[2];
        f338aF = new int[2];
        f339aG = new int[2];
        f340aH = new int[2];
        f341aI = new int[2];
        f344aL = new int[2];
        f345aM = new int[2];
        f346aN = new int[2];
        f347aO = new int[2];
        f348aP = new int[2];
        f349aQ = new int[2];
        f350aR = new int[2];
        f351aS = new int[2];
        f352aT = new int[2];
        f105b = new short[2];
        f106c = new short[2];
        f107d = new short[2];
        f108j = new int[2];
        f109k = new int[2];
        for (int i4 = 0; i4 < 2; i4++) {
            f105b[i4] = 0;
            f107d[i4] = 0;
        }
    }

    static void n(int i2, int i3) {
        if (i3 == 2) {
        }
        if (f350aR[i2] != 0) {
            f351aS[i2] = f350aR[i2];
        }
        f350aR[i2] = i3;
    }

    static void m60a(int i2, int i3, int i4, int i5) {
        cc = 0;
        m61n(i2, 0);
        short s2 = f295d[0][f105b[i2]][f107d[i2]];
        k(i2, 0, 0);
        if (i2 != 1) {
            aW = 0;
            aX = 0;
        }
        f117s[i2] = 0;
        f118t[i2] = 0;
        f119u[i2] = 0;
        f116r[i2] = 0;
        f351aS[i2] = 3;
        f350aR[i2] = 3;
        f121w[i2] = 4096;
        f120v[i2] = 30;
        f122x[i2] = 1;
        f110l[i2] = i3;
        f111m[i2] = i4;
        int[] iArr = f112n;
        f116r[i2] = i5;
        iArr[i2] = i5;
        f113o[i2] = f110l[i2] * 30;
        f114p[i2] = f111m[i2] * 30;
        f115q[i2] = f112n[i2] * 30;
        f124a[i2] = false;
        f125b[i2] = false;
        if (i2 != 1) {
            a(f110l[i2], f111m[i2], f112n[i2], false);
        }
        f338aF[i2] = 4505;
        f335aC[i2] = 0;
        bh = 2457;
        f339aG[i2] = 0;
        f332y[i2] = false;
        int[] iArr2 = f348aP;
        f346aN[i2] = 0;
        iArr2[i2] = 0;
        int[] iArr3 = f349aQ;
        f347aO[i2] = 0;
        iArr3[i2] = 0;
        f334aB[i2] = 0;
        f333aA[i2] = 0;
        f344aL[i2] = 22;
        f345aM[i2] = 0;
        f126z[i2] = -1;
        f143e[i2] = -1;
        f127A[i2] = 0;
        f53f = 0;
        if (i2 != 1) {
            if (f74m) {
                l();
            }
            ay = -1;
            bf = -1;
            bg = 0;
            f70l = false;
            f354t = false;
            f353s = false;
            f355u = false;
            bi = 0;
            I();
            J();
        }
    }

    static void I() {
        f319ap = new int[100];
        f320aq = new int[100];
        f321ar = new int[100];
        f322as = new int[100];
        f323at = new int[100];
        f324w = new boolean[100];
        f325au = new int[100];
        for (int i2 = 0; i2 < 100; i2++) {
            int iM1a = CGame.m1a(cQ);
            int iM1a2 = CGame.m1a(cR);
            f319ap[i2] = iM1a + ((aW * 819) >> 12);
            f320aq[i2] = iM1a2 + ((aX * 819) >> 12);
            int iM1a3 = CGame.m1a(100);
            if (iM1a3 < 8) {
                f321ar[i2] = 3;
            } else if (iM1a3 < 13) {
                f321ar[i2] = 2;
            } else if (iM1a3 < 29) {
                f321ar[i2] = 1;
            } else {
                f321ar[i2] = 0;
            }
            f322as[i2] = CGame.m1a(10);
            f323at[i2] = 1;
            f324w[i2] = false;
            f325au[i2] = 0;
        }
    }

    static void J() {
        f326av = new int[60];
        f327aw = new int[60];
        f328ax = new int[60];
        f329ay = new int[60];
        f330x = new boolean[60];
        f331az = new int[60];
        for (int i2 = 0; i2 < 5; i2++) {
            d(CGame.m1a(cQ) + ((aW * 1239) >> 12), CGame.m1a(cR) + ((aX * 1239) >> 12), i2 * 12);
        }
    }

    static void a(int i2, boolean z2) {
        if (z2) {
            m0loadLevelLog(new StringBuffer().append("[").append(i2).append("] ").append(m0levelPhaseName(i2)).toString());
            try {
                Z = i2;
                a.repaint();
                a.serviceRepaints();
                at++;
            } catch (Exception e2) {
            }
        }
    }

    static void a(InputStream inputStream, boolean z2) {
        CGame.m5a(inputStream);
        CGame.a(CGame.m5a(inputStream), inputStream);
        for (int i2 = 0; i2 < 5; i2++) {
            CGame.b(inputStream);
        }
        CGame.b(inputStream);
        f308f = (byte) CGame.m4a(inputStream);
        f302e = CGame.b(inputStream);
        f303f = CGame.b(inputStream);
        f304g = CGame.b(inputStream);
        f305h = CGame.b(inputStream);
        f306i = CGame.b(inputStream);
        f307j = CGame.b(inputStream);
        f311g = (byte) CGame.m4a(inputStream);
        a(2, z2);
        f312k = CGame.b(inputStream);
        f313l = CGame.b(inputStream);
        f314m = (short) (f312k * 18);
        f315n = (short) (f313l * 11);
        f316o = (short) (f308f * 22);
        a(4, z2);
        f310E = new byte[((f306i * f307j) + 7) / 8];
        CGame.a(f310E, inputStream);
        a(5, z2);
        f298c = new byte[f306i * f307j][];
        f297b = new byte[f306i * f307j][];
        f299d = new byte[f306i * f307j][];
        f300e = new byte[f306i * f307j][];
        f301f = new byte[f306i * f307j][];
        a(8, z2);
        for (int i3 = 0; i3 < f306i * f307j; i3++) {
            int i4 = i3;
            if (((f310E[i3 / 8] >> (8 - ((i3 % 8) + 1))) & 1) == 1) {
                f298c[i4] = new byte[f311g * f311g];
                f297b[i4] = new byte[f311g * f311g];
                f299d[i4] = new byte[f311g * f311g * 2];
                f300e[i4] = new byte[f311g * f311g * 2];
                f301f[i4] = new byte[f311g * f311g];
                for (int i5 = 0; i5 < f297b[i4].length; i5++) {
                    f298c[i4][i5] = 0;
                    f297b[i4][i5] = 0;
                    f299d[i4][i5] = 0;
                    f299d[i4][i5 + f297b[i4].length] = 0;
                    f300e[i4][i5] = 0;
                    f300e[i4][i5 + f297b[i4].length] = 0;
                    f301f[i4][i5] = 0;
                }
            }
        }
        a(11, z2);
        f309g = new byte[f308f + 1][];
        a(15, z2);
        for (int i6 = 1; i6 < f309g.length; i6++) {
            f309g[i6] = new byte[f302e * f303f];
            for (int i7 = 0; i7 < f309g[i6].length; i7 += 8) {
                short sM4a = CGame.m4a(inputStream);
                for (int i8 = 0; i8 < 8 && i7 + i8 < f309g[i6].length; i8++) {
                    f309g[i6][i7 + i8] = (byte) ((sM4a >> (8 - (i8 + 1))) & 1);
                }
            }
        }
        a(18, z2);
        R();
        a(20, z2);
        aO = CGame.b(inputStream);
        aP = CGame.b(inputStream);
        aQ = CGame.b(inputStream);
        CGame.b(inputStream);
        aR = CGame.b(inputStream);
        aS = CGame.b(inputStream);
        aT = CGame.b(inputStream);
        f309g[aT][aR + (aS * f302e)] = 11;
        aU = 0;
        f317p = (short) 0;
        aV = 1;
        f318r = false;
        f198b = CGame.b(inputStream);
        f169m = new short[f198b];
        f172l = new byte[f198b];
        f190o = new byte[f198b];
        f170j = new byte[f198b];
        f171k = new byte[f198b];
        f183H = new int[f198b];
        f184I = new int[f198b];
        f185J = new int[f198b];
        f177n = new short[f198b];
        f178o = new short[f198b];
        f179p = new short[f198b];
        f186t = new short[f198b];
        f187u = new short[f198b];
        f188v = new short[f198b];
        f180q = new short[f198b];
        f181r = new short[f198b];
        f182s = new short[f198b];
        f173m = new byte[f198b];
        f174c = new short[f198b][];
        f175d = new short[f198b][];
        f176e = new short[f198b][];
        f193q = new byte[f198b];
        f194r = new byte[f198b];
        f192p = new byte[f198b];
        f191w = new short[f198b];
        f195x = new short[f198b];
        f196f = new short[f198b][];
        f197g = new short[f198b][];
        f189n = new byte[f198b];
        for (int i9 = 0; i9 < f198b; i9++) {
            f191w[i9] = 0;
            f169m[i9] = 1;
            f190o[i9] = 0;
            f170j[i9] = (byte) CGame.m4a(inputStream);
            f172l[i9] = (byte) CGame.m4a(inputStream);
            CGame.b(inputStream);
            f171k[i9] = (byte) CGame.m4a(inputStream);
            f192p[i9] = 0;
            f193q[i9] = (byte) CGame.m4a(inputStream);
            f173m[i9] = 1;
            f194r[i9] = -1;
            f174c[i9] = new short[f193q[i9]];
            f175d[i9] = new short[f193q[i9]];
            f176e[i9] = new short[f193q[i9]];
            f196f[i9] = new short[f193q[i9]];
            f197g[i9] = new short[f193q[i9]];
            for (int i10 = 0; i10 < f193q[i9]; i10++) {
                f174c[i9][i10] = CGame.b(inputStream);
                f175d[i9][i10] = CGame.b(inputStream);
                f176e[i9][i10] = CGame.b(inputStream);
                f197g[i9][i10] = CGame.b(inputStream);
                f196f[i9][i10] = CGame.b(inputStream);
            }
            f195x[i9] = f196f[i9][f192p[i9]];
            f183H[i9] = (f174c[i9][f192p[i9]] * 30) << 12;
            f184I[i9] = (f175d[i9][f192p[i9]] * 30) << 12;
            f185J[i9] = (f176e[i9][f192p[i9]] * 30) << 12;
            f177n[i9] = (short) (f183H[i9] >> 12);
            f178o[i9] = (short) (f184I[i9] >> 12);
            f179p[i9] = (short) (f185J[i9] >> 12);
            f186t[i9] = -1;
            f187u[i9] = -1;
            f188v[i9] = -1;
            f189n[i9] = 0;
        }
        a(25, z2);
        aD = CGame.b(inputStream);
        f216V = new int[aD];
        f217W = new int[aD];
        f218X = new int[aD];
        f219Y = new int[aD];
        f220Z = new int[aD * 4];
        f221aa = new int[aD * 4];
        f222ab = new int[aD * 4];
        f223ac = new int[aD * 4];
        for (int i11 = 0; i11 < aD; i11++) {
            f216V[i11] = (byte) CGame.m4a(inputStream);
            f217W[i11] = CGame.b(inputStream) * 30;
            f218X[i11] = CGame.b(inputStream) * 30;
            f219Y[i11] = CGame.b(inputStream) * 30;
            for (int i12 = 0; i12 < 4; i12++) {
                f220Z[(i11 * 4) + i12] = CGame.b(inputStream);
                f222ab[(i11 * 4) + i12] = CGame.b(inputStream);
                f221aa[(i11 * 4) + i12] = f220Z[(i11 * 4) + i12];
                f223ac[(i11 * 4) + i12] = 0;
            }
        }
        a(30, z2);
        aB = CGame.b(inputStream);
        f203N = new int[aB];
        f204O = new int[aB];
        f205P = new int[aB];
        f206Q = new int[aB];
        f201L = new int[aB];
        f202M = new int[aB];
        f207R = new int[aB];
        f208r = new boolean[aB];
        f200c = (short) 0;
        for (int i13 = 0; i13 < aB; i13++) {
            f203N[i13] = CGame.b(inputStream) * 30;
            f204O[i13] = CGame.b(inputStream) * 30;
            f205P[i13] = CGame.b(inputStream) * 30;
            f201L[i13] = CGame.b(inputStream);
            f202M[i13] = f201L[i13];
            f206Q[i13] = 0;
            f207R[i13] = 0;
            if (f203N[i13] / 30 < 0 || f203N[i13] / 30 > f302e || f204O[i13] / 30 < 0 || f204O[i13] / 30 > f303f || f205P[i13] / 30 > f308f) {
                f208r[i13] = true;
                f200c = (short) (f200c + 1);
            } else {
                f208r[i13] = false;
            }
        }
        f199K = new int[f200c];
        int i14 = 0;
        for (int i15 = 0; i15 < aB; i15++) {
            if (f208r[i15]) {
                int i16 = i14;
                i14++;
                f199K[i16] = i15;
            } else {
                f309g[f205P[i15] / 30][(f203N[i15] / 30) + ((f204O[i15] / 30) * f302e)] = 8;
            }
        }
        a(35, z2);
        aE = CGame.b(inputStream);
        f224z = new short[aE];
        f225A = new short[aE];
        f226B = new short[aE];
        f227C = new short[aE];
        f228v = new byte[aE];
        f229w = new byte[aE];
        for (int i17 = 0; i17 < aE; i17++) {
            f224z[i17] = (short) (CGame.b(inputStream) * 30);
            f225A[i17] = (short) (CGame.b(inputStream) * 30);
            f226B[i17] = (short) (CGame.b(inputStream) * 30);
            f227C[i17] = (short) (CGame.b(inputStream) * 30);
            f228v[i17] = (byte) CGame.m4a(inputStream);
            f229w[i17] = (byte) CGame.m4a(inputStream);
        }
        short sB = CGame.b(inputStream);
        for (int i18 = 0; i18 < sB; i18++) {
            CGame.b(inputStream);
            CGame.b(inputStream);
            CGame.b(inputStream);
            CGame.b(inputStream);
            CGame.m4a(inputStream);
            CGame.m4a(inputStream);
        }
        a(37, z2);
        aG = CGame.b(inputStream);
        f230ad = new int[aG];
        f231ae = new int[aG];
        f232af = new int[aG];
        f233x = new byte[aG];
        f234ag = new int[aG];
        f235s = new boolean[aG];
        f236y = new byte[aG];
        for (int i19 = 0; i19 < aG; i19++) {
            f234ag[i19] = 0;
            f230ad[i19] = CGame.b(inputStream) * 30;
            f231ae[i19] = CGame.b(inputStream) * 30;
            f232af[i19] = CGame.b(inputStream) * 30;
            f233x[i19] = (byte) CGame.m4a(inputStream);
            f235s[i19] = true;
            f236y[i19] = 0;
        }
        a(40, z2);
        CGame.b(inputStream);
        a(43, z2);
        f144a = CGame.b(inputStream);
        f145a = new byte[f144a];
        f146f = new short[f144a];
        f147g = new short[f144a];
        for (int i20 = 0; i20 < f144a; i20++) {
            f145a[i20] = (byte) CGame.m4a(inputStream);
            f146f[i20] = CGame.b(inputStream);
            f147g[i20] = CGame.b(inputStream);
        }
        a(45, z2);
        aw = CGame.b(inputStream);
        f148B = new int[aw];
        f149C = new int[aw];
        f150D = new int[aw];
        f151b = new byte[aw];
        f152c = new byte[aw];
        f153d = new byte[aw];
        f154e = new byte[aw];
        f155f = new byte[aw];
        f156h = new short[aw];
        f157i = new short[aw];
        f158g = new byte[aw];
        f159h = new byte[aw];
        f160q = new boolean[aw];
        f161j = new short[aw];
        f162b = new short[aw][];
        f163i = new byte[aw];
        for (int i21 = 0; i21 < aw; i21++) {
            f160q[i21] = false;
            f153d[i21] = 0;
            f151b[i21] = (byte) CGame.m4a(inputStream);
            f152c[i21] = (byte) CGame.m4a(inputStream);
            f154e[i21] = (byte) CGame.m4a(inputStream);
            f157i[i21] = CGame.b(inputStream);
            f158g[i21] = (byte) CGame.m4a(inputStream);
            f159h[i21] = (byte) CGame.m4a(inputStream);
            f155f[i21] = (byte) CGame.m4a(inputStream);
            f163i[i21] = 0;
            if (f155f[i21] == 0) {
                f148B[i21] = CGame.b(inputStream) * 30;
                f149C[i21] = CGame.b(inputStream) * 30;
                f150D[i21] = CGame.b(inputStream) * 30;
            } else if (f155f[i21] == 1) {
                f156h[i21] = CGame.b(inputStream);
                f148B[i21] = f177n[f156h[i21]];
                f149C[i21] = f178o[f156h[i21]];
                f150D[i21] = f179p[f156h[i21]];
            }
            f161j[i21] = CGame.b(inputStream);
            f162b[i21] = new short[f161j[i21]];
            for (int i22 = 0; i22 < f161j[i21]; i22++) {
                f162b[i21][i22] = CGame.b(inputStream);
            }
            if (f154e[i21] == 0) {
                for (int i23 = 0; i23 < f161j[i21]; i23++) {
                    short s2 = f162b[i21][i23];
                }
            }
        }
        a(48, z2);
        for (int i24 = 0; i24 < f144a; i24++) {
            if (f145a[i24] == 3) {
                f160q[f146f[i24]] = f147g[i24] != 1;
            }
        }
        ax = CGame.b(inputStream);
        f164E = new int[ax];
        f165F = new int[ax];
        f166G = new int[ax];
        f167k = new short[ax];
        f168l = new short[ax];
        f72a = new short[ax][];
        for (int i25 = 0; i25 < ax; i25++) {
            f164E[i25] = CGame.b(inputStream) * 30;
            f165F[i25] = CGame.b(inputStream) * 30;
            f166G[i25] = CGame.b(inputStream) * 30;
            f167k[i25] = (short) i25;
            f168l[i25] = CGame.b(inputStream);
            if (f166G[i25] / 30 <= f308f) {
                f309g[f166G[i25] / 30][(f164E[i25] / 30) + ((f165F[i25] / 30) * f302e)] = 14;
            }
            short sB2 = CGame.b(inputStream);
            f72a[i25] = new short[(sB2 + 1) * 3];
            f72a[i25][0] = CGame.b(inputStream);
            f72a[i25][1] = CGame.b(inputStream);
            f72a[i25][2] = CGame.b(inputStream);
            for (int i26 = 0; i26 < sB2; i26++) {
                f72a[i25][3 + (i26 * 3)] = CGame.b(inputStream);
                f72a[i25][3 + (i26 * 3) + 1] = CGame.m4a(inputStream);
                f72a[i25][3 + (i26 * 3) + 2] = CGame.m4a(inputStream);
            }
        }
        a(49, z2);
        aC = CGame.b(inputStream);
        f212s = new byte[aC];
        f213t = new byte[aC];
        f214u = new byte[aC];
        f215y = new short[aC];
        f209S = new int[aC];
        f210T = new int[aC];
        f211U = new int[aC];
        for (int i27 = 0; i27 < aC; i27++) {
            f209S[i27] = CGame.b(inputStream) * 30;
            f210T[i27] = CGame.b(inputStream) * 30;
            f211U[i27] = CGame.b(inputStream) * 30;
            f212s[i27] = (byte) CGame.m4a(inputStream);
            f213t[i27] = (byte) CGame.m4a(inputStream);
            f214u[i27] = 0;
            f215y[i27] = 0;
            if (f213t[i27] == 0) {
                f309g[f211U[i27] / 30][(f209S[i27] / 30) + ((f210T[i27] / 30) * f302e)] = 5;
            } else {
                f309g[f211U[i27] / 30][(f209S[i27] / 30) + ((f210T[i27] / 30) * f302e)] = 6;
            }
        }
        a(50, z2);
        CGame.b(inputStream);
        a(51, z2);
        bj = 0;
        aF = -1;
        f237t = new boolean[aG];
        f238ah = new int[aD];
        f239z = new byte[f198b];
        f240D = new short[f198b];
        f241A = new byte[f198b];
        f242ai = new int[f198b];
        f243aj = new int[f198b];
        f244ak = new int[f198b];
        f245B = new byte[f198b];
        f246E = new short[f198b];
        f247C = new byte[f198b];
        f249am = new int[aB];
        f248al = new int[aB];
        f250u = new boolean[aw];
        f251D = new byte[aw];
        p();
        f271e = new int[2][];
        a(55, z2);
        D = E;
        F = cO;
        E = CGame.m4a(inputStream);
        cO = CGame.m4a(inputStream);
        CGame.m4a(inputStream);
        CGame.a(inputStream);
        aN = E;
        c(z2);
        a(95, z2);
        if (F != cO) {
            U();
        }
        a(96, z2);
        f272F = new short[120];
        f273G = new short[120];
        f274H = new short[120];
        f275I = new short[120];
        f276J = new short[120];
        f277K = new short[120];
        f278L = new short[120];
        f279M = new short[120];
        f280N = new short[120];
        f281O = new short[120];
        f282P = new short[120];
        f283ao = new int[120];
        f284Q = new short[120];
        f285R = new short[120];
        f286S = new short[120];
        f287T = new short[120];
        f288U = new short[120];
        f289V = new short[120];
        f290d = (short) 0;
        a(97, z2);
        for (int i29 = 0; i29 < 2; i29++) {
            f126z[i29] = -1;
        }
        a(98, z2);
        x = 0;
        y = 0;
        z = 0;
        C = 0;
        A = 0;
        B = 0;
        aA = 0;
        az = 0;
        a(99, z2);
    }

    static void b(int i2, boolean z2) {
        if (z2) {
            m0loadLevelLog(new StringBuffer().append("open ").append(f422g[i2 - 1]).append(" (level ").append(i2).append("/").append(f422g.length).append(")").toString());
        }
        a(0, z2);
        aL = i2;
        k = i2;
        CGame.d();
        a(CGame.b(f422g[i2 - 1]), z2);
        a(100, z2);
    }

    static void o(int i2, int i3) {
        CGame.d(i3);
        for (int i4 = 0; i4 < f260a[i3].length; i4++) {
            f260a[i3][i4] = CGame.a(i2, i3, i4);
        }
        CGame.e(i3);
    }

    static void c(boolean z2) {
        a(56, z2);
        int i2 = aN % 4;
        for (int i3 = 0; i3 < f97a.length; i3++) {
            f97a[i3] = null;
            f98b[i3] = null;
        }
        try {
            f97a[i2] = Image.createImage(new StringBuffer().append("/tileset_res_0").append(i2 + 1).append(".png").toString());
            f98b[i2] = Image.createImage(new StringBuffer().append("/tileset_mask_0").append(i2 + 1).append(".png").toString());
        } catch (Error e2) {
        } catch (Exception e3) {
        }
        a(60, z2);
        o(i2, 10);
        o(i2, 11);
        a(66, z2);
        o(i2, 1);
        o(0, 2 + i2);
        a(76, z2);
        o(i2, 6);
        o(i2, 7);
        o(i2, 14);
        o(i2, 16);
        o(i2, 15);
        a(86, z2);
        o(i2, 22);
        o(i2, 17);
        o(i2, 18);
        o(i2, 19);
        o(0, 8);
        o(0, 12);
        a(94, z2);
    }

    static void Z(int i2) {
        f253v = new boolean[i2];
        f254a = new byte[i2][][];
        f255a = new int[i2][];
        f256b = new byte[i2][][];
        f257b = new int[i2][];
        f258c = new byte[i2][][];
        f259c = new int[i2][];
        f260a = new Image[i2][];
        f261h = new short[i2][];
        f262i = new short[i2][];
        f263d = new int[i2][];
        f291W = new short[i2];
        f292j = new short[i2][];
        f293b = new short[i2][][];
        f294c = new short[i2][][];
        f296e = new short[i2][][];
        f295d = new short[i2][][];
        f264a = new byte[i2][];
        f265d = new byte[i2][][];
        f266a = new short[i2][][];
        f267a = new byte[i2][][][];
        f268b = new byte[i2][][][];
        f269c = new byte[i2][][][];
    }

    static int m61n(int i2, int i3) {
        return m62b(i2, i3, 0);
    }

    static int m62b(int i2, int i3, int i4) {
        f106c[i2] = f105b[i2];
        f105b[i2] = (short) i3;
        f107d[i2] = (short) i4;
        f333aA[i2] = i4 << 12;
        f108j[i2] = 0;
        f109k[i2] = 0;
        return i3;
    }

    static void k(int i2, int i3, int i4) {
        f108j[i2] = i3;
        f109k[i2] = i4;
    }

    static void K() {
        an = (53 * cQ) / 176;
        ao = (63 * cR) / 204;
        ap = (6 * cQ) / 176;
        aq = at;
        f99h = null;
        f100i = null;
        f99h = new int[an * ao];
        f100i = new int[an * ao];
        for (int i2 = 0; i2 < an; i2++) {
            for (int i3 = 0; i3 < ao; i3++) {
                if (i2 == 0 || i2 == an - 1 || i3 == 0 || i3 == ao - 1) {
                    f100i[i2 + (i3 * an)] = -11908534;
                } else {
                    f100i[i2 + (i3 * an)] = -1088347871;
                }
            }
        }
    }

    static void L() {
        if (f74m) {
            l();
        }
        switch (CGame.e) {
            case 0:
            case 13:
                f67k = true;
                v = 0;
                break;
            case 3:
                f355u = false;
                break;
            case 5:
                f54b = null;
                f55c = null;
                break;
        }
    }

    static void aa(int i2) {
        if (T >= 0) {
            return;
        }
        S = 8;
        T = 8;
        U = i2;
    }

    static void ab(int i2) {
        CGame.e = CGame.d;
        CGame.d = -1;
        a.serviceRepaints();
        CGame.d = i2;
        L();
        S = 0;
        T = -1;
        switch (i2) {
            case 2:
                if (CGame.e == 19 || CGame.e == 18 || CGame.e == 13 || CGame.e == 0 || CGame.e == 12 || CGame.e == 6 || CGame.e == 21) {
                    cO = 0;
                    U();
                }
                if (CGame.e == 6 || CGame.e == 21) {
                    N();
                    O();
                }
                try {
                    if (f85e == null) {
                        f85e = Image.createImage("/menu.png");
                    }
                    if (f84d == null) {
                        f84d = Image.createImage("/frame_last.png");
                    }
                    if (f83c == null) {
                        f83c = Image.createImage("/frame_0.png");
                    }
                } catch (Exception e2) {
                }
                f44b = m63a();
                R = 0;
                String[] strArr = {f68b[6], f68b[12], f44b, f68b[8], f68b[5]};
                String[] strArr2 = {f68b[6], f68b[12], f68b[8], f68b[5]};
                Q = 6;
                if (f42a) {
                    f75d = strArr;
                } else {
                    Q--;
                    f75d = strArr2;
                }
                bm = -20;
                bn = 0;
                f368w = false;
                bo = CGame.m1a(4);
                bv = 1 + CGame.m1a(by - 1);
                bw = bv;
                int i3 = bo * by * 2;
                bl = f369aW[i3];
                bp = f369aW[i3 + (bv * 2)];
                bq = f369aW[i3 + (bv * 2) + 1];
                br = 0;
                bs = 0;
                bt = 0;
                bu = 0;
                P = -15;
                if (CGame.e == 18 || CGame.e == 19 || CGame.e == 13 || CGame.e == 0 || CGame.e == 6 || CGame.e == 21 || CGame.e == 12 || CGame.e == 4) {
                    bz = 0;
                } else if (f42a && CGame.e == 8) {
                    bz = 1;
                } else if (f42a && CGame.e == 28) {
                    bz = 2;
                } else if (f42a && CGame.e == 10) {
                    bz = 3;
                } else if (f42a && CGame.e == 7) {
                    bz = 4;
                } else if (f42a && CGame.e == 20) {
                    bz = 5;
                } else if (CGame.e == 8) {
                    bz = 1;
                } else if (CGame.e == 10) {
                    bz = 2;
                } else if (CGame.e == 7) {
                    bz = 3;
                } else if (CGame.e == 20) {
                    bz = 4;
                } else {
                    bz = 0;
                }
                if (bz == Q - 1) {
                    R = 0;
                } else if (bz > 0 && bz < Q - 3) {
                    R = bz - 1;
                } else if (bz < Q - 3) {
                    R = bz;
                } else {
                    R = (Q - 3) - 1;
                }
                am = 0;
                break;
            case 3:
                K();
                h = false;
                f66j = false;
                if (f81b == null) {
                    try {
                        M();
                    } catch (Error e3) {
                        CGame.a(1000);
                        try {
                            M();
                        } catch (Error e4) {
                            break;
                        }
                    }
                }
                ad = -ah;
                ae = -ai;
                m60a(0, aO, aP, aQ);
                aJ = f122x[0];
                aH = f344aL[0];
                aI = f345aM[0];
                aK = 0;
                b(true);
                break;
            case 4:
                T();
                if (CGame.e == 5) {
                    bz = 1;
                } else if (CGame.e != 11) {
                    bz = 0;
                } else if (f56g > 0) {
                    bz = 2;
                } else {
                    bz = 1;
                }
                break;
            case 5:
                T();
                f54b = new int[f422g.length];
                f55c = new int[f422g.length];
                V = 0;
                p = 0;
                f76n = false;
                for (int i4 = 0; i4 < f422g.length; i4++) {
                    f54b[i4] = 0;
                    f55c[i4] = 0;
                }
                W = 0;
                X = 0;
                Y = 0;
                bz = 0;
                break;
            case 6:
                if (CGame.e == 24) {
                    bz = 2;
                } else {
                    bz = 0;
                    f346aN[ci] = 0;
                    f335aC[ci] = 0;
                    f53f = 0;
                    f355u = false;
                    CGame.d = 3;
                    a.paint(f80a);
                    CGame.d = 6;
                    f79a.getRGB(f78g, 0, cQ, 0, 0, cQ, cR);
                    int i5 = 3 * cQ;
                    int i6 = 1;
                    if (aN == 0) {
                        i6 = 4300;
                    } else if (aN == 1) {
                        i6 = 4710;
                    } else if (aN == 2) {
                        i6 = 4915;
                    } else if (aN == 3) {
                        i6 = 5324;
                    }
                    int i7 = i6;
                    int i8 = 0;
                    int i9 = ((cQ / 2) * (cQ / 2)) + ((cR / 2) * (cR / 2));
                    for (int i10 = 0; i10 < cR; i10++) {
                        for (int i11 = 0; i11 < cQ; i11++) {
                            int i12 = i11 - 3 >= 0 ? f78g[i8 - 3] : 0;
                            int i13 = i11 + 3 < cQ ? f78g[i8 + 3] : 0;
                            int i14 = i10 - 3 >= 0 ? f78g[i8 - i5] : 0;
                            int i15 = i10 + 3 < cR ? f78g[i8 + i5] : 0;
                            int i16 = ((((((i12 & 16711680) + (i13 & 16711680)) + (i14 & 16711680)) + (i15 & 16711680)) >> 16) * i7) >> 14;
                            int i17 = ((((((i12 & 65280) + (i13 & 65280)) + (i14 & 65280)) + (i15 & 65280)) >> 8) * i7) >> 14;
                            int i18 = (((((i12 & 255) + (i13 & 255)) + (i14 & 255)) + (i15 & 255)) * i7) >> 14;
                            if (i16 > 255) {
                                i16 = 255;
                            }
                            if (i17 > 255) {
                                i17 = 255;
                            }
                            if (i18 > 255) {
                                i18 = 255;
                            }
                            f78g[i8] = (i16 << 16) | (i17 << 8) | i18;
                            i8++;
                        }
                    }
                    f80a.drawRGB(f78g, 0, cQ, 0, 0, cQ, cR, false);
                }
                break;
            case 7:
                T();
                bz = 0;
                f47a = System.currentTimeMillis();
                break;
            case 8:
                T();
                if (CGame.e == 7) {
                    bz = 4;
                } else {
                    bz = 0;
                }
                break;
            case 9:
                N();
                O();
                t = 0;
                r = 0;
                s = 0;
                u = 1;
                break;
            case 10:
                T();
                w = -5;
                bz = 0;
                a(new StringBuffer().append(f68b[60]).append("\n\n").append(f42a ? f50c ? new StringBuffer().append(f68b[62]).append("\n").toString() : new StringBuffer().append(f44b).append(":\n").append(f68b[63]).append("\n\n").toString() : "").append(f68b[61]).append("\n\n").append(f68b[64]).toString(), cQ - 14, (3686 * cQ) / 176, (0 * cQ) / 176);
                al = 0;
                break;
            case 11:
                T();
                bz = 0;
                n = 0;
                o = 0;
                p = 0;
                q = 0;
                f76n = false;
                o(0, 7);
                m = 0;
                for (int i19 = 0; i19 < f422g.length; i19++) {
                    m += f64e[i19];
                }
                break;
            case 12:
                N();
                O();
                char c2 = f56g == f422g.length ? '1' : f50c ? f42a ? ':' : ';' : '0';
                f69c = null;
                int i20 = 0;
                for (int i21 = 0; i21 < f68b[c2].length(); i21++) {
                    if (f68b[c2].charAt(i21) == '\n') {
                        i20++;
                    }
                }
                f69c = new String[i20 + 1];
                int i22 = 0;
                int i23 = 0;
                for (int i24 = 0; i24 < f68b[c2].length(); i24++) {
                    if (f68b[c2].charAt(i24) == '\n') {
                        int i25 = i23;
                        i23++;
                        f69c[i25] = f68b[c2].substring(i22, i24);
                        i22 = i24 + 1;
                    }
                }
                f69c[i23] = f68b[c2].substring(i22, f68b[c2].length());
                e = false;
                f = false;
                f51d = 0;
                f52e = 2000;
                f47a = System.currentTimeMillis();
                I();
                J();
                o(2, 17);
                o(2, 18);
                o(2, 19);
                break;
            case 13:
                bz = 0;
                break;
            case 17:
                T();
                Z = -1;
                f85e = null;
                f84d = null;
                f83c = null;
                CGame.a();
                break;
            case 18:
                bz = 0;
                for (int iLang = 0; iLang < c; iLang++) {
                    if (f46a[iLang] == f60d) {
                        bz = iLang;
                        break;
                    }
                }
                break;
            case 20:
                T();
                bz = 0;
                break;
            case 28:
                T();
                bz = 0;
                break;
        }
    }

    static void M() {
        af = (((cQ + 18) - 1) / 18) + 1;
        ag = (((cR + 11) - 1) / 11) + 1;
        ah = af << 2;
        ai = ag << 2;
        aj = af * 18;
        ak = ag * 11;
        f81b = Image.createImage(af * 18, ag * 11);
        f82b = f81b.getGraphics();
        f82b.setColor(0);
        f82b.fillRect(0, 0, f81b.getWidth(), f81b.getHeight());
    }

    static void N() {
        f310E = null;
        if (f298c != null) {
            for (int i2 = 0; i2 < f298c.length; i2++) {
                f298c[i2] = null;
                f297b[i2] = null;
                f299d[i2] = null;
                f300e[i2] = null;
                f301f[i2] = null;
            }
            f298c = (byte[][]) null;
            f297b = (byte[][]) null;
            f299d = (byte[][]) null;
            f300e = (byte[][]) null;
            f301f = (byte[][]) null;
        }
        if (f309g != null) {
            for (int i3 = 1; i3 < f309g.length; i3++) {
                f309g[i3] = null;
            }
            f309g = (byte[][]) null;
        }
        f169m = null;
        f172l = null;
        f190o = null;
        f170j = null;
        f171k = null;
        f183H = null;
        f184I = null;
        f185J = null;
        f177n = null;
        f178o = null;
        f179p = null;
        f180q = null;
        f181r = null;
        f182s = null;
        f173m = null;
        f193q = null;
        f194r = null;
        f192p = null;
        f191w = null;
        f195x = null;
        if (f174c != null) {
            for (int i4 = 0; i4 < f174c.length; i4++) {
                f174c[i4] = null;
                f175d[i4] = null;
                f176e[i4] = null;
                f197g[i4] = null;
                f196f[i4] = null;
            }
        }
        f174c = (short[][]) null;
        f175d = (short[][]) null;
        f176e = (short[][]) null;
        f197g = (short[][]) null;
        f196f = (short[][]) null;
        f216V = null;
        f217W = null;
        f218X = null;
        f219Y = null;
        f220Z = null;
        f221aa = null;
        f222ab = null;
        f223ac = null;
        f203N = null;
        f204O = null;
        f205P = null;
        f206Q = null;
        f201L = null;
        f202M = null;
        f207R = null;
        f208r = null;
        f199K = null;
        f224z = null;
        f225A = null;
        f226B = null;
        f227C = null;
        f228v = null;
        f229w = null;
        f230ad = null;
        f231ae = null;
        f232af = null;
        f233x = null;
        f234ag = null;
        f235s = null;
        f145a = null;
        f146f = null;
        f147g = null;
        f148B = null;
        f149C = null;
        f150D = null;
        f151b = null;
        f152c = null;
        f153d = null;
        f154e = null;
        f155f = null;
        f156h = null;
        f157i = null;
        f158g = null;
        f159h = null;
        f160q = null;
        f161j = null;
        if (f162b != null) {
            for (int i5 = 0; i5 < f162b.length; i5++) {
                f162b[i5] = null;
            }
        }
        f162b = (short[][]) null;
        f164E = null;
        f165F = null;
        f166G = null;
        f167k = null;
        f168l = null;
        f212s = null;
        f213t = null;
        f214u = null;
        f215y = null;
        f209S = null;
        f210T = null;
        f211U = null;
        f237t = null;
        f238ah = null;
        f239z = null;
        f240D = null;
        f241A = null;
        f242ai = null;
        f243aj = null;
        f244ak = null;
        f245B = null;
        f246E = null;
        f247C = null;
        f249am = null;
        f248al = null;
        f250u = null;
    }

    static void O() {
        E = -1;
        CGame.a(1, true);
        CGame.a(2, true);
        CGame.a(3, true);
        CGame.a(4, true);
        CGame.a(5, true);
        CGame.a(6, true);
        CGame.a(7, true);
        CGame.a(8, true);
        CGame.a(10, true);
        CGame.a(11, true);
        CGame.a(12, true);
        CGame.a(14, true);
        CGame.a(15, true);
        CGame.a(16, true);
        CGame.a(17, true);
        CGame.a(18, true);
        CGame.a(19, true);
        CGame.a(22, true);
        for (int i2 = 0; i2 < f97a.length; i2++) {
            f97a[i2] = null;
            f98b[i2] = null;
        }
    }

    static void P() {
        int length = f422g.length;
        f418be = new int[length];
        f419f = new String[length];
        f420Y = new short[length * 5];
        f421Z = new short[length];
        for (int i2 = 0; i2 < length; i2++) {
            InputStream inputStreamB = CGame.b(f422g[i2]);
            f418be[i2] = CGame.m5a(inputStreamB);
            f419f[i2] = CGame.a(CGame.m5a(inputStreamB), inputStreamB);
            for (int i3 = 0; i3 < 5; i3++) {
                f420Y[(i2 * 5) + i3] = (short) ((22 * CGame.b(inputStreamB)) / 100);
            }
            f421Z[i2] = CGame.b(inputStreamB);
            CGame.a(inputStreamB);
        }
    }

    static void Q() {
        if (f425K != null) {
            return;
        }
        f425K = new byte[363];
        f425K[0] = 0;
        f425K[121] = 1;
        f425K[124] = 19;
        f425K[125] = 20;
        f425K[126] = 21;
        f425K[127] = 22;
        f425K[132] = 7;
        f425K[134] = 5;
        f425K[135] = 59;
        f425K[136] = 60;
        f425K[137] = 61;
        f425K[138] = 62;
        f425K[139] = 51;
        f425K[140] = 52;
        f425K[141] = 53;
        f425K[142] = 54;
        f425K[143] = 9;
        f425K[144] = 3;
        f425K[146] = 83;
        f425K[147] = 84;
        f425K[148] = 85;
        f425K[149] = 86;
        f425K[150] = 75;
        f425K[151] = 76;
        f425K[152] = 77;
        f425K[153] = 78;
        f425K[155] = 67;
        f425K[156] = 91;
        f425K[157] = 11;
        f425K[158] = 32;
        f425K[159] = 31;
        f425K[160] = 29;
        f425K[166] = 68;
        f425K[167] = 92;
        f425K[169] = 12;
        f425K[170] = 30;
        f425K[171] = 28;
        f425K[177] = 69;
        f425K[178] = 93;
        f425K[181] = 13;
        f425K[182] = 27;
        f425K[188] = 70;
        f425K[189] = 94;
        f425K[193] = 14;
        f425K[202] = 38;
        f425K[203] = 37;
        f425K[204] = 35;
        f425K[214] = 36;
        f425K[215] = 34;
        f425K[226] = 33;
        f425K[242] = 2;
        f425K[249] = 23;
        f425K[250] = 24;
        f425K[251] = 25;
        f425K[252] = 26;
        f425K[253] = 8;
        f425K[255] = 6;
        f425K[256] = 55;
        f425K[257] = 56;
        f425K[258] = 57;
        f425K[259] = 58;
        f425K[260] = 63;
        f425K[261] = 64;
        f425K[262] = 65;
        f425K[263] = 66;
        f425K[264] = 10;
        f425K[265] = 4;
        f425K[267] = 79;
        f425K[268] = 80;
        f425K[269] = 81;
        f425K[270] = 82;
        f425K[271] = 87;
        f425K[272] = 88;
        f425K[273] = 89;
        f425K[274] = 90;
        f425K[283] = 50;
        f425K[284] = 49;
        f425K[285] = 47;
        f425K[295] = 48;
        f425K[296] = 46;
        f425K[307] = 45;
        f425K[320] = 71;
        f425K[321] = 95;
        f425K[326] = 15;
        f425K[327] = 44;
        f425K[328] = 43;
        f425K[329] = 41;
        f425K[331] = 72;
        f425K[332] = 96;
        f425K[338] = 16;
        f425K[339] = 42;
        f425K[340] = 40;
        f425K[342] = 73;
        f425K[343] = 97;
        f425K[350] = 17;
        f425K[351] = 39;
        f425K[353] = 74;
        f425K[354] = 98;
        f425K[362] = 18;
    }

    static void R() {
        Q();
        int i2 = 1;
        while (i2 < f309g.length) {
            for (int i3 = 0; i3 < f303f; i3++) {
                for (int i4 = 0; i4 < f302e; i4++) {
                    if (f309g[i2][i4 + (i3 * f302e)] != 0) {
                        for (int i5 = 0; i5 < 2; i5++) {
                            int i6Limit = i2 == 1 ? 3 : 4;
                            for (int i6 = 0; i6 < i6Limit; i6++) {
                                    int i7 = (((i4 - i3) + f312k) % 2) + 1;
                                    int i8 = (i4 - i3) + f312k + i5;
                                    int i9 = i4 + i3 + f313l + i6 + ((f308f - i2) * 2);
                                    int i10 = (i8 / f311g) + ((i9 / f311g) * f306i);
                                    if (((f310E[i10 / 8] >> (8 - ((i10 % 8) + 1))) & 1) == 1) {
                                        int i11 = (i8 % f311g) + ((i9 % f311g) * f311g);
                                        if (i5 == 0 && i6 == 0) {
                                            byte[] bArr = f297b[i10];
                                            bArr[i11] = (byte) (bArr[i11] & 240);
                                            byte[] bArr2 = f297b[i10];
                                            bArr2[i11] = (byte) (bArr2[i11] | i7);
                                            f298c[i10][i11] = 2;
                                        } else if (i5 == 1 && i6 == 0) {
                                            byte[] bArr3 = f297b[i10];
                                            bArr3[i11] = (byte) (bArr3[i11] & 240);
                                            byte[] bArr4 = f297b[i10];
                                            bArr4[i11] = (byte) (bArr4[i11] | i7);
                                            f298c[i10][i11] = 1;
                                        } else if (i5 == 0 && i6 == 1) {
                                            f297b[i10][i11] = 0;
                                            byte[] bArr5 = f297b[i10];
                                            bArr5[i11] = (byte) (bArr5[i11] | ((i7 << 4) & 240));
                                            byte[] bArr6 = f297b[i10];
                                            bArr6[i11] = (byte) (bArr6[i11] | f423I[i2 - 1]);
                                            f298c[i10][i11] = 1;
                                        } else if (i5 == 1 && i6 == 1) {
                                            f297b[i10][i11] = 0;
                                            byte[] bArr7 = f297b[i10];
                                            bArr7[i11] = (byte) (bArr7[i11] | ((i7 << 4) & 240));
                                            byte[] bArr8 = f297b[i10];
                                            bArr8[i11] = (byte) (bArr8[i11] | f424J[i2 - 1]);
                                            f298c[i10][i11] = 2;
                                        } else if (i2 == 1) {
                                            if (i5 == 0 && i6 == 2) {
                                                byte[] bArr9 = f297b[i10];
                                                bArr9[i11] = (byte) (bArr9[i11] | ((f423I[i2 - 1] << 4) & 240));
                                                f298c[i10][i11] = 1;
                                            } else if (i5 == 1 && i6 == 2) {
                                                byte[] bArr10 = f297b[i10];
                                                bArr10[i11] = (byte) (bArr10[i11] | ((f424J[i2 - 1] << 4) & 240));
                                                f298c[i10][i11] = 2;
                                            }
                                        } else if (i5 == 0 && i6 == 2) {
                                            f297b[i10][i11] = 0;
                                            byte[] bArr11 = f297b[i10];
                                            bArr11[i11] = (byte) (bArr11[i11] | ((f423I[i2 - 1] << 4) & 240));
                                            byte[] bArr12 = f297b[i10];
                                            bArr12[i11] = (byte) (bArr12[i11] | f423I[i2 - 1]);
                                            f298c[i10][i11] = 1;
                                        } else if (i5 == 1 && i6 == 2) {
                                            f297b[i10][i11] = 0;
                                            byte[] bArr13 = f297b[i10];
                                            bArr13[i11] = (byte) (bArr13[i11] | ((f424J[i2 - 1] << 4) & 240));
                                            byte[] bArr14 = f297b[i10];
                                            bArr14[i11] = (byte) (bArr14[i11] | f424J[i2 - 1]);
                                            f298c[i10][i11] = 2;
                                        } else if (i5 == 0 && i6 == 3) {
                                            if (f298c[i10][i11] != 1 && (f297b[i10][i11] & 240) != 0 && (f297b[i10][i11] & 15) == 0) {
                                                f297b[i10][i11] = (byte) (f297b[i10][i11] >> 4);
                                            }
                                            byte[] bArr15 = f297b[i10];
                                            bArr15[i11] = (byte) (bArr15[i11] & 15);
                                            byte[] bArr16 = f297b[i10];
                                            bArr16[i11] = (byte) (bArr16[i11] | ((f423I[i2 - 1] << 4) & 240));
                                            f298c[i10][i11] = 1;
                                        } else if (i5 == 1 && i6 == 3) {
                                            if (f298c[i10][i11] != 2 && (f297b[i10][i11] & 240) != 0 && (f297b[i10][i11] & 15) == 0) {
                                                f297b[i10][i11] = (byte) (f297b[i10][i11] >> 4);
                                            }
                                            byte[] bArr17 = f297b[i10];
                                            bArr17[i11] = (byte) (bArr17[i11] & 15);
                                            byte[] bArr18 = f297b[i10];
                                            bArr18[i11] = (byte) (bArr18[i11] | ((f424J[i2 - 1] << 4) & 240));
                                            f298c[i10][i11] = 2;
                                        }
                                        if (i6 != 0) {
                                            f299d[i10][i11 * 2] = (byte) i4;
                                            f300e[i10][i11 * 2] = (byte) i3;
                                            byte[] bArr19 = f301f[i10];
                                            bArr19[i11] = (byte) (bArr19[i11] & 15);
                                            byte[] bArr20 = f301f[i10];
                                            bArr20[i11] = (byte) (bArr20[i11] | ((i2 << 4) & 240));
                                        }
                                        if ((i2 != 1 && i6 != 3) || (i2 == 1 && i6 != 2)) {
                                            f299d[i10][(i11 * 2) + 1] = (byte) i4;
                                            f300e[i10][(i11 * 2) + 1] = (byte) i3;
                                            byte[] bArr21 = f301f[i10];
                                            bArr21[i11] = (byte) (bArr21[i11] & 240);
                                            byte[] bArr22 = f301f[i10];
                                            bArr22[i11] = (byte) (bArr22[i11] | (i2 & 15));
                                        }
                                    }
                            }
                        }
                    }
                }
            }
            i2++;
        }
        for (int i12 = 0; i12 < f306i * f307j; i12++) {
            int i13 = i12;
            if (((f310E[i12 / 8] >> (8 - ((i12 % 8) + 1))) & 1) == 1) {
                for (int i14 = 0; i14 < f311g * f311g; i14++) {
                    f297b[i13][i14] = f425K[((f297b[i13][i14] >> 4) & 15) + ((f297b[i13][i14] & 15) * 11) + (f298c[i13][i14] * 121)];
                }
                f298c[i13] = null;
            }
        }
        f298c = (byte[][]) null;
    }

    static void ac(int i2) {
        m0loadLog(new StringBuffer().append("text.bin (language column ").append(i2).append(")").toString());
        InputStream inputStreamB = CGame.b("text.bin");
        int iB = CGame.b(inputStreamB);
        f68b = new String[iB];
        for (int i3 = 0; i3 < iB; i3++) {
            for (int i4 = 0; i4 < 5; i4++) {
                short sB = CGame.b(inputStreamB);
                if (i4 == i2) {
                    f68b[i3] = CGame.a((int) sB, inputStreamB);
                } else {
                    CGame.m6a((int) sB, inputStreamB);
                }
            }
        }
        for (int i5 = 0; i5 < f419f.length; i5++) {
            f419f[i5] = f68b[75 + i5];
        }
        f68b[64] = a("%{l_soft}", EdgeConfig.H ? f68b[73] : f68b[72], f68b[64]);
    }

    static String a(String str, String str2, String str3) {
        while (true) {
            int iIndexOf = str3.indexOf(str);
            if (iIndexOf < 0) {
                return str3;
            }
            str3 = new StringBuffer().append(str3.substring(0, iIndexOf)).append(str2).append(str3.substring(iIndexOf + str.length())).toString();
        }
    }

    static void S() {
        if (f426P) {
            return;
        }
        f426P = true;
        boolean[] zArr = new boolean[f427h.length];
        zArr[0] = true;
        EdgeConfig.a(f427h, zArr);
    }

    static void T() {
        if (f57a == 0) {
            return;
        }
        S();
        EdgeConfig.m14a(0, 1);
    }

    static void U() {
        if (f57a == 0) {
            return;
        }
        S();
        int i2 = cO + 1;
        if (i2 >= f427h.length) {
            i2 = 1;
        }
        if (cP != i2) {
            cP = i2;
            V();
        }
        EdgeConfig.m14a(i2, -1);
    }

    static void V() {
        EdgeConfig.b();
    }

    static void W() {
        f57a = (byte) Math.abs(f57a - 1);
        if (f57a == 0) {
            V();
        } else {
            U();
        }
        CGame.d();
    }

    static void X() {
        if (EdgeConfig.y) {
            return;
        }
        f59c = (byte) Math.abs(f59c - 1);
        if (f59c == 1) {
            CGame.b(10);
            CGame.b(10);
            CGame.b(10);
        }
        CGame.d();
        if (f59c == 1) {
            CGame.b(30);
        }
    }

    static void ad(int i2) {
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= c) {
                break;
            }
            if (f46a[i4] == f60d) {
                i3 = i4;
                break;
            }
            i4++;
        }
        f60d = (byte) f46a[((i3 + i2) + c) % c];
        ac(f60d);
        CGame.d();
    }

    static String m63a() {
        String appProperty = CGame.f3a.getAppProperty(new StringBuffer().append("C2M-Label-").append(f45a[f60d]).toString());
        if (appProperty == null || appProperty.length() == 0) {
            appProperty = f50c ? f68b[56] : f68b[55];
        }
        return appProperty;
    }

    static String m64b() {
        String appProperty = CGame.f3a.getAppProperty(new StringBuffer().append("C2M-URL-").append(f45a[f60d]).toString());
        if (appProperty == null || appProperty.length() == 0) {
            return null;
        }
        return appProperty;
    }

    public static boolean m65a(boolean z2) {
        String appProperty = CGame.f3a.getAppProperty("C2M-BuySetup");
        if (appProperty == null || appProperty.length() == 0) {
            return false;
        }
        return z2 ? appProperty.indexOf("menu") > -1 : appProperty.indexOf("exit") > -1;
    }

    /** Full game: original C2M-Demo manifest check gated demo mode (f50c). Desktop build always unlocks. */
    public static boolean m66b() {
        return false;
    }

    public static void Y() {
        String appProperty = CGame.f3a.getAppProperty("C2M-LangList");
        if (appProperty == null || appProperty.length() == 0) {
            c = 5;
            f46a[0] = 1;
            f46a[1] = 0;
            f46a[2] = 2;
            f46a[3] = 3;
            f46a[4] = 4;
            return;
        }
        c = 0;
        if (appProperty.indexOf("en-GB") > -1) {
            int[] iArrEn = f46a;
            int iEn = c;
            c = iEn + 1;
            iArrEn[iEn] = 1;
        }
        if (appProperty.indexOf("fr-FR") > -1) {
            int[] iArr = f46a;
            int i2 = c;
            c = i2 + 1;
            iArr[i2] = 0;
        }
        if (appProperty.indexOf("de-DE") > -1) {
            int[] iArr3 = f46a;
            int i4 = c;
            c = i4 + 1;
            iArr3[i4] = 2;
        }
        if (appProperty.indexOf("es-ES") > -1) {
            int[] iArr4 = f46a;
            int i5 = c;
            c = i5 + 1;
            iArr4[i5] = 3;
        }
        if (appProperty.indexOf("it-IT") > -1) {
            int[] iArr5 = f46a;
            int i6 = c;
            c = i6 + 1;
            iArr5[i6] = 4;
        }
        if (c == 0) {
            int[] iArr6 = f46a;
            int i7 = c;
            c = i7 + 1;
            iArr6[i7] = 1;
        }
    }

    void p(Graphics graphics) {
        if (EdgeConfig.g) {
            cQ = EdgeConfig.f19d;
            cR = EdgeConfig.f20e;
        } else if (graphics != null && EdgeConfig.h && EdgeConfig.f21f == 1) {
            cQ = graphics.getClipWidth();
            cR = graphics.getClipHeight();
        } else {
            cQ = getWidth();
            cR = getHeight();
        }
        f41a = (((30 * cQ) / 18) / 10) * 10;
        b = (((30 * cR) / 11) / 10) * 10;
        int i2 = cQ;
        int i3 = cR;
        f78g = new int[i2 * i3];
        f79a = Image.createImage(i2, i3);
        f80a = f79a.getGraphics();
    }
}
