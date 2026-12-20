package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.location.places.Place;
import com.google.common.primitives.Ints;
import com.medallia.digital.mobilesdk.o2;
import java.util.ArrayList;
import java.util.HashMap;
import t.d;
import t.e;
import u.b;

/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final boolean MEASURE = false;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-2.0.1";
    SparseArray<View> mChildrenByIds;
    private ArrayList<androidx.constraintlayout.widget.b> mConstraintHelpers;
    protected androidx.constraintlayout.widget.c mConstraintLayoutSpec;
    private d mConstraintSet;
    private int mConstraintSetId;
    private e mConstraintsChangedListener;
    private HashMap<String, Integer> mDesignIds;
    protected boolean mDirtyHierarchy;
    private int mLastMeasureHeight;
    int mLastMeasureHeightMode;
    int mLastMeasureHeightSize;
    private int mLastMeasureWidth;
    int mLastMeasureWidthMode;
    int mLastMeasureWidthSize;
    protected t.f mLayoutWidget;
    private int mMaxHeight;
    private int mMaxWidth;
    c mMeasurer;
    private s.e mMetrics;
    private int mMinHeight;
    private int mMinWidth;
    private int mOnMeasureHeightMeasureSpec;
    private int mOnMeasureWidthMeasureSpec;
    private int mOptimizationLevel;
    private SparseArray<t.e> mTempMapIdToWidget;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2236a;

        static {
            int[] iArr = new int[e.b.values().length];
            f2236a = iArr;
            try {
                iArr[e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2236a[e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2236a[e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2236a[e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static class b extends ViewGroup.MarginLayoutParams {
        public float A;
        public String B;
        float C;
        int D;
        public float E;
        public float F;
        public int G;
        public int H;
        public int I;
        public int J;
        public int K;
        public int L;
        public int M;
        public int N;
        public float O;
        public float P;
        public int Q;
        public int R;
        public int S;
        public boolean T;
        public boolean U;
        public String V;
        boolean W;
        boolean X;
        boolean Y;
        boolean Z;

        /* renamed from: a, reason: collision with root package name */
        public int f2237a;

        /* renamed from: a0, reason: collision with root package name */
        boolean f2238a0;

        /* renamed from: b, reason: collision with root package name */
        public int f2239b;

        /* renamed from: b0, reason: collision with root package name */
        boolean f2240b0;

        /* renamed from: c, reason: collision with root package name */
        public float f2241c;

        /* renamed from: c0, reason: collision with root package name */
        boolean f2242c0;

        /* renamed from: d, reason: collision with root package name */
        public int f2243d;

        /* renamed from: d0, reason: collision with root package name */
        int f2244d0;

        /* renamed from: e, reason: collision with root package name */
        public int f2245e;

        /* renamed from: e0, reason: collision with root package name */
        int f2246e0;

        /* renamed from: f, reason: collision with root package name */
        public int f2247f;

        /* renamed from: f0, reason: collision with root package name */
        int f2248f0;

        /* renamed from: g, reason: collision with root package name */
        public int f2249g;

        /* renamed from: g0, reason: collision with root package name */
        int f2250g0;

        /* renamed from: h, reason: collision with root package name */
        public int f2251h;

        /* renamed from: h0, reason: collision with root package name */
        int f2252h0;

        /* renamed from: i, reason: collision with root package name */
        public int f2253i;

        /* renamed from: i0, reason: collision with root package name */
        int f2254i0;

        /* renamed from: j, reason: collision with root package name */
        public int f2255j;

        /* renamed from: j0, reason: collision with root package name */
        float f2256j0;

        /* renamed from: k, reason: collision with root package name */
        public int f2257k;

        /* renamed from: k0, reason: collision with root package name */
        int f2258k0;

        /* renamed from: l, reason: collision with root package name */
        public int f2259l;

        /* renamed from: l0, reason: collision with root package name */
        int f2260l0;

        /* renamed from: m, reason: collision with root package name */
        public int f2261m;

        /* renamed from: m0, reason: collision with root package name */
        float f2262m0;

        /* renamed from: n, reason: collision with root package name */
        public int f2263n;

        /* renamed from: n0, reason: collision with root package name */
        t.e f2264n0;

        /* renamed from: o, reason: collision with root package name */
        public float f2265o;

        /* renamed from: o0, reason: collision with root package name */
        public boolean f2266o0;

        /* renamed from: p, reason: collision with root package name */
        public int f2267p;

        /* renamed from: q, reason: collision with root package name */
        public int f2268q;

        /* renamed from: r, reason: collision with root package name */
        public int f2269r;

        /* renamed from: s, reason: collision with root package name */
        public int f2270s;

        /* renamed from: t, reason: collision with root package name */
        public int f2271t;

        /* renamed from: u, reason: collision with root package name */
        public int f2272u;

        /* renamed from: v, reason: collision with root package name */
        public int f2273v;

        /* renamed from: w, reason: collision with root package name */
        public int f2274w;

        /* renamed from: x, reason: collision with root package name */
        public int f2275x;

        /* renamed from: y, reason: collision with root package name */
        public int f2276y;

        /* renamed from: z, reason: collision with root package name */
        public float f2277z;

        private static class a {

            /* renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f2278a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f2278a = sparseIntArray;
                sparseIntArray.append(g.K1, 8);
                sparseIntArray.append(g.L1, 9);
                sparseIntArray.append(g.N1, 10);
                sparseIntArray.append(g.O1, 11);
                sparseIntArray.append(g.U1, 12);
                sparseIntArray.append(g.T1, 13);
                sparseIntArray.append(g.f2512s1, 14);
                sparseIntArray.append(g.f2506r1, 15);
                sparseIntArray.append(g.f2494p1, 16);
                sparseIntArray.append(g.f2518t1, 2);
                sparseIntArray.append(g.f2530v1, 3);
                sparseIntArray.append(g.f2524u1, 4);
                sparseIntArray.append(g.f2417c2, 49);
                sparseIntArray.append(g.f2423d2, 50);
                sparseIntArray.append(g.f2554z1, 5);
                sparseIntArray.append(g.A1, 6);
                sparseIntArray.append(g.B1, 7);
                sparseIntArray.append(g.f2410b1, 1);
                sparseIntArray.append(g.P1, 17);
                sparseIntArray.append(g.Q1, 18);
                sparseIntArray.append(g.f2548y1, 19);
                sparseIntArray.append(g.f2542x1, 20);
                sparseIntArray.append(g.f2441g2, 21);
                sparseIntArray.append(g.f2459j2, 22);
                sparseIntArray.append(g.f2447h2, 23);
                sparseIntArray.append(g.f2429e2, 24);
                sparseIntArray.append(g.f2453i2, 25);
                sparseIntArray.append(g.f2435f2, 26);
                sparseIntArray.append(g.G1, 29);
                sparseIntArray.append(g.V1, 30);
                sparseIntArray.append(g.f2536w1, 44);
                sparseIntArray.append(g.I1, 45);
                sparseIntArray.append(g.X1, 46);
                sparseIntArray.append(g.H1, 47);
                sparseIntArray.append(g.W1, 48);
                sparseIntArray.append(g.f2482n1, 27);
                sparseIntArray.append(g.f2476m1, 28);
                sparseIntArray.append(g.Y1, 31);
                sparseIntArray.append(g.C1, 32);
                sparseIntArray.append(g.f2405a2, 33);
                sparseIntArray.append(g.Z1, 34);
                sparseIntArray.append(g.f2411b2, 35);
                sparseIntArray.append(g.E1, 36);
                sparseIntArray.append(g.D1, 37);
                sparseIntArray.append(g.F1, 38);
                sparseIntArray.append(g.J1, 39);
                sparseIntArray.append(g.S1, 40);
                sparseIntArray.append(g.M1, 41);
                sparseIntArray.append(g.f2500q1, 42);
                sparseIntArray.append(g.f2488o1, 43);
                sparseIntArray.append(g.R1, 51);
            }
        }

        public b(int i10, int i11) {
            super(i10, i11);
            this.f2237a = -1;
            this.f2239b = -1;
            this.f2241c = -1.0f;
            this.f2243d = -1;
            this.f2245e = -1;
            this.f2247f = -1;
            this.f2249g = -1;
            this.f2251h = -1;
            this.f2253i = -1;
            this.f2255j = -1;
            this.f2257k = -1;
            this.f2259l = -1;
            this.f2261m = -1;
            this.f2263n = 0;
            this.f2265o = 0.0f;
            this.f2267p = -1;
            this.f2268q = -1;
            this.f2269r = -1;
            this.f2270s = -1;
            this.f2271t = -1;
            this.f2272u = -1;
            this.f2273v = -1;
            this.f2274w = -1;
            this.f2275x = -1;
            this.f2276y = -1;
            this.f2277z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 0.0f;
            this.D = 1;
            this.E = -1.0f;
            this.F = -1.0f;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 0;
            this.O = 1.0f;
            this.P = 1.0f;
            this.Q = -1;
            this.R = -1;
            this.S = -1;
            this.T = false;
            this.U = false;
            this.V = null;
            this.W = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.X = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.Y = false;
            this.Z = false;
            this.f2238a0 = false;
            this.f2240b0 = false;
            this.f2242c0 = false;
            this.f2244d0 = -1;
            this.f2246e0 = -1;
            this.f2248f0 = -1;
            this.f2250g0 = -1;
            this.f2252h0 = -1;
            this.f2254i0 = -1;
            this.f2256j0 = 0.5f;
            this.f2264n0 = new t.e();
            this.f2266o0 = false;
        }

        public void a() {
            this.Z = false;
            this.W = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.X = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            int i10 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i10 == -2 && this.T) {
                this.W = false;
                if (this.I == 0) {
                    this.I = 1;
                }
            }
            int i11 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i11 == -2 && this.U) {
                this.X = false;
                if (this.J == 0) {
                    this.J = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.W = false;
                if (i10 == 0 && this.I == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.T = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.X = false;
                if (i11 == 0 && this.J == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.U = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                }
            }
            if (this.f2241c == -1.0f && this.f2237a == -1 && this.f2239b == -1) {
                return;
            }
            this.Z = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.W = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.X = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            if (!(this.f2264n0 instanceof t.g)) {
                this.f2264n0 = new t.g();
            }
            ((t.g) this.f2264n0).N0(this.S);
        }

        /* JADX WARN: Code restructure failed: missing block: B:49:0x00ca, code lost:
        
            if (r1 > 0) goto L73;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00cc, code lost:
        
            ((android.view.ViewGroup.MarginLayoutParams) r9).rightMargin = r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x00d9, code lost:
        
            if (r1 > 0) goto L73;
         */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00e0  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x00eb  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void resolveLayoutDirection(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            int i16 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i17 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i10);
            boolean z10 = false;
            boolean z11 = 1 == getLayoutDirection() ? ConstraintLayout.USE_CONSTRAINTS_HELPER : false;
            this.f2248f0 = -1;
            this.f2250g0 = -1;
            this.f2244d0 = -1;
            this.f2246e0 = -1;
            this.f2252h0 = this.f2271t;
            this.f2254i0 = this.f2273v;
            float f10 = this.f2277z;
            this.f2256j0 = f10;
            int i18 = this.f2237a;
            this.f2258k0 = i18;
            int i19 = this.f2239b;
            this.f2260l0 = i19;
            float f11 = this.f2241c;
            this.f2262m0 = f11;
            if (z11) {
                int i20 = this.f2267p;
                if (i20 != -1) {
                    this.f2248f0 = i20;
                } else {
                    int i21 = this.f2268q;
                    if (i21 != -1) {
                        this.f2250g0 = i21;
                    }
                    i12 = this.f2269r;
                    if (i12 != -1) {
                        this.f2246e0 = i12;
                        z10 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                    }
                    i13 = this.f2270s;
                    if (i13 != -1) {
                        this.f2244d0 = i13;
                        z10 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                    }
                    i14 = this.f2275x;
                    if (i14 != -1) {
                        this.f2254i0 = i14;
                    }
                    i15 = this.f2276y;
                    if (i15 != -1) {
                        this.f2252h0 = i15;
                    }
                    if (z10) {
                        this.f2256j0 = 1.0f - f10;
                    }
                    if (this.Z && this.S == 1) {
                        if (f11 == -1.0f) {
                            this.f2262m0 = 1.0f - f11;
                            this.f2258k0 = -1;
                            this.f2260l0 = -1;
                        } else {
                            if (i18 != -1) {
                                this.f2260l0 = i18;
                                this.f2258k0 = -1;
                            } else if (i19 != -1) {
                                this.f2258k0 = i19;
                                this.f2260l0 = -1;
                            }
                            this.f2262m0 = -1.0f;
                        }
                    }
                }
                z10 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                i12 = this.f2269r;
                if (i12 != -1) {
                }
                i13 = this.f2270s;
                if (i13 != -1) {
                }
                i14 = this.f2275x;
                if (i14 != -1) {
                }
                i15 = this.f2276y;
                if (i15 != -1) {
                }
                if (z10) {
                }
                if (this.Z) {
                    if (f11 == -1.0f) {
                    }
                }
            } else {
                int i22 = this.f2267p;
                if (i22 != -1) {
                    this.f2246e0 = i22;
                }
                int i23 = this.f2268q;
                if (i23 != -1) {
                    this.f2244d0 = i23;
                }
                int i24 = this.f2269r;
                if (i24 != -1) {
                    this.f2248f0 = i24;
                }
                int i25 = this.f2270s;
                if (i25 != -1) {
                    this.f2250g0 = i25;
                }
                int i26 = this.f2275x;
                if (i26 != -1) {
                    this.f2252h0 = i26;
                }
                int i27 = this.f2276y;
                if (i27 != -1) {
                    this.f2254i0 = i27;
                }
            }
            if (this.f2269r == -1 && this.f2270s == -1 && this.f2268q == -1 && this.f2267p == -1) {
                int i28 = this.f2247f;
                if (i28 == -1) {
                    int i29 = this.f2249g;
                    if (i29 != -1) {
                        this.f2250g0 = i29;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0) {
                        }
                    }
                    i11 = this.f2243d;
                    if (i11 == -1) {
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i16;
                }
                this.f2248f0 = i28;
                if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0) {
                }
                i11 = this.f2243d;
                if (i11 == -1) {
                    this.f2244d0 = i11;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i16 <= 0) {
                        return;
                    }
                } else {
                    int i30 = this.f2245e;
                    if (i30 == -1) {
                        return;
                    }
                    this.f2246e0 = i30;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i16 <= 0) {
                        return;
                    }
                }
                ((ViewGroup.MarginLayoutParams) this).leftMargin = i16;
            }
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            String str;
            int i10;
            float parseFloat;
            this.f2237a = -1;
            this.f2239b = -1;
            this.f2241c = -1.0f;
            this.f2243d = -1;
            this.f2245e = -1;
            this.f2247f = -1;
            this.f2249g = -1;
            this.f2251h = -1;
            this.f2253i = -1;
            this.f2255j = -1;
            this.f2257k = -1;
            this.f2259l = -1;
            this.f2261m = -1;
            this.f2263n = 0;
            this.f2265o = 0.0f;
            this.f2267p = -1;
            this.f2268q = -1;
            this.f2269r = -1;
            this.f2270s = -1;
            this.f2271t = -1;
            this.f2272u = -1;
            this.f2273v = -1;
            this.f2274w = -1;
            this.f2275x = -1;
            this.f2276y = -1;
            this.f2277z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 0.0f;
            this.D = 1;
            this.E = -1.0f;
            this.F = -1.0f;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 0;
            this.O = 1.0f;
            this.P = 1.0f;
            this.Q = -1;
            this.R = -1;
            this.S = -1;
            this.T = false;
            this.U = false;
            this.V = null;
            this.W = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.X = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.Y = false;
            this.Z = false;
            this.f2238a0 = false;
            this.f2240b0 = false;
            this.f2242c0 = false;
            this.f2244d0 = -1;
            this.f2246e0 = -1;
            this.f2248f0 = -1;
            this.f2250g0 = -1;
            this.f2252h0 = -1;
            this.f2254i0 = -1;
            this.f2256j0 = 0.5f;
            this.f2264n0 = new t.e();
            this.f2266o0 = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f2404a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = obtainStyledAttributes.getIndex(i11);
                int i12 = a.f2278a.get(index);
                switch (i12) {
                    case 1:
                        this.S = obtainStyledAttributes.getInt(index, this.S);
                        continue;
                    case 2:
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f2261m);
                        this.f2261m = resourceId;
                        if (resourceId == -1) {
                            this.f2261m = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 3:
                        this.f2263n = obtainStyledAttributes.getDimensionPixelSize(index, this.f2263n);
                        continue;
                    case 4:
                        float f10 = obtainStyledAttributes.getFloat(index, this.f2265o) % 360.0f;
                        this.f2265o = f10;
                        if (f10 < 0.0f) {
                            this.f2265o = (360.0f - f10) % 360.0f;
                            break;
                        } else {
                            continue;
                        }
                    case 5:
                        this.f2237a = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2237a);
                        continue;
                    case 6:
                        this.f2239b = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2239b);
                        continue;
                    case 7:
                        this.f2241c = obtainStyledAttributes.getFloat(index, this.f2241c);
                        continue;
                    case 8:
                        int resourceId2 = obtainStyledAttributes.getResourceId(index, this.f2243d);
                        this.f2243d = resourceId2;
                        if (resourceId2 == -1) {
                            this.f2243d = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 9:
                        int resourceId3 = obtainStyledAttributes.getResourceId(index, this.f2245e);
                        this.f2245e = resourceId3;
                        if (resourceId3 == -1) {
                            this.f2245e = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 10:
                        int resourceId4 = obtainStyledAttributes.getResourceId(index, this.f2247f);
                        this.f2247f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f2247f = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 11:
                        int resourceId5 = obtainStyledAttributes.getResourceId(index, this.f2249g);
                        this.f2249g = resourceId5;
                        if (resourceId5 == -1) {
                            this.f2249g = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 12:
                        int resourceId6 = obtainStyledAttributes.getResourceId(index, this.f2251h);
                        this.f2251h = resourceId6;
                        if (resourceId6 == -1) {
                            this.f2251h = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 13:
                        int resourceId7 = obtainStyledAttributes.getResourceId(index, this.f2253i);
                        this.f2253i = resourceId7;
                        if (resourceId7 == -1) {
                            this.f2253i = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 14:
                        int resourceId8 = obtainStyledAttributes.getResourceId(index, this.f2255j);
                        this.f2255j = resourceId8;
                        if (resourceId8 == -1) {
                            this.f2255j = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 15:
                        int resourceId9 = obtainStyledAttributes.getResourceId(index, this.f2257k);
                        this.f2257k = resourceId9;
                        if (resourceId9 == -1) {
                            this.f2257k = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 16:
                        int resourceId10 = obtainStyledAttributes.getResourceId(index, this.f2259l);
                        this.f2259l = resourceId10;
                        if (resourceId10 == -1) {
                            this.f2259l = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 17:
                        int resourceId11 = obtainStyledAttributes.getResourceId(index, this.f2267p);
                        this.f2267p = resourceId11;
                        if (resourceId11 == -1) {
                            this.f2267p = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 18:
                        int resourceId12 = obtainStyledAttributes.getResourceId(index, this.f2268q);
                        this.f2268q = resourceId12;
                        if (resourceId12 == -1) {
                            this.f2268q = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 19:
                        int resourceId13 = obtainStyledAttributes.getResourceId(index, this.f2269r);
                        this.f2269r = resourceId13;
                        if (resourceId13 == -1) {
                            this.f2269r = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 20:
                        int resourceId14 = obtainStyledAttributes.getResourceId(index, this.f2270s);
                        this.f2270s = resourceId14;
                        if (resourceId14 == -1) {
                            this.f2270s = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 21:
                        this.f2271t = obtainStyledAttributes.getDimensionPixelSize(index, this.f2271t);
                        continue;
                    case 22:
                        this.f2272u = obtainStyledAttributes.getDimensionPixelSize(index, this.f2272u);
                        continue;
                    case 23:
                        this.f2273v = obtainStyledAttributes.getDimensionPixelSize(index, this.f2273v);
                        continue;
                    case 24:
                        this.f2274w = obtainStyledAttributes.getDimensionPixelSize(index, this.f2274w);
                        continue;
                    case Place.TYPE_CLOTHING_STORE /* 25 */:
                        this.f2275x = obtainStyledAttributes.getDimensionPixelSize(index, this.f2275x);
                        continue;
                    case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                        this.f2276y = obtainStyledAttributes.getDimensionPixelSize(index, this.f2276y);
                        continue;
                    case Place.TYPE_COURTHOUSE /* 27 */:
                        this.T = obtainStyledAttributes.getBoolean(index, this.T);
                        continue;
                    case Place.TYPE_DENTIST /* 28 */:
                        this.U = obtainStyledAttributes.getBoolean(index, this.U);
                        continue;
                    case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                        this.f2277z = obtainStyledAttributes.getFloat(index, this.f2277z);
                        continue;
                    case Place.TYPE_DOCTOR /* 30 */:
                        this.A = obtainStyledAttributes.getFloat(index, this.A);
                        continue;
                    case Place.TYPE_ELECTRICIAN /* 31 */:
                        int i13 = obtainStyledAttributes.getInt(index, 0);
                        this.I = i13;
                        if (i13 == 1) {
                            str = "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.";
                            break;
                        } else {
                            break;
                        }
                    case 32:
                        int i14 = obtainStyledAttributes.getInt(index, 0);
                        this.J = i14;
                        if (i14 == 1) {
                            str = "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.";
                            break;
                        } else {
                            break;
                        }
                    case 33:
                        try {
                            this.K = obtainStyledAttributes.getDimensionPixelSize(index, this.K);
                            continue;
                        } catch (Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.K) == -2) {
                                this.K = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 34:
                        try {
                            this.M = obtainStyledAttributes.getDimensionPixelSize(index, this.M);
                            continue;
                        } catch (Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.M) == -2) {
                                this.M = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 35:
                        this.O = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.O));
                        this.I = 2;
                        continue;
                    case Place.TYPE_FIRE_STATION /* 36 */:
                        try {
                            this.L = obtainStyledAttributes.getDimensionPixelSize(index, this.L);
                            continue;
                        } catch (Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.L) == -2) {
                                this.L = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case Place.TYPE_FLORIST /* 37 */:
                        try {
                            this.N = obtainStyledAttributes.getDimensionPixelSize(index, this.N);
                            continue;
                        } catch (Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.N) == -2) {
                                this.N = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case Place.TYPE_FOOD /* 38 */:
                        this.P = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.P));
                        this.J = 2;
                        continue;
                    default:
                        switch (i12) {
                            case Place.TYPE_GYM /* 44 */:
                                String string = obtainStyledAttributes.getString(index);
                                this.B = string;
                                this.C = Float.NaN;
                                this.D = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int indexOf = this.B.indexOf(44);
                                    if (indexOf <= 0 || indexOf >= length - 1) {
                                        i10 = 0;
                                    } else {
                                        String substring = this.B.substring(0, indexOf);
                                        if (substring.equalsIgnoreCase("W")) {
                                            this.D = 0;
                                        } else if (substring.equalsIgnoreCase("H")) {
                                            this.D = 1;
                                        }
                                        i10 = indexOf + 1;
                                    }
                                    int indexOf2 = this.B.indexOf(58);
                                    if (indexOf2 >= 0 && indexOf2 < length - 1) {
                                        String substring2 = this.B.substring(i10, indexOf2);
                                        String substring3 = this.B.substring(indexOf2 + 1);
                                        if (substring2.length() > 0 && substring3.length() > 0) {
                                            try {
                                                float parseFloat2 = Float.parseFloat(substring2);
                                                float parseFloat3 = Float.parseFloat(substring3);
                                                parseFloat = (parseFloat2 > 0.0f && parseFloat3 > 0.0f) ? this.D == 1 ? Math.abs(parseFloat3 / parseFloat2) : Math.abs(parseFloat2 / parseFloat3) : parseFloat;
                                            } catch (NumberFormatException unused5) {
                                                break;
                                            }
                                        }
                                    } else {
                                        String substring4 = this.B.substring(i10);
                                        if (substring4.length() <= 0) {
                                            break;
                                        } else {
                                            parseFloat = Float.parseFloat(substring4);
                                        }
                                    }
                                    this.C = parseFloat;
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_HAIR_CARE /* 45 */:
                                this.E = obtainStyledAttributes.getFloat(index, this.E);
                                break;
                            case Place.TYPE_HARDWARE_STORE /* 46 */:
                                this.F = obtainStyledAttributes.getFloat(index, this.F);
                                break;
                            case Place.TYPE_HEALTH /* 47 */:
                                this.G = obtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.H = obtainStyledAttributes.getInt(index, 0);
                                break;
                            case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                                this.Q = obtainStyledAttributes.getDimensionPixelOffset(index, this.Q);
                                break;
                            case Place.TYPE_HOSPITAL /* 50 */:
                                this.R = obtainStyledAttributes.getDimensionPixelOffset(index, this.R);
                                break;
                            case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                                this.V = obtainStyledAttributes.getString(index);
                                continue;
                        }
                }
                Log.e(ConstraintLayout.TAG, str);
            }
            obtainStyledAttributes.recycle();
            a();
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2237a = -1;
            this.f2239b = -1;
            this.f2241c = -1.0f;
            this.f2243d = -1;
            this.f2245e = -1;
            this.f2247f = -1;
            this.f2249g = -1;
            this.f2251h = -1;
            this.f2253i = -1;
            this.f2255j = -1;
            this.f2257k = -1;
            this.f2259l = -1;
            this.f2261m = -1;
            this.f2263n = 0;
            this.f2265o = 0.0f;
            this.f2267p = -1;
            this.f2268q = -1;
            this.f2269r = -1;
            this.f2270s = -1;
            this.f2271t = -1;
            this.f2272u = -1;
            this.f2273v = -1;
            this.f2274w = -1;
            this.f2275x = -1;
            this.f2276y = -1;
            this.f2277z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 0.0f;
            this.D = 1;
            this.E = -1.0f;
            this.F = -1.0f;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 0;
            this.O = 1.0f;
            this.P = 1.0f;
            this.Q = -1;
            this.R = -1;
            this.S = -1;
            this.T = false;
            this.U = false;
            this.V = null;
            this.W = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.X = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.Y = false;
            this.Z = false;
            this.f2238a0 = false;
            this.f2240b0 = false;
            this.f2242c0 = false;
            this.f2244d0 = -1;
            this.f2246e0 = -1;
            this.f2248f0 = -1;
            this.f2250g0 = -1;
            this.f2252h0 = -1;
            this.f2254i0 = -1;
            this.f2256j0 = 0.5f;
            this.f2264n0 = new t.e();
            this.f2266o0 = false;
        }
    }

    class c implements b.InterfaceC0291b {

        /* renamed from: a, reason: collision with root package name */
        ConstraintLayout f2279a;

        /* renamed from: b, reason: collision with root package name */
        int f2280b;

        /* renamed from: c, reason: collision with root package name */
        int f2281c;

        /* renamed from: d, reason: collision with root package name */
        int f2282d;

        /* renamed from: e, reason: collision with root package name */
        int f2283e;

        /* renamed from: f, reason: collision with root package name */
        int f2284f;

        /* renamed from: g, reason: collision with root package name */
        int f2285g;

        public c(ConstraintLayout constraintLayout) {
            this.f2279a = constraintLayout;
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x01fb A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:105:0x0207  */
        /* JADX WARN: Removed duplicated region for block: B:107:0x020d  */
        /* JADX WARN: Removed duplicated region for block: B:110:0x01f0 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:112:0x01d6  */
        /* JADX WARN: Removed duplicated region for block: B:113:0x01c4  */
        /* JADX WARN: Removed duplicated region for block: B:114:0x01b2  */
        /* JADX WARN: Removed duplicated region for block: B:115:0x019c  */
        /* JADX WARN: Removed duplicated region for block: B:120:0x0133  */
        /* JADX WARN: Removed duplicated region for block: B:121:0x012e  */
        /* JADX WARN: Removed duplicated region for block: B:143:0x011d  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00b8  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x012c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0131  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0138  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0142  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x014d  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0158  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x016b A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:58:0x0223  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x022a  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x0238  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x023d  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x023a  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x0225  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x0191  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x01a8  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x01bf  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x01c9  */
        /* JADX WARN: Removed duplicated region for block: B:91:0x01d1  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x01db  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x01e3 A[ADDED_TO_REGION] */
        @Override // u.b.InterfaceC0291b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void a(t.e eVar, b.a aVar) {
            int i10;
            boolean z10;
            int i11;
            int makeMeasureSpec;
            boolean z11;
            boolean z12;
            boolean z13;
            int measuredWidth;
            int measuredHeight;
            int i12;
            int max;
            int i13;
            int max2;
            int i14;
            int measuredWidth2;
            int measuredHeight2;
            int baseline;
            int i15;
            boolean z14;
            int childMeasureSpec;
            int childMeasureSpec2;
            if (eVar == null) {
                return;
            }
            if (eVar.M() == 8 && !eVar.U()) {
                aVar.f34286e = 0;
                aVar.f34287f = 0;
                aVar.f34288g = 0;
                return;
            }
            e.b bVar = aVar.f34282a;
            e.b bVar2 = aVar.f34283b;
            int i16 = aVar.f34284c;
            int i17 = aVar.f34285d;
            int i18 = this.f2280b + this.f2281c;
            int i19 = this.f2282d;
            View view = (View) eVar.o();
            int[] iArr = a.f2236a;
            int i20 = iArr[bVar.ordinal()];
            if (i20 != 1) {
                if (i20 == 2) {
                    i10 = ViewGroup.getChildMeasureSpec(this.f2284f, i19, -2);
                    eVar.f34155h[2] = -2;
                } else if (i20 == 3) {
                    i10 = ViewGroup.getChildMeasureSpec(this.f2284f, i19 + eVar.x(), -1);
                    eVar.f34155h[2] = -1;
                } else if (i20 != 4) {
                    i10 = 0;
                } else {
                    i10 = ViewGroup.getChildMeasureSpec(this.f2284f, i19, -2);
                    boolean z15 = eVar.f34163l == 1 ? ConstraintLayout.USE_CONSTRAINTS_HELPER : false;
                    int[] iArr2 = eVar.f34155h;
                    iArr2[2] = 0;
                    if (aVar.f34291j) {
                        boolean z16 = (!z15 || iArr2[3] == 0 || iArr2[0] == eVar.N()) ? false : ConstraintLayout.USE_CONSTRAINTS_HELPER;
                        if (!z15 || z16) {
                            i10 = View.MeasureSpec.makeMeasureSpec(eVar.N(), Ints.MAX_POWER_OF_TWO);
                        }
                    }
                }
                z10 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                i11 = iArr[bVar2.ordinal()];
                if (i11 == 1) {
                    if (i11 != 2) {
                        if (i11 == 3) {
                            childMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f2285g, i18 + eVar.L(), -1);
                            eVar.f34155h[3] = -1;
                        } else {
                            if (i11 != 4) {
                                z11 = false;
                                makeMeasureSpec = 0;
                                e.b bVar3 = e.b.MATCH_CONSTRAINT;
                                boolean z17 = bVar != bVar3 ? ConstraintLayout.USE_CONSTRAINTS_HELPER : false;
                                boolean z18 = bVar2 != bVar3 ? ConstraintLayout.USE_CONSTRAINTS_HELPER : false;
                                e.b bVar4 = e.b.MATCH_PARENT;
                                boolean z19 = (bVar2 != bVar4 || bVar2 == e.b.FIXED) ? ConstraintLayout.USE_CONSTRAINTS_HELPER : false;
                                boolean z20 = (bVar != bVar4 || bVar == e.b.FIXED) ? ConstraintLayout.USE_CONSTRAINTS_HELPER : false;
                                z12 = (z17 || eVar.Q <= 0.0f) ? false : ConstraintLayout.USE_CONSTRAINTS_HELPER;
                                z13 = (z18 || eVar.Q <= 0.0f) ? false : ConstraintLayout.USE_CONSTRAINTS_HELPER;
                                b bVar5 = (b) view.getLayoutParams();
                                if (aVar.f34291j && z17 && eVar.f34163l == 0 && z18 && eVar.f34165m == 0) {
                                    measuredWidth2 = 0;
                                    measuredHeight2 = 0;
                                    baseline = 0;
                                    i15 = -1;
                                } else {
                                    view.measure(i10, makeMeasureSpec);
                                    measuredWidth = view.getMeasuredWidth();
                                    measuredHeight = view.getMeasuredHeight();
                                    int baseline2 = view.getBaseline();
                                    if (z10) {
                                        i12 = 0;
                                        int[] iArr3 = eVar.f34155h;
                                        iArr3[0] = 0;
                                        iArr3[2] = 0;
                                    } else {
                                        int[] iArr4 = eVar.f34155h;
                                        i12 = 0;
                                        iArr4[0] = measuredWidth;
                                        iArr4[2] = measuredHeight;
                                    }
                                    if (z11) {
                                        int[] iArr5 = eVar.f34155h;
                                        iArr5[1] = i12;
                                        iArr5[3] = i12;
                                    } else {
                                        int[] iArr6 = eVar.f34155h;
                                        iArr6[1] = measuredHeight;
                                        iArr6[3] = measuredWidth;
                                    }
                                    int i21 = eVar.f34169o;
                                    max = i21 <= 0 ? Math.max(i21, measuredWidth) : measuredWidth;
                                    i13 = eVar.f34171p;
                                    if (i13 > 0) {
                                        max = Math.min(i13, max);
                                    }
                                    int i22 = eVar.f34175r;
                                    max2 = i22 <= 0 ? Math.max(i22, measuredHeight) : measuredHeight;
                                    i14 = eVar.f34177s;
                                    if (i14 > 0) {
                                        max2 = Math.min(i14, max2);
                                    }
                                    if (!z12 && z19) {
                                        max = (int) ((max2 * eVar.Q) + 0.5f);
                                    } else if (z13 && z20) {
                                        max2 = (int) ((max / eVar.Q) + 0.5f);
                                    }
                                    if (measuredWidth == max || measuredHeight != max2) {
                                        if (measuredWidth != max) {
                                            i10 = View.MeasureSpec.makeMeasureSpec(max, Ints.MAX_POWER_OF_TWO);
                                        }
                                        if (measuredHeight != max2) {
                                            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max2, Ints.MAX_POWER_OF_TWO);
                                        }
                                        view.measure(i10, makeMeasureSpec);
                                        measuredWidth2 = view.getMeasuredWidth();
                                        measuredHeight2 = view.getMeasuredHeight();
                                        baseline = view.getBaseline();
                                    } else {
                                        measuredWidth2 = max;
                                        measuredHeight2 = max2;
                                        baseline = baseline2;
                                    }
                                    i15 = -1;
                                }
                                boolean z21 = baseline == i15 ? ConstraintLayout.USE_CONSTRAINTS_HELPER : false;
                                aVar.f34290i = (measuredWidth2 == aVar.f34284c || measuredHeight2 != aVar.f34285d) ? ConstraintLayout.USE_CONSTRAINTS_HELPER : false;
                                z14 = !bVar5.Y ? ConstraintLayout.USE_CONSTRAINTS_HELPER : z21;
                                if (z14 && baseline != -1 && eVar.l() != baseline) {
                                    aVar.f34290i = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                                }
                                aVar.f34286e = measuredWidth2;
                                aVar.f34287f = measuredHeight2;
                                aVar.f34289h = z14;
                                aVar.f34288g = baseline;
                            }
                            childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f2285g, i18, -2);
                            boolean z22 = eVar.f34165m == 1 ? ConstraintLayout.USE_CONSTRAINTS_HELPER : false;
                            int[] iArr7 = eVar.f34155h;
                            iArr7[3] = 0;
                            if (aVar.f34291j) {
                                boolean z23 = (!z22 || iArr7[2] == 0 || iArr7[1] == eVar.t()) ? false : ConstraintLayout.USE_CONSTRAINTS_HELPER;
                                if (!z22 || z23) {
                                    childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.t(), Ints.MAX_POWER_OF_TWO);
                                }
                            }
                        }
                        makeMeasureSpec = childMeasureSpec2;
                    } else {
                        childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f2285g, i18, -2);
                        eVar.f34155h[3] = -2;
                    }
                    makeMeasureSpec = childMeasureSpec;
                    z11 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                    e.b bVar32 = e.b.MATCH_CONSTRAINT;
                    if (bVar != bVar32) {
                    }
                    if (bVar2 != bVar32) {
                    }
                    e.b bVar42 = e.b.MATCH_PARENT;
                    if (bVar2 != bVar42) {
                    }
                    if (bVar != bVar42) {
                    }
                    if (z17) {
                    }
                    if (z18) {
                    }
                    b bVar52 = (b) view.getLayoutParams();
                    if (aVar.f34291j) {
                    }
                    view.measure(i10, makeMeasureSpec);
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    int baseline22 = view.getBaseline();
                    if (z10) {
                    }
                    if (z11) {
                    }
                    int i212 = eVar.f34169o;
                    if (i212 <= 0) {
                    }
                    i13 = eVar.f34171p;
                    if (i13 > 0) {
                    }
                    int i222 = eVar.f34175r;
                    if (i222 <= 0) {
                    }
                    i14 = eVar.f34177s;
                    if (i14 > 0) {
                    }
                    if (!z12) {
                    }
                    if (z13) {
                        max2 = (int) ((max / eVar.Q) + 0.5f);
                    }
                    if (measuredWidth == max) {
                    }
                    if (measuredWidth != max) {
                    }
                    if (measuredHeight != max2) {
                    }
                    view.measure(i10, makeMeasureSpec);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    i15 = -1;
                    if (baseline == i15) {
                    }
                    aVar.f34290i = (measuredWidth2 == aVar.f34284c || measuredHeight2 != aVar.f34285d) ? ConstraintLayout.USE_CONSTRAINTS_HELPER : false;
                    if (!bVar52.Y) {
                    }
                    if (z14) {
                        aVar.f34290i = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                    }
                    aVar.f34286e = measuredWidth2;
                    aVar.f34287f = measuredHeight2;
                    aVar.f34289h = z14;
                    aVar.f34288g = baseline;
                }
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17, Ints.MAX_POWER_OF_TWO);
                eVar.f34155h[3] = i17;
                z11 = false;
                e.b bVar322 = e.b.MATCH_CONSTRAINT;
                if (bVar != bVar322) {
                }
                if (bVar2 != bVar322) {
                }
                e.b bVar422 = e.b.MATCH_PARENT;
                if (bVar2 != bVar422) {
                }
                if (bVar != bVar422) {
                }
                if (z17) {
                }
                if (z18) {
                }
                b bVar522 = (b) view.getLayoutParams();
                if (aVar.f34291j) {
                }
                view.measure(i10, makeMeasureSpec);
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                int baseline222 = view.getBaseline();
                if (z10) {
                }
                if (z11) {
                }
                int i2122 = eVar.f34169o;
                if (i2122 <= 0) {
                }
                i13 = eVar.f34171p;
                if (i13 > 0) {
                }
                int i2222 = eVar.f34175r;
                if (i2222 <= 0) {
                }
                i14 = eVar.f34177s;
                if (i14 > 0) {
                }
                if (!z12) {
                }
                if (z13) {
                }
                if (measuredWidth == max) {
                }
                if (measuredWidth != max) {
                }
                if (measuredHeight != max2) {
                }
                view.measure(i10, makeMeasureSpec);
                measuredWidth2 = view.getMeasuredWidth();
                measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                i15 = -1;
                if (baseline == i15) {
                }
                aVar.f34290i = (measuredWidth2 == aVar.f34284c || measuredHeight2 != aVar.f34285d) ? ConstraintLayout.USE_CONSTRAINTS_HELPER : false;
                if (!bVar522.Y) {
                }
                if (z14) {
                }
                aVar.f34286e = measuredWidth2;
                aVar.f34287f = measuredHeight2;
                aVar.f34289h = z14;
                aVar.f34288g = baseline;
            }
            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i16, Ints.MAX_POWER_OF_TWO);
            eVar.f34155h[2] = i16;
            i10 = makeMeasureSpec2;
            z10 = false;
            i11 = iArr[bVar2.ordinal()];
            if (i11 == 1) {
            }
            z11 = false;
            e.b bVar3222 = e.b.MATCH_CONSTRAINT;
            if (bVar != bVar3222) {
            }
            if (bVar2 != bVar3222) {
            }
            e.b bVar4222 = e.b.MATCH_PARENT;
            if (bVar2 != bVar4222) {
            }
            if (bVar != bVar4222) {
            }
            if (z17) {
            }
            if (z18) {
            }
            b bVar5222 = (b) view.getLayoutParams();
            if (aVar.f34291j) {
            }
            view.measure(i10, makeMeasureSpec);
            measuredWidth = view.getMeasuredWidth();
            measuredHeight = view.getMeasuredHeight();
            int baseline2222 = view.getBaseline();
            if (z10) {
            }
            if (z11) {
            }
            int i21222 = eVar.f34169o;
            if (i21222 <= 0) {
            }
            i13 = eVar.f34171p;
            if (i13 > 0) {
            }
            int i22222 = eVar.f34175r;
            if (i22222 <= 0) {
            }
            i14 = eVar.f34177s;
            if (i14 > 0) {
            }
            if (!z12) {
            }
            if (z13) {
            }
            if (measuredWidth == max) {
            }
            if (measuredWidth != max) {
            }
            if (measuredHeight != max2) {
            }
            view.measure(i10, makeMeasureSpec);
            measuredWidth2 = view.getMeasuredWidth();
            measuredHeight2 = view.getMeasuredHeight();
            baseline = view.getBaseline();
            i15 = -1;
            if (baseline == i15) {
            }
            aVar.f34290i = (measuredWidth2 == aVar.f34284c || measuredHeight2 != aVar.f34285d) ? ConstraintLayout.USE_CONSTRAINTS_HELPER : false;
            if (!bVar5222.Y) {
            }
            if (z14) {
            }
            aVar.f34286e = measuredWidth2;
            aVar.f34287f = measuredHeight2;
            aVar.f34289h = z14;
            aVar.f34288g = baseline;
        }

        @Override // u.b.InterfaceC0291b
        public final void b() {
            int childCount = this.f2279a.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                this.f2279a.getChildAt(i10);
            }
            int size = this.f2279a.mConstraintHelpers.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    ((androidx.constraintlayout.widget.b) this.f2279a.mConstraintHelpers.get(i11)).h(this.f2279a);
                }
            }
        }

        public void c(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f2280b = i12;
            this.f2281c = i13;
            this.f2282d = i14;
            this.f2283e = i15;
            this.f2284f = i10;
            this.f2285g = i11;
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new t.f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.mMaxHeight = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mOptimizationLevel = 263;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new c(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        b(attributeSet, 0, 0);
    }

    private final t.e a(int i10) {
        if (i10 == 0) {
            return this.mLayoutWidget;
        }
        View view = this.mChildrenByIds.get(i10);
        if (view == null && (view = findViewById(i10)) != null && view != this && view.getParent() == this) {
            onViewAdded(view);
        }
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        return ((b) view.getLayoutParams()).f2264n0;
    }

    private void b(AttributeSet attributeSet, int i10, int i11) {
        this.mLayoutWidget.Z(this);
        this.mLayoutWidget.b1(this.mMeasurer);
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, g.f2404a1, i10, i11);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = obtainStyledAttributes.getIndex(i12);
                if (index == g.f2428e1) {
                    this.mMinWidth = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == g.f2434f1) {
                    this.mMinHeight = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == g.f2416c1) {
                    this.mMaxWidth = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == g.f2422d1) {
                    this.mMaxHeight = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == g.f2465k2) {
                    this.mOptimizationLevel = obtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == g.f2470l1) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            parseLayoutDescription(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.mConstraintLayoutSpec = null;
                        }
                    }
                } else if (index == g.f2458j1) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        d dVar = new d();
                        this.mConstraintSet = dVar;
                        dVar.l(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.mLayoutWidget.c1(this.mOptimizationLevel);
    }

    private void c() {
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
    }

    private void d() {
        boolean isInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            t.e viewWidget = getViewWidget(getChildAt(i10));
            if (viewWidget != null) {
                viewWidget.W();
            }
        }
        if (isInEditMode) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                    int indexOf = resourceName.indexOf(47);
                    if (indexOf != -1) {
                        resourceName = resourceName.substring(indexOf + 1);
                    }
                    a(childAt.getId()).a0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.mConstraintSetId != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                getChildAt(i12).getId();
            }
        }
        d dVar = this.mConstraintSet;
        if (dVar != null) {
            dVar.d(this, USE_CONSTRAINTS_HELPER);
        }
        this.mLayoutWidget.I0();
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i13 = 0; i13 < size; i13++) {
                this.mConstraintHelpers.get(i13).j(this);
            }
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            getChildAt(i14);
        }
        this.mTempMapIdToWidget.clear();
        this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
        this.mTempMapIdToWidget.put(getId(), this.mLayoutWidget);
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt2 = getChildAt(i15);
            this.mTempMapIdToWidget.put(childAt2.getId(), getViewWidget(childAt2));
        }
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt3 = getChildAt(i16);
            t.e viewWidget2 = getViewWidget(childAt3);
            if (viewWidget2 != null) {
                b bVar = (b) childAt3.getLayoutParams();
                this.mLayoutWidget.c(viewWidget2);
                applyConstraintsFromLayoutParams(isInEditMode, childAt3, viewWidget2, bVar, this.mTempMapIdToWidget);
            }
        }
    }

    private boolean e() {
        int childCount = getChildCount();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= childCount) {
                break;
            }
            if (getChildAt(i10).isLayoutRequested()) {
                z10 = USE_CONSTRAINTS_HELPER;
                break;
            }
            i10++;
        }
        if (z10) {
            d();
        }
        return z10;
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int max2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return max2 > 0 ? max2 : max;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void applyConstraintsFromLayoutParams(boolean z10, View view, t.e eVar, b bVar, SparseArray<t.e> sparseArray) {
        float f10;
        t.e eVar2;
        d.b bVar2;
        d.b bVar3;
        int i10;
        t.e eVar3;
        t.e eVar4;
        d.b bVar4;
        int i11;
        t.e eVar5;
        d.b bVar5;
        int i12;
        t.e eVar6;
        d.b bVar6;
        d.b bVar7;
        int i13;
        int i14;
        t.e eVar7;
        int i15;
        t.e eVar8;
        d.b bVar8;
        int i16;
        int i17;
        t.e eVar9;
        d.b bVar9;
        int i18;
        float f11;
        float f12;
        int i19;
        bVar.a();
        bVar.f2266o0 = false;
        eVar.z0(view.getVisibility());
        if (bVar.f2240b0) {
            eVar.m0(USE_CONSTRAINTS_HELPER);
            eVar.z0(8);
        }
        eVar.Z(view);
        if (view instanceof androidx.constraintlayout.widget.b) {
            ((androidx.constraintlayout.widget.b) view).f(eVar, this.mLayoutWidget.W0());
        }
        if (bVar.Z) {
            t.g gVar = (t.g) eVar;
            int i20 = bVar.f2258k0;
            int i21 = bVar.f2260l0;
            float f13 = bVar.f2262m0;
            if (f13 != -1.0f) {
                gVar.M0(f13);
                return;
            } else if (i20 != -1) {
                gVar.K0(i20);
                return;
            } else {
                if (i21 != -1) {
                    gVar.L0(i21);
                    return;
                }
                return;
            }
        }
        int i22 = bVar.f2244d0;
        int i23 = bVar.f2246e0;
        int i24 = bVar.f2248f0;
        int i25 = bVar.f2250g0;
        int i26 = bVar.f2252h0;
        int i27 = bVar.f2254i0;
        float f14 = bVar.f2256j0;
        int i28 = bVar.f2261m;
        if (i28 != -1) {
            t.e eVar10 = sparseArray.get(i28);
            if (eVar10 != null) {
                eVar.i(eVar10, bVar.f2265o, bVar.f2263n);
            }
        } else if (i22 != -1) {
            eVar2 = sparseArray.get(i22);
            if (eVar2 != null) {
                bVar3 = d.b.LEFT;
                eVar3 = eVar;
                bVar2 = bVar3;
                f10 = f14;
                i10 = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
                eVar3.R(bVar2, eVar2, bVar3, i10, i26);
                if (i24 != -1) {
                    eVar4 = sparseArray.get(i24);
                    if (eVar4 != null) {
                        bVar5 = d.b.RIGHT;
                        bVar4 = d.b.LEFT;
                        i11 = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
                        eVar5 = eVar;
                        eVar5.R(bVar5, eVar4, bVar4, i11, i27);
                    }
                    i12 = bVar.f2251h;
                    if (i12 == -1) {
                        eVar6 = sparseArray.get(i12);
                        if (eVar6 != null) {
                            bVar7 = d.b.TOP;
                            i13 = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
                            i14 = bVar.f2272u;
                            eVar7 = eVar;
                            bVar6 = bVar7;
                            eVar7.R(bVar6, eVar6, bVar7, i13, i14);
                        }
                        i15 = bVar.f2255j;
                        if (i15 == -1) {
                            eVar8 = sparseArray.get(i15);
                            if (eVar8 != null) {
                                bVar9 = d.b.BOTTOM;
                                bVar8 = d.b.TOP;
                                i16 = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
                                i17 = bVar.f2274w;
                                eVar9 = eVar;
                                eVar9.R(bVar9, eVar8, bVar8, i16, i17);
                            }
                            i18 = bVar.f2259l;
                            if (i18 != -1) {
                                View view2 = this.mChildrenByIds.get(i18);
                                t.e eVar11 = sparseArray.get(bVar.f2259l);
                                if (eVar11 != null && view2 != null && (view2.getLayoutParams() instanceof b)) {
                                    b bVar10 = (b) view2.getLayoutParams();
                                    bVar.Y = USE_CONSTRAINTS_HELPER;
                                    bVar10.Y = USE_CONSTRAINTS_HELPER;
                                    d.b bVar11 = d.b.BASELINE;
                                    eVar.k(bVar11).a(eVar11.k(bVar11), 0, -1, USE_CONSTRAINTS_HELPER);
                                    eVar.d0(USE_CONSTRAINTS_HELPER);
                                    bVar10.f2264n0.d0(USE_CONSTRAINTS_HELPER);
                                    eVar.k(d.b.TOP).k();
                                    eVar.k(d.b.BOTTOM).k();
                                }
                            }
                            f11 = f10;
                            if (f11 >= 0.0f) {
                                eVar.f0(f11);
                            }
                            f12 = bVar.A;
                            if (f12 >= 0.0f) {
                                eVar.t0(f12);
                            }
                        } else {
                            int i29 = bVar.f2257k;
                            if (i29 != -1 && (eVar8 = sparseArray.get(i29)) != null) {
                                bVar8 = d.b.BOTTOM;
                                i16 = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
                                i17 = bVar.f2274w;
                                eVar9 = eVar;
                                bVar9 = bVar8;
                                eVar9.R(bVar9, eVar8, bVar8, i16, i17);
                            }
                            i18 = bVar.f2259l;
                            if (i18 != -1) {
                            }
                            f11 = f10;
                            if (f11 >= 0.0f) {
                            }
                            f12 = bVar.A;
                            if (f12 >= 0.0f) {
                            }
                        }
                    } else {
                        int i30 = bVar.f2253i;
                        if (i30 != -1 && (eVar6 = sparseArray.get(i30)) != null) {
                            bVar6 = d.b.TOP;
                            bVar7 = d.b.BOTTOM;
                            i13 = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
                            i14 = bVar.f2272u;
                            eVar7 = eVar;
                            eVar7.R(bVar6, eVar6, bVar7, i13, i14);
                        }
                        i15 = bVar.f2255j;
                        if (i15 == -1) {
                        }
                    }
                } else {
                    if (i25 != -1 && (eVar4 = sparseArray.get(i25)) != null) {
                        bVar4 = d.b.RIGHT;
                        i11 = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
                        eVar5 = eVar;
                        bVar5 = bVar4;
                        eVar5.R(bVar5, eVar4, bVar4, i11, i27);
                    }
                    i12 = bVar.f2251h;
                    if (i12 == -1) {
                    }
                }
            } else {
                f10 = f14;
                if (i24 != -1) {
                }
            }
        } else {
            f10 = f14;
            if (i23 != -1 && (eVar2 = sparseArray.get(i23)) != null) {
                bVar2 = d.b.LEFT;
                bVar3 = d.b.RIGHT;
                i10 = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
                eVar3 = eVar;
                eVar3.R(bVar2, eVar2, bVar3, i10, i26);
            }
            if (i24 != -1) {
            }
        }
        if (z10 && ((i19 = bVar.Q) != -1 || bVar.R != -1)) {
            eVar.r0(i19, bVar.R);
        }
        if (bVar.W) {
            eVar.i0(e.b.FIXED);
            eVar.A0(((ViewGroup.MarginLayoutParams) bVar).width);
            if (((ViewGroup.MarginLayoutParams) bVar).width == -2) {
                eVar.i0(e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar).width == -1) {
            eVar.i0(bVar.T ? e.b.MATCH_CONSTRAINT : e.b.MATCH_PARENT);
            eVar.k(d.b.LEFT).f34126e = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            eVar.k(d.b.RIGHT).f34126e = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        } else {
            eVar.i0(e.b.MATCH_CONSTRAINT);
            eVar.A0(0);
        }
        if (bVar.X) {
            eVar.w0(e.b.FIXED);
            eVar.e0(((ViewGroup.MarginLayoutParams) bVar).height);
            if (((ViewGroup.MarginLayoutParams) bVar).height == -2) {
                eVar.w0(e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar).height == -1) {
            eVar.w0(bVar.U ? e.b.MATCH_CONSTRAINT : e.b.MATCH_PARENT);
            eVar.k(d.b.TOP).f34126e = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            eVar.k(d.b.BOTTOM).f34126e = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        } else {
            eVar.w0(e.b.MATCH_CONSTRAINT);
            eVar.e0(0);
        }
        eVar.b0(bVar.B);
        eVar.k0(bVar.E);
        eVar.y0(bVar.F);
        eVar.g0(bVar.G);
        eVar.u0(bVar.H);
        eVar.j0(bVar.I, bVar.K, bVar.M, bVar.O);
        eVar.x0(bVar.J, bVar.L, bVar.N, bVar.P);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<androidx.constraintlayout.widget.b> arrayList = this.mConstraintHelpers;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                this.mConstraintHelpers.get(i10).i(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i12 = (int) ((parseInt / 1080.0f) * width);
                        int i13 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f10 = i12;
                        float f11 = i13;
                        float f12 = i12 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f10, f11, f12, f11, paint);
                        float parseInt4 = i13 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f12, f11, f12, parseInt4, paint);
                        canvas.drawLine(f12, parseInt4, f10, parseInt4, paint);
                        canvas.drawLine(f10, parseInt4, f10, f11, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f10, f11, f12, parseInt4, paint);
                        canvas.drawLine(f10, parseInt4, f12, f11, paint);
                    }
                }
            }
        }
    }

    public void fillMetrics(s.e eVar) {
        this.mLayoutWidget.Q0(eVar);
    }

    @Override // android.view.View
    public void forceLayout() {
        c();
        super.forceLayout();
    }

    public Object getDesignInformation(int i10, Object obj) {
        if (i10 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> hashMap = this.mDesignIds;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return null;
        }
        return this.mDesignIds.get(str);
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.S0();
    }

    public View getViewById(int i10) {
        return this.mChildrenByIds.get(i10);
    }

    public final t.e getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        return ((b) view.getLayoutParams()).f2264n0;
    }

    protected boolean isRtl() {
        if ((getContext().getApplicationInfo().flags & 4194304) == 0 || 1 != getLayoutDirection()) {
            return false;
        }
        return USE_CONSTRAINTS_HELPER;
    }

    public void loadLayoutDescription(int i10) {
        if (i10 != 0) {
            try {
                this.mConstraintLayoutSpec = new androidx.constraintlayout.widget.c(getContext(), this, i10);
                return;
            } catch (Resources.NotFoundException unused) {
            }
        }
        this.mConstraintLayoutSpec = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            b bVar = (b) childAt.getLayoutParams();
            t.e eVar = bVar.f2264n0;
            if ((childAt.getVisibility() != 8 || bVar.Z || bVar.f2238a0 || bVar.f2242c0 || isInEditMode) && !bVar.f2240b0) {
                int O = eVar.O();
                int P = eVar.P();
                childAt.layout(O, P, eVar.N() + O, eVar.t() + P);
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                this.mConstraintHelpers.get(i15).g(this);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        this.mOnMeasureWidthMeasureSpec = i10;
        this.mOnMeasureHeightMeasureSpec = i11;
        this.mLayoutWidget.d1(isRtl());
        if (this.mDirtyHierarchy) {
            this.mDirtyHierarchy = false;
            if (e()) {
                this.mLayoutWidget.f1();
            }
        }
        resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, i10, i11);
        resolveMeasuredDimension(i10, i11, this.mLayoutWidget.N(), this.mLayoutWidget.t(), this.mLayoutWidget.X0(), this.mLayoutWidget.V0());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        t.e viewWidget = getViewWidget(view);
        if ((view instanceof Guideline) && !(viewWidget instanceof t.g)) {
            b bVar = (b) view.getLayoutParams();
            t.g gVar = new t.g();
            bVar.f2264n0 = gVar;
            bVar.Z = USE_CONSTRAINTS_HELPER;
            gVar.N0(bVar.S);
        }
        if (view instanceof androidx.constraintlayout.widget.b) {
            androidx.constraintlayout.widget.b bVar2 = (androidx.constraintlayout.widget.b) view;
            bVar2.k();
            ((b) view.getLayoutParams()).f2238a0 = USE_CONSTRAINTS_HELPER;
            if (!this.mConstraintHelpers.contains(bVar2)) {
                this.mConstraintHelpers.add(bVar2);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mChildrenByIds.remove(view.getId());
        this.mLayoutWidget.H0(getViewWidget(view));
        this.mConstraintHelpers.remove(view);
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
    }

    protected void parseLayoutDescription(int i10) {
        this.mConstraintLayoutSpec = new androidx.constraintlayout.widget.c(getContext(), this, i10);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        c();
        super.requestLayout();
    }

    protected void resolveMeasuredDimension(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        c cVar = this.mMeasurer;
        int i14 = cVar.f2283e;
        int resolveSizeAndState = View.resolveSizeAndState(i12 + cVar.f2282d, i10, 0);
        int resolveSizeAndState2 = View.resolveSizeAndState(i13 + i14, i11, 0) & 16777215;
        int min = Math.min(this.mMaxWidth, resolveSizeAndState & 16777215);
        int min2 = Math.min(this.mMaxHeight, resolveSizeAndState2);
        if (z10) {
            min |= 16777216;
        }
        if (z11) {
            min2 |= 16777216;
        }
        setMeasuredDimension(min, min2);
        this.mLastMeasureWidth = min;
        this.mLastMeasureHeight = min2;
    }

    protected void resolveSystem(t.f fVar, int i10, int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int max = Math.max(0, getPaddingTop());
        int max2 = Math.max(0, getPaddingBottom());
        int i13 = max + max2;
        int paddingWidth = getPaddingWidth();
        this.mMeasurer.c(i11, i12, max, max2, paddingWidth, i13);
        int max3 = Math.max(0, getPaddingStart());
        int max4 = Math.max(0, getPaddingEnd());
        int max5 = (max3 > 0 || max4 > 0) ? isRtl() ? max4 : max3 : Math.max(0, getPaddingLeft());
        int i14 = size - paddingWidth;
        int i15 = size2 - i13;
        setSelfDimensionBehaviour(fVar, mode, i14, mode2, i15);
        fVar.Y0(i10, mode, i14, mode2, i15, this.mLastMeasureWidth, this.mLastMeasureHeight, max5, max);
    }

    public void setConstraintSet(d dVar) {
        this.mConstraintSet = dVar;
    }

    public void setDesignInformation(int i10, Object obj, Object obj2) {
        if (i10 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.mDesignIds == null) {
                this.mDesignIds = new HashMap<>();
            }
            String str = (String) obj;
            int indexOf = str.indexOf(o2.f23978c);
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            this.mDesignIds.put(str, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    @Override // android.view.View
    public void setId(int i10) {
        this.mChildrenByIds.remove(getId());
        super.setId(i10);
        this.mChildrenByIds.put(getId(), this);
    }

    public void setMaxHeight(int i10) {
        if (i10 == this.mMaxHeight) {
            return;
        }
        this.mMaxHeight = i10;
        requestLayout();
    }

    public void setMaxWidth(int i10) {
        if (i10 == this.mMaxWidth) {
            return;
        }
        this.mMaxWidth = i10;
        requestLayout();
    }

    public void setMinHeight(int i10) {
        if (i10 == this.mMinHeight) {
            return;
        }
        this.mMinHeight = i10;
        requestLayout();
    }

    public void setMinWidth(int i10) {
        if (i10 == this.mMinWidth) {
            return;
        }
        this.mMinWidth = i10;
        requestLayout();
    }

    public void setOnConstraintsChanged(e eVar) {
        androidx.constraintlayout.widget.c cVar = this.mConstraintLayoutSpec;
        if (cVar != null) {
            cVar.c(eVar);
        }
    }

    public void setOptimizationLevel(int i10) {
        this.mOptimizationLevel = i10;
        this.mLayoutWidget.c1(i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0045, code lost:
    
        if (r3 == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        r12 = java.lang.Math.max(0, r7.mMinHeight);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
    
        if (r3 == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0025, code lost:
    
        if (r3 == 0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0027, code lost:
    
        r10 = java.lang.Math.max(0, r7.mMinWidth);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0030, code lost:
    
        if (r3 == 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void setSelfDimensionBehaviour(t.f fVar, int i10, int i11, int i12, int i13) {
        e.b bVar;
        c cVar = this.mMeasurer;
        int i14 = cVar.f2283e;
        int i15 = cVar.f2282d;
        e.b bVar2 = e.b.FIXED;
        int childCount = getChildCount();
        if (i10 != Integer.MIN_VALUE) {
            if (i10 == 0) {
                bVar = e.b.WRAP_CONTENT;
            } else if (i10 != 1073741824) {
                bVar = bVar2;
            } else {
                i11 = Math.min(this.mMaxWidth - i15, i11);
                bVar = bVar2;
            }
            i11 = 0;
        } else {
            bVar = e.b.WRAP_CONTENT;
        }
        if (i12 != Integer.MIN_VALUE) {
            if (i12 == 0) {
                bVar2 = e.b.WRAP_CONTENT;
            } else if (i12 == 1073741824) {
                i13 = Math.min(this.mMaxHeight - i14, i13);
            }
            i13 = 0;
        } else {
            bVar2 = e.b.WRAP_CONTENT;
        }
        if (i11 != fVar.N() || i13 != fVar.t()) {
            fVar.U0();
        }
        fVar.B0(0);
        fVar.C0(0);
        fVar.o0(this.mMaxWidth - i15);
        fVar.n0(this.mMaxHeight - i14);
        fVar.q0(0);
        fVar.p0(0);
        fVar.i0(bVar);
        fVar.A0(i11);
        fVar.w0(bVar2);
        fVar.e0(i13);
        fVar.q0(this.mMinWidth - i15);
        fVar.p0(this.mMinHeight - i14);
    }

    public void setState(int i10, int i11, int i12) {
        androidx.constraintlayout.widget.c cVar = this.mConstraintLayoutSpec;
        if (cVar != null) {
            cVar.d(i10, i11, i12);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new t.f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.mMaxHeight = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mOptimizationLevel = 263;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new c(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        b(attributeSet, i10, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public b generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    @Override // android.view.ViewGroup
    public b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }
}
