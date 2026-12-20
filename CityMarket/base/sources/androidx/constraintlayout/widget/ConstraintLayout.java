package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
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
import androidx.annotation.NonNull;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;
import androidx.constraintlayout.solver.widgets.analyzer.j;
import androidx.constraintlayout.solver.widgets.h;
import com.appsflyer.attribution.RequestError;
import com.huawei.hms.api.ConnectionResult;
import com.medallia.digital.mobilesdk.W0;
import io.flutter.Build;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import okhttp3.internal.http2.Http2Connection;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f14300p = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray<View> f14301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<androidx.constraintlayout.widget.b> f14302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.constraintlayout.solver.widgets.d f14303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14307g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f14308h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14309i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.constraintlayout.widget.c f14310j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p176l0.a f14311k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14312l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HashMap<String, Integer> f14313m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final SparseArray<ConstraintWidget> f14314n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final c f14315o;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14316a;

        static {
            int[] iArr = new int[ConstraintWidget.DimensionBehaviour.values().length];
            f14316a = iArr;
            try {
                iArr[ConstraintWidget.DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14316a[ConstraintWidget.DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14316a[ConstraintWidget.DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14316a[ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static class b extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public float f14317A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public String f14318B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public final int f14319C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public float f14320D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public float f14321E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public int f14322F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public int f14323G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f14324H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public int f14325I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public int f14326J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public int f14327K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public int f14328L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public int f14329M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public float f14330N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public float f14331O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public int f14332P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public int f14333Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public int f14334R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public boolean f14335S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public boolean f14336T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public String f14337U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public boolean f14338V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public boolean f14339W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public boolean f14340X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public boolean f14341Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public boolean f14342Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14343a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public boolean f14344a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14345b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f14346b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f14347c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f14348c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f14349d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f14350d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f14351e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public int f14352e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f14353f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public int f14354f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f14355g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public int f14356g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f14357h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public float f14358h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f14359i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public int f14360i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f14361j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public int f14362j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f14363k;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public float f14364k0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f14365l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public ConstraintWidget f14366l0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f14367m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f14368n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float f14369o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f14370p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f14371q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f14372r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f14373s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final int f14374t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f14375u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final int f14376v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f14377w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f14378x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f14379y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f14380z;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f14381a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f14381a = sparseIntArray;
                sparseIntArray.append(63, 8);
                sparseIntArray.append(64, 9);
                sparseIntArray.append(66, 10);
                sparseIntArray.append(67, 11);
                sparseIntArray.append(73, 12);
                sparseIntArray.append(72, 13);
                sparseIntArray.append(45, 14);
                sparseIntArray.append(44, 15);
                sparseIntArray.append(42, 16);
                sparseIntArray.append(46, 2);
                sparseIntArray.append(48, 3);
                sparseIntArray.append(47, 4);
                sparseIntArray.append(81, 49);
                sparseIntArray.append(82, 50);
                sparseIntArray.append(52, 5);
                sparseIntArray.append(53, 6);
                sparseIntArray.append(54, 7);
                sparseIntArray.append(0, 1);
                sparseIntArray.append(68, 17);
                sparseIntArray.append(69, 18);
                sparseIntArray.append(51, 19);
                sparseIntArray.append(50, 20);
                sparseIntArray.append(85, 21);
                sparseIntArray.append(88, 22);
                sparseIntArray.append(86, 23);
                sparseIntArray.append(83, 24);
                sparseIntArray.append(87, 25);
                sparseIntArray.append(84, 26);
                sparseIntArray.append(59, 29);
                sparseIntArray.append(74, 30);
                sparseIntArray.append(49, 44);
                sparseIntArray.append(61, 45);
                sparseIntArray.append(76, 46);
                sparseIntArray.append(60, 47);
                sparseIntArray.append(75, 48);
                sparseIntArray.append(40, 27);
                sparseIntArray.append(39, 28);
                sparseIntArray.append(77, 31);
                sparseIntArray.append(55, 32);
                sparseIntArray.append(79, 33);
                sparseIntArray.append(78, 34);
                sparseIntArray.append(80, 35);
                sparseIntArray.append(57, 36);
                sparseIntArray.append(56, 37);
                sparseIntArray.append(58, 38);
                sparseIntArray.append(62, 39);
                sparseIntArray.append(71, 40);
                sparseIntArray.append(65, 41);
                sparseIntArray.append(43, 42);
                sparseIntArray.append(41, 43);
                sparseIntArray.append(70, 51);
            }

            private a() {
            }
        }

        public b(int i10, int i11) {
            super(i10, i11);
            this.f14343a = -1;
            this.f14345b = -1;
            this.f14347c = -1.0f;
            this.f14349d = -1;
            this.f14351e = -1;
            this.f14353f = -1;
            this.f14355g = -1;
            this.f14357h = -1;
            this.f14359i = -1;
            this.f14361j = -1;
            this.f14363k = -1;
            this.f14365l = -1;
            this.f14367m = -1;
            this.f14368n = 0;
            this.f14369o = 0.0f;
            this.f14370p = -1;
            this.f14371q = -1;
            this.f14372r = -1;
            this.f14373s = -1;
            this.f14374t = -1;
            this.f14375u = -1;
            this.f14376v = -1;
            this.f14377w = -1;
            this.f14378x = -1;
            this.f14379y = -1;
            this.f14380z = 0.5f;
            this.f14317A = 0.5f;
            this.f14318B = null;
            this.f14319C = 1;
            this.f14320D = -1.0f;
            this.f14321E = -1.0f;
            this.f14322F = 0;
            this.f14323G = 0;
            this.f14324H = 0;
            this.f14325I = 0;
            this.f14326J = 0;
            this.f14327K = 0;
            this.f14328L = 0;
            this.f14329M = 0;
            this.f14330N = 1.0f;
            this.f14331O = 1.0f;
            this.f14332P = -1;
            this.f14333Q = -1;
            this.f14334R = -1;
            this.f14335S = false;
            this.f14336T = false;
            this.f14337U = null;
            this.f14338V = true;
            this.f14339W = true;
            this.f14340X = false;
            this.f14341Y = false;
            this.f14342Z = false;
            this.f14344a0 = false;
            this.f14346b0 = -1;
            this.f14348c0 = -1;
            this.f14350d0 = -1;
            this.f14352e0 = -1;
            this.f14354f0 = -1;
            this.f14356g0 = -1;
            this.f14358h0 = 0.5f;
            this.f14366l0 = new ConstraintWidget();
        }

        public b(Context context, AttributeSet attributeSet) {
            int i10;
            super(context, attributeSet);
            this.f14343a = -1;
            this.f14345b = -1;
            this.f14347c = -1.0f;
            this.f14349d = -1;
            this.f14351e = -1;
            this.f14353f = -1;
            this.f14355g = -1;
            this.f14357h = -1;
            this.f14359i = -1;
            this.f14361j = -1;
            this.f14363k = -1;
            this.f14365l = -1;
            this.f14367m = -1;
            this.f14368n = 0;
            this.f14369o = 0.0f;
            this.f14370p = -1;
            this.f14371q = -1;
            this.f14372r = -1;
            this.f14373s = -1;
            this.f14374t = -1;
            this.f14375u = -1;
            this.f14376v = -1;
            this.f14377w = -1;
            this.f14378x = -1;
            this.f14379y = -1;
            this.f14380z = 0.5f;
            this.f14317A = 0.5f;
            this.f14318B = null;
            this.f14319C = 1;
            this.f14320D = -1.0f;
            this.f14321E = -1.0f;
            this.f14322F = 0;
            this.f14323G = 0;
            this.f14324H = 0;
            this.f14325I = 0;
            this.f14326J = 0;
            this.f14327K = 0;
            this.f14328L = 0;
            this.f14329M = 0;
            this.f14330N = 1.0f;
            this.f14331O = 1.0f;
            this.f14332P = -1;
            this.f14333Q = -1;
            this.f14334R = -1;
            this.f14335S = false;
            this.f14336T = false;
            this.f14337U = null;
            this.f14338V = true;
            this.f14339W = true;
            this.f14340X = false;
            this.f14341Y = false;
            this.f14342Z = false;
            this.f14344a0 = false;
            this.f14346b0 = -1;
            this.f14348c0 = -1;
            this.f14350d0 = -1;
            this.f14352e0 = -1;
            this.f14354f0 = -1;
            this.f14356g0 = -1;
            this.f14358h0 = 0.5f;
            this.f14366l0 = new ConstraintWidget();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p176l0.d.f33015b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                int i12 = a.f14381a.get(index);
                switch (i12) {
                    case 1:
                        this.f14334R = typedArrayObtainStyledAttributes.getInt(index, this.f14334R);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f14367m);
                        this.f14367m = resourceId;
                        if (resourceId == -1) {
                            this.f14367m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f14368n = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14368n);
                        break;
                    case 4:
                        float f10 = typedArrayObtainStyledAttributes.getFloat(index, this.f14369o) % 360.0f;
                        this.f14369o = f10;
                        if (f10 < 0.0f) {
                            this.f14369o = (360.0f - f10) % 360.0f;
                        }
                        break;
                    case 5:
                        this.f14343a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14343a);
                        break;
                    case 6:
                        this.f14345b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14345b);
                        break;
                    case 7:
                        this.f14347c = typedArrayObtainStyledAttributes.getFloat(index, this.f14347c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14349d);
                        this.f14349d = resourceId2;
                        if (resourceId2 == -1) {
                            this.f14349d = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14351e);
                        this.f14351e = resourceId3;
                        if (resourceId3 == -1) {
                            this.f14351e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14353f);
                        this.f14353f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f14353f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14355g);
                        this.f14355g = resourceId5;
                        if (resourceId5 == -1) {
                            this.f14355g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14357h);
                        this.f14357h = resourceId6;
                        if (resourceId6 == -1) {
                            this.f14357h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14359i);
                        this.f14359i = resourceId7;
                        if (resourceId7 == -1) {
                            this.f14359i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14361j);
                        this.f14361j = resourceId8;
                        if (resourceId8 == -1) {
                            this.f14361j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14363k);
                        this.f14363k = resourceId9;
                        if (resourceId9 == -1) {
                            this.f14363k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14365l);
                        this.f14365l = resourceId10;
                        if (resourceId10 == -1) {
                            this.f14365l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14370p);
                        this.f14370p = resourceId11;
                        if (resourceId11 == -1) {
                            this.f14370p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14371q);
                        this.f14371q = resourceId12;
                        if (resourceId12 == -1) {
                            this.f14371q = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14372r);
                        this.f14372r = resourceId13;
                        if (resourceId13 == -1) {
                            this.f14372r = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14373s);
                        this.f14373s = resourceId14;
                        if (resourceId14 == -1) {
                            this.f14373s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.f14374t = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14374t);
                        break;
                    case Build.API_LEVELS.API_22 /* 22 */:
                        this.f14375u = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14375u);
                        break;
                    case Build.API_LEVELS.API_23 /* 23 */:
                        this.f14376v = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14376v);
                        break;
                    case 24:
                        this.f14377w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14377w);
                        break;
                    case 25:
                        this.f14378x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14378x);
                        break;
                    case 26:
                        this.f14379y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14379y);
                        break;
                    case 27:
                        this.f14335S = typedArrayObtainStyledAttributes.getBoolean(index, this.f14335S);
                        break;
                    case 28:
                        this.f14336T = typedArrayObtainStyledAttributes.getBoolean(index, this.f14336T);
                        break;
                    case 29:
                        this.f14380z = typedArrayObtainStyledAttributes.getFloat(index, this.f14380z);
                        break;
                    case 30:
                        this.f14317A = typedArrayObtainStyledAttributes.getFloat(index, this.f14317A);
                        break;
                    case 31:
                        int i13 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f14324H = i13;
                        if (i13 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        }
                        break;
                    case 32:
                        int i14 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f14325I = i14;
                        if (i14 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        }
                        break;
                    case Build.API_LEVELS.API_33 /* 33 */:
                        try {
                            this.f14326J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14326J);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f14326J) == -2) {
                                this.f14326J = -2;
                            }
                        }
                        break;
                    case Build.API_LEVELS.API_34 /* 34 */:
                        try {
                            this.f14328L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14328L);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f14328L) == -2) {
                                this.f14328L = -2;
                            }
                        }
                        break;
                    case 35:
                        this.f14330N = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f14330N));
                        this.f14324H = 2;
                        break;
                    case Build.API_LEVELS.API_36 /* 36 */:
                        try {
                            this.f14327K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14327K);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f14327K) == -2) {
                                this.f14327K = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.f14329M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14329M);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f14329M) == -2) {
                                this.f14329M = -2;
                            }
                        }
                        break;
                    case 38:
                        this.f14331O = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f14331O));
                        this.f14325I = 2;
                        break;
                    default:
                        switch (i12) {
                            case 44:
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                this.f14318B = string;
                                this.f14319C = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int iIndexOf = this.f14318B.indexOf(44);
                                    if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                                        i10 = 0;
                                    } else {
                                        String strSubstring = this.f14318B.substring(0, iIndexOf);
                                        if (strSubstring.equalsIgnoreCase("W")) {
                                            this.f14319C = 0;
                                        } else if (strSubstring.equalsIgnoreCase("H")) {
                                            this.f14319C = 1;
                                        }
                                        i10 = iIndexOf + 1;
                                    }
                                    int iIndexOf2 = this.f14318B.indexOf(58);
                                    if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                                        String strSubstring2 = this.f14318B.substring(i10);
                                        if (strSubstring2.length() > 0) {
                                            Float.parseFloat(strSubstring2);
                                        }
                                    } else {
                                        String strSubstring3 = this.f14318B.substring(i10, iIndexOf2);
                                        String strSubstring4 = this.f14318B.substring(iIndexOf2 + 1);
                                        if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                                            try {
                                                float f11 = Float.parseFloat(strSubstring3);
                                                float f12 = Float.parseFloat(strSubstring4);
                                                if (f11 > 0.0f && f12 > 0.0f) {
                                                    if (this.f14319C == 1) {
                                                        Math.abs(f12 / f11);
                                                    } else {
                                                        Math.abs(f11 / f12);
                                                    }
                                                }
                                            } catch (NumberFormatException unused5) {
                                            }
                                        }
                                    }
                                }
                                break;
                            case 45:
                                this.f14320D = typedArrayObtainStyledAttributes.getFloat(index, this.f14320D);
                                break;
                            case 46:
                                this.f14321E = typedArrayObtainStyledAttributes.getFloat(index, this.f14321E);
                                break;
                            case 47:
                                this.f14322F = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.f14323G = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.f14332P = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14332P);
                                break;
                            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                this.f14333Q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14333Q);
                                break;
                            case 51:
                                this.f14337U = typedArrayObtainStyledAttributes.getString(index);
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            a();
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f14343a = -1;
            this.f14345b = -1;
            this.f14347c = -1.0f;
            this.f14349d = -1;
            this.f14351e = -1;
            this.f14353f = -1;
            this.f14355g = -1;
            this.f14357h = -1;
            this.f14359i = -1;
            this.f14361j = -1;
            this.f14363k = -1;
            this.f14365l = -1;
            this.f14367m = -1;
            this.f14368n = 0;
            this.f14369o = 0.0f;
            this.f14370p = -1;
            this.f14371q = -1;
            this.f14372r = -1;
            this.f14373s = -1;
            this.f14374t = -1;
            this.f14375u = -1;
            this.f14376v = -1;
            this.f14377w = -1;
            this.f14378x = -1;
            this.f14379y = -1;
            this.f14380z = 0.5f;
            this.f14317A = 0.5f;
            this.f14318B = null;
            this.f14319C = 1;
            this.f14320D = -1.0f;
            this.f14321E = -1.0f;
            this.f14322F = 0;
            this.f14323G = 0;
            this.f14324H = 0;
            this.f14325I = 0;
            this.f14326J = 0;
            this.f14327K = 0;
            this.f14328L = 0;
            this.f14329M = 0;
            this.f14330N = 1.0f;
            this.f14331O = 1.0f;
            this.f14332P = -1;
            this.f14333Q = -1;
            this.f14334R = -1;
            this.f14335S = false;
            this.f14336T = false;
            this.f14337U = null;
            this.f14338V = true;
            this.f14339W = true;
            this.f14340X = false;
            this.f14341Y = false;
            this.f14342Z = false;
            this.f14344a0 = false;
            this.f14346b0 = -1;
            this.f14348c0 = -1;
            this.f14350d0 = -1;
            this.f14352e0 = -1;
            this.f14354f0 = -1;
            this.f14356g0 = -1;
            this.f14358h0 = 0.5f;
            this.f14366l0 = new ConstraintWidget();
        }

        public b(b bVar) {
            super((ViewGroup.MarginLayoutParams) bVar);
            this.f14343a = -1;
            this.f14345b = -1;
            this.f14347c = -1.0f;
            this.f14349d = -1;
            this.f14351e = -1;
            this.f14353f = -1;
            this.f14355g = -1;
            this.f14357h = -1;
            this.f14359i = -1;
            this.f14361j = -1;
            this.f14363k = -1;
            this.f14365l = -1;
            this.f14367m = -1;
            this.f14368n = 0;
            this.f14369o = 0.0f;
            this.f14370p = -1;
            this.f14371q = -1;
            this.f14372r = -1;
            this.f14373s = -1;
            this.f14374t = -1;
            this.f14375u = -1;
            this.f14376v = -1;
            this.f14377w = -1;
            this.f14378x = -1;
            this.f14379y = -1;
            this.f14380z = 0.5f;
            this.f14317A = 0.5f;
            this.f14318B = null;
            this.f14319C = 1;
            this.f14320D = -1.0f;
            this.f14321E = -1.0f;
            this.f14322F = 0;
            this.f14323G = 0;
            this.f14324H = 0;
            this.f14325I = 0;
            this.f14326J = 0;
            this.f14327K = 0;
            this.f14328L = 0;
            this.f14329M = 0;
            this.f14330N = 1.0f;
            this.f14331O = 1.0f;
            this.f14332P = -1;
            this.f14333Q = -1;
            this.f14334R = -1;
            this.f14335S = false;
            this.f14336T = false;
            this.f14337U = null;
            this.f14338V = true;
            this.f14339W = true;
            this.f14340X = false;
            this.f14341Y = false;
            this.f14342Z = false;
            this.f14344a0 = false;
            this.f14346b0 = -1;
            this.f14348c0 = -1;
            this.f14350d0 = -1;
            this.f14352e0 = -1;
            this.f14354f0 = -1;
            this.f14356g0 = -1;
            this.f14358h0 = 0.5f;
            this.f14366l0 = new ConstraintWidget();
            this.f14343a = bVar.f14343a;
            this.f14345b = bVar.f14345b;
            this.f14347c = bVar.f14347c;
            this.f14349d = bVar.f14349d;
            this.f14351e = bVar.f14351e;
            this.f14353f = bVar.f14353f;
            this.f14355g = bVar.f14355g;
            this.f14357h = bVar.f14357h;
            this.f14359i = bVar.f14359i;
            this.f14361j = bVar.f14361j;
            this.f14363k = bVar.f14363k;
            this.f14365l = bVar.f14365l;
            this.f14367m = bVar.f14367m;
            this.f14368n = bVar.f14368n;
            this.f14369o = bVar.f14369o;
            this.f14370p = bVar.f14370p;
            this.f14371q = bVar.f14371q;
            this.f14372r = bVar.f14372r;
            this.f14373s = bVar.f14373s;
            this.f14374t = bVar.f14374t;
            this.f14375u = bVar.f14375u;
            this.f14376v = bVar.f14376v;
            this.f14377w = bVar.f14377w;
            this.f14378x = bVar.f14378x;
            this.f14379y = bVar.f14379y;
            this.f14380z = bVar.f14380z;
            this.f14317A = bVar.f14317A;
            this.f14318B = bVar.f14318B;
            this.f14319C = bVar.f14319C;
            this.f14320D = bVar.f14320D;
            this.f14321E = bVar.f14321E;
            this.f14322F = bVar.f14322F;
            this.f14323G = bVar.f14323G;
            this.f14335S = bVar.f14335S;
            this.f14336T = bVar.f14336T;
            this.f14324H = bVar.f14324H;
            this.f14325I = bVar.f14325I;
            this.f14326J = bVar.f14326J;
            this.f14328L = bVar.f14328L;
            this.f14327K = bVar.f14327K;
            this.f14329M = bVar.f14329M;
            this.f14330N = bVar.f14330N;
            this.f14331O = bVar.f14331O;
            this.f14332P = bVar.f14332P;
            this.f14333Q = bVar.f14333Q;
            this.f14334R = bVar.f14334R;
            this.f14338V = bVar.f14338V;
            this.f14339W = bVar.f14339W;
            this.f14340X = bVar.f14340X;
            this.f14341Y = bVar.f14341Y;
            this.f14346b0 = bVar.f14346b0;
            this.f14348c0 = bVar.f14348c0;
            this.f14350d0 = bVar.f14350d0;
            this.f14352e0 = bVar.f14352e0;
            this.f14354f0 = bVar.f14354f0;
            this.f14356g0 = bVar.f14356g0;
            this.f14358h0 = bVar.f14358h0;
            this.f14337U = bVar.f14337U;
            this.f14366l0 = bVar.f14366l0;
        }

        public final void a() {
            this.f14341Y = false;
            this.f14338V = true;
            this.f14339W = true;
            int i10 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i10 == -2 && this.f14335S) {
                this.f14338V = false;
                if (this.f14324H == 0) {
                    this.f14324H = 1;
                }
            }
            int i11 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i11 == -2 && this.f14336T) {
                this.f14339W = false;
                if (this.f14325I == 0) {
                    this.f14325I = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.f14338V = false;
                if (i10 == 0 && this.f14324H == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f14335S = true;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.f14339W = false;
                if (i11 == 0 && this.f14325I == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f14336T = true;
                }
            }
            if (this.f14347c == -1.0f && this.f14343a == -1 && this.f14345b == -1) {
                return;
            }
            this.f14341Y = true;
            this.f14338V = true;
            this.f14339W = true;
            if (!(this.f14366l0 instanceof androidx.constraintlayout.solver.widgets.f)) {
                this.f14366l0 = new androidx.constraintlayout.solver.widgets.f();
            }
            ((androidx.constraintlayout.solver.widgets.f) this.f14366l0).C(this.f14334R);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0048  */
        /* JADX WARN: Code duplicated, block: B:20:0x004f  */
        /* JADX WARN: Code duplicated, block: B:23:0x0056  */
        /* JADX WARN: Code duplicated, block: B:26:0x005c  */
        /* JADX WARN: Code duplicated, block: B:29:0x0062  */
        /* JADX WARN: Code duplicated, block: B:36:0x0074  */
        /* JADX WARN: Code duplicated, block: B:37:0x007c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:38:0x007e  */
        /* JADX WARN: Code duplicated, block: B:39:0x0085 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:40:0x0087  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @TargetApi(17)
        public final void resolveLayoutDirection(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i16 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i10);
            boolean z10 = false;
            boolean z11 = 1 == getLayoutDirection();
            this.f14350d0 = -1;
            this.f14352e0 = -1;
            this.f14346b0 = -1;
            this.f14348c0 = -1;
            this.f14354f0 = this.f14374t;
            this.f14356g0 = this.f14376v;
            float f10 = this.f14380z;
            this.f14358h0 = f10;
            int i17 = this.f14343a;
            this.f14360i0 = i17;
            int i18 = this.f14345b;
            this.f14362j0 = i18;
            float f11 = this.f14347c;
            this.f14364k0 = f11;
            if (z11) {
                int i19 = this.f14370p;
                if (i19 != -1) {
                    this.f14350d0 = i19;
                } else {
                    int i20 = this.f14371q;
                    if (i20 != -1) {
                        this.f14352e0 = i20;
                    } else {
                        i11 = this.f14372r;
                        if (i11 != -1) {
                            this.f14348c0 = i11;
                            z10 = true;
                        }
                        i12 = this.f14373s;
                        if (i12 != -1) {
                            this.f14346b0 = i12;
                            z10 = true;
                        }
                        i13 = this.f14378x;
                        if (i13 != -1) {
                            this.f14356g0 = i13;
                        }
                        i14 = this.f14379y;
                        if (i14 != -1) {
                            this.f14354f0 = i14;
                        }
                        if (z10) {
                            this.f14358h0 = 1.0f - f10;
                        }
                        if (this.f14341Y && this.f14334R == 1) {
                            if (f11 != -1.0f) {
                                this.f14364k0 = 1.0f - f11;
                                this.f14360i0 = -1;
                                this.f14362j0 = -1;
                            } else if (i17 != -1) {
                                this.f14362j0 = i17;
                                this.f14360i0 = -1;
                                this.f14364k0 = -1.0f;
                            } else if (i18 != -1) {
                                this.f14360i0 = i18;
                                this.f14362j0 = -1;
                                this.f14364k0 = -1.0f;
                            }
                        }
                    }
                }
                z10 = true;
                i11 = this.f14372r;
                if (i11 != -1) {
                    this.f14348c0 = i11;
                    z10 = true;
                }
                i12 = this.f14373s;
                if (i12 != -1) {
                    this.f14346b0 = i12;
                    z10 = true;
                }
                i13 = this.f14378x;
                if (i13 != -1) {
                    this.f14356g0 = i13;
                }
                i14 = this.f14379y;
                if (i14 != -1) {
                    this.f14354f0 = i14;
                }
                if (z10) {
                    this.f14358h0 = 1.0f - f10;
                }
                if (this.f14341Y) {
                    if (f11 != -1.0f) {
                        this.f14364k0 = 1.0f - f11;
                        this.f14360i0 = -1;
                        this.f14362j0 = -1;
                    } else if (i17 != -1) {
                        this.f14362j0 = i17;
                        this.f14360i0 = -1;
                        this.f14364k0 = -1.0f;
                    } else if (i18 != -1) {
                        this.f14360i0 = i18;
                        this.f14362j0 = -1;
                        this.f14364k0 = -1.0f;
                    }
                }
            } else {
                int i21 = this.f14370p;
                if (i21 != -1) {
                    this.f14348c0 = i21;
                }
                int i22 = this.f14371q;
                if (i22 != -1) {
                    this.f14346b0 = i22;
                }
                int i23 = this.f14372r;
                if (i23 != -1) {
                    this.f14350d0 = i23;
                }
                int i24 = this.f14373s;
                if (i24 != -1) {
                    this.f14352e0 = i24;
                }
                int i25 = this.f14378x;
                if (i25 != -1) {
                    this.f14354f0 = i25;
                }
                int i26 = this.f14379y;
                if (i26 != -1) {
                    this.f14356g0 = i26;
                }
            }
            if (this.f14372r == -1 && this.f14373s == -1 && this.f14371q == -1 && this.f14370p == -1) {
                int i27 = this.f14353f;
                if (i27 != -1) {
                    this.f14350d0 = i27;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                    }
                } else {
                    int i28 = this.f14355g;
                    if (i28 != -1) {
                        this.f14352e0 = i28;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                        }
                    }
                }
                int i29 = this.f14349d;
                if (i29 != -1) {
                    this.f14346b0 = i29;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                    return;
                }
                int i30 = this.f14351e;
                if (i30 != -1) {
                    this.f14348c0 = i30;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                }
            }
        }
    }

    public class c implements BasicMeasure.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ConstraintLayout f14382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14383b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f14384c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f14385d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f14386e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f14387f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f14388g;

        public c(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
            this.f14382a = constraintLayout2;
        }

        /* JADX WARN: Code duplicated, block: B:102:0x0152  */
        /* JADX WARN: Code duplicated, block: B:104:0x0155  */
        /* JADX WARN: Code duplicated, block: B:108:0x015c  */
        /* JADX WARN: Code duplicated, block: B:111:0x0160  */
        /* JADX WARN: Code duplicated, block: B:114:0x0168  */
        /* JADX WARN: Code duplicated, block: B:116:0x016b  */
        /* JADX WARN: Code duplicated, block: B:119:0x0173  */
        /* JADX WARN: Code duplicated, block: B:122:0x017e A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:130:0x0191  */
        /* JADX WARN: Code duplicated, block: B:132:0x0195  */
        /* JADX WARN: Code duplicated, block: B:135:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:138:0x01b4  */
        /* JADX WARN: Code duplicated, block: B:139:0x01bc  */
        /* JADX WARN: Code duplicated, block: B:141:0x01c5  */
        /* JADX WARN: Code duplicated, block: B:142:0x01cd  */
        /* JADX WARN: Code duplicated, block: B:145:0x01d8  */
        /* JADX WARN: Code duplicated, block: B:146:0x01dd  */
        /* JADX WARN: Code duplicated, block: B:149:0x01e2  */
        /* JADX WARN: Code duplicated, block: B:152:0x01ea  */
        /* JADX WARN: Code duplicated, block: B:153:0x01ef  */
        /* JADX WARN: Code duplicated, block: B:156:0x01f4  */
        /* JADX WARN: Code duplicated, block: B:159:0x01fc A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:161:0x0204 A[PHI: r3
          0x0204: PHI (r3v17 int) = (r3v13 int), (r3v13 int), (r3v19 int) binds: [B:162:0x0206, B:163:0x0208, B:160:0x01fe] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:162:0x0206 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:163:0x0208 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:166:0x0214 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:169:0x021b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:170:0x021d  */
        /* JADX WARN: Code duplicated, block: B:171:0x0224  */
        /* JADX WARN: Code duplicated, block: B:173:0x0228  */
        /* JADX WARN: Code duplicated, block: B:176:0x0241  */
        /* JADX WARN: Code duplicated, block: B:177:0x0243  */
        /* JADX WARN: Code duplicated, block: B:180:0x0248  */
        /* JADX WARN: Code duplicated, block: B:184:0x024f  */
        /* JADX WARN: Code duplicated, block: B:187:0x0256  */
        /* JADX WARN: Code duplicated, block: B:188:0x0258  */
        /* JADX WARN: Code duplicated, block: B:190:0x025b  */
        /* JADX WARN: Code duplicated, block: B:52:0x00be A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:53:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:55:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:57:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:58:0x00ca  */
        /* JADX WARN: Code duplicated, block: B:60:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:62:0x00d8  */
        /* JADX WARN: Code duplicated, block: B:65:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:66:0x00e2  */
        /* JADX WARN: Code duplicated, block: B:70:0x00ee  */
        /* JADX WARN: Code duplicated, block: B:75:0x00f7 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:80:0x0109  */
        /* JADX WARN: Code duplicated, block: B:82:0x010d  */
        /* JADX WARN: Code duplicated, block: B:83:0x0112  */
        /* JADX WARN: Code duplicated, block: B:85:0x0115  */
        /* JADX WARN: Code duplicated, block: B:87:0x0124  */
        /* JADX WARN: Code duplicated, block: B:88:0x012f  */
        /* JADX WARN: Code duplicated, block: B:91:0x013f  */
        /* JADX WARN: Code duplicated, block: B:92:0x0141  */
        /* JADX WARN: Code duplicated, block: B:94:0x0144  */
        /* JADX WARN: Code duplicated, block: B:95:0x0146  */
        /* JADX WARN: Code duplicated, block: B:98:0x014b  */
        @SuppressLint({"WrongCall"})
        public final void a(ConstraintWidget constraintWidget, BasicMeasure.a aVar) {
            int iMakeMeasureSpec;
            boolean z10;
            int i10;
            int iMakeMeasureSpec2;
            boolean z11;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour;
            boolean z12;
            boolean z13;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
            boolean z14;
            boolean z15;
            boolean z16;
            boolean z17;
            b bVar;
            int measuredWidth;
            int measuredHeight;
            int i11;
            int i12;
            int iMin;
            int i13;
            int i14;
            int measuredHeight2;
            int i15;
            int i16;
            int i17;
            int i18;
            int baseline;
            int i19;
            boolean z18;
            boolean z19;
            boolean z20;
            int childMeasureSpec;
            int i20;
            int childMeasureSpec2;
            boolean z21;
            int childMeasureSpec3;
            if (constraintWidget == null) {
                return;
            }
            if (constraintWidget.f14109X == 8 && !constraintWidget.f14139x) {
                aVar.f14154e = 0;
                aVar.f14155f = 0;
                aVar.f14156g = 0;
                return;
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = aVar.f14150a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = aVar.f14151b;
            int i21 = aVar.f14152c;
            int i22 = aVar.f14153d;
            int i23 = this.f14383b + this.f14384c;
            int i24 = this.f14385d;
            View view = constraintWidget.f14108W;
            int[] iArr = a.f14316a;
            int i25 = iArr[dimensionBehaviour3.ordinal()];
            ConstraintAnchor constraintAnchor = constraintWidget.f14086A;
            ConstraintAnchor constraintAnchor2 = constraintWidget.f14140y;
            int[] iArr2 = constraintWidget.f14122g;
            if (i25 != 1) {
                if (i25 != 2) {
                    if (i25 == 3) {
                        int i26 = this.f14387f;
                        int i27 = constraintAnchor2 != null ? constraintAnchor2.f14082e : 0;
                        if (constraintAnchor != null) {
                            i27 += constraintAnchor.f14082e;
                        }
                        childMeasureSpec3 = ViewGroup.getChildMeasureSpec(i26, i24 + i27, -1);
                        iArr2[2] = -1;
                    } else if (i25 != 4) {
                        iMakeMeasureSpec = 0;
                    } else {
                        iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f14387f, i24, -2);
                        boolean z22 = constraintWidget.f14125j == 1;
                        iArr2[2] = 0;
                        if (aVar.f14159j) {
                            boolean z23 = !(!z22 || iArr2[3] == 0 || iArr2[0] == constraintWidget.m()) || (view instanceof f);
                            if (!z22 || z23) {
                                childMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(constraintWidget.m(), 1073741824);
                            }
                            i10 = iArr[dimensionBehaviour4.ordinal()];
                            if (i10 != 1) {
                                if (i10 != 2) {
                                    if (i10 != 3) {
                                        if (i10 != 4) {
                                            z11 = false;
                                            iMakeMeasureSpec2 = 0;
                                        } else {
                                            childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f14388g, i23, -2);
                                            if (constraintWidget.f14126k == 1) {
                                                z21 = true;
                                            } else {
                                                z21 = false;
                                            }
                                            iArr2[3] = 0;
                                            if (aVar.f14159j) {
                                                boolean z24 = !(z21 || iArr2[2] == 0 || iArr2[1] == constraintWidget.j()) || (view instanceof f);
                                                if (z21 || z24) {
                                                    childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(constraintWidget.j(), 1073741824);
                                                }
                                            }
                                        }
                                        dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                                        if (dimensionBehaviour3 == dimensionBehaviour) {
                                            z12 = true;
                                        } else {
                                            z12 = false;
                                        }
                                        if (dimensionBehaviour4 == dimensionBehaviour) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                        dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                                        if (dimensionBehaviour4 != dimensionBehaviour2 || dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.FIXED) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                        if (dimensionBehaviour3 != dimensionBehaviour2 || dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED) {
                                            z15 = true;
                                        } else {
                                            z15 = false;
                                        }
                                        if (z12 || constraintWidget.f14099N <= 0.0f) {
                                            z16 = false;
                                        } else {
                                            z16 = true;
                                        }
                                        if (z13 || constraintWidget.f14099N <= 0.0f) {
                                            z17 = false;
                                        } else {
                                            z17 = true;
                                        }
                                        bVar = (b) view.getLayoutParams();
                                        if (aVar.f14159j && z12 && constraintWidget.f14125j == 0 && z13 && constraintWidget.f14126k == 0) {
                                            i18 = 0;
                                            i19 = -1;
                                            baseline = 0;
                                            measuredHeight2 = 0;
                                        } else {
                                            if ((view instanceof p176l0.e) || !(constraintWidget instanceof h)) {
                                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                            } else {
                                                ((p176l0.e) view).h((h) constraintWidget, iMakeMeasureSpec, iMakeMeasureSpec2);
                                            }
                                            measuredWidth = view.getMeasuredWidth();
                                            measuredHeight = view.getMeasuredHeight();
                                            int baseline2 = view.getBaseline();
                                            if (z10) {
                                                i11 = 0;
                                                iArr2[0] = measuredWidth;
                                                iArr2[2] = measuredHeight;
                                            } else {
                                                i11 = 0;
                                                iArr2[0] = 0;
                                                iArr2[2] = 0;
                                            }
                                            if (z11) {
                                                iArr2[1] = measuredHeight;
                                                iArr2[3] = measuredWidth;
                                            } else {
                                                iArr2[1] = i11;
                                                iArr2[3] = i11;
                                            }
                                            i12 = constraintWidget.f14128m;
                                            if (i12 > 0) {
                                                iMin = Math.max(i12, measuredWidth);
                                            } else {
                                                iMin = measuredWidth;
                                            }
                                            i13 = constraintWidget.f14129n;
                                            if (i13 > 0) {
                                                iMin = Math.min(i13, iMin);
                                            }
                                            i14 = constraintWidget.f14131p;
                                            if (i14 > 0) {
                                                measuredHeight2 = Math.max(i14, measuredHeight);
                                            } else {
                                                measuredHeight2 = measuredHeight;
                                            }
                                            i15 = constraintWidget.f14132q;
                                            if (i15 > 0) {
                                                measuredHeight2 = Math.min(i15, measuredHeight2);
                                            }
                                            if (z16 || !z14) {
                                                if (z17 && z15) {
                                                    i16 = iMin;
                                                    measuredHeight2 = (int) ((iMin / constraintWidget.f14099N) + 0.5f);
                                                }
                                                if (measuredWidth == i16 || measuredHeight != measuredHeight2) {
                                                    if (measuredWidth != i16) {
                                                        i17 = 1073741824;
                                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                                    } else {
                                                        i17 = 1073741824;
                                                    }
                                                    if (measuredHeight != measuredHeight2) {
                                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                                    }
                                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                                    int measuredWidth2 = view.getMeasuredWidth();
                                                    measuredHeight2 = view.getMeasuredHeight();
                                                    i18 = measuredWidth2;
                                                    baseline = view.getBaseline();
                                                    i19 = -1;
                                                } else {
                                                    i18 = i16;
                                                    i19 = -1;
                                                    baseline = baseline2;
                                                }
                                            } else {
                                                iMin = (int) ((measuredHeight2 * constraintWidget.f14099N) + 0.5f);
                                            }
                                            i16 = iMin;
                                            if (measuredWidth == i16) {
                                                if (measuredWidth != i16) {
                                                    i17 = 1073741824;
                                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                                } else {
                                                    i17 = 1073741824;
                                                }
                                                if (measuredHeight != measuredHeight2) {
                                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                                }
                                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                                int measuredWidth3 = view.getMeasuredWidth();
                                                measuredHeight2 = view.getMeasuredHeight();
                                                i18 = measuredWidth3;
                                                baseline = view.getBaseline();
                                                i19 = -1;
                                            } else {
                                                if (measuredWidth != i16) {
                                                    i17 = 1073741824;
                                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                                } else {
                                                    i17 = 1073741824;
                                                }
                                                if (measuredHeight != measuredHeight2) {
                                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                                }
                                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                                int measuredWidth4 = view.getMeasuredWidth();
                                                measuredHeight2 = view.getMeasuredHeight();
                                                i18 = measuredWidth4;
                                                baseline = view.getBaseline();
                                                i19 = -1;
                                            }
                                        }
                                        if (baseline != i19) {
                                            z18 = true;
                                        } else {
                                            z18 = false;
                                        }
                                        if (i18 == aVar.f14152c || measuredHeight2 != aVar.f14153d) {
                                            z19 = true;
                                        } else {
                                            z19 = false;
                                        }
                                        aVar.f14158i = z19;
                                        if (bVar.f14340X) {
                                            z20 = true;
                                        } else {
                                            z20 = z18;
                                        }
                                        if (z20 && baseline != -1 && constraintWidget.f14103R != baseline) {
                                            aVar.f14158i = true;
                                        }
                                        aVar.f14154e = i18;
                                        aVar.f14155f = measuredHeight2;
                                        aVar.f14157h = z20;
                                        aVar.f14156g = baseline;
                                    }
                                    int i28 = this.f14388g;
                                    if (constraintAnchor2 != null) {
                                        i20 = constraintWidget.f14141z.f14082e;
                                    } else {
                                        i20 = 0;
                                    }
                                    if (constraintAnchor != null) {
                                        i20 += constraintWidget.f14087B.f14082e;
                                    }
                                    childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i28, i23 + i20, -1);
                                    iArr2[3] = -1;
                                    iMakeMeasureSpec2 = childMeasureSpec2;
                                } else {
                                    childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f14388g, i23, -2);
                                    iArr2[3] = -2;
                                }
                                iMakeMeasureSpec2 = childMeasureSpec;
                                z11 = true;
                                dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                                if (dimensionBehaviour3 == dimensionBehaviour) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (dimensionBehaviour4 == dimensionBehaviour) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                                if (dimensionBehaviour4 != dimensionBehaviour2) {
                                    z14 = true;
                                } else {
                                    z14 = true;
                                }
                                if (dimensionBehaviour3 != dimensionBehaviour2) {
                                    z15 = true;
                                } else {
                                    z15 = true;
                                }
                                if (z12) {
                                    z16 = false;
                                } else {
                                    z16 = false;
                                }
                                if (z13) {
                                    z17 = false;
                                } else {
                                    z17 = false;
                                }
                                bVar = (b) view.getLayoutParams();
                                if (aVar.f14159j) {
                                    if (view instanceof p176l0.e) {
                                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    } else {
                                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    }
                                    measuredWidth = view.getMeasuredWidth();
                                    measuredHeight = view.getMeasuredHeight();
                                    int baseline3 = view.getBaseline();
                                    if (z10) {
                                        i11 = 0;
                                        iArr2[0] = measuredWidth;
                                        iArr2[2] = measuredHeight;
                                    } else {
                                        i11 = 0;
                                        iArr2[0] = 0;
                                        iArr2[2] = 0;
                                    }
                                    if (z11) {
                                        iArr2[1] = measuredHeight;
                                        iArr2[3] = measuredWidth;
                                    } else {
                                        iArr2[1] = i11;
                                        iArr2[3] = i11;
                                    }
                                    i12 = constraintWidget.f14128m;
                                    if (i12 > 0) {
                                        iMin = Math.max(i12, measuredWidth);
                                    } else {
                                        iMin = measuredWidth;
                                    }
                                    i13 = constraintWidget.f14129n;
                                    if (i13 > 0) {
                                        iMin = Math.min(i13, iMin);
                                    }
                                    i14 = constraintWidget.f14131p;
                                    if (i14 > 0) {
                                        measuredHeight2 = Math.max(i14, measuredHeight);
                                    } else {
                                        measuredHeight2 = measuredHeight;
                                    }
                                    i15 = constraintWidget.f14132q;
                                    if (i15 > 0) {
                                        measuredHeight2 = Math.min(i15, measuredHeight2);
                                    }
                                    if (z16) {
                                        if (z17) {
                                            i16 = iMin;
                                        } else {
                                            i16 = iMin;
                                        }
                                    } else if (z17) {
                                        i16 = iMin;
                                    } else {
                                        i16 = iMin;
                                    }
                                    if (measuredWidth == i16) {
                                        if (measuredWidth != i16) {
                                            i17 = 1073741824;
                                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                        } else {
                                            i17 = 1073741824;
                                        }
                                        if (measuredHeight != measuredHeight2) {
                                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                        }
                                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                        int measuredWidth5 = view.getMeasuredWidth();
                                        measuredHeight2 = view.getMeasuredHeight();
                                        i18 = measuredWidth5;
                                        baseline = view.getBaseline();
                                        i19 = -1;
                                    } else {
                                        if (measuredWidth != i16) {
                                            i17 = 1073741824;
                                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                        } else {
                                            i17 = 1073741824;
                                        }
                                        if (measuredHeight != measuredHeight2) {
                                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                        }
                                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                        int measuredWidth6 = view.getMeasuredWidth();
                                        measuredHeight2 = view.getMeasuredHeight();
                                        i18 = measuredWidth6;
                                        baseline = view.getBaseline();
                                        i19 = -1;
                                    }
                                } else {
                                    if (view instanceof p176l0.e) {
                                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    } else {
                                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    }
                                    measuredWidth = view.getMeasuredWidth();
                                    measuredHeight = view.getMeasuredHeight();
                                    int baseline4 = view.getBaseline();
                                    if (z10) {
                                        i11 = 0;
                                        iArr2[0] = measuredWidth;
                                        iArr2[2] = measuredHeight;
                                    } else {
                                        i11 = 0;
                                        iArr2[0] = 0;
                                        iArr2[2] = 0;
                                    }
                                    if (z11) {
                                        iArr2[1] = measuredHeight;
                                        iArr2[3] = measuredWidth;
                                    } else {
                                        iArr2[1] = i11;
                                        iArr2[3] = i11;
                                    }
                                    i12 = constraintWidget.f14128m;
                                    if (i12 > 0) {
                                        iMin = Math.max(i12, measuredWidth);
                                    } else {
                                        iMin = measuredWidth;
                                    }
                                    i13 = constraintWidget.f14129n;
                                    if (i13 > 0) {
                                        iMin = Math.min(i13, iMin);
                                    }
                                    i14 = constraintWidget.f14131p;
                                    if (i14 > 0) {
                                        measuredHeight2 = Math.max(i14, measuredHeight);
                                    } else {
                                        measuredHeight2 = measuredHeight;
                                    }
                                    i15 = constraintWidget.f14132q;
                                    if (i15 > 0) {
                                        measuredHeight2 = Math.min(i15, measuredHeight2);
                                    }
                                    if (z16) {
                                        if (z17) {
                                            i16 = iMin;
                                        } else {
                                            i16 = iMin;
                                        }
                                    } else if (z17) {
                                        i16 = iMin;
                                    } else {
                                        i16 = iMin;
                                    }
                                    if (measuredWidth == i16) {
                                        if (measuredWidth != i16) {
                                            i17 = 1073741824;
                                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                        } else {
                                            i17 = 1073741824;
                                        }
                                        if (measuredHeight != measuredHeight2) {
                                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                        }
                                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                        int measuredWidth7 = view.getMeasuredWidth();
                                        measuredHeight2 = view.getMeasuredHeight();
                                        i18 = measuredWidth7;
                                        baseline = view.getBaseline();
                                        i19 = -1;
                                    } else {
                                        if (measuredWidth != i16) {
                                            i17 = 1073741824;
                                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                        } else {
                                            i17 = 1073741824;
                                        }
                                        if (measuredHeight != measuredHeight2) {
                                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                        }
                                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                        int measuredWidth8 = view.getMeasuredWidth();
                                        measuredHeight2 = view.getMeasuredHeight();
                                        i18 = measuredWidth8;
                                        baseline = view.getBaseline();
                                        i19 = -1;
                                    }
                                }
                                if (baseline != i19) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                                if (i18 == aVar.f14152c) {
                                    z19 = true;
                                } else {
                                    z19 = true;
                                }
                                aVar.f14158i = z19;
                                if (bVar.f14340X) {
                                    z20 = true;
                                } else {
                                    z20 = z18;
                                }
                                if (z20) {
                                    aVar.f14158i = true;
                                }
                                aVar.f14154e = i18;
                                aVar.f14155f = measuredHeight2;
                                aVar.f14157h = z20;
                                aVar.f14156g = baseline;
                            }
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i22, 1073741824);
                            iArr2[3] = i22;
                            z11 = false;
                            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                            if (dimensionBehaviour3 == dimensionBehaviour) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (dimensionBehaviour4 == dimensionBehaviour) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                            if (dimensionBehaviour4 != dimensionBehaviour2) {
                                z14 = true;
                            } else {
                                z14 = true;
                            }
                            if (dimensionBehaviour3 != dimensionBehaviour2) {
                                z15 = true;
                            } else {
                                z15 = true;
                            }
                            if (z12) {
                                z16 = false;
                            } else {
                                z16 = false;
                            }
                            if (z13) {
                                z17 = false;
                            } else {
                                z17 = false;
                            }
                            bVar = (b) view.getLayoutParams();
                            if (aVar.f14159j) {
                                if (view instanceof p176l0.e) {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                } else {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                }
                                measuredWidth = view.getMeasuredWidth();
                                measuredHeight = view.getMeasuredHeight();
                                int baseline5 = view.getBaseline();
                                if (z10) {
                                    i11 = 0;
                                    iArr2[0] = measuredWidth;
                                    iArr2[2] = measuredHeight;
                                } else {
                                    i11 = 0;
                                    iArr2[0] = 0;
                                    iArr2[2] = 0;
                                }
                                if (z11) {
                                    iArr2[1] = measuredHeight;
                                    iArr2[3] = measuredWidth;
                                } else {
                                    iArr2[1] = i11;
                                    iArr2[3] = i11;
                                }
                                i12 = constraintWidget.f14128m;
                                if (i12 > 0) {
                                    iMin = Math.max(i12, measuredWidth);
                                } else {
                                    iMin = measuredWidth;
                                }
                                i13 = constraintWidget.f14129n;
                                if (i13 > 0) {
                                    iMin = Math.min(i13, iMin);
                                }
                                i14 = constraintWidget.f14131p;
                                if (i14 > 0) {
                                    measuredHeight2 = Math.max(i14, measuredHeight);
                                } else {
                                    measuredHeight2 = measuredHeight;
                                }
                                i15 = constraintWidget.f14132q;
                                if (i15 > 0) {
                                    measuredHeight2 = Math.min(i15, measuredHeight2);
                                }
                                if (z16) {
                                    if (z17) {
                                        i16 = iMin;
                                    } else {
                                        i16 = iMin;
                                    }
                                } else if (z17) {
                                    i16 = iMin;
                                } else {
                                    i16 = iMin;
                                }
                                if (measuredWidth == i16) {
                                    if (measuredWidth != i16) {
                                        i17 = 1073741824;
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                    } else {
                                        i17 = 1073741824;
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    int measuredWidth9 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    i18 = measuredWidth9;
                                    baseline = view.getBaseline();
                                    i19 = -1;
                                } else {
                                    if (measuredWidth != i16) {
                                        i17 = 1073741824;
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                    } else {
                                        i17 = 1073741824;
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    int measuredWidth10 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    i18 = measuredWidth10;
                                    baseline = view.getBaseline();
                                    i19 = -1;
                                }
                            } else {
                                if (view instanceof p176l0.e) {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                } else {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                }
                                measuredWidth = view.getMeasuredWidth();
                                measuredHeight = view.getMeasuredHeight();
                                int baseline6 = view.getBaseline();
                                if (z10) {
                                    i11 = 0;
                                    iArr2[0] = measuredWidth;
                                    iArr2[2] = measuredHeight;
                                } else {
                                    i11 = 0;
                                    iArr2[0] = 0;
                                    iArr2[2] = 0;
                                }
                                if (z11) {
                                    iArr2[1] = measuredHeight;
                                    iArr2[3] = measuredWidth;
                                } else {
                                    iArr2[1] = i11;
                                    iArr2[3] = i11;
                                }
                                i12 = constraintWidget.f14128m;
                                if (i12 > 0) {
                                    iMin = Math.max(i12, measuredWidth);
                                } else {
                                    iMin = measuredWidth;
                                }
                                i13 = constraintWidget.f14129n;
                                if (i13 > 0) {
                                    iMin = Math.min(i13, iMin);
                                }
                                i14 = constraintWidget.f14131p;
                                if (i14 > 0) {
                                    measuredHeight2 = Math.max(i14, measuredHeight);
                                } else {
                                    measuredHeight2 = measuredHeight;
                                }
                                i15 = constraintWidget.f14132q;
                                if (i15 > 0) {
                                    measuredHeight2 = Math.min(i15, measuredHeight2);
                                }
                                if (z16) {
                                    if (z17) {
                                        i16 = iMin;
                                    } else {
                                        i16 = iMin;
                                    }
                                } else if (z17) {
                                    i16 = iMin;
                                } else {
                                    i16 = iMin;
                                }
                                if (measuredWidth == i16) {
                                    if (measuredWidth != i16) {
                                        i17 = 1073741824;
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                    } else {
                                        i17 = 1073741824;
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    int measuredWidth11 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    i18 = measuredWidth11;
                                    baseline = view.getBaseline();
                                    i19 = -1;
                                } else {
                                    if (measuredWidth != i16) {
                                        i17 = 1073741824;
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                    } else {
                                        i17 = 1073741824;
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    int measuredWidth12 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    i18 = measuredWidth12;
                                    baseline = view.getBaseline();
                                    i19 = -1;
                                }
                            }
                            if (baseline != i19) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            if (i18 == aVar.f14152c) {
                                z19 = true;
                            } else {
                                z19 = true;
                            }
                            aVar.f14158i = z19;
                            if (bVar.f14340X) {
                                z20 = true;
                            } else {
                                z20 = z18;
                            }
                            if (z20) {
                                aVar.f14158i = true;
                            }
                            aVar.f14154e = i18;
                            aVar.f14155f = measuredHeight2;
                            aVar.f14157h = z20;
                            aVar.f14156g = baseline;
                        }
                    }
                    iMakeMeasureSpec = childMeasureSpec3;
                } else {
                    int childMeasureSpec4 = ViewGroup.getChildMeasureSpec(this.f14387f, i24, -2);
                    iArr2[2] = -2;
                    iMakeMeasureSpec = childMeasureSpec4;
                }
                z10 = true;
                i10 = iArr[dimensionBehaviour4.ordinal()];
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 != 4) {
                                z11 = false;
                                iMakeMeasureSpec2 = 0;
                            } else {
                                childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f14388g, i23, -2);
                                if (constraintWidget.f14126k == 1) {
                                    z21 = true;
                                } else {
                                    z21 = false;
                                }
                                iArr2[3] = 0;
                                if (aVar.f14159j) {
                                    if (z21) {
                                    }
                                    if (z21) {
                                    }
                                    childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(constraintWidget.j(), 1073741824);
                                }
                            }
                            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                            if (dimensionBehaviour3 == dimensionBehaviour) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (dimensionBehaviour4 == dimensionBehaviour) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                            if (dimensionBehaviour4 != dimensionBehaviour2) {
                                z14 = true;
                            } else {
                                z14 = true;
                            }
                            if (dimensionBehaviour3 != dimensionBehaviour2) {
                                z15 = true;
                            } else {
                                z15 = true;
                            }
                            if (z12) {
                                z16 = false;
                            } else {
                                z16 = false;
                            }
                            if (z13) {
                                z17 = false;
                            } else {
                                z17 = false;
                            }
                            bVar = (b) view.getLayoutParams();
                            if (aVar.f14159j) {
                                if (view instanceof p176l0.e) {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                } else {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                }
                                measuredWidth = view.getMeasuredWidth();
                                measuredHeight = view.getMeasuredHeight();
                                int baseline7 = view.getBaseline();
                                if (z10) {
                                    i11 = 0;
                                    iArr2[0] = measuredWidth;
                                    iArr2[2] = measuredHeight;
                                } else {
                                    i11 = 0;
                                    iArr2[0] = 0;
                                    iArr2[2] = 0;
                                }
                                if (z11) {
                                    iArr2[1] = measuredHeight;
                                    iArr2[3] = measuredWidth;
                                } else {
                                    iArr2[1] = i11;
                                    iArr2[3] = i11;
                                }
                                i12 = constraintWidget.f14128m;
                                if (i12 > 0) {
                                    iMin = Math.max(i12, measuredWidth);
                                } else {
                                    iMin = measuredWidth;
                                }
                                i13 = constraintWidget.f14129n;
                                if (i13 > 0) {
                                    iMin = Math.min(i13, iMin);
                                }
                                i14 = constraintWidget.f14131p;
                                if (i14 > 0) {
                                    measuredHeight2 = Math.max(i14, measuredHeight);
                                } else {
                                    measuredHeight2 = measuredHeight;
                                }
                                i15 = constraintWidget.f14132q;
                                if (i15 > 0) {
                                    measuredHeight2 = Math.min(i15, measuredHeight2);
                                }
                                if (z16) {
                                    if (z17) {
                                        i16 = iMin;
                                    } else {
                                        i16 = iMin;
                                    }
                                } else if (z17) {
                                    i16 = iMin;
                                } else {
                                    i16 = iMin;
                                }
                                if (measuredWidth == i16) {
                                    if (measuredWidth != i16) {
                                        i17 = 1073741824;
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                    } else {
                                        i17 = 1073741824;
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    int measuredWidth13 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    i18 = measuredWidth13;
                                    baseline = view.getBaseline();
                                    i19 = -1;
                                } else {
                                    if (measuredWidth != i16) {
                                        i17 = 1073741824;
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                    } else {
                                        i17 = 1073741824;
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    int measuredWidth14 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    i18 = measuredWidth14;
                                    baseline = view.getBaseline();
                                    i19 = -1;
                                }
                            } else {
                                if (view instanceof p176l0.e) {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                } else {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                }
                                measuredWidth = view.getMeasuredWidth();
                                measuredHeight = view.getMeasuredHeight();
                                int baseline8 = view.getBaseline();
                                if (z10) {
                                    i11 = 0;
                                    iArr2[0] = measuredWidth;
                                    iArr2[2] = measuredHeight;
                                } else {
                                    i11 = 0;
                                    iArr2[0] = 0;
                                    iArr2[2] = 0;
                                }
                                if (z11) {
                                    iArr2[1] = measuredHeight;
                                    iArr2[3] = measuredWidth;
                                } else {
                                    iArr2[1] = i11;
                                    iArr2[3] = i11;
                                }
                                i12 = constraintWidget.f14128m;
                                if (i12 > 0) {
                                    iMin = Math.max(i12, measuredWidth);
                                } else {
                                    iMin = measuredWidth;
                                }
                                i13 = constraintWidget.f14129n;
                                if (i13 > 0) {
                                    iMin = Math.min(i13, iMin);
                                }
                                i14 = constraintWidget.f14131p;
                                if (i14 > 0) {
                                    measuredHeight2 = Math.max(i14, measuredHeight);
                                } else {
                                    measuredHeight2 = measuredHeight;
                                }
                                i15 = constraintWidget.f14132q;
                                if (i15 > 0) {
                                    measuredHeight2 = Math.min(i15, measuredHeight2);
                                }
                                if (z16) {
                                    if (z17) {
                                        i16 = iMin;
                                    } else {
                                        i16 = iMin;
                                    }
                                } else if (z17) {
                                    i16 = iMin;
                                } else {
                                    i16 = iMin;
                                }
                                if (measuredWidth == i16) {
                                    if (measuredWidth != i16) {
                                        i17 = 1073741824;
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                    } else {
                                        i17 = 1073741824;
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    int measuredWidth15 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    i18 = measuredWidth15;
                                    baseline = view.getBaseline();
                                    i19 = -1;
                                } else {
                                    if (measuredWidth != i16) {
                                        i17 = 1073741824;
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                    } else {
                                        i17 = 1073741824;
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    int measuredWidth16 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    i18 = measuredWidth16;
                                    baseline = view.getBaseline();
                                    i19 = -1;
                                }
                            }
                            if (baseline != i19) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            if (i18 == aVar.f14152c) {
                                z19 = true;
                            } else {
                                z19 = true;
                            }
                            aVar.f14158i = z19;
                            if (bVar.f14340X) {
                                z20 = true;
                            } else {
                                z20 = z18;
                            }
                            if (z20) {
                                aVar.f14158i = true;
                            }
                            aVar.f14154e = i18;
                            aVar.f14155f = measuredHeight2;
                            aVar.f14157h = z20;
                            aVar.f14156g = baseline;
                        }
                        int i29 = this.f14388g;
                        if (constraintAnchor2 != null) {
                            i20 = constraintWidget.f14141z.f14082e;
                        } else {
                            i20 = 0;
                        }
                        if (constraintAnchor != null) {
                            i20 += constraintWidget.f14087B.f14082e;
                        }
                        childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i29, i23 + i20, -1);
                        iArr2[3] = -1;
                        iMakeMeasureSpec2 = childMeasureSpec2;
                    } else {
                        childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f14388g, i23, -2);
                        iArr2[3] = -2;
                    }
                    iMakeMeasureSpec2 = childMeasureSpec;
                    z11 = true;
                    dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour3 == dimensionBehaviour) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (dimensionBehaviour4 == dimensionBehaviour) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                    if (dimensionBehaviour4 != dimensionBehaviour2) {
                        z14 = true;
                    } else {
                        z14 = true;
                    }
                    if (dimensionBehaviour3 != dimensionBehaviour2) {
                        z15 = true;
                    } else {
                        z15 = true;
                    }
                    if (z12) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    if (z13) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    bVar = (b) view.getLayoutParams();
                    if (aVar.f14159j) {
                        if (view instanceof p176l0.e) {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        } else {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        }
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        int baseline9 = view.getBaseline();
                        if (z10) {
                            i11 = 0;
                            iArr2[0] = measuredWidth;
                            iArr2[2] = measuredHeight;
                        } else {
                            i11 = 0;
                            iArr2[0] = 0;
                            iArr2[2] = 0;
                        }
                        if (z11) {
                            iArr2[1] = measuredHeight;
                            iArr2[3] = measuredWidth;
                        } else {
                            iArr2[1] = i11;
                            iArr2[3] = i11;
                        }
                        i12 = constraintWidget.f14128m;
                        if (i12 > 0) {
                            iMin = Math.max(i12, measuredWidth);
                        } else {
                            iMin = measuredWidth;
                        }
                        i13 = constraintWidget.f14129n;
                        if (i13 > 0) {
                            iMin = Math.min(i13, iMin);
                        }
                        i14 = constraintWidget.f14131p;
                        if (i14 > 0) {
                            measuredHeight2 = Math.max(i14, measuredHeight);
                        } else {
                            measuredHeight2 = measuredHeight;
                        }
                        i15 = constraintWidget.f14132q;
                        if (i15 > 0) {
                            measuredHeight2 = Math.min(i15, measuredHeight2);
                        }
                        if (z16) {
                            if (z17) {
                                i16 = iMin;
                            } else {
                                i16 = iMin;
                            }
                        } else if (z17) {
                            i16 = iMin;
                        } else {
                            i16 = iMin;
                        }
                        if (measuredWidth == i16) {
                            if (measuredWidth != i16) {
                                i17 = 1073741824;
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                            } else {
                                i17 = 1073741824;
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            int measuredWidth17 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            i18 = measuredWidth17;
                            baseline = view.getBaseline();
                            i19 = -1;
                        } else {
                            if (measuredWidth != i16) {
                                i17 = 1073741824;
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                            } else {
                                i17 = 1073741824;
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            int measuredWidth18 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            i18 = measuredWidth18;
                            baseline = view.getBaseline();
                            i19 = -1;
                        }
                    } else {
                        if (view instanceof p176l0.e) {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        } else {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        }
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        int baseline10 = view.getBaseline();
                        if (z10) {
                            i11 = 0;
                            iArr2[0] = measuredWidth;
                            iArr2[2] = measuredHeight;
                        } else {
                            i11 = 0;
                            iArr2[0] = 0;
                            iArr2[2] = 0;
                        }
                        if (z11) {
                            iArr2[1] = measuredHeight;
                            iArr2[3] = measuredWidth;
                        } else {
                            iArr2[1] = i11;
                            iArr2[3] = i11;
                        }
                        i12 = constraintWidget.f14128m;
                        if (i12 > 0) {
                            iMin = Math.max(i12, measuredWidth);
                        } else {
                            iMin = measuredWidth;
                        }
                        i13 = constraintWidget.f14129n;
                        if (i13 > 0) {
                            iMin = Math.min(i13, iMin);
                        }
                        i14 = constraintWidget.f14131p;
                        if (i14 > 0) {
                            measuredHeight2 = Math.max(i14, measuredHeight);
                        } else {
                            measuredHeight2 = measuredHeight;
                        }
                        i15 = constraintWidget.f14132q;
                        if (i15 > 0) {
                            measuredHeight2 = Math.min(i15, measuredHeight2);
                        }
                        if (z16) {
                            if (z17) {
                                i16 = iMin;
                            } else {
                                i16 = iMin;
                            }
                        } else if (z17) {
                            i16 = iMin;
                        } else {
                            i16 = iMin;
                        }
                        if (measuredWidth == i16) {
                            if (measuredWidth != i16) {
                                i17 = 1073741824;
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                            } else {
                                i17 = 1073741824;
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            int measuredWidth19 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            i18 = measuredWidth19;
                            baseline = view.getBaseline();
                            i19 = -1;
                        } else {
                            if (measuredWidth != i16) {
                                i17 = 1073741824;
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                            } else {
                                i17 = 1073741824;
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            int measuredWidth110 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            i18 = measuredWidth110;
                            baseline = view.getBaseline();
                            i19 = -1;
                        }
                    }
                    if (baseline != i19) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    if (i18 == aVar.f14152c) {
                        z19 = true;
                    } else {
                        z19 = true;
                    }
                    aVar.f14158i = z19;
                    if (bVar.f14340X) {
                        z20 = true;
                    } else {
                        z20 = z18;
                    }
                    if (z20) {
                        aVar.f14158i = true;
                    }
                    aVar.f14154e = i18;
                    aVar.f14155f = measuredHeight2;
                    aVar.f14157h = z20;
                    aVar.f14156g = baseline;
                }
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i22, 1073741824);
                iArr2[3] = i22;
                z11 = false;
                dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour3 == dimensionBehaviour) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (dimensionBehaviour4 == dimensionBehaviour) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if (dimensionBehaviour4 != dimensionBehaviour2) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                if (dimensionBehaviour3 != dimensionBehaviour2) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                if (z12) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (z13) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                bVar = (b) view.getLayoutParams();
                if (aVar.f14159j) {
                    if (view instanceof p176l0.e) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    int baseline11 = view.getBaseline();
                    if (z10) {
                        i11 = 0;
                        iArr2[0] = measuredWidth;
                        iArr2[2] = measuredHeight;
                    } else {
                        i11 = 0;
                        iArr2[0] = 0;
                        iArr2[2] = 0;
                    }
                    if (z11) {
                        iArr2[1] = measuredHeight;
                        iArr2[3] = measuredWidth;
                    } else {
                        iArr2[1] = i11;
                        iArr2[3] = i11;
                    }
                    i12 = constraintWidget.f14128m;
                    if (i12 > 0) {
                        iMin = Math.max(i12, measuredWidth);
                    } else {
                        iMin = measuredWidth;
                    }
                    i13 = constraintWidget.f14129n;
                    if (i13 > 0) {
                        iMin = Math.min(i13, iMin);
                    }
                    i14 = constraintWidget.f14131p;
                    if (i14 > 0) {
                        measuredHeight2 = Math.max(i14, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i15 = constraintWidget.f14132q;
                    if (i15 > 0) {
                        measuredHeight2 = Math.min(i15, measuredHeight2);
                    }
                    if (z16) {
                        if (z17) {
                            i16 = iMin;
                        } else {
                            i16 = iMin;
                        }
                    } else if (z17) {
                        i16 = iMin;
                    } else {
                        i16 = iMin;
                    }
                    if (measuredWidth == i16) {
                        if (measuredWidth != i16) {
                            i17 = 1073741824;
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                        } else {
                            i17 = 1073741824;
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth111 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        i18 = measuredWidth111;
                        baseline = view.getBaseline();
                        i19 = -1;
                    } else {
                        if (measuredWidth != i16) {
                            i17 = 1073741824;
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                        } else {
                            i17 = 1073741824;
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth112 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        i18 = measuredWidth112;
                        baseline = view.getBaseline();
                        i19 = -1;
                    }
                } else {
                    if (view instanceof p176l0.e) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    int baseline12 = view.getBaseline();
                    if (z10) {
                        i11 = 0;
                        iArr2[0] = measuredWidth;
                        iArr2[2] = measuredHeight;
                    } else {
                        i11 = 0;
                        iArr2[0] = 0;
                        iArr2[2] = 0;
                    }
                    if (z11) {
                        iArr2[1] = measuredHeight;
                        iArr2[3] = measuredWidth;
                    } else {
                        iArr2[1] = i11;
                        iArr2[3] = i11;
                    }
                    i12 = constraintWidget.f14128m;
                    if (i12 > 0) {
                        iMin = Math.max(i12, measuredWidth);
                    } else {
                        iMin = measuredWidth;
                    }
                    i13 = constraintWidget.f14129n;
                    if (i13 > 0) {
                        iMin = Math.min(i13, iMin);
                    }
                    i14 = constraintWidget.f14131p;
                    if (i14 > 0) {
                        measuredHeight2 = Math.max(i14, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i15 = constraintWidget.f14132q;
                    if (i15 > 0) {
                        measuredHeight2 = Math.min(i15, measuredHeight2);
                    }
                    if (z16) {
                        if (z17) {
                            i16 = iMin;
                        } else {
                            i16 = iMin;
                        }
                    } else if (z17) {
                        i16 = iMin;
                    } else {
                        i16 = iMin;
                    }
                    if (measuredWidth == i16) {
                        if (measuredWidth != i16) {
                            i17 = 1073741824;
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                        } else {
                            i17 = 1073741824;
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth113 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        i18 = measuredWidth113;
                        baseline = view.getBaseline();
                        i19 = -1;
                    } else {
                        if (measuredWidth != i16) {
                            i17 = 1073741824;
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                        } else {
                            i17 = 1073741824;
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth114 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        i18 = measuredWidth114;
                        baseline = view.getBaseline();
                        i19 = -1;
                    }
                }
                if (baseline != i19) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                if (i18 == aVar.f14152c) {
                    z19 = true;
                } else {
                    z19 = true;
                }
                aVar.f14158i = z19;
                if (bVar.f14340X) {
                    z20 = true;
                } else {
                    z20 = z18;
                }
                if (z20) {
                    aVar.f14158i = true;
                }
                aVar.f14154e = i18;
                aVar.f14155f = measuredHeight2;
                aVar.f14157h = z20;
                aVar.f14156g = baseline;
            }
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i21, 1073741824);
            iArr2[2] = i21;
            iMakeMeasureSpec = iMakeMeasureSpec3;
            z10 = false;
            i10 = iArr[dimensionBehaviour4.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            z11 = false;
                            iMakeMeasureSpec2 = 0;
                        } else {
                            childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f14388g, i23, -2);
                            if (constraintWidget.f14126k == 1) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            iArr2[3] = 0;
                            if (aVar.f14159j) {
                                if (z21) {
                                }
                                if (z21) {
                                }
                                childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(constraintWidget.j(), 1073741824);
                            }
                        }
                        dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        if (dimensionBehaviour3 == dimensionBehaviour) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (dimensionBehaviour4 == dimensionBehaviour) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                        if (dimensionBehaviour4 != dimensionBehaviour2) {
                            z14 = true;
                        } else {
                            z14 = true;
                        }
                        if (dimensionBehaviour3 != dimensionBehaviour2) {
                            z15 = true;
                        } else {
                            z15 = true;
                        }
                        if (z12) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (z13) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        bVar = (b) view.getLayoutParams();
                        if (aVar.f14159j) {
                            if (view instanceof p176l0.e) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            int baseline13 = view.getBaseline();
                            if (z10) {
                                i11 = 0;
                                iArr2[0] = measuredWidth;
                                iArr2[2] = measuredHeight;
                            } else {
                                i11 = 0;
                                iArr2[0] = 0;
                                iArr2[2] = 0;
                            }
                            if (z11) {
                                iArr2[1] = measuredHeight;
                                iArr2[3] = measuredWidth;
                            } else {
                                iArr2[1] = i11;
                                iArr2[3] = i11;
                            }
                            i12 = constraintWidget.f14128m;
                            if (i12 > 0) {
                                iMin = Math.max(i12, measuredWidth);
                            } else {
                                iMin = measuredWidth;
                            }
                            i13 = constraintWidget.f14129n;
                            if (i13 > 0) {
                                iMin = Math.min(i13, iMin);
                            }
                            i14 = constraintWidget.f14131p;
                            if (i14 > 0) {
                                measuredHeight2 = Math.max(i14, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i15 = constraintWidget.f14132q;
                            if (i15 > 0) {
                                measuredHeight2 = Math.min(i15, measuredHeight2);
                            }
                            if (z16) {
                                if (z17) {
                                    i16 = iMin;
                                } else {
                                    i16 = iMin;
                                }
                            } else if (z17) {
                                i16 = iMin;
                            } else {
                                i16 = iMin;
                            }
                            if (measuredWidth == i16) {
                                if (measuredWidth != i16) {
                                    i17 = 1073741824;
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                } else {
                                    i17 = 1073741824;
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                int measuredWidth115 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                i18 = measuredWidth115;
                                baseline = view.getBaseline();
                                i19 = -1;
                            } else {
                                if (measuredWidth != i16) {
                                    i17 = 1073741824;
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                } else {
                                    i17 = 1073741824;
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                int measuredWidth116 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                i18 = measuredWidth116;
                                baseline = view.getBaseline();
                                i19 = -1;
                            }
                        } else {
                            if (view instanceof p176l0.e) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            int baseline14 = view.getBaseline();
                            if (z10) {
                                i11 = 0;
                                iArr2[0] = measuredWidth;
                                iArr2[2] = measuredHeight;
                            } else {
                                i11 = 0;
                                iArr2[0] = 0;
                                iArr2[2] = 0;
                            }
                            if (z11) {
                                iArr2[1] = measuredHeight;
                                iArr2[3] = measuredWidth;
                            } else {
                                iArr2[1] = i11;
                                iArr2[3] = i11;
                            }
                            i12 = constraintWidget.f14128m;
                            if (i12 > 0) {
                                iMin = Math.max(i12, measuredWidth);
                            } else {
                                iMin = measuredWidth;
                            }
                            i13 = constraintWidget.f14129n;
                            if (i13 > 0) {
                                iMin = Math.min(i13, iMin);
                            }
                            i14 = constraintWidget.f14131p;
                            if (i14 > 0) {
                                measuredHeight2 = Math.max(i14, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i15 = constraintWidget.f14132q;
                            if (i15 > 0) {
                                measuredHeight2 = Math.min(i15, measuredHeight2);
                            }
                            if (z16) {
                                if (z17) {
                                    i16 = iMin;
                                } else {
                                    i16 = iMin;
                                }
                            } else if (z17) {
                                i16 = iMin;
                            } else {
                                i16 = iMin;
                            }
                            if (measuredWidth == i16) {
                                if (measuredWidth != i16) {
                                    i17 = 1073741824;
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                } else {
                                    i17 = 1073741824;
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                int measuredWidth117 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                i18 = measuredWidth117;
                                baseline = view.getBaseline();
                                i19 = -1;
                            } else {
                                if (measuredWidth != i16) {
                                    i17 = 1073741824;
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                } else {
                                    i17 = 1073741824;
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                int measuredWidth118 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                i18 = measuredWidth118;
                                baseline = view.getBaseline();
                                i19 = -1;
                            }
                        }
                        if (baseline != i19) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (i18 == aVar.f14152c) {
                            z19 = true;
                        } else {
                            z19 = true;
                        }
                        aVar.f14158i = z19;
                        if (bVar.f14340X) {
                            z20 = true;
                        } else {
                            z20 = z18;
                        }
                        if (z20) {
                            aVar.f14158i = true;
                        }
                        aVar.f14154e = i18;
                        aVar.f14155f = measuredHeight2;
                        aVar.f14157h = z20;
                        aVar.f14156g = baseline;
                    }
                    int i210 = this.f14388g;
                    if (constraintAnchor2 != null) {
                        i20 = constraintWidget.f14141z.f14082e;
                    } else {
                        i20 = 0;
                    }
                    if (constraintAnchor != null) {
                        i20 += constraintWidget.f14087B.f14082e;
                    }
                    childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i210, i23 + i20, -1);
                    iArr2[3] = -1;
                    iMakeMeasureSpec2 = childMeasureSpec2;
                } else {
                    childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f14388g, i23, -2);
                    iArr2[3] = -2;
                }
                iMakeMeasureSpec2 = childMeasureSpec;
                z11 = true;
                dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour3 == dimensionBehaviour) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (dimensionBehaviour4 == dimensionBehaviour) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if (dimensionBehaviour4 != dimensionBehaviour2) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                if (dimensionBehaviour3 != dimensionBehaviour2) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                if (z12) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (z13) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                bVar = (b) view.getLayoutParams();
                if (aVar.f14159j) {
                    if (view instanceof p176l0.e) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    int baseline15 = view.getBaseline();
                    if (z10) {
                        i11 = 0;
                        iArr2[0] = measuredWidth;
                        iArr2[2] = measuredHeight;
                    } else {
                        i11 = 0;
                        iArr2[0] = 0;
                        iArr2[2] = 0;
                    }
                    if (z11) {
                        iArr2[1] = measuredHeight;
                        iArr2[3] = measuredWidth;
                    } else {
                        iArr2[1] = i11;
                        iArr2[3] = i11;
                    }
                    i12 = constraintWidget.f14128m;
                    if (i12 > 0) {
                        iMin = Math.max(i12, measuredWidth);
                    } else {
                        iMin = measuredWidth;
                    }
                    i13 = constraintWidget.f14129n;
                    if (i13 > 0) {
                        iMin = Math.min(i13, iMin);
                    }
                    i14 = constraintWidget.f14131p;
                    if (i14 > 0) {
                        measuredHeight2 = Math.max(i14, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i15 = constraintWidget.f14132q;
                    if (i15 > 0) {
                        measuredHeight2 = Math.min(i15, measuredHeight2);
                    }
                    if (z16) {
                        if (z17) {
                            i16 = iMin;
                        } else {
                            i16 = iMin;
                        }
                    } else if (z17) {
                        i16 = iMin;
                    } else {
                        i16 = iMin;
                    }
                    if (measuredWidth == i16) {
                        if (measuredWidth != i16) {
                            i17 = 1073741824;
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                        } else {
                            i17 = 1073741824;
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth119 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        i18 = measuredWidth119;
                        baseline = view.getBaseline();
                        i19 = -1;
                    } else {
                        if (measuredWidth != i16) {
                            i17 = 1073741824;
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                        } else {
                            i17 = 1073741824;
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth1110 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        i18 = measuredWidth1110;
                        baseline = view.getBaseline();
                        i19 = -1;
                    }
                } else {
                    if (view instanceof p176l0.e) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    int baseline16 = view.getBaseline();
                    if (z10) {
                        i11 = 0;
                        iArr2[0] = measuredWidth;
                        iArr2[2] = measuredHeight;
                    } else {
                        i11 = 0;
                        iArr2[0] = 0;
                        iArr2[2] = 0;
                    }
                    if (z11) {
                        iArr2[1] = measuredHeight;
                        iArr2[3] = measuredWidth;
                    } else {
                        iArr2[1] = i11;
                        iArr2[3] = i11;
                    }
                    i12 = constraintWidget.f14128m;
                    if (i12 > 0) {
                        iMin = Math.max(i12, measuredWidth);
                    } else {
                        iMin = measuredWidth;
                    }
                    i13 = constraintWidget.f14129n;
                    if (i13 > 0) {
                        iMin = Math.min(i13, iMin);
                    }
                    i14 = constraintWidget.f14131p;
                    if (i14 > 0) {
                        measuredHeight2 = Math.max(i14, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i15 = constraintWidget.f14132q;
                    if (i15 > 0) {
                        measuredHeight2 = Math.min(i15, measuredHeight2);
                    }
                    if (z16) {
                        if (z17) {
                            i16 = iMin;
                        } else {
                            i16 = iMin;
                        }
                    } else if (z17) {
                        i16 = iMin;
                    } else {
                        i16 = iMin;
                    }
                    if (measuredWidth == i16) {
                        if (measuredWidth != i16) {
                            i17 = 1073741824;
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                        } else {
                            i17 = 1073741824;
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth1111 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        i18 = measuredWidth1111;
                        baseline = view.getBaseline();
                        i19 = -1;
                    } else {
                        if (measuredWidth != i16) {
                            i17 = 1073741824;
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                        } else {
                            i17 = 1073741824;
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth1112 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        i18 = measuredWidth1112;
                        baseline = view.getBaseline();
                        i19 = -1;
                    }
                }
                if (baseline != i19) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                if (i18 == aVar.f14152c) {
                    z19 = true;
                } else {
                    z19 = true;
                }
                aVar.f14158i = z19;
                if (bVar.f14340X) {
                    z20 = true;
                } else {
                    z20 = z18;
                }
                if (z20) {
                    aVar.f14158i = true;
                }
                aVar.f14154e = i18;
                aVar.f14155f = measuredHeight2;
                aVar.f14157h = z20;
                aVar.f14156g = baseline;
            }
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i22, 1073741824);
            iArr2[3] = i22;
            z11 = false;
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            if (dimensionBehaviour3 == dimensionBehaviour) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (dimensionBehaviour4 == dimensionBehaviour) {
                z13 = true;
            } else {
                z13 = false;
            }
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            if (dimensionBehaviour4 != dimensionBehaviour2) {
                z14 = true;
            } else {
                z14 = true;
            }
            if (dimensionBehaviour3 != dimensionBehaviour2) {
                z15 = true;
            } else {
                z15 = true;
            }
            if (z12) {
                z16 = false;
            } else {
                z16 = false;
            }
            if (z13) {
                z17 = false;
            } else {
                z17 = false;
            }
            bVar = (b) view.getLayoutParams();
            if (aVar.f14159j) {
                if (view instanceof p176l0.e) {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                int baseline17 = view.getBaseline();
                if (z10) {
                    i11 = 0;
                    iArr2[0] = measuredWidth;
                    iArr2[2] = measuredHeight;
                } else {
                    i11 = 0;
                    iArr2[0] = 0;
                    iArr2[2] = 0;
                }
                if (z11) {
                    iArr2[1] = measuredHeight;
                    iArr2[3] = measuredWidth;
                } else {
                    iArr2[1] = i11;
                    iArr2[3] = i11;
                }
                i12 = constraintWidget.f14128m;
                if (i12 > 0) {
                    iMin = Math.max(i12, measuredWidth);
                } else {
                    iMin = measuredWidth;
                }
                i13 = constraintWidget.f14129n;
                if (i13 > 0) {
                    iMin = Math.min(i13, iMin);
                }
                i14 = constraintWidget.f14131p;
                if (i14 > 0) {
                    measuredHeight2 = Math.max(i14, measuredHeight);
                } else {
                    measuredHeight2 = measuredHeight;
                }
                i15 = constraintWidget.f14132q;
                if (i15 > 0) {
                    measuredHeight2 = Math.min(i15, measuredHeight2);
                }
                if (z16) {
                    if (z17) {
                        i16 = iMin;
                    } else {
                        i16 = iMin;
                    }
                } else if (z17) {
                    i16 = iMin;
                } else {
                    i16 = iMin;
                }
                if (measuredWidth == i16) {
                    if (measuredWidth != i16) {
                        i17 = 1073741824;
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                    } else {
                        i17 = 1073741824;
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    int measuredWidth1113 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    i18 = measuredWidth1113;
                    baseline = view.getBaseline();
                    i19 = -1;
                } else {
                    if (measuredWidth != i16) {
                        i17 = 1073741824;
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                    } else {
                        i17 = 1073741824;
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    int measuredWidth1114 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    i18 = measuredWidth1114;
                    baseline = view.getBaseline();
                    i19 = -1;
                }
            } else {
                if (view instanceof p176l0.e) {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                int baseline18 = view.getBaseline();
                if (z10) {
                    i11 = 0;
                    iArr2[0] = measuredWidth;
                    iArr2[2] = measuredHeight;
                } else {
                    i11 = 0;
                    iArr2[0] = 0;
                    iArr2[2] = 0;
                }
                if (z11) {
                    iArr2[1] = measuredHeight;
                    iArr2[3] = measuredWidth;
                } else {
                    iArr2[1] = i11;
                    iArr2[3] = i11;
                }
                i12 = constraintWidget.f14128m;
                if (i12 > 0) {
                    iMin = Math.max(i12, measuredWidth);
                } else {
                    iMin = measuredWidth;
                }
                i13 = constraintWidget.f14129n;
                if (i13 > 0) {
                    iMin = Math.min(i13, iMin);
                }
                i14 = constraintWidget.f14131p;
                if (i14 > 0) {
                    measuredHeight2 = Math.max(i14, measuredHeight);
                } else {
                    measuredHeight2 = measuredHeight;
                }
                i15 = constraintWidget.f14132q;
                if (i15 > 0) {
                    measuredHeight2 = Math.min(i15, measuredHeight2);
                }
                if (z16) {
                    if (z17) {
                        i16 = iMin;
                    } else {
                        i16 = iMin;
                    }
                } else if (z17) {
                    i16 = iMin;
                } else {
                    i16 = iMin;
                }
                if (measuredWidth == i16) {
                    if (measuredWidth != i16) {
                        i17 = 1073741824;
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                    } else {
                        i17 = 1073741824;
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    int measuredWidth1115 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    i18 = measuredWidth1115;
                    baseline = view.getBaseline();
                    i19 = -1;
                } else {
                    if (measuredWidth != i16) {
                        i17 = 1073741824;
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                    } else {
                        i17 = 1073741824;
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    int measuredWidth1116 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    i18 = measuredWidth1116;
                    baseline = view.getBaseline();
                    i19 = -1;
                }
            }
            if (baseline != i19) {
                z18 = true;
            } else {
                z18 = false;
            }
            if (i18 == aVar.f14152c) {
                z19 = true;
            } else {
                z19 = true;
            }
            aVar.f14158i = z19;
            if (bVar.f14340X) {
                z20 = true;
            } else {
                z20 = z18;
            }
            if (z20) {
                aVar.f14158i = true;
            }
            aVar.f14154e = i18;
            aVar.f14155f = measuredHeight2;
            aVar.f14157h = z20;
            aVar.f14156g = baseline;
        }
    }

    public ConstraintLayout(@NonNull Context context) {
        super(context);
        this.f14301a = new SparseArray<>();
        this.f14302b = new ArrayList<>(4);
        this.f14303c = new androidx.constraintlayout.solver.widgets.d();
        this.f14304d = 0;
        this.f14305e = 0;
        this.f14306f = Integer.MAX_VALUE;
        this.f14307g = Integer.MAX_VALUE;
        this.f14308h = true;
        this.f14309i = 263;
        this.f14310j = null;
        this.f14311k = null;
        this.f14312l = -1;
        this.f14313m = new HashMap<>();
        this.f14314n = new SparseArray<>();
        this.f14315o = new c(this, this);
        c(null, 0, 0);
    }

    public ConstraintLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14301a = new SparseArray<>();
        this.f14302b = new ArrayList<>(4);
        this.f14303c = new androidx.constraintlayout.solver.widgets.d();
        this.f14304d = 0;
        this.f14305e = 0;
        this.f14306f = Integer.MAX_VALUE;
        this.f14307g = Integer.MAX_VALUE;
        this.f14308h = true;
        this.f14309i = 263;
        this.f14310j = null;
        this.f14311k = null;
        this.f14312l = -1;
        this.f14313m = new HashMap<>();
        this.f14314n = new SparseArray<>();
        this.f14315o = new c(this, this);
        c(attributeSet, 0, 0);
    }

    public ConstraintLayout(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f14301a = new SparseArray<>();
        this.f14302b = new ArrayList<>(4);
        this.f14303c = new androidx.constraintlayout.solver.widgets.d();
        this.f14304d = 0;
        this.f14305e = 0;
        this.f14306f = Integer.MAX_VALUE;
        this.f14307g = Integer.MAX_VALUE;
        this.f14308h = true;
        this.f14309i = 263;
        this.f14310j = null;
        this.f14311k = null;
        this.f14312l = -1;
        this.f14313m = new HashMap<>();
        this.f14314n = new SparseArray<>();
        this.f14315o = new c(this, this);
        c(attributeSet, i10, 0);
    }

    @TargetApi(21)
    public ConstraintLayout(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f14301a = new SparseArray<>();
        this.f14302b = new ArrayList<>(4);
        this.f14303c = new androidx.constraintlayout.solver.widgets.d();
        this.f14304d = 0;
        this.f14305e = 0;
        this.f14306f = Integer.MAX_VALUE;
        this.f14307g = Integer.MAX_VALUE;
        this.f14308h = true;
        this.f14309i = 263;
        this.f14310j = null;
        this.f14311k = null;
        this.f14312l = -1;
        this.f14313m = new HashMap<>();
        this.f14314n = new SparseArray<>();
        this.f14315o = new c(this, this);
        c(attributeSet, i10, i11);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public final ConstraintWidget b(View view) {
        if (view == this) {
            return this.f14303c;
        }
        if (view == null) {
            return null;
        }
        return ((b) view.getLayoutParams()).f14366l0;
    }

    public final void c(AttributeSet attributeSet, int i10, int i11) {
        androidx.constraintlayout.solver.widgets.d dVar = this.f14303c;
        dVar.f14108W = this;
        c cVar = this.f14315o;
        dVar.f14220h0 = cVar;
        dVar.f14219g0.f14190f = cVar;
        this.f14301a.put(getId(), this);
        this.f14310j = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p176l0.d.f33015b, i10, i11);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                if (index == 9) {
                    this.f14304d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14304d);
                } else if (index == 10) {
                    this.f14305e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14305e);
                } else if (index == 7) {
                    this.f14306f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14306f);
                } else if (index == 8) {
                    this.f14307g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14307g);
                } else if (index == 89) {
                    this.f14309i = typedArrayObtainStyledAttributes.getInt(index, this.f14309i);
                } else if (index == 38) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            this.f14311k = new p176l0.a(getContext(), this, resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f14311k = null;
                        }
                    }
                } else if (index == 18) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        androidx.constraintlayout.widget.c cVar2 = new androidx.constraintlayout.widget.c();
                        this.f14310j = cVar2;
                        cVar2.e(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f14310j = null;
                    }
                    this.f14312l = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        int i13 = this.f14309i;
        dVar.f14229q0 = i13;
        androidx.constraintlayout.solver.c.f14046p = (i13 & 256) == 256;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    /* JADX WARN: Code duplicated, block: B:234:0x0457  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c5 A[PHI: r12
      0x00c5: PHI (r12v20 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour) = 
      (r12v19 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour)
      (r12v1 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour)
     binds: [B:36:0x00d2, B:32:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
    public final void d(androidx.constraintlayout.solver.widgets.d dVar, int i10, int i11, int i12) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        int i13;
        int iMin;
        int iMax;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3;
        int iMax2;
        int i14;
        BasicMeasure basicMeasure;
        BasicMeasure.b bVar;
        int i15;
        int i16;
        int i17;
        boolean zF;
        int i18;
        BasicMeasure basicMeasure2;
        androidx.constraintlayout.solver.widgets.d dVar2;
        int i19;
        boolean z10;
        boolean z11;
        ArrayList<ConstraintWidget> arrayList;
        int i20;
        BasicMeasure.b bVar2;
        BasicMeasure.b bVar3;
        BasicMeasure basicMeasure3;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean z12;
        boolean z13;
        androidx.constraintlayout.solver.widgets.d dVar3 = dVar;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int iMax3 = Math.max(0, getPaddingTop());
        int iMax4 = Math.max(0, getPaddingBottom());
        int i25 = iMax3 + iMax4;
        int paddingWidth = getPaddingWidth();
        c cVar = this.f14315o;
        cVar.f14383b = iMax3;
        cVar.f14384c = iMax4;
        cVar.f14385d = paddingWidth;
        cVar.f14386e = i25;
        cVar.f14387f = i11;
        cVar.f14388g = i12;
        int iMax5 = Math.max(0, getPaddingStart());
        int iMax6 = Math.max(0, getPaddingEnd());
        if (iMax5 <= 0 && iMax6 <= 0) {
            iMax5 = Math.max(0, getPaddingLeft());
        } else if ((getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection()) {
            iMax5 = iMax6;
        }
        int i26 = size - paddingWidth;
        int i27 = size2 - i25;
        int i28 = cVar.f14386e;
        int i29 = cVar.f14385d;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
        int childCount = getChildCount();
        if (mode == Integer.MIN_VALUE) {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                iMax = Math.max(0, this.f14304d);
                i13 = Integer.MIN_VALUE;
                dimensionBehaviour3 = dimensionBehaviour;
                iMin = iMax;
                dimensionBehaviour2 = dimensionBehaviour3;
            } else {
                dimensionBehaviour2 = dimensionBehaviour;
                i13 = Integer.MIN_VALUE;
                iMin = i26;
            }
        } else if (mode != 0) {
            iMin = mode != 1073741824 ? 0 : Math.min(this.f14306f - i29, i26);
            i13 = Integer.MIN_VALUE;
            dimensionBehaviour2 = dimensionBehaviour4;
        } else {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                iMax = Math.max(0, this.f14304d);
                i13 = Integer.MIN_VALUE;
                dimensionBehaviour3 = dimensionBehaviour;
                iMin = iMax;
            } else {
                dimensionBehaviour3 = dimensionBehaviour;
                iMin = 0;
                i13 = Integer.MIN_VALUE;
            }
            dimensionBehaviour2 = dimensionBehaviour3;
        }
        if (mode2 == i13) {
            dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            iMax2 = childCount == 0 ? Math.max(0, this.f14305e) : i27;
        } else if (mode2 == 0) {
            dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                iMax2 = Math.max(0, this.f14305e);
            } else {
                iMax2 = 0;
            }
        } else if (mode2 != 1073741824) {
            iMax2 = 0;
        } else {
            iMax2 = Math.min(this.f14307g - i28, i27);
        }
        int iM = dVar.m();
        androidx.constraintlayout.solver.widgets.analyzer.d dVar4 = dVar3.f14219g0;
        if (iMin != iM || iMax2 != dVar.j()) {
            dVar4.f14187c = true;
        }
        dVar3.f14101P = 0;
        dVar3.f14102Q = 0;
        int i30 = this.f14306f - i29;
        int[] iArr = dVar3.f14136u;
        iArr[0] = i30;
        iArr[1] = this.f14307g - i28;
        dVar3.f14104S = 0;
        dVar3.f14105T = 0;
        dVar3.x(dimensionBehaviour2);
        dVar3.z(iMin);
        dVar3.y(dimensionBehaviour4);
        dVar3.w(iMax2);
        int i31 = this.f14304d - i29;
        if (i31 < 0) {
            dVar3.f14104S = 0;
        } else {
            dVar3.f14104S = i31;
        }
        int i32 = this.f14305e - i28;
        if (i32 < 0) {
            dVar3.f14105T = 0;
        } else {
            dVar3.f14105T = i32;
        }
        dVar3.f14223k0 = iMax5;
        dVar3.f14224l0 = iMax3;
        BasicMeasure basicMeasure4 = dVar3.f14218f0;
        basicMeasure4.getClass();
        BasicMeasure.b bVar4 = dVar3.f14220h0;
        int size3 = dVar3.f31002e0.size();
        int iM2 = dVar.m();
        int iJ = dVar.j();
        boolean z14 = (i10 & 128) == 128;
        boolean z15 = z14 || (i10 & 64) == 64;
        if (z15) {
            int i33 = 0;
            while (true) {
                if (i33 < size3) {
                    ConstraintWidget constraintWidget = dVar3.f31002e0.get(i33);
                    ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f14095J;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = dimensionBehaviourArr[0];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    boolean z16 = (dimensionBehaviour5 == dimensionBehaviour6) && (dimensionBehaviourArr[1] == dimensionBehaviour6) && constraintWidget.f14099N > 0.0f;
                    if ((constraintWidget.r() && z16) || ((constraintWidget.s() && z16) || (constraintWidget instanceof h) || constraintWidget.r() || constraintWidget.s())) {
                        i14 = 1073741824;
                        z15 = false;
                    } else {
                        i33++;
                    }
                } else {
                    i14 = 1073741824;
                }
            }
        } else {
            i14 = 1073741824;
        }
        if (((mode == i14 && mode2 == i14) || z14) && z15) {
            int iMin2 = Math.min(iArr[0], i26);
            int iMin3 = Math.min(iArr[1], i27);
            if (mode == 1073741824 && dVar.m() != iMin2) {
                dVar3.z(iMin2);
                dVar3.f14219g0.f14186b = true;
            }
            if (mode2 == 1073741824 && dVar.j() != iMin3) {
                dVar3.w(iMin3);
                dVar3.f14219g0.f14186b = true;
            }
            if (mode == 1073741824 && mode2 == 1073741824) {
                boolean z17 = dVar4.f14186b;
                androidx.constraintlayout.solver.widgets.d dVar5 = dVar4.f14185a;
                if (z17 || dVar4.f14187c) {
                    for (ConstraintWidget constraintWidget2 : dVar5.f31002e0) {
                        constraintWidget2.f14112a = false;
                        constraintWidget2.f14118d.n();
                        constraintWidget2.f14120e.m();
                    }
                    i24 = 0;
                    dVar5.f14112a = false;
                    dVar5.f14118d.n();
                    dVar5.f14120e.m();
                    dVar4.f14187c = false;
                } else {
                    i24 = 0;
                }
                dVar4.b(dVar4.f14188d);
                dVar5.f14101P = i24;
                dVar5.f14102Q = i24;
                ConstraintWidget.DimensionBehaviour dimensionBehaviourI = dVar5.i(i24);
                ConstraintWidget.DimensionBehaviour dimensionBehaviourI2 = dVar5.i(1);
                if (dVar4.f14186b) {
                    dVar4.c();
                }
                int iN = dVar5.n();
                int iO = dVar5.o();
                androidx.constraintlayout.solver.widgets.analyzer.h hVar = dVar5.f14118d;
                bVar = bVar4;
                hVar.f14179h.d(iN);
                j jVar = dVar5.f14120e;
                i16 = iM2;
                jVar.f14179h.d(iO);
                dVar4.g();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                i17 = iJ;
                ArrayList<WidgetRun> arrayList2 = dVar4.f14189e;
                basicMeasure = basicMeasure4;
                androidx.constraintlayout.solver.widgets.analyzer.e eVar = hVar.f14176e;
                i15 = size3;
                androidx.constraintlayout.solver.widgets.analyzer.e eVar2 = jVar.f14176e;
                if (dimensionBehaviourI == dimensionBehaviour7 || dimensionBehaviourI2 == dimensionBehaviour7) {
                    if (z14) {
                        Iterator<WidgetRun> it = arrayList2.iterator();
                        while (it.hasNext()) {
                            if (!it.next().k()) {
                                z14 = false;
                                break;
                            }
                        }
                    }
                    if (z14 && dimensionBehaviourI == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                        dVar5.x(ConstraintWidget.DimensionBehaviour.FIXED);
                        dVar5.z(dVar4.d(dVar5, 0));
                        eVar.d(dVar5.m());
                    }
                    if (z14 && dimensionBehaviourI2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                        dVar5.y(ConstraintWidget.DimensionBehaviour.FIXED);
                        dVar5.w(dVar4.d(dVar5, 1));
                        eVar2.d(dVar5.j());
                    }
                } else {
                    mode2 = mode2;
                }
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = dVar5.f14095J;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour8 = dimensionBehaviourArr2[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour9 = ConstraintWidget.DimensionBehaviour.FIXED;
                if (dimensionBehaviour8 == dimensionBehaviour9 || dimensionBehaviour8 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                    int iM3 = dVar5.m() + iN;
                    hVar.f14180i.d(iM3);
                    eVar.d(iM3 - iN);
                    dVar4.g();
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour10 = dimensionBehaviourArr2[1];
                    if (dimensionBehaviour10 == dimensionBehaviour9 || dimensionBehaviour10 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                        int iJ2 = dVar5.j() + iO;
                        jVar.f14180i.d(iJ2);
                        eVar2.d(iJ2 - iO);
                    }
                    dVar4.g();
                    z12 = true;
                } else {
                    z12 = false;
                }
                for (WidgetRun widgetRun : arrayList2) {
                    if (widgetRun.f14173b != dVar5 || widgetRun.f14178g) {
                        widgetRun.e();
                    }
                }
                Iterator<WidgetRun> it2 = arrayList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z13 = true;
                        break;
                    }
                    WidgetRun next = it2.next();
                    if (z12 || next.f14173b != dVar5) {
                        if (!next.f14179h.f14169j || ((!next.f14180i.f14169j && !(next instanceof androidx.constraintlayout.solver.widgets.analyzer.f)) || (!next.f14176e.f14169j && !(next instanceof androidx.constraintlayout.solver.widgets.analyzer.b) && !(next instanceof androidx.constraintlayout.solver.widgets.analyzer.f)))) {
                            z13 = false;
                            break;
                        }
                    }
                }
                dVar5.x(dimensionBehaviourI);
                dVar5.y(dimensionBehaviourI2);
                dVar3 = dVar;
                zF = z13;
                i21 = mode2;
                i23 = 1073741824;
                i18 = 2;
            } else {
                basicMeasure = basicMeasure4;
                i21 = mode2;
                bVar = bVar4;
                i15 = size3;
                i17 = iJ;
                i16 = iM2;
                boolean z18 = dVar4.f14186b;
                androidx.constraintlayout.solver.widgets.d dVar6 = dVar4.f14185a;
                if (z18) {
                    for (ConstraintWidget constraintWidget3 : dVar6.f31002e0) {
                        constraintWidget3.f14112a = false;
                        androidx.constraintlayout.solver.widgets.analyzer.h hVar2 = constraintWidget3.f14118d;
                        hVar2.f14176e.f14169j = false;
                        hVar2.f14178g = false;
                        hVar2.n();
                        j jVar2 = constraintWidget3.f14120e;
                        jVar2.f14176e.f14169j = false;
                        jVar2.f14178g = false;
                        jVar2.m();
                    }
                    i22 = 0;
                    dVar6.f14112a = false;
                    androidx.constraintlayout.solver.widgets.analyzer.h hVar3 = dVar6.f14118d;
                    hVar3.f14176e.f14169j = false;
                    hVar3.f14178g = false;
                    hVar3.n();
                    j jVar3 = dVar6.f14120e;
                    jVar3.f14176e.f14169j = false;
                    jVar3.f14178g = false;
                    jVar3.m();
                    dVar4.c();
                } else {
                    i22 = 0;
                }
                dVar4.b(dVar4.f14188d);
                dVar6.f14101P = i22;
                dVar6.f14102Q = i22;
                dVar6.f14118d.f14179h.d(i22);
                dVar6.f14120e.f14179h.d(i22);
                i23 = 1073741824;
                dVar3 = dVar;
                if (mode == 1073741824) {
                    zF = dVar3.F(i22, z14);
                    i18 = 1;
                } else {
                    zF = true;
                    i18 = 0;
                }
                if (i21 == 1073741824) {
                    zF &= dVar3.F(1, z14);
                    i18++;
                }
            }
            if (zF) {
                dVar3.A(mode == i23, i21 == i23);
            }
        } else {
            basicMeasure = basicMeasure4;
            bVar = bVar4;
            i15 = size3;
            i16 = iM2;
            i17 = iJ;
            zF = false;
            i18 = 0;
        }
        if (zF && i18 == 2) {
            return;
        }
        if (i15 > 0) {
            int size4 = dVar3.f31002e0.size();
            BasicMeasure.b bVar5 = dVar3.f14220h0;
            int i34 = 0;
            while (i34 < size4) {
                ConstraintWidget constraintWidget4 = dVar3.f31002e0.get(i34);
                if ((constraintWidget4 instanceof androidx.constraintlayout.solver.widgets.f) || (constraintWidget4.f14118d.f14176e.f14169j && constraintWidget4.f14120e.f14176e.f14169j)) {
                    basicMeasure3 = basicMeasure;
                } else {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviourI3 = constraintWidget4.i(0);
                    ConstraintWidget.DimensionBehaviour dimensionBehaviourI4 = constraintWidget4.i(1);
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour11 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviourI3 != dimensionBehaviour11 || constraintWidget4.f14125j == 1 || dimensionBehaviourI4 != dimensionBehaviour11 || constraintWidget4.f14126k == 1) {
                        basicMeasure3 = basicMeasure;
                        basicMeasure3.a(bVar5, constraintWidget4, false);
                    } else {
                        basicMeasure3 = basicMeasure;
                    }
                }
                i34++;
                basicMeasure = basicMeasure3;
            }
            basicMeasure2 = basicMeasure;
            ConstraintLayout constraintLayout = ((c) bVar5).f14382a;
            int childCount2 = constraintLayout.getChildCount();
            for (int i35 = 0; i35 < childCount2; i35++) {
                View childAt = constraintLayout.getChildAt(i35);
                if (childAt instanceof f) {
                    f fVar = (f) childAt;
                    if (fVar.f14508b != null) {
                        b bVar6 = (b) fVar.getLayoutParams();
                        b bVar7 = (b) fVar.f14508b.getLayoutParams();
                        ConstraintWidget constraintWidget5 = bVar7.f14366l0;
                        constraintWidget5.f14109X = 0;
                        ConstraintWidget constraintWidget6 = bVar6.f14366l0;
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour12 = constraintWidget6.f14095J[0];
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour13 = ConstraintWidget.DimensionBehaviour.FIXED;
                        if (dimensionBehaviour12 != dimensionBehaviour13) {
                            constraintWidget6.z(constraintWidget5.m());
                        }
                        ConstraintWidget constraintWidget7 = bVar6.f14366l0;
                        if (constraintWidget7.f14095J[1] != dimensionBehaviour13) {
                            constraintWidget7.w(bVar7.f14366l0.j());
                        }
                        bVar7.f14366l0.f14109X = 8;
                    }
                }
            }
            ArrayList<androidx.constraintlayout.widget.b> arrayList3 = constraintLayout.f14302b;
            int size5 = arrayList3.size();
            if (size5 > 0) {
                for (int i36 = 0; i36 < size5; i36++) {
                    arrayList3.get(i36).getClass();
                }
            }
        } else {
            basicMeasure2 = basicMeasure;
        }
        int i37 = dVar3.f14229q0;
        ArrayList<ConstraintWidget> arrayList4 = basicMeasure2.f14147a;
        int size6 = arrayList4.size();
        int i38 = i16;
        int i39 = i17;
        if (i15 > 0) {
            basicMeasure2.b(dVar3, i38, i39);
        }
        if (size6 > 0) {
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr3 = dVar3.f14095J;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour14 = dimensionBehaviourArr3[0];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour15 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            boolean z19 = dimensionBehaviour14 == dimensionBehaviour15;
            boolean z20 = dimensionBehaviourArr3[1] == dimensionBehaviour15;
            int iM4 = dVar.m();
            androidx.constraintlayout.solver.widgets.d dVar7 = basicMeasure2.f14149c;
            int iMax7 = Math.max(iM4, dVar7.f14104S);
            int iMax8 = Math.max(dVar.j(), dVar7.f14105T);
            int i40 = 0;
            boolean zA = false;
            while (i40 < size6) {
                ConstraintWidget constraintWidget8 = arrayList4.get(i40);
                if (constraintWidget8 instanceof h) {
                    int iM5 = constraintWidget8.m();
                    int iJ3 = constraintWidget8.j();
                    bVar3 = bVar;
                    boolean zA2 = zA | basicMeasure2.a(bVar3, constraintWidget8, true);
                    int iM6 = constraintWidget8.m();
                    boolean z21 = zA2;
                    int iJ4 = constraintWidget8.j();
                    if (iM6 != iM5) {
                        constraintWidget8.z(iM6);
                        if (z19 && constraintWidget8.n() + constraintWidget8.f14097L > iMax7) {
                            iMax7 = Math.max(iMax7, constraintWidget8.h(ConstraintAnchor.Type.RIGHT).c() + constraintWidget8.n() + constraintWidget8.f14097L);
                        }
                        z21 = true;
                    }
                    if (iJ4 != iJ3) {
                        constraintWidget8.w(iJ4);
                        if (z20 && constraintWidget8.o() + constraintWidget8.f14098M > iMax8) {
                            iMax8 = Math.max(iMax8, constraintWidget8.h(ConstraintAnchor.Type.BOTTOM).c() + constraintWidget8.o() + constraintWidget8.f14098M);
                        }
                        z21 = true;
                    }
                    zA = z21 | ((h) constraintWidget8).f14288m0;
                } else {
                    bVar3 = bVar;
                }
                i40++;
                bVar = bVar3;
                i37 = i37;
            }
            int i41 = i37;
            BasicMeasure.b bVar8 = bVar;
            int i42 = 0;
            for (int i43 = 2; i42 < i43; i43 = 2) {
                int i44 = 0;
                while (i44 < size6) {
                    ConstraintWidget constraintWidget9 = arrayList4.get(i44);
                    if ((!(constraintWidget9 instanceof p159k0.a) || (constraintWidget9 instanceof h)) && !(constraintWidget9 instanceof androidx.constraintlayout.solver.widgets.f)) {
                        if (constraintWidget9.f14109X != 8 && ((!constraintWidget9.f14118d.f14176e.f14169j || !constraintWidget9.f14120e.f14176e.f14169j) && !(constraintWidget9 instanceof h))) {
                            int iM7 = constraintWidget9.m();
                            int iJ5 = constraintWidget9.j();
                            arrayList = arrayList4;
                            int i45 = constraintWidget9.f14103R;
                            i20 = size6;
                            zA |= basicMeasure2.a(bVar8, constraintWidget9, true);
                            int iM8 = constraintWidget9.m();
                            bVar2 = bVar8;
                            int iJ6 = constraintWidget9.j();
                            if (iM8 != iM7) {
                                constraintWidget9.z(iM8);
                                if (z19 && constraintWidget9.n() + constraintWidget9.f14097L > iMax7) {
                                    iMax7 = Math.max(iMax7, constraintWidget9.h(ConstraintAnchor.Type.RIGHT).c() + constraintWidget9.n() + constraintWidget9.f14097L);
                                }
                                zA = true;
                            }
                            if (iJ6 != iJ5) {
                                constraintWidget9.w(iJ6);
                                if (z20 && constraintWidget9.o() + constraintWidget9.f14098M > iMax8) {
                                    iMax8 = Math.max(iMax8, constraintWidget9.h(ConstraintAnchor.Type.BOTTOM).c() + constraintWidget9.o() + constraintWidget9.f14098M);
                                }
                                zA = true;
                            }
                            if (constraintWidget9.f14138w && i45 != constraintWidget9.f14103R) {
                                zA = true;
                            }
                        }
                        i44++;
                        arrayList4 = arrayList;
                        size6 = i20;
                        bVar8 = bVar2;
                    }
                    bVar2 = bVar8;
                    arrayList = arrayList4;
                    i20 = size6;
                    i44++;
                    arrayList4 = arrayList;
                    size6 = i20;
                    bVar8 = bVar2;
                }
                ArrayList<ConstraintWidget> arrayList5 = arrayList4;
                int i46 = size6;
                if (zA) {
                    basicMeasure2.b(dVar, i38, i39);
                    zA = false;
                }
                i42++;
                arrayList4 = arrayList5;
                size6 = i46;
            }
            dVar2 = dVar;
            if (zA) {
                basicMeasure2.b(dVar2, i38, i39);
                if (dVar.m() < iMax7) {
                    dVar2.z(iMax7);
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (dVar.j() < iMax8) {
                    dVar2.w(iMax8);
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (z11) {
                    basicMeasure2.b(dVar2, i38, i39);
                }
            }
            i19 = i41;
        } else {
            dVar2 = dVar3;
            i19 = i37;
        }
        dVar2.f14229q0 = i19;
        androidx.constraintlayout.solver.c.f14046p = (i19 & 256) == 256;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<androidx.constraintlayout.widget.b> arrayList = this.f14302b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.get(i10).getClass();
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
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i12 = Integer.parseInt(strArrSplit[0]);
                        int i13 = Integer.parseInt(strArrSplit[1]);
                        int i14 = Integer.parseInt(strArrSplit[2]);
                        int i15 = (int) ((i12 / 1080.0f) * width);
                        int i16 = (int) ((i13 / 1920.0f) * height);
                        int i17 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f10 = i15;
                        float f11 = i16;
                        float f12 = i15 + ((int) ((i14 / 1080.0f) * width));
                        canvas.drawLine(f10, f11, f12, f11, paint);
                        float f13 = i16 + i17;
                        canvas.drawLine(f12, f11, f12, f13, paint);
                        canvas.drawLine(f12, f13, f10, f13, paint);
                        canvas.drawLine(f10, f13, f10, f11, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f10, f11, f12, f13, paint);
                        canvas.drawLine(f10, f13, f12, f11, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.f14308h = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public int getMaxHeight() {
        return this.f14307g;
    }

    public int getMaxWidth() {
        return this.f14306f;
    }

    public int getMinHeight() {
        return this.f14305e;
    }

    public int getMinWidth() {
        return this.f14304d;
    }

    public int getOptimizationLevel() {
        return this.f14303c.f14229q0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            b bVar = (b) childAt.getLayoutParams();
            ConstraintWidget constraintWidget = bVar.f14366l0;
            if ((childAt.getVisibility() != 8 || bVar.f14341Y || bVar.f14342Z || zIsInEditMode) && !bVar.f14344a0) {
                int iN = constraintWidget.n();
                int iO = constraintWidget.o();
                int iM = constraintWidget.m() + iN;
                int iJ = constraintWidget.j() + iO;
                childAt.layout(iN, iO, iM, iJ);
                if ((childAt instanceof f) && (content = ((f) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iN, iO, iM, iJ);
                }
            }
        }
        ArrayList<androidx.constraintlayout.widget.b> arrayList = this.f14302b;
        int size = arrayList.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                arrayList.get(i15).getClass();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:118:0x0207  */
    /* JADX WARN: Code duplicated, block: B:168:0x032a  */
    /* JADX WARN: Code duplicated, block: B:170:0x0334  */
    /* JADX WARN: Code duplicated, block: B:171:0x0344  */
    /* JADX WARN: Code duplicated, block: B:177:0x0364  */
    /* JADX WARN: Code duplicated, block: B:179:0x036e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0380  */
    /* JADX WARN: Code duplicated, block: B:187:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:189:0x03af  */
    /* JADX WARN: Code duplicated, block: B:190:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:197:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:205:0x0437  */
    /* JADX WARN: Code duplicated, block: B:208:0x043f  */
    /* JADX WARN: Code duplicated, block: B:280:0x0576  */
    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        androidx.constraintlayout.solver.widgets.d dVar;
        boolean z10;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        int i12;
        androidx.constraintlayout.solver.widgets.d dVar2;
        ConstraintWidget constraintWidget;
        int i13;
        int i14;
        ConstraintWidget constraintWidget2;
        int i15;
        int i16;
        ConstraintWidget constraintWidget3;
        int i17;
        float f10;
        View view;
        ConstraintWidget constraintWidget4;
        ConstraintWidget constraintWidget5;
        ConstraintWidget constraintWidget6;
        ConstraintWidget constraintWidget7;
        int i18;
        int i19;
        int i20;
        float fAbs;
        int i21;
        ArrayList<androidx.constraintlayout.widget.b> arrayList;
        int i22;
        ArrayList<androidx.constraintlayout.widget.b> arrayList2;
        ConstraintWidget constraintWidget8;
        ConstraintLayout constraintLayout = this;
        int i23 = 0;
        boolean z11 = (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
        androidx.constraintlayout.solver.widgets.d dVar3 = constraintLayout.f14303c;
        dVar3.f14221i0 = z11;
        if (constraintLayout.f14308h) {
            constraintLayout.f14308h = false;
            int childCount = getChildCount();
            int i24 = 0;
            while (true) {
                if (i24 >= childCount) {
                    z10 = false;
                    break;
                } else {
                    if (constraintLayout.getChildAt(i24).isLayoutRequested()) {
                        z10 = true;
                        break;
                    }
                    i24++;
                }
            }
            if (z10) {
                boolean zIsInEditMode = isInEditMode();
                int childCount2 = getChildCount();
                for (int i25 = 0; i25 < childCount2; i25++) {
                    ConstraintWidget constraintWidgetB = constraintLayout.b(constraintLayout.getChildAt(i25));
                    if (constraintWidgetB != null) {
                        constraintWidgetB.t();
                    }
                }
                SparseArray<View> sparseArray = constraintLayout.f14301a;
                if (zIsInEditMode) {
                    for (int i26 = 0; i26 < childCount2; i26++) {
                        View childAt = constraintLayout.getChildAt(i26);
                        try {
                            String resourceName = getResources().getResourceName(childAt.getId());
                            Integer numValueOf = Integer.valueOf(childAt.getId());
                            if (resourceName != null) {
                                if (constraintLayout.f14313m == null) {
                                    constraintLayout.f14313m = new HashMap<>();
                                }
                                int iIndexOf = resourceName.indexOf(W0.f24417c);
                                constraintLayout.f14313m.put(iIndexOf != -1 ? resourceName.substring(iIndexOf + 1) : resourceName, numValueOf);
                            }
                            int iIndexOf2 = resourceName.indexOf(47);
                            if (iIndexOf2 != -1) {
                                resourceName = resourceName.substring(iIndexOf2 + 1);
                            }
                            int id2 = childAt.getId();
                            if (id2 != 0) {
                                View viewFindViewById = sparseArray.get(id2);
                                if (viewFindViewById == null && (viewFindViewById = constraintLayout.findViewById(id2)) != null && viewFindViewById != constraintLayout && viewFindViewById.getParent() == constraintLayout) {
                                    constraintLayout.onViewAdded(viewFindViewById);
                                }
                                constraintWidget8 = viewFindViewById == constraintLayout ? dVar3 : viewFindViewById == null ? null : ((b) viewFindViewById.getLayoutParams()).f14366l0;
                            }
                            constraintWidget8.f14110Y = resourceName;
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                }
                if (constraintLayout.f14312l != -1) {
                    for (int i27 = 0; i27 < childCount2; i27++) {
                        View childAt2 = constraintLayout.getChildAt(i27);
                        if (childAt2.getId() == constraintLayout.f14312l && (childAt2 instanceof d)) {
                            constraintLayout.f14310j = ((d) childAt2).getConstraintSet();
                        }
                    }
                }
                androidx.constraintlayout.widget.c cVar = constraintLayout.f14310j;
                if (cVar != null) {
                    cVar.a(constraintLayout);
                }
                dVar3.f31002e0.clear();
                ArrayList<androidx.constraintlayout.widget.b> arrayList3 = constraintLayout.f14302b;
                int size = arrayList3.size();
                if (size > 0) {
                    int i28 = 0;
                    while (i28 < size) {
                        androidx.constraintlayout.widget.b bVar = arrayList3.get(i28);
                        if (bVar.isInEditMode()) {
                            bVar.setIds(bVar.f14396e);
                        }
                        p159k0.a aVar = bVar.f14395d;
                        if (aVar == null) {
                            arrayList = arrayList3;
                            i22 = size;
                        } else {
                            aVar.f31001f0 = i23;
                            Arrays.fill(aVar.f31000e0, (Object) null);
                            int i29 = 0;
                            while (i29 < bVar.f14393b) {
                                int i30 = bVar.f14392a[i29];
                                View view2 = constraintLayout.f14301a.get(i30);
                                if (view2 == null) {
                                    Integer numValueOf2 = Integer.valueOf(i30);
                                    HashMap<Integer, String> map = bVar.f14397f;
                                    String str = map.get(numValueOf2);
                                    arrayList2 = arrayList3;
                                    int iD = bVar.d(constraintLayout, str);
                                    if (iD != 0) {
                                        bVar.f14392a[i29] = iD;
                                        map.put(Integer.valueOf(iD), str);
                                        view2 = constraintLayout.f14301a.get(iD);
                                    }
                                } else {
                                    arrayList2 = arrayList3;
                                }
                                if (view2 != null) {
                                    p159k0.a aVar2 = bVar.f14395d;
                                    ConstraintWidget constraintWidgetB2 = constraintLayout.b(view2);
                                    aVar2.getClass();
                                    if (constraintWidgetB2 != aVar2 && constraintWidgetB2 != null) {
                                        int i31 = aVar2.f31001f0 + 1;
                                        ConstraintWidget[] constraintWidgetArr = aVar2.f31000e0;
                                        if (i31 > constraintWidgetArr.length) {
                                            aVar2.f31000e0 = (ConstraintWidget[]) Arrays.copyOf(constraintWidgetArr, constraintWidgetArr.length * 2);
                                        }
                                        ConstraintWidget[] constraintWidgetArr2 = aVar2.f31000e0;
                                        int i32 = aVar2.f31001f0;
                                        constraintWidgetArr2[i32] = constraintWidgetB2;
                                        aVar2.f31001f0 = i32 + 1;
                                    }
                                }
                                i29++;
                                arrayList3 = arrayList2;
                                size = size;
                            }
                            arrayList = arrayList3;
                            i22 = size;
                            bVar.f14395d.C();
                        }
                        i28++;
                        arrayList3 = arrayList;
                        size = i22;
                        i23 = 0;
                    }
                }
                for (int i33 = 0; i33 < childCount2; i33++) {
                    View childAt3 = constraintLayout.getChildAt(i33);
                    if (childAt3 instanceof f) {
                        f fVar = (f) childAt3;
                        if (fVar.f14507a == -1 && !fVar.isInEditMode()) {
                            fVar.setVisibility(fVar.f14509c);
                        }
                        View viewFindViewById2 = constraintLayout.findViewById(fVar.f14507a);
                        fVar.f14508b = viewFindViewById2;
                        if (viewFindViewById2 != null) {
                            ((b) viewFindViewById2.getLayoutParams()).f14344a0 = true;
                            fVar.f14508b.setVisibility(0);
                            fVar.setVisibility(0);
                        }
                    }
                }
                SparseArray<ConstraintWidget> sparseArray2 = constraintLayout.f14314n;
                sparseArray2.clear();
                sparseArray2.put(0, dVar3);
                sparseArray2.put(getId(), dVar3);
                for (int i34 = 0; i34 < childCount2; i34++) {
                    View childAt4 = constraintLayout.getChildAt(i34);
                    sparseArray2.put(childAt4.getId(), constraintLayout.b(childAt4));
                }
                int i35 = 0;
                while (i35 < childCount2) {
                    View childAt5 = constraintLayout.getChildAt(i35);
                    ConstraintWidget constraintWidgetB3 = constraintLayout.b(childAt5);
                    if (constraintWidgetB3 == null) {
                        dVar2 = dVar3;
                        i12 = childCount2;
                    } else {
                        b bVar2 = (b) childAt5.getLayoutParams();
                        dVar3.f31002e0.add(constraintWidgetB3);
                        ConstraintWidget constraintWidget9 = constraintWidgetB3.f14096K;
                        if (constraintWidget9 != null) {
                            ((p159k0.b) constraintWidget9).f31002e0.remove(constraintWidgetB3);
                            constraintWidgetB3.f14096K = null;
                        }
                        constraintWidgetB3.f14096K = dVar3;
                        bVar2.a();
                        constraintWidgetB3.f14109X = childAt5.getVisibility();
                        if (bVar2.f14344a0) {
                            constraintWidgetB3.f14139x = true;
                            constraintWidgetB3.f14109X = 8;
                        }
                        constraintWidgetB3.f14108W = childAt5;
                        if (childAt5 instanceof androidx.constraintlayout.widget.b) {
                            ((androidx.constraintlayout.widget.b) childAt5).f(constraintWidgetB3, dVar3.f14221i0);
                        }
                        if (bVar2.f14341Y) {
                            androidx.constraintlayout.solver.widgets.f fVar2 = (androidx.constraintlayout.solver.widgets.f) constraintWidgetB3;
                            int i36 = bVar2.f14360i0;
                            int i37 = bVar2.f14362j0;
                            float f11 = bVar2.f14364k0;
                            if (f11 != -1.0f) {
                                if (f11 > -1.0f) {
                                    fVar2.f14275e0 = f11;
                                    fVar2.f14276f0 = -1;
                                    fVar2.f14277g0 = -1;
                                }
                            } else if (i36 != -1) {
                                if (i36 > -1) {
                                    fVar2.f14275e0 = -1.0f;
                                    fVar2.f14276f0 = i36;
                                    fVar2.f14277g0 = -1;
                                }
                            } else if (i37 != -1 && i37 > -1) {
                                fVar2.f14275e0 = -1.0f;
                                fVar2.f14276f0 = -1;
                                fVar2.f14277g0 = i37;
                            }
                            dVar2 = dVar3;
                            i12 = childCount2;
                        } else {
                            int i38 = bVar2.f14346b0;
                            int i39 = bVar2.f14348c0;
                            int i40 = bVar2.f14350d0;
                            int i41 = bVar2.f14352e0;
                            i12 = childCount2;
                            int i42 = bVar2.f14354f0;
                            int i43 = bVar2.f14356g0;
                            float f12 = bVar2.f14358h0;
                            int i44 = bVar2.f14367m;
                            dVar2 = dVar3;
                            if (i44 != -1) {
                                ConstraintWidget constraintWidget10 = sparseArray2.get(i44);
                                if (constraintWidget10 != null) {
                                    float f13 = bVar2.f14369o;
                                    int i45 = bVar2.f14368n;
                                    ConstraintAnchor.Type type = ConstraintAnchor.Type.CENTER;
                                    constraintWidgetB3.p(type, constraintWidget10, type, i45, 0);
                                    constraintWidgetB3.f14137v = f13;
                                }
                            } else {
                                int i46 = -1;
                                if (i38 != -1) {
                                    ConstraintWidget constraintWidget11 = sparseArray2.get(i38);
                                    if (constraintWidget11 != null) {
                                        ConstraintAnchor.Type type2 = ConstraintAnchor.Type.LEFT;
                                        constraintWidgetB3.p(type2, constraintWidget11, type2, ((ViewGroup.MarginLayoutParams) bVar2).leftMargin, i42);
                                    }
                                } else if (i39 == -1) {
                                    if (i40 != i46) {
                                        constraintWidget7 = sparseArray2.get(i40);
                                        if (constraintWidget7 != null) {
                                            constraintWidgetB3.p(ConstraintAnchor.Type.RIGHT, constraintWidget7, ConstraintAnchor.Type.LEFT, ((ViewGroup.MarginLayoutParams) bVar2).rightMargin, i43);
                                        }
                                    } else if (i41 != i46 && (constraintWidget = sparseArray2.get(i41)) != null) {
                                        ConstraintAnchor.Type type3 = ConstraintAnchor.Type.RIGHT;
                                        constraintWidgetB3.p(type3, constraintWidget, type3, ((ViewGroup.MarginLayoutParams) bVar2).rightMargin, i43);
                                    }
                                    i13 = bVar2.f14357h;
                                    if (i13 != -1) {
                                        constraintWidget6 = sparseArray2.get(i13);
                                        if (constraintWidget6 != null) {
                                            ConstraintAnchor.Type type4 = ConstraintAnchor.Type.TOP;
                                            constraintWidgetB3.p(type4, constraintWidget6, type4, ((ViewGroup.MarginLayoutParams) bVar2).topMargin, bVar2.f14375u);
                                        }
                                    } else {
                                        i14 = bVar2.f14359i;
                                        if (i14 != -1 && (constraintWidget2 = sparseArray2.get(i14)) != null) {
                                            constraintWidgetB3.p(ConstraintAnchor.Type.TOP, constraintWidget2, ConstraintAnchor.Type.BOTTOM, ((ViewGroup.MarginLayoutParams) bVar2).topMargin, bVar2.f14375u);
                                        }
                                    }
                                    i15 = bVar2.f14361j;
                                    if (i15 != -1) {
                                        constraintWidget5 = sparseArray2.get(i15);
                                        if (constraintWidget5 != null) {
                                            constraintWidgetB3.p(ConstraintAnchor.Type.BOTTOM, constraintWidget5, ConstraintAnchor.Type.TOP, ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin, bVar2.f14377w);
                                        }
                                    } else {
                                        i16 = bVar2.f14363k;
                                        if (i16 != -1 && (constraintWidget3 = sparseArray2.get(i16)) != null) {
                                            ConstraintAnchor.Type type5 = ConstraintAnchor.Type.BOTTOM;
                                            constraintWidgetB3.p(type5, constraintWidget3, type5, ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin, bVar2.f14377w);
                                        }
                                    }
                                    i17 = bVar2.f14365l;
                                    if (i17 != -1) {
                                        view = sparseArray.get(i17);
                                        constraintWidget4 = sparseArray2.get(bVar2.f14365l);
                                        if (constraintWidget4 != null && view != null && (view.getLayoutParams() instanceof b)) {
                                            b bVar3 = (b) view.getLayoutParams();
                                            bVar2.f14340X = true;
                                            bVar3.f14340X = true;
                                            ConstraintAnchor.Type type6 = ConstraintAnchor.Type.BASELINE;
                                            constraintWidgetB3.h(type6).b(constraintWidget4.h(type6), 0, -1, true);
                                            constraintWidgetB3.f14138w = true;
                                            bVar3.f14366l0.f14138w = true;
                                            constraintWidgetB3.h(ConstraintAnchor.Type.TOP).h();
                                            constraintWidgetB3.h(ConstraintAnchor.Type.BOTTOM).h();
                                        }
                                    }
                                    if (f12 >= 0.0f) {
                                        constraintWidgetB3.f14106U = f12;
                                    }
                                    f10 = bVar2.f14317A;
                                    if (f10 >= 0.0f) {
                                        constraintWidgetB3.f14107V = f10;
                                    }
                                } else {
                                    ConstraintWidget constraintWidget12 = sparseArray2.get(i39);
                                    if (constraintWidget12 != null) {
                                        constraintWidgetB3.p(ConstraintAnchor.Type.LEFT, constraintWidget12, ConstraintAnchor.Type.RIGHT, ((ViewGroup.MarginLayoutParams) bVar2).leftMargin, i42);
                                    }
                                }
                                i46 = -1;
                                if (i40 != i46) {
                                    constraintWidget7 = sparseArray2.get(i40);
                                    if (constraintWidget7 != null) {
                                        constraintWidgetB3.p(ConstraintAnchor.Type.RIGHT, constraintWidget7, ConstraintAnchor.Type.LEFT, ((ViewGroup.MarginLayoutParams) bVar2).rightMargin, i43);
                                    }
                                } else if (i41 != i46) {
                                    ConstraintAnchor.Type type7 = ConstraintAnchor.Type.RIGHT;
                                    constraintWidgetB3.p(type7, constraintWidget, type7, ((ViewGroup.MarginLayoutParams) bVar2).rightMargin, i43);
                                }
                                i13 = bVar2.f14357h;
                                if (i13 != -1) {
                                    constraintWidget6 = sparseArray2.get(i13);
                                    if (constraintWidget6 != null) {
                                        ConstraintAnchor.Type type8 = ConstraintAnchor.Type.TOP;
                                        constraintWidgetB3.p(type8, constraintWidget6, type8, ((ViewGroup.MarginLayoutParams) bVar2).topMargin, bVar2.f14375u);
                                    }
                                } else {
                                    i14 = bVar2.f14359i;
                                    if (i14 != -1) {
                                        constraintWidgetB3.p(ConstraintAnchor.Type.TOP, constraintWidget2, ConstraintAnchor.Type.BOTTOM, ((ViewGroup.MarginLayoutParams) bVar2).topMargin, bVar2.f14375u);
                                    }
                                }
                                i15 = bVar2.f14361j;
                                if (i15 != -1) {
                                    constraintWidget5 = sparseArray2.get(i15);
                                    if (constraintWidget5 != null) {
                                        constraintWidgetB3.p(ConstraintAnchor.Type.BOTTOM, constraintWidget5, ConstraintAnchor.Type.TOP, ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin, bVar2.f14377w);
                                    }
                                } else {
                                    i16 = bVar2.f14363k;
                                    if (i16 != -1) {
                                        ConstraintAnchor.Type type9 = ConstraintAnchor.Type.BOTTOM;
                                        constraintWidgetB3.p(type9, constraintWidget3, type9, ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin, bVar2.f14377w);
                                    }
                                }
                                i17 = bVar2.f14365l;
                                if (i17 != -1) {
                                    view = sparseArray.get(i17);
                                    constraintWidget4 = sparseArray2.get(bVar2.f14365l);
                                    if (constraintWidget4 != null) {
                                        b bVar4 = (b) view.getLayoutParams();
                                        bVar2.f14340X = true;
                                        bVar4.f14340X = true;
                                        ConstraintAnchor.Type type10 = ConstraintAnchor.Type.BASELINE;
                                        constraintWidgetB3.h(type10).b(constraintWidget4.h(type10), 0, -1, true);
                                        constraintWidgetB3.f14138w = true;
                                        bVar4.f14366l0.f14138w = true;
                                        constraintWidgetB3.h(ConstraintAnchor.Type.TOP).h();
                                        constraintWidgetB3.h(ConstraintAnchor.Type.BOTTOM).h();
                                    }
                                }
                                if (f12 >= 0.0f) {
                                    constraintWidgetB3.f14106U = f12;
                                }
                                f10 = bVar2.f14317A;
                                if (f10 >= 0.0f) {
                                    constraintWidgetB3.f14107V = f10;
                                }
                            }
                            if (zIsInEditMode && ((i21 = bVar2.f14332P) != -1 || bVar2.f14333Q != -1)) {
                                int i47 = bVar2.f14333Q;
                                constraintWidgetB3.f14101P = i21;
                                constraintWidgetB3.f14102Q = i47;
                            }
                            if (bVar2.f14338V) {
                                constraintWidgetB3.x(ConstraintWidget.DimensionBehaviour.FIXED);
                                constraintWidgetB3.z(((ViewGroup.MarginLayoutParams) bVar2).width);
                                if (((ViewGroup.MarginLayoutParams) bVar2).width == -2) {
                                    constraintWidgetB3.x(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                                }
                            } else if (((ViewGroup.MarginLayoutParams) bVar2).width == -1) {
                                if (bVar2.f14335S) {
                                    constraintWidgetB3.x(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                                } else {
                                    constraintWidgetB3.x(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
                                }
                                constraintWidgetB3.h(ConstraintAnchor.Type.LEFT).f14082e = ((ViewGroup.MarginLayoutParams) bVar2).leftMargin;
                                constraintWidgetB3.h(ConstraintAnchor.Type.RIGHT).f14082e = ((ViewGroup.MarginLayoutParams) bVar2).rightMargin;
                            } else {
                                constraintWidgetB3.x(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                                constraintWidgetB3.z(0);
                            }
                            if (bVar2.f14339W) {
                                i18 = -1;
                                constraintWidgetB3.y(ConstraintWidget.DimensionBehaviour.FIXED);
                                constraintWidgetB3.w(((ViewGroup.MarginLayoutParams) bVar2).height);
                                if (((ViewGroup.MarginLayoutParams) bVar2).height == -2) {
                                    constraintWidgetB3.y(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                                }
                            } else {
                                i18 = -1;
                                if (((ViewGroup.MarginLayoutParams) bVar2).height == -1) {
                                    if (bVar2.f14336T) {
                                        constraintWidgetB3.y(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                                    } else {
                                        constraintWidgetB3.y(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
                                    }
                                    constraintWidgetB3.h(ConstraintAnchor.Type.TOP).f14082e = ((ViewGroup.MarginLayoutParams) bVar2).topMargin;
                                    constraintWidgetB3.h(ConstraintAnchor.Type.BOTTOM).f14082e = ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin;
                                } else {
                                    constraintWidgetB3.y(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                                    constraintWidgetB3.w(0);
                                }
                            }
                            String str2 = bVar2.f14318B;
                            if (str2 == null || str2.length() == 0) {
                                constraintWidgetB3.f14099N = 0.0f;
                            } else {
                                int length = str2.length();
                                int iIndexOf3 = str2.indexOf(44);
                                if (iIndexOf3 <= 0 || iIndexOf3 >= length - 1) {
                                    i19 = i18;
                                    i20 = 0;
                                } else {
                                    String strSubstring = str2.substring(0, iIndexOf3);
                                    i19 = strSubstring.equalsIgnoreCase("W") ? 0 : strSubstring.equalsIgnoreCase("H") ? 1 : i18;
                                    i20 = iIndexOf3 + 1;
                                }
                                int iIndexOf4 = str2.indexOf(58);
                                if (iIndexOf4 < 0 || iIndexOf4 >= length - 1) {
                                    String strSubstring2 = str2.substring(i20);
                                    if (strSubstring2.length() > 0) {
                                        fAbs = Float.parseFloat(strSubstring2);
                                    } else {
                                        fAbs = 0.0f;
                                    }
                                } else {
                                    String strSubstring3 = str2.substring(i20, iIndexOf4);
                                    String strSubstring4 = str2.substring(iIndexOf4 + 1);
                                    if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                                        fAbs = 0.0f;
                                    } else {
                                        try {
                                            float f14 = Float.parseFloat(strSubstring3);
                                            float f15 = Float.parseFloat(strSubstring4);
                                            if (f14 <= 0.0f || f15 <= 0.0f) {
                                                fAbs = 0.0f;
                                            } else {
                                                fAbs = i19 == 1 ? Math.abs(f15 / f14) : Math.abs(f14 / f15);
                                            }
                                        } catch (NumberFormatException unused2) {
                                        }
                                    }
                                }
                                if (fAbs > 0.0f) {
                                    constraintWidgetB3.f14099N = fAbs;
                                    constraintWidgetB3.f14100O = i19;
                                }
                            }
                            float f16 = bVar2.f14320D;
                            float[] fArr = constraintWidgetB3.f14115b0;
                            fArr[0] = f16;
                            fArr[1] = bVar2.f14321E;
                            constraintWidgetB3.f14111Z = bVar2.f14322F;
                            constraintWidgetB3.f14113a0 = bVar2.f14323G;
                            int i48 = bVar2.f14324H;
                            int i49 = bVar2.f14326J;
                            int i50 = bVar2.f14328L;
                            float f17 = bVar2.f14330N;
                            constraintWidgetB3.f14125j = i48;
                            constraintWidgetB3.f14128m = i49;
                            if (i50 == Integer.MAX_VALUE) {
                                i50 = 0;
                            }
                            constraintWidgetB3.f14129n = i50;
                            constraintWidgetB3.f14130o = f17;
                            if (f17 > 0.0f && f17 < 1.0f && i48 == 0) {
                                constraintWidgetB3.f14125j = 2;
                            }
                            int i51 = bVar2.f14325I;
                            int i52 = bVar2.f14327K;
                            int i53 = bVar2.f14329M;
                            float f18 = bVar2.f14331O;
                            constraintWidgetB3.f14126k = i51;
                            constraintWidgetB3.f14131p = i52;
                            if (i53 == Integer.MAX_VALUE) {
                                i53 = 0;
                            }
                            constraintWidgetB3.f14132q = i53;
                            constraintWidgetB3.f14133r = f18;
                            if (f18 > 0.0f && f18 < 1.0f && i51 == 0) {
                                constraintWidgetB3.f14126k = 2;
                            }
                        }
                    }
                    i35++;
                    constraintLayout = this;
                    childCount2 = i12;
                    dVar3 = dVar2;
                }
            }
            dVar = dVar3;
            if (z10) {
                ArrayList<ConstraintWidget> arrayList4 = dVar.f14218f0.f14147a;
                arrayList4.clear();
                int size2 = dVar.f31002e0.size();
                for (int i54 = 0; i54 < size2; i54++) {
                    ConstraintWidget constraintWidget13 = dVar.f31002e0.get(i54);
                    ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget13.f14095J;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = dimensionBehaviourArr[0];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour3 == dimensionBehaviour4 || dimensionBehaviour3 == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_PARENT) || (dimensionBehaviour2 = dimensionBehaviourArr[1]) == dimensionBehaviour4 || dimensionBehaviour2 == dimensionBehaviour) {
                        arrayList4.add(constraintWidget13);
                    }
                }
                dVar.f14219g0.f14186b = true;
            }
        } else {
            dVar = dVar3;
        }
        d(dVar, this.f14309i, i10, i11);
        int iM = dVar.m();
        int iJ = dVar.j();
        boolean z12 = dVar.f14230r0;
        boolean z13 = dVar.f14231s0;
        c cVar2 = this.f14315o;
        int i55 = cVar2.f14386e;
        int iResolveSizeAndState = View.resolveSizeAndState(iM + cVar2.f14385d, i10, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(iJ + i55, i11, 0) & 16777215;
        int iMin = Math.min(this.f14306f, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.f14307g, iResolveSizeAndState2);
        if (z12) {
            iMin |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        }
        if (z13) {
            iMin2 |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        }
        setMeasuredDimension(iMin, iMin2);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        ConstraintWidget constraintWidgetB = b(view);
        if ((view instanceof e) && !(constraintWidgetB instanceof androidx.constraintlayout.solver.widgets.f)) {
            b bVar = (b) view.getLayoutParams();
            androidx.constraintlayout.solver.widgets.f fVar = new androidx.constraintlayout.solver.widgets.f();
            bVar.f14366l0 = fVar;
            bVar.f14341Y = true;
            fVar.C(bVar.f14334R);
        }
        if (view instanceof androidx.constraintlayout.widget.b) {
            androidx.constraintlayout.widget.b bVar2 = (androidx.constraintlayout.widget.b) view;
            bVar2.g();
            ((b) view.getLayoutParams()).f14342Z = true;
            ArrayList<androidx.constraintlayout.widget.b> arrayList = this.f14302b;
            if (!arrayList.contains(bVar2)) {
                arrayList.add(bVar2);
            }
        }
        this.f14301a.put(view.getId(), view);
        this.f14308h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f14301a.remove(view.getId());
        ConstraintWidget constraintWidgetB = b(view);
        this.f14303c.f31002e0.remove(constraintWidgetB);
        constraintWidgetB.f14096K = null;
        this.f14302b.remove(view);
        this.f14308h = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f14308h = true;
        super.requestLayout();
    }

    public void setConstraintSet(androidx.constraintlayout.widget.c cVar) {
        this.f14310j = cVar;
    }

    @Override // android.view.View
    public void setId(int i10) {
        int id2 = getId();
        SparseArray<View> sparseArray = this.f14301a;
        sparseArray.remove(id2);
        super.setId(i10);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i10) {
        if (i10 == this.f14307g) {
            return;
        }
        this.f14307g = i10;
        requestLayout();
    }

    public void setMaxWidth(int i10) {
        if (i10 == this.f14306f) {
            return;
        }
        this.f14306f = i10;
        requestLayout();
    }

    public void setMinHeight(int i10) {
        if (i10 == this.f14305e) {
            return;
        }
        this.f14305e = i10;
        requestLayout();
    }

    public void setMinWidth(int i10) {
        if (i10 == this.f14304d) {
            return;
        }
        this.f14304d = i10;
        requestLayout();
    }

    public void setOnConstraintsChanged(p176l0.b bVar) {
        p176l0.a aVar = this.f14311k;
        if (aVar != null) {
            aVar.getClass();
        }
    }

    public void setOptimizationLevel(int i10) {
        this.f14309i = i10;
        this.f14303c.f14229q0 = i10;
        androidx.constraintlayout.solver.c.f14046p = (i10 & 256) == 256;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
