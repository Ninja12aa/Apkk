package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.onesignal.outcomes.OSOutcomeConstants;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d {

    /* renamed from: f, reason: collision with root package name */
    private static final int[] f2214f = {0, 4, 8};

    /* renamed from: g, reason: collision with root package name */
    private static SparseIntArray f2215g = new SparseIntArray();

    /* renamed from: h, reason: collision with root package name */
    private static SparseIntArray f2216h = new SparseIntArray();

    /* renamed from: a, reason: collision with root package name */
    public String f2217a = "";

    /* renamed from: b, reason: collision with root package name */
    public int f2218b = 0;

    /* renamed from: c, reason: collision with root package name */
    private HashMap f2219c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private boolean f2220d = true;

    /* renamed from: e, reason: collision with root package name */
    private HashMap f2221e = new HashMap();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        int f2222a;

        /* renamed from: b, reason: collision with root package name */
        String f2223b;

        /* renamed from: c, reason: collision with root package name */
        public final C0019d f2224c = new C0019d();

        /* renamed from: d, reason: collision with root package name */
        public final c f2225d = new c();

        /* renamed from: e, reason: collision with root package name */
        public final b f2226e = new b();

        /* renamed from: f, reason: collision with root package name */
        public final e f2227f = new e();

        /* renamed from: g, reason: collision with root package name */
        public HashMap f2228g = new HashMap();

        /* renamed from: h, reason: collision with root package name */
        C0018a f2229h;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: androidx.constraintlayout.widget.d$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0018a {

            /* renamed from: a, reason: collision with root package name */
            int[] f2230a = new int[10];

            /* renamed from: b, reason: collision with root package name */
            int[] f2231b = new int[10];

            /* renamed from: c, reason: collision with root package name */
            int f2232c = 0;

            /* renamed from: d, reason: collision with root package name */
            int[] f2233d = new int[10];

            /* renamed from: e, reason: collision with root package name */
            float[] f2234e = new float[10];

            /* renamed from: f, reason: collision with root package name */
            int f2235f = 0;

            /* renamed from: g, reason: collision with root package name */
            int[] f2236g = new int[5];

            /* renamed from: h, reason: collision with root package name */
            String[] f2237h = new String[5];

            /* renamed from: i, reason: collision with root package name */
            int f2238i = 0;

            /* renamed from: j, reason: collision with root package name */
            int[] f2239j = new int[4];

            /* renamed from: k, reason: collision with root package name */
            boolean[] f2240k = new boolean[4];

            /* renamed from: l, reason: collision with root package name */
            int f2241l = 0;

            C0018a() {
            }

            void a(int i6, float f6) {
                int i7 = this.f2235f;
                int[] iArr = this.f2233d;
                if (i7 >= iArr.length) {
                    this.f2233d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f2234e;
                    this.f2234e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f2233d;
                int i8 = this.f2235f;
                iArr2[i8] = i6;
                float[] fArr2 = this.f2234e;
                this.f2235f = i8 + 1;
                fArr2[i8] = f6;
            }

            void b(int i6, int i7) {
                int i8 = this.f2232c;
                int[] iArr = this.f2230a;
                if (i8 >= iArr.length) {
                    this.f2230a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f2231b;
                    this.f2231b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f2230a;
                int i9 = this.f2232c;
                iArr3[i9] = i6;
                int[] iArr4 = this.f2231b;
                this.f2232c = i9 + 1;
                iArr4[i9] = i7;
            }

            void c(int i6, String str) {
                int i7 = this.f2238i;
                int[] iArr = this.f2236g;
                if (i7 >= iArr.length) {
                    this.f2236g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f2237h;
                    this.f2237h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f2236g;
                int i8 = this.f2238i;
                iArr2[i8] = i6;
                String[] strArr2 = this.f2237h;
                this.f2238i = i8 + 1;
                strArr2[i8] = str;
            }

            void d(int i6, boolean z6) {
                int i7 = this.f2241l;
                int[] iArr = this.f2239j;
                if (i7 >= iArr.length) {
                    this.f2239j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f2240k;
                    this.f2240k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f2239j;
                int i8 = this.f2241l;
                iArr2[i8] = i6;
                boolean[] zArr2 = this.f2240k;
                this.f2241l = i8 + 1;
                zArr2[i8] = z6;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(int i6, ConstraintLayout.b bVar) {
            this.f2222a = i6;
            b bVar2 = this.f2226e;
            bVar2.f2261j = bVar.f2120e;
            bVar2.f2263k = bVar.f2122f;
            bVar2.f2265l = bVar.f2124g;
            bVar2.f2267m = bVar.f2126h;
            bVar2.f2269n = bVar.f2128i;
            bVar2.f2271o = bVar.f2130j;
            bVar2.f2273p = bVar.f2132k;
            bVar2.f2275q = bVar.f2134l;
            bVar2.f2277r = bVar.f2136m;
            bVar2.f2278s = bVar.f2138n;
            bVar2.f2279t = bVar.f2140o;
            bVar2.f2280u = bVar.f2148s;
            bVar2.f2281v = bVar.f2150t;
            bVar2.f2282w = bVar.f2152u;
            bVar2.f2283x = bVar.f2154v;
            bVar2.f2284y = bVar.G;
            bVar2.f2285z = bVar.H;
            bVar2.A = bVar.I;
            bVar2.B = bVar.f2142p;
            bVar2.C = bVar.f2144q;
            bVar2.D = bVar.f2146r;
            bVar2.E = bVar.X;
            bVar2.F = bVar.Y;
            bVar2.G = bVar.Z;
            bVar2.f2257h = bVar.f2116c;
            bVar2.f2253f = bVar.f2112a;
            bVar2.f2255g = bVar.f2114b;
            bVar2.f2249d = ((ViewGroup.MarginLayoutParams) bVar).width;
            bVar2.f2251e = ((ViewGroup.MarginLayoutParams) bVar).height;
            bVar2.H = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar2.I = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar2.J = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar2.K = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar2.N = bVar.D;
            bVar2.V = bVar.M;
            bVar2.W = bVar.L;
            bVar2.Y = bVar.O;
            bVar2.X = bVar.N;
            bVar2.f2270n0 = bVar.f2113a0;
            bVar2.f2272o0 = bVar.f2115b0;
            bVar2.Z = bVar.P;
            bVar2.f2244a0 = bVar.Q;
            bVar2.f2246b0 = bVar.T;
            bVar2.f2248c0 = bVar.U;
            bVar2.f2250d0 = bVar.R;
            bVar2.f2252e0 = bVar.S;
            bVar2.f2254f0 = bVar.V;
            bVar2.f2256g0 = bVar.W;
            bVar2.f2268m0 = bVar.f2117c0;
            bVar2.P = bVar.f2158x;
            bVar2.R = bVar.f2160z;
            bVar2.O = bVar.f2156w;
            bVar2.Q = bVar.f2159y;
            bVar2.T = bVar.A;
            bVar2.S = bVar.B;
            bVar2.U = bVar.C;
            bVar2.f2276q0 = bVar.f2119d0;
            bVar2.L = bVar.getMarginEnd();
            this.f2226e.M = bVar.getMarginStart();
        }

        public void b(ConstraintLayout.b bVar) {
            b bVar2 = this.f2226e;
            bVar.f2120e = bVar2.f2261j;
            bVar.f2122f = bVar2.f2263k;
            bVar.f2124g = bVar2.f2265l;
            bVar.f2126h = bVar2.f2267m;
            bVar.f2128i = bVar2.f2269n;
            bVar.f2130j = bVar2.f2271o;
            bVar.f2132k = bVar2.f2273p;
            bVar.f2134l = bVar2.f2275q;
            bVar.f2136m = bVar2.f2277r;
            bVar.f2138n = bVar2.f2278s;
            bVar.f2140o = bVar2.f2279t;
            bVar.f2148s = bVar2.f2280u;
            bVar.f2150t = bVar2.f2281v;
            bVar.f2152u = bVar2.f2282w;
            bVar.f2154v = bVar2.f2283x;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.H;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.I;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.J;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.K;
            bVar.A = bVar2.T;
            bVar.B = bVar2.S;
            bVar.f2158x = bVar2.P;
            bVar.f2160z = bVar2.R;
            bVar.G = bVar2.f2284y;
            bVar.H = bVar2.f2285z;
            bVar.f2142p = bVar2.B;
            bVar.f2144q = bVar2.C;
            bVar.f2146r = bVar2.D;
            bVar.I = bVar2.A;
            bVar.X = bVar2.E;
            bVar.Y = bVar2.F;
            bVar.M = bVar2.V;
            bVar.L = bVar2.W;
            bVar.O = bVar2.Y;
            bVar.N = bVar2.X;
            bVar.f2113a0 = bVar2.f2270n0;
            bVar.f2115b0 = bVar2.f2272o0;
            bVar.P = bVar2.Z;
            bVar.Q = bVar2.f2244a0;
            bVar.T = bVar2.f2246b0;
            bVar.U = bVar2.f2248c0;
            bVar.R = bVar2.f2250d0;
            bVar.S = bVar2.f2252e0;
            bVar.V = bVar2.f2254f0;
            bVar.W = bVar2.f2256g0;
            bVar.Z = bVar2.G;
            bVar.f2116c = bVar2.f2257h;
            bVar.f2112a = bVar2.f2253f;
            bVar.f2114b = bVar2.f2255g;
            ((ViewGroup.MarginLayoutParams) bVar).width = bVar2.f2249d;
            ((ViewGroup.MarginLayoutParams) bVar).height = bVar2.f2251e;
            String str = bVar2.f2268m0;
            if (str != null) {
                bVar.f2117c0 = str;
            }
            bVar.f2119d0 = bVar2.f2276q0;
            bVar.setMarginStart(bVar2.M);
            bVar.setMarginEnd(this.f2226e.L);
            bVar.a();
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f2226e.a(this.f2226e);
            aVar.f2225d.a(this.f2225d);
            aVar.f2224c.a(this.f2224c);
            aVar.f2227f.a(this.f2227f);
            aVar.f2222a = this.f2222a;
            aVar.f2229h = this.f2229h;
            return aVar;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: r0, reason: collision with root package name */
        private static SparseIntArray f2242r0;

        /* renamed from: d, reason: collision with root package name */
        public int f2249d;

        /* renamed from: e, reason: collision with root package name */
        public int f2251e;

        /* renamed from: k0, reason: collision with root package name */
        public int[] f2264k0;

        /* renamed from: l0, reason: collision with root package name */
        public String f2266l0;

        /* renamed from: m0, reason: collision with root package name */
        public String f2268m0;

        /* renamed from: a, reason: collision with root package name */
        public boolean f2243a = false;

        /* renamed from: b, reason: collision with root package name */
        public boolean f2245b = false;

        /* renamed from: c, reason: collision with root package name */
        public boolean f2247c = false;

        /* renamed from: f, reason: collision with root package name */
        public int f2253f = -1;

        /* renamed from: g, reason: collision with root package name */
        public int f2255g = -1;

        /* renamed from: h, reason: collision with root package name */
        public float f2257h = -1.0f;

        /* renamed from: i, reason: collision with root package name */
        public boolean f2259i = true;

        /* renamed from: j, reason: collision with root package name */
        public int f2261j = -1;

        /* renamed from: k, reason: collision with root package name */
        public int f2263k = -1;

        /* renamed from: l, reason: collision with root package name */
        public int f2265l = -1;

        /* renamed from: m, reason: collision with root package name */
        public int f2267m = -1;

        /* renamed from: n, reason: collision with root package name */
        public int f2269n = -1;

        /* renamed from: o, reason: collision with root package name */
        public int f2271o = -1;

        /* renamed from: p, reason: collision with root package name */
        public int f2273p = -1;

        /* renamed from: q, reason: collision with root package name */
        public int f2275q = -1;

        /* renamed from: r, reason: collision with root package name */
        public int f2277r = -1;

        /* renamed from: s, reason: collision with root package name */
        public int f2278s = -1;

        /* renamed from: t, reason: collision with root package name */
        public int f2279t = -1;

        /* renamed from: u, reason: collision with root package name */
        public int f2280u = -1;

        /* renamed from: v, reason: collision with root package name */
        public int f2281v = -1;

        /* renamed from: w, reason: collision with root package name */
        public int f2282w = -1;

        /* renamed from: x, reason: collision with root package name */
        public int f2283x = -1;

        /* renamed from: y, reason: collision with root package name */
        public float f2284y = 0.5f;

        /* renamed from: z, reason: collision with root package name */
        public float f2285z = 0.5f;
        public String A = null;
        public int B = -1;
        public int C = 0;
        public float D = 0.0f;
        public int E = -1;
        public int F = -1;
        public int G = -1;
        public int H = 0;
        public int I = 0;
        public int J = 0;
        public int K = 0;
        public int L = 0;
        public int M = 0;
        public int N = 0;
        public int O = Integer.MIN_VALUE;
        public int P = Integer.MIN_VALUE;
        public int Q = Integer.MIN_VALUE;
        public int R = Integer.MIN_VALUE;
        public int S = Integer.MIN_VALUE;
        public int T = Integer.MIN_VALUE;
        public int U = Integer.MIN_VALUE;
        public float V = -1.0f;
        public float W = -1.0f;
        public int X = 0;
        public int Y = 0;
        public int Z = 0;

        /* renamed from: a0, reason: collision with root package name */
        public int f2244a0 = 0;

        /* renamed from: b0, reason: collision with root package name */
        public int f2246b0 = 0;

        /* renamed from: c0, reason: collision with root package name */
        public int f2248c0 = 0;

        /* renamed from: d0, reason: collision with root package name */
        public int f2250d0 = 0;

        /* renamed from: e0, reason: collision with root package name */
        public int f2252e0 = 0;

        /* renamed from: f0, reason: collision with root package name */
        public float f2254f0 = 1.0f;

        /* renamed from: g0, reason: collision with root package name */
        public float f2256g0 = 1.0f;

        /* renamed from: h0, reason: collision with root package name */
        public int f2258h0 = -1;

        /* renamed from: i0, reason: collision with root package name */
        public int f2260i0 = 0;

        /* renamed from: j0, reason: collision with root package name */
        public int f2262j0 = -1;

        /* renamed from: n0, reason: collision with root package name */
        public boolean f2270n0 = false;

        /* renamed from: o0, reason: collision with root package name */
        public boolean f2272o0 = false;

        /* renamed from: p0, reason: collision with root package name */
        public boolean f2274p0 = true;

        /* renamed from: q0, reason: collision with root package name */
        public int f2276q0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2242r0 = sparseIntArray;
            sparseIntArray.append(h.X5, 24);
            f2242r0.append(h.Y5, 25);
            f2242r0.append(h.f2329a6, 28);
            f2242r0.append(h.f2337b6, 29);
            f2242r0.append(h.g6, 35);
            f2242r0.append(h.f6, 34);
            f2242r0.append(h.H5, 4);
            f2242r0.append(h.G5, 3);
            f2242r0.append(h.E5, 1);
            f2242r0.append(h.m6, 6);
            f2242r0.append(h.n6, 7);
            f2242r0.append(h.O5, 17);
            f2242r0.append(h.P5, 18);
            f2242r0.append(h.Q5, 19);
            f2242r0.append(h.A5, 90);
            f2242r0.append(h.f2415m5, 26);
            f2242r0.append(h.f2345c6, 31);
            f2242r0.append(h.d6, 32);
            f2242r0.append(h.N5, 10);
            f2242r0.append(h.M5, 9);
            f2242r0.append(h.q6, 13);
            f2242r0.append(h.t6, 16);
            f2242r0.append(h.r6, 14);
            f2242r0.append(h.o6, 11);
            f2242r0.append(h.s6, 15);
            f2242r0.append(h.p6, 12);
            f2242r0.append(h.j6, 38);
            f2242r0.append(h.V5, 37);
            f2242r0.append(h.U5, 39);
            f2242r0.append(h.i6, 40);
            f2242r0.append(h.T5, 20);
            f2242r0.append(h.h6, 36);
            f2242r0.append(h.L5, 5);
            f2242r0.append(h.W5, 91);
            f2242r0.append(h.e6, 91);
            f2242r0.append(h.Z5, 91);
            f2242r0.append(h.F5, 91);
            f2242r0.append(h.D5, 91);
            f2242r0.append(h.f2436p5, 23);
            f2242r0.append(h.f2450r5, 27);
            f2242r0.append(h.f2464t5, 30);
            f2242r0.append(h.f2471u5, 8);
            f2242r0.append(h.f2443q5, 33);
            f2242r0.append(h.f2457s5, 2);
            f2242r0.append(h.f2422n5, 22);
            f2242r0.append(h.f2429o5, 21);
            f2242r0.append(h.k6, 41);
            f2242r0.append(h.R5, 42);
            f2242r0.append(h.C5, 41);
            f2242r0.append(h.B5, 42);
            f2242r0.append(h.u6, 76);
            f2242r0.append(h.I5, 61);
            f2242r0.append(h.K5, 62);
            f2242r0.append(h.J5, 63);
            f2242r0.append(h.l6, 69);
            f2242r0.append(h.S5, 70);
            f2242r0.append(h.f2499y5, 71);
            f2242r0.append(h.f2485w5, 72);
            f2242r0.append(h.f2492x5, 73);
            f2242r0.append(h.f2506z5, 74);
            f2242r0.append(h.f2478v5, 75);
        }

        public void a(b bVar) {
            this.f2243a = bVar.f2243a;
            this.f2249d = bVar.f2249d;
            this.f2245b = bVar.f2245b;
            this.f2251e = bVar.f2251e;
            this.f2253f = bVar.f2253f;
            this.f2255g = bVar.f2255g;
            this.f2257h = bVar.f2257h;
            this.f2259i = bVar.f2259i;
            this.f2261j = bVar.f2261j;
            this.f2263k = bVar.f2263k;
            this.f2265l = bVar.f2265l;
            this.f2267m = bVar.f2267m;
            this.f2269n = bVar.f2269n;
            this.f2271o = bVar.f2271o;
            this.f2273p = bVar.f2273p;
            this.f2275q = bVar.f2275q;
            this.f2277r = bVar.f2277r;
            this.f2278s = bVar.f2278s;
            this.f2279t = bVar.f2279t;
            this.f2280u = bVar.f2280u;
            this.f2281v = bVar.f2281v;
            this.f2282w = bVar.f2282w;
            this.f2283x = bVar.f2283x;
            this.f2284y = bVar.f2284y;
            this.f2285z = bVar.f2285z;
            this.A = bVar.A;
            this.B = bVar.B;
            this.C = bVar.C;
            this.D = bVar.D;
            this.E = bVar.E;
            this.F = bVar.F;
            this.G = bVar.G;
            this.H = bVar.H;
            this.I = bVar.I;
            this.J = bVar.J;
            this.K = bVar.K;
            this.L = bVar.L;
            this.M = bVar.M;
            this.N = bVar.N;
            this.O = bVar.O;
            this.P = bVar.P;
            this.Q = bVar.Q;
            this.R = bVar.R;
            this.S = bVar.S;
            this.T = bVar.T;
            this.U = bVar.U;
            this.V = bVar.V;
            this.W = bVar.W;
            this.X = bVar.X;
            this.Y = bVar.Y;
            this.Z = bVar.Z;
            this.f2244a0 = bVar.f2244a0;
            this.f2246b0 = bVar.f2246b0;
            this.f2248c0 = bVar.f2248c0;
            this.f2250d0 = bVar.f2250d0;
            this.f2252e0 = bVar.f2252e0;
            this.f2254f0 = bVar.f2254f0;
            this.f2256g0 = bVar.f2256g0;
            this.f2258h0 = bVar.f2258h0;
            this.f2260i0 = bVar.f2260i0;
            this.f2262j0 = bVar.f2262j0;
            this.f2268m0 = bVar.f2268m0;
            int[] iArr = bVar.f2264k0;
            if (iArr != null && bVar.f2266l0 == null) {
                this.f2264k0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.f2264k0 = null;
            }
            this.f2266l0 = bVar.f2266l0;
            this.f2270n0 = bVar.f2270n0;
            this.f2272o0 = bVar.f2272o0;
            this.f2274p0 = bVar.f2274p0;
            this.f2276q0 = bVar.f2276q0;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.f2408l5);
            this.f2245b = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                int i7 = f2242r0.get(index);
                switch (i7) {
                    case 1:
                        this.f2277r = d.m(obtainStyledAttributes, index, this.f2277r);
                        break;
                    case 2:
                        this.K = obtainStyledAttributes.getDimensionPixelSize(index, this.K);
                        break;
                    case 3:
                        this.f2275q = d.m(obtainStyledAttributes, index, this.f2275q);
                        break;
                    case 4:
                        this.f2273p = d.m(obtainStyledAttributes, index, this.f2273p);
                        break;
                    case 5:
                        this.A = obtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.E = obtainStyledAttributes.getDimensionPixelOffset(index, this.E);
                        break;
                    case 7:
                        this.F = obtainStyledAttributes.getDimensionPixelOffset(index, this.F);
                        break;
                    case 8:
                        this.L = obtainStyledAttributes.getDimensionPixelSize(index, this.L);
                        break;
                    case 9:
                        this.f2283x = d.m(obtainStyledAttributes, index, this.f2283x);
                        break;
                    case 10:
                        this.f2282w = d.m(obtainStyledAttributes, index, this.f2282w);
                        break;
                    case 11:
                        this.R = obtainStyledAttributes.getDimensionPixelSize(index, this.R);
                        break;
                    case 12:
                        this.S = obtainStyledAttributes.getDimensionPixelSize(index, this.S);
                        break;
                    case 13:
                        this.O = obtainStyledAttributes.getDimensionPixelSize(index, this.O);
                        break;
                    case 14:
                        this.Q = obtainStyledAttributes.getDimensionPixelSize(index, this.Q);
                        break;
                    case 15:
                        this.T = obtainStyledAttributes.getDimensionPixelSize(index, this.T);
                        break;
                    case 16:
                        this.P = obtainStyledAttributes.getDimensionPixelSize(index, this.P);
                        break;
                    case 17:
                        this.f2253f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2253f);
                        break;
                    case 18:
                        this.f2255g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2255g);
                        break;
                    case 19:
                        this.f2257h = obtainStyledAttributes.getFloat(index, this.f2257h);
                        break;
                    case 20:
                        this.f2284y = obtainStyledAttributes.getFloat(index, this.f2284y);
                        break;
                    case 21:
                        this.f2251e = obtainStyledAttributes.getLayoutDimension(index, this.f2251e);
                        break;
                    case 22:
                        this.f2249d = obtainStyledAttributes.getLayoutDimension(index, this.f2249d);
                        break;
                    case 23:
                        this.H = obtainStyledAttributes.getDimensionPixelSize(index, this.H);
                        break;
                    case 24:
                        this.f2261j = d.m(obtainStyledAttributes, index, this.f2261j);
                        break;
                    case 25:
                        this.f2263k = d.m(obtainStyledAttributes, index, this.f2263k);
                        break;
                    case 26:
                        this.G = obtainStyledAttributes.getInt(index, this.G);
                        break;
                    case 27:
                        this.I = obtainStyledAttributes.getDimensionPixelSize(index, this.I);
                        break;
                    case 28:
                        this.f2265l = d.m(obtainStyledAttributes, index, this.f2265l);
                        break;
                    case 29:
                        this.f2267m = d.m(obtainStyledAttributes, index, this.f2267m);
                        break;
                    case 30:
                        this.M = obtainStyledAttributes.getDimensionPixelSize(index, this.M);
                        break;
                    case 31:
                        this.f2280u = d.m(obtainStyledAttributes, index, this.f2280u);
                        break;
                    case 32:
                        this.f2281v = d.m(obtainStyledAttributes, index, this.f2281v);
                        break;
                    case 33:
                        this.J = obtainStyledAttributes.getDimensionPixelSize(index, this.J);
                        break;
                    case 34:
                        this.f2271o = d.m(obtainStyledAttributes, index, this.f2271o);
                        break;
                    case 35:
                        this.f2269n = d.m(obtainStyledAttributes, index, this.f2269n);
                        break;
                    case 36:
                        this.f2285z = obtainStyledAttributes.getFloat(index, this.f2285z);
                        break;
                    case 37:
                        this.W = obtainStyledAttributes.getFloat(index, this.W);
                        break;
                    case 38:
                        this.V = obtainStyledAttributes.getFloat(index, this.V);
                        break;
                    case 39:
                        this.X = obtainStyledAttributes.getInt(index, this.X);
                        break;
                    case 40:
                        this.Y = obtainStyledAttributes.getInt(index, this.Y);
                        break;
                    case 41:
                        d.n(this, obtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        d.n(this, obtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i7) {
                            case 61:
                                this.B = d.m(obtainStyledAttributes, index, this.B);
                                break;
                            case 62:
                                this.C = obtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            case 63:
                                this.D = obtainStyledAttributes.getFloat(index, this.D);
                                break;
                            default:
                                switch (i7) {
                                    case 69:
                                        this.f2254f0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.f2256g0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                        break;
                                    case 72:
                                        this.f2258h0 = obtainStyledAttributes.getInt(index, this.f2258h0);
                                        break;
                                    case 73:
                                        this.f2260i0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f2260i0);
                                        break;
                                    case 74:
                                        this.f2266l0 = obtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.f2274p0 = obtainStyledAttributes.getBoolean(index, this.f2274p0);
                                        break;
                                    case 76:
                                        this.f2276q0 = obtainStyledAttributes.getInt(index, this.f2276q0);
                                        break;
                                    case 77:
                                        this.f2278s = d.m(obtainStyledAttributes, index, this.f2278s);
                                        break;
                                    case 78:
                                        this.f2279t = d.m(obtainStyledAttributes, index, this.f2279t);
                                        break;
                                    case 79:
                                        this.U = obtainStyledAttributes.getDimensionPixelSize(index, this.U);
                                        break;
                                    case 80:
                                        this.N = obtainStyledAttributes.getDimensionPixelSize(index, this.N);
                                        break;
                                    case 81:
                                        this.Z = obtainStyledAttributes.getInt(index, this.Z);
                                        break;
                                    case 82:
                                        this.f2244a0 = obtainStyledAttributes.getInt(index, this.f2244a0);
                                        break;
                                    case 83:
                                        this.f2248c0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f2248c0);
                                        break;
                                    case 84:
                                        this.f2246b0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f2246b0);
                                        break;
                                    case 85:
                                        this.f2252e0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f2252e0);
                                        break;
                                    case 86:
                                        this.f2250d0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f2250d0);
                                        break;
                                    case 87:
                                        this.f2270n0 = obtainStyledAttributes.getBoolean(index, this.f2270n0);
                                        break;
                                    case 88:
                                        this.f2272o0 = obtainStyledAttributes.getBoolean(index, this.f2272o0);
                                        break;
                                    case 89:
                                        this.f2268m0 = obtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.f2259i = obtainStyledAttributes.getBoolean(index, this.f2259i);
                                        break;
                                    case 91:
                                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f2242r0.get(index));
                                        break;
                                    default:
                                        Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f2242r0.get(index));
                                        break;
                                }
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: o, reason: collision with root package name */
        private static SparseIntArray f2286o;

        /* renamed from: a, reason: collision with root package name */
        public boolean f2287a = false;

        /* renamed from: b, reason: collision with root package name */
        public int f2288b = -1;

        /* renamed from: c, reason: collision with root package name */
        public int f2289c = 0;

        /* renamed from: d, reason: collision with root package name */
        public String f2290d = null;

        /* renamed from: e, reason: collision with root package name */
        public int f2291e = -1;

        /* renamed from: f, reason: collision with root package name */
        public int f2292f = 0;

        /* renamed from: g, reason: collision with root package name */
        public float f2293g = Float.NaN;

        /* renamed from: h, reason: collision with root package name */
        public int f2294h = -1;

        /* renamed from: i, reason: collision with root package name */
        public float f2295i = Float.NaN;

        /* renamed from: j, reason: collision with root package name */
        public float f2296j = Float.NaN;

        /* renamed from: k, reason: collision with root package name */
        public int f2297k = -1;

        /* renamed from: l, reason: collision with root package name */
        public String f2298l = null;

        /* renamed from: m, reason: collision with root package name */
        public int f2299m = -3;

        /* renamed from: n, reason: collision with root package name */
        public int f2300n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2286o = sparseIntArray;
            sparseIntArray.append(h.G6, 1);
            f2286o.append(h.I6, 2);
            f2286o.append(h.M6, 3);
            f2286o.append(h.F6, 4);
            f2286o.append(h.E6, 5);
            f2286o.append(h.D6, 6);
            f2286o.append(h.H6, 7);
            f2286o.append(h.L6, 8);
            f2286o.append(h.K6, 9);
            f2286o.append(h.J6, 10);
        }

        public void a(c cVar) {
            this.f2287a = cVar.f2287a;
            this.f2288b = cVar.f2288b;
            this.f2290d = cVar.f2290d;
            this.f2291e = cVar.f2291e;
            this.f2292f = cVar.f2292f;
            this.f2295i = cVar.f2295i;
            this.f2293g = cVar.f2293g;
            this.f2294h = cVar.f2294h;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.C6);
            this.f2287a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                switch (f2286o.get(index)) {
                    case 1:
                        this.f2295i = obtainStyledAttributes.getFloat(index, this.f2295i);
                        break;
                    case 2:
                        this.f2291e = obtainStyledAttributes.getInt(index, this.f2291e);
                        break;
                    case 3:
                        if (obtainStyledAttributes.peekValue(index).type == 3) {
                            this.f2290d = obtainStyledAttributes.getString(index);
                            break;
                        } else {
                            this.f2290d = l.a.f13507c[obtainStyledAttributes.getInteger(index, 0)];
                            break;
                        }
                    case 4:
                        this.f2292f = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f2288b = d.m(obtainStyledAttributes, index, this.f2288b);
                        break;
                    case 6:
                        this.f2289c = obtainStyledAttributes.getInteger(index, this.f2289c);
                        break;
                    case 7:
                        this.f2293g = obtainStyledAttributes.getFloat(index, this.f2293g);
                        break;
                    case 8:
                        this.f2297k = obtainStyledAttributes.getInteger(index, this.f2297k);
                        break;
                    case 9:
                        this.f2296j = obtainStyledAttributes.getFloat(index, this.f2296j);
                        break;
                    case 10:
                        int i7 = obtainStyledAttributes.peekValue(index).type;
                        if (i7 == 1) {
                            int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                            this.f2300n = resourceId;
                            if (resourceId != -1) {
                                this.f2299m = -2;
                                break;
                            } else {
                                break;
                            }
                        } else if (i7 == 3) {
                            String string = obtainStyledAttributes.getString(index);
                            this.f2298l = string;
                            if (string.indexOf("/") > 0) {
                                this.f2300n = obtainStyledAttributes.getResourceId(index, -1);
                                this.f2299m = -2;
                                break;
                            } else {
                                this.f2299m = -1;
                                break;
                            }
                        } else {
                            this.f2299m = obtainStyledAttributes.getInteger(index, this.f2300n);
                            break;
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.constraintlayout.widget.d$d, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0019d {

        /* renamed from: a, reason: collision with root package name */
        public boolean f2301a = false;

        /* renamed from: b, reason: collision with root package name */
        public int f2302b = 0;

        /* renamed from: c, reason: collision with root package name */
        public int f2303c = 0;

        /* renamed from: d, reason: collision with root package name */
        public float f2304d = 1.0f;

        /* renamed from: e, reason: collision with root package name */
        public float f2305e = Float.NaN;

        public void a(C0019d c0019d) {
            this.f2301a = c0019d.f2301a;
            this.f2302b = c0019d.f2302b;
            this.f2304d = c0019d.f2304d;
            this.f2305e = c0019d.f2305e;
            this.f2303c = c0019d.f2303c;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.X6);
            this.f2301a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == h.Z6) {
                    this.f2304d = obtainStyledAttributes.getFloat(index, this.f2304d);
                } else if (index == h.Y6) {
                    this.f2302b = obtainStyledAttributes.getInt(index, this.f2302b);
                    this.f2302b = d.f2214f[this.f2302b];
                } else if (index == h.b7) {
                    this.f2303c = obtainStyledAttributes.getInt(index, this.f2303c);
                } else if (index == h.a7) {
                    this.f2305e = obtainStyledAttributes.getFloat(index, this.f2305e);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: o, reason: collision with root package name */
        private static SparseIntArray f2306o;

        /* renamed from: a, reason: collision with root package name */
        public boolean f2307a = false;

        /* renamed from: b, reason: collision with root package name */
        public float f2308b = 0.0f;

        /* renamed from: c, reason: collision with root package name */
        public float f2309c = 0.0f;

        /* renamed from: d, reason: collision with root package name */
        public float f2310d = 0.0f;

        /* renamed from: e, reason: collision with root package name */
        public float f2311e = 1.0f;

        /* renamed from: f, reason: collision with root package name */
        public float f2312f = 1.0f;

        /* renamed from: g, reason: collision with root package name */
        public float f2313g = Float.NaN;

        /* renamed from: h, reason: collision with root package name */
        public float f2314h = Float.NaN;

        /* renamed from: i, reason: collision with root package name */
        public int f2315i = -1;

        /* renamed from: j, reason: collision with root package name */
        public float f2316j = 0.0f;

        /* renamed from: k, reason: collision with root package name */
        public float f2317k = 0.0f;

        /* renamed from: l, reason: collision with root package name */
        public float f2318l = 0.0f;

        /* renamed from: m, reason: collision with root package name */
        public boolean f2319m = false;

        /* renamed from: n, reason: collision with root package name */
        public float f2320n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2306o = sparseIntArray;
            sparseIntArray.append(h.w7, 1);
            f2306o.append(h.x7, 2);
            f2306o.append(h.y7, 3);
            f2306o.append(h.u7, 4);
            f2306o.append(h.v7, 5);
            f2306o.append(h.q7, 6);
            f2306o.append(h.r7, 7);
            f2306o.append(h.s7, 8);
            f2306o.append(h.t7, 9);
            f2306o.append(h.z7, 10);
            f2306o.append(h.A7, 11);
            f2306o.append(h.B7, 12);
        }

        public void a(e eVar) {
            this.f2307a = eVar.f2307a;
            this.f2308b = eVar.f2308b;
            this.f2309c = eVar.f2309c;
            this.f2310d = eVar.f2310d;
            this.f2311e = eVar.f2311e;
            this.f2312f = eVar.f2312f;
            this.f2313g = eVar.f2313g;
            this.f2314h = eVar.f2314h;
            this.f2315i = eVar.f2315i;
            this.f2316j = eVar.f2316j;
            this.f2317k = eVar.f2317k;
            this.f2318l = eVar.f2318l;
            this.f2319m = eVar.f2319m;
            this.f2320n = eVar.f2320n;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.p7);
            this.f2307a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                switch (f2306o.get(index)) {
                    case 1:
                        this.f2308b = obtainStyledAttributes.getFloat(index, this.f2308b);
                        break;
                    case 2:
                        this.f2309c = obtainStyledAttributes.getFloat(index, this.f2309c);
                        break;
                    case 3:
                        this.f2310d = obtainStyledAttributes.getFloat(index, this.f2310d);
                        break;
                    case 4:
                        this.f2311e = obtainStyledAttributes.getFloat(index, this.f2311e);
                        break;
                    case 5:
                        this.f2312f = obtainStyledAttributes.getFloat(index, this.f2312f);
                        break;
                    case 6:
                        this.f2313g = obtainStyledAttributes.getDimension(index, this.f2313g);
                        break;
                    case 7:
                        this.f2314h = obtainStyledAttributes.getDimension(index, this.f2314h);
                        break;
                    case 8:
                        this.f2316j = obtainStyledAttributes.getDimension(index, this.f2316j);
                        break;
                    case 9:
                        this.f2317k = obtainStyledAttributes.getDimension(index, this.f2317k);
                        break;
                    case 10:
                        this.f2318l = obtainStyledAttributes.getDimension(index, this.f2318l);
                        break;
                    case 11:
                        this.f2319m = true;
                        this.f2320n = obtainStyledAttributes.getDimension(index, this.f2320n);
                        break;
                    case 12:
                        this.f2315i = d.m(obtainStyledAttributes, index, this.f2315i);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    static {
        f2215g.append(h.A0, 25);
        f2215g.append(h.B0, 26);
        f2215g.append(h.D0, 29);
        f2215g.append(h.E0, 30);
        f2215g.append(h.K0, 36);
        f2215g.append(h.J0, 35);
        f2215g.append(h.f2375h0, 4);
        f2215g.append(h.f2368g0, 3);
        f2215g.append(h.f2339c0, 1);
        f2215g.append(h.f2354e0, 91);
        f2215g.append(h.f2347d0, 92);
        f2215g.append(h.T0, 6);
        f2215g.append(h.U0, 7);
        f2215g.append(h.f2424o0, 17);
        f2215g.append(h.f2431p0, 18);
        f2215g.append(h.f2438q0, 19);
        f2215g.append(h.Y, 99);
        f2215g.append(h.f2465u, 27);
        f2215g.append(h.F0, 32);
        f2215g.append(h.G0, 33);
        f2215g.append(h.f2417n0, 10);
        f2215g.append(h.f2410m0, 9);
        f2215g.append(h.X0, 13);
        f2215g.append(h.f2324a1, 16);
        f2215g.append(h.Y0, 14);
        f2215g.append(h.V0, 11);
        f2215g.append(h.Z0, 15);
        f2215g.append(h.W0, 12);
        f2215g.append(h.N0, 40);
        f2215g.append(h.f2494y0, 39);
        f2215g.append(h.f2487x0, 41);
        f2215g.append(h.M0, 42);
        f2215g.append(h.f2480w0, 20);
        f2215g.append(h.L0, 37);
        f2215g.append(h.f2403l0, 5);
        f2215g.append(h.f2501z0, 87);
        f2215g.append(h.I0, 87);
        f2215g.append(h.C0, 87);
        f2215g.append(h.f2361f0, 87);
        f2215g.append(h.f2331b0, 87);
        f2215g.append(h.f2500z, 24);
        f2215g.append(h.B, 28);
        f2215g.append(h.N, 31);
        f2215g.append(h.O, 8);
        f2215g.append(h.A, 34);
        f2215g.append(h.C, 2);
        f2215g.append(h.f2486x, 23);
        f2215g.append(h.f2493y, 21);
        f2215g.append(h.O0, 95);
        f2215g.append(h.f2445r0, 96);
        f2215g.append(h.f2479w, 22);
        f2215g.append(h.D, 43);
        f2215g.append(h.Q, 44);
        f2215g.append(h.L, 45);
        f2215g.append(h.M, 46);
        f2215g.append(h.K, 60);
        f2215g.append(h.I, 47);
        f2215g.append(h.J, 48);
        f2215g.append(h.E, 49);
        f2215g.append(h.F, 50);
        f2215g.append(h.G, 51);
        f2215g.append(h.H, 52);
        f2215g.append(h.P, 53);
        f2215g.append(h.P0, 54);
        f2215g.append(h.f2452s0, 55);
        f2215g.append(h.Q0, 56);
        f2215g.append(h.f2459t0, 57);
        f2215g.append(h.R0, 58);
        f2215g.append(h.f2466u0, 59);
        f2215g.append(h.f2382i0, 61);
        f2215g.append(h.f2396k0, 62);
        f2215g.append(h.f2389j0, 63);
        f2215g.append(h.R, 64);
        f2215g.append(h.f2397k1, 65);
        f2215g.append(h.X, 66);
        f2215g.append(h.f2404l1, 67);
        f2215g.append(h.f2348d1, 79);
        f2215g.append(h.f2472v, 38);
        f2215g.append(h.f2340c1, 68);
        f2215g.append(h.S0, 69);
        f2215g.append(h.f2473v0, 70);
        f2215g.append(h.f2332b1, 97);
        f2215g.append(h.V, 71);
        f2215g.append(h.T, 72);
        f2215g.append(h.U, 73);
        f2215g.append(h.W, 74);
        f2215g.append(h.S, 75);
        f2215g.append(h.f2355e1, 76);
        f2215g.append(h.H0, 77);
        f2215g.append(h.f2411m1, 78);
        f2215g.append(h.f2323a0, 80);
        f2215g.append(h.Z, 81);
        f2215g.append(h.f2362f1, 82);
        f2215g.append(h.f2390j1, 83);
        f2215g.append(h.f2383i1, 84);
        f2215g.append(h.f2376h1, 85);
        f2215g.append(h.f2369g1, 86);
        SparseIntArray sparseIntArray = f2216h;
        int i6 = h.f2442q4;
        sparseIntArray.append(i6, 6);
        f2216h.append(i6, 7);
        f2216h.append(h.f2406l3, 27);
        f2216h.append(h.f2463t4, 13);
        f2216h.append(h.f2484w4, 16);
        f2216h.append(h.f2470u4, 14);
        f2216h.append(h.f2449r4, 11);
        f2216h.append(h.f2477v4, 15);
        f2216h.append(h.f2456s4, 12);
        f2216h.append(h.f2400k4, 40);
        f2216h.append(h.f2351d4, 39);
        f2216h.append(h.f2343c4, 41);
        f2216h.append(h.f2393j4, 42);
        f2216h.append(h.f2335b4, 20);
        f2216h.append(h.f2386i4, 37);
        f2216h.append(h.V3, 5);
        f2216h.append(h.f2358e4, 87);
        f2216h.append(h.f2379h4, 87);
        f2216h.append(h.f2365f4, 87);
        f2216h.append(h.S3, 87);
        f2216h.append(h.R3, 87);
        f2216h.append(h.f2441q3, 24);
        f2216h.append(h.f2455s3, 28);
        f2216h.append(h.E3, 31);
        f2216h.append(h.F3, 8);
        f2216h.append(h.f2448r3, 34);
        f2216h.append(h.f2462t3, 2);
        f2216h.append(h.f2427o3, 23);
        f2216h.append(h.f2434p3, 21);
        f2216h.append(h.f2407l4, 95);
        f2216h.append(h.W3, 96);
        f2216h.append(h.f2420n3, 22);
        f2216h.append(h.f2469u3, 43);
        f2216h.append(h.H3, 44);
        f2216h.append(h.C3, 45);
        f2216h.append(h.D3, 46);
        f2216h.append(h.B3, 60);
        f2216h.append(h.f2504z3, 47);
        f2216h.append(h.A3, 48);
        f2216h.append(h.f2476v3, 49);
        f2216h.append(h.f2483w3, 50);
        f2216h.append(h.f2490x3, 51);
        f2216h.append(h.f2497y3, 52);
        f2216h.append(h.G3, 53);
        f2216h.append(h.f2414m4, 54);
        f2216h.append(h.X3, 55);
        f2216h.append(h.f2421n4, 56);
        f2216h.append(h.Y3, 57);
        f2216h.append(h.f2428o4, 58);
        f2216h.append(h.Z3, 59);
        f2216h.append(h.U3, 62);
        f2216h.append(h.T3, 63);
        f2216h.append(h.I3, 64);
        f2216h.append(h.H4, 65);
        f2216h.append(h.O3, 66);
        f2216h.append(h.I4, 67);
        f2216h.append(h.f2505z4, 79);
        f2216h.append(h.f2413m3, 38);
        f2216h.append(h.A4, 98);
        f2216h.append(h.f2498y4, 68);
        f2216h.append(h.f2435p4, 69);
        f2216h.append(h.f2327a4, 70);
        f2216h.append(h.M3, 71);
        f2216h.append(h.K3, 72);
        f2216h.append(h.L3, 73);
        f2216h.append(h.N3, 74);
        f2216h.append(h.J3, 75);
        f2216h.append(h.B4, 76);
        f2216h.append(h.f2372g4, 77);
        f2216h.append(h.J4, 78);
        f2216h.append(h.Q3, 80);
        f2216h.append(h.P3, 81);
        f2216h.append(h.C4, 82);
        f2216h.append(h.G4, 83);
        f2216h.append(h.F4, 84);
        f2216h.append(h.E4, 85);
        f2216h.append(h.D4, 86);
        f2216h.append(h.f2491x4, 97);
    }

    private int[] h(View view, String str) {
        int i6;
        Object g6;
        String[] split = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[split.length];
        int i7 = 0;
        int i8 = 0;
        while (i7 < split.length) {
            String trim = split[i7].trim();
            try {
                i6 = g.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i6 = 0;
            }
            if (i6 == 0) {
                i6 = context.getResources().getIdentifier(trim, OSOutcomeConstants.OUTCOME_ID, context.getPackageName());
            }
            if (i6 == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (g6 = ((ConstraintLayout) view.getParent()).g(0, trim)) != null && (g6 instanceof Integer)) {
                i6 = ((Integer) g6).intValue();
            }
            iArr[i8] = i6;
            i7++;
            i8++;
        }
        if (i8 != split.length) {
            return Arrays.copyOf(iArr, i8);
        }
        return iArr;
    }

    private a i(Context context, AttributeSet attributeSet, boolean z6) {
        int[] iArr;
        a aVar = new a();
        if (z6) {
            iArr = h.f2399k3;
        } else {
            iArr = h.f2458t;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        q(context, aVar, obtainStyledAttributes, z6);
        obtainStyledAttributes.recycle();
        return aVar;
    }

    private a j(int i6) {
        if (!this.f2221e.containsKey(Integer.valueOf(i6))) {
            this.f2221e.put(Integer.valueOf(i6), new a());
        }
        return (a) this.f2221e.get(Integer.valueOf(i6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int m(TypedArray typedArray, int i6, int i7) {
        int resourceId = typedArray.getResourceId(i6, i7);
        if (resourceId == -1) {
            return typedArray.getInt(i6, -1);
        }
        return resourceId;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void n(Object obj, TypedArray typedArray, int i6, int i7) {
        int dimensionPixelSize;
        boolean z6;
        if (obj != null) {
            int i8 = typedArray.peekValue(i6).type;
            if (i8 != 3) {
                int i9 = 0;
                if (i8 != 5) {
                    dimensionPixelSize = typedArray.getInt(i6, 0);
                    if (dimensionPixelSize != -4) {
                        if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                            z6 = false;
                        }
                    } else {
                        z6 = true;
                        i9 = -2;
                    }
                    if (!(obj instanceof ConstraintLayout.b)) {
                        ConstraintLayout.b bVar = (ConstraintLayout.b) obj;
                        if (i7 == 0) {
                            ((ViewGroup.MarginLayoutParams) bVar).width = i9;
                            bVar.f2113a0 = z6;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) bVar).height = i9;
                            bVar.f2115b0 = z6;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar2 = (b) obj;
                        if (i7 == 0) {
                            bVar2.f2249d = i9;
                            bVar2.f2270n0 = z6;
                            return;
                        } else {
                            bVar2.f2251e = i9;
                            bVar2.f2272o0 = z6;
                            return;
                        }
                    }
                    if (obj instanceof a.C0018a) {
                        a.C0018a c0018a = (a.C0018a) obj;
                        if (i7 == 0) {
                            c0018a.b(23, i9);
                            c0018a.d(80, z6);
                            return;
                        } else {
                            c0018a.b(21, i9);
                            c0018a.d(81, z6);
                            return;
                        }
                    }
                    return;
                }
                dimensionPixelSize = typedArray.getDimensionPixelSize(i6, 0);
                i9 = dimensionPixelSize;
                z6 = false;
                if (!(obj instanceof ConstraintLayout.b)) {
                }
            } else {
                o(obj, typedArray.getString(i6), i7);
            }
        }
    }

    static void o(Object obj, String str, int i6) {
        if (str != null) {
            int indexOf = str.indexOf(61);
            int length = str.length();
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                String substring2 = str.substring(indexOf + 1);
                if (substring2.length() > 0) {
                    String trim = substring.trim();
                    String trim2 = substring2.trim();
                    if ("ratio".equalsIgnoreCase(trim)) {
                        if (obj instanceof ConstraintLayout.b) {
                            ConstraintLayout.b bVar = (ConstraintLayout.b) obj;
                            if (i6 == 0) {
                                ((ViewGroup.MarginLayoutParams) bVar).width = 0;
                            } else {
                                ((ViewGroup.MarginLayoutParams) bVar).height = 0;
                            }
                            p(bVar, trim2);
                            return;
                        }
                        if (obj instanceof b) {
                            ((b) obj).A = trim2;
                            return;
                        } else {
                            if (obj instanceof a.C0018a) {
                                ((a.C0018a) obj).c(5, trim2);
                                return;
                            }
                            return;
                        }
                    }
                    try {
                        if ("weight".equalsIgnoreCase(trim)) {
                            float parseFloat = Float.parseFloat(trim2);
                            if (obj instanceof ConstraintLayout.b) {
                                ConstraintLayout.b bVar2 = (ConstraintLayout.b) obj;
                                if (i6 == 0) {
                                    ((ViewGroup.MarginLayoutParams) bVar2).width = 0;
                                    bVar2.L = parseFloat;
                                    return;
                                } else {
                                    ((ViewGroup.MarginLayoutParams) bVar2).height = 0;
                                    bVar2.M = parseFloat;
                                    return;
                                }
                            }
                            if (obj instanceof b) {
                                b bVar3 = (b) obj;
                                if (i6 == 0) {
                                    bVar3.f2249d = 0;
                                    bVar3.W = parseFloat;
                                    return;
                                } else {
                                    bVar3.f2251e = 0;
                                    bVar3.V = parseFloat;
                                    return;
                                }
                            }
                            if (obj instanceof a.C0018a) {
                                a.C0018a c0018a = (a.C0018a) obj;
                                if (i6 == 0) {
                                    c0018a.b(23, 0);
                                    c0018a.a(39, parseFloat);
                                    return;
                                } else {
                                    c0018a.b(21, 0);
                                    c0018a.a(40, parseFloat);
                                    return;
                                }
                            }
                            return;
                        }
                        if ("parent".equalsIgnoreCase(trim)) {
                            float max = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(trim2)));
                            if (obj instanceof ConstraintLayout.b) {
                                ConstraintLayout.b bVar4 = (ConstraintLayout.b) obj;
                                if (i6 == 0) {
                                    ((ViewGroup.MarginLayoutParams) bVar4).width = 0;
                                    bVar4.V = max;
                                    bVar4.P = 2;
                                    return;
                                } else {
                                    ((ViewGroup.MarginLayoutParams) bVar4).height = 0;
                                    bVar4.W = max;
                                    bVar4.Q = 2;
                                    return;
                                }
                            }
                            if (obj instanceof b) {
                                b bVar5 = (b) obj;
                                if (i6 == 0) {
                                    bVar5.f2249d = 0;
                                    bVar5.f2254f0 = max;
                                    bVar5.Z = 2;
                                    return;
                                } else {
                                    bVar5.f2251e = 0;
                                    bVar5.f2256g0 = max;
                                    bVar5.f2244a0 = 2;
                                    return;
                                }
                            }
                            if (obj instanceof a.C0018a) {
                                a.C0018a c0018a2 = (a.C0018a) obj;
                                if (i6 == 0) {
                                    c0018a2.b(23, 0);
                                    c0018a2.b(54, 2);
                                } else {
                                    c0018a2.b(21, 0);
                                    c0018a2.b(55, 2);
                                }
                            }
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void p(ConstraintLayout.b bVar, String str) {
        float f6 = Float.NaN;
        int i6 = -1;
        if (str != null) {
            int length = str.length();
            int indexOf = str.indexOf(44);
            int i7 = 0;
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                if (substring.equalsIgnoreCase("W")) {
                    i6 = 0;
                } else if (substring.equalsIgnoreCase("H")) {
                    i6 = 1;
                }
                i7 = indexOf + 1;
            }
            int indexOf2 = str.indexOf(58);
            try {
                if (indexOf2 >= 0 && indexOf2 < length - 1) {
                    String substring2 = str.substring(i7, indexOf2);
                    String substring3 = str.substring(indexOf2 + 1);
                    if (substring2.length() > 0 && substring3.length() > 0) {
                        float parseFloat = Float.parseFloat(substring2);
                        float parseFloat2 = Float.parseFloat(substring3);
                        if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                            f6 = i6 == 1 ? Math.abs(parseFloat2 / parseFloat) : Math.abs(parseFloat / parseFloat2);
                        }
                    }
                } else {
                    String substring4 = str.substring(i7);
                    if (substring4.length() > 0) {
                        f6 = Float.parseFloat(substring4);
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        bVar.I = str;
        bVar.J = f6;
        bVar.K = i6;
    }

    private void q(Context context, a aVar, TypedArray typedArray, boolean z6) {
        if (z6) {
            r(context, aVar, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArray.getIndex(i6);
            if (index != h.f2472v && h.N != index && h.O != index) {
                aVar.f2225d.f2287a = true;
                aVar.f2226e.f2245b = true;
                aVar.f2224c.f2301a = true;
                aVar.f2227f.f2307a = true;
            }
            switch (f2215g.get(index)) {
                case 1:
                    b bVar = aVar.f2226e;
                    bVar.f2277r = m(typedArray, index, bVar.f2277r);
                    break;
                case 2:
                    b bVar2 = aVar.f2226e;
                    bVar2.K = typedArray.getDimensionPixelSize(index, bVar2.K);
                    break;
                case 3:
                    b bVar3 = aVar.f2226e;
                    bVar3.f2275q = m(typedArray, index, bVar3.f2275q);
                    break;
                case 4:
                    b bVar4 = aVar.f2226e;
                    bVar4.f2273p = m(typedArray, index, bVar4.f2273p);
                    break;
                case 5:
                    aVar.f2226e.A = typedArray.getString(index);
                    break;
                case 6:
                    b bVar5 = aVar.f2226e;
                    bVar5.E = typedArray.getDimensionPixelOffset(index, bVar5.E);
                    break;
                case 7:
                    b bVar6 = aVar.f2226e;
                    bVar6.F = typedArray.getDimensionPixelOffset(index, bVar6.F);
                    break;
                case 8:
                    b bVar7 = aVar.f2226e;
                    bVar7.L = typedArray.getDimensionPixelSize(index, bVar7.L);
                    break;
                case 9:
                    b bVar8 = aVar.f2226e;
                    bVar8.f2283x = m(typedArray, index, bVar8.f2283x);
                    break;
                case 10:
                    b bVar9 = aVar.f2226e;
                    bVar9.f2282w = m(typedArray, index, bVar9.f2282w);
                    break;
                case 11:
                    b bVar10 = aVar.f2226e;
                    bVar10.R = typedArray.getDimensionPixelSize(index, bVar10.R);
                    break;
                case 12:
                    b bVar11 = aVar.f2226e;
                    bVar11.S = typedArray.getDimensionPixelSize(index, bVar11.S);
                    break;
                case 13:
                    b bVar12 = aVar.f2226e;
                    bVar12.O = typedArray.getDimensionPixelSize(index, bVar12.O);
                    break;
                case 14:
                    b bVar13 = aVar.f2226e;
                    bVar13.Q = typedArray.getDimensionPixelSize(index, bVar13.Q);
                    break;
                case 15:
                    b bVar14 = aVar.f2226e;
                    bVar14.T = typedArray.getDimensionPixelSize(index, bVar14.T);
                    break;
                case 16:
                    b bVar15 = aVar.f2226e;
                    bVar15.P = typedArray.getDimensionPixelSize(index, bVar15.P);
                    break;
                case 17:
                    b bVar16 = aVar.f2226e;
                    bVar16.f2253f = typedArray.getDimensionPixelOffset(index, bVar16.f2253f);
                    break;
                case 18:
                    b bVar17 = aVar.f2226e;
                    bVar17.f2255g = typedArray.getDimensionPixelOffset(index, bVar17.f2255g);
                    break;
                case 19:
                    b bVar18 = aVar.f2226e;
                    bVar18.f2257h = typedArray.getFloat(index, bVar18.f2257h);
                    break;
                case 20:
                    b bVar19 = aVar.f2226e;
                    bVar19.f2284y = typedArray.getFloat(index, bVar19.f2284y);
                    break;
                case 21:
                    b bVar20 = aVar.f2226e;
                    bVar20.f2251e = typedArray.getLayoutDimension(index, bVar20.f2251e);
                    break;
                case 22:
                    C0019d c0019d = aVar.f2224c;
                    c0019d.f2302b = typedArray.getInt(index, c0019d.f2302b);
                    C0019d c0019d2 = aVar.f2224c;
                    c0019d2.f2302b = f2214f[c0019d2.f2302b];
                    break;
                case 23:
                    b bVar21 = aVar.f2226e;
                    bVar21.f2249d = typedArray.getLayoutDimension(index, bVar21.f2249d);
                    break;
                case 24:
                    b bVar22 = aVar.f2226e;
                    bVar22.H = typedArray.getDimensionPixelSize(index, bVar22.H);
                    break;
                case 25:
                    b bVar23 = aVar.f2226e;
                    bVar23.f2261j = m(typedArray, index, bVar23.f2261j);
                    break;
                case 26:
                    b bVar24 = aVar.f2226e;
                    bVar24.f2263k = m(typedArray, index, bVar24.f2263k);
                    break;
                case 27:
                    b bVar25 = aVar.f2226e;
                    bVar25.G = typedArray.getInt(index, bVar25.G);
                    break;
                case 28:
                    b bVar26 = aVar.f2226e;
                    bVar26.I = typedArray.getDimensionPixelSize(index, bVar26.I);
                    break;
                case 29:
                    b bVar27 = aVar.f2226e;
                    bVar27.f2265l = m(typedArray, index, bVar27.f2265l);
                    break;
                case 30:
                    b bVar28 = aVar.f2226e;
                    bVar28.f2267m = m(typedArray, index, bVar28.f2267m);
                    break;
                case 31:
                    b bVar29 = aVar.f2226e;
                    bVar29.M = typedArray.getDimensionPixelSize(index, bVar29.M);
                    break;
                case 32:
                    b bVar30 = aVar.f2226e;
                    bVar30.f2280u = m(typedArray, index, bVar30.f2280u);
                    break;
                case 33:
                    b bVar31 = aVar.f2226e;
                    bVar31.f2281v = m(typedArray, index, bVar31.f2281v);
                    break;
                case 34:
                    b bVar32 = aVar.f2226e;
                    bVar32.J = typedArray.getDimensionPixelSize(index, bVar32.J);
                    break;
                case 35:
                    b bVar33 = aVar.f2226e;
                    bVar33.f2271o = m(typedArray, index, bVar33.f2271o);
                    break;
                case 36:
                    b bVar34 = aVar.f2226e;
                    bVar34.f2269n = m(typedArray, index, bVar34.f2269n);
                    break;
                case 37:
                    b bVar35 = aVar.f2226e;
                    bVar35.f2285z = typedArray.getFloat(index, bVar35.f2285z);
                    break;
                case 38:
                    aVar.f2222a = typedArray.getResourceId(index, aVar.f2222a);
                    break;
                case 39:
                    b bVar36 = aVar.f2226e;
                    bVar36.W = typedArray.getFloat(index, bVar36.W);
                    break;
                case 40:
                    b bVar37 = aVar.f2226e;
                    bVar37.V = typedArray.getFloat(index, bVar37.V);
                    break;
                case 41:
                    b bVar38 = aVar.f2226e;
                    bVar38.X = typedArray.getInt(index, bVar38.X);
                    break;
                case 42:
                    b bVar39 = aVar.f2226e;
                    bVar39.Y = typedArray.getInt(index, bVar39.Y);
                    break;
                case 43:
                    C0019d c0019d3 = aVar.f2224c;
                    c0019d3.f2304d = typedArray.getFloat(index, c0019d3.f2304d);
                    break;
                case 44:
                    e eVar = aVar.f2227f;
                    eVar.f2319m = true;
                    eVar.f2320n = typedArray.getDimension(index, eVar.f2320n);
                    break;
                case 45:
                    e eVar2 = aVar.f2227f;
                    eVar2.f2309c = typedArray.getFloat(index, eVar2.f2309c);
                    break;
                case 46:
                    e eVar3 = aVar.f2227f;
                    eVar3.f2310d = typedArray.getFloat(index, eVar3.f2310d);
                    break;
                case 47:
                    e eVar4 = aVar.f2227f;
                    eVar4.f2311e = typedArray.getFloat(index, eVar4.f2311e);
                    break;
                case 48:
                    e eVar5 = aVar.f2227f;
                    eVar5.f2312f = typedArray.getFloat(index, eVar5.f2312f);
                    break;
                case 49:
                    e eVar6 = aVar.f2227f;
                    eVar6.f2313g = typedArray.getDimension(index, eVar6.f2313g);
                    break;
                case 50:
                    e eVar7 = aVar.f2227f;
                    eVar7.f2314h = typedArray.getDimension(index, eVar7.f2314h);
                    break;
                case 51:
                    e eVar8 = aVar.f2227f;
                    eVar8.f2316j = typedArray.getDimension(index, eVar8.f2316j);
                    break;
                case 52:
                    e eVar9 = aVar.f2227f;
                    eVar9.f2317k = typedArray.getDimension(index, eVar9.f2317k);
                    break;
                case 53:
                    e eVar10 = aVar.f2227f;
                    eVar10.f2318l = typedArray.getDimension(index, eVar10.f2318l);
                    break;
                case 54:
                    b bVar40 = aVar.f2226e;
                    bVar40.Z = typedArray.getInt(index, bVar40.Z);
                    break;
                case 55:
                    b bVar41 = aVar.f2226e;
                    bVar41.f2244a0 = typedArray.getInt(index, bVar41.f2244a0);
                    break;
                case 56:
                    b bVar42 = aVar.f2226e;
                    bVar42.f2246b0 = typedArray.getDimensionPixelSize(index, bVar42.f2246b0);
                    break;
                case 57:
                    b bVar43 = aVar.f2226e;
                    bVar43.f2248c0 = typedArray.getDimensionPixelSize(index, bVar43.f2248c0);
                    break;
                case 58:
                    b bVar44 = aVar.f2226e;
                    bVar44.f2250d0 = typedArray.getDimensionPixelSize(index, bVar44.f2250d0);
                    break;
                case 59:
                    b bVar45 = aVar.f2226e;
                    bVar45.f2252e0 = typedArray.getDimensionPixelSize(index, bVar45.f2252e0);
                    break;
                case 60:
                    e eVar11 = aVar.f2227f;
                    eVar11.f2308b = typedArray.getFloat(index, eVar11.f2308b);
                    break;
                case 61:
                    b bVar46 = aVar.f2226e;
                    bVar46.B = m(typedArray, index, bVar46.B);
                    break;
                case 62:
                    b bVar47 = aVar.f2226e;
                    bVar47.C = typedArray.getDimensionPixelSize(index, bVar47.C);
                    break;
                case 63:
                    b bVar48 = aVar.f2226e;
                    bVar48.D = typedArray.getFloat(index, bVar48.D);
                    break;
                case 64:
                    c cVar = aVar.f2225d;
                    cVar.f2288b = m(typedArray, index, cVar.f2288b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f2225d.f2290d = typedArray.getString(index);
                        break;
                    } else {
                        aVar.f2225d.f2290d = l.a.f13507c[typedArray.getInteger(index, 0)];
                        break;
                    }
                case 66:
                    aVar.f2225d.f2292f = typedArray.getInt(index, 0);
                    break;
                case 67:
                    c cVar2 = aVar.f2225d;
                    cVar2.f2295i = typedArray.getFloat(index, cVar2.f2295i);
                    break;
                case 68:
                    C0019d c0019d4 = aVar.f2224c;
                    c0019d4.f2305e = typedArray.getFloat(index, c0019d4.f2305e);
                    break;
                case 69:
                    aVar.f2226e.f2254f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    aVar.f2226e.f2256g0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    b bVar49 = aVar.f2226e;
                    bVar49.f2258h0 = typedArray.getInt(index, bVar49.f2258h0);
                    break;
                case 73:
                    b bVar50 = aVar.f2226e;
                    bVar50.f2260i0 = typedArray.getDimensionPixelSize(index, bVar50.f2260i0);
                    break;
                case 74:
                    aVar.f2226e.f2266l0 = typedArray.getString(index);
                    break;
                case 75:
                    b bVar51 = aVar.f2226e;
                    bVar51.f2274p0 = typedArray.getBoolean(index, bVar51.f2274p0);
                    break;
                case 76:
                    c cVar3 = aVar.f2225d;
                    cVar3.f2291e = typedArray.getInt(index, cVar3.f2291e);
                    break;
                case 77:
                    aVar.f2226e.f2268m0 = typedArray.getString(index);
                    break;
                case 78:
                    C0019d c0019d5 = aVar.f2224c;
                    c0019d5.f2303c = typedArray.getInt(index, c0019d5.f2303c);
                    break;
                case 79:
                    c cVar4 = aVar.f2225d;
                    cVar4.f2293g = typedArray.getFloat(index, cVar4.f2293g);
                    break;
                case 80:
                    b bVar52 = aVar.f2226e;
                    bVar52.f2270n0 = typedArray.getBoolean(index, bVar52.f2270n0);
                    break;
                case 81:
                    b bVar53 = aVar.f2226e;
                    bVar53.f2272o0 = typedArray.getBoolean(index, bVar53.f2272o0);
                    break;
                case 82:
                    c cVar5 = aVar.f2225d;
                    cVar5.f2289c = typedArray.getInteger(index, cVar5.f2289c);
                    break;
                case 83:
                    e eVar12 = aVar.f2227f;
                    eVar12.f2315i = m(typedArray, index, eVar12.f2315i);
                    break;
                case 84:
                    c cVar6 = aVar.f2225d;
                    cVar6.f2297k = typedArray.getInteger(index, cVar6.f2297k);
                    break;
                case 85:
                    c cVar7 = aVar.f2225d;
                    cVar7.f2296j = typedArray.getFloat(index, cVar7.f2296j);
                    break;
                case 86:
                    int i7 = typedArray.peekValue(index).type;
                    if (i7 == 1) {
                        aVar.f2225d.f2300n = typedArray.getResourceId(index, -1);
                        c cVar8 = aVar.f2225d;
                        if (cVar8.f2300n != -1) {
                            cVar8.f2299m = -2;
                            break;
                        } else {
                            break;
                        }
                    } else if (i7 == 3) {
                        aVar.f2225d.f2298l = typedArray.getString(index);
                        if (aVar.f2225d.f2298l.indexOf("/") > 0) {
                            aVar.f2225d.f2300n = typedArray.getResourceId(index, -1);
                            aVar.f2225d.f2299m = -2;
                            break;
                        } else {
                            aVar.f2225d.f2299m = -1;
                            break;
                        }
                    } else {
                        c cVar9 = aVar.f2225d;
                        cVar9.f2299m = typedArray.getInteger(index, cVar9.f2300n);
                        break;
                    }
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f2215g.get(index));
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f2215g.get(index));
                    break;
                case 91:
                    b bVar54 = aVar.f2226e;
                    bVar54.f2278s = m(typedArray, index, bVar54.f2278s);
                    break;
                case 92:
                    b bVar55 = aVar.f2226e;
                    bVar55.f2279t = m(typedArray, index, bVar55.f2279t);
                    break;
                case 93:
                    b bVar56 = aVar.f2226e;
                    bVar56.N = typedArray.getDimensionPixelSize(index, bVar56.N);
                    break;
                case 94:
                    b bVar57 = aVar.f2226e;
                    bVar57.U = typedArray.getDimensionPixelSize(index, bVar57.U);
                    break;
                case 95:
                    n(aVar.f2226e, typedArray, index, 0);
                    break;
                case 96:
                    n(aVar.f2226e, typedArray, index, 1);
                    break;
                case 97:
                    b bVar58 = aVar.f2226e;
                    bVar58.f2276q0 = typedArray.getInt(index, bVar58.f2276q0);
                    break;
            }
        }
        b bVar59 = aVar.f2226e;
        if (bVar59.f2266l0 != null) {
            bVar59.f2264k0 = null;
        }
    }

    private static void r(Context context, a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        a.C0018a c0018a = new a.C0018a();
        aVar.f2229h = c0018a;
        aVar.f2225d.f2287a = false;
        aVar.f2226e.f2245b = false;
        aVar.f2224c.f2301a = false;
        aVar.f2227f.f2307a = false;
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArray.getIndex(i6);
            switch (f2216h.get(index)) {
                case 2:
                    c0018a.b(2, typedArray.getDimensionPixelSize(index, aVar.f2226e.K));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f2215g.get(index));
                    break;
                case 5:
                    c0018a.c(5, typedArray.getString(index));
                    break;
                case 6:
                    c0018a.b(6, typedArray.getDimensionPixelOffset(index, aVar.f2226e.E));
                    break;
                case 7:
                    c0018a.b(7, typedArray.getDimensionPixelOffset(index, aVar.f2226e.F));
                    break;
                case 8:
                    c0018a.b(8, typedArray.getDimensionPixelSize(index, aVar.f2226e.L));
                    break;
                case 11:
                    c0018a.b(11, typedArray.getDimensionPixelSize(index, aVar.f2226e.R));
                    break;
                case 12:
                    c0018a.b(12, typedArray.getDimensionPixelSize(index, aVar.f2226e.S));
                    break;
                case 13:
                    c0018a.b(13, typedArray.getDimensionPixelSize(index, aVar.f2226e.O));
                    break;
                case 14:
                    c0018a.b(14, typedArray.getDimensionPixelSize(index, aVar.f2226e.Q));
                    break;
                case 15:
                    c0018a.b(15, typedArray.getDimensionPixelSize(index, aVar.f2226e.T));
                    break;
                case 16:
                    c0018a.b(16, typedArray.getDimensionPixelSize(index, aVar.f2226e.P));
                    break;
                case 17:
                    c0018a.b(17, typedArray.getDimensionPixelOffset(index, aVar.f2226e.f2253f));
                    break;
                case 18:
                    c0018a.b(18, typedArray.getDimensionPixelOffset(index, aVar.f2226e.f2255g));
                    break;
                case 19:
                    c0018a.a(19, typedArray.getFloat(index, aVar.f2226e.f2257h));
                    break;
                case 20:
                    c0018a.a(20, typedArray.getFloat(index, aVar.f2226e.f2284y));
                    break;
                case 21:
                    c0018a.b(21, typedArray.getLayoutDimension(index, aVar.f2226e.f2251e));
                    break;
                case 22:
                    c0018a.b(22, f2214f[typedArray.getInt(index, aVar.f2224c.f2302b)]);
                    break;
                case 23:
                    c0018a.b(23, typedArray.getLayoutDimension(index, aVar.f2226e.f2249d));
                    break;
                case 24:
                    c0018a.b(24, typedArray.getDimensionPixelSize(index, aVar.f2226e.H));
                    break;
                case 27:
                    c0018a.b(27, typedArray.getInt(index, aVar.f2226e.G));
                    break;
                case 28:
                    c0018a.b(28, typedArray.getDimensionPixelSize(index, aVar.f2226e.I));
                    break;
                case 31:
                    c0018a.b(31, typedArray.getDimensionPixelSize(index, aVar.f2226e.M));
                    break;
                case 34:
                    c0018a.b(34, typedArray.getDimensionPixelSize(index, aVar.f2226e.J));
                    break;
                case 37:
                    c0018a.a(37, typedArray.getFloat(index, aVar.f2226e.f2285z));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, aVar.f2222a);
                    aVar.f2222a = resourceId;
                    c0018a.b(38, resourceId);
                    break;
                case 39:
                    c0018a.a(39, typedArray.getFloat(index, aVar.f2226e.W));
                    break;
                case 40:
                    c0018a.a(40, typedArray.getFloat(index, aVar.f2226e.V));
                    break;
                case 41:
                    c0018a.b(41, typedArray.getInt(index, aVar.f2226e.X));
                    break;
                case 42:
                    c0018a.b(42, typedArray.getInt(index, aVar.f2226e.Y));
                    break;
                case 43:
                    c0018a.a(43, typedArray.getFloat(index, aVar.f2224c.f2304d));
                    break;
                case 44:
                    c0018a.d(44, true);
                    c0018a.a(44, typedArray.getDimension(index, aVar.f2227f.f2320n));
                    break;
                case 45:
                    c0018a.a(45, typedArray.getFloat(index, aVar.f2227f.f2309c));
                    break;
                case 46:
                    c0018a.a(46, typedArray.getFloat(index, aVar.f2227f.f2310d));
                    break;
                case 47:
                    c0018a.a(47, typedArray.getFloat(index, aVar.f2227f.f2311e));
                    break;
                case 48:
                    c0018a.a(48, typedArray.getFloat(index, aVar.f2227f.f2312f));
                    break;
                case 49:
                    c0018a.a(49, typedArray.getDimension(index, aVar.f2227f.f2313g));
                    break;
                case 50:
                    c0018a.a(50, typedArray.getDimension(index, aVar.f2227f.f2314h));
                    break;
                case 51:
                    c0018a.a(51, typedArray.getDimension(index, aVar.f2227f.f2316j));
                    break;
                case 52:
                    c0018a.a(52, typedArray.getDimension(index, aVar.f2227f.f2317k));
                    break;
                case 53:
                    c0018a.a(53, typedArray.getDimension(index, aVar.f2227f.f2318l));
                    break;
                case 54:
                    c0018a.b(54, typedArray.getInt(index, aVar.f2226e.Z));
                    break;
                case 55:
                    c0018a.b(55, typedArray.getInt(index, aVar.f2226e.f2244a0));
                    break;
                case 56:
                    c0018a.b(56, typedArray.getDimensionPixelSize(index, aVar.f2226e.f2246b0));
                    break;
                case 57:
                    c0018a.b(57, typedArray.getDimensionPixelSize(index, aVar.f2226e.f2248c0));
                    break;
                case 58:
                    c0018a.b(58, typedArray.getDimensionPixelSize(index, aVar.f2226e.f2250d0));
                    break;
                case 59:
                    c0018a.b(59, typedArray.getDimensionPixelSize(index, aVar.f2226e.f2252e0));
                    break;
                case 60:
                    c0018a.a(60, typedArray.getFloat(index, aVar.f2227f.f2308b));
                    break;
                case 62:
                    c0018a.b(62, typedArray.getDimensionPixelSize(index, aVar.f2226e.C));
                    break;
                case 63:
                    c0018a.a(63, typedArray.getFloat(index, aVar.f2226e.D));
                    break;
                case 64:
                    c0018a.b(64, m(typedArray, index, aVar.f2225d.f2288b));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        c0018a.c(65, typedArray.getString(index));
                        break;
                    } else {
                        c0018a.c(65, l.a.f13507c[typedArray.getInteger(index, 0)]);
                        break;
                    }
                case 66:
                    c0018a.b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    c0018a.a(67, typedArray.getFloat(index, aVar.f2225d.f2295i));
                    break;
                case 68:
                    c0018a.a(68, typedArray.getFloat(index, aVar.f2224c.f2305e));
                    break;
                case 69:
                    c0018a.a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case 70:
                    c0018a.a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    c0018a.b(72, typedArray.getInt(index, aVar.f2226e.f2258h0));
                    break;
                case 73:
                    c0018a.b(73, typedArray.getDimensionPixelSize(index, aVar.f2226e.f2260i0));
                    break;
                case 74:
                    c0018a.c(74, typedArray.getString(index));
                    break;
                case 75:
                    c0018a.d(75, typedArray.getBoolean(index, aVar.f2226e.f2274p0));
                    break;
                case 76:
                    c0018a.b(76, typedArray.getInt(index, aVar.f2225d.f2291e));
                    break;
                case 77:
                    c0018a.c(77, typedArray.getString(index));
                    break;
                case 78:
                    c0018a.b(78, typedArray.getInt(index, aVar.f2224c.f2303c));
                    break;
                case 79:
                    c0018a.a(79, typedArray.getFloat(index, aVar.f2225d.f2293g));
                    break;
                case 80:
                    c0018a.d(80, typedArray.getBoolean(index, aVar.f2226e.f2270n0));
                    break;
                case 81:
                    c0018a.d(81, typedArray.getBoolean(index, aVar.f2226e.f2272o0));
                    break;
                case 82:
                    c0018a.b(82, typedArray.getInteger(index, aVar.f2225d.f2289c));
                    break;
                case 83:
                    c0018a.b(83, m(typedArray, index, aVar.f2227f.f2315i));
                    break;
                case 84:
                    c0018a.b(84, typedArray.getInteger(index, aVar.f2225d.f2297k));
                    break;
                case 85:
                    c0018a.a(85, typedArray.getFloat(index, aVar.f2225d.f2296j));
                    break;
                case 86:
                    int i7 = typedArray.peekValue(index).type;
                    if (i7 == 1) {
                        aVar.f2225d.f2300n = typedArray.getResourceId(index, -1);
                        c0018a.b(89, aVar.f2225d.f2300n);
                        c cVar = aVar.f2225d;
                        if (cVar.f2300n != -1) {
                            cVar.f2299m = -2;
                            c0018a.b(88, -2);
                            break;
                        } else {
                            break;
                        }
                    } else if (i7 == 3) {
                        aVar.f2225d.f2298l = typedArray.getString(index);
                        c0018a.c(90, aVar.f2225d.f2298l);
                        if (aVar.f2225d.f2298l.indexOf("/") > 0) {
                            aVar.f2225d.f2300n = typedArray.getResourceId(index, -1);
                            c0018a.b(89, aVar.f2225d.f2300n);
                            aVar.f2225d.f2299m = -2;
                            c0018a.b(88, -2);
                            break;
                        } else {
                            aVar.f2225d.f2299m = -1;
                            c0018a.b(88, -1);
                            break;
                        }
                    } else {
                        c cVar2 = aVar.f2225d;
                        cVar2.f2299m = typedArray.getInteger(index, cVar2.f2300n);
                        c0018a.b(88, aVar.f2225d.f2299m);
                        break;
                    }
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f2215g.get(index));
                    break;
                case 93:
                    c0018a.b(93, typedArray.getDimensionPixelSize(index, aVar.f2226e.N));
                    break;
                case 94:
                    c0018a.b(94, typedArray.getDimensionPixelSize(index, aVar.f2226e.U));
                    break;
                case 95:
                    n(c0018a, typedArray, index, 0);
                    break;
                case 96:
                    n(c0018a, typedArray, index, 1);
                    break;
                case 97:
                    c0018a.b(97, typedArray.getInt(index, aVar.f2226e.f2276q0));
                    break;
                case 98:
                    if (MotionLayout.B) {
                        int resourceId2 = typedArray.getResourceId(index, aVar.f2222a);
                        aVar.f2222a = resourceId2;
                        if (resourceId2 == -1) {
                            aVar.f2223b = typedArray.getString(index);
                            break;
                        } else {
                            break;
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        aVar.f2223b = typedArray.getString(index);
                        break;
                    } else {
                        aVar.f2222a = typedArray.getResourceId(index, aVar.f2222a);
                        break;
                    }
                case 99:
                    c0018a.d(99, typedArray.getBoolean(index, aVar.f2226e.f2259i));
                    break;
            }
        }
    }

    public void c(ConstraintLayout constraintLayout) {
        d(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(ConstraintLayout constraintLayout, boolean z6) {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.f2221e.keySet());
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
            int id = childAt.getId();
            if (!this.f2221e.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + androidx.constraintlayout.motion.widget.a.a(childAt));
            } else {
                if (this.f2220d && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1 && this.f2221e.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    a aVar = (a) this.f2221e.get(Integer.valueOf(id));
                    if (aVar != null) {
                        if (childAt instanceof Barrier) {
                            aVar.f2226e.f2262j0 = 1;
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            barrier.setType(aVar.f2226e.f2258h0);
                            barrier.setMargin(aVar.f2226e.f2260i0);
                            barrier.setAllowsGoneWidget(aVar.f2226e.f2274p0);
                            b bVar = aVar.f2226e;
                            int[] iArr = bVar.f2264k0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = bVar.f2266l0;
                                if (str != null) {
                                    bVar.f2264k0 = h(barrier, str);
                                    barrier.setReferencedIds(aVar.f2226e.f2264k0);
                                }
                            }
                        }
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                        bVar2.a();
                        aVar.b(bVar2);
                        if (z6) {
                            androidx.constraintlayout.widget.a.c(childAt, aVar.f2228g);
                        }
                        childAt.setLayoutParams(bVar2);
                        C0019d c0019d = aVar.f2224c;
                        if (c0019d.f2303c == 0) {
                            childAt.setVisibility(c0019d.f2302b);
                        }
                        childAt.setAlpha(aVar.f2224c.f2304d);
                        childAt.setRotation(aVar.f2227f.f2308b);
                        childAt.setRotationX(aVar.f2227f.f2309c);
                        childAt.setRotationY(aVar.f2227f.f2310d);
                        childAt.setScaleX(aVar.f2227f.f2311e);
                        childAt.setScaleY(aVar.f2227f.f2312f);
                        e eVar = aVar.f2227f;
                        if (eVar.f2315i != -1) {
                            if (((View) childAt.getParent()).findViewById(aVar.f2227f.f2315i) != null) {
                                float top = (r4.getTop() + r4.getBottom()) / 2.0f;
                                float left = (r4.getLeft() + r4.getRight()) / 2.0f;
                                if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                    childAt.setPivotX(left - childAt.getLeft());
                                    childAt.setPivotY(top - childAt.getTop());
                                }
                            }
                        } else {
                            if (!Float.isNaN(eVar.f2313g)) {
                                childAt.setPivotX(aVar.f2227f.f2313g);
                            }
                            if (!Float.isNaN(aVar.f2227f.f2314h)) {
                                childAt.setPivotY(aVar.f2227f.f2314h);
                            }
                        }
                        childAt.setTranslationX(aVar.f2227f.f2316j);
                        childAt.setTranslationY(aVar.f2227f.f2317k);
                        childAt.setTranslationZ(aVar.f2227f.f2318l);
                        e eVar2 = aVar.f2227f;
                        if (eVar2.f2319m) {
                            childAt.setElevation(eVar2.f2320n);
                        }
                    }
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            a aVar2 = (a) this.f2221e.get(num);
            if (aVar2 != null) {
                if (aVar2.f2226e.f2262j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    b bVar3 = aVar2.f2226e;
                    int[] iArr2 = bVar3.f2264k0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar3.f2266l0;
                        if (str2 != null) {
                            bVar3.f2264k0 = h(barrier2, str2);
                            barrier2.setReferencedIds(aVar2.f2226e.f2264k0);
                        }
                    }
                    barrier2.setType(aVar2.f2226e.f2258h0);
                    barrier2.setMargin(aVar2.f2226e.f2260i0);
                    ConstraintLayout.b generateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.o();
                    aVar2.b(generateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, generateDefaultLayoutParams);
                }
                if (aVar2.f2226e.f2243a) {
                    View fVar = new f(constraintLayout.getContext());
                    fVar.setId(num.intValue());
                    ConstraintLayout.b generateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    aVar2.b(generateDefaultLayoutParams2);
                    constraintLayout.addView(fVar, generateDefaultLayoutParams2);
                }
            }
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt2 = constraintLayout.getChildAt(i7);
            if (childAt2 instanceof androidx.constraintlayout.widget.b) {
                ((androidx.constraintlayout.widget.b) childAt2).f(constraintLayout);
            }
        }
    }

    public void e(Context context, int i6) {
        f((ConstraintLayout) LayoutInflater.from(context).inflate(i6, (ViewGroup) null));
    }

    public void f(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f2221e.clear();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f2220d && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f2221e.containsKey(Integer.valueOf(id))) {
                this.f2221e.put(Integer.valueOf(id), new a());
            }
            a aVar = (a) this.f2221e.get(Integer.valueOf(id));
            if (aVar != null) {
                aVar.f2228g = androidx.constraintlayout.widget.a.a(this.f2219c, childAt);
                aVar.d(id, bVar);
                aVar.f2224c.f2302b = childAt.getVisibility();
                aVar.f2224c.f2304d = childAt.getAlpha();
                aVar.f2227f.f2308b = childAt.getRotation();
                aVar.f2227f.f2309c = childAt.getRotationX();
                aVar.f2227f.f2310d = childAt.getRotationY();
                aVar.f2227f.f2311e = childAt.getScaleX();
                aVar.f2227f.f2312f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    e eVar = aVar.f2227f;
                    eVar.f2313g = pivotX;
                    eVar.f2314h = pivotY;
                }
                aVar.f2227f.f2316j = childAt.getTranslationX();
                aVar.f2227f.f2317k = childAt.getTranslationY();
                aVar.f2227f.f2318l = childAt.getTranslationZ();
                e eVar2 = aVar.f2227f;
                if (eVar2.f2319m) {
                    eVar2.f2320n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    aVar.f2226e.f2274p0 = barrier.getAllowsGoneWidget();
                    aVar.f2226e.f2264k0 = barrier.getReferencedIds();
                    aVar.f2226e.f2258h0 = barrier.getType();
                    aVar.f2226e.f2260i0 = barrier.getMargin();
                }
            }
        }
    }

    public void g(int i6, int i7, int i8, float f6) {
        b bVar = j(i6).f2226e;
        bVar.B = i7;
        bVar.C = i8;
        bVar.D = f6;
    }

    public void k(Context context, int i6) {
        XmlResourceParser xml = context.getResources().getXml(i6);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType != 0) {
                    if (eventType == 2) {
                        String name = xml.getName();
                        a i7 = i(context, Xml.asAttributeSet(xml), false);
                        if (name.equalsIgnoreCase("Guideline")) {
                            i7.f2226e.f2243a = true;
                        }
                        this.f2221e.put(Integer.valueOf(i7.f2222a), i7);
                    }
                } else {
                    xml.getName();
                }
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        } catch (XmlPullParserException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x01aa, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0021. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:38:0x0068. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a8 A[Catch: IOException -> 0x002f, XmlPullParserException -> 0x0032, TryCatch #2 {IOException -> 0x002f, XmlPullParserException -> 0x0032, blocks: (B:2:0x0000, B:12:0x01aa, B:13:0x0013, B:14:0x0021, B:17:0x0026, B:23:0x0035, B:26:0x004f, B:29:0x003e, B:33:0x0047, B:36:0x005d, B:39:0x006d, B:41:0x0075, B:44:0x007f, B:48:0x00a8, B:51:0x00af, B:52:0x00c7, B:54:0x0088, B:56:0x0090, B:59:0x009e, B:62:0x00c8, B:64:0x00d0, B:67:0x00e0, B:70:0x00ea, B:73:0x00f5, B:74:0x010d, B:76:0x010e, B:79:0x0118, B:82:0x0123, B:83:0x013b, B:85:0x013c, B:87:0x0144, B:90:0x014d, B:93:0x0157, B:96:0x0161, B:97:0x0179, B:99:0x017a, B:102:0x0184, B:105:0x018e, B:106:0x01a6, B:109:0x01a7), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00af A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void l(Context context, XmlPullParser xmlPullParser) {
        try {
            int eventType = xmlPullParser.getEventType();
            a aVar = null;
            while (eventType != 1) {
                if (eventType != 0) {
                    if (eventType != 2) {
                        if (eventType == 3) {
                            String lowerCase = xmlPullParser.getName().toLowerCase(Locale.ROOT);
                            switch (lowerCase.hashCode()) {
                                case -2075718416:
                                    if (!lowerCase.equals("guideline")) {
                                        break;
                                    }
                                    this.f2221e.put(Integer.valueOf(aVar.f2222a), aVar);
                                    aVar = null;
                                    break;
                                case -190376483:
                                    if (!lowerCase.equals("constraint")) {
                                        break;
                                    } else {
                                        this.f2221e.put(Integer.valueOf(aVar.f2222a), aVar);
                                        aVar = null;
                                        break;
                                    }
                                case 426575017:
                                    if (!lowerCase.equals("constraintoverride")) {
                                        break;
                                    } else {
                                        this.f2221e.put(Integer.valueOf(aVar.f2222a), aVar);
                                        aVar = null;
                                        break;
                                    }
                                case 2146106725:
                                    if (!lowerCase.equals("constraintset")) {
                                        break;
                                    } else {
                                        return;
                                    }
                            }
                        }
                    } else {
                        String name = xmlPullParser.getName();
                        switch (name.hashCode()) {
                            case -2025855158:
                                if (!name.equals("Layout")) {
                                    continue;
                                } else if (aVar != null) {
                                    aVar.f2226e.b(context, Xml.asAttributeSet(xmlPullParser));
                                    break;
                                } else {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                            case -1984451626:
                                if (!name.equals("Motion")) {
                                    continue;
                                } else if (aVar != null) {
                                    aVar.f2225d.b(context, Xml.asAttributeSet(xmlPullParser));
                                    break;
                                } else {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                            case -1962203927:
                                if (!name.equals("ConstraintOverride")) {
                                    break;
                                } else {
                                    aVar = i(context, Xml.asAttributeSet(xmlPullParser), true);
                                    break;
                                }
                            case -1269513683:
                                if (!name.equals("PropertySet")) {
                                    continue;
                                } else if (aVar != null) {
                                    aVar.f2224c.b(context, Xml.asAttributeSet(xmlPullParser));
                                    break;
                                } else {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                            case -1238332596:
                                if (!name.equals("Transform")) {
                                    continue;
                                } else if (aVar != null) {
                                    aVar.f2227f.b(context, Xml.asAttributeSet(xmlPullParser));
                                    break;
                                } else {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                            case -71750448:
                                if (!name.equals("Guideline")) {
                                    break;
                                } else {
                                    aVar = i(context, Xml.asAttributeSet(xmlPullParser), false);
                                    b bVar = aVar.f2226e;
                                    bVar.f2243a = true;
                                    bVar.f2245b = true;
                                    break;
                                }
                            case 366511058:
                                if (!name.equals("CustomMethod")) {
                                    continue;
                                }
                                if (aVar == null) {
                                    androidx.constraintlayout.widget.a.b(context, xmlPullParser, aVar.f2228g);
                                    break;
                                } else {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                            case 1331510167:
                                if (!name.equals("Barrier")) {
                                    break;
                                } else {
                                    aVar = i(context, Xml.asAttributeSet(xmlPullParser), false);
                                    aVar.f2226e.f2262j0 = 1;
                                    break;
                                }
                            case 1791837707:
                                if (!name.equals("CustomAttribute")) {
                                    continue;
                                } else if (aVar == null) {
                                }
                                break;
                            case 1803088381:
                                if (!name.equals("Constraint")) {
                                    break;
                                } else {
                                    aVar = i(context, Xml.asAttributeSet(xmlPullParser), false);
                                    break;
                                }
                        }
                    }
                } else {
                    xmlPullParser.getName();
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        } catch (XmlPullParserException e7) {
            e7.printStackTrace();
        }
    }
}
