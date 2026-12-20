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
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.m implements RecyclerView.w.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final a f15470A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final b f15471B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f15472C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final int[] f15473D;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f15474p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public c f15475q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public p f15476r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f15477s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f15478t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f15479u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f15480v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f15481w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f15482x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f15483y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public d f15484z;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p f15485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15487c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f15488d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f15489e;

        public a() {
            d();
        }

        public final void a() {
            this.f15487c = this.f15488d ? this.f15485a.g() : this.f15485a.k();
        }

        public final void b(int i10, View view) {
            if (this.f15488d) {
                this.f15487c = this.f15485a.m() + this.f15485a.b(view);
            } else {
                this.f15487c = this.f15485a.e(view);
            }
            this.f15486b = i10;
        }

        public final void c(int i10, View view) {
            int iM = this.f15485a.m();
            if (iM >= 0) {
                b(i10, view);
                return;
            }
            this.f15486b = i10;
            if (!this.f15488d) {
                int iE = this.f15485a.e(view);
                int iK = iE - this.f15485a.k();
                this.f15487c = iE;
                if (iK > 0) {
                    int iG = (this.f15485a.g() - Math.min(0, (this.f15485a.g() - iM) - this.f15485a.b(view))) - (this.f15485a.c(view) + iE);
                    if (iG < 0) {
                        this.f15487c -= Math.min(iK, -iG);
                        return;
                    }
                    return;
                }
                return;
            }
            int iG2 = (this.f15485a.g() - iM) - this.f15485a.b(view);
            this.f15487c = this.f15485a.g() - iG2;
            if (iG2 > 0) {
                int iC = this.f15487c - this.f15485a.c(view);
                int iK2 = this.f15485a.k();
                int iMin = iC - (Math.min(this.f15485a.e(view) - iK2, 0) + iK2);
                if (iMin < 0) {
                    this.f15487c = Math.min(iG2, -iMin) + this.f15487c;
                }
            }
        }

        public final void d() {
            this.f15486b = -1;
            this.f15487c = Integer.MIN_VALUE;
            this.f15488d = false;
            this.f15489e = false;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("AnchorInfo{mPosition=");
            sb2.append(this.f15486b);
            sb2.append(", mCoordinate=");
            sb2.append(this.f15487c);
            sb2.append(", mLayoutFromEnd=");
            sb2.append(this.f15488d);
            sb2.append(", mValid=");
            return p183l7.i.j(sb2, this.f15489e, '}');
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f15491b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f15492c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f15493d;
    }

    public static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15496c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f15497d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f15498e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f15499f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f15500g;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f15503j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f15505l;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f15494a = true;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f15501h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f15502i = 0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public List<RecyclerView.A> f15504k = null;

        public final void a(View view) {
            int iB;
            int size = this.f15504k.size();
            View view2 = null;
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < size; i11++) {
                View view3 = this.f15504k.get(i11).f15585a;
                RecyclerView.n nVar = (RecyclerView.n) view3.getLayoutParams();
                if (view3 != view && !nVar.f15641a.i() && (iB = (nVar.f15641a.b() - this.f15497d) * this.f15498e) >= 0 && iB < i10) {
                    view2 = view3;
                    if (iB == 0) {
                        break;
                    } else {
                        i10 = iB;
                    }
                }
            }
            if (view2 == null) {
                this.f15497d = -1;
            } else {
                this.f15497d = ((RecyclerView.n) view2.getLayoutParams()).f15641a.b();
            }
        }

        public final View b(RecyclerView.s sVar) {
            List<RecyclerView.A> list = this.f15504k;
            if (list == null) {
                View view = sVar.i(this.f15497d, Long.MAX_VALUE).f15585a;
                this.f15497d += this.f15498e;
                return view;
            }
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view2 = this.f15504k.get(i10).f15585a;
                RecyclerView.n nVar = (RecyclerView.n) view2.getLayoutParams();
                if (!nVar.f15641a.i() && this.f15497d == nVar.f15641a.b()) {
                    a(view2);
                    return view2;
                }
            }
            return null;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15507b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f15508c;

        public class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public final d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d() {
        }

        public d(Parcel parcel) {
            this.f15506a = parcel.readInt();
            this.f15507b = parcel.readInt();
            this.f15508c = parcel.readInt() == 1;
        }

        public d(d dVar) {
            this.f15506a = dVar.f15506a;
            this.f15507b = dVar.f15507b;
            this.f15508c = dVar.f15508c;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f15506a);
            parcel.writeInt(this.f15507b);
            parcel.writeInt(this.f15508c ? 1 : 0);
        }
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    public LinearLayoutManager(Context context, int i10, boolean z10) {
        this.f15474p = 1;
        this.f15478t = false;
        this.f15479u = false;
        this.f15480v = false;
        this.f15481w = true;
        this.f15482x = -1;
        this.f15483y = Integer.MIN_VALUE;
        this.f15484z = null;
        this.f15470A = new a();
        this.f15471B = new b();
        this.f15472C = 2;
        this.f15473D = new int[2];
        Y0(i10);
        c(null);
        if (z10 == this.f15478t) {
            return;
        }
        this.f15478t = z10;
        k0();
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f15474p = 1;
        this.f15478t = false;
        this.f15479u = false;
        this.f15480v = false;
        this.f15481w = true;
        this.f15482x = -1;
        this.f15483y = Integer.MIN_VALUE;
        this.f15484z = null;
        this.f15470A = new a();
        this.f15471B = new b();
        this.f15472C = 2;
        this.f15473D = new int[2];
        RecyclerView.m.c cVarG = RecyclerView.m.G(context, attributeSet, i10, i11);
        Y0(cVarG.f15637a);
        boolean z10 = cVarG.f15639c;
        c(null);
        if (z10 != this.f15478t) {
            this.f15478t = z10;
            k0();
        }
        Z0(cVarG.f15640d);
    }

    public void A0(RecyclerView.x xVar, c cVar, j.b bVar) {
        int i10 = cVar.f15497d;
        if (i10 < 0 || i10 >= xVar.b()) {
            return;
        }
        bVar.a(i10, Math.max(0, cVar.f15500g));
    }

    public final int B0(RecyclerView.x xVar) {
        if (v() == 0) {
            return 0;
        }
        F0();
        p pVar = this.f15476r;
        boolean z10 = !this.f15481w;
        return u.a(xVar, pVar, I0(z10), H0(z10), this, this.f15481w);
    }

    public final int C0(RecyclerView.x xVar) {
        if (v() == 0) {
            return 0;
        }
        F0();
        p pVar = this.f15476r;
        boolean z10 = !this.f15481w;
        return u.b(xVar, pVar, I0(z10), H0(z10), this, this.f15481w, this.f15479u);
    }

    public final int D0(RecyclerView.x xVar) {
        if (v() == 0) {
            return 0;
        }
        F0();
        p pVar = this.f15476r;
        boolean z10 = !this.f15481w;
        return u.c(xVar, pVar, I0(z10), H0(z10), this, this.f15481w);
    }

    public final int E0(int i10) {
        if (i10 == 1) {
            return (this.f15474p != 1 && R0()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.f15474p != 1 && R0()) ? -1 : 1;
        }
        if (i10 == 17) {
            return this.f15474p == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return this.f15474p == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 != 66) {
            return (i10 == 130 && this.f15474p == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f15474p == 0 ? 1 : Integer.MIN_VALUE;
    }

    public final void F0() {
        if (this.f15475q == null) {
            this.f15475q = new c();
        }
    }

    public final int G0(RecyclerView.s sVar, c cVar, RecyclerView.x xVar, boolean z10) {
        int i10;
        int i11 = cVar.f15496c;
        int i12 = cVar.f15500g;
        if (i12 != Integer.MIN_VALUE) {
            if (i11 < 0) {
                cVar.f15500g = i12 + i11;
            }
            U0(sVar, cVar);
        }
        int i13 = cVar.f15496c + cVar.f15501h;
        while (true) {
            if ((!cVar.f15505l && i13 <= 0) || (i10 = cVar.f15497d) < 0 || i10 >= xVar.b()) {
                break;
            }
            b bVar = this.f15471B;
            bVar.f15490a = 0;
            bVar.f15491b = false;
            bVar.f15492c = false;
            bVar.f15493d = false;
            S0(sVar, xVar, cVar, bVar);
            if (!bVar.f15491b) {
                int i14 = cVar.f15495b;
                int i15 = bVar.f15490a;
                cVar.f15495b = (cVar.f15499f * i15) + i14;
                if (!bVar.f15492c || cVar.f15504k != null || !xVar.f15683g) {
                    cVar.f15496c -= i15;
                    i13 -= i15;
                }
                int i16 = cVar.f15500g;
                if (i16 != Integer.MIN_VALUE) {
                    int i17 = i16 + i15;
                    cVar.f15500g = i17;
                    int i18 = cVar.f15496c;
                    if (i18 < 0) {
                        cVar.f15500g = i17 + i18;
                    }
                    U0(sVar, cVar);
                }
                if (z10 && bVar.f15493d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i11 - cVar.f15496c;
    }

    public final View H0(boolean z10) {
        return this.f15479u ? L0(0, v(), z10) : L0(v() - 1, -1, z10);
    }

    public final View I0(boolean z10) {
        return this.f15479u ? L0(v() - 1, -1, z10) : L0(0, v(), z10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean J() {
        return true;
    }

    public final int J0() {
        View viewL0 = L0(v() - 1, -1, false);
        if (viewL0 == null) {
            return -1;
        }
        return RecyclerView.m.F(viewL0);
    }

    public final View K0(int i10, int i11) {
        int i12;
        int i13;
        F0();
        if (i11 <= i10 && i11 >= i10) {
            return u(i10);
        }
        if (this.f15476r.e(u(i10)) < this.f15476r.k()) {
            i12 = 16644;
            i13 = 16388;
        } else {
            i12 = 4161;
            i13 = 4097;
        }
        return this.f15474p == 0 ? this.f15622c.a(i10, i11, i12, i13) : this.f15623d.a(i10, i11, i12, i13);
    }

    public final View L0(int i10, int i11, boolean z10) {
        F0();
        int i12 = z10 ? 24579 : 320;
        return this.f15474p == 0 ? this.f15622c.a(i10, i11, i12, 320) : this.f15623d.a(i10, i11, i12, 320);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    public View M0(RecyclerView.s sVar, RecyclerView.x xVar, boolean z10, boolean z11) {
        int i10;
        int iV;
        int i11;
        F0();
        int iV2 = v();
        if (z11) {
            iV = v() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = iV2;
            iV = 0;
            i11 = 1;
        }
        int iB = xVar.b();
        int iK = this.f15476r.k();
        int iG = this.f15476r.g();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iV != i10) {
            View viewU = u(iV);
            int iF = RecyclerView.m.F(viewU);
            int iE = this.f15476r.e(viewU);
            int iB2 = this.f15476r.b(viewU);
            if (iF >= 0 && iF < iB) {
                if (!((RecyclerView.n) viewU.getLayoutParams()).f15641a.i()) {
                    boolean z12 = iB2 <= iK && iE < iK;
                    boolean z13 = iE >= iG && iB2 > iG;
                    if (!z12 && !z13) {
                        return viewU;
                    }
                    if (z10) {
                        if (z13) {
                            view2 = viewU;
                        } else if (view == null) {
                            view = viewU;
                        }
                    } else if (z12) {
                        view2 = viewU;
                    } else if (view == null) {
                        view = viewU;
                    }
                } else if (view3 == null) {
                    view3 = viewU;
                }
            }
            iV += i11;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    public final int N0(int i10, RecyclerView.s sVar, RecyclerView.x xVar, boolean z10) {
        int iG;
        int iG2 = this.f15476r.g() - i10;
        if (iG2 <= 0) {
            return 0;
        }
        int i11 = -X0(-iG2, sVar, xVar);
        int i12 = i10 + i11;
        if (!z10 || (iG = this.f15476r.g() - i12) <= 0) {
            return i11;
        }
        this.f15476r.p(iG);
        return iG + i11;
    }

    public final int O0(int i10, RecyclerView.s sVar, RecyclerView.x xVar, boolean z10) {
        int iK;
        int iK2 = i10 - this.f15476r.k();
        if (iK2 <= 0) {
            return 0;
        }
        int i11 = -X0(iK2, sVar, xVar);
        int i12 = i10 + i11;
        if (!z10 || (iK = i12 - this.f15476r.k()) <= 0) {
            return i11;
        }
        this.f15476r.p(-iK);
        return i11 - iK;
    }

    public final View P0() {
        return u(this.f15479u ? 0 : v() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void Q(RecyclerView recyclerView) {
    }

    public final View Q0() {
        return u(this.f15479u ? v() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public View R(View view, int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        int iE0;
        View viewK0;
        W0();
        if (v() == 0 || (iE0 = E0(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        F0();
        a1(iE0, (int) (this.f15476r.l() * 0.33333334f), false, xVar);
        c cVar = this.f15475q;
        cVar.f15500g = Integer.MIN_VALUE;
        cVar.f15494a = false;
        G0(sVar, cVar, xVar, true);
        if (iE0 == -1) {
            viewK0 = this.f15479u ? K0(v() - 1, -1) : K0(0, v());
        } else {
            viewK0 = this.f15479u ? K0(0, v()) : K0(v() - 1, -1);
        }
        View viewQ0 = iE0 == -1 ? Q0() : P0();
        if (!viewQ0.hasFocusable()) {
            return viewK0;
        }
        if (viewK0 == null) {
            return null;
        }
        return viewQ0;
    }

    public final boolean R0() {
        return A() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void S(AccessibilityEvent accessibilityEvent) {
        super.S(accessibilityEvent);
        if (v() > 0) {
            View viewL0 = L0(0, v(), false);
            accessibilityEvent.setFromIndex(viewL0 == null ? -1 : RecyclerView.m.F(viewL0));
            accessibilityEvent.setToIndex(J0());
        }
    }

    public void S0(RecyclerView.s sVar, RecyclerView.x xVar, c cVar, b bVar) {
        int iC;
        int i10;
        int i11;
        int iD;
        View viewB = cVar.b(sVar);
        if (viewB == null) {
            bVar.f15491b = true;
            return;
        }
        RecyclerView.n nVar = (RecyclerView.n) viewB.getLayoutParams();
        if (cVar.f15504k == null) {
            if (this.f15479u == (cVar.f15499f == -1)) {
                b(viewB, -1, false);
            } else {
                b(viewB, 0, false);
            }
        } else {
            if (this.f15479u == (cVar.f15499f == -1)) {
                b(viewB, -1, true);
            } else {
                b(viewB, 0, true);
            }
        }
        RecyclerView.n nVar2 = (RecyclerView.n) viewB.getLayoutParams();
        Rect rectJ = this.f15621b.J(viewB);
        int i12 = rectJ.left + rectJ.right;
        int i13 = rectJ.top + rectJ.bottom;
        int iW = RecyclerView.m.w(this.f15633n, this.f15631l, D() + C() + ((ViewGroup.MarginLayoutParams) nVar2).leftMargin + ((ViewGroup.MarginLayoutParams) nVar2).rightMargin + i12, ((ViewGroup.MarginLayoutParams) nVar2).width, d());
        int iW2 = RecyclerView.m.w(this.f15634o, this.f15632m, B() + E() + ((ViewGroup.MarginLayoutParams) nVar2).topMargin + ((ViewGroup.MarginLayoutParams) nVar2).bottomMargin + i13, ((ViewGroup.MarginLayoutParams) nVar2).height, e());
        if (t0(viewB, iW, iW2, nVar2)) {
            viewB.measure(iW, iW2);
        }
        bVar.f15490a = this.f15476r.c(viewB);
        if (this.f15474p == 1) {
            if (R0()) {
                iD = this.f15633n - D();
                iC = iD - this.f15476r.d(viewB);
            } else {
                iC = C();
                iD = this.f15476r.d(viewB) + iC;
            }
            if (cVar.f15499f == -1) {
                i10 = cVar.f15495b;
                i11 = i10 - bVar.f15490a;
            } else {
                i11 = cVar.f15495b;
                i10 = bVar.f15490a + i11;
            }
        } else {
            int iE = E();
            int iD2 = this.f15476r.d(viewB) + iE;
            if (cVar.f15499f == -1) {
                int i14 = cVar.f15495b;
                int i15 = i14 - bVar.f15490a;
                iD = i14;
                i10 = iD2;
                iC = i15;
                i11 = iE;
            } else {
                int i16 = cVar.f15495b;
                int i17 = bVar.f15490a + i16;
                iC = i16;
                i10 = iD2;
                i11 = iE;
                iD = i17;
            }
        }
        RecyclerView.m.L(viewB, iC, i11, iD, i10);
        if (nVar.f15641a.i() || nVar.f15641a.l()) {
            bVar.f15492c = true;
        }
        bVar.f15493d = viewB.hasFocusable();
    }

    public void T0(RecyclerView.s sVar, RecyclerView.x xVar, a aVar, int i10) {
    }

    public final void U0(RecyclerView.s sVar, c cVar) {
        if (!cVar.f15494a || cVar.f15505l) {
            return;
        }
        int i10 = cVar.f15500g;
        int i11 = cVar.f15502i;
        if (cVar.f15499f == -1) {
            int iV = v();
            if (i10 < 0) {
                return;
            }
            int iF = (this.f15476r.f() - i10) + i11;
            if (this.f15479u) {
                for (int i12 = 0; i12 < iV; i12++) {
                    View viewU = u(i12);
                    if (this.f15476r.e(viewU) < iF || this.f15476r.o(viewU) < iF) {
                        V0(sVar, 0, i12);
                        return;
                    }
                }
                return;
            }
            int i13 = iV - 1;
            for (int i14 = i13; i14 >= 0; i14--) {
                View viewU2 = u(i14);
                if (this.f15476r.e(viewU2) < iF || this.f15476r.o(viewU2) < iF) {
                    V0(sVar, i13, i14);
                    return;
                }
            }
            return;
        }
        if (i10 < 0) {
            return;
        }
        int i15 = i10 - i11;
        int iV2 = v();
        if (!this.f15479u) {
            for (int i16 = 0; i16 < iV2; i16++) {
                View viewU3 = u(i16);
                if (this.f15476r.b(viewU3) > i15 || this.f15476r.n(viewU3) > i15) {
                    V0(sVar, 0, i16);
                    return;
                }
            }
            return;
        }
        int i17 = iV2 - 1;
        for (int i18 = i17; i18 >= 0; i18--) {
            View viewU4 = u(i18);
            if (this.f15476r.b(viewU4) > i15 || this.f15476r.n(viewU4) > i15) {
                V0(sVar, i17, i18);
                return;
            }
        }
    }

    public final void V0(RecyclerView.s sVar, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        if (i11 <= i10) {
            while (i10 > i11) {
                View viewU = u(i10);
                i0(i10);
                sVar.f(viewU);
                i10--;
            }
            return;
        }
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            View viewU2 = u(i12);
            i0(i12);
            sVar.f(viewU2);
        }
    }

    public final void W0() {
        if (this.f15474p == 1 || !R0()) {
            this.f15479u = this.f15478t;
        } else {
            this.f15479u = !this.f15478t;
        }
    }

    public final int X0(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (v() == 0 || i10 == 0) {
            return 0;
        }
        F0();
        this.f15475q.f15494a = true;
        int i11 = i10 > 0 ? 1 : -1;
        int iAbs = Math.abs(i10);
        a1(i11, iAbs, true, xVar);
        c cVar = this.f15475q;
        int iG0 = G0(sVar, cVar, xVar, false) + cVar.f15500g;
        if (iG0 < 0) {
            return 0;
        }
        if (iAbs > iG0) {
            i10 = i11 * iG0;
        }
        this.f15476r.p(-i10);
        this.f15475q.f15503j = i10;
        return i10;
    }

    public final void Y0(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException(Dc.a.k(i10, "invalid orientation:"));
        }
        c(null);
        if (i10 != this.f15474p || this.f15476r == null) {
            p pVarA = p.a(this, i10);
            this.f15476r = pVarA;
            this.f15470A.f15485a = pVarA;
            this.f15474p = i10;
            k0();
        }
    }

    public void Z0(boolean z10) {
        c(null);
        if (this.f15480v == z10) {
            return;
        }
        this.f15480v = z10;
        k0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.w.b
    public final PointF a(int i10) {
        if (v() == 0) {
            return null;
        }
        int i11 = (i10 < RecyclerView.m.F(u(0))) != this.f15479u ? -1 : 1;
        return this.f15474p == 0 ? new PointF(i11, 0.0f) : new PointF(0.0f, i11);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:107:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:114:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:118:0x0208 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x020c  */
    /* JADX WARN: Code duplicated, block: B:122:0x020f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x0213  */
    /* JADX WARN: Code duplicated, block: B:126:0x0216 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x0218  */
    /* JADX WARN: Code duplicated, block: B:129:0x021c  */
    /* JADX WARN: Code duplicated, block: B:131:0x0220  */
    /* JADX WARN: Code duplicated, block: B:133:0x0227  */
    /* JADX WARN: Code duplicated, block: B:134:0x022d  */
    /* JADX WARN: Code duplicated, block: B:91:0x018a  */
    /* JADX WARN: Code duplicated, block: B:93:0x018e  */
    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void a0(RecyclerView.s sVar, RecyclerView.x xVar) {
        View focusedChild;
        int iB;
        RecyclerView recyclerView;
        View focusedChild2;
        boolean z10;
        boolean z11;
        View viewM0;
        int iE;
        int iB2;
        int iK;
        int iG;
        boolean z12;
        boolean z13;
        RecyclerView.n nVar;
        int i10;
        int i11;
        int i12;
        List<RecyclerView.A> list;
        int i13;
        int i14;
        int iN0;
        int i15;
        View viewQ;
        int iE2;
        int iG2;
        int i16;
        int i17 = -1;
        if (!(this.f15484z == null && this.f15482x == -1) && xVar.b() == 0) {
            f0(sVar);
            return;
        }
        d dVar = this.f15484z;
        if (dVar != null && (i16 = dVar.f15506a) >= 0) {
            this.f15482x = i16;
        }
        F0();
        this.f15475q.f15494a = false;
        W0();
        RecyclerView recyclerView2 = this.f15621b;
        if (recyclerView2 == null || (focusedChild = recyclerView2.getFocusedChild()) == null || this.f15620a.f15763c.contains(focusedChild)) {
            focusedChild = null;
        }
        a aVar = this.f15470A;
        if (!aVar.f15489e || this.f15482x != -1 || this.f15484z != null) {
            aVar.d();
            aVar.f15488d = this.f15479u ^ this.f15480v;
            if (xVar.f15683g || (i10 = this.f15482x) == -1) {
                if (v() != 0) {
                    recyclerView = this.f15621b;
                    if (recyclerView != null || (focusedChild2 = recyclerView.getFocusedChild()) == null || this.f15620a.f15763c.contains(focusedChild2)) {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        nVar = (RecyclerView.n) focusedChild2.getLayoutParams();
                        if (!nVar.f15641a.i() || nVar.f15641a.b() < 0 || nVar.f15641a.b() >= xVar.b()) {
                            z10 = this.f15477s;
                            z11 = this.f15480v;
                            if (z10 == z11 || (viewM0 = M0(sVar, xVar, aVar.f15488d, z11)) == null) {
                                aVar.a();
                                if (this.f15480v) {
                                    iB = xVar.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                aVar.f15486b = iB;
                            } else {
                                aVar.b(RecyclerView.m.F(viewM0), viewM0);
                                if (!xVar.f15683g && y0()) {
                                    iE = this.f15476r.e(viewM0);
                                    iB2 = this.f15476r.b(viewM0);
                                    iK = this.f15476r.k();
                                    iG = this.f15476r.g();
                                    if (iB2 <= iK || iE >= iK) {
                                        z12 = false;
                                    } else {
                                        z12 = true;
                                    }
                                    if (iE >= iG || iB2 <= iG) {
                                        z13 = false;
                                    } else {
                                        z13 = true;
                                    }
                                    if (z12 || z13) {
                                        if (aVar.f15488d) {
                                            iK = iG;
                                        }
                                        aVar.f15487c = iK;
                                    }
                                }
                            }
                        } else {
                            aVar.c(RecyclerView.m.F(focusedChild2), focusedChild2);
                        }
                    } else {
                        z10 = this.f15477s;
                        z11 = this.f15480v;
                        if (z10 == z11) {
                            aVar.a();
                            if (this.f15480v) {
                                iB = xVar.b() - 1;
                            } else {
                                iB = 0;
                            }
                            aVar.f15486b = iB;
                        } else {
                            aVar.b(RecyclerView.m.F(viewM0), viewM0);
                            if (!xVar.f15683g) {
                                iE = this.f15476r.e(viewM0);
                                iB2 = this.f15476r.b(viewM0);
                                iK = this.f15476r.k();
                                iG = this.f15476r.g();
                                if (iB2 <= iK) {
                                    z12 = false;
                                } else {
                                    z12 = false;
                                }
                                if (iE >= iG) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                if (z12) {
                                    if (aVar.f15488d) {
                                        iK = iG;
                                    }
                                    aVar.f15487c = iK;
                                } else {
                                    if (aVar.f15488d) {
                                        iK = iG;
                                    }
                                    aVar.f15487c = iK;
                                }
                            }
                        }
                    }
                } else {
                    aVar.a();
                    if (this.f15480v) {
                        iB = xVar.b() - 1;
                    } else {
                        iB = 0;
                    }
                    aVar.f15486b = iB;
                }
            } else if (i10 < 0 || i10 >= xVar.b()) {
                this.f15482x = -1;
                this.f15483y = Integer.MIN_VALUE;
                if (v() != 0) {
                    recyclerView = this.f15621b;
                    if (recyclerView != null) {
                        focusedChild2 = null;
                    } else {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        nVar = (RecyclerView.n) focusedChild2.getLayoutParams();
                        if (nVar.f15641a.i()) {
                            z10 = this.f15477s;
                            z11 = this.f15480v;
                            if (z10 == z11) {
                                aVar.a();
                                if (this.f15480v) {
                                    iB = xVar.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                aVar.f15486b = iB;
                            } else {
                                aVar.b(RecyclerView.m.F(viewM0), viewM0);
                                if (!xVar.f15683g) {
                                    iE = this.f15476r.e(viewM0);
                                    iB2 = this.f15476r.b(viewM0);
                                    iK = this.f15476r.k();
                                    iG = this.f15476r.g();
                                    if (iB2 <= iK) {
                                        z12 = false;
                                    } else {
                                        z12 = false;
                                    }
                                    if (iE >= iG) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z12) {
                                        if (aVar.f15488d) {
                                            iK = iG;
                                        }
                                        aVar.f15487c = iK;
                                    } else {
                                        if (aVar.f15488d) {
                                            iK = iG;
                                        }
                                        aVar.f15487c = iK;
                                    }
                                }
                            }
                        } else {
                            z10 = this.f15477s;
                            z11 = this.f15480v;
                            if (z10 == z11) {
                                aVar.a();
                                if (this.f15480v) {
                                    iB = xVar.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                aVar.f15486b = iB;
                            } else {
                                aVar.b(RecyclerView.m.F(viewM0), viewM0);
                                if (!xVar.f15683g) {
                                    iE = this.f15476r.e(viewM0);
                                    iB2 = this.f15476r.b(viewM0);
                                    iK = this.f15476r.k();
                                    iG = this.f15476r.g();
                                    if (iB2 <= iK) {
                                        z12 = false;
                                    } else {
                                        z12 = false;
                                    }
                                    if (iE >= iG) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z12) {
                                        if (aVar.f15488d) {
                                            iK = iG;
                                        }
                                        aVar.f15487c = iK;
                                    } else {
                                        if (aVar.f15488d) {
                                            iK = iG;
                                        }
                                        aVar.f15487c = iK;
                                    }
                                }
                            }
                        }
                    } else {
                        z10 = this.f15477s;
                        z11 = this.f15480v;
                        if (z10 == z11) {
                            aVar.a();
                            if (this.f15480v) {
                                iB = xVar.b() - 1;
                            } else {
                                iB = 0;
                            }
                            aVar.f15486b = iB;
                        } else {
                            aVar.b(RecyclerView.m.F(viewM0), viewM0);
                            if (!xVar.f15683g) {
                                iE = this.f15476r.e(viewM0);
                                iB2 = this.f15476r.b(viewM0);
                                iK = this.f15476r.k();
                                iG = this.f15476r.g();
                                if (iB2 <= iK) {
                                    z12 = false;
                                } else {
                                    z12 = false;
                                }
                                if (iE >= iG) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                if (z12) {
                                    if (aVar.f15488d) {
                                        iK = iG;
                                    }
                                    aVar.f15487c = iK;
                                } else {
                                    if (aVar.f15488d) {
                                        iK = iG;
                                    }
                                    aVar.f15487c = iK;
                                }
                            }
                        }
                    }
                } else {
                    aVar.a();
                    if (this.f15480v) {
                        iB = xVar.b() - 1;
                    } else {
                        iB = 0;
                    }
                    aVar.f15486b = iB;
                }
            } else {
                int i18 = this.f15482x;
                aVar.f15486b = i18;
                d dVar2 = this.f15484z;
                if (dVar2 != null && dVar2.f15506a >= 0) {
                    boolean z14 = dVar2.f15508c;
                    aVar.f15488d = z14;
                    if (z14) {
                        aVar.f15487c = this.f15476r.g() - this.f15484z.f15507b;
                    } else {
                        aVar.f15487c = this.f15476r.k() + this.f15484z.f15507b;
                    }
                } else if (this.f15483y == Integer.MIN_VALUE) {
                    View viewQ2 = q(i18);
                    if (viewQ2 == null) {
                        if (v() > 0) {
                            aVar.f15488d = (this.f15482x < RecyclerView.m.F(u(0))) == this.f15479u;
                        }
                        aVar.a();
                    } else if (this.f15476r.c(viewQ2) > this.f15476r.l()) {
                        aVar.a();
                    } else if (this.f15476r.e(viewQ2) - this.f15476r.k() < 0) {
                        aVar.f15487c = this.f15476r.k();
                        aVar.f15488d = false;
                    } else if (this.f15476r.g() - this.f15476r.b(viewQ2) < 0) {
                        aVar.f15487c = this.f15476r.g();
                        aVar.f15488d = true;
                    } else {
                        aVar.f15487c = aVar.f15488d ? this.f15476r.m() + this.f15476r.b(viewQ2) : this.f15476r.e(viewQ2);
                    }
                } else {
                    boolean z15 = this.f15479u;
                    aVar.f15488d = z15;
                    if (z15) {
                        aVar.f15487c = this.f15476r.g() - this.f15483y;
                    } else {
                        aVar.f15487c = this.f15476r.k() + this.f15483y;
                    }
                }
            }
            aVar.f15489e = true;
        } else if (focusedChild != null && (this.f15476r.e(focusedChild) >= this.f15476r.g() || this.f15476r.b(focusedChild) <= this.f15476r.k())) {
            aVar.c(RecyclerView.m.F(focusedChild), focusedChild);
        }
        c cVar = this.f15475q;
        cVar.f15499f = cVar.f15503j >= 0 ? 1 : -1;
        int[] iArr = this.f15473D;
        iArr[0] = 0;
        iArr[1] = 0;
        z0(xVar, iArr);
        int iK2 = this.f15476r.k() + Math.max(0, iArr[0]);
        int iH = this.f15476r.h() + Math.max(0, iArr[1]);
        if (xVar.f15683g && (i15 = this.f15482x) != -1 && this.f15483y != Integer.MIN_VALUE && (viewQ = q(i15)) != null) {
            if (this.f15479u) {
                iG2 = this.f15476r.g() - this.f15476r.b(viewQ);
                iE2 = this.f15483y;
            } else {
                iE2 = this.f15476r.e(viewQ) - this.f15476r.k();
                iG2 = this.f15483y;
            }
            int i19 = iG2 - iE2;
            if (i19 > 0) {
                iK2 += i19;
            } else {
                iH -= i19;
            }
        }
        if (!aVar.f15488d ? !this.f15479u : this.f15479u) {
            i17 = 1;
        }
        T0(sVar, xVar, aVar, i17);
        p(sVar);
        this.f15475q.f15505l = this.f15476r.i() == 0 && this.f15476r.f() == 0;
        this.f15475q.getClass();
        this.f15475q.f15502i = 0;
        if (aVar.f15488d) {
            c1(aVar.f15486b, aVar.f15487c);
            c cVar2 = this.f15475q;
            cVar2.f15501h = iK2;
            G0(sVar, cVar2, xVar, false);
            c cVar3 = this.f15475q;
            i12 = cVar3.f15495b;
            int i20 = cVar3.f15497d;
            int i21 = cVar3.f15496c;
            if (i21 > 0) {
                iH += i21;
            }
            b1(aVar.f15486b, aVar.f15487c);
            c cVar4 = this.f15475q;
            cVar4.f15501h = iH;
            cVar4.f15497d += cVar4.f15498e;
            G0(sVar, cVar4, xVar, false);
            c cVar5 = this.f15475q;
            i11 = cVar5.f15495b;
            int i22 = cVar5.f15496c;
            if (i22 > 0) {
                c1(i20, i12);
                c cVar6 = this.f15475q;
                cVar6.f15501h = i22;
                G0(sVar, cVar6, xVar, false);
                i12 = this.f15475q.f15495b;
            }
        } else {
            b1(aVar.f15486b, aVar.f15487c);
            c cVar7 = this.f15475q;
            cVar7.f15501h = iH;
            G0(sVar, cVar7, xVar, false);
            c cVar8 = this.f15475q;
            i11 = cVar8.f15495b;
            int i23 = cVar8.f15497d;
            int i24 = cVar8.f15496c;
            if (i24 > 0) {
                iK2 += i24;
            }
            c1(aVar.f15486b, aVar.f15487c);
            c cVar9 = this.f15475q;
            cVar9.f15501h = iK2;
            cVar9.f15497d += cVar9.f15498e;
            G0(sVar, cVar9, xVar, false);
            c cVar10 = this.f15475q;
            int i25 = cVar10.f15495b;
            int i26 = cVar10.f15496c;
            if (i26 > 0) {
                b1(i23, i11);
                c cVar11 = this.f15475q;
                cVar11.f15501h = i26;
                G0(sVar, cVar11, xVar, false);
                i11 = this.f15475q.f15495b;
            }
            i12 = i25;
        }
        if (v() > 0) {
            if (this.f15479u ^ this.f15480v) {
                int iN1 = N0(i11, sVar, xVar, true);
                i13 = i12 + iN1;
                i14 = i11 + iN1;
                iN0 = O0(i13, sVar, xVar, false);
            } else {
                int iO0 = O0(i12, sVar, xVar, true);
                i13 = i12 + iO0;
                i14 = i11 + iO0;
                iN0 = N0(i14, sVar, xVar, false);
            }
            i12 = i13 + iN0;
            i11 = i14 + iN0;
        }
        if (xVar.f15687k && v() != 0 && !xVar.f15683g && y0()) {
            List<RecyclerView.A> list2 = sVar.f15654d;
            int size = list2.size();
            int iF = RecyclerView.m.F(u(0));
            int iC = 0;
            int iC2 = 0;
            for (int i27 = 0; i27 < size; i27++) {
                RecyclerView.A a10 = list2.get(i27);
                if (!a10.i()) {
                    boolean z16 = a10.b() < iF;
                    boolean z17 = this.f15479u;
                    View view = a10.f15585a;
                    if (z16 != z17) {
                        iC += this.f15476r.c(view);
                    } else {
                        iC2 += this.f15476r.c(view);
                    }
                }
            }
            this.f15475q.f15504k = list2;
            if (iC > 0) {
                c1(RecyclerView.m.F(Q0()), i12);
                c cVar12 = this.f15475q;
                cVar12.f15501h = iC;
                cVar12.f15496c = 0;
                cVar12.a(null);
                G0(sVar, this.f15475q, xVar, false);
            }
            if (iC2 > 0) {
                b1(RecyclerView.m.F(P0()), i11);
                c cVar13 = this.f15475q;
                cVar13.f15501h = iC2;
                cVar13.f15496c = 0;
                list = null;
                cVar13.a(null);
                G0(sVar, this.f15475q, xVar, false);
            } else {
                list = null;
            }
            this.f15475q.f15504k = list;
        }
        if (xVar.f15683g) {
            aVar.d();
        } else {
            p pVar = this.f15476r;
            pVar.f15886b = pVar.l();
        }
        this.f15477s = this.f15480v;
    }

    public final void a1(int i10, int i11, boolean z10, RecyclerView.x xVar) {
        int iK;
        this.f15475q.f15505l = this.f15476r.i() == 0 && this.f15476r.f() == 0;
        this.f15475q.f15499f = i10;
        int[] iArr = this.f15473D;
        iArr[0] = 0;
        iArr[1] = 0;
        z0(xVar, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z11 = i10 == 1;
        c cVar = this.f15475q;
        int i12 = z11 ? iMax2 : iMax;
        cVar.f15501h = i12;
        if (!z11) {
            iMax = iMax2;
        }
        cVar.f15502i = iMax;
        if (z11) {
            cVar.f15501h = this.f15476r.h() + i12;
            View viewP0 = P0();
            c cVar2 = this.f15475q;
            cVar2.f15498e = this.f15479u ? -1 : 1;
            int iF = RecyclerView.m.F(viewP0);
            c cVar3 = this.f15475q;
            cVar2.f15497d = iF + cVar3.f15498e;
            cVar3.f15495b = this.f15476r.b(viewP0);
            iK = this.f15476r.b(viewP0) - this.f15476r.g();
        } else {
            View viewQ0 = Q0();
            c cVar4 = this.f15475q;
            cVar4.f15501h = this.f15476r.k() + cVar4.f15501h;
            c cVar5 = this.f15475q;
            cVar5.f15498e = this.f15479u ? 1 : -1;
            int iF2 = RecyclerView.m.F(viewQ0);
            c cVar6 = this.f15475q;
            cVar5.f15497d = iF2 + cVar6.f15498e;
            cVar6.f15495b = this.f15476r.e(viewQ0);
            iK = (-this.f15476r.e(viewQ0)) + this.f15476r.k();
        }
        c cVar7 = this.f15475q;
        cVar7.f15496c = i11;
        if (z10) {
            cVar7.f15496c = i11 - iK;
        }
        cVar7.f15500g = iK;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void b0(RecyclerView.x xVar) {
        this.f15484z = null;
        this.f15482x = -1;
        this.f15483y = Integer.MIN_VALUE;
        this.f15470A.d();
    }

    public final void b1(int i10, int i11) {
        this.f15475q.f15496c = this.f15476r.g() - i11;
        c cVar = this.f15475q;
        cVar.f15498e = this.f15479u ? -1 : 1;
        cVar.f15497d = i10;
        cVar.f15499f = 1;
        cVar.f15495b = i11;
        cVar.f15500g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void c(String str) {
        if (this.f15484z == null) {
            super.c(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void c0(Parcelable parcelable) {
        if (parcelable instanceof d) {
            d dVar = (d) parcelable;
            this.f15484z = dVar;
            if (this.f15482x != -1) {
                dVar.f15506a = -1;
            }
            k0();
        }
    }

    public final void c1(int i10, int i11) {
        this.f15475q.f15496c = i11 - this.f15476r.k();
        c cVar = this.f15475q;
        cVar.f15497d = i10;
        cVar.f15498e = this.f15479u ? 1 : -1;
        cVar.f15499f = -1;
        cVar.f15495b = i11;
        cVar.f15500g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean d() {
        return this.f15474p == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final Parcelable d0() {
        if (this.f15484z != null) {
            return new d(this.f15484z);
        }
        d dVar = new d();
        if (v() > 0) {
            F0();
            boolean z10 = this.f15477s ^ this.f15479u;
            dVar.f15508c = z10;
            if (z10) {
                View viewP0 = P0();
                dVar.f15507b = this.f15476r.g() - this.f15476r.b(viewP0);
                dVar.f15506a = RecyclerView.m.F(viewP0);
            } else {
                View viewQ0 = Q0();
                dVar.f15506a = RecyclerView.m.F(viewQ0);
                dVar.f15507b = this.f15476r.e(viewQ0) - this.f15476r.k();
            }
        } else {
            dVar.f15506a = -1;
        }
        return dVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean e() {
        return this.f15474p == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void h(int i10, int i11, RecyclerView.x xVar, j.b bVar) {
        if (this.f15474p != 0) {
            i10 = i11;
        }
        if (v() == 0 || i10 == 0) {
            return;
        }
        F0();
        a1(i10 > 0 ? 1 : -1, Math.abs(i10), true, xVar);
        A0(xVar, this.f15475q, bVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void i(int i10, j.b bVar) {
        boolean z10;
        int i11;
        d dVar = this.f15484z;
        if (dVar == null || (i11 = dVar.f15506a) < 0) {
            W0();
            z10 = this.f15479u;
            i11 = this.f15482x;
            if (i11 == -1) {
                i11 = z10 ? i10 - 1 : 0;
            }
        } else {
            z10 = dVar.f15508c;
        }
        int i12 = z10 ? -1 : 1;
        for (int i13 = 0; i13 < this.f15472C && i11 >= 0 && i11 < i10; i13++) {
            bVar.a(i11, 0);
            i11 += i12;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int j(RecyclerView.x xVar) {
        return B0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int k(RecyclerView.x xVar) {
        return C0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int l(RecyclerView.x xVar) {
        return D0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int l0(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (this.f15474p == 1) {
            return 0;
        }
        return X0(i10, sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int m(RecyclerView.x xVar) {
        return B0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void m0(int i10) {
        this.f15482x = i10;
        this.f15483y = Integer.MIN_VALUE;
        d dVar = this.f15484z;
        if (dVar != null) {
            dVar.f15506a = -1;
        }
        k0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int n(RecyclerView.x xVar) {
        return C0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int n0(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (this.f15474p == 0) {
            return 0;
        }
        return X0(i10, sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int o(RecyclerView.x xVar) {
        return D0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final View q(int i10) {
        int iV = v();
        if (iV == 0) {
            return null;
        }
        int iF = i10 - RecyclerView.m.F(u(0));
        if (iF >= 0 && iF < iV) {
            View viewU = u(iF);
            if (RecyclerView.m.F(viewU) == i10) {
                return viewU;
            }
        }
        return super.q(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.n r() {
        return new RecyclerView.n(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean u0() {
        if (this.f15632m == 1073741824 || this.f15631l == 1073741824) {
            return false;
        }
        int iV = v();
        for (int i10 = 0; i10 < iV; i10++) {
            ViewGroup.LayoutParams layoutParams = u(i10).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void w0(RecyclerView recyclerView, int i10) {
        l lVar = new l(recyclerView.getContext());
        lVar.f15662a = i10;
        x0(lVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean y0() {
        return this.f15484z == null && this.f15477s == this.f15480v;
    }

    public void z0(@NonNull RecyclerView.x xVar, @NonNull int[] iArr) {
        int i10;
        int iL = xVar.f15677a != -1 ? this.f15476r.l() : 0;
        if (this.f15475q.f15499f == -1) {
            i10 = 0;
        } else {
            i10 = iL;
            iL = 0;
        }
        iArr[0] = iL;
        iArr[1] = i10;
    }
}
