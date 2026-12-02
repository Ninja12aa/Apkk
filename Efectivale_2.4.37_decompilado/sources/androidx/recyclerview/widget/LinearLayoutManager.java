package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.RestrictTo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.LayoutManager implements ItemTouchHelper$ViewDropHandler, RecyclerView.SmoothScroller.ScrollVectorProvider {
    int A;
    int B;
    private boolean C;
    SavedState D;
    final a E;
    private final b F;
    private int G;
    private int[] H;

    /* renamed from: s, reason: collision with root package name */
    int f3952s;

    /* renamed from: t, reason: collision with root package name */
    private c f3953t;

    /* renamed from: u, reason: collision with root package name */
    f f3954u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f3955v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f3956w;

    /* renamed from: x, reason: collision with root package name */
    boolean f3957x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f3958y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f3959z;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @SuppressLint({"BanParcelableUsage"})
    @RestrictTo
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: b, reason: collision with root package name */
        int f3960b;

        /* renamed from: e, reason: collision with root package name */
        int f3961e;

        /* renamed from: f, reason: collision with root package name */
        boolean f3962f;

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

        boolean a() {
            if (this.f3960b >= 0) {
                return true;
            }
            return false;
        }

        void d() {
            this.f3960b = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeInt(this.f3960b);
            parcel.writeInt(this.f3961e);
            parcel.writeInt(this.f3962f ? 1 : 0);
        }

        SavedState(Parcel parcel) {
            this.f3960b = parcel.readInt();
            this.f3961e = parcel.readInt();
            this.f3962f = parcel.readInt() == 1;
        }

        public SavedState(SavedState savedState) {
            this.f3960b = savedState.f3960b;
            this.f3961e = savedState.f3961e;
            this.f3962f = savedState.f3962f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        f f3963a;

        /* renamed from: b, reason: collision with root package name */
        int f3964b;

        /* renamed from: c, reason: collision with root package name */
        int f3965c;

        /* renamed from: d, reason: collision with root package name */
        boolean f3966d;

        /* renamed from: e, reason: collision with root package name */
        boolean f3967e;

        a() {
            e();
        }

        void a() {
            int m6;
            if (this.f3966d) {
                m6 = this.f3963a.i();
            } else {
                m6 = this.f3963a.m();
            }
            this.f3965c = m6;
        }

        public void b(View view, int i6) {
            if (this.f3966d) {
                this.f3965c = this.f3963a.d(view) + this.f3963a.o();
            } else {
                this.f3965c = this.f3963a.g(view);
            }
            this.f3964b = i6;
        }

        public void c(View view, int i6) {
            int o6 = this.f3963a.o();
            if (o6 >= 0) {
                b(view, i6);
                return;
            }
            this.f3964b = i6;
            if (this.f3966d) {
                int i7 = (this.f3963a.i() - o6) - this.f3963a.d(view);
                this.f3965c = this.f3963a.i() - i7;
                if (i7 > 0) {
                    int e6 = this.f3965c - this.f3963a.e(view);
                    int m6 = this.f3963a.m();
                    int min = e6 - (m6 + Math.min(this.f3963a.g(view) - m6, 0));
                    if (min < 0) {
                        this.f3965c += Math.min(i7, -min);
                        return;
                    }
                    return;
                }
                return;
            }
            int g6 = this.f3963a.g(view);
            int m7 = g6 - this.f3963a.m();
            this.f3965c = g6;
            if (m7 > 0) {
                int i8 = (this.f3963a.i() - Math.min(0, (this.f3963a.i() - o6) - this.f3963a.d(view))) - (g6 + this.f3963a.e(view));
                if (i8 < 0) {
                    this.f3965c -= Math.min(m7, -i8);
                }
            }
        }

        boolean d(View view, RecyclerView.r rVar) {
            RecyclerView.l lVar = (RecyclerView.l) view.getLayoutParams();
            if (!lVar.c() && lVar.a() >= 0 && lVar.a() < rVar.b()) {
                return true;
            }
            return false;
        }

        void e() {
            this.f3964b = -1;
            this.f3965c = Integer.MIN_VALUE;
            this.f3966d = false;
            this.f3967e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f3964b + ", mCoordinate=" + this.f3965c + ", mLayoutFromEnd=" + this.f3966d + ", mValid=" + this.f3967e + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public int f3968a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f3969b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f3970c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f3971d;

        protected b() {
        }

        void a() {
            this.f3968a = 0;
            this.f3969b = false;
            this.f3970c = false;
            this.f3971d = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: b, reason: collision with root package name */
        int f3973b;

        /* renamed from: c, reason: collision with root package name */
        int f3974c;

        /* renamed from: d, reason: collision with root package name */
        int f3975d;

        /* renamed from: e, reason: collision with root package name */
        int f3976e;

        /* renamed from: f, reason: collision with root package name */
        int f3977f;

        /* renamed from: g, reason: collision with root package name */
        int f3978g;

        /* renamed from: k, reason: collision with root package name */
        int f3982k;

        /* renamed from: m, reason: collision with root package name */
        boolean f3984m;

        /* renamed from: a, reason: collision with root package name */
        boolean f3972a = true;

        /* renamed from: h, reason: collision with root package name */
        int f3979h = 0;

        /* renamed from: i, reason: collision with root package name */
        int f3980i = 0;

        /* renamed from: j, reason: collision with root package name */
        boolean f3981j = false;

        /* renamed from: l, reason: collision with root package name */
        List f3983l = null;

        c() {
        }

        private View e() {
            int size = this.f3983l.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = ((RecyclerView.u) this.f3983l.get(i6)).itemView;
                RecyclerView.l lVar = (RecyclerView.l) view.getLayoutParams();
                if (!lVar.c() && this.f3975d == lVar.a()) {
                    b(view);
                    return view;
                }
            }
            return null;
        }

        public void a() {
            b(null);
        }

        public void b(View view) {
            View f6 = f(view);
            if (f6 == null) {
                this.f3975d = -1;
            } else {
                this.f3975d = ((RecyclerView.l) f6.getLayoutParams()).a();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean c(RecyclerView.r rVar) {
            int i6 = this.f3975d;
            if (i6 >= 0 && i6 < rVar.b()) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public View d(RecyclerView.p pVar) {
            if (this.f3983l != null) {
                return e();
            }
            View o6 = pVar.o(this.f3975d);
            this.f3975d += this.f3976e;
            return o6;
        }

        public View f(View view) {
            int a7;
            int size = this.f3983l.size();
            View view2 = null;
            int i6 = Integer.MAX_VALUE;
            for (int i7 = 0; i7 < size; i7++) {
                View view3 = ((RecyclerView.u) this.f3983l.get(i7)).itemView;
                RecyclerView.l lVar = (RecyclerView.l) view3.getLayoutParams();
                if (view3 != view && !lVar.c() && (a7 = (lVar.a() - this.f3975d) * this.f3976e) >= 0 && a7 < i6) {
                    if (a7 == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i6 = a7;
                }
            }
            return view2;
        }
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    private void A2() {
        if (this.f3952s != 1 && q2()) {
            this.f3957x = !this.f3956w;
        } else {
            this.f3957x = this.f3956w;
        }
    }

    private boolean F2(RecyclerView.p pVar, RecyclerView.r rVar, a aVar) {
        View j22;
        int m6;
        if (J() == 0) {
            return false;
        }
        View V = V();
        if (V != null && aVar.d(V, rVar)) {
            aVar.c(V, h0(V));
            return true;
        }
        if (this.f3955v != this.f3958y) {
            return false;
        }
        if (aVar.f3966d) {
            j22 = i2(pVar, rVar);
        } else {
            j22 = j2(pVar, rVar);
        }
        if (j22 == null) {
            return false;
        }
        aVar.b(j22, h0(j22));
        if (!rVar.e() && L1() && (this.f3954u.g(j22) >= this.f3954u.i() || this.f3954u.d(j22) < this.f3954u.m())) {
            if (aVar.f3966d) {
                m6 = this.f3954u.i();
            } else {
                m6 = this.f3954u.m();
            }
            aVar.f3965c = m6;
        }
        return true;
    }

    private boolean G2(RecyclerView.r rVar, a aVar) {
        int i6;
        boolean z6;
        int g6;
        boolean z7 = false;
        if (!rVar.e() && (i6 = this.A) != -1) {
            if (i6 >= 0 && i6 < rVar.b()) {
                aVar.f3964b = this.A;
                SavedState savedState = this.D;
                if (savedState != null && savedState.a()) {
                    boolean z8 = this.D.f3962f;
                    aVar.f3966d = z8;
                    if (z8) {
                        aVar.f3965c = this.f3954u.i() - this.D.f3961e;
                    } else {
                        aVar.f3965c = this.f3954u.m() + this.D.f3961e;
                    }
                    return true;
                }
                if (this.B == Integer.MIN_VALUE) {
                    View C = C(this.A);
                    if (C != null) {
                        if (this.f3954u.e(C) > this.f3954u.n()) {
                            aVar.a();
                            return true;
                        }
                        if (this.f3954u.g(C) - this.f3954u.m() < 0) {
                            aVar.f3965c = this.f3954u.m();
                            aVar.f3966d = false;
                            return true;
                        }
                        if (this.f3954u.i() - this.f3954u.d(C) < 0) {
                            aVar.f3965c = this.f3954u.i();
                            aVar.f3966d = true;
                            return true;
                        }
                        if (aVar.f3966d) {
                            g6 = this.f3954u.d(C) + this.f3954u.o();
                        } else {
                            g6 = this.f3954u.g(C);
                        }
                        aVar.f3965c = g6;
                    } else {
                        if (J() > 0) {
                            if (this.A < h0(I(0))) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (z6 == this.f3957x) {
                                z7 = true;
                            }
                            aVar.f3966d = z7;
                        }
                        aVar.a();
                    }
                    return true;
                }
                boolean z9 = this.f3957x;
                aVar.f3966d = z9;
                if (z9) {
                    aVar.f3965c = this.f3954u.i() - this.B;
                } else {
                    aVar.f3965c = this.f3954u.m() + this.B;
                }
                return true;
            }
            this.A = -1;
            this.B = Integer.MIN_VALUE;
        }
        return false;
    }

    private void H2(RecyclerView.p pVar, RecyclerView.r rVar, a aVar) {
        int i6;
        if (G2(rVar, aVar) || F2(pVar, rVar, aVar)) {
            return;
        }
        aVar.a();
        if (this.f3958y) {
            i6 = rVar.b() - 1;
        } else {
            i6 = 0;
        }
        aVar.f3964b = i6;
    }

    private void I2(int i6, int i7, boolean z6, RecyclerView.r rVar) {
        int i8;
        int m6;
        this.f3953t.f3984m = z2();
        this.f3953t.f3977f = i6;
        int[] iArr = this.H;
        boolean z7 = false;
        iArr[0] = 0;
        int i9 = 1;
        iArr[1] = 0;
        M1(rVar, iArr);
        int max = Math.max(0, this.H[0]);
        int max2 = Math.max(0, this.H[1]);
        if (i6 == 1) {
            z7 = true;
        }
        c cVar = this.f3953t;
        if (z7) {
            i8 = max2;
        } else {
            i8 = max;
        }
        cVar.f3979h = i8;
        if (!z7) {
            max = max2;
        }
        cVar.f3980i = max;
        if (z7) {
            cVar.f3979h = i8 + this.f3954u.j();
            View m22 = m2();
            c cVar2 = this.f3953t;
            if (this.f3957x) {
                i9 = -1;
            }
            cVar2.f3976e = i9;
            int h02 = h0(m22);
            c cVar3 = this.f3953t;
            cVar2.f3975d = h02 + cVar3.f3976e;
            cVar3.f3973b = this.f3954u.d(m22);
            m6 = this.f3954u.d(m22) - this.f3954u.i();
        } else {
            View n22 = n2();
            this.f3953t.f3979h += this.f3954u.m();
            c cVar4 = this.f3953t;
            if (!this.f3957x) {
                i9 = -1;
            }
            cVar4.f3976e = i9;
            int h03 = h0(n22);
            c cVar5 = this.f3953t;
            cVar4.f3975d = h03 + cVar5.f3976e;
            cVar5.f3973b = this.f3954u.g(n22);
            m6 = (-this.f3954u.g(n22)) + this.f3954u.m();
        }
        c cVar6 = this.f3953t;
        cVar6.f3974c = i7;
        if (z6) {
            cVar6.f3974c = i7 - m6;
        }
        cVar6.f3978g = m6;
    }

    private void J2(int i6, int i7) {
        int i8;
        this.f3953t.f3974c = this.f3954u.i() - i7;
        c cVar = this.f3953t;
        if (this.f3957x) {
            i8 = -1;
        } else {
            i8 = 1;
        }
        cVar.f3976e = i8;
        cVar.f3975d = i6;
        cVar.f3977f = 1;
        cVar.f3973b = i7;
        cVar.f3978g = Integer.MIN_VALUE;
    }

    private void K2(a aVar) {
        J2(aVar.f3964b, aVar.f3965c);
    }

    private void L2(int i6, int i7) {
        int i8;
        this.f3953t.f3974c = i7 - this.f3954u.m();
        c cVar = this.f3953t;
        cVar.f3975d = i6;
        if (this.f3957x) {
            i8 = 1;
        } else {
            i8 = -1;
        }
        cVar.f3976e = i8;
        cVar.f3977f = -1;
        cVar.f3973b = i7;
        cVar.f3978g = Integer.MIN_VALUE;
    }

    private void M2(a aVar) {
        L2(aVar.f3964b, aVar.f3965c);
    }

    private int O1(RecyclerView.r rVar) {
        if (J() == 0) {
            return 0;
        }
        T1();
        return i.a(rVar, this.f3954u, Y1(!this.f3959z, true), X1(!this.f3959z, true), this, this.f3959z);
    }

    private int P1(RecyclerView.r rVar) {
        if (J() == 0) {
            return 0;
        }
        T1();
        return i.b(rVar, this.f3954u, Y1(!this.f3959z, true), X1(!this.f3959z, true), this, this.f3959z, this.f3957x);
    }

    private int Q1(RecyclerView.r rVar) {
        if (J() == 0) {
            return 0;
        }
        T1();
        return i.c(rVar, this.f3954u, Y1(!this.f3959z, true), X1(!this.f3959z, true), this, this.f3959z);
    }

    private View V1() {
        return d2(0, J());
    }

    private View W1(RecyclerView.p pVar, RecyclerView.r rVar) {
        return h2(pVar, rVar, 0, J(), rVar.b());
    }

    private View a2() {
        return d2(J() - 1, -1);
    }

    private View b2(RecyclerView.p pVar, RecyclerView.r rVar) {
        return h2(pVar, rVar, J() - 1, -1, rVar.b());
    }

    private View f2() {
        if (this.f3957x) {
            return V1();
        }
        return a2();
    }

    private View g2() {
        if (this.f3957x) {
            return a2();
        }
        return V1();
    }

    private View i2(RecyclerView.p pVar, RecyclerView.r rVar) {
        if (this.f3957x) {
            return W1(pVar, rVar);
        }
        return b2(pVar, rVar);
    }

    private View j2(RecyclerView.p pVar, RecyclerView.r rVar) {
        if (this.f3957x) {
            return b2(pVar, rVar);
        }
        return W1(pVar, rVar);
    }

    private int k2(int i6, RecyclerView.p pVar, RecyclerView.r rVar, boolean z6) {
        int i7;
        int i8 = this.f3954u.i() - i6;
        if (i8 > 0) {
            int i9 = -B2(-i8, pVar, rVar);
            int i10 = i6 + i9;
            if (z6 && (i7 = this.f3954u.i() - i10) > 0) {
                this.f3954u.r(i7);
                return i7 + i9;
            }
            return i9;
        }
        return 0;
    }

    private int l2(int i6, RecyclerView.p pVar, RecyclerView.r rVar, boolean z6) {
        int m6;
        int m7 = i6 - this.f3954u.m();
        if (m7 > 0) {
            int i7 = -B2(m7, pVar, rVar);
            int i8 = i6 + i7;
            if (z6 && (m6 = i8 - this.f3954u.m()) > 0) {
                this.f3954u.r(-m6);
                return i7 - m6;
            }
            return i7;
        }
        return 0;
    }

    private View m2() {
        int J;
        if (this.f3957x) {
            J = 0;
        } else {
            J = J() - 1;
        }
        return I(J);
    }

    private View n2() {
        int i6;
        if (this.f3957x) {
            i6 = J() - 1;
        } else {
            i6 = 0;
        }
        return I(i6);
    }

    private void t2(RecyclerView.p pVar, RecyclerView.r rVar, int i6, int i7) {
        boolean z6;
        if (rVar.g() && J() != 0 && !rVar.e() && L1()) {
            List k6 = pVar.k();
            int size = k6.size();
            int h02 = h0(I(0));
            int i8 = 0;
            int i9 = 0;
            for (int i10 = 0; i10 < size; i10++) {
                RecyclerView.u uVar = (RecyclerView.u) k6.get(i10);
                if (!uVar.isRemoved()) {
                    if (uVar.getLayoutPosition() < h02) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6 != this.f3957x) {
                        i8 += this.f3954u.e(uVar.itemView);
                    } else {
                        i9 += this.f3954u.e(uVar.itemView);
                    }
                }
            }
            this.f3953t.f3983l = k6;
            if (i8 > 0) {
                L2(h0(n2()), i6);
                c cVar = this.f3953t;
                cVar.f3979h = i8;
                cVar.f3974c = 0;
                cVar.a();
                U1(pVar, this.f3953t, rVar, false);
            }
            if (i9 > 0) {
                J2(h0(m2()), i7);
                c cVar2 = this.f3953t;
                cVar2.f3979h = i9;
                cVar2.f3974c = 0;
                cVar2.a();
                U1(pVar, this.f3953t, rVar, false);
            }
            this.f3953t.f3983l = null;
        }
    }

    private void v2(RecyclerView.p pVar, c cVar) {
        if (cVar.f3972a && !cVar.f3984m) {
            int i6 = cVar.f3978g;
            int i7 = cVar.f3980i;
            if (cVar.f3977f == -1) {
                x2(pVar, i6, i7);
            } else {
                y2(pVar, i6, i7);
            }
        }
    }

    private void w2(RecyclerView.p pVar, int i6, int i7) {
        if (i6 != i7) {
            if (i7 > i6) {
                for (int i8 = i7 - 1; i8 >= i6; i8--) {
                    n1(i8, pVar);
                }
                return;
            }
            while (i6 > i7) {
                n1(i6, pVar);
                i6--;
            }
        }
    }

    private void x2(RecyclerView.p pVar, int i6, int i7) {
        int J = J();
        if (i6 >= 0) {
            int h6 = (this.f3954u.h() - i6) + i7;
            if (this.f3957x) {
                for (int i8 = 0; i8 < J; i8++) {
                    View I = I(i8);
                    if (this.f3954u.g(I) < h6 || this.f3954u.q(I) < h6) {
                        w2(pVar, 0, i8);
                        return;
                    }
                }
                return;
            }
            int i9 = J - 1;
            for (int i10 = i9; i10 >= 0; i10--) {
                View I2 = I(i10);
                if (this.f3954u.g(I2) < h6 || this.f3954u.q(I2) < h6) {
                    w2(pVar, i9, i10);
                    return;
                }
            }
        }
    }

    private void y2(RecyclerView.p pVar, int i6, int i7) {
        if (i6 >= 0) {
            int i8 = i6 - i7;
            int J = J();
            if (this.f3957x) {
                int i9 = J - 1;
                for (int i10 = i9; i10 >= 0; i10--) {
                    View I = I(i10);
                    if (this.f3954u.d(I) > i8 || this.f3954u.p(I) > i8) {
                        w2(pVar, i9, i10);
                        return;
                    }
                }
                return;
            }
            for (int i11 = 0; i11 < J; i11++) {
                View I2 = I(i11);
                if (this.f3954u.d(I2) > i8 || this.f3954u.p(I2) > i8) {
                    w2(pVar, 0, i11);
                    return;
                }
            }
        }
    }

    int B2(int i6, RecyclerView.p pVar, RecyclerView.r rVar) {
        int i7;
        if (J() == 0 || i6 == 0) {
            return 0;
        }
        T1();
        this.f3953t.f3972a = true;
        if (i6 > 0) {
            i7 = 1;
        } else {
            i7 = -1;
        }
        int abs = Math.abs(i6);
        I2(i7, abs, true, rVar);
        c cVar = this.f3953t;
        int U1 = cVar.f3978g + U1(pVar, cVar, rVar, false);
        if (U1 < 0) {
            return 0;
        }
        if (abs > U1) {
            i6 = i7 * U1;
        }
        this.f3954u.r(-i6);
        this.f3953t.f3982k = i6;
        return i6;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View C(int i6) {
        int J = J();
        if (J == 0) {
            return null;
        }
        int h02 = i6 - h0(I(0));
        if (h02 >= 0 && h02 < J) {
            View I = I(h02);
            if (h0(I) == i6) {
                return I;
            }
        }
        return super.C(i6);
    }

    public void C2(int i6) {
        if (i6 != 0 && i6 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i6);
        }
        g(null);
        if (i6 == this.f3952s && this.f3954u != null) {
            return;
        }
        f b7 = f.b(this, i6);
        this.f3954u = b7;
        this.E.f3963a = b7;
        this.f3952s = i6;
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.l D() {
        return new RecyclerView.l(-2, -2);
    }

    public void D2(boolean z6) {
        g(null);
        if (z6 == this.f3956w) {
            return;
        }
        this.f3956w = z6;
        t1();
    }

    public void E2(boolean z6) {
        g(null);
        if (this.f3958y == z6) {
            return;
        }
        this.f3958y = z6;
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    boolean G1() {
        if (X() != 1073741824 && p0() != 1073741824 && q0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void I0(RecyclerView recyclerView, RecyclerView.p pVar) {
        super.I0(recyclerView, pVar);
        if (this.C) {
            k1(pVar);
            pVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void I1(RecyclerView recyclerView, RecyclerView.r rVar, int i6) {
        e eVar = new e(recyclerView.getContext());
        eVar.p(i6);
        J1(eVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View J0(View view, int i6, RecyclerView.p pVar, RecyclerView.r rVar) {
        int R1;
        View f22;
        View m22;
        A2();
        if (J() == 0 || (R1 = R1(i6)) == Integer.MIN_VALUE) {
            return null;
        }
        T1();
        I2(R1, (int) (this.f3954u.n() * 0.33333334f), false, rVar);
        c cVar = this.f3953t;
        cVar.f3978g = Integer.MIN_VALUE;
        cVar.f3972a = false;
        U1(pVar, cVar, rVar, true);
        if (R1 == -1) {
            f22 = g2();
        } else {
            f22 = f2();
        }
        if (R1 == -1) {
            m22 = n2();
        } else {
            m22 = m2();
        }
        if (m22.hasFocusable()) {
            if (f22 == null) {
                return null;
            }
            return m22;
        }
        return f22;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void K0(AccessibilityEvent accessibilityEvent) {
        super.K0(accessibilityEvent);
        if (J() > 0) {
            accessibilityEvent.setFromIndex(Z1());
            accessibilityEvent.setToIndex(c2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean L1() {
        if (this.D == null && this.f3955v == this.f3958y) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void M1(RecyclerView.r rVar, int[] iArr) {
        int i6;
        int o22 = o2(rVar);
        if (this.f3953t.f3977f == -1) {
            i6 = 0;
        } else {
            i6 = o22;
            o22 = 0;
        }
        iArr[0] = o22;
        iArr[1] = i6;
    }

    void N1(RecyclerView.r rVar, c cVar, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        int i6 = cVar.f3975d;
        if (i6 >= 0 && i6 < rVar.b()) {
            layoutPrefetchRegistry.a(i6, Math.max(0, cVar.f3978g));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int R1(int i6) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 17) {
                    if (i6 != 33) {
                        if (i6 != 66) {
                            if (i6 == 130 && this.f3952s == 1) {
                                return 1;
                            }
                            return Integer.MIN_VALUE;
                        }
                        if (this.f3952s == 0) {
                            return 1;
                        }
                        return Integer.MIN_VALUE;
                    }
                    if (this.f3952s == 1) {
                        return -1;
                    }
                    return Integer.MIN_VALUE;
                }
                if (this.f3952s == 0) {
                    return -1;
                }
                return Integer.MIN_VALUE;
            }
            if (this.f3952s != 1 && q2()) {
                return -1;
            }
            return 1;
        }
        if (this.f3952s == 1 || !q2()) {
            return -1;
        }
        return 1;
    }

    c S1() {
        return new c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void T1() {
        if (this.f3953t == null) {
            this.f3953t = S1();
        }
    }

    int U1(RecyclerView.p pVar, c cVar, RecyclerView.r rVar, boolean z6) {
        int i6 = cVar.f3974c;
        int i7 = cVar.f3978g;
        if (i7 != Integer.MIN_VALUE) {
            if (i6 < 0) {
                cVar.f3978g = i7 + i6;
            }
            v2(pVar, cVar);
        }
        int i8 = cVar.f3974c + cVar.f3979h;
        b bVar = this.F;
        while (true) {
            if ((!cVar.f3984m && i8 <= 0) || !cVar.c(rVar)) {
                break;
            }
            bVar.a();
            s2(pVar, rVar, cVar, bVar);
            if (!bVar.f3969b) {
                cVar.f3973b += bVar.f3968a * cVar.f3977f;
                if (!bVar.f3970c || cVar.f3983l != null || !rVar.e()) {
                    int i9 = cVar.f3974c;
                    int i10 = bVar.f3968a;
                    cVar.f3974c = i9 - i10;
                    i8 -= i10;
                }
                int i11 = cVar.f3978g;
                if (i11 != Integer.MIN_VALUE) {
                    int i12 = i11 + bVar.f3968a;
                    cVar.f3978g = i12;
                    int i13 = cVar.f3974c;
                    if (i13 < 0) {
                        cVar.f3978g = i12 + i13;
                    }
                    v2(pVar, cVar);
                }
                if (z6 && bVar.f3971d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i6 - cVar.f3974c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void X0(RecyclerView.p pVar, RecyclerView.r rVar) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int k22;
        int i11;
        View C;
        int g6;
        int i12;
        int i13 = -1;
        if ((this.D != null || this.A != -1) && rVar.b() == 0) {
            k1(pVar);
            return;
        }
        SavedState savedState = this.D;
        if (savedState != null && savedState.a()) {
            this.A = this.D.f3960b;
        }
        T1();
        this.f3953t.f3972a = false;
        A2();
        View V = V();
        a aVar = this.E;
        if (aVar.f3967e && this.A == -1 && this.D == null) {
            if (V != null && (this.f3954u.g(V) >= this.f3954u.i() || this.f3954u.d(V) <= this.f3954u.m())) {
                this.E.c(V, h0(V));
            }
        } else {
            aVar.e();
            a aVar2 = this.E;
            aVar2.f3966d = this.f3957x ^ this.f3958y;
            H2(pVar, rVar, aVar2);
            this.E.f3967e = true;
        }
        c cVar = this.f3953t;
        if (cVar.f3982k >= 0) {
            i6 = 1;
        } else {
            i6 = -1;
        }
        cVar.f3977f = i6;
        int[] iArr = this.H;
        iArr[0] = 0;
        iArr[1] = 0;
        M1(rVar, iArr);
        int max = Math.max(0, this.H[0]) + this.f3954u.m();
        int max2 = Math.max(0, this.H[1]) + this.f3954u.j();
        if (rVar.e() && (i11 = this.A) != -1 && this.B != Integer.MIN_VALUE && (C = C(i11)) != null) {
            if (this.f3957x) {
                i12 = this.f3954u.i() - this.f3954u.d(C);
                g6 = this.B;
            } else {
                g6 = this.f3954u.g(C) - this.f3954u.m();
                i12 = this.B;
            }
            int i14 = i12 - g6;
            if (i14 > 0) {
                max += i14;
            } else {
                max2 -= i14;
            }
        }
        a aVar3 = this.E;
        if (!aVar3.f3966d ? !this.f3957x : this.f3957x) {
            i13 = 1;
        }
        u2(pVar, rVar, aVar3, i13);
        w(pVar);
        this.f3953t.f3984m = z2();
        this.f3953t.f3981j = rVar.e();
        this.f3953t.f3980i = 0;
        a aVar4 = this.E;
        if (aVar4.f3966d) {
            M2(aVar4);
            c cVar2 = this.f3953t;
            cVar2.f3979h = max;
            U1(pVar, cVar2, rVar, false);
            c cVar3 = this.f3953t;
            i8 = cVar3.f3973b;
            int i15 = cVar3.f3975d;
            int i16 = cVar3.f3974c;
            if (i16 > 0) {
                max2 += i16;
            }
            K2(this.E);
            c cVar4 = this.f3953t;
            cVar4.f3979h = max2;
            cVar4.f3975d += cVar4.f3976e;
            U1(pVar, cVar4, rVar, false);
            c cVar5 = this.f3953t;
            i7 = cVar5.f3973b;
            int i17 = cVar5.f3974c;
            if (i17 > 0) {
                L2(i15, i8);
                c cVar6 = this.f3953t;
                cVar6.f3979h = i17;
                U1(pVar, cVar6, rVar, false);
                i8 = this.f3953t.f3973b;
            }
        } else {
            K2(aVar4);
            c cVar7 = this.f3953t;
            cVar7.f3979h = max2;
            U1(pVar, cVar7, rVar, false);
            c cVar8 = this.f3953t;
            i7 = cVar8.f3973b;
            int i18 = cVar8.f3975d;
            int i19 = cVar8.f3974c;
            if (i19 > 0) {
                max += i19;
            }
            M2(this.E);
            c cVar9 = this.f3953t;
            cVar9.f3979h = max;
            cVar9.f3975d += cVar9.f3976e;
            U1(pVar, cVar9, rVar, false);
            c cVar10 = this.f3953t;
            i8 = cVar10.f3973b;
            int i20 = cVar10.f3974c;
            if (i20 > 0) {
                J2(i18, i7);
                c cVar11 = this.f3953t;
                cVar11.f3979h = i20;
                U1(pVar, cVar11, rVar, false);
                i7 = this.f3953t.f3973b;
            }
        }
        if (J() > 0) {
            if (this.f3957x ^ this.f3958y) {
                int k23 = k2(i7, pVar, rVar, true);
                i9 = i8 + k23;
                i10 = i7 + k23;
                k22 = l2(i9, pVar, rVar, false);
            } else {
                int l22 = l2(i8, pVar, rVar, true);
                i9 = i8 + l22;
                i10 = i7 + l22;
                k22 = k2(i10, pVar, rVar, false);
            }
            i8 = i9 + k22;
            i7 = i10 + k22;
        }
        t2(pVar, rVar, i8, i7);
        if (!rVar.e()) {
            this.f3954u.s();
        } else {
            this.E.e();
        }
        this.f3955v = this.f3958y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View X1(boolean z6, boolean z7) {
        if (this.f3957x) {
            return e2(0, J(), z6, z7);
        }
        return e2(J() - 1, -1, z6, z7);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void Y0(RecyclerView.r rVar) {
        super.Y0(rVar);
        this.D = null;
        this.A = -1;
        this.B = Integer.MIN_VALUE;
        this.E.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View Y1(boolean z6, boolean z7) {
        if (this.f3957x) {
            return e2(J() - 1, -1, z6, z7);
        }
        return e2(0, J(), z6, z7);
    }

    public int Z1() {
        View e22 = e2(0, J(), false, true);
        if (e22 == null) {
            return -1;
        }
        return h0(e22);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF a(int i6) {
        if (J() == 0) {
            return null;
        }
        boolean z6 = false;
        int i7 = 1;
        if (i6 < h0(I(0))) {
            z6 = true;
        }
        if (z6 != this.f3957x) {
            i7 = -1;
        }
        if (this.f3952s == 0) {
            return new PointF(i7, 0.0f);
        }
        return new PointF(0.0f, i7);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void c1(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.D = (SavedState) parcelable;
            t1();
        }
    }

    public int c2() {
        View e22 = e2(J() - 1, -1, false, true);
        if (e22 == null) {
            return -1;
        }
        return h0(e22);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable d1() {
        if (this.D != null) {
            return new SavedState(this.D);
        }
        SavedState savedState = new SavedState();
        if (J() > 0) {
            T1();
            boolean z6 = this.f3955v ^ this.f3957x;
            savedState.f3962f = z6;
            if (z6) {
                View m22 = m2();
                savedState.f3961e = this.f3954u.i() - this.f3954u.d(m22);
                savedState.f3960b = h0(m22);
                return savedState;
            }
            View n22 = n2();
            savedState.f3960b = h0(n22);
            savedState.f3961e = this.f3954u.g(n22) - this.f3954u.m();
            return savedState;
        }
        savedState.d();
        return savedState;
    }

    View d2(int i6, int i7) {
        int i8;
        int i9;
        T1();
        if (i7 > i6 || i7 < i6) {
            if (this.f3954u.g(I(i6)) < this.f3954u.m()) {
                i8 = 16644;
                i9 = 16388;
            } else {
                i8 = 4161;
                i9 = 4097;
            }
            if (this.f3952s == 0) {
                return this.f4049e.a(i6, i7, i8, i9);
            }
            return this.f4050f.a(i6, i7, i8, i9);
        }
        return I(i6);
    }

    View e2(int i6, int i7, boolean z6, boolean z7) {
        int i8;
        T1();
        int i9 = 320;
        if (z6) {
            i8 = 24579;
        } else {
            i8 = 320;
        }
        if (!z7) {
            i9 = 0;
        }
        if (this.f3952s == 0) {
            return this.f4049e.a(i6, i7, i8, i9);
        }
        return this.f4050f.a(i6, i7, i8, i9);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void g(String str) {
        if (this.D == null) {
            super.g(str);
        }
    }

    View h2(RecyclerView.p pVar, RecyclerView.r rVar, int i6, int i7, int i8) {
        int i9;
        T1();
        int m6 = this.f3954u.m();
        int i10 = this.f3954u.i();
        if (i7 > i6) {
            i9 = 1;
        } else {
            i9 = -1;
        }
        View view = null;
        View view2 = null;
        while (i6 != i7) {
            View I = I(i6);
            int h02 = h0(I);
            if (h02 >= 0 && h02 < i8) {
                if (((RecyclerView.l) I.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = I;
                    }
                } else {
                    if (this.f3954u.g(I) < i10 && this.f3954u.d(I) >= m6) {
                        return I;
                    }
                    if (view == null) {
                        view = I;
                    }
                }
            }
            i6 += i9;
        }
        if (view != null) {
            return view;
        }
        return view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean k() {
        if (this.f3952s == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean l() {
        if (this.f3952s == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void o(int i6, int i7, RecyclerView.r rVar, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        int i8;
        if (this.f3952s != 0) {
            i6 = i7;
        }
        if (J() != 0 && i6 != 0) {
            T1();
            if (i6 > 0) {
                i8 = 1;
            } else {
                i8 = -1;
            }
            I2(i8, Math.abs(i6), true, rVar);
            N1(rVar, this.f3953t, layoutPrefetchRegistry);
        }
    }

    protected int o2(RecyclerView.r rVar) {
        if (rVar.d()) {
            return this.f3954u.n();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void p(int i6, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        boolean z6;
        int i7;
        SavedState savedState = this.D;
        int i8 = -1;
        if (savedState != null && savedState.a()) {
            SavedState savedState2 = this.D;
            z6 = savedState2.f3962f;
            i7 = savedState2.f3960b;
        } else {
            A2();
            z6 = this.f3957x;
            i7 = this.A;
            if (i7 == -1) {
                i7 = z6 ? i6 - 1 : 0;
            }
        }
        if (!z6) {
            i8 = 1;
        }
        for (int i9 = 0; i9 < this.G && i7 >= 0 && i7 < i6; i9++) {
            layoutPrefetchRegistry.a(i7, 0);
            i7 += i8;
        }
    }

    public int p2() {
        return this.f3952s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int q(RecyclerView.r rVar) {
        return O1(rVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean q2() {
        if (Z() == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int r(RecyclerView.r rVar) {
        return P1(rVar);
    }

    public boolean r2() {
        return this.f3959z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int s(RecyclerView.r rVar) {
        return Q1(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean s0() {
        return true;
    }

    void s2(RecyclerView.p pVar, RecyclerView.r rVar, c cVar, b bVar) {
        boolean z6;
        int i6;
        int i7;
        int i8;
        int i9;
        int e02;
        int f6;
        int i10;
        int i11;
        boolean z7;
        View d6 = cVar.d(pVar);
        if (d6 == null) {
            bVar.f3969b = true;
            return;
        }
        RecyclerView.l lVar = (RecyclerView.l) d6.getLayoutParams();
        if (cVar.f3983l == null) {
            boolean z8 = this.f3957x;
            if (cVar.f3977f == -1) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (z8 == z7) {
                d(d6);
            } else {
                e(d6, 0);
            }
        } else {
            boolean z9 = this.f3957x;
            if (cVar.f3977f == -1) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z9 == z6) {
                b(d6);
            } else {
                c(d6, 0);
            }
        }
        A0(d6, 0, 0);
        bVar.f3968a = this.f3954u.e(d6);
        if (this.f3952s == 1) {
            if (q2()) {
                f6 = o0() - f0();
                e02 = f6 - this.f3954u.f(d6);
            } else {
                e02 = e0();
                f6 = this.f3954u.f(d6) + e02;
            }
            if (cVar.f3977f == -1) {
                i11 = cVar.f3973b;
                i10 = i11 - bVar.f3968a;
            } else {
                i10 = cVar.f3973b;
                i11 = bVar.f3968a + i10;
            }
            int i12 = e02;
            i9 = i10;
            i8 = i12;
            i7 = i11;
            i6 = f6;
        } else {
            int g02 = g0();
            int f7 = this.f3954u.f(d6) + g02;
            if (cVar.f3977f == -1) {
                int i13 = cVar.f3973b;
                i8 = i13 - bVar.f3968a;
                i6 = i13;
                i7 = f7;
            } else {
                int i14 = cVar.f3973b;
                i6 = bVar.f3968a + i14;
                i7 = f7;
                i8 = i14;
            }
            i9 = g02;
        }
        z0(d6, i8, i9, i6, i7);
        if (lVar.c() || lVar.b()) {
            bVar.f3970c = true;
        }
        bVar.f3971d = d6.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int t(RecyclerView.r rVar) {
        return O1(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int u(RecyclerView.r rVar) {
        return P1(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int v(RecyclerView.r rVar) {
        return Q1(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int w1(int i6, RecyclerView.p pVar, RecyclerView.r rVar) {
        if (this.f3952s == 1) {
            return 0;
        }
        return B2(i6, pVar, rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void x1(int i6) {
        this.A = i6;
        this.B = Integer.MIN_VALUE;
        SavedState savedState = this.D;
        if (savedState != null) {
            savedState.d();
        }
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int y1(int i6, RecyclerView.p pVar, RecyclerView.r rVar) {
        if (this.f3952s == 0) {
            return 0;
        }
        return B2(i6, pVar, rVar);
    }

    boolean z2() {
        if (this.f3954u.k() == 0 && this.f3954u.h() == 0) {
            return true;
        }
        return false;
    }

    public LinearLayoutManager(Context context, int i6, boolean z6) {
        this.f3952s = 1;
        this.f3956w = false;
        this.f3957x = false;
        this.f3958y = false;
        this.f3959z = true;
        this.A = -1;
        this.B = Integer.MIN_VALUE;
        this.D = null;
        this.E = new a();
        this.F = new b();
        this.G = 2;
        this.H = new int[2];
        C2(i6);
        D2(z6);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i6, int i7) {
        this.f3952s = 1;
        this.f3956w = false;
        this.f3957x = false;
        this.f3958y = false;
        this.f3959z = true;
        this.A = -1;
        this.B = Integer.MIN_VALUE;
        this.D = null;
        this.E = new a();
        this.F = new b();
        this.G = 2;
        this.H = new int[2];
        RecyclerView.LayoutManager.c i02 = RecyclerView.LayoutManager.i0(context, attributeSet, i6, i7);
        C2(i02.f4065a);
        D2(i02.f4067c);
        E2(i02.f4068d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u2(RecyclerView.p pVar, RecyclerView.r rVar, a aVar, int i6) {
    }
}
