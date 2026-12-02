package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.RestrictTo;
import androidx.core.view.accessibility.p;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.LayoutManager implements RecyclerView.SmoothScroller.ScrollVectorProvider {
    private BitSet B;
    private boolean G;
    private boolean H;
    private SavedState I;
    private int J;
    private int[] O;

    /* renamed from: t, reason: collision with root package name */
    d[] f4135t;

    /* renamed from: u, reason: collision with root package name */
    f f4136u;

    /* renamed from: v, reason: collision with root package name */
    f f4137v;

    /* renamed from: w, reason: collision with root package name */
    private int f4138w;

    /* renamed from: x, reason: collision with root package name */
    private int f4139x;

    /* renamed from: y, reason: collision with root package name */
    private final androidx.recyclerview.widget.d f4140y;

    /* renamed from: s, reason: collision with root package name */
    private int f4134s = -1;

    /* renamed from: z, reason: collision with root package name */
    boolean f4141z = false;
    boolean A = false;
    int C = -1;
    int D = Integer.MIN_VALUE;
    LazySpanLookup E = new LazySpanLookup();
    private int F = 2;
    private final Rect K = new Rect();
    private final b L = new b();
    private boolean M = false;
    private boolean N = true;
    private final Runnable P = new a();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @SuppressLint({"BanParcelableUsage"})
    @RestrictTo
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: b, reason: collision with root package name */
        int f4148b;

        /* renamed from: e, reason: collision with root package name */
        int f4149e;

        /* renamed from: f, reason: collision with root package name */
        int f4150f;

        /* renamed from: g, reason: collision with root package name */
        int[] f4151g;

        /* renamed from: h, reason: collision with root package name */
        int f4152h;

        /* renamed from: i, reason: collision with root package name */
        int[] f4153i;

        /* renamed from: j, reason: collision with root package name */
        List f4154j;

        /* renamed from: k, reason: collision with root package name */
        boolean f4155k;

        /* renamed from: l, reason: collision with root package name */
        boolean f4156l;

        /* renamed from: m, reason: collision with root package name */
        boolean f4157m;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        static class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        public SavedState() {
        }

        void a() {
            this.f4151g = null;
            this.f4150f = 0;
            this.f4148b = -1;
            this.f4149e = -1;
        }

        void d() {
            this.f4151g = null;
            this.f4150f = 0;
            this.f4152h = 0;
            this.f4153i = null;
            this.f4154j = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeInt(this.f4148b);
            parcel.writeInt(this.f4149e);
            parcel.writeInt(this.f4150f);
            if (this.f4150f > 0) {
                parcel.writeIntArray(this.f4151g);
            }
            parcel.writeInt(this.f4152h);
            if (this.f4152h > 0) {
                parcel.writeIntArray(this.f4153i);
            }
            parcel.writeInt(this.f4155k ? 1 : 0);
            parcel.writeInt(this.f4156l ? 1 : 0);
            parcel.writeInt(this.f4157m ? 1 : 0);
            parcel.writeList(this.f4154j);
        }

        SavedState(Parcel parcel) {
            this.f4148b = parcel.readInt();
            this.f4149e = parcel.readInt();
            int readInt = parcel.readInt();
            this.f4150f = readInt;
            if (readInt > 0) {
                int[] iArr = new int[readInt];
                this.f4151g = iArr;
                parcel.readIntArray(iArr);
            }
            int readInt2 = parcel.readInt();
            this.f4152h = readInt2;
            if (readInt2 > 0) {
                int[] iArr2 = new int[readInt2];
                this.f4153i = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f4155k = parcel.readInt() == 1;
            this.f4156l = parcel.readInt() == 1;
            this.f4157m = parcel.readInt() == 1;
            this.f4154j = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        public SavedState(SavedState savedState) {
            this.f4150f = savedState.f4150f;
            this.f4148b = savedState.f4148b;
            this.f4149e = savedState.f4149e;
            this.f4151g = savedState.f4151g;
            this.f4152h = savedState.f4152h;
            this.f4153i = savedState.f4153i;
            this.f4155k = savedState.f4155k;
            this.f4156l = savedState.f4156l;
            this.f4157m = savedState.f4157m;
            this.f4154j = savedState.f4154j;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.S1();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b {

        /* renamed from: a, reason: collision with root package name */
        int f4159a;

        /* renamed from: b, reason: collision with root package name */
        int f4160b;

        /* renamed from: c, reason: collision with root package name */
        boolean f4161c;

        /* renamed from: d, reason: collision with root package name */
        boolean f4162d;

        /* renamed from: e, reason: collision with root package name */
        boolean f4163e;

        /* renamed from: f, reason: collision with root package name */
        int[] f4164f;

        b() {
            c();
        }

        void a() {
            int m6;
            if (this.f4161c) {
                m6 = StaggeredGridLayoutManager.this.f4136u.i();
            } else {
                m6 = StaggeredGridLayoutManager.this.f4136u.m();
            }
            this.f4160b = m6;
        }

        void b(int i6) {
            if (this.f4161c) {
                this.f4160b = StaggeredGridLayoutManager.this.f4136u.i() - i6;
            } else {
                this.f4160b = StaggeredGridLayoutManager.this.f4136u.m() + i6;
            }
        }

        void c() {
            this.f4159a = -1;
            this.f4160b = Integer.MIN_VALUE;
            this.f4161c = false;
            this.f4162d = false;
            this.f4163e = false;
            int[] iArr = this.f4164f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        void d(d[] dVarArr) {
            int length = dVarArr.length;
            int[] iArr = this.f4164f;
            if (iArr == null || iArr.length < length) {
                this.f4164f = new int[StaggeredGridLayoutManager.this.f4135t.length];
            }
            for (int i6 = 0; i6 < length; i6++) {
                this.f4164f[i6] = dVarArr[i6].p(Integer.MIN_VALUE);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c extends RecyclerView.l {

        /* renamed from: e, reason: collision with root package name */
        d f4166e;

        /* renamed from: f, reason: collision with root package name */
        boolean f4167f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public final int e() {
            d dVar = this.f4166e;
            if (dVar == null) {
                return -1;
            }
            return dVar.f4172e;
        }

        public boolean f() {
            return this.f4167f;
        }

        public c(int i6, int i7) {
            super(i6, i7);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d {

        /* renamed from: a, reason: collision with root package name */
        ArrayList f4168a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        int f4169b = Integer.MIN_VALUE;

        /* renamed from: c, reason: collision with root package name */
        int f4170c = Integer.MIN_VALUE;

        /* renamed from: d, reason: collision with root package name */
        int f4171d = 0;

        /* renamed from: e, reason: collision with root package name */
        final int f4172e;

        d(int i6) {
            this.f4172e = i6;
        }

        void a(View view) {
            c n6 = n(view);
            n6.f4166e = this;
            this.f4168a.add(view);
            this.f4170c = Integer.MIN_VALUE;
            if (this.f4168a.size() == 1) {
                this.f4169b = Integer.MIN_VALUE;
            }
            if (!n6.c() && !n6.b()) {
                return;
            }
            this.f4171d += StaggeredGridLayoutManager.this.f4136u.e(view);
        }

        void b(boolean z6, int i6) {
            int p6;
            if (z6) {
                p6 = l(Integer.MIN_VALUE);
            } else {
                p6 = p(Integer.MIN_VALUE);
            }
            e();
            if (p6 != Integer.MIN_VALUE) {
                if (!z6 || p6 >= StaggeredGridLayoutManager.this.f4136u.i()) {
                    if (!z6 && p6 > StaggeredGridLayoutManager.this.f4136u.m()) {
                        return;
                    }
                    if (i6 != Integer.MIN_VALUE) {
                        p6 += i6;
                    }
                    this.f4170c = p6;
                    this.f4169b = p6;
                }
            }
        }

        void c() {
            LazySpanLookup.FullSpanItem f6;
            ArrayList arrayList = this.f4168a;
            View view = (View) arrayList.get(arrayList.size() - 1);
            c n6 = n(view);
            this.f4170c = StaggeredGridLayoutManager.this.f4136u.d(view);
            if (n6.f4167f && (f6 = StaggeredGridLayoutManager.this.E.f(n6.a())) != null && f6.f4145e == 1) {
                this.f4170c += f6.a(this.f4172e);
            }
        }

        void d() {
            LazySpanLookup.FullSpanItem f6;
            View view = (View) this.f4168a.get(0);
            c n6 = n(view);
            this.f4169b = StaggeredGridLayoutManager.this.f4136u.g(view);
            if (n6.f4167f && (f6 = StaggeredGridLayoutManager.this.E.f(n6.a())) != null && f6.f4145e == -1) {
                this.f4169b -= f6.a(this.f4172e);
            }
        }

        void e() {
            this.f4168a.clear();
            q();
            this.f4171d = 0;
        }

        public int f() {
            if (StaggeredGridLayoutManager.this.f4141z) {
                return i(this.f4168a.size() - 1, -1, true);
            }
            return i(0, this.f4168a.size(), true);
        }

        public int g() {
            if (StaggeredGridLayoutManager.this.f4141z) {
                return i(0, this.f4168a.size(), true);
            }
            return i(this.f4168a.size() - 1, -1, true);
        }

        int h(int i6, int i7, boolean z6, boolean z7, boolean z8) {
            int i8;
            boolean z9;
            int m6 = StaggeredGridLayoutManager.this.f4136u.m();
            int i9 = StaggeredGridLayoutManager.this.f4136u.i();
            if (i7 > i6) {
                i8 = 1;
            } else {
                i8 = -1;
            }
            while (i6 != i7) {
                View view = (View) this.f4168a.get(i6);
                int g6 = StaggeredGridLayoutManager.this.f4136u.g(view);
                int d6 = StaggeredGridLayoutManager.this.f4136u.d(view);
                boolean z10 = false;
                if (!z8 ? g6 < i9 : g6 <= i9) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (!z8 ? d6 > m6 : d6 >= m6) {
                    z10 = true;
                }
                if (z9 && z10) {
                    if (z6 && z7) {
                        if (g6 >= m6 && d6 <= i9) {
                            return StaggeredGridLayoutManager.this.h0(view);
                        }
                    } else {
                        if (z7) {
                            return StaggeredGridLayoutManager.this.h0(view);
                        }
                        if (g6 < m6 || d6 > i9) {
                            return StaggeredGridLayoutManager.this.h0(view);
                        }
                    }
                }
                i6 += i8;
            }
            return -1;
        }

        int i(int i6, int i7, boolean z6) {
            return h(i6, i7, false, false, z6);
        }

        public int j() {
            return this.f4171d;
        }

        int k() {
            int i6 = this.f4170c;
            if (i6 != Integer.MIN_VALUE) {
                return i6;
            }
            c();
            return this.f4170c;
        }

        int l(int i6) {
            int i7 = this.f4170c;
            if (i7 != Integer.MIN_VALUE) {
                return i7;
            }
            if (this.f4168a.size() == 0) {
                return i6;
            }
            c();
            return this.f4170c;
        }

        public View m(int i6, int i7) {
            View view = null;
            if (i7 == -1) {
                int size = this.f4168a.size();
                int i8 = 0;
                while (i8 < size) {
                    View view2 = (View) this.f4168a.get(i8);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f4141z && staggeredGridLayoutManager.h0(view2) <= i6) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f4141z && staggeredGridLayoutManager2.h0(view2) >= i6) || !view2.hasFocusable()) {
                        break;
                    }
                    i8++;
                    view = view2;
                }
                return view;
            }
            int size2 = this.f4168a.size() - 1;
            while (size2 >= 0) {
                View view3 = (View) this.f4168a.get(size2);
                StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                if (staggeredGridLayoutManager3.f4141z && staggeredGridLayoutManager3.h0(view3) >= i6) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                if ((!staggeredGridLayoutManager4.f4141z && staggeredGridLayoutManager4.h0(view3) <= i6) || !view3.hasFocusable()) {
                    break;
                }
                size2--;
                view = view3;
            }
            return view;
        }

        c n(View view) {
            return (c) view.getLayoutParams();
        }

        int o() {
            int i6 = this.f4169b;
            if (i6 != Integer.MIN_VALUE) {
                return i6;
            }
            d();
            return this.f4169b;
        }

        int p(int i6) {
            int i7 = this.f4169b;
            if (i7 != Integer.MIN_VALUE) {
                return i7;
            }
            if (this.f4168a.size() == 0) {
                return i6;
            }
            d();
            return this.f4169b;
        }

        void q() {
            this.f4169b = Integer.MIN_VALUE;
            this.f4170c = Integer.MIN_VALUE;
        }

        void r(int i6) {
            int i7 = this.f4169b;
            if (i7 != Integer.MIN_VALUE) {
                this.f4169b = i7 + i6;
            }
            int i8 = this.f4170c;
            if (i8 != Integer.MIN_VALUE) {
                this.f4170c = i8 + i6;
            }
        }

        void s() {
            int size = this.f4168a.size();
            View view = (View) this.f4168a.remove(size - 1);
            c n6 = n(view);
            n6.f4166e = null;
            if (n6.c() || n6.b()) {
                this.f4171d -= StaggeredGridLayoutManager.this.f4136u.e(view);
            }
            if (size == 1) {
                this.f4169b = Integer.MIN_VALUE;
            }
            this.f4170c = Integer.MIN_VALUE;
        }

        void t() {
            View view = (View) this.f4168a.remove(0);
            c n6 = n(view);
            n6.f4166e = null;
            if (this.f4168a.size() == 0) {
                this.f4170c = Integer.MIN_VALUE;
            }
            if (n6.c() || n6.b()) {
                this.f4171d -= StaggeredGridLayoutManager.this.f4136u.e(view);
            }
            this.f4169b = Integer.MIN_VALUE;
        }

        void u(View view) {
            c n6 = n(view);
            n6.f4166e = this;
            this.f4168a.add(0, view);
            this.f4169b = Integer.MIN_VALUE;
            if (this.f4168a.size() == 1) {
                this.f4170c = Integer.MIN_VALUE;
            }
            if (!n6.c() && !n6.b()) {
                return;
            }
            this.f4171d += StaggeredGridLayoutManager.this.f4136u.e(view);
        }

        void v(int i6) {
            this.f4169b = i6;
            this.f4170c = i6;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i6, int i7) {
        RecyclerView.LayoutManager.c i02 = RecyclerView.LayoutManager.i0(context, attributeSet, i6, i7);
        H2(i02.f4065a);
        J2(i02.f4066b);
        I2(i02.f4067c);
        this.f4140y = new androidx.recyclerview.widget.d();
        a2();
    }

    private void A2(RecyclerView.p pVar, androidx.recyclerview.widget.d dVar) {
        int min;
        int min2;
        if (dVar.f4284a && !dVar.f4292i) {
            if (dVar.f4285b == 0) {
                if (dVar.f4288e == -1) {
                    B2(pVar, dVar.f4290g);
                    return;
                } else {
                    C2(pVar, dVar.f4289f);
                    return;
                }
            }
            if (dVar.f4288e == -1) {
                int i6 = dVar.f4289f;
                int m22 = i6 - m2(i6);
                if (m22 < 0) {
                    min2 = dVar.f4290g;
                } else {
                    min2 = dVar.f4290g - Math.min(m22, dVar.f4285b);
                }
                B2(pVar, min2);
                return;
            }
            int n22 = n2(dVar.f4290g) - dVar.f4290g;
            if (n22 < 0) {
                min = dVar.f4289f;
            } else {
                min = Math.min(n22, dVar.f4285b) + dVar.f4289f;
            }
            C2(pVar, min);
        }
    }

    private void B2(RecyclerView.p pVar, int i6) {
        for (int J = J() - 1; J >= 0; J--) {
            View I = I(J);
            if (this.f4136u.g(I) >= i6 && this.f4136u.q(I) >= i6) {
                c cVar = (c) I.getLayoutParams();
                if (cVar.f4167f) {
                    for (int i7 = 0; i7 < this.f4134s; i7++) {
                        if (this.f4135t[i7].f4168a.size() == 1) {
                            return;
                        }
                    }
                    for (int i8 = 0; i8 < this.f4134s; i8++) {
                        this.f4135t[i8].s();
                    }
                } else if (cVar.f4166e.f4168a.size() != 1) {
                    cVar.f4166e.s();
                } else {
                    return;
                }
                m1(I, pVar);
            } else {
                return;
            }
        }
    }

    private void C2(RecyclerView.p pVar, int i6) {
        while (J() > 0) {
            View I = I(0);
            if (this.f4136u.d(I) <= i6 && this.f4136u.p(I) <= i6) {
                c cVar = (c) I.getLayoutParams();
                if (cVar.f4167f) {
                    for (int i7 = 0; i7 < this.f4134s; i7++) {
                        if (this.f4135t[i7].f4168a.size() == 1) {
                            return;
                        }
                    }
                    for (int i8 = 0; i8 < this.f4134s; i8++) {
                        this.f4135t[i8].t();
                    }
                } else if (cVar.f4166e.f4168a.size() != 1) {
                    cVar.f4166e.t();
                } else {
                    return;
                }
                m1(I, pVar);
            } else {
                return;
            }
        }
    }

    private void D2() {
        if (this.f4137v.k() != 1073741824) {
            int J = J();
            float f6 = 0.0f;
            for (int i6 = 0; i6 < J; i6++) {
                View I = I(i6);
                float e6 = this.f4137v.e(I);
                if (e6 >= f6) {
                    if (((c) I.getLayoutParams()).f()) {
                        e6 = (e6 * 1.0f) / this.f4134s;
                    }
                    f6 = Math.max(f6, e6);
                }
            }
            int i7 = this.f4139x;
            int round = Math.round(f6 * this.f4134s);
            if (this.f4137v.k() == Integer.MIN_VALUE) {
                round = Math.min(round, this.f4137v.n());
            }
            P2(round);
            if (this.f4139x != i7) {
                for (int i8 = 0; i8 < J; i8++) {
                    View I2 = I(i8);
                    c cVar = (c) I2.getLayoutParams();
                    if (!cVar.f4167f) {
                        if (t2() && this.f4138w == 1) {
                            int i9 = this.f4134s;
                            int i10 = cVar.f4166e.f4172e;
                            I2.offsetLeftAndRight(((-((i9 - 1) - i10)) * this.f4139x) - ((-((i9 - 1) - i10)) * i7));
                        } else {
                            int i11 = cVar.f4166e.f4172e;
                            int i12 = this.f4139x * i11;
                            int i13 = i11 * i7;
                            if (this.f4138w == 1) {
                                I2.offsetLeftAndRight(i12 - i13);
                            } else {
                                I2.offsetTopAndBottom(i12 - i13);
                            }
                        }
                    }
                }
            }
        }
    }

    private void E2() {
        if (this.f4138w != 1 && t2()) {
            this.A = !this.f4141z;
        } else {
            this.A = this.f4141z;
        }
    }

    private void G2(int i6) {
        boolean z6;
        androidx.recyclerview.widget.d dVar = this.f4140y;
        dVar.f4288e = i6;
        boolean z7 = this.A;
        int i7 = 1;
        if (i6 == -1) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z7 != z6) {
            i7 = -1;
        }
        dVar.f4287d = i7;
    }

    private void K2(int i6, int i7) {
        for (int i8 = 0; i8 < this.f4134s; i8++) {
            if (!this.f4135t[i8].f4168a.isEmpty()) {
                Q2(this.f4135t[i8], i6, i7);
            }
        }
    }

    private boolean L2(RecyclerView.r rVar, b bVar) {
        int c22;
        if (this.G) {
            c22 = g2(rVar.b());
        } else {
            c22 = c2(rVar.b());
        }
        bVar.f4159a = c22;
        bVar.f4160b = Integer.MIN_VALUE;
        return true;
    }

    private void M1(View view) {
        for (int i6 = this.f4134s - 1; i6 >= 0; i6--) {
            this.f4135t[i6].a(view);
        }
    }

    private void N1(b bVar) {
        int m6;
        SavedState savedState = this.I;
        int i6 = savedState.f4150f;
        if (i6 > 0) {
            if (i6 == this.f4134s) {
                for (int i7 = 0; i7 < this.f4134s; i7++) {
                    this.f4135t[i7].e();
                    SavedState savedState2 = this.I;
                    int i8 = savedState2.f4151g[i7];
                    if (i8 != Integer.MIN_VALUE) {
                        if (savedState2.f4156l) {
                            m6 = this.f4136u.i();
                        } else {
                            m6 = this.f4136u.m();
                        }
                        i8 += m6;
                    }
                    this.f4135t[i7].v(i8);
                }
            } else {
                savedState.d();
                SavedState savedState3 = this.I;
                savedState3.f4148b = savedState3.f4149e;
            }
        }
        SavedState savedState4 = this.I;
        this.H = savedState4.f4157m;
        I2(savedState4.f4155k);
        E2();
        SavedState savedState5 = this.I;
        int i9 = savedState5.f4148b;
        if (i9 != -1) {
            this.C = i9;
            bVar.f4161c = savedState5.f4156l;
        } else {
            bVar.f4161c = this.A;
        }
        if (savedState5.f4152h > 1) {
            LazySpanLookup lazySpanLookup = this.E;
            lazySpanLookup.f4142a = savedState5.f4153i;
            lazySpanLookup.f4143b = savedState5.f4154j;
        }
    }

    private void O2(int i6, RecyclerView.r rVar) {
        int i7;
        int i8;
        int c7;
        boolean z6;
        androidx.recyclerview.widget.d dVar = this.f4140y;
        boolean z7 = false;
        dVar.f4285b = 0;
        dVar.f4286c = i6;
        if (x0() && (c7 = rVar.c()) != -1) {
            boolean z8 = this.A;
            if (c7 < i6) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z8 == z6) {
                i7 = this.f4136u.n();
                i8 = 0;
            } else {
                i8 = this.f4136u.n();
                i7 = 0;
            }
        } else {
            i7 = 0;
            i8 = 0;
        }
        if (M()) {
            this.f4140y.f4289f = this.f4136u.m() - i8;
            this.f4140y.f4290g = this.f4136u.i() + i7;
        } else {
            this.f4140y.f4290g = this.f4136u.h() + i7;
            this.f4140y.f4289f = -i8;
        }
        androidx.recyclerview.widget.d dVar2 = this.f4140y;
        dVar2.f4291h = false;
        dVar2.f4284a = true;
        if (this.f4136u.k() == 0 && this.f4136u.h() == 0) {
            z7 = true;
        }
        dVar2.f4292i = z7;
    }

    private void Q1(View view, c cVar, androidx.recyclerview.widget.d dVar) {
        if (dVar.f4288e == 1) {
            if (cVar.f4167f) {
                M1(view);
                return;
            } else {
                cVar.f4166e.a(view);
                return;
            }
        }
        if (cVar.f4167f) {
            z2(view);
        } else {
            cVar.f4166e.u(view);
        }
    }

    private void Q2(d dVar, int i6, int i7) {
        int j6 = dVar.j();
        if (i6 == -1) {
            if (dVar.o() + j6 <= i7) {
                this.B.set(dVar.f4172e, false);
            }
        } else if (dVar.k() - j6 >= i7) {
            this.B.set(dVar.f4172e, false);
        }
    }

    private int R1(int i6) {
        boolean z6;
        if (J() == 0) {
            if (!this.A) {
                return -1;
            }
            return 1;
        }
        if (i6 < j2()) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6 != this.A) {
            return -1;
        }
        return 1;
    }

    private int R2(int i6, int i7, int i8) {
        int mode;
        if ((i7 == 0 && i8 == 0) || ((mode = View.MeasureSpec.getMode(i6)) != Integer.MIN_VALUE && mode != 1073741824)) {
            return i6;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i6) - i7) - i8), mode);
    }

    private boolean T1(d dVar) {
        boolean z6;
        if (this.A) {
            if (dVar.k() < this.f4136u.i()) {
                z6 = dVar.n((View) dVar.f4168a.get(r0.size() - 1)).f4167f;
                return !z6;
            }
            return false;
        }
        if (dVar.o() > this.f4136u.m()) {
            z6 = dVar.n((View) dVar.f4168a.get(0)).f4167f;
            return !z6;
        }
        return false;
    }

    private int U1(RecyclerView.r rVar) {
        if (J() == 0) {
            return 0;
        }
        return i.a(rVar, this.f4136u, e2(!this.N), d2(!this.N), this, this.N);
    }

    private int V1(RecyclerView.r rVar) {
        if (J() == 0) {
            return 0;
        }
        return i.b(rVar, this.f4136u, e2(!this.N), d2(!this.N), this, this.N, this.A);
    }

    private int W1(RecyclerView.r rVar) {
        if (J() == 0) {
            return 0;
        }
        return i.c(rVar, this.f4136u, e2(!this.N), d2(!this.N), this, this.N);
    }

    private int X1(int i6) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 17) {
                    if (i6 != 33) {
                        if (i6 != 66) {
                            if (i6 == 130 && this.f4138w == 1) {
                                return 1;
                            }
                            return Integer.MIN_VALUE;
                        }
                        if (this.f4138w == 0) {
                            return 1;
                        }
                        return Integer.MIN_VALUE;
                    }
                    if (this.f4138w == 1) {
                        return -1;
                    }
                    return Integer.MIN_VALUE;
                }
                if (this.f4138w == 0) {
                    return -1;
                }
                return Integer.MIN_VALUE;
            }
            if (this.f4138w != 1 && t2()) {
                return -1;
            }
            return 1;
        }
        if (this.f4138w == 1 || !t2()) {
            return -1;
        }
        return 1;
    }

    private LazySpanLookup.FullSpanItem Y1(int i6) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f4146f = new int[this.f4134s];
        for (int i7 = 0; i7 < this.f4134s; i7++) {
            fullSpanItem.f4146f[i7] = i6 - this.f4135t[i7].l(i6);
        }
        return fullSpanItem;
    }

    private LazySpanLookup.FullSpanItem Z1(int i6) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f4146f = new int[this.f4134s];
        for (int i7 = 0; i7 < this.f4134s; i7++) {
            fullSpanItem.f4146f[i7] = this.f4135t[i7].p(i6) - i6;
        }
        return fullSpanItem;
    }

    private void a2() {
        this.f4136u = f.b(this, this.f4138w);
        this.f4137v = f.b(this, 1 - this.f4138w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r8v5 */
    private int b2(RecyclerView.p pVar, androidx.recyclerview.widget.d dVar, RecyclerView.r rVar) {
        int i6;
        int m6;
        int l22;
        boolean z6;
        d dVar2;
        int p6;
        int i7;
        int e6;
        int m7;
        int i8;
        int e7;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        boolean P1;
        StaggeredGridLayoutManager staggeredGridLayoutManager2 = this;
        ?? r8 = 0;
        staggeredGridLayoutManager2.B.set(0, staggeredGridLayoutManager2.f4134s, true);
        if (staggeredGridLayoutManager2.f4140y.f4292i) {
            if (dVar.f4288e == 1) {
                i6 = Integer.MAX_VALUE;
            } else {
                i6 = Integer.MIN_VALUE;
            }
        } else if (dVar.f4288e == 1) {
            i6 = dVar.f4290g + dVar.f4285b;
        } else {
            i6 = dVar.f4289f - dVar.f4285b;
        }
        int i9 = i6;
        staggeredGridLayoutManager2.K2(dVar.f4288e, i9);
        if (staggeredGridLayoutManager2.A) {
            m6 = staggeredGridLayoutManager2.f4136u.i();
        } else {
            m6 = staggeredGridLayoutManager2.f4136u.m();
        }
        int i10 = m6;
        boolean z7 = false;
        StaggeredGridLayoutManager staggeredGridLayoutManager3 = staggeredGridLayoutManager2;
        while (dVar.a(rVar) && (staggeredGridLayoutManager3.f4140y.f4292i || !staggeredGridLayoutManager3.B.isEmpty())) {
            View b7 = dVar.b(pVar);
            c cVar = (c) b7.getLayoutParams();
            int a7 = cVar.a();
            int g6 = staggeredGridLayoutManager3.E.g(a7);
            if (g6 == -1) {
                z6 = true;
            } else {
                z6 = r8;
            }
            if (z6) {
                if (cVar.f4167f) {
                    dVar2 = staggeredGridLayoutManager3.f4135t[r8];
                } else {
                    dVar2 = staggeredGridLayoutManager3.p2(dVar);
                }
                staggeredGridLayoutManager3.E.n(a7, dVar2);
            } else {
                dVar2 = staggeredGridLayoutManager3.f4135t[g6];
            }
            d dVar3 = dVar2;
            cVar.f4166e = dVar3;
            if (dVar.f4288e == 1) {
                staggeredGridLayoutManager3.d(b7);
            } else {
                staggeredGridLayoutManager3.e(b7, r8);
            }
            staggeredGridLayoutManager3.v2(b7, cVar, r8);
            if (dVar.f4288e == 1) {
                if (cVar.f4167f) {
                    e6 = staggeredGridLayoutManager3.l2(i10);
                } else {
                    e6 = dVar3.l(i10);
                }
                i7 = staggeredGridLayoutManager3.f4136u.e(b7) + e6;
                if (z6 && cVar.f4167f) {
                    LazySpanLookup.FullSpanItem Y1 = staggeredGridLayoutManager3.Y1(e6);
                    Y1.f4145e = -1;
                    Y1.f4144b = a7;
                    staggeredGridLayoutManager3.E.a(Y1);
                }
            } else {
                if (cVar.f4167f) {
                    p6 = staggeredGridLayoutManager3.o2(i10);
                } else {
                    p6 = dVar3.p(i10);
                }
                i7 = p6;
                e6 = i7 - staggeredGridLayoutManager3.f4136u.e(b7);
                if (z6 && cVar.f4167f) {
                    LazySpanLookup.FullSpanItem Z1 = staggeredGridLayoutManager3.Z1(i7);
                    Z1.f4145e = 1;
                    Z1.f4144b = a7;
                    staggeredGridLayoutManager3.E.a(Z1);
                }
            }
            if (cVar.f4167f && dVar.f4287d == -1) {
                if (z6) {
                    staggeredGridLayoutManager3.M = true;
                } else {
                    if (dVar.f4288e == 1) {
                        P1 = staggeredGridLayoutManager3.O1();
                    } else {
                        P1 = staggeredGridLayoutManager3.P1();
                    }
                    if (!P1) {
                        LazySpanLookup.FullSpanItem f6 = staggeredGridLayoutManager3.E.f(a7);
                        if (f6 != null) {
                            f6.f4147g = true;
                        }
                        staggeredGridLayoutManager3.M = true;
                    }
                }
            }
            staggeredGridLayoutManager3.Q1(b7, cVar, dVar);
            if (staggeredGridLayoutManager3.t2() && staggeredGridLayoutManager3.f4138w == 1) {
                if (cVar.f4167f) {
                    e7 = staggeredGridLayoutManager3.f4137v.i();
                } else {
                    e7 = staggeredGridLayoutManager3.f4137v.i() - (((staggeredGridLayoutManager3.f4134s - 1) - dVar3.f4172e) * staggeredGridLayoutManager3.f4139x);
                }
                i8 = e7 - staggeredGridLayoutManager3.f4137v.e(b7);
            } else {
                if (cVar.f4167f) {
                    m7 = staggeredGridLayoutManager3.f4137v.m();
                } else {
                    m7 = (dVar3.f4172e * staggeredGridLayoutManager3.f4139x) + staggeredGridLayoutManager3.f4137v.m();
                }
                i8 = m7;
                e7 = staggeredGridLayoutManager3.f4137v.e(b7) + i8;
            }
            int i11 = e7;
            int i12 = i8;
            if (staggeredGridLayoutManager3.f4138w == 1) {
                staggeredGridLayoutManager3.z0(b7, i12, e6, i11, i7);
                staggeredGridLayoutManager = this;
            } else {
                staggeredGridLayoutManager3.z0(b7, e6, i12, i7, i11);
                staggeredGridLayoutManager = staggeredGridLayoutManager3;
            }
            if (cVar.f4167f) {
                staggeredGridLayoutManager.K2(staggeredGridLayoutManager.f4140y.f4288e, i9);
            } else {
                staggeredGridLayoutManager.Q2(dVar3, staggeredGridLayoutManager.f4140y.f4288e, i9);
            }
            staggeredGridLayoutManager.A2(pVar, staggeredGridLayoutManager.f4140y);
            if (staggeredGridLayoutManager.f4140y.f4291h && b7.hasFocusable()) {
                if (cVar.f4167f) {
                    staggeredGridLayoutManager.B.clear();
                } else {
                    staggeredGridLayoutManager.B.set(dVar3.f4172e, false);
                }
            }
            z7 = true;
            r8 = 0;
            staggeredGridLayoutManager3 = staggeredGridLayoutManager;
        }
        if (!z7) {
            staggeredGridLayoutManager3.A2(pVar, staggeredGridLayoutManager3.f4140y);
        }
        if (staggeredGridLayoutManager3.f4140y.f4288e == -1) {
            l22 = staggeredGridLayoutManager3.f4136u.m() - staggeredGridLayoutManager3.o2(staggeredGridLayoutManager3.f4136u.m());
        } else {
            l22 = staggeredGridLayoutManager3.l2(staggeredGridLayoutManager3.f4136u.i()) - staggeredGridLayoutManager3.f4136u.i();
        }
        if (l22 > 0) {
            return Math.min(dVar.f4285b, l22);
        }
        return 0;
    }

    private int c2(int i6) {
        int J = J();
        for (int i7 = 0; i7 < J; i7++) {
            int h02 = h0(I(i7));
            if (h02 >= 0 && h02 < i6) {
                return h02;
            }
        }
        return 0;
    }

    private int g2(int i6) {
        for (int J = J() - 1; J >= 0; J--) {
            int h02 = h0(I(J));
            if (h02 >= 0 && h02 < i6) {
                return h02;
            }
        }
        return 0;
    }

    private void h2(RecyclerView.p pVar, RecyclerView.r rVar, boolean z6) {
        int i6;
        int l22 = l2(Integer.MIN_VALUE);
        if (l22 != Integer.MIN_VALUE && (i6 = this.f4136u.i() - l22) > 0) {
            int i7 = i6 - (-F2(-i6, pVar, rVar));
            if (z6 && i7 > 0) {
                this.f4136u.r(i7);
            }
        }
    }

    private void i2(RecyclerView.p pVar, RecyclerView.r rVar, boolean z6) {
        int m6;
        int o22 = o2(Integer.MAX_VALUE);
        if (o22 != Integer.MAX_VALUE && (m6 = o22 - this.f4136u.m()) > 0) {
            int F2 = m6 - F2(m6, pVar, rVar);
            if (z6 && F2 > 0) {
                this.f4136u.r(-F2);
            }
        }
    }

    private int l2(int i6) {
        int l6 = this.f4135t[0].l(i6);
        for (int i7 = 1; i7 < this.f4134s; i7++) {
            int l7 = this.f4135t[i7].l(i6);
            if (l7 > l6) {
                l6 = l7;
            }
        }
        return l6;
    }

    private int m2(int i6) {
        int p6 = this.f4135t[0].p(i6);
        for (int i7 = 1; i7 < this.f4134s; i7++) {
            int p7 = this.f4135t[i7].p(i6);
            if (p7 > p6) {
                p6 = p7;
            }
        }
        return p6;
    }

    private int n2(int i6) {
        int l6 = this.f4135t[0].l(i6);
        for (int i7 = 1; i7 < this.f4134s; i7++) {
            int l7 = this.f4135t[i7].l(i6);
            if (l7 < l6) {
                l6 = l7;
            }
        }
        return l6;
    }

    private int o2(int i6) {
        int p6 = this.f4135t[0].p(i6);
        for (int i7 = 1; i7 < this.f4134s; i7++) {
            int p7 = this.f4135t[i7].p(i6);
            if (p7 < p6) {
                p6 = p7;
            }
        }
        return p6;
    }

    private d p2(androidx.recyclerview.widget.d dVar) {
        int i6;
        int i7;
        int i8;
        if (x2(dVar.f4288e)) {
            i7 = this.f4134s - 1;
            i6 = -1;
            i8 = -1;
        } else {
            i6 = this.f4134s;
            i7 = 0;
            i8 = 1;
        }
        d dVar2 = null;
        if (dVar.f4288e == 1) {
            int m6 = this.f4136u.m();
            int i9 = Integer.MAX_VALUE;
            while (i7 != i6) {
                d dVar3 = this.f4135t[i7];
                int l6 = dVar3.l(m6);
                if (l6 < i9) {
                    dVar2 = dVar3;
                    i9 = l6;
                }
                i7 += i8;
            }
            return dVar2;
        }
        int i10 = this.f4136u.i();
        int i11 = Integer.MIN_VALUE;
        while (i7 != i6) {
            d dVar4 = this.f4135t[i7];
            int p6 = dVar4.p(i10);
            if (p6 > i11) {
                dVar2 = dVar4;
                i11 = p6;
            }
            i7 += i8;
        }
        return dVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void q2(int i6, int i7, int i8) {
        int j22;
        int i9;
        int i10;
        int k22;
        if (this.A) {
            j22 = k2();
        } else {
            j22 = j2();
        }
        if (i8 == 8) {
            if (i6 < i7) {
                i9 = i7 + 1;
            } else {
                i9 = i6 + 1;
                i10 = i7;
                this.E.h(i10);
                if (i8 == 1) {
                    if (i8 != 2) {
                        if (i8 == 8) {
                            this.E.k(i6, 1);
                            this.E.j(i7, 1);
                        }
                    } else {
                        this.E.k(i6, i7);
                    }
                } else {
                    this.E.j(i6, i7);
                }
                if (i9 <= j22) {
                    if (this.A) {
                        k22 = j2();
                    } else {
                        k22 = k2();
                    }
                    if (i10 <= k22) {
                        t1();
                        return;
                    }
                    return;
                }
                return;
            }
        } else {
            i9 = i6 + i7;
        }
        i10 = i6;
        this.E.h(i10);
        if (i8 == 1) {
        }
        if (i9 <= j22) {
        }
    }

    private void u2(View view, int i6, int i7, boolean z6) {
        boolean F1;
        j(view, this.K);
        c cVar = (c) view.getLayoutParams();
        int i8 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect = this.K;
        int R2 = R2(i6, i8 + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int i9 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect2 = this.K;
        int R22 = R2(i7, i9 + rect2.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect2.bottom);
        if (z6) {
            F1 = H1(view, R2, R22, cVar);
        } else {
            F1 = F1(view, R2, R22, cVar);
        }
        if (F1) {
            view.measure(R2, R22);
        }
    }

    private void v2(View view, c cVar, boolean z6) {
        if (cVar.f4167f) {
            if (this.f4138w == 1) {
                u2(view, this.J, RecyclerView.LayoutManager.K(W(), X(), g0() + d0(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z6);
                return;
            } else {
                u2(view, RecyclerView.LayoutManager.K(o0(), p0(), e0() + f0(), ((ViewGroup.MarginLayoutParams) cVar).width, true), this.J, z6);
                return;
            }
        }
        if (this.f4138w == 1) {
            u2(view, RecyclerView.LayoutManager.K(this.f4139x, p0(), 0, ((ViewGroup.MarginLayoutParams) cVar).width, false), RecyclerView.LayoutManager.K(W(), X(), g0() + d0(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z6);
        } else {
            u2(view, RecyclerView.LayoutManager.K(o0(), p0(), e0() + f0(), ((ViewGroup.MarginLayoutParams) cVar).width, true), RecyclerView.LayoutManager.K(this.f4139x, X(), 0, ((ViewGroup.MarginLayoutParams) cVar).height, false), z6);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0152, code lost:
    
        if (S1() != false) goto L87;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void w2(RecyclerView.p pVar, RecyclerView.r rVar, boolean z6) {
        boolean z7;
        SavedState savedState;
        b bVar = this.L;
        if ((this.I != null || this.C != -1) && rVar.b() == 0) {
            k1(pVar);
            bVar.c();
            return;
        }
        boolean z8 = true;
        if (bVar.f4163e && this.C == -1 && this.I == null) {
            z7 = false;
        } else {
            z7 = true;
        }
        if (z7) {
            bVar.c();
            if (this.I != null) {
                N1(bVar);
            } else {
                E2();
                bVar.f4161c = this.A;
            }
            N2(rVar, bVar);
            bVar.f4163e = true;
        }
        if (this.I == null && this.C == -1 && (bVar.f4161c != this.G || t2() != this.H)) {
            this.E.b();
            bVar.f4162d = true;
        }
        if (J() > 0 && ((savedState = this.I) == null || savedState.f4150f < 1)) {
            if (bVar.f4162d) {
                for (int i6 = 0; i6 < this.f4134s; i6++) {
                    this.f4135t[i6].e();
                    int i7 = bVar.f4160b;
                    if (i7 != Integer.MIN_VALUE) {
                        this.f4135t[i6].v(i7);
                    }
                }
            } else if (!z7 && this.L.f4164f != null) {
                for (int i8 = 0; i8 < this.f4134s; i8++) {
                    d dVar = this.f4135t[i8];
                    dVar.e();
                    dVar.v(this.L.f4164f[i8]);
                }
            } else {
                for (int i9 = 0; i9 < this.f4134s; i9++) {
                    this.f4135t[i9].b(this.A, bVar.f4160b);
                }
                this.L.d(this.f4135t);
            }
        }
        w(pVar);
        this.f4140y.f4284a = false;
        this.M = false;
        P2(this.f4137v.n());
        O2(bVar.f4159a, rVar);
        if (bVar.f4161c) {
            G2(-1);
            b2(pVar, this.f4140y, rVar);
            G2(1);
            androidx.recyclerview.widget.d dVar2 = this.f4140y;
            dVar2.f4286c = bVar.f4159a + dVar2.f4287d;
            b2(pVar, dVar2, rVar);
        } else {
            G2(1);
            b2(pVar, this.f4140y, rVar);
            G2(-1);
            androidx.recyclerview.widget.d dVar3 = this.f4140y;
            dVar3.f4286c = bVar.f4159a + dVar3.f4287d;
            b2(pVar, dVar3, rVar);
        }
        D2();
        if (J() > 0) {
            if (this.A) {
                h2(pVar, rVar, true);
                i2(pVar, rVar, false);
            } else {
                i2(pVar, rVar, true);
                h2(pVar, rVar, false);
            }
        }
        if (z6 && !rVar.e() && this.F != 0 && J() > 0 && (this.M || r2() != null)) {
            o1(this.P);
        }
        z8 = false;
        if (rVar.e()) {
            this.L.c();
        }
        this.G = bVar.f4161c;
        this.H = t2();
        if (z8) {
            this.L.c();
            w2(pVar, rVar, false);
        }
    }

    private boolean x2(int i6) {
        boolean z6;
        boolean z7;
        boolean z8;
        if (this.f4138w == 0) {
            if (i6 == -1) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (z8 == this.A) {
                return false;
            }
            return true;
        }
        if (i6 == -1) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6 == this.A) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z7 != t2()) {
            return false;
        }
        return true;
    }

    private void z2(View view) {
        for (int i6 = this.f4134s - 1; i6 >= 0; i6--) {
            this.f4135t[i6].u(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void C0(int i6) {
        super.C0(i6);
        for (int i7 = 0; i7 < this.f4134s; i7++) {
            this.f4135t[i7].r(i6);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void C1(Rect rect, int i6, int i7) {
        int n6;
        int n7;
        int e02 = e0() + f0();
        int g02 = g0() + d0();
        if (this.f4138w == 1) {
            n7 = RecyclerView.LayoutManager.n(i7, rect.height() + g02, b0());
            n6 = RecyclerView.LayoutManager.n(i6, (this.f4139x * this.f4134s) + e02, c0());
        } else {
            n6 = RecyclerView.LayoutManager.n(i6, rect.width() + e02, c0());
            n7 = RecyclerView.LayoutManager.n(i7, (this.f4139x * this.f4134s) + g02, b0());
        }
        B1(n6, n7);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.l D() {
        if (this.f4138w == 0) {
            return new c(-2, -1);
        }
        return new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void D0(int i6) {
        super.D0(i6);
        for (int i7 = 0; i7 < this.f4134s; i7++) {
            this.f4135t[i7].r(i6);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.l E(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.l F(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new c((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new c(layoutParams);
    }

    int F2(int i6, RecyclerView.p pVar, RecyclerView.r rVar) {
        if (J() == 0 || i6 == 0) {
            return 0;
        }
        y2(i6, rVar);
        int b22 = b2(pVar, this.f4140y, rVar);
        if (this.f4140y.f4285b >= b22) {
            if (i6 < 0) {
                i6 = -b22;
            } else {
                i6 = b22;
            }
        }
        this.f4136u.r(-i6);
        this.G = this.A;
        androidx.recyclerview.widget.d dVar = this.f4140y;
        dVar.f4285b = 0;
        A2(pVar, dVar);
        return i6;
    }

    public void H2(int i6) {
        if (i6 != 0 && i6 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        g(null);
        if (i6 == this.f4138w) {
            return;
        }
        this.f4138w = i6;
        f fVar = this.f4136u;
        this.f4136u = this.f4137v;
        this.f4137v = fVar;
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void I0(RecyclerView recyclerView, RecyclerView.p pVar) {
        super.I0(recyclerView, pVar);
        o1(this.P);
        for (int i6 = 0; i6 < this.f4134s; i6++) {
            this.f4135t[i6].e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void I1(RecyclerView recyclerView, RecyclerView.r rVar, int i6) {
        e eVar = new e(recyclerView.getContext());
        eVar.p(i6);
        J1(eVar);
    }

    public void I2(boolean z6) {
        g(null);
        SavedState savedState = this.I;
        if (savedState != null && savedState.f4155k != z6) {
            savedState.f4155k = z6;
        }
        this.f4141z = z6;
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View J0(View view, int i6, RecyclerView.p pVar, RecyclerView.r rVar) {
        View B;
        int j22;
        boolean z6;
        boolean z7;
        int g6;
        int g7;
        int g8;
        View m6;
        if (J() == 0 || (B = B(view)) == null) {
            return null;
        }
        E2();
        int X1 = X1(i6);
        if (X1 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) B.getLayoutParams();
        boolean z8 = cVar.f4167f;
        d dVar = cVar.f4166e;
        if (X1 == 1) {
            j22 = k2();
        } else {
            j22 = j2();
        }
        O2(j22, rVar);
        G2(X1);
        androidx.recyclerview.widget.d dVar2 = this.f4140y;
        dVar2.f4286c = dVar2.f4287d + j22;
        dVar2.f4285b = (int) (this.f4136u.n() * 0.33333334f);
        androidx.recyclerview.widget.d dVar3 = this.f4140y;
        dVar3.f4291h = true;
        dVar3.f4284a = false;
        b2(pVar, dVar3, rVar);
        this.G = this.A;
        if (!z8 && (m6 = dVar.m(j22, X1)) != null && m6 != B) {
            return m6;
        }
        if (x2(X1)) {
            for (int i7 = this.f4134s - 1; i7 >= 0; i7--) {
                View m7 = this.f4135t[i7].m(j22, X1);
                if (m7 != null && m7 != B) {
                    return m7;
                }
            }
        } else {
            for (int i8 = 0; i8 < this.f4134s; i8++) {
                View m8 = this.f4135t[i8].m(j22, X1);
                if (m8 != null && m8 != B) {
                    return m8;
                }
            }
        }
        boolean z9 = !this.f4141z;
        if (X1 == -1) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z9 == z6) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (!z8) {
            if (z7) {
                g8 = dVar.f();
            } else {
                g8 = dVar.g();
            }
            View C = C(g8);
            if (C != null && C != B) {
                return C;
            }
        }
        if (x2(X1)) {
            for (int i9 = this.f4134s - 1; i9 >= 0; i9--) {
                if (i9 != dVar.f4172e) {
                    if (z7) {
                        g7 = this.f4135t[i9].f();
                    } else {
                        g7 = this.f4135t[i9].g();
                    }
                    View C2 = C(g7);
                    if (C2 != null && C2 != B) {
                        return C2;
                    }
                }
            }
        } else {
            for (int i10 = 0; i10 < this.f4134s; i10++) {
                if (z7) {
                    g6 = this.f4135t[i10].f();
                } else {
                    g6 = this.f4135t[i10].g();
                }
                View C3 = C(g6);
                if (C3 != null && C3 != B) {
                    return C3;
                }
            }
        }
        return null;
    }

    public void J2(int i6) {
        g(null);
        if (i6 != this.f4134s) {
            s2();
            this.f4134s = i6;
            this.B = new BitSet(this.f4134s);
            this.f4135t = new d[this.f4134s];
            for (int i7 = 0; i7 < this.f4134s; i7++) {
                this.f4135t[i7] = new d(i7);
            }
            t1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void K0(AccessibilityEvent accessibilityEvent) {
        super.K0(accessibilityEvent);
        if (J() > 0) {
            View e22 = e2(false);
            View d22 = d2(false);
            if (e22 != null && d22 != null) {
                int h02 = h0(e22);
                int h03 = h0(d22);
                if (h02 < h03) {
                    accessibilityEvent.setFromIndex(h02);
                    accessibilityEvent.setToIndex(h03);
                } else {
                    accessibilityEvent.setFromIndex(h03);
                    accessibilityEvent.setToIndex(h02);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean L1() {
        if (this.I == null) {
            return true;
        }
        return false;
    }

    boolean M2(RecyclerView.r rVar, b bVar) {
        int i6;
        int j22;
        int m6;
        boolean z6 = false;
        if (!rVar.e() && (i6 = this.C) != -1) {
            if (i6 >= 0 && i6 < rVar.b()) {
                SavedState savedState = this.I;
                if (savedState != null && savedState.f4148b != -1 && savedState.f4150f >= 1) {
                    bVar.f4160b = Integer.MIN_VALUE;
                    bVar.f4159a = this.C;
                } else {
                    View C = C(this.C);
                    if (C != null) {
                        if (this.A) {
                            j22 = k2();
                        } else {
                            j22 = j2();
                        }
                        bVar.f4159a = j22;
                        if (this.D != Integer.MIN_VALUE) {
                            if (bVar.f4161c) {
                                bVar.f4160b = (this.f4136u.i() - this.D) - this.f4136u.d(C);
                            } else {
                                bVar.f4160b = (this.f4136u.m() + this.D) - this.f4136u.g(C);
                            }
                            return true;
                        }
                        if (this.f4136u.e(C) > this.f4136u.n()) {
                            if (bVar.f4161c) {
                                m6 = this.f4136u.i();
                            } else {
                                m6 = this.f4136u.m();
                            }
                            bVar.f4160b = m6;
                            return true;
                        }
                        int g6 = this.f4136u.g(C) - this.f4136u.m();
                        if (g6 < 0) {
                            bVar.f4160b = -g6;
                            return true;
                        }
                        int i7 = this.f4136u.i() - this.f4136u.d(C);
                        if (i7 < 0) {
                            bVar.f4160b = i7;
                            return true;
                        }
                        bVar.f4160b = Integer.MIN_VALUE;
                    } else {
                        int i8 = this.C;
                        bVar.f4159a = i8;
                        int i9 = this.D;
                        if (i9 == Integer.MIN_VALUE) {
                            if (R1(i8) == 1) {
                                z6 = true;
                            }
                            bVar.f4161c = z6;
                            bVar.a();
                        } else {
                            bVar.b(i9);
                        }
                        bVar.f4162d = true;
                    }
                }
                return true;
            }
            this.C = -1;
            this.D = Integer.MIN_VALUE;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int N(RecyclerView.p pVar, RecyclerView.r rVar) {
        if (this.f4138w == 1) {
            return this.f4134s;
        }
        return super.N(pVar, rVar);
    }

    void N2(RecyclerView.r rVar, b bVar) {
        if (M2(rVar, bVar) || L2(rVar, bVar)) {
            return;
        }
        bVar.a();
        bVar.f4159a = 0;
    }

    boolean O1() {
        int l6 = this.f4135t[0].l(Integer.MIN_VALUE);
        for (int i6 = 1; i6 < this.f4134s; i6++) {
            if (this.f4135t[i6].l(Integer.MIN_VALUE) != l6) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void P0(RecyclerView.p pVar, RecyclerView.r rVar, View view, p pVar2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c)) {
            super.O0(view, pVar2);
            return;
        }
        c cVar = (c) layoutParams;
        int i6 = 1;
        if (this.f4138w == 0) {
            int e6 = cVar.e();
            if (cVar.f4167f) {
                i6 = this.f4134s;
            }
            pVar2.e0(p.c.a(e6, i6, -1, -1, false, false));
            return;
        }
        int e7 = cVar.e();
        if (cVar.f4167f) {
            i6 = this.f4134s;
        }
        pVar2.e0(p.c.a(-1, -1, e7, i6, false, false));
    }

    boolean P1() {
        int p6 = this.f4135t[0].p(Integer.MIN_VALUE);
        for (int i6 = 1; i6 < this.f4134s; i6++) {
            if (this.f4135t[i6].p(Integer.MIN_VALUE) != p6) {
                return false;
            }
        }
        return true;
    }

    void P2(int i6) {
        this.f4139x = i6 / this.f4134s;
        this.J = View.MeasureSpec.makeMeasureSpec(i6, this.f4137v.k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void R0(RecyclerView recyclerView, int i6, int i7) {
        q2(i6, i7, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void S0(RecyclerView recyclerView) {
        this.E.b();
        t1();
    }

    boolean S1() {
        int j22;
        int k22;
        int i6;
        if (J() == 0 || this.F == 0 || !r0()) {
            return false;
        }
        if (this.A) {
            j22 = k2();
            k22 = j2();
        } else {
            j22 = j2();
            k22 = k2();
        }
        if (j22 == 0 && r2() != null) {
            this.E.b();
            u1();
            t1();
            return true;
        }
        if (!this.M) {
            return false;
        }
        if (this.A) {
            i6 = -1;
        } else {
            i6 = 1;
        }
        int i7 = k22 + 1;
        LazySpanLookup.FullSpanItem e6 = this.E.e(j22, i7, i6, true);
        if (e6 == null) {
            this.M = false;
            this.E.d(i7);
            return false;
        }
        LazySpanLookup.FullSpanItem e7 = this.E.e(j22, e6.f4144b, i6 * (-1), true);
        if (e7 == null) {
            this.E.d(e6.f4144b);
        } else {
            this.E.d(e7.f4144b + 1);
        }
        u1();
        t1();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void T0(RecyclerView recyclerView, int i6, int i7, int i8) {
        q2(i6, i7, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void U0(RecyclerView recyclerView, int i6, int i7) {
        q2(i6, i7, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void W0(RecyclerView recyclerView, int i6, int i7, Object obj) {
        q2(i6, i7, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void X0(RecyclerView.p pVar, RecyclerView.r rVar) {
        w2(pVar, rVar, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void Y0(RecyclerView.r rVar) {
        super.Y0(rVar);
        this.C = -1;
        this.D = Integer.MIN_VALUE;
        this.I = null;
        this.L.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF a(int i6) {
        int R1 = R1(i6);
        PointF pointF = new PointF();
        if (R1 == 0) {
            return null;
        }
        if (this.f4138w == 0) {
            pointF.x = R1;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = R1;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void c1(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.I = (SavedState) parcelable;
            t1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable d1() {
        int j22;
        int p6;
        int m6;
        int[] iArr;
        if (this.I != null) {
            return new SavedState(this.I);
        }
        SavedState savedState = new SavedState();
        savedState.f4155k = this.f4141z;
        savedState.f4156l = this.G;
        savedState.f4157m = this.H;
        LazySpanLookup lazySpanLookup = this.E;
        if (lazySpanLookup != null && (iArr = lazySpanLookup.f4142a) != null) {
            savedState.f4153i = iArr;
            savedState.f4152h = iArr.length;
            savedState.f4154j = lazySpanLookup.f4143b;
        } else {
            savedState.f4152h = 0;
        }
        if (J() > 0) {
            if (this.G) {
                j22 = k2();
            } else {
                j22 = j2();
            }
            savedState.f4148b = j22;
            savedState.f4149e = f2();
            int i6 = this.f4134s;
            savedState.f4150f = i6;
            savedState.f4151g = new int[i6];
            for (int i7 = 0; i7 < this.f4134s; i7++) {
                if (this.G) {
                    p6 = this.f4135t[i7].l(Integer.MIN_VALUE);
                    if (p6 != Integer.MIN_VALUE) {
                        m6 = this.f4136u.i();
                        p6 -= m6;
                        savedState.f4151g[i7] = p6;
                    } else {
                        savedState.f4151g[i7] = p6;
                    }
                } else {
                    p6 = this.f4135t[i7].p(Integer.MIN_VALUE);
                    if (p6 != Integer.MIN_VALUE) {
                        m6 = this.f4136u.m();
                        p6 -= m6;
                        savedState.f4151g[i7] = p6;
                    } else {
                        savedState.f4151g[i7] = p6;
                    }
                }
            }
            return savedState;
        }
        savedState.f4148b = -1;
        savedState.f4149e = -1;
        savedState.f4150f = 0;
        return savedState;
    }

    View d2(boolean z6) {
        int m6 = this.f4136u.m();
        int i6 = this.f4136u.i();
        View view = null;
        for (int J = J() - 1; J >= 0; J--) {
            View I = I(J);
            int g6 = this.f4136u.g(I);
            int d6 = this.f4136u.d(I);
            if (d6 > m6 && g6 < i6) {
                if (d6 > i6 && z6) {
                    if (view == null) {
                        view = I;
                    }
                } else {
                    return I;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void e1(int i6) {
        if (i6 == 0) {
            S1();
        }
    }

    View e2(boolean z6) {
        int m6 = this.f4136u.m();
        int i6 = this.f4136u.i();
        int J = J();
        View view = null;
        for (int i7 = 0; i7 < J; i7++) {
            View I = I(i7);
            int g6 = this.f4136u.g(I);
            if (this.f4136u.d(I) > m6 && g6 < i6) {
                if (g6 < m6 && z6) {
                    if (view == null) {
                        view = I;
                    }
                } else {
                    return I;
                }
            }
        }
        return view;
    }

    int f2() {
        View e22;
        if (this.A) {
            e22 = d2(true);
        } else {
            e22 = e2(true);
        }
        if (e22 == null) {
            return -1;
        }
        return h0(e22);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void g(String str) {
        if (this.I == null) {
            super.g(str);
        }
    }

    int j2() {
        if (J() == 0) {
            return 0;
        }
        return h0(I(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean k() {
        if (this.f4138w == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int k0(RecyclerView.p pVar, RecyclerView.r rVar) {
        if (this.f4138w == 0) {
            return this.f4134s;
        }
        return super.k0(pVar, rVar);
    }

    int k2() {
        int J = J();
        if (J == 0) {
            return 0;
        }
        return h0(I(J - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean l() {
        if (this.f4138w == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean m(RecyclerView.l lVar) {
        return lVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void o(int i6, int i7, RecyclerView.r rVar, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        int l6;
        int i8;
        if (this.f4138w != 0) {
            i6 = i7;
        }
        if (J() != 0 && i6 != 0) {
            y2(i6, rVar);
            int[] iArr = this.O;
            if (iArr == null || iArr.length < this.f4134s) {
                this.O = new int[this.f4134s];
            }
            int i9 = 0;
            for (int i10 = 0; i10 < this.f4134s; i10++) {
                androidx.recyclerview.widget.d dVar = this.f4140y;
                if (dVar.f4287d == -1) {
                    l6 = dVar.f4289f;
                    i8 = this.f4135t[i10].p(l6);
                } else {
                    l6 = this.f4135t[i10].l(dVar.f4290g);
                    i8 = this.f4140y.f4290g;
                }
                int i11 = l6 - i8;
                if (i11 >= 0) {
                    this.O[i9] = i11;
                    i9++;
                }
            }
            Arrays.sort(this.O, 0, i9);
            for (int i12 = 0; i12 < i9 && this.f4140y.a(rVar); i12++) {
                layoutPrefetchRegistry.a(this.f4140y.f4286c, this.O[i12]);
                androidx.recyclerview.widget.d dVar2 = this.f4140y;
                dVar2.f4286c += dVar2.f4287d;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int q(RecyclerView.r rVar) {
        return U1(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int r(RecyclerView.r rVar) {
        return V1(rVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    View r2() {
        char c7;
        int i6;
        boolean z6;
        boolean z7;
        int J = J();
        int i7 = J - 1;
        BitSet bitSet = new BitSet(this.f4134s);
        bitSet.set(0, this.f4134s, true);
        int i8 = -1;
        if (this.f4138w == 1 && t2()) {
            c7 = 1;
        } else {
            c7 = 65535;
        }
        if (this.A) {
            J = -1;
        } else {
            i7 = 0;
        }
        if (i7 < J) {
            i8 = 1;
        }
        while (i7 != J) {
            View I = I(i7);
            c cVar = (c) I.getLayoutParams();
            if (bitSet.get(cVar.f4166e.f4172e)) {
                if (!T1(cVar.f4166e)) {
                    bitSet.clear(cVar.f4166e.f4172e);
                } else {
                    return I;
                }
            }
            if (!cVar.f4167f && (i6 = i7 + i8) != J) {
                View I2 = I(i6);
                if (this.A) {
                    int d6 = this.f4136u.d(I);
                    int d7 = this.f4136u.d(I2);
                    if (d6 >= d7) {
                        if (d6 != d7) {
                            continue;
                        }
                        if (cVar.f4166e.f4172e - ((c) I2.getLayoutParams()).f4166e.f4172e >= 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (c7 >= 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (z6 == z7) {
                        }
                    }
                } else {
                    int g6 = this.f4136u.g(I);
                    int g7 = this.f4136u.g(I2);
                    if (g6 <= g7) {
                        if (g6 != g7) {
                            continue;
                        }
                        if (cVar.f4166e.f4172e - ((c) I2.getLayoutParams()).f4166e.f4172e >= 0) {
                        }
                        if (c7 >= 0) {
                        }
                        if (z6 == z7) {
                        }
                    }
                }
                return I;
            }
            i7 += i8;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int s(RecyclerView.r rVar) {
        return W1(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean s0() {
        if (this.F != 0) {
            return true;
        }
        return false;
    }

    public void s2() {
        this.E.b();
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int t(RecyclerView.r rVar) {
        return U1(rVar);
    }

    boolean t2() {
        if (Z() == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int u(RecyclerView.r rVar) {
        return V1(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int v(RecyclerView.r rVar) {
        return W1(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int w1(int i6, RecyclerView.p pVar, RecyclerView.r rVar) {
        return F2(i6, pVar, rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void x1(int i6) {
        SavedState savedState = this.I;
        if (savedState != null && savedState.f4148b != i6) {
            savedState.a();
        }
        this.C = i6;
        this.D = Integer.MIN_VALUE;
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int y1(int i6, RecyclerView.p pVar, RecyclerView.r rVar) {
        return F2(i6, pVar, rVar);
    }

    void y2(int i6, RecyclerView.r rVar) {
        int j22;
        int i7;
        if (i6 > 0) {
            j22 = k2();
            i7 = 1;
        } else {
            j22 = j2();
            i7 = -1;
        }
        this.f4140y.f4284a = true;
        O2(j22, rVar);
        G2(i7);
        androidx.recyclerview.widget.d dVar = this.f4140y;
        dVar.f4286c = j22 + dVar.f4287d;
        dVar.f4285b = Math.abs(i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class LazySpanLookup {

        /* renamed from: a, reason: collision with root package name */
        int[] f4142a;

        /* renamed from: b, reason: collision with root package name */
        List f4143b;

        LazySpanLookup() {
        }

        private int i(int i6) {
            if (this.f4143b == null) {
                return -1;
            }
            FullSpanItem f6 = f(i6);
            if (f6 != null) {
                this.f4143b.remove(f6);
            }
            int size = this.f4143b.size();
            int i7 = 0;
            while (true) {
                if (i7 < size) {
                    if (((FullSpanItem) this.f4143b.get(i7)).f4144b >= i6) {
                        break;
                    }
                    i7++;
                } else {
                    i7 = -1;
                    break;
                }
            }
            if (i7 == -1) {
                return -1;
            }
            FullSpanItem fullSpanItem = (FullSpanItem) this.f4143b.get(i7);
            this.f4143b.remove(i7);
            return fullSpanItem.f4144b;
        }

        private void l(int i6, int i7) {
            List list = this.f4143b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    FullSpanItem fullSpanItem = (FullSpanItem) this.f4143b.get(size);
                    int i8 = fullSpanItem.f4144b;
                    if (i8 >= i6) {
                        fullSpanItem.f4144b = i8 + i7;
                    }
                }
            }
        }

        private void m(int i6, int i7) {
            List list = this.f4143b;
            if (list != null) {
                int i8 = i6 + i7;
                for (int size = list.size() - 1; size >= 0; size--) {
                    FullSpanItem fullSpanItem = (FullSpanItem) this.f4143b.get(size);
                    int i9 = fullSpanItem.f4144b;
                    if (i9 >= i6) {
                        if (i9 < i8) {
                            this.f4143b.remove(size);
                        } else {
                            fullSpanItem.f4144b = i9 - i7;
                        }
                    }
                }
            }
        }

        public void a(FullSpanItem fullSpanItem) {
            if (this.f4143b == null) {
                this.f4143b = new ArrayList();
            }
            int size = this.f4143b.size();
            for (int i6 = 0; i6 < size; i6++) {
                FullSpanItem fullSpanItem2 = (FullSpanItem) this.f4143b.get(i6);
                if (fullSpanItem2.f4144b == fullSpanItem.f4144b) {
                    this.f4143b.remove(i6);
                }
                if (fullSpanItem2.f4144b >= fullSpanItem.f4144b) {
                    this.f4143b.add(i6, fullSpanItem);
                    return;
                }
            }
            this.f4143b.add(fullSpanItem);
        }

        void b() {
            int[] iArr = this.f4142a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f4143b = null;
        }

        void c(int i6) {
            int[] iArr = this.f4142a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i6, 10) + 1];
                this.f4142a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i6 >= iArr.length) {
                int[] iArr3 = new int[o(i6)];
                this.f4142a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f4142a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        int d(int i6) {
            List list = this.f4143b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (((FullSpanItem) this.f4143b.get(size)).f4144b >= i6) {
                        this.f4143b.remove(size);
                    }
                }
            }
            return h(i6);
        }

        public FullSpanItem e(int i6, int i7, int i8, boolean z6) {
            List list = this.f4143b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i9 = 0; i9 < size; i9++) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f4143b.get(i9);
                int i10 = fullSpanItem.f4144b;
                if (i10 >= i7) {
                    return null;
                }
                if (i10 >= i6 && (i8 == 0 || fullSpanItem.f4145e == i8 || (z6 && fullSpanItem.f4147g))) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        public FullSpanItem f(int i6) {
            List list = this.f4143b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f4143b.get(size);
                if (fullSpanItem.f4144b == i6) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        int g(int i6) {
            int[] iArr = this.f4142a;
            if (iArr != null && i6 < iArr.length) {
                return iArr[i6];
            }
            return -1;
        }

        int h(int i6) {
            int[] iArr = this.f4142a;
            if (iArr == null || i6 >= iArr.length) {
                return -1;
            }
            int i7 = i(i6);
            if (i7 == -1) {
                int[] iArr2 = this.f4142a;
                Arrays.fill(iArr2, i6, iArr2.length, -1);
                return this.f4142a.length;
            }
            int i8 = i7 + 1;
            Arrays.fill(this.f4142a, i6, i8, -1);
            return i8;
        }

        void j(int i6, int i7) {
            int[] iArr = this.f4142a;
            if (iArr != null && i6 < iArr.length) {
                int i8 = i6 + i7;
                c(i8);
                int[] iArr2 = this.f4142a;
                System.arraycopy(iArr2, i6, iArr2, i8, (iArr2.length - i6) - i7);
                Arrays.fill(this.f4142a, i6, i8, -1);
                l(i6, i7);
            }
        }

        void k(int i6, int i7) {
            int[] iArr = this.f4142a;
            if (iArr != null && i6 < iArr.length) {
                int i8 = i6 + i7;
                c(i8);
                int[] iArr2 = this.f4142a;
                System.arraycopy(iArr2, i8, iArr2, i6, (iArr2.length - i6) - i7);
                int[] iArr3 = this.f4142a;
                Arrays.fill(iArr3, iArr3.length - i7, iArr3.length, -1);
                m(i6, i7);
            }
        }

        void n(int i6, d dVar) {
            c(i6);
            this.f4142a[i6] = dVar.f4172e;
        }

        int o(int i6) {
            int length = this.f4142a.length;
            while (length <= i6) {
                length *= 2;
            }
            return length;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        @SuppressLint({"BanParcelableUsage"})
        /* loaded from: classes.dex */
        public static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new a();

            /* renamed from: b, reason: collision with root package name */
            int f4144b;

            /* renamed from: e, reason: collision with root package name */
            int f4145e;

            /* renamed from: f, reason: collision with root package name */
            int[] f4146f;

            /* renamed from: g, reason: collision with root package name */
            boolean f4147g;

            /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
            /* loaded from: classes.dex */
            static class a implements Parcelable.Creator {
                a() {
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public FullSpanItem createFromParcel(Parcel parcel) {
                    return new FullSpanItem(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public FullSpanItem[] newArray(int i6) {
                    return new FullSpanItem[i6];
                }
            }

            FullSpanItem(Parcel parcel) {
                this.f4144b = parcel.readInt();
                this.f4145e = parcel.readInt();
                this.f4147g = parcel.readInt() == 1;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    this.f4146f = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            int a(int i6) {
                int[] iArr = this.f4146f;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i6];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f4144b + ", mGapDir=" + this.f4145e + ", mHasUnwantedGapAfter=" + this.f4147g + ", mGapPerSpan=" + Arrays.toString(this.f4146f) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i6) {
                parcel.writeInt(this.f4144b);
                parcel.writeInt(this.f4145e);
                parcel.writeInt(this.f4147g ? 1 : 0);
                int[] iArr = this.f4146f;
                if (iArr != null && iArr.length > 0) {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f4146f);
                } else {
                    parcel.writeInt(0);
                }
            }

            FullSpanItem() {
            }
        }
    }
}
