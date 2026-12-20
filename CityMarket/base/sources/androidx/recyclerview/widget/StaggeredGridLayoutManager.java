package androidx.recyclerview.widget;

import E0.L;
import E0.V;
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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.m implements RecyclerView.w.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f15698A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final d f15699B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f15700C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f15701D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f15702E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public e f15703F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final Rect f15704G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final b f15705H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final boolean f15706I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int[] f15707J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final a f15708K;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f15709p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public f[] f15710q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final p f15711r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final p f15712s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f15713t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f15714u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final k f15715v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f15716w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f15717x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public BitSet f15718y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f15719z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            StaggeredGridLayoutManager.this.A0();
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15722b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f15723c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f15724d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f15725e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int[] f15726f;

        public b() {
            a();
        }

        public final void a() {
            this.f15721a = -1;
            this.f15722b = Integer.MIN_VALUE;
            this.f15723c = false;
            this.f15724d = false;
            this.f15725e = false;
            int[] iArr = this.f15726f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }
    }

    public static class c extends RecyclerView.n {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public f f15728e;

        public c(int i10, int i11) {
            super(i10, i11);
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public c(RecyclerView.n nVar) {
            super(nVar);
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f15729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f15730b;

        @SuppressLint({"BanParcelableUsage"})
        public static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0196a();

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f15731a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f15732b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int[] f15733c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final boolean f15734d;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            public class C0196a implements Parcelable.Creator<a> {
                @Override // android.os.Parcelable.Creator
                public final a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                public final a[] newArray(int i10) {
                    return new a[i10];
                }
            }

            public a() {
            }

            public a(Parcel parcel) {
                this.f15731a = parcel.readInt();
                this.f15732b = parcel.readInt();
                this.f15734d = parcel.readInt() == 1;
                int i10 = parcel.readInt();
                if (i10 > 0) {
                    int[] iArr = new int[i10];
                    this.f15733c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final String toString() {
                return "FullSpanItem{mPosition=" + this.f15731a + ", mGapDir=" + this.f15732b + ", mHasUnwantedGapAfter=" + this.f15734d + ", mGapPerSpan=" + Arrays.toString(this.f15733c) + '}';
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f15731a);
                parcel.writeInt(this.f15732b);
                parcel.writeInt(this.f15734d ? 1 : 0);
                int[] iArr = this.f15733c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f15733c);
                }
            }
        }

        public final void a() {
            int[] iArr = this.f15729a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f15730b = null;
        }

        public final void b(int i10) {
            int[] iArr = this.f15729a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i10, 10) + 1];
                this.f15729a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i10 >= iArr.length) {
                int length = iArr.length;
                while (length <= i10) {
                    length *= 2;
                }
                int[] iArr3 = new int[length];
                this.f15729a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f15729a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        public final void c(int i10, int i11) {
            int[] iArr = this.f15729a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            b(i12);
            int[] iArr2 = this.f15729a;
            System.arraycopy(iArr2, i10, iArr2, i12, (iArr2.length - i10) - i11);
            Arrays.fill(this.f15729a, i10, i12, -1);
            ArrayList arrayList = this.f15730b;
            if (arrayList == null) {
                return;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f15730b.get(size);
                int i13 = aVar.f15731a;
                if (i13 >= i10) {
                    aVar.f15731a = i13 + i11;
                }
            }
        }

        public final void d(int i10, int i11) {
            int[] iArr = this.f15729a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            b(i12);
            int[] iArr2 = this.f15729a;
            System.arraycopy(iArr2, i12, iArr2, i10, (iArr2.length - i10) - i11);
            int[] iArr3 = this.f15729a;
            Arrays.fill(iArr3, iArr3.length - i11, iArr3.length, -1);
            ArrayList arrayList = this.f15730b;
            if (arrayList == null) {
                return;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f15730b.get(size);
                int i13 = aVar.f15731a;
                if (i13 >= i10) {
                    if (i13 < i12) {
                        this.f15730b.remove(size);
                    } else {
                        aVar.f15731a = i13 - i11;
                    }
                }
            }
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15737c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int[] f15738d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f15739e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int[] f15740f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ArrayList f15741g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f15742h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f15743i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f15744j;

        public class a implements Parcelable.Creator<e> {
            @Override // android.os.Parcelable.Creator
            public final e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final e[] newArray(int i10) {
                return new e[i10];
            }
        }

        public e() {
        }

        public e(Parcel parcel) {
            this.f15735a = parcel.readInt();
            this.f15736b = parcel.readInt();
            int i10 = parcel.readInt();
            this.f15737c = i10;
            if (i10 > 0) {
                int[] iArr = new int[i10];
                this.f15738d = iArr;
                parcel.readIntArray(iArr);
            }
            int i11 = parcel.readInt();
            this.f15739e = i11;
            if (i11 > 0) {
                int[] iArr2 = new int[i11];
                this.f15740f = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f15742h = parcel.readInt() == 1;
            this.f15743i = parcel.readInt() == 1;
            this.f15744j = parcel.readInt() == 1;
            this.f15741g = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.f15737c = eVar.f15737c;
            this.f15735a = eVar.f15735a;
            this.f15736b = eVar.f15736b;
            this.f15738d = eVar.f15738d;
            this.f15739e = eVar.f15739e;
            this.f15740f = eVar.f15740f;
            this.f15742h = eVar.f15742h;
            this.f15743i = eVar.f15743i;
            this.f15744j = eVar.f15744j;
            this.f15741g = eVar.f15741g;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f15735a);
            parcel.writeInt(this.f15736b);
            parcel.writeInt(this.f15737c);
            if (this.f15737c > 0) {
                parcel.writeIntArray(this.f15738d);
            }
            parcel.writeInt(this.f15739e);
            if (this.f15739e > 0) {
                parcel.writeIntArray(this.f15740f);
            }
            parcel.writeInt(this.f15742h ? 1 : 0);
            parcel.writeInt(this.f15743i ? 1 : 0);
            parcel.writeInt(this.f15744j ? 1 : 0);
            parcel.writeList(this.f15741g);
        }
    }

    public class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList<View> f15745a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15746b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15747c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f15748d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f15749e;

        public f(int i10) {
            this.f15749e = i10;
        }

        public final void a() {
            ArrayList<View> arrayList = this.f15745a;
            View view = arrayList.get(arrayList.size() - 1);
            c cVar = (c) view.getLayoutParams();
            this.f15747c = StaggeredGridLayoutManager.this.f15711r.b(view);
            cVar.getClass();
        }

        public final void b() {
            this.f15745a.clear();
            this.f15746b = Integer.MIN_VALUE;
            this.f15747c = Integer.MIN_VALUE;
            this.f15748d = 0;
        }

        public final int c() {
            boolean z10 = StaggeredGridLayoutManager.this.f15716w;
            ArrayList<View> arrayList = this.f15745a;
            return z10 ? e(arrayList.size() - 1, -1) : e(0, arrayList.size());
        }

        public final int d() {
            boolean z10 = StaggeredGridLayoutManager.this.f15716w;
            ArrayList<View> arrayList = this.f15745a;
            return z10 ? e(0, arrayList.size()) : e(arrayList.size() - 1, -1);
        }

        public final int e(int i10, int i11) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            int iK = staggeredGridLayoutManager.f15711r.k();
            int iG = staggeredGridLayoutManager.f15711r.g();
            int i12 = i11 > i10 ? 1 : -1;
            while (i10 != i11) {
                View view = this.f15745a.get(i10);
                int iE = staggeredGridLayoutManager.f15711r.e(view);
                int iB = staggeredGridLayoutManager.f15711r.b(view);
                boolean z10 = iE <= iG;
                boolean z11 = iB >= iK;
                if (z10 && z11 && (iE < iK || iB > iG)) {
                    return RecyclerView.m.F(view);
                }
                i10 += i12;
            }
            return -1;
        }

        public final int f(int i10) {
            int i11 = this.f15747c;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f15745a.size() == 0) {
                return i10;
            }
            a();
            return this.f15747c;
        }

        public final View g(int i10, int i11) {
            ArrayList<View> arrayList = this.f15745a;
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            View view = null;
            if (i11 != -1) {
                int size = arrayList.size() - 1;
                while (size >= 0) {
                    View view2 = arrayList.get(size);
                    if ((staggeredGridLayoutManager.f15716w && RecyclerView.m.F(view2) >= i10) || ((!staggeredGridLayoutManager.f15716w && RecyclerView.m.F(view2) <= i10) || !view2.hasFocusable())) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = arrayList.size();
                int i12 = 0;
                while (i12 < size2) {
                    View view3 = arrayList.get(i12);
                    if ((staggeredGridLayoutManager.f15716w && RecyclerView.m.F(view3) <= i10) || ((!staggeredGridLayoutManager.f15716w && RecyclerView.m.F(view3) >= i10) || !view3.hasFocusable())) {
                        break;
                    }
                    i12++;
                    view = view3;
                }
            }
            return view;
        }

        public final int h(int i10) {
            int i11 = this.f15746b;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f15745a.size() == 0) {
                return i10;
            }
            View view = this.f15745a.get(0);
            c cVar = (c) view.getLayoutParams();
            this.f15746b = StaggeredGridLayoutManager.this.f15711r.e(view);
            cVar.getClass();
            return this.f15746b;
        }
    }

    public StaggeredGridLayoutManager(int i10, int i11) {
        this.f15709p = -1;
        this.f15716w = false;
        this.f15717x = false;
        this.f15719z = -1;
        this.f15698A = Integer.MIN_VALUE;
        this.f15699B = new d();
        this.f15700C = 2;
        this.f15704G = new Rect();
        this.f15705H = new b();
        this.f15706I = true;
        this.f15708K = new a();
        this.f15713t = i11;
        a1(i10);
        this.f15715v = new k();
        this.f15711r = p.a(this, this.f15713t);
        this.f15712s = p.a(this, 1 - this.f15713t);
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f15709p = -1;
        this.f15716w = false;
        this.f15717x = false;
        this.f15719z = -1;
        this.f15698A = Integer.MIN_VALUE;
        this.f15699B = new d();
        this.f15700C = 2;
        this.f15704G = new Rect();
        this.f15705H = new b();
        this.f15706I = true;
        this.f15708K = new a();
        RecyclerView.m.c cVarG = RecyclerView.m.G(context, attributeSet, i10, i11);
        int i12 = cVarG.f15637a;
        if (i12 != 0 && i12 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        c(null);
        if (i12 != this.f15713t) {
            this.f15713t = i12;
            p pVar = this.f15711r;
            this.f15711r = this.f15712s;
            this.f15712s = pVar;
            k0();
        }
        a1(cVarG.f15638b);
        boolean z10 = cVarG.f15639c;
        c(null);
        e eVar = this.f15703F;
        if (eVar != null && eVar.f15742h != z10) {
            eVar.f15742h = z10;
        }
        this.f15716w = z10;
        k0();
        this.f15715v = new k();
        this.f15711r = p.a(this, this.f15713t);
        this.f15712s = p.a(this, 1 - this.f15713t);
    }

    public static int d1(int i10, int i11, int i12) {
        if (i11 == 0 && i12 == 0) {
            return i10;
        }
        int mode = View.MeasureSpec.getMode(i10);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - i11) - i12), mode) : i10;
    }

    public final boolean A0() {
        int iJ0;
        if (v() != 0 && this.f15700C != 0 && this.f15626g) {
            if (this.f15717x) {
                iJ0 = K0();
                J0();
            } else {
                iJ0 = J0();
                K0();
            }
            d dVar = this.f15699B;
            if (iJ0 == 0 && O0() != null) {
                dVar.a();
                this.f15625f = true;
                k0();
                return true;
            }
        }
        return false;
    }

    public final int B0(RecyclerView.x xVar) {
        if (v() == 0) {
            return 0;
        }
        p pVar = this.f15711r;
        boolean z10 = !this.f15706I;
        return u.a(xVar, pVar, G0(z10), F0(z10), this, this.f15706I);
    }

    public final int C0(RecyclerView.x xVar) {
        if (v() == 0) {
            return 0;
        }
        p pVar = this.f15711r;
        boolean z10 = !this.f15706I;
        return u.b(xVar, pVar, G0(z10), F0(z10), this, this.f15706I, this.f15717x);
    }

    public final int D0(RecyclerView.x xVar) {
        if (v() == 0) {
            return 0;
        }
        p pVar = this.f15711r;
        boolean z10 = !this.f15706I;
        return u.c(xVar, pVar, G0(z10), F0(z10), this, this.f15706I);
    }

    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    public final int E0(RecyclerView.s sVar, k kVar, RecyclerView.x xVar) {
        f fVar;
        ?? r10;
        int i10;
        int iH;
        int iC;
        int iK;
        int iC2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15 = 0;
        int i16 = 1;
        this.f15718y.set(0, this.f15709p, true);
        k kVar2 = this.f15715v;
        int i17 = kVar2.f15875i ? kVar.f15871e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : kVar.f15871e == 1 ? kVar.f15873g + kVar.f15868b : kVar.f15872f - kVar.f15868b;
        int i18 = kVar.f15871e;
        for (int i19 = 0; i19 < this.f15709p; i19++) {
            if (!this.f15710q[i19].f15745a.isEmpty()) {
                c1(this.f15710q[i19], i18, i17);
            }
        }
        int iG = this.f15717x ? this.f15711r.g() : this.f15711r.k();
        boolean z10 = false;
        while (true) {
            int i20 = kVar.f15869c;
            if (((i20 < 0 || i20 >= xVar.b()) ? i15 : i16) == 0 || (!kVar2.f15875i && this.f15718y.isEmpty())) {
                break;
            }
            View view = sVar.i(kVar.f15869c, Long.MAX_VALUE).f15585a;
            kVar.f15869c += kVar.f15870d;
            c cVar = (c) view.getLayoutParams();
            int iB = cVar.f15641a.b();
            d dVar = this.f15699B;
            int[] iArr = dVar.f15729a;
            int i21 = (iArr == null || iB >= iArr.length) ? -1 : iArr[iB];
            if (i21 == -1) {
                if (S0(kVar.f15871e)) {
                    i14 = this.f15709p - i16;
                    i13 = -1;
                    i12 = -1;
                } else {
                    i12 = i16;
                    i13 = this.f15709p;
                    i14 = i15;
                }
                f fVar2 = null;
                if (kVar.f15871e == i16) {
                    int iK2 = this.f15711r.k();
                    int i22 = Integer.MAX_VALUE;
                    while (i14 != i13) {
                        f fVar3 = this.f15710q[i14];
                        int iF = fVar3.f(iK2);
                        if (iF < i22) {
                            i22 = iF;
                            fVar2 = fVar3;
                        }
                        i14 += i12;
                    }
                } else {
                    int iG2 = this.f15711r.g();
                    int i23 = Integer.MIN_VALUE;
                    while (i14 != i13) {
                        f fVar4 = this.f15710q[i14];
                        int iH2 = fVar4.h(iG2);
                        if (iH2 > i23) {
                            fVar2 = fVar4;
                            i23 = iH2;
                        }
                        i14 += i12;
                    }
                }
                fVar = fVar2;
                dVar.b(iB);
                dVar.f15729a[iB] = fVar.f15749e;
            } else {
                fVar = this.f15710q[i21];
            }
            cVar.f15728e = fVar;
            if (kVar.f15871e == 1) {
                r10 = 0;
                b(view, -1, false);
            } else {
                r10 = 0;
                b(view, 0, false);
            }
            if (this.f15713t == 1) {
                i10 = 1;
                Q0(view, RecyclerView.m.w(this.f15714u, this.f15631l, r10, ((ViewGroup.MarginLayoutParams) cVar).width, r10), RecyclerView.m.w(this.f15634o, this.f15632m, B() + E(), ((ViewGroup.MarginLayoutParams) cVar).height, true));
            } else {
                i10 = 1;
                Q0(view, RecyclerView.m.w(this.f15633n, this.f15631l, D() + C(), ((ViewGroup.MarginLayoutParams) cVar).width, true), RecyclerView.m.w(this.f15714u, this.f15632m, 0, ((ViewGroup.MarginLayoutParams) cVar).height, false));
            }
            if (kVar.f15871e == i10) {
                iC = fVar.f(iG);
                iH = this.f15711r.c(view) + iC;
            } else {
                iH = fVar.h(iG);
                iC = iH - this.f15711r.c(view);
            }
            if (kVar.f15871e == 1) {
                f fVar5 = cVar.f15728e;
                fVar5.getClass();
                c cVar2 = (c) view.getLayoutParams();
                cVar2.f15728e = fVar5;
                ArrayList<View> arrayList = fVar5.f15745a;
                arrayList.add(view);
                fVar5.f15747c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    fVar5.f15746b = Integer.MIN_VALUE;
                }
                if (cVar2.f15641a.i() || cVar2.f15641a.l()) {
                    fVar5.f15748d = StaggeredGridLayoutManager.this.f15711r.c(view) + fVar5.f15748d;
                }
            } else {
                f fVar6 = cVar.f15728e;
                fVar6.getClass();
                c cVar3 = (c) view.getLayoutParams();
                cVar3.f15728e = fVar6;
                ArrayList<View> arrayList2 = fVar6.f15745a;
                arrayList2.add(0, view);
                fVar6.f15746b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    fVar6.f15747c = Integer.MIN_VALUE;
                }
                if (cVar3.f15641a.i() || cVar3.f15641a.l()) {
                    fVar6.f15748d = StaggeredGridLayoutManager.this.f15711r.c(view) + fVar6.f15748d;
                }
            }
            if (P0() && this.f15713t == 1) {
                iC2 = this.f15712s.g() - (((this.f15709p - 1) - fVar.f15749e) * this.f15714u);
                iK = iC2 - this.f15712s.c(view);
            } else {
                iK = this.f15712s.k() + (fVar.f15749e * this.f15714u);
                iC2 = this.f15712s.c(view) + iK;
            }
            if (this.f15713t == 1) {
                RecyclerView.m.L(view, iK, iC, iC2, iH);
            } else {
                RecyclerView.m.L(view, iC, iK, iH, iC2);
            }
            c1(fVar, kVar2.f15871e, i17);
            U0(sVar, kVar2);
            if (kVar2.f15874h && view.hasFocusable()) {
                i11 = 0;
                this.f15718y.set(fVar.f15749e, false);
            } else {
                i11 = 0;
            }
            i15 = i11;
            i16 = 1;
            z10 = true;
        }
        int i24 = i15;
        if (!z10) {
            U0(sVar, kVar2);
        }
        int iK3 = kVar2.f15871e == -1 ? this.f15711r.k() - M0(this.f15711r.k()) : L0(this.f15711r.g()) - this.f15711r.g();
        return iK3 > 0 ? Math.min(kVar.f15868b, iK3) : i24;
    }

    public final View F0(boolean z10) {
        int iK = this.f15711r.k();
        int iG = this.f15711r.g();
        View view = null;
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            int iE = this.f15711r.e(viewU);
            int iB = this.f15711r.b(viewU);
            if (iB > iK && iE < iG) {
                if (iB <= iG || !z10) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final View G0(boolean z10) {
        int iK = this.f15711r.k();
        int iG = this.f15711r.g();
        int iV = v();
        View view = null;
        for (int i10 = 0; i10 < iV; i10++) {
            View viewU = u(i10);
            int iE = this.f15711r.e(viewU);
            if (this.f15711r.b(viewU) > iK && iE < iG) {
                if (iE >= iK || !z10) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final void H0(RecyclerView.s sVar, RecyclerView.x xVar, boolean z10) {
        int iG;
        int iL0 = L0(Integer.MIN_VALUE);
        if (iL0 != Integer.MIN_VALUE && (iG = this.f15711r.g() - iL0) > 0) {
            int i10 = iG - (-Y0(-iG, sVar, xVar));
            if (!z10 || i10 <= 0) {
                return;
            }
            this.f15711r.p(i10);
        }
    }

    public final void I0(RecyclerView.s sVar, RecyclerView.x xVar, boolean z10) {
        int iK;
        int iM0 = M0(Integer.MAX_VALUE);
        if (iM0 != Integer.MAX_VALUE && (iK = iM0 - this.f15711r.k()) > 0) {
            int iY0 = iK - Y0(iK, sVar, xVar);
            if (!z10 || iY0 <= 0) {
                return;
            }
            this.f15711r.p(-iY0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean J() {
        return this.f15700C != 0;
    }

    public final int J0() {
        if (v() == 0) {
            return 0;
        }
        return RecyclerView.m.F(u(0));
    }

    public final int K0() {
        int iV = v();
        if (iV == 0) {
            return 0;
        }
        return RecyclerView.m.F(u(iV - 1));
    }

    public final int L0(int i10) {
        int iF = this.f15710q[0].f(i10);
        for (int i11 = 1; i11 < this.f15709p; i11++) {
            int iF2 = this.f15710q[i11].f(i10);
            if (iF2 > iF) {
                iF = iF2;
            }
        }
        return iF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void M(int i10) {
        super.M(i10);
        for (int i11 = 0; i11 < this.f15709p; i11++) {
            f fVar = this.f15710q[i11];
            int i12 = fVar.f15746b;
            if (i12 != Integer.MIN_VALUE) {
                fVar.f15746b = i12 + i10;
            }
            int i13 = fVar.f15747c;
            if (i13 != Integer.MIN_VALUE) {
                fVar.f15747c = i13 + i10;
            }
        }
    }

    public final int M0(int i10) {
        int iH = this.f15710q[0].h(i10);
        for (int i11 = 1; i11 < this.f15709p; i11++) {
            int iH2 = this.f15710q[i11].h(i10);
            if (iH2 < iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void N(int i10) {
        super.N(i10);
        for (int i11 = 0; i11 < this.f15709p; i11++) {
            f fVar = this.f15710q[i11];
            int i12 = fVar.f15746b;
            if (i12 != Integer.MIN_VALUE) {
                fVar.f15746b = i12 + i10;
            }
            int i13 = fVar.f15747c;
            if (i13 != Integer.MIN_VALUE) {
                fVar.f15747c = i13 + i10;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0030  */
    /* JADX WARN: Code duplicated, block: B:22:0x0032  */
    /* JADX WARN: Code duplicated, block: B:25:0x0036  */
    /* JADX WARN: Code duplicated, block: B:27:0x003e  */
    /* JADX WARN: Code duplicated, block: B:30:0x004c A[LOOP:0: B:26:0x003c->B:30:0x004c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c A[LOOP:1: B:34:0x005d->B:38:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x008d  */
    /* JADX WARN: Code duplicated, block: B:47:0x009e  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:53:0x00af  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00be  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:64:0x004a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x006f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0070 A[EDGE_INSN: B:66:0x0070->B:40:0x0070 BREAK  A[LOOP:1: B:34:0x005d->B:38:0x006c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public final void N0(int i10, int i11, int i12) {
        int i13;
        int i14;
        d dVar;
        int[] iArr;
        int iK0;
        ArrayList arrayList;
        d.a aVar;
        int size;
        int i15;
        int i16;
        int size2;
        d.a aVar2;
        int iK1 = this.f15717x ? K0() : J0();
        if (i12 == 8) {
            if (i10 < i11) {
                i13 = i11 + 1;
            } else {
                i13 = i10 + 1;
                i14 = i11;
            }
            dVar = this.f15699B;
            iArr = dVar.f15729a;
            if (iArr != null && i14 < iArr.length) {
                arrayList = dVar.f15730b;
                if (arrayList == null) {
                    i16 = -1;
                } else {
                    aVar = null;
                    if (arrayList != null) {
                        for (size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            aVar2 = (d.a) dVar.f15730b.get(size2);
                            if (aVar2.f15731a == i14) {
                                aVar = aVar2;
                                break;
                            }
                        }
                    }
                    if (aVar != null) {
                        dVar.f15730b.remove(aVar);
                    }
                    size = dVar.f15730b.size();
                    i15 = 0;
                    while (true) {
                        if (i15 < size) {
                            i15 = -1;
                            break;
                        } else if (((d.a) dVar.f15730b.get(i15)).f15731a >= i14) {
                            break;
                        } else {
                            i15++;
                        }
                    }
                    if (i15 != -1) {
                        d.a aVar3 = (d.a) dVar.f15730b.get(i15);
                        dVar.f15730b.remove(i15);
                        i16 = aVar3.f15731a;
                    } else {
                        i16 = -1;
                    }
                }
                if (i16 == -1) {
                    int[] iArr2 = dVar.f15729a;
                    Arrays.fill(iArr2, i14, iArr2.length, -1);
                    int length = dVar.f15729a.length;
                } else {
                    Arrays.fill(dVar.f15729a, i14, Math.min(i16 + 1, dVar.f15729a.length), -1);
                }
            }
            if (i12 != 1) {
                dVar.c(i10, i11);
            } else if (i12 != 2) {
                dVar.d(i10, i11);
            } else if (i12 == 8) {
                dVar.d(i10, 1);
                dVar.c(i11, 1);
            }
            if (i13 <= iK1) {
                return;
            }
            if (this.f15717x) {
                iK0 = J0();
            } else {
                iK0 = K0();
            }
            if (i14 <= iK0) {
                k0();
            }
        }
        i13 = i10 + i11;
        i14 = i10;
        dVar = this.f15699B;
        iArr = dVar.f15729a;
        if (iArr != null) {
            arrayList = dVar.f15730b;
            if (arrayList == null) {
                i16 = -1;
            } else {
                aVar = null;
                if (arrayList != null) {
                    while (size2 >= 0) {
                        aVar2 = (d.a) dVar.f15730b.get(size2);
                        if (aVar2.f15731a == i14) {
                            aVar = aVar2;
                            break;
                        }
                    }
                }
                if (aVar != null) {
                    dVar.f15730b.remove(aVar);
                }
                size = dVar.f15730b.size();
                i15 = 0;
                while (true) {
                    if (i15 < size) {
                        i15 = -1;
                        break;
                    } else {
                        if (((d.a) dVar.f15730b.get(i15)).f15731a >= i14) {
                            break;
                            break;
                        }
                        i15++;
                    }
                }
                if (i15 != -1) {
                    d.a aVar4 = (d.a) dVar.f15730b.get(i15);
                    dVar.f15730b.remove(i15);
                    i16 = aVar4.f15731a;
                } else {
                    i16 = -1;
                }
            }
            if (i16 == -1) {
                int[] iArr3 = dVar.f15729a;
                Arrays.fill(iArr3, i14, iArr3.length, -1);
                int length2 = dVar.f15729a.length;
            } else {
                Arrays.fill(dVar.f15729a, i14, Math.min(i16 + 1, dVar.f15729a.length), -1);
            }
        }
        if (i12 != 1) {
            dVar.c(i10, i11);
        } else if (i12 != 2) {
            dVar.d(i10, i11);
        } else if (i12 == 8) {
            dVar.d(i10, 1);
            dVar.c(i11, 1);
        }
        if (i13 <= iK1) {
            return;
        }
        if (this.f15717x) {
            iK0 = J0();
        } else {
            iK0 = K0();
        }
        if (i14 <= iK0) {
            k0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void O() {
        this.f15699B.a();
        for (int i10 = 0; i10 < this.f15709p; i10++) {
            this.f15710q[i10].b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x002c A[SYNTHETIC] */
    public final View O0() {
        boolean z10;
        boolean z11;
        int iV = v();
        int i10 = iV - 1;
        BitSet bitSet = new BitSet(this.f15709p);
        bitSet.set(0, this.f15709p, true);
        byte b10 = (this.f15713t == 1 && P0()) ? (byte) 1 : (byte) -1;
        if (this.f15717x) {
            iV = -1;
        } else {
            i10 = 0;
        }
        int i11 = i10 < iV ? 1 : -1;
        while (i10 != iV) {
            View viewU = u(i10);
            c cVar = (c) viewU.getLayoutParams();
            if (bitSet.get(cVar.f15728e.f15749e)) {
                f fVar = cVar.f15728e;
                if (this.f15717x) {
                    int i12 = fVar.f15747c;
                    if (i12 == Integer.MIN_VALUE) {
                        fVar.a();
                        i12 = fVar.f15747c;
                    }
                    if (i12 < this.f15711r.g()) {
                        ArrayList<View> arrayList = fVar.f15745a;
                        ((c) arrayList.get(arrayList.size() - 1).getLayoutParams()).getClass();
                        return viewU;
                    }
                    bitSet.clear(cVar.f15728e.f15749e);
                } else {
                    int i13 = fVar.f15746b;
                    if (i13 == Integer.MIN_VALUE) {
                        View view = fVar.f15745a.get(0);
                        c cVar2 = (c) view.getLayoutParams();
                        fVar.f15746b = StaggeredGridLayoutManager.this.f15711r.e(view);
                        cVar2.getClass();
                        i13 = fVar.f15746b;
                    }
                    if (i13 > this.f15711r.k()) {
                        ((c) fVar.f15745a.get(0).getLayoutParams()).getClass();
                        return viewU;
                    }
                    bitSet.clear(cVar.f15728e.f15749e);
                }
            }
            i10 += i11;
            if (i10 != iV) {
                View viewU2 = u(i10);
                if (this.f15717x) {
                    int iB = this.f15711r.b(viewU);
                    int iB2 = this.f15711r.b(viewU2);
                    if (iB < iB2) {
                        return viewU;
                    }
                    if (iB == iB2) {
                        if (cVar.f15728e.f15749e - ((c) viewU2.getLayoutParams()).f15728e.f15749e < 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (b10 < 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z10 != z11) {
                            return viewU;
                        }
                    } else {
                        continue;
                    }
                } else {
                    int iE = this.f15711r.e(viewU);
                    int iE2 = this.f15711r.e(viewU2);
                    if (iE > iE2) {
                        return viewU;
                    }
                    if (iE == iE2) {
                        if (cVar.f15728e.f15749e - ((c) viewU2.getLayoutParams()).f15728e.f15749e < 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (b10 < 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z10 != z11) {
                            return viewU;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    public final boolean P0() {
        return A() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void Q(RecyclerView recyclerView) {
        a aVar = this.f15708K;
        RecyclerView recyclerView2 = this.f15621b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(aVar);
        }
        for (int i10 = 0; i10 < this.f15709p; i10++) {
            this.f15710q[i10].b();
        }
        recyclerView.requestLayout();
    }

    public final void Q0(View view, int i10, int i11) {
        RecyclerView recyclerView = this.f15621b;
        Rect rect = this.f15704G;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.J(view));
        }
        c cVar = (c) view.getLayoutParams();
        int iD1 = d1(i10, ((ViewGroup.MarginLayoutParams) cVar).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int iD2 = d1(i11, ((ViewGroup.MarginLayoutParams) cVar).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect.bottom);
        if (t0(view, iD1, iD2, cVar)) {
            view.measure(iD1, iD2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0059  */
    /* JADX WARN: Code duplicated, block: B:46:0x0061  */
    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final View R(View view, int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        View viewA;
        int i11;
        if (v() == 0) {
            return null;
        }
        RecyclerView recyclerView = this.f15621b;
        if (recyclerView == null || (viewA = recyclerView.A(view)) == null || this.f15620a.f15763c.contains(viewA)) {
            viewA = null;
        }
        if (viewA == null) {
            return null;
        }
        X0();
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 17) {
                    if (i10 != 33) {
                        if (i10 == 66 ? this.f15713t == 0 : !(i10 != 130 || this.f15713t != 1)) {
                            i11 = 1;
                        }
                    } else if (this.f15713t == 1) {
                        i11 = -1;
                    }
                    i11 = Integer.MIN_VALUE;
                } else if (this.f15713t == 0) {
                    i11 = -1;
                } else {
                    i11 = Integer.MIN_VALUE;
                }
            } else if (this.f15713t != 1 && P0()) {
                i11 = -1;
            } else {
                i11 = 1;
            }
        } else if (this.f15713t != 1 && P0()) {
            i11 = 1;
        } else {
            i11 = -1;
        }
        if (i11 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) viewA.getLayoutParams();
        cVar.getClass();
        f fVar = cVar.f15728e;
        int iK0 = i11 == 1 ? K0() : J0();
        b1(iK0, xVar);
        Z0(i11);
        k kVar = this.f15715v;
        kVar.f15869c = kVar.f15870d + iK0;
        kVar.f15868b = (int) (this.f15711r.l() * 0.33333334f);
        kVar.f15874h = true;
        kVar.f15867a = false;
        E0(sVar, kVar, xVar);
        this.f15701D = this.f15717x;
        View viewG = fVar.g(iK0, i11);
        if (viewG != null && viewG != viewA) {
            return viewG;
        }
        if (S0(i11)) {
            for (int i12 = this.f15709p - 1; i12 >= 0; i12--) {
                View viewG2 = this.f15710q[i12].g(iK0, i11);
                if (viewG2 != null && viewG2 != viewA) {
                    return viewG2;
                }
            }
        } else {
            for (int i13 = 0; i13 < this.f15709p; i13++) {
                View viewG3 = this.f15710q[i13].g(iK0, i11);
                if (viewG3 != null && viewG3 != viewA) {
                    return viewG3;
                }
            }
        }
        boolean z10 = (this.f15716w ^ true) == (i11 == -1);
        View viewQ = q(z10 ? fVar.c() : fVar.d());
        if (viewQ != null && viewQ != viewA) {
            return viewQ;
        }
        if (S0(i11)) {
            for (int i14 = this.f15709p - 1; i14 >= 0; i14--) {
                if (i14 != fVar.f15749e) {
                    View viewQ2 = q(z10 ? this.f15710q[i14].c() : this.f15710q[i14].d());
                    if (viewQ2 != null && viewQ2 != viewA) {
                        return viewQ2;
                    }
                }
            }
        } else {
            for (int i15 = 0; i15 < this.f15709p; i15++) {
                View viewQ3 = q(z10 ? this.f15710q[i15].c() : this.f15710q[i15].d());
                if (viewQ3 != null && viewQ3 != viewA) {
                    return viewQ3;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:116:0x01da  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:246:0x0405  */
    /* JADX WARN: Code duplicated, block: B:257:0x01ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x01ea A[SYNTHETIC] */
    public final void R0(RecyclerView.s sVar, RecyclerView.x xVar, boolean z10) {
        boolean z11;
        e eVar;
        int iV;
        int i10;
        int iF;
        int iF2;
        int iV2;
        int i11;
        e eVar2 = this.f15703F;
        b bVar = this.f15705H;
        if (!(eVar2 == null && this.f15719z == -1) && xVar.b() == 0) {
            f0(sVar);
            bVar.a();
            return;
        }
        boolean z12 = (bVar.f15725e && this.f15719z == -1 && this.f15703F == null) ? false : true;
        d dVar = this.f15699B;
        StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
        if (z12) {
            bVar.a();
            e eVar3 = this.f15703F;
            if (eVar3 != null) {
                int i12 = eVar3.f15737c;
                if (i12 > 0) {
                    if (i12 == this.f15709p) {
                        for (int i13 = 0; i13 < this.f15709p; i13++) {
                            this.f15710q[i13].b();
                            e eVar4 = this.f15703F;
                            int iG = eVar4.f15738d[i13];
                            if (iG != Integer.MIN_VALUE) {
                                iG += eVar4.f15743i ? this.f15711r.g() : this.f15711r.k();
                            }
                            f fVar = this.f15710q[i13];
                            fVar.f15746b = iG;
                            fVar.f15747c = iG;
                        }
                    } else {
                        eVar3.f15738d = null;
                        eVar3.f15737c = 0;
                        eVar3.f15739e = 0;
                        eVar3.f15740f = null;
                        eVar3.f15741g = null;
                        eVar3.f15735a = eVar3.f15736b;
                    }
                }
                e eVar5 = this.f15703F;
                this.f15702E = eVar5.f15744j;
                boolean z13 = eVar5.f15742h;
                c(null);
                e eVar6 = this.f15703F;
                if (eVar6 != null && eVar6.f15742h != z13) {
                    eVar6.f15742h = z13;
                }
                this.f15716w = z13;
                k0();
                X0();
                e eVar7 = this.f15703F;
                int i14 = eVar7.f15735a;
                if (i14 != -1) {
                    this.f15719z = i14;
                    bVar.f15723c = eVar7.f15743i;
                } else {
                    bVar.f15723c = this.f15717x;
                }
                if (eVar7.f15739e > 1) {
                    dVar.f15729a = eVar7.f15740f;
                    dVar.f15730b = eVar7.f15741g;
                }
            } else {
                X0();
                bVar.f15723c = this.f15717x;
            }
            if (xVar.f15683g || (i11 = this.f15719z) == -1) {
                if (this.f15701D) {
                    int iB = xVar.b();
                    iV2 = v() - 1;
                    while (true) {
                        if (iV2 < 0) {
                            iF2 = 0;
                            break;
                        }
                        iF2 = RecyclerView.m.F(u(iV2));
                        if (iF2 < 0 && iF2 < iB) {
                            break;
                        } else {
                            iV2--;
                        }
                    }
                } else {
                    int iB2 = xVar.b();
                    iV = v();
                    i10 = 0;
                    while (true) {
                        if (i10 >= iV) {
                            iF2 = 0;
                            break;
                        }
                        iF = RecyclerView.m.F(u(i10));
                        if (iF < 0 && iF < iB2) {
                            iF2 = iF;
                            break;
                        }
                        i10++;
                    }
                }
                bVar.f15721a = iF2;
                bVar.f15722b = Integer.MIN_VALUE;
            } else if (i11 < 0 || i11 >= xVar.b()) {
                this.f15719z = -1;
                this.f15698A = Integer.MIN_VALUE;
                if (this.f15701D) {
                    int iB3 = xVar.b();
                    iV2 = v() - 1;
                    while (true) {
                        if (iV2 < 0) {
                            iF2 = 0;
                            break;
                        } else {
                            iF2 = RecyclerView.m.F(u(iV2));
                            if (iF2 < 0) {
                            }
                            iV2--;
                        }
                    }
                } else {
                    int iB4 = xVar.b();
                    iV = v();
                    i10 = 0;
                    while (true) {
                        if (i10 >= iV) {
                            iF2 = 0;
                            break;
                        } else {
                            iF = RecyclerView.m.F(u(i10));
                            if (iF < 0) {
                            }
                            i10++;
                        }
                    }
                }
                bVar.f15721a = iF2;
                bVar.f15722b = Integer.MIN_VALUE;
            } else {
                e eVar8 = this.f15703F;
                if (eVar8 == null || eVar8.f15735a == -1 || eVar8.f15737c < 1) {
                    View viewQ = q(this.f15719z);
                    if (viewQ != null) {
                        bVar.f15721a = this.f15717x ? K0() : J0();
                        if (this.f15698A != Integer.MIN_VALUE) {
                            if (bVar.f15723c) {
                                bVar.f15722b = (this.f15711r.g() - this.f15698A) - this.f15711r.b(viewQ);
                            } else {
                                bVar.f15722b = (this.f15711r.k() + this.f15698A) - this.f15711r.e(viewQ);
                            }
                        } else if (this.f15711r.c(viewQ) > this.f15711r.l()) {
                            bVar.f15722b = bVar.f15723c ? this.f15711r.g() : this.f15711r.k();
                        } else {
                            int iE = this.f15711r.e(viewQ) - this.f15711r.k();
                            if (iE < 0) {
                                bVar.f15722b = -iE;
                            } else {
                                int iG2 = this.f15711r.g() - this.f15711r.b(viewQ);
                                if (iG2 < 0) {
                                    bVar.f15722b = iG2;
                                } else {
                                    bVar.f15722b = Integer.MIN_VALUE;
                                }
                            }
                        }
                    } else {
                        int i15 = this.f15719z;
                        bVar.f15721a = i15;
                        int i16 = this.f15698A;
                        if (i16 == Integer.MIN_VALUE) {
                            boolean z14 = z0(i15) == 1;
                            bVar.f15723c = z14;
                            bVar.f15722b = z14 ? staggeredGridLayoutManager.f15711r.g() : staggeredGridLayoutManager.f15711r.k();
                        } else if (bVar.f15723c) {
                            bVar.f15722b = staggeredGridLayoutManager.f15711r.g() - i16;
                        } else {
                            bVar.f15722b = staggeredGridLayoutManager.f15711r.k() + i16;
                        }
                        bVar.f15724d = true;
                    }
                } else {
                    bVar.f15722b = Integer.MIN_VALUE;
                    bVar.f15721a = this.f15719z;
                }
            }
            bVar.f15725e = true;
        }
        if (this.f15703F == null && this.f15719z == -1 && (bVar.f15723c != this.f15701D || P0() != this.f15702E)) {
            dVar.a();
            bVar.f15724d = true;
        }
        if (v() > 0 && ((eVar = this.f15703F) == null || eVar.f15737c < 1)) {
            if (bVar.f15724d) {
                for (int i17 = 0; i17 < this.f15709p; i17++) {
                    this.f15710q[i17].b();
                    int i18 = bVar.f15722b;
                    if (i18 != Integer.MIN_VALUE) {
                        f fVar2 = this.f15710q[i17];
                        fVar2.f15746b = i18;
                        fVar2.f15747c = i18;
                    }
                }
            } else if (z12 || bVar.f15726f == null) {
                for (int i19 = 0; i19 < this.f15709p; i19++) {
                    f fVar3 = this.f15710q[i19];
                    boolean z15 = this.f15717x;
                    int i20 = bVar.f15722b;
                    int iF3 = z15 ? fVar3.f(Integer.MIN_VALUE) : fVar3.h(Integer.MIN_VALUE);
                    fVar3.b();
                    if (iF3 != Integer.MIN_VALUE) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                        if ((!z15 || iF3 >= staggeredGridLayoutManager2.f15711r.g()) && (z15 || iF3 <= staggeredGridLayoutManager2.f15711r.k())) {
                            if (i20 != Integer.MIN_VALUE) {
                                iF3 += i20;
                            }
                            fVar3.f15747c = iF3;
                            fVar3.f15746b = iF3;
                        }
                    }
                }
                f[] fVarArr = this.f15710q;
                int length = fVarArr.length;
                int[] iArr = bVar.f15726f;
                if (iArr == null || iArr.length < length) {
                    bVar.f15726f = new int[staggeredGridLayoutManager.f15710q.length];
                }
                for (int i21 = 0; i21 < length; i21++) {
                    bVar.f15726f[i21] = fVarArr[i21].h(Integer.MIN_VALUE);
                }
            } else {
                for (int i22 = 0; i22 < this.f15709p; i22++) {
                    f fVar4 = this.f15710q[i22];
                    fVar4.b();
                    int i23 = bVar.f15726f[i22];
                    fVar4.f15746b = i23;
                    fVar4.f15747c = i23;
                }
            }
        }
        p(sVar);
        k kVar = this.f15715v;
        kVar.f15867a = false;
        int iL = this.f15712s.l();
        this.f15714u = iL / this.f15709p;
        View.MeasureSpec.makeMeasureSpec(iL, this.f15712s.i());
        b1(bVar.f15721a, xVar);
        if (bVar.f15723c) {
            Z0(-1);
            E0(sVar, kVar, xVar);
            Z0(1);
            kVar.f15869c = bVar.f15721a + kVar.f15870d;
            E0(sVar, kVar, xVar);
        } else {
            Z0(1);
            E0(sVar, kVar, xVar);
            Z0(-1);
            kVar.f15869c = bVar.f15721a + kVar.f15870d;
            E0(sVar, kVar, xVar);
        }
        if (this.f15712s.i() != 1073741824) {
            int iV3 = v();
            float fMax = 0.0f;
            for (int i24 = 0; i24 < iV3; i24++) {
                View viewU = u(i24);
                float fC = this.f15712s.c(viewU);
                if (fC >= fMax) {
                    ((c) viewU.getLayoutParams()).getClass();
                    fMax = Math.max(fMax, fC);
                }
            }
            int i25 = this.f15714u;
            int iRound = Math.round(fMax * this.f15709p);
            if (this.f15712s.i() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, this.f15712s.l());
            }
            this.f15714u = iRound / this.f15709p;
            View.MeasureSpec.makeMeasureSpec(iRound, this.f15712s.i());
            if (this.f15714u != i25) {
                for (int i26 = 0; i26 < iV3; i26++) {
                    View viewU2 = u(i26);
                    c cVar = (c) viewU2.getLayoutParams();
                    cVar.getClass();
                    if (P0() && this.f15713t == 1) {
                        int i27 = -((this.f15709p - 1) - cVar.f15728e.f15749e);
                        viewU2.offsetLeftAndRight((this.f15714u * i27) - (i27 * i25));
                    } else {
                        int i28 = cVar.f15728e.f15749e;
                        int i29 = this.f15714u * i28;
                        int i30 = i28 * i25;
                        if (this.f15713t == 1) {
                            viewU2.offsetLeftAndRight(i29 - i30);
                        } else {
                            viewU2.offsetTopAndBottom(i29 - i30);
                        }
                    }
                }
            }
        }
        if (v() > 0) {
            if (this.f15717x) {
                H0(sVar, xVar, true);
                I0(sVar, xVar, false);
            } else {
                I0(sVar, xVar, true);
                H0(sVar, xVar, false);
            }
        }
        if (z10 && !xVar.f15683g && this.f15700C != 0 && v() > 0 && O0() != null) {
            a aVar = this.f15708K;
            RecyclerView recyclerView = this.f15621b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(aVar);
            }
            z11 = A0();
        }
        if (xVar.f15683g) {
            bVar.a();
        }
        this.f15701D = bVar.f15723c;
        this.f15702E = P0();
        if (z11) {
            bVar.a();
            R0(sVar, xVar, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void S(AccessibilityEvent accessibilityEvent) {
        super.S(accessibilityEvent);
        if (v() > 0) {
            View viewG0 = G0(false);
            View viewF0 = F0(false);
            if (viewG0 == null || viewF0 == null) {
                return;
            }
            int iF = RecyclerView.m.F(viewG0);
            int iF2 = RecyclerView.m.F(viewF0);
            if (iF < iF2) {
                accessibilityEvent.setFromIndex(iF);
                accessibilityEvent.setToIndex(iF2);
            } else {
                accessibilityEvent.setFromIndex(iF2);
                accessibilityEvent.setToIndex(iF);
            }
        }
    }

    public final boolean S0(int i10) {
        if (this.f15713t == 0) {
            return (i10 == -1) != this.f15717x;
        }
        return ((i10 == -1) == this.f15717x) == P0();
    }

    public final void T0(int i10, RecyclerView.x xVar) {
        int iJ0;
        int i11;
        if (i10 > 0) {
            iJ0 = K0();
            i11 = 1;
        } else {
            iJ0 = J0();
            i11 = -1;
        }
        k kVar = this.f15715v;
        kVar.f15867a = true;
        b1(iJ0, xVar);
        Z0(i11);
        kVar.f15869c = iJ0 + kVar.f15870d;
        kVar.f15868b = Math.abs(i10);
    }

    public final void U0(RecyclerView.s sVar, k kVar) {
        int iMin;
        if (!kVar.f15867a || kVar.f15875i) {
            return;
        }
        if (kVar.f15868b == 0) {
            if (kVar.f15871e == -1) {
                V0(sVar, kVar.f15873g);
                return;
            } else {
                W0(sVar, kVar.f15872f);
                return;
            }
        }
        int i10 = 1;
        if (kVar.f15871e == -1) {
            int i11 = kVar.f15872f;
            int iH = this.f15710q[0].h(i11);
            while (i10 < this.f15709p) {
                int iH2 = this.f15710q[i10].h(i11);
                if (iH2 > iH) {
                    iH = iH2;
                }
                i10++;
            }
            int i12 = i11 - iH;
            V0(sVar, i12 < 0 ? kVar.f15873g : kVar.f15873g - Math.min(i12, kVar.f15868b));
            return;
        }
        int i13 = kVar.f15873g;
        int iF = this.f15710q[0].f(i13);
        while (i10 < this.f15709p) {
            int iF2 = this.f15710q[i10].f(i13);
            if (iF2 < iF) {
                iF = iF2;
            }
            i10++;
        }
        int i14 = iF - kVar.f15873g;
        if (i14 < 0) {
            iMin = kVar.f15872f;
        } else {
            iMin = Math.min(i14, kVar.f15868b) + kVar.f15872f;
        }
        W0(sVar, iMin);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void V(int i10, int i11) {
        N0(i10, i11, 1);
    }

    public final void V0(RecyclerView.s sVar, int i10) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            if (this.f15711r.e(viewU) < i10 || this.f15711r.o(viewU) < i10) {
                return;
            }
            c cVar = (c) viewU.getLayoutParams();
            cVar.getClass();
            if (cVar.f15728e.f15745a.size() == 1) {
                return;
            }
            f fVar = cVar.f15728e;
            ArrayList<View> arrayList = fVar.f15745a;
            int size = arrayList.size();
            View viewRemove = arrayList.remove(size - 1);
            c cVar2 = (c) viewRemove.getLayoutParams();
            cVar2.f15728e = null;
            if (cVar2.f15641a.i() || cVar2.f15641a.l()) {
                fVar.f15748d -= StaggeredGridLayoutManager.this.f15711r.c(viewRemove);
            }
            if (size == 1) {
                fVar.f15746b = Integer.MIN_VALUE;
            }
            fVar.f15747c = Integer.MIN_VALUE;
            h0(viewU, sVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void W() {
        this.f15699B.a();
        k0();
    }

    public final void W0(RecyclerView.s sVar, int i10) {
        while (v() > 0) {
            View viewU = u(0);
            if (this.f15711r.b(viewU) > i10 || this.f15711r.n(viewU) > i10) {
                return;
            }
            c cVar = (c) viewU.getLayoutParams();
            cVar.getClass();
            if (cVar.f15728e.f15745a.size() == 1) {
                return;
            }
            f fVar = cVar.f15728e;
            ArrayList<View> arrayList = fVar.f15745a;
            View viewRemove = arrayList.remove(0);
            c cVar2 = (c) viewRemove.getLayoutParams();
            cVar2.f15728e = null;
            if (arrayList.size() == 0) {
                fVar.f15747c = Integer.MIN_VALUE;
            }
            if (cVar2.f15641a.i() || cVar2.f15641a.l()) {
                fVar.f15748d -= StaggeredGridLayoutManager.this.f15711r.c(viewRemove);
            }
            fVar.f15746b = Integer.MIN_VALUE;
            h0(viewU, sVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void X(int i10, int i11) {
        N0(i10, i11, 8);
    }

    public final void X0() {
        if (this.f15713t == 1 || !P0()) {
            this.f15717x = this.f15716w;
        } else {
            this.f15717x = !this.f15716w;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void Y(int i10, int i11) {
        N0(i10, i11, 2);
    }

    public final int Y0(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (v() == 0 || i10 == 0) {
            return 0;
        }
        T0(i10, xVar);
        k kVar = this.f15715v;
        int iE0 = E0(sVar, kVar, xVar);
        if (kVar.f15868b >= iE0) {
            i10 = i10 < 0 ? -iE0 : iE0;
        }
        this.f15711r.p(-i10);
        this.f15701D = this.f15717x;
        kVar.f15868b = 0;
        U0(sVar, kVar);
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void Z(int i10, int i11) {
        N0(i10, i11, 4);
    }

    public final void Z0(int i10) {
        k kVar = this.f15715v;
        kVar.f15871e = i10;
        kVar.f15870d = this.f15717x != (i10 == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.w.b
    public final PointF a(int i10) {
        int iZ0 = z0(i10);
        PointF pointF = new PointF();
        if (iZ0 == 0) {
            return null;
        }
        if (this.f15713t == 0) {
            pointF.x = iZ0;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iZ0;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void a0(RecyclerView.s sVar, RecyclerView.x xVar) {
        R0(sVar, xVar, true);
    }

    public final void a1(int i10) {
        c(null);
        if (i10 != this.f15709p) {
            this.f15699B.a();
            k0();
            this.f15709p = i10;
            this.f15718y = new BitSet(this.f15709p);
            this.f15710q = new f[this.f15709p];
            for (int i11 = 0; i11 < this.f15709p; i11++) {
                this.f15710q[i11] = new f(i11);
            }
            k0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void b0(RecyclerView.x xVar) {
        this.f15719z = -1;
        this.f15698A = Integer.MIN_VALUE;
        this.f15703F = null;
        this.f15705H.a();
    }

    public final void b1(int i10, RecyclerView.x xVar) {
        int iL;
        int iL2;
        int i11;
        k kVar = this.f15715v;
        boolean z10 = false;
        kVar.f15868b = 0;
        kVar.f15869c = i10;
        RecyclerView.w wVar = this.f15624e;
        if (!(wVar != null && wVar.f15666e) || (i11 = xVar.f15677a) == -1) {
            iL = 0;
            iL2 = 0;
        } else {
            if (this.f15717x == (i11 < i10)) {
                iL = this.f15711r.l();
                iL2 = 0;
            } else {
                iL2 = this.f15711r.l();
                iL = 0;
            }
        }
        RecyclerView recyclerView = this.f15621b;
        if (recyclerView == null || !recyclerView.f15547g) {
            kVar.f15873g = this.f15711r.f() + iL;
            kVar.f15872f = -iL2;
        } else {
            kVar.f15872f = this.f15711r.k() - iL2;
            kVar.f15873g = this.f15711r.g() + iL;
        }
        kVar.f15874h = false;
        kVar.f15867a = true;
        if (this.f15711r.i() == 0 && this.f15711r.f() == 0) {
            z10 = true;
        }
        kVar.f15875i = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void c(String str) {
        if (this.f15703F == null) {
            super.c(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void c0(Parcelable parcelable) {
        if (parcelable instanceof e) {
            e eVar = (e) parcelable;
            this.f15703F = eVar;
            if (this.f15719z != -1) {
                eVar.f15738d = null;
                eVar.f15737c = 0;
                eVar.f15735a = -1;
                eVar.f15736b = -1;
                eVar.f15738d = null;
                eVar.f15737c = 0;
                eVar.f15739e = 0;
                eVar.f15740f = null;
                eVar.f15741g = null;
            }
            k0();
        }
    }

    public final void c1(f fVar, int i10, int i11) {
        int i12 = fVar.f15748d;
        int i13 = fVar.f15749e;
        if (i10 != -1) {
            int i14 = fVar.f15747c;
            if (i14 == Integer.MIN_VALUE) {
                fVar.a();
                i14 = fVar.f15747c;
            }
            if (i14 - i12 >= i11) {
                this.f15718y.set(i13, false);
                return;
            }
            return;
        }
        int i15 = fVar.f15746b;
        if (i15 == Integer.MIN_VALUE) {
            View view = fVar.f15745a.get(0);
            c cVar = (c) view.getLayoutParams();
            fVar.f15746b = StaggeredGridLayoutManager.this.f15711r.e(view);
            cVar.getClass();
            i15 = fVar.f15746b;
        }
        if (i15 + i12 <= i11) {
            this.f15718y.set(i13, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean d() {
        return this.f15713t == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final Parcelable d0() {
        int iH;
        int iK;
        int[] iArr;
        if (this.f15703F != null) {
            return new e(this.f15703F);
        }
        e eVar = new e();
        eVar.f15742h = this.f15716w;
        eVar.f15743i = this.f15701D;
        eVar.f15744j = this.f15702E;
        d dVar = this.f15699B;
        if (dVar == null || (iArr = dVar.f15729a) == null) {
            eVar.f15739e = 0;
        } else {
            eVar.f15740f = iArr;
            eVar.f15739e = iArr.length;
            eVar.f15741g = dVar.f15730b;
        }
        if (v() > 0) {
            eVar.f15735a = this.f15701D ? K0() : J0();
            View viewF0 = this.f15717x ? F0(true) : G0(true);
            eVar.f15736b = viewF0 != null ? RecyclerView.m.F(viewF0) : -1;
            int i10 = this.f15709p;
            eVar.f15737c = i10;
            eVar.f15738d = new int[i10];
            for (int i11 = 0; i11 < this.f15709p; i11++) {
                if (this.f15701D) {
                    iH = this.f15710q[i11].f(Integer.MIN_VALUE);
                    if (iH != Integer.MIN_VALUE) {
                        iK = this.f15711r.g();
                        iH -= iK;
                    }
                } else {
                    iH = this.f15710q[i11].h(Integer.MIN_VALUE);
                    if (iH != Integer.MIN_VALUE) {
                        iK = this.f15711r.k();
                        iH -= iK;
                    }
                }
                eVar.f15738d[i11] = iH;
            }
        } else {
            eVar.f15735a = -1;
            eVar.f15736b = -1;
            eVar.f15737c = 0;
        }
        return eVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean e() {
        return this.f15713t == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void e0(int i10) {
        if (i10 == 0) {
            A0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean f(RecyclerView.n nVar) {
        return nVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void h(int i10, int i11, RecyclerView.x xVar, j.b bVar) {
        k kVar;
        int iF;
        int iH;
        if (this.f15713t != 0) {
            i10 = i11;
        }
        if (v() == 0 || i10 == 0) {
            return;
        }
        T0(i10, xVar);
        int[] iArr = this.f15707J;
        if (iArr == null || iArr.length < this.f15709p) {
            this.f15707J = new int[this.f15709p];
        }
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int i14 = this.f15709p;
            kVar = this.f15715v;
            if (i12 >= i14) {
                break;
            }
            if (kVar.f15870d == -1) {
                iF = kVar.f15872f;
                iH = this.f15710q[i12].h(iF);
            } else {
                iF = this.f15710q[i12].f(kVar.f15873g);
                iH = kVar.f15873g;
            }
            int i15 = iF - iH;
            if (i15 >= 0) {
                this.f15707J[i13] = i15;
                i13++;
            }
            i12++;
        }
        Arrays.sort(this.f15707J, 0, i13);
        for (int i16 = 0; i16 < i13; i16++) {
            int i17 = kVar.f15869c;
            if (i17 < 0 || i17 >= xVar.b()) {
                return;
            }
            bVar.a(kVar.f15869c, this.f15707J[i16]);
            kVar.f15869c += kVar.f15870d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int j(RecyclerView.x xVar) {
        return B0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int k(RecyclerView.x xVar) {
        return C0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int l(RecyclerView.x xVar) {
        return D0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int l0(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        return Y0(i10, sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int m(RecyclerView.x xVar) {
        return B0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void m0(int i10) {
        e eVar = this.f15703F;
        if (eVar != null && eVar.f15735a != i10) {
            eVar.f15738d = null;
            eVar.f15737c = 0;
            eVar.f15735a = -1;
            eVar.f15736b = -1;
        }
        this.f15719z = i10;
        this.f15698A = Integer.MIN_VALUE;
        k0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int n(RecyclerView.x xVar) {
        return C0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int n0(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        return Y0(i10, sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int o(RecyclerView.x xVar) {
        return D0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void q0(Rect rect, int i10, int i11) {
        int iG;
        int iG2;
        int iD = D() + C();
        int iB = B() + E();
        if (this.f15713t == 1) {
            int iHeight = rect.height() + iB;
            RecyclerView recyclerView = this.f15621b;
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            iG2 = RecyclerView.m.g(i11, iHeight, recyclerView.getMinimumHeight());
            iG = RecyclerView.m.g(i10, (this.f15714u * this.f15709p) + iD, this.f15621b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iD;
            RecyclerView recyclerView2 = this.f15621b;
            WeakHashMap<View, V> weakHashMap2 = L.f1469a;
            iG = RecyclerView.m.g(i10, iWidth, recyclerView2.getMinimumWidth());
            iG2 = RecyclerView.m.g(i11, (this.f15714u * this.f15709p) + iB, this.f15621b.getMinimumHeight());
        }
        this.f15621b.setMeasuredDimension(iG, iG2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final RecyclerView.n r() {
        return this.f15713t == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final RecyclerView.n s(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final RecyclerView.n t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void w0(RecyclerView recyclerView, int i10) {
        l lVar = new l(recyclerView.getContext());
        lVar.f15662a = i10;
        x0(lVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean y0() {
        return this.f15703F == null;
    }

    public final int z0(int i10) {
        if (v() == 0) {
            return this.f15717x ? 1 : -1;
        }
        return (i10 < J0()) != this.f15717x ? -1 : 1;
    }
}
