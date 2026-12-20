package ac;

import com.genexus.android.websockets.WebSocketClient;
import hc.y;
import java.lang.reflect.Array;
import java.util.Hashtable;
import java.util.StringTokenizer;
import java.util.Vector;
import org.apache.commons.collections4.trie.KeyAnalyzer;
import wb.e;

/* loaded from: classes3.dex */
public class f {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;
    public static final int J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int O;
    public static final int P;
    public static final int Q;
    public static final int R;
    public static final int S;
    public static final int T;
    public static final int U;
    public static final int V;
    private static final bc.e W;
    private static final bc.d X;
    private static final bc.d Y;
    private static final bc.d Z;

    /* renamed from: a0, reason: collision with root package name */
    private static final bc.d f669a0;

    /* renamed from: b0, reason: collision with root package name */
    private static final bc.d f670b0;

    /* renamed from: c0, reason: collision with root package name */
    private static final bc.d f671c0;

    /* renamed from: d0, reason: collision with root package name */
    private static final bc.d f672d0;

    /* renamed from: e0, reason: collision with root package name */
    private static final bc.d f673e0;

    /* renamed from: f0, reason: collision with root package name */
    private static final bc.d f674f0;

    /* renamed from: g0, reason: collision with root package name */
    private static final bc.d f675g0;

    /* renamed from: h, reason: collision with root package name */
    private static int f676h = 0;

    /* renamed from: h0, reason: collision with root package name */
    private static final bc.d f677h0;

    /* renamed from: i, reason: collision with root package name */
    public static final int f678i = 0;

    /* renamed from: i0, reason: collision with root package name */
    private static final bc.d f679i0;

    /* renamed from: j, reason: collision with root package name */
    public static final int f680j = 1;

    /* renamed from: j0, reason: collision with root package name */
    private static final bc.d f681j0;

    /* renamed from: k, reason: collision with root package name */
    public static final int f682k;

    /* renamed from: k0, reason: collision with root package name */
    private static final bc.d f683k0;

    /* renamed from: l, reason: collision with root package name */
    public static final int f684l;

    /* renamed from: l0, reason: collision with root package name */
    private static final bc.d f685l0;

    /* renamed from: m, reason: collision with root package name */
    public static final int f686m;

    /* renamed from: m0, reason: collision with root package name */
    private static final bc.d f687m0;

    /* renamed from: n, reason: collision with root package name */
    public static final int f688n;

    /* renamed from: n0, reason: collision with root package name */
    private static final Hashtable f689n0;

    /* renamed from: o, reason: collision with root package name */
    public static final int f690o;

    /* renamed from: o0, reason: collision with root package name */
    private static final Hashtable f691o0;

    /* renamed from: p, reason: collision with root package name */
    public static final int f692p;

    /* renamed from: p0, reason: collision with root package name */
    private static final org.apache.xerces.impl.dv.k[] f693p0;

    /* renamed from: q, reason: collision with root package name */
    public static final int f694q;

    /* renamed from: q0, reason: collision with root package name */
    private static boolean[] f695q0;

    /* renamed from: r, reason: collision with root package name */
    public static final int f696r;

    /* renamed from: r0, reason: collision with root package name */
    private static Object[] f697r0;

    /* renamed from: s, reason: collision with root package name */
    public static final int f698s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f699t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f700u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f701v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f702w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f703x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f704y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f705z;

    /* renamed from: a, reason: collision with root package name */
    protected o f706a;

    /* renamed from: b, reason: collision with root package name */
    protected hc.q f707b = null;

    /* renamed from: c, reason: collision with root package name */
    protected Hashtable f708c = new Hashtable();

    /* renamed from: d, reason: collision with root package name */
    protected Vector f709d = new Vector();

    /* renamed from: e, reason: collision with root package name */
    protected boolean[] f710e;

    /* renamed from: f, reason: collision with root package name */
    Object[][] f711f;

    /* renamed from: g, reason: collision with root package name */
    int f712g;

    static {
        int i10 = 1 + 1;
        int i11 = i10 + 1;
        f682k = i10;
        int i12 = i10 + 2;
        f684l = i11;
        int i13 = i10 + 3;
        f686m = i12;
        int i14 = i10 + 4;
        f688n = i13;
        int i15 = i10 + 5;
        f690o = i14;
        int i16 = i10 + 6;
        f692p = i15;
        int i17 = i10 + 7;
        f694q = i16;
        int i18 = i10 + 8;
        f696r = i17;
        int i19 = i10 + 9;
        f698s = i18;
        int i20 = i10 + 10;
        f699t = i19;
        int i21 = i10 + 11;
        f700u = i20;
        int i22 = i10 + 12;
        f701v = i21;
        int i23 = i10 + 13;
        f702w = i22;
        int i24 = i10 + 14;
        f703x = i23;
        int i25 = i10 + 15;
        f704y = i24;
        int i26 = i10 + 16;
        f705z = i25;
        A = i26;
        int i27 = i10 + 18;
        B = i10 + 17;
        C = i27;
        int i28 = i10 + 20;
        D = i10 + 19;
        int i29 = i10 + 21;
        E = i28;
        int i30 = i10 + 22;
        F = i29;
        int i31 = i10 + 23;
        G = i30;
        int i32 = i10 + 24;
        H = i31;
        int i33 = i10 + 25;
        I = i32;
        int i34 = i10 + 26;
        J = i33;
        int i35 = i10 + 27;
        K = i34;
        int i36 = i10 + 28;
        L = i35;
        int i37 = i10 + 29;
        M = i36;
        int i38 = i10 + 30;
        N = i37;
        int i39 = i10 + 31;
        O = i38;
        P = i39;
        int i40 = i10 + 33;
        Q = i10 + 32;
        int i41 = i10 + 34;
        R = i40;
        int i42 = i10 + 35;
        S = i41;
        T = i42;
        U = i10 + 36;
        f676h = i10 + 38;
        V = i10 + 37;
        bc.e eVar = new bc.e();
        W = eVar;
        X = eVar.a(1);
        bc.d a10 = eVar.a(0);
        Y = a10;
        bc.d a11 = eVar.a(0);
        Z = a11;
        bc.d a12 = eVar.a(1);
        f669a0 = a12;
        f670b0 = eVar.a(3);
        f671c0 = eVar.a(2);
        bc.d a13 = eVar.a(1);
        f672d0 = a13;
        f673e0 = eVar.a(3);
        f674f0 = eVar.a(2);
        bc.d a14 = eVar.a(0);
        f675g0 = a14;
        f677h0 = eVar.a(1);
        f679i0 = eVar.a(2);
        f681j0 = eVar.a(0);
        f683k0 = eVar.a(1);
        f685l0 = eVar.a(2);
        f687m0 = eVar.a(-1);
        Hashtable hashtable = new Hashtable(29);
        f689n0 = hashtable;
        Hashtable hashtable2 = new Hashtable(79);
        f691o0 = hashtable2;
        org.apache.xerces.impl.dv.k[] kVarArr = new org.apache.xerces.impl.dv.k[9];
        f693p0 = kVarArr;
        e.a aVar = wb.e.M;
        android.support.v4.media.session.b.a(aVar.G("anyURI"));
        kVarArr[0] = null;
        android.support.v4.media.session.b.a(aVar.G("ID"));
        kVarArr[1] = null;
        android.support.v4.media.session.b.a(aVar.G("QName"));
        kVarArr[2] = null;
        android.support.v4.media.session.b.a(aVar.G("string"));
        kVarArr[3] = null;
        android.support.v4.media.session.b.a(aVar.G("token"));
        kVarArr[4] = null;
        android.support.v4.media.session.b.a(aVar.G("NCName"));
        kVarArr[5] = null;
        kVarArr[6] = null;
        kVarArr[6] = null;
        android.support.v4.media.session.b.a(aVar.G("language"));
        kVarArr[8] = null;
        String str = wb.g.W;
        Boolean bool = Boolean.FALSE;
        String str2 = wb.g.X;
        String str3 = wb.g.Y;
        String str4 = wb.g.Z;
        String str5 = wb.g.f35551a0;
        String str6 = wb.g.f35553b0;
        String str7 = wb.g.f35555c0;
        String str8 = wb.g.f35557d0;
        String str9 = wb.g.f35559e0;
        String str10 = wb.g.f35561f0;
        String str11 = wb.g.f35563g0;
        String str12 = wb.g.f35565h0;
        String str13 = wb.g.f35567i0;
        String str14 = wb.g.f35569j0;
        String str15 = wb.g.f35571k0;
        String str16 = wb.g.f35573l0;
        String str17 = wb.g.f35575m0;
        String str18 = wb.g.f35577n0;
        String str19 = wb.g.f35579o0;
        String str20 = wb.g.f35581p0;
        String str21 = wb.g.f35583q0;
        String str22 = wb.g.f35597x0;
        String str23 = wb.g.f35585r0;
        String str24 = wb.g.f35587s0;
        String str25 = wb.g.f35589t0;
        String str26 = wb.g.f35591u0;
        String str27 = wb.g.f35593v0;
        String str28 = wb.g.f35595w0;
        String str29 = wb.g.f35599y0;
        String str30 = wb.g.f35601z0;
        String str31 = wb.g.A0;
        String str32 = wb.g.B0;
        String str33 = wb.g.C0;
        String str34 = wb.g.D0;
        String str35 = wb.g.E0;
        c[] cVarArr = {new c(str, -15, 0, bool), new c(str2, -6, 1, a10), new c(str3, 2, i10, null), new c(str3, 2, i10, null), new c(str4, -1, i11, null), new c(str4, -2, i11, null), new c(str5, -1, i12, a11), new c(str6, 3, i13, null), new c(str7, -6, i14, a10), new c(str8, -3, i15, null), new c(str8, -4, i15, null), new c(str9, -5, i16, a11), new c(str10, 3, i17, null), new c(str10, -15, i17, bool), new c(str11, -6, i18, null), new c(str12, 1, i19, null), new c(str13, 2, i20, null), new c(str14, -7, i21, eVar.a(1)), new c(str14, -8, i21, eVar.a(1)), new c(str15, -9, i22, null), new c(str16, -16, i23, eVar.a(1)), new c(str16, -10, i23, eVar.a(1)), new c(str17, -15, i24, bool), new c(str17, -15, i24, null), new c(str18, 5, i25, null), new c(str19, -11, i26, a13), new c(str19, 0, i26, null), new c(str20, -15, i27, bool), new c(str21, -12, i28, a12), new c(str22, 4, i29, null), new c(str23, 2, i30, null), new c(str24, 2, i31, null), new c(str25, 0, i32, null), new c(str25, 0, i32, null), new c(str26, 0, i33, null), new c(str27, 2, i34, null), new c(str28, 0, i35, null), new c(str29, 0, i36, null), new c(str30, 2, i37, null), new c(str31, -13, i38, a14), new c(str32, -16, i39, null), new c(str32, -17, i39, null), new c(str32, 3, i39, null), new c(str32, -14, i39, null), new c(str33, 4, i40, null), new c(str34, 8, i41, null), new c(str35, 6, i42, null), new c(str35, 7, i42, null)};
        a b10 = a.b(5);
        b10.c(str6, cVarArr[7]);
        b10.c(str10, cVarArr[12]);
        b10.c(str12, cVarArr[15]);
        b10.c(str18, cVarArr[24]);
        b10.c(str30, cVarArr[38]);
        hashtable.put(wb.g.f35572l, b10);
        a b11 = a.b(7);
        b11.c(str6, cVarArr[7]);
        b11.c(str10, cVarArr[12]);
        b11.c(str11, cVarArr[14]);
        b11.c(str12, cVarArr[15]);
        b11.c(str18, cVarArr[24]);
        b11.c(str30, cVarArr[38]);
        b11.c(str31, cVarArr[39]);
        hashtable2.put("attribute_n", b11);
        a b12 = a.b(5);
        b12.c(str6, cVarArr[7]);
        b12.c(str10, cVarArr[12]);
        b12.c(str12, cVarArr[15]);
        b12.c(str23, cVarArr[30]);
        b12.c(str31, cVarArr[39]);
        hashtable2.put("attribute_r", b12);
        a b13 = a.b(10);
        b13.c(str, cVarArr[0]);
        b13.c(str4, cVarArr[4]);
        b13.c(str6, cVarArr[7]);
        b13.c(str8, cVarArr[9]);
        b13.c(str10, cVarArr[12]);
        b13.c(str12, cVarArr[15]);
        b13.c(str18, cVarArr[24]);
        b13.c(str20, cVarArr[27]);
        b13.c(str27, cVarArr[35]);
        b13.c(str30, cVarArr[38]);
        hashtable.put(wb.g.f35584r, b13);
        a b14 = a.b(10);
        b14.c(str4, cVarArr[4]);
        b14.c(str6, cVarArr[7]);
        b14.c(str10, cVarArr[12]);
        b14.c(str11, cVarArr[14]);
        b14.c(str12, cVarArr[15]);
        b14.c(str14, cVarArr[17]);
        b14.c(str16, cVarArr[20]);
        b14.c(str18, cVarArr[24]);
        b14.c(str20, cVarArr[27]);
        b14.c(str30, cVarArr[38]);
        hashtable2.put("element_n", b14);
        a b15 = a.b(4);
        b15.c(str12, cVarArr[15]);
        b15.c(str14, cVarArr[17]);
        b15.c(str16, cVarArr[20]);
        b15.c(str23, cVarArr[30]);
        hashtable2.put("element_r", b15);
        a b16 = a.b(6);
        b16.c(str, cVarArr[0]);
        b16.c(str4, cVarArr[5]);
        b16.c(str8, cVarArr[9]);
        b16.c(str12, cVarArr[15]);
        b16.c(str17, cVarArr[22]);
        b16.c(str18, cVarArr[24]);
        String str36 = wb.g.f35580p;
        hashtable.put(str36, b16);
        a b17 = a.b(4);
        b17.c(str12, cVarArr[15]);
        b17.c(str18, cVarArr[24]);
        b17.c(str22, cVarArr[29]);
        b17.c(str28, cVarArr[36]);
        hashtable.put(wb.g.J, b17);
        a b18 = a.b(2);
        b18.c(str12, cVarArr[15]);
        b18.c(str17, cVarArr[22]);
        hashtable2.put(str36, b18);
        a b19 = a.b(1);
        b19.c(str12, cVarArr[15]);
        hashtable2.put(wb.g.Q, b19);
        a b20 = a.b(2);
        b20.c(str3, cVarArr[3]);
        b20.c(str12, cVarArr[15]);
        hashtable2.put(wb.g.M, b20);
        a b21 = a.b(2);
        b21.c(str3, cVarArr[2]);
        b21.c(str12, cVarArr[15]);
        hashtable2.put(wb.g.f35588t, b21);
        a b22 = a.b(2);
        b22.c(str12, cVarArr[15]);
        b22.c(str23, cVarArr[30]);
        String str37 = wb.g.f35574m;
        hashtable2.put(str37, b22);
        a b23 = a.b(3);
        b23.c(str12, cVarArr[15]);
        b23.c(str19, cVarArr[25]);
        b23.c(str21, cVarArr[28]);
        hashtable2.put(wb.g.f35568j, b23);
        a b24 = a.b(2);
        b24.c(str12, cVarArr[15]);
        b24.c(str17, cVarArr[23]);
        hashtable2.put(wb.g.f35578o, b24);
        a b25 = a.b(2);
        b25.c(str12, cVarArr[15]);
        b25.c(str18, cVarArr[24]);
        hashtable.put(str37, b25);
        a b26 = a.b(2);
        b26.c(str12, cVarArr[15]);
        b26.c(str18, cVarArr[24]);
        String str38 = wb.g.f35594w;
        hashtable.put(str38, b26);
        a b27 = a.b(4);
        b27.c(str12, cVarArr[15]);
        b27.c(str14, cVarArr[17]);
        b27.c(str16, cVarArr[20]);
        b27.c(str23, cVarArr[30]);
        hashtable2.put(str38, b27);
        a b28 = a.b(3);
        b28.c(str12, cVarArr[15]);
        b28.c(str14, cVarArr[18]);
        b28.c(str16, cVarArr[21]);
        hashtable2.put(wb.g.f35562g, b28);
        a b29 = a.b(3);
        b29.c(str12, cVarArr[15]);
        b29.c(str14, cVarArr[17]);
        b29.c(str16, cVarArr[20]);
        hashtable2.put(wb.g.f35576n, b29);
        hashtable2.put(wb.g.P, b29);
        a b30 = a.b(5);
        b30.c(str12, cVarArr[15]);
        b30.c(str14, cVarArr[17]);
        b30.c(str16, cVarArr[20]);
        b30.c(str19, cVarArr[25]);
        b30.c(str21, cVarArr[28]);
        hashtable2.put(wb.g.f35566i, b30);
        a b31 = a.b(2);
        b31.c(str12, cVarArr[15]);
        b31.c(str18, cVarArr[24]);
        hashtable2.put(wb.g.U, b31);
        hashtable2.put(wb.g.f35600z, b31);
        a b32 = a.b(3);
        b32.c(str12, cVarArr[15]);
        b32.c(str18, cVarArr[24]);
        b32.c(str24, cVarArr[31]);
        hashtable2.put(wb.g.A, b32);
        a b33 = a.b(2);
        b33.c(str12, cVarArr[15]);
        b33.c(str35, cVarArr[46]);
        hashtable2.put(wb.g.O, b33);
        a b34 = a.b(2);
        b34.c(str12, cVarArr[15]);
        b34.c(str35, cVarArr[47]);
        hashtable2.put(wb.g.f35590u, b34);
        a b35 = a.b(1);
        b35.c(str12, cVarArr[15]);
        String str39 = wb.g.f35564h;
        hashtable.put(str39, b35);
        hashtable2.put(str39, b35);
        a b36 = a.b(1);
        b36.c(str26, cVarArr[34]);
        String str40 = wb.g.f35570k;
        hashtable.put(str40, b36);
        hashtable2.put(str40, b36);
        a b37 = a.b(2);
        b37.c(str26, cVarArr[34]);
        b37.c(str34, cVarArr[45]);
        String str41 = wb.g.f35582q;
        hashtable.put(str41, b37);
        hashtable2.put(str41, b37);
        a b38 = a.b(3);
        b38.c(str8, cVarArr[10]);
        b38.c(str12, cVarArr[15]);
        b38.c(str18, cVarArr[24]);
        String str42 = wb.g.R;
        hashtable.put(str42, b38);
        a b39 = a.b(2);
        b39.c(str8, cVarArr[10]);
        b39.c(str12, cVarArr[15]);
        hashtable2.put(str42, b39);
        a b40 = a.b(2);
        b40.c(str12, cVarArr[15]);
        b40.c(str13, cVarArr[16]);
        hashtable2.put(wb.g.C, b40);
        a b41 = a.b(2);
        b41.c(str12, cVarArr[15]);
        b41.c(str15, cVarArr[19]);
        hashtable2.put(wb.g.T, b41);
        a b42 = a.b(8);
        b42.c(str2, cVarArr[1]);
        b42.c(str5, cVarArr[6]);
        b42.c(str7, cVarArr[8]);
        b42.c(str9, cVarArr[11]);
        b42.c(str12, cVarArr[15]);
        b42.c(str29, cVarArr[37]);
        b42.c(str33, cVarArr[44]);
        b42.c(str34, cVarArr[45]);
        hashtable.put(wb.g.N, b42);
        a b43 = a.b(2);
        b43.c(str12, cVarArr[15]);
        b43.c(str25, cVarArr[32]);
        hashtable.put(wb.g.f35598y, b43);
        hashtable.put(wb.g.L, b43);
        a b44 = a.b(3);
        b44.c(str12, cVarArr[15]);
        b44.c(str19, cVarArr[26]);
        b44.c(str25, cVarArr[33]);
        hashtable.put(wb.g.f35596x, b44);
        a b45 = a.b(3);
        b45.c(str12, cVarArr[15]);
        b45.c(str32, cVarArr[40]);
        b45.c(str10, cVarArr[13]);
        hashtable2.put(wb.g.B, b45);
        hashtable2.put(wb.g.I, b45);
        hashtable2.put(wb.g.F, b45);
        hashtable2.put(wb.g.f35592v, b45);
        a b46 = a.b(3);
        b46.c(str12, cVarArr[15]);
        b46.c(str32, cVarArr[41]);
        b46.c(str10, cVarArr[13]);
        hashtable2.put(wb.g.S, b46);
        a b47 = a.b(2);
        b47.c(str12, cVarArr[15]);
        b47.c(str32, cVarArr[42]);
        hashtable2.put(wb.g.K, b47);
        a b48 = a.b(2);
        b48.c(str12, cVarArr[15]);
        b48.c(str32, cVarArr[42]);
        hashtable2.put(wb.g.f35586s, b48);
        a b49 = a.b(3);
        b49.c(str12, cVarArr[15]);
        b49.c(str32, cVarArr[43]);
        b49.c(str10, cVarArr[13]);
        hashtable2.put(wb.g.V, b49);
        a b50 = a.b(3);
        b50.c(str12, cVarArr[15]);
        b50.c(str32, cVarArr[42]);
        b50.c(str10, cVarArr[13]);
        hashtable2.put(wb.g.E, b50);
        hashtable2.put(wb.g.D, b50);
        hashtable2.put(wb.g.H, b50);
        hashtable2.put(wb.g.G, b50);
        int i43 = f676h;
        f695q0 = new boolean[i43];
        f697r0 = new Object[i43];
    }

    public f(o oVar) {
        this.f706a = null;
        int i10 = f676h;
        this.f710e = new boolean[i10];
        this.f711f = (Object[][]) Array.newInstance((Class<?>) Object.class, 10, i10);
        this.f712g = 0;
        this.f706a = oVar;
    }

    private Object h(Object[] objArr, String str, String str2, int i10, u uVar) {
        int i11;
        String str3;
        Object obj;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        if (str2 == null) {
            return null;
        }
        String v10 = hc.u.v(str2);
        switch (i10) {
            case -17:
                char c10 = 1;
                try {
                    if (v10.length() > 0 && v10.charAt(0) == '+') {
                        v10 = v10.substring(1);
                    }
                    try {
                        bc.d a10 = W.a(Integer.parseInt(v10));
                        if (a10.a() > 0) {
                            return a10;
                        }
                        throw new org.apache.xerces.impl.dv.e("cvc-datatype-valid.1.2.1", new Object[]{v10, "positiveInteger"});
                    } catch (NumberFormatException unused) {
                        i11 = 2;
                        c10 = 1;
                        Object[] objArr2 = new Object[i11];
                        objArr2[0] = v10;
                        objArr2[c10] = "positiveInteger";
                        throw new org.apache.xerces.impl.dv.e("cvc-datatype-valid.1.2.1", objArr2);
                    }
                } catch (NumberFormatException unused2) {
                    i11 = 2;
                }
                break;
            case -16:
                try {
                    if (v10.length() > 0 && v10.charAt(0) == '+') {
                        v10 = v10.substring(1);
                    }
                    bc.d a11 = W.a(Integer.parseInt(v10));
                    int a12 = a11.a();
                    obj = a11;
                    if (a12 < 0) {
                        throw new org.apache.xerces.impl.dv.e("cvc-datatype-valid.1.2.1", new Object[]{v10, "nonNegativeInteger"});
                    }
                    return obj;
                } catch (NumberFormatException unused3) {
                    throw new org.apache.xerces.impl.dv.e("cvc-datatype-valid.1.2.1", new Object[]{v10, "nonNegativeInteger"});
                }
            case -15:
                if (v10.equals("false") || v10.equals(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED)) {
                    return Boolean.FALSE;
                }
                if (v10.equals("true") || v10.equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED)) {
                    return Boolean.TRUE;
                }
                throw new org.apache.xerces.impl.dv.e("cvc-datatype-valid.1.2.1", new Object[]{v10, "boolean"});
            case -14:
                if (v10.equals("preserve")) {
                    return f681j0;
                }
                if (v10.equals("replace")) {
                    return f683k0;
                }
                if (v10.equals("collapse")) {
                    return f685l0;
                }
                throw new org.apache.xerces.impl.dv.e("cvc-enumeration-valid", new Object[]{v10, "(preserve | replace | collapse)"});
            case -13:
                if (v10.equals("optional")) {
                    return f675g0;
                }
                if (v10.equals("required")) {
                    return f677h0;
                }
                if (v10.equals("prohibited")) {
                    return f679i0;
                }
                throw new org.apache.xerces.impl.dv.e("cvc-enumeration-valid", new Object[]{v10, "(optional | prohibited | required)"});
            case -12:
                if (v10.equals("strict")) {
                    return f669a0;
                }
                if (v10.equals("lax")) {
                    return f670b0;
                }
                if (v10.equals("skip")) {
                    return f671c0;
                }
                throw new org.apache.xerces.impl.dv.e("cvc-enumeration-valid", new Object[]{v10, "(lax | skip | strict)"});
            case -11:
                if (v10.equals("##any")) {
                    return f672d0;
                }
                if (v10.equals("##other")) {
                    Object obj2 = f674f0;
                    objArr[B] = new String[]{uVar.f813h, null};
                    obj = obj2;
                } else {
                    Object obj3 = f673e0;
                    this.f709d.removeAllElements();
                    StringTokenizer stringTokenizer = new StringTokenizer(v10, " \n\t\r");
                    while (stringTokenizer.hasMoreTokens()) {
                        try {
                            String nextToken = stringTokenizer.nextToken();
                            if (nextToken.equals("##local")) {
                                str3 = null;
                            } else {
                                if (!nextToken.equals("##targetNamespace")) {
                                    org.apache.xerces.impl.dv.k kVar = f693p0[0];
                                    ub.d dVar = uVar.f817l;
                                    throw null;
                                }
                                str3 = uVar.f813h;
                            }
                            if (!this.f709d.contains(str3)) {
                                this.f709d.addElement(str3);
                            }
                        } catch (org.apache.xerces.impl.dv.e unused4) {
                            throw new org.apache.xerces.impl.dv.e("cvc-datatype-valid.1.2.3", new Object[]{v10, "((##any | ##other) | List of (anyURI | (##targetNamespace | ##local)) )"});
                        }
                    }
                    String[] strArr = new String[this.f709d.size()];
                    this.f709d.copyInto(strArr);
                    objArr[B] = strArr;
                    obj = obj3;
                }
                return obj;
            case -10:
                if (v10.equals(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED)) {
                    return W.a(0);
                }
                if (v10.equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED)) {
                    return W.a(1);
                }
                throw new org.apache.xerces.impl.dv.e("cvc-enumeration-valid", new Object[]{v10, "(0 | 1)"});
            case -9:
                Object vector = new Vector();
                try {
                    StringTokenizer stringTokenizer2 = new StringTokenizer(v10, " \n\t\r");
                    obj = vector;
                    if (stringTokenizer2.hasMoreTokens()) {
                        stringTokenizer2.nextToken();
                        org.apache.xerces.impl.dv.k kVar2 = f693p0[2];
                        ub.d dVar2 = uVar.f817l;
                        throw null;
                    }
                    return obj;
                } catch (org.apache.xerces.impl.dv.e unused5) {
                    throw new org.apache.xerces.impl.dv.e("cvc-datatype-valid.1.2.2", new Object[]{v10, "(List of QName)"});
                }
            case -8:
                if (v10.equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED)) {
                    return W.a(1);
                }
                throw new org.apache.xerces.impl.dv.e("cvc-enumeration-valid", new Object[]{v10, "(1)"});
            case -7:
                if (v10.equals("unbounded")) {
                    return f687m0;
                }
                try {
                    return h(objArr, str, v10, -16, uVar);
                } catch (NumberFormatException unused6) {
                    throw new org.apache.xerces.impl.dv.e("cvc-datatype-valid.1.2.3", new Object[]{v10, "(nonNegativeInteger | unbounded)"});
                }
            case -6:
                if (v10.equals("qualified")) {
                    return X;
                }
                if (v10.equals("unqualified")) {
                    return Y;
                }
                throw new org.apache.xerces.impl.dv.e("cvc-enumeration-valid", new Object[]{v10, "(qualified | unqualified)"});
            case -5:
                if (!v10.equals("#all")) {
                    StringTokenizer stringTokenizer3 = new StringTokenizer(v10, " \n\t\r");
                    i12 = 0;
                    while (stringTokenizer3.hasMoreTokens()) {
                        String nextToken2 = stringTokenizer3.nextToken();
                        if (nextToken2.equals("extension")) {
                            i13 = i12 | 1;
                        } else if (nextToken2.equals("restriction")) {
                            i13 = i12 | 2;
                        } else if (nextToken2.equals("list")) {
                            i13 = i12 | 16;
                        } else {
                            if (!nextToken2.equals("union")) {
                                throw new org.apache.xerces.impl.dv.e("cvc-datatype-valid.1.2.3", new Object[]{v10, "(#all | List of (extension | restriction | list | union))"});
                            }
                            i13 = i12 | 8;
                        }
                        i12 = i13;
                    }
                    return W.a(i12);
                }
                i12 = 31;
                return W.a(i12);
            case -4:
                if (!v10.equals("#all")) {
                    StringTokenizer stringTokenizer4 = new StringTokenizer(v10, " \n\t\r");
                    i12 = 0;
                    while (stringTokenizer4.hasMoreTokens()) {
                        String nextToken3 = stringTokenizer4.nextToken();
                        if (nextToken3.equals("list")) {
                            i14 = i12 | 16;
                        } else if (nextToken3.equals("union")) {
                            i14 = i12 | 8;
                        } else {
                            if (!nextToken3.equals("restriction")) {
                                throw new org.apache.xerces.impl.dv.e("cvc-datatype-valid.1.2.3", new Object[]{v10, "(#all | List of (list | union | restriction))"});
                            }
                            i14 = i12 | 2;
                        }
                        i12 = i14;
                    }
                    return W.a(i12);
                }
                i12 = 31;
                return W.a(i12);
            case KeyAnalyzer.OUT_OF_BOUNDS_BIT_KEY /* -3 */:
            case -2:
                if (!v10.equals("#all")) {
                    StringTokenizer stringTokenizer5 = new StringTokenizer(v10, " \n\t\r");
                    i12 = 0;
                    while (stringTokenizer5.hasMoreTokens()) {
                        String nextToken4 = stringTokenizer5.nextToken();
                        if (nextToken4.equals("extension")) {
                            i15 = i12 | 1;
                        } else {
                            if (!nextToken4.equals("restriction")) {
                                throw new org.apache.xerces.impl.dv.e("cvc-datatype-valid.1.2.3", new Object[]{v10, "(#all | List of (extension | restriction))"});
                            }
                            i15 = i12 | 2;
                        }
                        i12 = i15;
                    }
                    return W.a(i12);
                }
                i12 = 31;
                return W.a(i12);
            case -1:
                if (!v10.equals("#all")) {
                    StringTokenizer stringTokenizer6 = new StringTokenizer(v10, " \n\t\r");
                    i12 = 0;
                    while (stringTokenizer6.hasMoreTokens()) {
                        String nextToken5 = stringTokenizer6.nextToken();
                        if (nextToken5.equals("extension")) {
                            i16 = i12 | 1;
                        } else if (nextToken5.equals("restriction")) {
                            i16 = i12 | 2;
                        } else {
                            if (!nextToken5.equals("substitution")) {
                                throw new org.apache.xerces.impl.dv.e("cvc-datatype-valid.1.2.3", new Object[]{v10, "(#all | List of (extension | restriction | substitution))"});
                            }
                            i16 = i12 | 4;
                        }
                        i12 = i16;
                    }
                    return W.a(i12);
                }
                i12 = 31;
                return W.a(i12);
            default:
                return null;
        }
    }

    public Object[] a(he.j jVar, boolean z10, u uVar) {
        return b(jVar, z10, uVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object[] b(he.j jVar, boolean z10, u uVar, boolean z11) {
        String str;
        a aVar;
        String str2;
        c cVar;
        int i10;
        int i11;
        int i12;
        Object obj;
        char c10;
        int i13;
        if (jVar == null) {
            return null;
        }
        he.a[] d10 = hc.c.d(jVar);
        f(jVar, d10, uVar.f806a);
        String j10 = hc.c.j(jVar);
        String h10 = hc.c.h(jVar);
        boolean z12 = true;
        if (!wb.g.f35560f.equals(j10)) {
            d("s4s-elt-schema-ns", new Object[]{h10}, jVar);
        }
        Hashtable hashtable = f689n0;
        if (!z10) {
            hashtable = f691o0;
            if (h10.equals(wb.g.f35584r)) {
                str = hc.c.b(jVar, wb.g.f35585r0) != null ? "element_r" : "element_n";
            } else if (h10.equals(wb.g.f35572l)) {
                str = hc.c.b(jVar, wb.g.f35585r0) != null ? "attribute_r" : "attribute_n";
            }
            aVar = (a) hashtable.get(str);
            if (aVar != null) {
                d("s4s-elt-invalid", new Object[]{h10}, jVar);
                return null;
            }
            Object[] c11 = c();
            System.arraycopy(f695q0, 0, this.f710e, 0, f676h);
            int length = d10.length;
            int i14 = 0;
            while (i14 < length) {
                he.a aVar2 = d10[i14];
                String name = aVar2.getName();
                String j11 = hc.c.j(aVar2);
                String q10 = hc.c.q(aVar2);
                if (name.startsWith("xml")) {
                    if (!"xmlns".equals(hc.c.n(aVar2)) && !"xmlns".equals(name)) {
                        if (wb.g.D0.equals(name) && (wb.g.N.equals(h10) || wb.g.f35582q.equals(h10))) {
                            j11 = null;
                        }
                    }
                    i10 = i14;
                    i11 = length;
                    obj = null;
                    i14 = i10 + 1;
                    length = i11;
                    z12 = true;
                }
                if (j11 == null || j11.length() == 0) {
                    c a10 = aVar.a(name);
                    if (a10 == null) {
                        Object[] objArr = new Object[2];
                        objArr[0] = h10;
                        objArr[z12 ? 1 : 0] = name;
                        d("s4s-att-not-allowed", objArr, jVar);
                    } else {
                        boolean[] zArr = this.f710e;
                        int i15 = a10.f661c;
                        zArr[i15] = z12;
                        try {
                            i13 = a10.f660b;
                        } catch (org.apache.xerces.impl.dv.e e10) {
                            e = e10;
                            str2 = name;
                            cVar = a10;
                            i10 = i14;
                            i11 = length;
                            i12 = 3;
                            obj = null;
                        }
                        if (i13 >= 0) {
                            i12 = 3;
                            if (i13 == 3 || i13 == 6 || i13 == 7) {
                                obj = null;
                                try {
                                    c11[i15] = q10;
                                    i10 = i14;
                                    i11 = length;
                                } catch (org.apache.xerces.impl.dv.e e11) {
                                    e = e11;
                                }
                            } else {
                                try {
                                    org.apache.xerces.impl.dv.k kVar = f693p0[i13];
                                    throw null;
                                } catch (org.apache.xerces.impl.dv.e e12) {
                                    e = e12;
                                    obj = null;
                                }
                            }
                            str2 = name;
                            cVar = a10;
                            i10 = i14;
                            i11 = length;
                            c10 = 2;
                            Object[] objArr2 = new Object[i12];
                            objArr2[0] = h10;
                            objArr2[1] = str2;
                            objArr2[c10] = e.getMessage();
                            d("s4s-att-invalid-value", objArr2, jVar);
                            c cVar2 = cVar;
                            Object obj2 = cVar2.f662d;
                            if (obj2 != null) {
                                c11[cVar2.f661c] = obj2;
                            }
                        } else {
                            i12 = 3;
                            obj = null;
                            str2 = name;
                            c10 = 2;
                            cVar = a10;
                            i10 = i14;
                            i11 = length;
                            try {
                                c11[i15] = h(c11, str2, q10, i13, uVar);
                            } catch (org.apache.xerces.impl.dv.e e13) {
                                e = e13;
                            }
                        }
                        if (h10.equals(wb.g.f35586s) && z11) {
                            c11[Q] = new wb.f(uVar.f806a);
                        }
                        i14 = i10 + 1;
                        length = i11;
                        z12 = true;
                    }
                } else if (j11.equals(wb.g.f35560f)) {
                    Object[] objArr3 = new Object[2];
                    objArr3[0] = h10;
                    objArr3[z12 ? 1 : 0] = name;
                    d("s4s-att-not-allowed", objArr3, jVar);
                } else {
                    int i16 = D;
                    if (c11[i16] == null) {
                        c11[i16] = new Vector(4, 2);
                    }
                    ((Vector) c11[i16]).addElement(name);
                    ((Vector) c11[i16]).addElement(q10);
                }
                i10 = i14;
                i11 = length;
                obj = null;
                i14 = i10 + 1;
                length = i11;
                z12 = true;
            }
            long j12 = 0;
            for (c cVar3 : aVar.f656a) {
                Object obj3 = cVar3.f662d;
                if (obj3 != null) {
                    boolean[] zArr2 = this.f710e;
                    int i17 = cVar3.f661c;
                    if (!zArr2[i17]) {
                        c11[i17] = obj3;
                        j12 |= 1 << i17;
                    }
                }
            }
            c11[U] = new Long(j12);
            int i18 = f701v;
            if (c11[i18] != null) {
                int i19 = f703x;
                int a11 = ((bc.d) c11[i19]).a();
                int a12 = ((bc.d) c11[i18]).a();
                if (a12 != -1 && a11 > a12) {
                    d("p-props-correct.2.1", new Object[]{h10, c11[i19], c11[i18]}, jVar);
                    c11[i19] = c11[i18];
                }
            }
            return c11;
        }
        str = h10;
        aVar = (a) hashtable.get(str);
        if (aVar != null) {
        }
    }

    protected Object[] c() {
        int length = this.f711f.length;
        int i10 = this.f712g;
        if (length == i10) {
            this.f711f = new Object[i10 + 10][];
            while (true) {
                Object[][] objArr = this.f711f;
                if (i10 >= objArr.length) {
                    break;
                }
                objArr[i10] = new Object[f676h];
                i10++;
            }
        }
        Object[][] objArr2 = this.f711f;
        int i11 = this.f712g;
        Object[] objArr3 = objArr2[i11];
        this.f712g = i11 + 1;
        objArr2[i11] = null;
        System.arraycopy(f697r0, 0, objArr3, 0, f676h - 1);
        objArr3[V] = Boolean.FALSE;
        return objArr3;
    }

    void d(String str, Object[] objArr, he.j jVar) {
        this.f706a.W(str, objArr, jVar);
    }

    public void e(hc.q qVar) {
        this.f707b = qVar;
        this.f708c.clear();
    }

    public void f(he.j jVar, he.a[] aVarArr, wb.f fVar) {
        fVar.d();
        for (he.a aVar : aVarArr) {
            String i10 = hc.c.i(aVar);
            String a10 = i10.equals(y.f28838c) ? y.f28836a : i10.startsWith("xmlns:") ? this.f707b.a(hc.c.h(aVar)) : null;
            if (a10 != null) {
                String a11 = this.f707b.a(hc.c.q(aVar));
                fVar.g(a10, a11.length() != 0 ? a11 : null);
            }
        }
    }

    public void g(Object[] objArr, u uVar) {
        if (uVar != null) {
            uVar.f806a.c();
        }
        if (this.f712g == 0 || objArr == null || objArr.length != f676h) {
            return;
        }
        int i10 = V;
        if (((Boolean) objArr[i10]).booleanValue()) {
            return;
        }
        objArr[i10] = Boolean.TRUE;
        Object obj = objArr[D];
        if (obj != null) {
            ((Vector) obj).clear();
        }
        Object[][] objArr2 = this.f711f;
        int i11 = this.f712g - 1;
        this.f712g = i11;
        objArr2[i11] = objArr;
    }
}
