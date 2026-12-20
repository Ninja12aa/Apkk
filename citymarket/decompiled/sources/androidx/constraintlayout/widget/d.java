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
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.location.places.Place;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class d {

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f2327d = {0, 4, 8};

    /* renamed from: e, reason: collision with root package name */
    private static SparseIntArray f2328e;

    /* renamed from: a, reason: collision with root package name */
    private HashMap f2329a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private boolean f2330b = true;

    /* renamed from: c, reason: collision with root package name */
    private HashMap f2331c = new HashMap();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        int f2332a;

        /* renamed from: b, reason: collision with root package name */
        public final C0022d f2333b = new C0022d();

        /* renamed from: c, reason: collision with root package name */
        public final c f2334c = new c();

        /* renamed from: d, reason: collision with root package name */
        public final b f2335d = new b();

        /* renamed from: e, reason: collision with root package name */
        public final e f2336e = new e();

        /* renamed from: f, reason: collision with root package name */
        public HashMap f2337f = new HashMap();

        /* JADX INFO: Access modifiers changed from: private */
        public void d(int i10, ConstraintLayout.b bVar) {
            this.f2332a = i10;
            b bVar2 = this.f2335d;
            bVar2.f2353h = bVar.f2243d;
            bVar2.f2355i = bVar.f2245e;
            bVar2.f2357j = bVar.f2247f;
            bVar2.f2359k = bVar.f2249g;
            bVar2.f2360l = bVar.f2251h;
            bVar2.f2361m = bVar.f2253i;
            bVar2.f2362n = bVar.f2255j;
            bVar2.f2363o = bVar.f2257k;
            bVar2.f2364p = bVar.f2259l;
            bVar2.f2365q = bVar.f2267p;
            bVar2.f2366r = bVar.f2268q;
            bVar2.f2367s = bVar.f2269r;
            bVar2.f2368t = bVar.f2270s;
            bVar2.f2369u = bVar.f2277z;
            bVar2.f2370v = bVar.A;
            bVar2.f2371w = bVar.B;
            bVar2.f2372x = bVar.f2261m;
            bVar2.f2373y = bVar.f2263n;
            bVar2.f2374z = bVar.f2265o;
            bVar2.A = bVar.Q;
            bVar2.B = bVar.R;
            bVar2.C = bVar.S;
            bVar2.f2351g = bVar.f2241c;
            bVar2.f2347e = bVar.f2237a;
            bVar2.f2349f = bVar.f2239b;
            bVar2.f2343c = ((ViewGroup.MarginLayoutParams) bVar).width;
            bVar2.f2345d = ((ViewGroup.MarginLayoutParams) bVar).height;
            bVar2.D = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar2.E = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar2.F = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar2.G = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar2.P = bVar.F;
            bVar2.Q = bVar.E;
            bVar2.S = bVar.H;
            bVar2.R = bVar.G;
            bVar2.f2354h0 = bVar.T;
            bVar2.f2356i0 = bVar.U;
            bVar2.T = bVar.I;
            bVar2.U = bVar.J;
            bVar2.V = bVar.M;
            bVar2.W = bVar.N;
            bVar2.X = bVar.K;
            bVar2.Y = bVar.L;
            bVar2.Z = bVar.O;
            bVar2.f2340a0 = bVar.P;
            bVar2.f2352g0 = bVar.V;
            bVar2.K = bVar.f2272u;
            bVar2.M = bVar.f2274w;
            bVar2.J = bVar.f2271t;
            bVar2.L = bVar.f2273v;
            bVar2.O = bVar.f2275x;
            bVar2.N = bVar.f2276y;
            bVar2.H = bVar.getMarginEnd();
            this.f2335d.I = bVar.getMarginStart();
        }

        public void b(ConstraintLayout.b bVar) {
            b bVar2 = this.f2335d;
            bVar.f2243d = bVar2.f2353h;
            bVar.f2245e = bVar2.f2355i;
            bVar.f2247f = bVar2.f2357j;
            bVar.f2249g = bVar2.f2359k;
            bVar.f2251h = bVar2.f2360l;
            bVar.f2253i = bVar2.f2361m;
            bVar.f2255j = bVar2.f2362n;
            bVar.f2257k = bVar2.f2363o;
            bVar.f2259l = bVar2.f2364p;
            bVar.f2267p = bVar2.f2365q;
            bVar.f2268q = bVar2.f2366r;
            bVar.f2269r = bVar2.f2367s;
            bVar.f2270s = bVar2.f2368t;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.D;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.E;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.F;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.G;
            bVar.f2275x = bVar2.O;
            bVar.f2276y = bVar2.N;
            bVar.f2272u = bVar2.K;
            bVar.f2274w = bVar2.M;
            bVar.f2277z = bVar2.f2369u;
            bVar.A = bVar2.f2370v;
            bVar.f2261m = bVar2.f2372x;
            bVar.f2263n = bVar2.f2373y;
            bVar.f2265o = bVar2.f2374z;
            bVar.B = bVar2.f2371w;
            bVar.Q = bVar2.A;
            bVar.R = bVar2.B;
            bVar.F = bVar2.P;
            bVar.E = bVar2.Q;
            bVar.H = bVar2.S;
            bVar.G = bVar2.R;
            bVar.T = bVar2.f2354h0;
            bVar.U = bVar2.f2356i0;
            bVar.I = bVar2.T;
            bVar.J = bVar2.U;
            bVar.M = bVar2.V;
            bVar.N = bVar2.W;
            bVar.K = bVar2.X;
            bVar.L = bVar2.Y;
            bVar.O = bVar2.Z;
            bVar.P = bVar2.f2340a0;
            bVar.S = bVar2.C;
            bVar.f2241c = bVar2.f2351g;
            bVar.f2237a = bVar2.f2347e;
            bVar.f2239b = bVar2.f2349f;
            ((ViewGroup.MarginLayoutParams) bVar).width = bVar2.f2343c;
            ((ViewGroup.MarginLayoutParams) bVar).height = bVar2.f2345d;
            String str = bVar2.f2352g0;
            if (str != null) {
                bVar.V = str;
            }
            bVar.setMarginStart(bVar2.I);
            bVar.setMarginEnd(this.f2335d.H);
            bVar.a();
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f2335d.a(this.f2335d);
            aVar.f2334c.a(this.f2334c);
            aVar.f2333b.a(this.f2333b);
            aVar.f2336e.a(this.f2336e);
            aVar.f2332a = this.f2332a;
            return aVar;
        }
    }

    public static class b {

        /* renamed from: k0, reason: collision with root package name */
        private static SparseIntArray f2338k0;

        /* renamed from: c, reason: collision with root package name */
        public int f2343c;

        /* renamed from: d, reason: collision with root package name */
        public int f2345d;

        /* renamed from: e0, reason: collision with root package name */
        public int[] f2348e0;

        /* renamed from: f0, reason: collision with root package name */
        public String f2350f0;

        /* renamed from: g0, reason: collision with root package name */
        public String f2352g0;

        /* renamed from: a, reason: collision with root package name */
        public boolean f2339a = false;

        /* renamed from: b, reason: collision with root package name */
        public boolean f2341b = false;

        /* renamed from: e, reason: collision with root package name */
        public int f2347e = -1;

        /* renamed from: f, reason: collision with root package name */
        public int f2349f = -1;

        /* renamed from: g, reason: collision with root package name */
        public float f2351g = -1.0f;

        /* renamed from: h, reason: collision with root package name */
        public int f2353h = -1;

        /* renamed from: i, reason: collision with root package name */
        public int f2355i = -1;

        /* renamed from: j, reason: collision with root package name */
        public int f2357j = -1;

        /* renamed from: k, reason: collision with root package name */
        public int f2359k = -1;

        /* renamed from: l, reason: collision with root package name */
        public int f2360l = -1;

        /* renamed from: m, reason: collision with root package name */
        public int f2361m = -1;

        /* renamed from: n, reason: collision with root package name */
        public int f2362n = -1;

        /* renamed from: o, reason: collision with root package name */
        public int f2363o = -1;

        /* renamed from: p, reason: collision with root package name */
        public int f2364p = -1;

        /* renamed from: q, reason: collision with root package name */
        public int f2365q = -1;

        /* renamed from: r, reason: collision with root package name */
        public int f2366r = -1;

        /* renamed from: s, reason: collision with root package name */
        public int f2367s = -1;

        /* renamed from: t, reason: collision with root package name */
        public int f2368t = -1;

        /* renamed from: u, reason: collision with root package name */
        public float f2369u = 0.5f;

        /* renamed from: v, reason: collision with root package name */
        public float f2370v = 0.5f;

        /* renamed from: w, reason: collision with root package name */
        public String f2371w = null;

        /* renamed from: x, reason: collision with root package name */
        public int f2372x = -1;

        /* renamed from: y, reason: collision with root package name */
        public int f2373y = 0;

        /* renamed from: z, reason: collision with root package name */
        public float f2374z = 0.0f;
        public int A = -1;
        public int B = -1;
        public int C = -1;
        public int D = -1;
        public int E = -1;
        public int F = -1;
        public int G = -1;
        public int H = -1;
        public int I = -1;
        public int J = -1;
        public int K = -1;
        public int L = -1;
        public int M = -1;
        public int N = -1;
        public int O = -1;
        public float P = -1.0f;
        public float Q = -1.0f;
        public int R = 0;
        public int S = 0;
        public int T = 0;
        public int U = 0;
        public int V = -1;
        public int W = -1;
        public int X = -1;
        public int Y = -1;
        public float Z = 1.0f;

        /* renamed from: a0, reason: collision with root package name */
        public float f2340a0 = 1.0f;

        /* renamed from: b0, reason: collision with root package name */
        public int f2342b0 = -1;

        /* renamed from: c0, reason: collision with root package name */
        public int f2344c0 = 0;

        /* renamed from: d0, reason: collision with root package name */
        public int f2346d0 = -1;

        /* renamed from: h0, reason: collision with root package name */
        public boolean f2354h0 = false;

        /* renamed from: i0, reason: collision with root package name */
        public boolean f2356i0 = false;

        /* renamed from: j0, reason: collision with root package name */
        public boolean f2358j0 = true;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2338k0 = sparseIntArray;
            sparseIntArray.append(g.f2502q3, 24);
            f2338k0.append(g.f2508r3, 25);
            f2338k0.append(g.f2520t3, 28);
            f2338k0.append(g.f2526u3, 29);
            f2338k0.append(g.f2556z3, 35);
            f2338k0.append(g.f2550y3, 34);
            f2338k0.append(g.f2412b3, 4);
            f2338k0.append(g.f2406a3, 3);
            f2338k0.append(g.Y2, 1);
            f2338k0.append(g.E3, 6);
            f2338k0.append(g.F3, 7);
            f2338k0.append(g.f2454i3, 17);
            f2338k0.append(g.f2460j3, 18);
            f2338k0.append(g.f2466k3, 19);
            f2338k0.append(g.J2, 26);
            f2338k0.append(g.f2532v3, 31);
            f2338k0.append(g.f2538w3, 32);
            f2338k0.append(g.f2448h3, 10);
            f2338k0.append(g.f2442g3, 9);
            f2338k0.append(g.I3, 13);
            f2338k0.append(g.L3, 16);
            f2338k0.append(g.J3, 14);
            f2338k0.append(g.G3, 11);
            f2338k0.append(g.K3, 15);
            f2338k0.append(g.H3, 12);
            f2338k0.append(g.C3, 38);
            f2338k0.append(g.f2490o3, 37);
            f2338k0.append(g.f2484n3, 39);
            f2338k0.append(g.B3, 40);
            f2338k0.append(g.f2478m3, 20);
            f2338k0.append(g.A3, 36);
            f2338k0.append(g.f2436f3, 5);
            f2338k0.append(g.f2496p3, 76);
            f2338k0.append(g.f2544x3, 76);
            f2338k0.append(g.f2514s3, 76);
            f2338k0.append(g.Z2, 76);
            f2338k0.append(g.X2, 76);
            f2338k0.append(g.M2, 23);
            f2338k0.append(g.O2, 27);
            f2338k0.append(g.Q2, 30);
            f2338k0.append(g.R2, 8);
            f2338k0.append(g.N2, 33);
            f2338k0.append(g.P2, 2);
            f2338k0.append(g.K2, 22);
            f2338k0.append(g.L2, 21);
            f2338k0.append(g.f2418c3, 61);
            f2338k0.append(g.f2430e3, 62);
            f2338k0.append(g.f2424d3, 63);
            f2338k0.append(g.D3, 69);
            f2338k0.append(g.f2472l3, 70);
            f2338k0.append(g.V2, 71);
            f2338k0.append(g.T2, 72);
            f2338k0.append(g.U2, 73);
            f2338k0.append(g.W2, 74);
            f2338k0.append(g.S2, 75);
        }

        public void a(b bVar) {
            this.f2339a = bVar.f2339a;
            this.f2343c = bVar.f2343c;
            this.f2341b = bVar.f2341b;
            this.f2345d = bVar.f2345d;
            this.f2347e = bVar.f2347e;
            this.f2349f = bVar.f2349f;
            this.f2351g = bVar.f2351g;
            this.f2353h = bVar.f2353h;
            this.f2355i = bVar.f2355i;
            this.f2357j = bVar.f2357j;
            this.f2359k = bVar.f2359k;
            this.f2360l = bVar.f2360l;
            this.f2361m = bVar.f2361m;
            this.f2362n = bVar.f2362n;
            this.f2363o = bVar.f2363o;
            this.f2364p = bVar.f2364p;
            this.f2365q = bVar.f2365q;
            this.f2366r = bVar.f2366r;
            this.f2367s = bVar.f2367s;
            this.f2368t = bVar.f2368t;
            this.f2369u = bVar.f2369u;
            this.f2370v = bVar.f2370v;
            this.f2371w = bVar.f2371w;
            this.f2372x = bVar.f2372x;
            this.f2373y = bVar.f2373y;
            this.f2374z = bVar.f2374z;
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
            this.f2340a0 = bVar.f2340a0;
            this.f2342b0 = bVar.f2342b0;
            this.f2344c0 = bVar.f2344c0;
            this.f2346d0 = bVar.f2346d0;
            this.f2352g0 = bVar.f2352g0;
            int[] iArr = bVar.f2348e0;
            if (iArr != null) {
                this.f2348e0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.f2348e0 = null;
            }
            this.f2350f0 = bVar.f2350f0;
            this.f2354h0 = bVar.f2354h0;
            this.f2356i0 = bVar.f2356i0;
            this.f2358j0 = bVar.f2358j0;
        }

        void b(Context context, AttributeSet attributeSet) {
            StringBuilder sb2;
            String str;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.I2);
            this.f2341b = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                int i11 = f2338k0.get(index);
                if (i11 == 80) {
                    this.f2354h0 = obtainStyledAttributes.getBoolean(index, this.f2354h0);
                } else if (i11 != 81) {
                    switch (i11) {
                        case 1:
                            this.f2364p = d.n(obtainStyledAttributes, index, this.f2364p);
                            break;
                        case 2:
                            this.G = obtainStyledAttributes.getDimensionPixelSize(index, this.G);
                            break;
                        case 3:
                            this.f2363o = d.n(obtainStyledAttributes, index, this.f2363o);
                            break;
                        case 4:
                            this.f2362n = d.n(obtainStyledAttributes, index, this.f2362n);
                            break;
                        case 5:
                            this.f2371w = obtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            this.A = obtainStyledAttributes.getDimensionPixelOffset(index, this.A);
                            break;
                        case 7:
                            this.B = obtainStyledAttributes.getDimensionPixelOffset(index, this.B);
                            break;
                        case 8:
                            this.H = obtainStyledAttributes.getDimensionPixelSize(index, this.H);
                            break;
                        case 9:
                            this.f2368t = d.n(obtainStyledAttributes, index, this.f2368t);
                            break;
                        case 10:
                            this.f2367s = d.n(obtainStyledAttributes, index, this.f2367s);
                            break;
                        case 11:
                            this.M = obtainStyledAttributes.getDimensionPixelSize(index, this.M);
                            break;
                        case 12:
                            this.N = obtainStyledAttributes.getDimensionPixelSize(index, this.N);
                            break;
                        case 13:
                            this.J = obtainStyledAttributes.getDimensionPixelSize(index, this.J);
                            break;
                        case 14:
                            this.L = obtainStyledAttributes.getDimensionPixelSize(index, this.L);
                            break;
                        case 15:
                            this.O = obtainStyledAttributes.getDimensionPixelSize(index, this.O);
                            break;
                        case 16:
                            this.K = obtainStyledAttributes.getDimensionPixelSize(index, this.K);
                            break;
                        case 17:
                            this.f2347e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2347e);
                            break;
                        case 18:
                            this.f2349f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2349f);
                            break;
                        case 19:
                            this.f2351g = obtainStyledAttributes.getFloat(index, this.f2351g);
                            break;
                        case 20:
                            this.f2369u = obtainStyledAttributes.getFloat(index, this.f2369u);
                            break;
                        case 21:
                            this.f2345d = obtainStyledAttributes.getLayoutDimension(index, this.f2345d);
                            break;
                        case 22:
                            this.f2343c = obtainStyledAttributes.getLayoutDimension(index, this.f2343c);
                            break;
                        case 23:
                            this.D = obtainStyledAttributes.getDimensionPixelSize(index, this.D);
                            break;
                        case 24:
                            this.f2353h = d.n(obtainStyledAttributes, index, this.f2353h);
                            break;
                        case Place.TYPE_CLOTHING_STORE /* 25 */:
                            this.f2355i = d.n(obtainStyledAttributes, index, this.f2355i);
                            break;
                        case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                            this.C = obtainStyledAttributes.getInt(index, this.C);
                            break;
                        case Place.TYPE_COURTHOUSE /* 27 */:
                            this.E = obtainStyledAttributes.getDimensionPixelSize(index, this.E);
                            break;
                        case Place.TYPE_DENTIST /* 28 */:
                            this.f2357j = d.n(obtainStyledAttributes, index, this.f2357j);
                            break;
                        case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                            this.f2359k = d.n(obtainStyledAttributes, index, this.f2359k);
                            break;
                        case Place.TYPE_DOCTOR /* 30 */:
                            this.I = obtainStyledAttributes.getDimensionPixelSize(index, this.I);
                            break;
                        case Place.TYPE_ELECTRICIAN /* 31 */:
                            this.f2365q = d.n(obtainStyledAttributes, index, this.f2365q);
                            break;
                        case 32:
                            this.f2366r = d.n(obtainStyledAttributes, index, this.f2366r);
                            break;
                        case 33:
                            this.F = obtainStyledAttributes.getDimensionPixelSize(index, this.F);
                            break;
                        case 34:
                            this.f2361m = d.n(obtainStyledAttributes, index, this.f2361m);
                            break;
                        case 35:
                            this.f2360l = d.n(obtainStyledAttributes, index, this.f2360l);
                            break;
                        case Place.TYPE_FIRE_STATION /* 36 */:
                            this.f2370v = obtainStyledAttributes.getFloat(index, this.f2370v);
                            break;
                        case Place.TYPE_FLORIST /* 37 */:
                            this.Q = obtainStyledAttributes.getFloat(index, this.Q);
                            break;
                        case Place.TYPE_FOOD /* 38 */:
                            this.P = obtainStyledAttributes.getFloat(index, this.P);
                            break;
                        case Place.TYPE_FUNERAL_HOME /* 39 */:
                            this.R = obtainStyledAttributes.getInt(index, this.R);
                            break;
                        case Place.TYPE_FURNITURE_STORE /* 40 */:
                            this.S = obtainStyledAttributes.getInt(index, this.S);
                            break;
                        default:
                            switch (i11) {
                                case Place.TYPE_LAWYER /* 54 */:
                                    this.T = obtainStyledAttributes.getInt(index, this.T);
                                    break;
                                case Place.TYPE_LIBRARY /* 55 */:
                                    this.U = obtainStyledAttributes.getInt(index, this.U);
                                    break;
                                case Place.TYPE_LIQUOR_STORE /* 56 */:
                                    this.V = obtainStyledAttributes.getDimensionPixelSize(index, this.V);
                                    break;
                                case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                                    this.W = obtainStyledAttributes.getDimensionPixelSize(index, this.W);
                                    break;
                                case Place.TYPE_LOCKSMITH /* 58 */:
                                    this.X = obtainStyledAttributes.getDimensionPixelSize(index, this.X);
                                    break;
                                case Place.TYPE_LODGING /* 59 */:
                                    this.Y = obtainStyledAttributes.getDimensionPixelSize(index, this.Y);
                                    break;
                                default:
                                    switch (i11) {
                                        case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                                            this.f2372x = d.n(obtainStyledAttributes, index, this.f2372x);
                                            break;
                                        case Place.TYPE_MOSQUE /* 62 */:
                                            this.f2373y = obtainStyledAttributes.getDimensionPixelSize(index, this.f2373y);
                                            break;
                                        case Place.TYPE_MOVIE_RENTAL /* 63 */:
                                            this.f2374z = obtainStyledAttributes.getFloat(index, this.f2374z);
                                            break;
                                        default:
                                            switch (i11) {
                                                case Place.TYPE_PARK /* 69 */:
                                                    this.Z = obtainStyledAttributes.getFloat(index, 1.0f);
                                                    continue;
                                                case Place.TYPE_PARKING /* 70 */:
                                                    this.f2340a0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                                    continue;
                                                case Place.TYPE_PET_STORE /* 71 */:
                                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                    continue;
                                                case Place.TYPE_PHARMACY /* 72 */:
                                                    this.f2342b0 = obtainStyledAttributes.getInt(index, this.f2342b0);
                                                    continue;
                                                case Place.TYPE_PHYSIOTHERAPIST /* 73 */:
                                                    this.f2344c0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f2344c0);
                                                    continue;
                                                case Place.TYPE_PLACE_OF_WORSHIP /* 74 */:
                                                    this.f2350f0 = obtainStyledAttributes.getString(index);
                                                    continue;
                                                case Place.TYPE_PLUMBER /* 75 */:
                                                    this.f2358j0 = obtainStyledAttributes.getBoolean(index, this.f2358j0);
                                                    continue;
                                                case 76:
                                                    sb2 = new StringBuilder();
                                                    str = "unused attribute 0x";
                                                    break;
                                                case Place.TYPE_POST_OFFICE /* 77 */:
                                                    this.f2352g0 = obtainStyledAttributes.getString(index);
                                                    continue;
                                                default:
                                                    sb2 = new StringBuilder();
                                                    str = "Unknown attribute 0x";
                                                    break;
                                            }
                                            sb2.append(str);
                                            sb2.append(Integer.toHexString(index));
                                            sb2.append("   ");
                                            sb2.append(f2338k0.get(index));
                                            Log.w("ConstraintSet", sb2.toString());
                                            break;
                                    }
                            }
                    }
                } else {
                    this.f2356i0 = obtainStyledAttributes.getBoolean(index, this.f2356i0);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public static class c {

        /* renamed from: h, reason: collision with root package name */
        private static SparseIntArray f2375h;

        /* renamed from: a, reason: collision with root package name */
        public boolean f2376a = false;

        /* renamed from: b, reason: collision with root package name */
        public int f2377b = -1;

        /* renamed from: c, reason: collision with root package name */
        public String f2378c = null;

        /* renamed from: d, reason: collision with root package name */
        public int f2379d = -1;

        /* renamed from: e, reason: collision with root package name */
        public int f2380e = 0;

        /* renamed from: f, reason: collision with root package name */
        public float f2381f = Float.NaN;

        /* renamed from: g, reason: collision with root package name */
        public float f2382g = Float.NaN;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2375h = sparseIntArray;
            sparseIntArray.append(g.W3, 1);
            f2375h.append(g.Y3, 2);
            f2375h.append(g.Z3, 3);
            f2375h.append(g.V3, 4);
            f2375h.append(g.U3, 5);
            f2375h.append(g.X3, 6);
        }

        public void a(c cVar) {
            this.f2376a = cVar.f2376a;
            this.f2377b = cVar.f2377b;
            this.f2378c = cVar.f2378c;
            this.f2379d = cVar.f2379d;
            this.f2380e = cVar.f2380e;
            this.f2382g = cVar.f2382g;
            this.f2381f = cVar.f2381f;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.T3);
            this.f2376a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                switch (f2375h.get(index)) {
                    case 1:
                        this.f2382g = obtainStyledAttributes.getFloat(index, this.f2382g);
                        break;
                    case 2:
                        this.f2379d = obtainStyledAttributes.getInt(index, this.f2379d);
                        break;
                    case 3:
                        this.f2378c = obtainStyledAttributes.peekValue(index).type == 3 ? obtainStyledAttributes.getString(index) : q.a.f32842c[obtainStyledAttributes.getInteger(index, 0)];
                        break;
                    case 4:
                        this.f2380e = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f2377b = d.n(obtainStyledAttributes, index, this.f2377b);
                        break;
                    case 6:
                        this.f2381f = obtainStyledAttributes.getFloat(index, this.f2381f);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.constraintlayout.widget.d$d, reason: collision with other inner class name */
    public static class C0022d {

        /* renamed from: a, reason: collision with root package name */
        public boolean f2383a = false;

        /* renamed from: b, reason: collision with root package name */
        public int f2384b = 0;

        /* renamed from: c, reason: collision with root package name */
        public int f2385c = 0;

        /* renamed from: d, reason: collision with root package name */
        public float f2386d = 1.0f;

        /* renamed from: e, reason: collision with root package name */
        public float f2387e = Float.NaN;

        public void a(C0022d c0022d) {
            this.f2383a = c0022d.f2383a;
            this.f2384b = c0022d.f2384b;
            this.f2386d = c0022d.f2386d;
            this.f2387e = c0022d.f2387e;
            this.f2385c = c0022d.f2385c;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f2455i4);
            this.f2383a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == g.f2467k4) {
                    this.f2386d = obtainStyledAttributes.getFloat(index, this.f2386d);
                } else if (index == g.f2461j4) {
                    this.f2384b = obtainStyledAttributes.getInt(index, this.f2384b);
                    this.f2384b = d.f2327d[this.f2384b];
                } else if (index == g.f2479m4) {
                    this.f2385c = obtainStyledAttributes.getInt(index, this.f2385c);
                } else if (index == g.f2473l4) {
                    this.f2387e = obtainStyledAttributes.getFloat(index, this.f2387e);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public static class e {

        /* renamed from: n, reason: collision with root package name */
        private static SparseIntArray f2388n;

        /* renamed from: a, reason: collision with root package name */
        public boolean f2389a = false;

        /* renamed from: b, reason: collision with root package name */
        public float f2390b = 0.0f;

        /* renamed from: c, reason: collision with root package name */
        public float f2391c = 0.0f;

        /* renamed from: d, reason: collision with root package name */
        public float f2392d = 0.0f;

        /* renamed from: e, reason: collision with root package name */
        public float f2393e = 1.0f;

        /* renamed from: f, reason: collision with root package name */
        public float f2394f = 1.0f;

        /* renamed from: g, reason: collision with root package name */
        public float f2395g = Float.NaN;

        /* renamed from: h, reason: collision with root package name */
        public float f2396h = Float.NaN;

        /* renamed from: i, reason: collision with root package name */
        public float f2397i = 0.0f;

        /* renamed from: j, reason: collision with root package name */
        public float f2398j = 0.0f;

        /* renamed from: k, reason: collision with root package name */
        public float f2399k = 0.0f;

        /* renamed from: l, reason: collision with root package name */
        public boolean f2400l = false;

        /* renamed from: m, reason: collision with root package name */
        public float f2401m = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2388n = sparseIntArray;
            sparseIntArray.append(g.G4, 1);
            f2388n.append(g.H4, 2);
            f2388n.append(g.I4, 3);
            f2388n.append(g.E4, 4);
            f2388n.append(g.F4, 5);
            f2388n.append(g.A4, 6);
            f2388n.append(g.B4, 7);
            f2388n.append(g.C4, 8);
            f2388n.append(g.D4, 9);
            f2388n.append(g.J4, 10);
            f2388n.append(g.K4, 11);
        }

        public void a(e eVar) {
            this.f2389a = eVar.f2389a;
            this.f2390b = eVar.f2390b;
            this.f2391c = eVar.f2391c;
            this.f2392d = eVar.f2392d;
            this.f2393e = eVar.f2393e;
            this.f2394f = eVar.f2394f;
            this.f2395g = eVar.f2395g;
            this.f2396h = eVar.f2396h;
            this.f2397i = eVar.f2397i;
            this.f2398j = eVar.f2398j;
            this.f2399k = eVar.f2399k;
            this.f2400l = eVar.f2400l;
            this.f2401m = eVar.f2401m;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f2557z4);
            this.f2389a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                switch (f2388n.get(index)) {
                    case 1:
                        this.f2390b = obtainStyledAttributes.getFloat(index, this.f2390b);
                        break;
                    case 2:
                        this.f2391c = obtainStyledAttributes.getFloat(index, this.f2391c);
                        break;
                    case 3:
                        this.f2392d = obtainStyledAttributes.getFloat(index, this.f2392d);
                        break;
                    case 4:
                        this.f2393e = obtainStyledAttributes.getFloat(index, this.f2393e);
                        break;
                    case 5:
                        this.f2394f = obtainStyledAttributes.getFloat(index, this.f2394f);
                        break;
                    case 6:
                        this.f2395g = obtainStyledAttributes.getDimension(index, this.f2395g);
                        break;
                    case 7:
                        this.f2396h = obtainStyledAttributes.getDimension(index, this.f2396h);
                        break;
                    case 8:
                        this.f2397i = obtainStyledAttributes.getDimension(index, this.f2397i);
                        break;
                    case 9:
                        this.f2398j = obtainStyledAttributes.getDimension(index, this.f2398j);
                        break;
                    case 10:
                        this.f2399k = obtainStyledAttributes.getDimension(index, this.f2399k);
                        break;
                    case 11:
                        this.f2400l = true;
                        this.f2401m = obtainStyledAttributes.getDimension(index, this.f2401m);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f2328e = sparseIntArray;
        sparseIntArray.append(g.f2523u0, 25);
        f2328e.append(g.f2529v0, 26);
        f2328e.append(g.f2541x0, 29);
        f2328e.append(g.f2547y0, 30);
        f2328e.append(g.E0, 36);
        f2328e.append(g.D0, 35);
        f2328e.append(g.f2415c0, 4);
        f2328e.append(g.f2409b0, 3);
        f2328e.append(g.Z, 1);
        f2328e.append(g.M0, 6);
        f2328e.append(g.N0, 7);
        f2328e.append(g.f2457j0, 17);
        f2328e.append(g.f2463k0, 18);
        f2328e.append(g.f2469l0, 19);
        f2328e.append(g.f2510s, 27);
        f2328e.append(g.f2553z0, 32);
        f2328e.append(g.A0, 33);
        f2328e.append(g.f2451i0, 10);
        f2328e.append(g.f2445h0, 9);
        f2328e.append(g.Q0, 13);
        f2328e.append(g.T0, 16);
        f2328e.append(g.R0, 14);
        f2328e.append(g.O0, 11);
        f2328e.append(g.S0, 15);
        f2328e.append(g.P0, 12);
        f2328e.append(g.H0, 40);
        f2328e.append(g.f2511s0, 39);
        f2328e.append(g.f2505r0, 41);
        f2328e.append(g.G0, 42);
        f2328e.append(g.f2499q0, 20);
        f2328e.append(g.F0, 37);
        f2328e.append(g.f2439g0, 5);
        f2328e.append(g.f2517t0, 82);
        f2328e.append(g.C0, 82);
        f2328e.append(g.f2535w0, 82);
        f2328e.append(g.f2403a0, 82);
        f2328e.append(g.Y, 82);
        f2328e.append(g.f2540x, 24);
        f2328e.append(g.f2552z, 28);
        f2328e.append(g.L, 31);
        f2328e.append(g.M, 8);
        f2328e.append(g.f2546y, 34);
        f2328e.append(g.A, 2);
        f2328e.append(g.f2528v, 23);
        f2328e.append(g.f2534w, 21);
        f2328e.append(g.f2522u, 22);
        f2328e.append(g.B, 43);
        f2328e.append(g.O, 44);
        f2328e.append(g.J, 45);
        f2328e.append(g.K, 46);
        f2328e.append(g.I, 60);
        f2328e.append(g.G, 47);
        f2328e.append(g.H, 48);
        f2328e.append(g.C, 49);
        f2328e.append(g.D, 50);
        f2328e.append(g.E, 51);
        f2328e.append(g.F, 52);
        f2328e.append(g.N, 53);
        f2328e.append(g.I0, 54);
        f2328e.append(g.f2475m0, 55);
        f2328e.append(g.J0, 56);
        f2328e.append(g.f2481n0, 57);
        f2328e.append(g.K0, 58);
        f2328e.append(g.f2487o0, 59);
        f2328e.append(g.f2421d0, 61);
        f2328e.append(g.f2433f0, 62);
        f2328e.append(g.f2427e0, 63);
        f2328e.append(g.P, 64);
        f2328e.append(g.X0, 65);
        f2328e.append(g.V, 66);
        f2328e.append(g.Y0, 67);
        f2328e.append(g.V0, 79);
        f2328e.append(g.f2516t, 38);
        f2328e.append(g.U0, 68);
        f2328e.append(g.L0, 69);
        f2328e.append(g.f2493p0, 70);
        f2328e.append(g.T, 71);
        f2328e.append(g.R, 72);
        f2328e.append(g.S, 73);
        f2328e.append(g.U, 74);
        f2328e.append(g.Q, 75);
        f2328e.append(g.W0, 76);
        f2328e.append(g.B0, 77);
        f2328e.append(g.Z0, 78);
        f2328e.append(g.X, 80);
        f2328e.append(g.W, 81);
    }

    private int[] i(View view, String str) {
        int i10;
        Object designInformation;
        String[] split = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[split.length];
        int i11 = 0;
        int i12 = 0;
        while (i11 < split.length) {
            String trim = split[i11].trim();
            try {
                i10 = f.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i10 = 0;
            }
            if (i10 == 0) {
                i10 = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i10 == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) view.getParent()).getDesignInformation(0, trim)) != null && (designInformation instanceof Integer)) {
                i10 = ((Integer) designInformation).intValue();
            }
            iArr[i12] = i10;
            i11++;
            i12++;
        }
        return i12 != split.length ? Arrays.copyOf(iArr, i12) : iArr;
    }

    private a j(Context context, AttributeSet attributeSet) {
        a aVar = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f2504r);
        o(context, aVar, obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        return aVar;
    }

    private a k(int i10) {
        if (!this.f2331c.containsKey(Integer.valueOf(i10))) {
            this.f2331c.put(Integer.valueOf(i10), new a());
        }
        return (a) this.f2331c.get(Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int n(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        return resourceId == -1 ? typedArray.getInt(i10, -1) : resourceId;
    }

    private void o(Context context, a aVar, TypedArray typedArray) {
        c cVar;
        String str;
        StringBuilder sb2;
        String str2;
        int indexCount = typedArray.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            if (index != g.f2516t && g.L != index && g.M != index) {
                aVar.f2334c.f2376a = true;
                aVar.f2335d.f2341b = true;
                aVar.f2333b.f2383a = true;
                aVar.f2336e.f2389a = true;
            }
            switch (f2328e.get(index)) {
                case 1:
                    b bVar = aVar.f2335d;
                    bVar.f2364p = n(typedArray, index, bVar.f2364p);
                    continue;
                case 2:
                    b bVar2 = aVar.f2335d;
                    bVar2.G = typedArray.getDimensionPixelSize(index, bVar2.G);
                    continue;
                case 3:
                    b bVar3 = aVar.f2335d;
                    bVar3.f2363o = n(typedArray, index, bVar3.f2363o);
                    continue;
                case 4:
                    b bVar4 = aVar.f2335d;
                    bVar4.f2362n = n(typedArray, index, bVar4.f2362n);
                    continue;
                case 5:
                    aVar.f2335d.f2371w = typedArray.getString(index);
                    continue;
                case 6:
                    b bVar5 = aVar.f2335d;
                    bVar5.A = typedArray.getDimensionPixelOffset(index, bVar5.A);
                    continue;
                case 7:
                    b bVar6 = aVar.f2335d;
                    bVar6.B = typedArray.getDimensionPixelOffset(index, bVar6.B);
                    continue;
                case 8:
                    b bVar7 = aVar.f2335d;
                    bVar7.H = typedArray.getDimensionPixelSize(index, bVar7.H);
                    continue;
                case 9:
                    b bVar8 = aVar.f2335d;
                    bVar8.f2368t = n(typedArray, index, bVar8.f2368t);
                    continue;
                case 10:
                    b bVar9 = aVar.f2335d;
                    bVar9.f2367s = n(typedArray, index, bVar9.f2367s);
                    continue;
                case 11:
                    b bVar10 = aVar.f2335d;
                    bVar10.M = typedArray.getDimensionPixelSize(index, bVar10.M);
                    continue;
                case 12:
                    b bVar11 = aVar.f2335d;
                    bVar11.N = typedArray.getDimensionPixelSize(index, bVar11.N);
                    continue;
                case 13:
                    b bVar12 = aVar.f2335d;
                    bVar12.J = typedArray.getDimensionPixelSize(index, bVar12.J);
                    continue;
                case 14:
                    b bVar13 = aVar.f2335d;
                    bVar13.L = typedArray.getDimensionPixelSize(index, bVar13.L);
                    continue;
                case 15:
                    b bVar14 = aVar.f2335d;
                    bVar14.O = typedArray.getDimensionPixelSize(index, bVar14.O);
                    continue;
                case 16:
                    b bVar15 = aVar.f2335d;
                    bVar15.K = typedArray.getDimensionPixelSize(index, bVar15.K);
                    continue;
                case 17:
                    b bVar16 = aVar.f2335d;
                    bVar16.f2347e = typedArray.getDimensionPixelOffset(index, bVar16.f2347e);
                    continue;
                case 18:
                    b bVar17 = aVar.f2335d;
                    bVar17.f2349f = typedArray.getDimensionPixelOffset(index, bVar17.f2349f);
                    continue;
                case 19:
                    b bVar18 = aVar.f2335d;
                    bVar18.f2351g = typedArray.getFloat(index, bVar18.f2351g);
                    continue;
                case 20:
                    b bVar19 = aVar.f2335d;
                    bVar19.f2369u = typedArray.getFloat(index, bVar19.f2369u);
                    continue;
                case 21:
                    b bVar20 = aVar.f2335d;
                    bVar20.f2345d = typedArray.getLayoutDimension(index, bVar20.f2345d);
                    continue;
                case 22:
                    C0022d c0022d = aVar.f2333b;
                    c0022d.f2384b = typedArray.getInt(index, c0022d.f2384b);
                    C0022d c0022d2 = aVar.f2333b;
                    c0022d2.f2384b = f2327d[c0022d2.f2384b];
                    continue;
                case 23:
                    b bVar21 = aVar.f2335d;
                    bVar21.f2343c = typedArray.getLayoutDimension(index, bVar21.f2343c);
                    continue;
                case 24:
                    b bVar22 = aVar.f2335d;
                    bVar22.D = typedArray.getDimensionPixelSize(index, bVar22.D);
                    continue;
                case Place.TYPE_CLOTHING_STORE /* 25 */:
                    b bVar23 = aVar.f2335d;
                    bVar23.f2353h = n(typedArray, index, bVar23.f2353h);
                    continue;
                case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                    b bVar24 = aVar.f2335d;
                    bVar24.f2355i = n(typedArray, index, bVar24.f2355i);
                    continue;
                case Place.TYPE_COURTHOUSE /* 27 */:
                    b bVar25 = aVar.f2335d;
                    bVar25.C = typedArray.getInt(index, bVar25.C);
                    continue;
                case Place.TYPE_DENTIST /* 28 */:
                    b bVar26 = aVar.f2335d;
                    bVar26.E = typedArray.getDimensionPixelSize(index, bVar26.E);
                    continue;
                case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                    b bVar27 = aVar.f2335d;
                    bVar27.f2357j = n(typedArray, index, bVar27.f2357j);
                    continue;
                case Place.TYPE_DOCTOR /* 30 */:
                    b bVar28 = aVar.f2335d;
                    bVar28.f2359k = n(typedArray, index, bVar28.f2359k);
                    continue;
                case Place.TYPE_ELECTRICIAN /* 31 */:
                    b bVar29 = aVar.f2335d;
                    bVar29.I = typedArray.getDimensionPixelSize(index, bVar29.I);
                    continue;
                case 32:
                    b bVar30 = aVar.f2335d;
                    bVar30.f2365q = n(typedArray, index, bVar30.f2365q);
                    continue;
                case 33:
                    b bVar31 = aVar.f2335d;
                    bVar31.f2366r = n(typedArray, index, bVar31.f2366r);
                    continue;
                case 34:
                    b bVar32 = aVar.f2335d;
                    bVar32.F = typedArray.getDimensionPixelSize(index, bVar32.F);
                    continue;
                case 35:
                    b bVar33 = aVar.f2335d;
                    bVar33.f2361m = n(typedArray, index, bVar33.f2361m);
                    continue;
                case Place.TYPE_FIRE_STATION /* 36 */:
                    b bVar34 = aVar.f2335d;
                    bVar34.f2360l = n(typedArray, index, bVar34.f2360l);
                    continue;
                case Place.TYPE_FLORIST /* 37 */:
                    b bVar35 = aVar.f2335d;
                    bVar35.f2370v = typedArray.getFloat(index, bVar35.f2370v);
                    continue;
                case Place.TYPE_FOOD /* 38 */:
                    aVar.f2332a = typedArray.getResourceId(index, aVar.f2332a);
                    continue;
                case Place.TYPE_FUNERAL_HOME /* 39 */:
                    b bVar36 = aVar.f2335d;
                    bVar36.Q = typedArray.getFloat(index, bVar36.Q);
                    continue;
                case Place.TYPE_FURNITURE_STORE /* 40 */:
                    b bVar37 = aVar.f2335d;
                    bVar37.P = typedArray.getFloat(index, bVar37.P);
                    continue;
                case Place.TYPE_GAS_STATION /* 41 */:
                    b bVar38 = aVar.f2335d;
                    bVar38.R = typedArray.getInt(index, bVar38.R);
                    continue;
                case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                    b bVar39 = aVar.f2335d;
                    bVar39.S = typedArray.getInt(index, bVar39.S);
                    continue;
                case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                    C0022d c0022d3 = aVar.f2333b;
                    c0022d3.f2386d = typedArray.getFloat(index, c0022d3.f2386d);
                    continue;
                case Place.TYPE_GYM /* 44 */:
                    e eVar = aVar.f2336e;
                    eVar.f2400l = true;
                    eVar.f2401m = typedArray.getDimension(index, eVar.f2401m);
                    continue;
                case Place.TYPE_HAIR_CARE /* 45 */:
                    e eVar2 = aVar.f2336e;
                    eVar2.f2391c = typedArray.getFloat(index, eVar2.f2391c);
                    continue;
                case Place.TYPE_HARDWARE_STORE /* 46 */:
                    e eVar3 = aVar.f2336e;
                    eVar3.f2392d = typedArray.getFloat(index, eVar3.f2392d);
                    continue;
                case Place.TYPE_HEALTH /* 47 */:
                    e eVar4 = aVar.f2336e;
                    eVar4.f2393e = typedArray.getFloat(index, eVar4.f2393e);
                    continue;
                case 48:
                    e eVar5 = aVar.f2336e;
                    eVar5.f2394f = typedArray.getFloat(index, eVar5.f2394f);
                    continue;
                case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                    e eVar6 = aVar.f2336e;
                    eVar6.f2395g = typedArray.getDimension(index, eVar6.f2395g);
                    continue;
                case Place.TYPE_HOSPITAL /* 50 */:
                    e eVar7 = aVar.f2336e;
                    eVar7.f2396h = typedArray.getDimension(index, eVar7.f2396h);
                    continue;
                case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                    e eVar8 = aVar.f2336e;
                    eVar8.f2397i = typedArray.getDimension(index, eVar8.f2397i);
                    continue;
                case Place.TYPE_JEWELRY_STORE /* 52 */:
                    e eVar9 = aVar.f2336e;
                    eVar9.f2398j = typedArray.getDimension(index, eVar9.f2398j);
                    continue;
                case Place.TYPE_LAUNDRY /* 53 */:
                    e eVar10 = aVar.f2336e;
                    eVar10.f2399k = typedArray.getDimension(index, eVar10.f2399k);
                    continue;
                case Place.TYPE_LAWYER /* 54 */:
                    b bVar40 = aVar.f2335d;
                    bVar40.T = typedArray.getInt(index, bVar40.T);
                    continue;
                case Place.TYPE_LIBRARY /* 55 */:
                    b bVar41 = aVar.f2335d;
                    bVar41.U = typedArray.getInt(index, bVar41.U);
                    continue;
                case Place.TYPE_LIQUOR_STORE /* 56 */:
                    b bVar42 = aVar.f2335d;
                    bVar42.V = typedArray.getDimensionPixelSize(index, bVar42.V);
                    continue;
                case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                    b bVar43 = aVar.f2335d;
                    bVar43.W = typedArray.getDimensionPixelSize(index, bVar43.W);
                    continue;
                case Place.TYPE_LOCKSMITH /* 58 */:
                    b bVar44 = aVar.f2335d;
                    bVar44.X = typedArray.getDimensionPixelSize(index, bVar44.X);
                    continue;
                case Place.TYPE_LODGING /* 59 */:
                    b bVar45 = aVar.f2335d;
                    bVar45.Y = typedArray.getDimensionPixelSize(index, bVar45.Y);
                    continue;
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                    e eVar11 = aVar.f2336e;
                    eVar11.f2390b = typedArray.getFloat(index, eVar11.f2390b);
                    continue;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                    b bVar46 = aVar.f2335d;
                    bVar46.f2372x = n(typedArray, index, bVar46.f2372x);
                    continue;
                case Place.TYPE_MOSQUE /* 62 */:
                    b bVar47 = aVar.f2335d;
                    bVar47.f2373y = typedArray.getDimensionPixelSize(index, bVar47.f2373y);
                    continue;
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                    b bVar48 = aVar.f2335d;
                    bVar48.f2374z = typedArray.getFloat(index, bVar48.f2374z);
                    continue;
                case 64:
                    c cVar2 = aVar.f2334c;
                    cVar2.f2377b = n(typedArray, index, cVar2.f2377b);
                    continue;
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                    if (typedArray.peekValue(index).type == 3) {
                        cVar = aVar.f2334c;
                        str = typedArray.getString(index);
                    } else {
                        cVar = aVar.f2334c;
                        str = q.a.f32842c[typedArray.getInteger(index, 0)];
                    }
                    cVar.f2378c = str;
                    continue;
                case Place.TYPE_MUSEUM /* 66 */:
                    aVar.f2334c.f2380e = typedArray.getInt(index, 0);
                    continue;
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    c cVar3 = aVar.f2334c;
                    cVar3.f2382g = typedArray.getFloat(index, cVar3.f2382g);
                    continue;
                case Place.TYPE_PAINTER /* 68 */:
                    C0022d c0022d4 = aVar.f2333b;
                    c0022d4.f2387e = typedArray.getFloat(index, c0022d4.f2387e);
                    continue;
                case Place.TYPE_PARK /* 69 */:
                    aVar.f2335d.Z = typedArray.getFloat(index, 1.0f);
                    continue;
                case Place.TYPE_PARKING /* 70 */:
                    aVar.f2335d.f2340a0 = typedArray.getFloat(index, 1.0f);
                    continue;
                case Place.TYPE_PET_STORE /* 71 */:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    continue;
                case Place.TYPE_PHARMACY /* 72 */:
                    b bVar49 = aVar.f2335d;
                    bVar49.f2342b0 = typedArray.getInt(index, bVar49.f2342b0);
                    continue;
                case Place.TYPE_PHYSIOTHERAPIST /* 73 */:
                    b bVar50 = aVar.f2335d;
                    bVar50.f2344c0 = typedArray.getDimensionPixelSize(index, bVar50.f2344c0);
                    continue;
                case Place.TYPE_PLACE_OF_WORSHIP /* 74 */:
                    aVar.f2335d.f2350f0 = typedArray.getString(index);
                    continue;
                case Place.TYPE_PLUMBER /* 75 */:
                    b bVar51 = aVar.f2335d;
                    bVar51.f2358j0 = typedArray.getBoolean(index, bVar51.f2358j0);
                    continue;
                case 76:
                    c cVar4 = aVar.f2334c;
                    cVar4.f2379d = typedArray.getInt(index, cVar4.f2379d);
                    continue;
                case Place.TYPE_POST_OFFICE /* 77 */:
                    aVar.f2335d.f2352g0 = typedArray.getString(index);
                    continue;
                case Place.TYPE_REAL_ESTATE_AGENCY /* 78 */:
                    C0022d c0022d5 = aVar.f2333b;
                    c0022d5.f2385c = typedArray.getInt(index, c0022d5.f2385c);
                    continue;
                case Place.TYPE_RESTAURANT /* 79 */:
                    c cVar5 = aVar.f2334c;
                    cVar5.f2381f = typedArray.getFloat(index, cVar5.f2381f);
                    continue;
                case Place.TYPE_ROOFING_CONTRACTOR /* 80 */:
                    b bVar52 = aVar.f2335d;
                    bVar52.f2354h0 = typedArray.getBoolean(index, bVar52.f2354h0);
                    continue;
                case Place.TYPE_RV_PARK /* 81 */:
                    b bVar53 = aVar.f2335d;
                    bVar53.f2356i0 = typedArray.getBoolean(index, bVar53.f2356i0);
                    continue;
                case Place.TYPE_SCHOOL /* 82 */:
                    sb2 = new StringBuilder();
                    str2 = "unused attribute 0x";
                    break;
                default:
                    sb2 = new StringBuilder();
                    str2 = "Unknown attribute 0x";
                    break;
            }
            sb2.append(str2);
            sb2.append(Integer.toHexString(index));
            sb2.append("   ");
            sb2.append(f2328e.get(index));
            Log.w("ConstraintSet", sb2.toString());
        }
    }

    public void c(ConstraintLayout constraintLayout) {
        d(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    void d(ConstraintLayout constraintLayout, boolean z10) {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.f2331c.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            if (!this.f2331c.containsKey(Integer.valueOf(id2))) {
                Log.w("ConstraintSet", "id unknown " + r.a.a(childAt));
            } else {
                if (this.f2330b && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id2 != -1) {
                    if (this.f2331c.containsKey(Integer.valueOf(id2))) {
                        hashSet.remove(Integer.valueOf(id2));
                        a aVar = (a) this.f2331c.get(Integer.valueOf(id2));
                        if (childAt instanceof Barrier) {
                            aVar.f2335d.f2346d0 = 1;
                        }
                        int i11 = aVar.f2335d.f2346d0;
                        if (i11 != -1 && i11 == 1) {
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id2);
                            barrier.setType(aVar.f2335d.f2342b0);
                            barrier.setMargin(aVar.f2335d.f2344c0);
                            barrier.setAllowsGoneWidget(aVar.f2335d.f2358j0);
                            b bVar = aVar.f2335d;
                            int[] iArr = bVar.f2348e0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = bVar.f2350f0;
                                if (str != null) {
                                    bVar.f2348e0 = i(barrier, str);
                                    barrier.setReferencedIds(aVar.f2335d.f2348e0);
                                }
                            }
                        }
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                        bVar2.a();
                        aVar.b(bVar2);
                        if (z10) {
                            androidx.constraintlayout.widget.a.c(childAt, aVar.f2337f);
                        }
                        childAt.setLayoutParams(bVar2);
                        C0022d c0022d = aVar.f2333b;
                        if (c0022d.f2385c == 0) {
                            childAt.setVisibility(c0022d.f2384b);
                        }
                        childAt.setAlpha(aVar.f2333b.f2386d);
                        childAt.setRotation(aVar.f2336e.f2390b);
                        childAt.setRotationX(aVar.f2336e.f2391c);
                        childAt.setRotationY(aVar.f2336e.f2392d);
                        childAt.setScaleX(aVar.f2336e.f2393e);
                        childAt.setScaleY(aVar.f2336e.f2394f);
                        if (!Float.isNaN(aVar.f2336e.f2395g)) {
                            childAt.setPivotX(aVar.f2336e.f2395g);
                        }
                        if (!Float.isNaN(aVar.f2336e.f2396h)) {
                            childAt.setPivotY(aVar.f2336e.f2396h);
                        }
                        childAt.setTranslationX(aVar.f2336e.f2397i);
                        childAt.setTranslationY(aVar.f2336e.f2398j);
                        childAt.setTranslationZ(aVar.f2336e.f2399k);
                        e eVar = aVar.f2336e;
                        if (eVar.f2400l) {
                            childAt.setElevation(eVar.f2401m);
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id2);
                    }
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            a aVar2 = (a) this.f2331c.get(num);
            int i12 = aVar2.f2335d.f2346d0;
            if (i12 != -1 && i12 == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                b bVar3 = aVar2.f2335d;
                int[] iArr2 = bVar3.f2348e0;
                if (iArr2 != null) {
                    barrier2.setReferencedIds(iArr2);
                } else {
                    String str2 = bVar3.f2350f0;
                    if (str2 != null) {
                        bVar3.f2348e0 = i(barrier2, str2);
                        barrier2.setReferencedIds(aVar2.f2335d.f2348e0);
                    }
                }
                barrier2.setType(aVar2.f2335d.f2342b0);
                barrier2.setMargin(aVar2.f2335d.f2344c0);
                ConstraintLayout.b generateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                barrier2.k();
                aVar2.b(generateDefaultLayoutParams);
                constraintLayout.addView(barrier2, generateDefaultLayoutParams);
            }
            if (aVar2.f2335d.f2339a) {
                View guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                ConstraintLayout.b generateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                aVar2.b(generateDefaultLayoutParams2);
                constraintLayout.addView(guideline, generateDefaultLayoutParams2);
            }
        }
    }

    public void e(int i10, int i11) {
        if (this.f2331c.containsKey(Integer.valueOf(i10))) {
            a aVar = (a) this.f2331c.get(Integer.valueOf(i10));
            switch (i11) {
                case 1:
                    b bVar = aVar.f2335d;
                    bVar.f2355i = -1;
                    bVar.f2353h = -1;
                    bVar.D = -1;
                    bVar.J = -1;
                    return;
                case 2:
                    b bVar2 = aVar.f2335d;
                    bVar2.f2359k = -1;
                    bVar2.f2357j = -1;
                    bVar2.E = -1;
                    bVar2.L = -1;
                    return;
                case 3:
                    b bVar3 = aVar.f2335d;
                    bVar3.f2361m = -1;
                    bVar3.f2360l = -1;
                    bVar3.F = -1;
                    bVar3.K = -1;
                    return;
                case 4:
                    b bVar4 = aVar.f2335d;
                    bVar4.f2362n = -1;
                    bVar4.f2363o = -1;
                    bVar4.G = -1;
                    bVar4.M = -1;
                    return;
                case 5:
                    aVar.f2335d.f2364p = -1;
                    return;
                case 6:
                    b bVar5 = aVar.f2335d;
                    bVar5.f2365q = -1;
                    bVar5.f2366r = -1;
                    bVar5.I = -1;
                    bVar5.O = -1;
                    return;
                case 7:
                    b bVar6 = aVar.f2335d;
                    bVar6.f2367s = -1;
                    bVar6.f2368t = -1;
                    bVar6.H = -1;
                    bVar6.N = -1;
                    return;
                default:
                    throw new IllegalArgumentException("unknown constraint");
            }
        }
    }

    public void f(Context context, int i10) {
        g((ConstraintLayout) LayoutInflater.from(context).inflate(i10, (ViewGroup) null));
    }

    public void g(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f2331c.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f2330b && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f2331c.containsKey(Integer.valueOf(id2))) {
                this.f2331c.put(Integer.valueOf(id2), new a());
            }
            a aVar = (a) this.f2331c.get(Integer.valueOf(id2));
            aVar.f2337f = androidx.constraintlayout.widget.a.a(this.f2329a, childAt);
            aVar.d(id2, bVar);
            aVar.f2333b.f2384b = childAt.getVisibility();
            aVar.f2333b.f2386d = childAt.getAlpha();
            aVar.f2336e.f2390b = childAt.getRotation();
            aVar.f2336e.f2391c = childAt.getRotationX();
            aVar.f2336e.f2392d = childAt.getRotationY();
            aVar.f2336e.f2393e = childAt.getScaleX();
            aVar.f2336e.f2394f = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != 0.0d || pivotY != 0.0d) {
                e eVar = aVar.f2336e;
                eVar.f2395g = pivotX;
                eVar.f2396h = pivotY;
            }
            aVar.f2336e.f2397i = childAt.getTranslationX();
            aVar.f2336e.f2398j = childAt.getTranslationY();
            aVar.f2336e.f2399k = childAt.getTranslationZ();
            e eVar2 = aVar.f2336e;
            if (eVar2.f2400l) {
                eVar2.f2401m = childAt.getElevation();
            }
            if (childAt instanceof Barrier) {
                Barrier barrier = (Barrier) childAt;
                aVar.f2335d.f2358j0 = barrier.l();
                aVar.f2335d.f2348e0 = barrier.getReferencedIds();
                aVar.f2335d.f2342b0 = barrier.getType();
                aVar.f2335d.f2344c0 = barrier.getMargin();
            }
        }
    }

    public void h(int i10, int i11, int i12, float f10) {
        b bVar = k(i10).f2335d;
        bVar.f2372x = i11;
        bVar.f2373y = i12;
        bVar.f2374z = f10;
    }

    public void l(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a j10 = j(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        j10.f2335d.f2339a = true;
                    }
                    this.f2331c.put(Integer.valueOf(j10.f2332a), j10);
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x017d, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m(Context context, XmlPullParser xmlPullParser) {
        try {
            int eventType = xmlPullParser.getEventType();
            a aVar = null;
            while (eventType != 1) {
                if (eventType != 0) {
                    char c10 = 3;
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        switch (name.hashCode()) {
                            case -2025855158:
                                if (name.equals("Layout")) {
                                    c10 = 5;
                                    break;
                                }
                                c10 = 65535;
                                break;
                            case -1984451626:
                                if (name.equals("Motion")) {
                                    c10 = 6;
                                    break;
                                }
                                c10 = 65535;
                                break;
                            case -1269513683:
                                if (name.equals("PropertySet")) {
                                    break;
                                }
                                c10 = 65535;
                                break;
                            case -1238332596:
                                if (name.equals("Transform")) {
                                    c10 = 4;
                                    break;
                                }
                                c10 = 65535;
                                break;
                            case -71750448:
                                if (name.equals("Guideline")) {
                                    c10 = 1;
                                    break;
                                }
                                c10 = 65535;
                                break;
                            case 1331510167:
                                if (name.equals("Barrier")) {
                                    c10 = 2;
                                    break;
                                }
                                c10 = 65535;
                                break;
                            case 1791837707:
                                if (name.equals("CustomAttribute")) {
                                    c10 = 7;
                                    break;
                                }
                                c10 = 65535;
                                break;
                            case 1803088381:
                                if (name.equals("Constraint")) {
                                    c10 = 0;
                                    break;
                                }
                                c10 = 65535;
                                break;
                            default:
                                c10 = 65535;
                                break;
                        }
                        switch (c10) {
                            case 0:
                                aVar = j(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                            case 1:
                                aVar = j(context, Xml.asAttributeSet(xmlPullParser));
                                b bVar = aVar.f2335d;
                                bVar.f2339a = true;
                                bVar.f2341b = true;
                                break;
                            case 2:
                                aVar = j(context, Xml.asAttributeSet(xmlPullParser));
                                aVar.f2335d.f2346d0 = 1;
                                break;
                            case 3:
                                if (aVar == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVar.f2333b.b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                            case 4:
                                if (aVar == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVar.f2336e.b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                            case 5:
                                if (aVar == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVar.f2335d.b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                            case 6:
                                if (aVar == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVar.f2334c.b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                            case 7:
                                if (aVar == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                androidx.constraintlayout.widget.a.b(context, xmlPullParser, aVar.f2337f);
                                break;
                        }
                    } else if (eventType != 3) {
                        continue;
                    } else {
                        String name2 = xmlPullParser.getName();
                        if ("ConstraintSet".equals(name2)) {
                            return;
                        }
                        if (name2.equalsIgnoreCase("Constraint")) {
                            this.f2331c.put(Integer.valueOf(aVar.f2332a), aVar);
                            aVar = null;
                        }
                    }
                } else {
                    xmlPullParser.getName();
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }
}
