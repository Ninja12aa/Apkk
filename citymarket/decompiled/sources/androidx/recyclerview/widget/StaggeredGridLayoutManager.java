package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.g0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Api;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.o implements RecyclerView.z.b {

    /* renamed from: b, reason: collision with root package name */
    f[] f4198b;

    /* renamed from: c, reason: collision with root package name */
    r f4199c;

    /* renamed from: d, reason: collision with root package name */
    r f4200d;

    /* renamed from: e, reason: collision with root package name */
    private int f4201e;

    /* renamed from: f, reason: collision with root package name */
    private int f4202f;

    /* renamed from: g, reason: collision with root package name */
    private final l f4203g;

    /* renamed from: j, reason: collision with root package name */
    private BitSet f4206j;

    /* renamed from: o, reason: collision with root package name */
    private boolean f4211o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f4212p;

    /* renamed from: q, reason: collision with root package name */
    private e f4213q;

    /* renamed from: r, reason: collision with root package name */
    private int f4214r;

    /* renamed from: w, reason: collision with root package name */
    private int[] f4219w;

    /* renamed from: a, reason: collision with root package name */
    private int f4197a = -1;

    /* renamed from: h, reason: collision with root package name */
    boolean f4204h = false;

    /* renamed from: i, reason: collision with root package name */
    boolean f4205i = false;

    /* renamed from: k, reason: collision with root package name */
    int f4207k = -1;

    /* renamed from: l, reason: collision with root package name */
    int f4208l = Integer.MIN_VALUE;

    /* renamed from: m, reason: collision with root package name */
    d f4209m = new d();

    /* renamed from: n, reason: collision with root package name */
    private int f4210n = 2;

    /* renamed from: s, reason: collision with root package name */
    private final Rect f4215s = new Rect();

    /* renamed from: t, reason: collision with root package name */
    private final b f4216t = new b();

    /* renamed from: u, reason: collision with root package name */
    private boolean f4217u = false;

    /* renamed from: v, reason: collision with root package name */
    private boolean f4218v = true;

    /* renamed from: x, reason: collision with root package name */
    private final Runnable f4220x = new a();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.m();
        }
    }

    class b {

        /* renamed from: a, reason: collision with root package name */
        int f4222a;

        /* renamed from: b, reason: collision with root package name */
        int f4223b;

        /* renamed from: c, reason: collision with root package name */
        boolean f4224c;

        /* renamed from: d, reason: collision with root package name */
        boolean f4225d;

        /* renamed from: e, reason: collision with root package name */
        boolean f4226e;

        /* renamed from: f, reason: collision with root package name */
        int[] f4227f;

        b() {
            c();
        }

        void a() {
            this.f4223b = this.f4224c ? StaggeredGridLayoutManager.this.f4199c.i() : StaggeredGridLayoutManager.this.f4199c.m();
        }

        void b(int i10) {
            this.f4223b = this.f4224c ? StaggeredGridLayoutManager.this.f4199c.i() - i10 : StaggeredGridLayoutManager.this.f4199c.m() + i10;
        }

        void c() {
            this.f4222a = -1;
            this.f4223b = Integer.MIN_VALUE;
            this.f4224c = false;
            this.f4225d = false;
            this.f4226e = false;
            int[] iArr = this.f4227f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        void d(f[] fVarArr) {
            int length = fVarArr.length;
            int[] iArr = this.f4227f;
            if (iArr == null || iArr.length < length) {
                this.f4227f = new int[StaggeredGridLayoutManager.this.f4198b.length];
            }
            for (int i10 = 0; i10 < length; i10++) {
                this.f4227f[i10] = fVarArr[i10].p(Integer.MIN_VALUE);
            }
        }
    }

    public static class c extends RecyclerView.p {

        /* renamed from: e, reason: collision with root package name */
        f f4229e;

        /* renamed from: f, reason: collision with root package name */
        boolean f4230f;

        public c(int i10, int i11) {
            super(i10, i11);
        }

        public final int e() {
            f fVar = this.f4229e;
            if (fVar == null) {
                return -1;
            }
            return fVar.f4251e;
        }

        public boolean f() {
            return this.f4230f;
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
    }

    static class d {

        /* renamed from: a, reason: collision with root package name */
        int[] f4231a;

        /* renamed from: b, reason: collision with root package name */
        List f4232b;

        static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0068a();

            /* renamed from: a, reason: collision with root package name */
            int f4233a;

            /* renamed from: b, reason: collision with root package name */
            int f4234b;

            /* renamed from: c, reason: collision with root package name */
            int[] f4235c;

            /* renamed from: d, reason: collision with root package name */
            boolean f4236d;

            /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            static class C0068a implements Parcelable.Creator {
                C0068a() {
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public a[] newArray(int i10) {
                    return new a[i10];
                }
            }

            a() {
            }

            a(Parcel parcel) {
                this.f4233a = parcel.readInt();
                this.f4234b = parcel.readInt();
                this.f4236d = parcel.readInt() == 1;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    this.f4235c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            int a(int i10) {
                int[] iArr = this.f4235c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i10];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f4233a + ", mGapDir=" + this.f4234b + ", mHasUnwantedGapAfter=" + this.f4236d + ", mGapPerSpan=" + Arrays.toString(this.f4235c) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f4233a);
                parcel.writeInt(this.f4234b);
                parcel.writeInt(this.f4236d ? 1 : 0);
                int[] iArr = this.f4235c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f4235c);
                }
            }
        }

        d() {
        }

        private int i(int i10) {
            if (this.f4232b == null) {
                return -1;
            }
            a f10 = f(i10);
            if (f10 != null) {
                this.f4232b.remove(f10);
            }
            int size = this.f4232b.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    i11 = -1;
                    break;
                }
                if (((a) this.f4232b.get(i11)).f4233a >= i10) {
                    break;
                }
                i11++;
            }
            if (i11 == -1) {
                return -1;
            }
            a aVar = (a) this.f4232b.get(i11);
            this.f4232b.remove(i11);
            return aVar.f4233a;
        }

        private void l(int i10, int i11) {
            List list = this.f4232b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f4232b.get(size);
                int i12 = aVar.f4233a;
                if (i12 >= i10) {
                    aVar.f4233a = i12 + i11;
                }
            }
        }

        private void m(int i10, int i11) {
            List list = this.f4232b;
            if (list == null) {
                return;
            }
            int i12 = i10 + i11;
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f4232b.get(size);
                int i13 = aVar.f4233a;
                if (i13 >= i10) {
                    if (i13 < i12) {
                        this.f4232b.remove(size);
                    } else {
                        aVar.f4233a = i13 - i11;
                    }
                }
            }
        }

        public void a(a aVar) {
            if (this.f4232b == null) {
                this.f4232b = new ArrayList();
            }
            int size = this.f4232b.size();
            for (int i10 = 0; i10 < size; i10++) {
                a aVar2 = (a) this.f4232b.get(i10);
                if (aVar2.f4233a == aVar.f4233a) {
                    this.f4232b.remove(i10);
                }
                if (aVar2.f4233a >= aVar.f4233a) {
                    this.f4232b.add(i10, aVar);
                    return;
                }
            }
            this.f4232b.add(aVar);
        }

        void b() {
            int[] iArr = this.f4231a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f4232b = null;
        }

        void c(int i10) {
            int[] iArr = this.f4231a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i10, 10) + 1];
                this.f4231a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i10 >= iArr.length) {
                int[] iArr3 = new int[o(i10)];
                this.f4231a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f4231a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        int d(int i10) {
            List list = this.f4232b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (((a) this.f4232b.get(size)).f4233a >= i10) {
                        this.f4232b.remove(size);
                    }
                }
            }
            return h(i10);
        }

        public a e(int i10, int i11, int i12, boolean z10) {
            List list = this.f4232b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                a aVar = (a) this.f4232b.get(i13);
                int i14 = aVar.f4233a;
                if (i14 >= i11) {
                    return null;
                }
                if (i14 >= i10 && (i12 == 0 || aVar.f4234b == i12 || (z10 && aVar.f4236d))) {
                    return aVar;
                }
            }
            return null;
        }

        public a f(int i10) {
            List list = this.f4232b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f4232b.get(size);
                if (aVar.f4233a == i10) {
                    return aVar;
                }
            }
            return null;
        }

        int g(int i10) {
            int[] iArr = this.f4231a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            return iArr[i10];
        }

        int h(int i10) {
            int[] iArr = this.f4231a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            int i11 = i(i10);
            if (i11 == -1) {
                int[] iArr2 = this.f4231a;
                Arrays.fill(iArr2, i10, iArr2.length, -1);
                return this.f4231a.length;
            }
            int i12 = i11 + 1;
            Arrays.fill(this.f4231a, i10, i12, -1);
            return i12;
        }

        void j(int i10, int i11) {
            int[] iArr = this.f4231a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            c(i12);
            int[] iArr2 = this.f4231a;
            System.arraycopy(iArr2, i10, iArr2, i12, (iArr2.length - i10) - i11);
            Arrays.fill(this.f4231a, i10, i12, -1);
            l(i10, i11);
        }

        void k(int i10, int i11) {
            int[] iArr = this.f4231a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            c(i12);
            int[] iArr2 = this.f4231a;
            System.arraycopy(iArr2, i12, iArr2, i10, (iArr2.length - i10) - i11);
            int[] iArr3 = this.f4231a;
            Arrays.fill(iArr3, iArr3.length - i11, iArr3.length, -1);
            m(i10, i11);
        }

        void n(int i10, f fVar) {
            c(i10);
            this.f4231a[i10] = fVar.f4251e;
        }

        int o(int i10) {
            int length = this.f4231a.length;
            while (length <= i10) {
                length *= 2;
            }
            return length;
        }
    }

    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        int f4237a;

        /* renamed from: b, reason: collision with root package name */
        int f4238b;

        /* renamed from: c, reason: collision with root package name */
        int f4239c;

        /* renamed from: d, reason: collision with root package name */
        int[] f4240d;

        /* renamed from: e, reason: collision with root package name */
        int f4241e;

        /* renamed from: f, reason: collision with root package name */
        int[] f4242f;

        /* renamed from: g, reason: collision with root package name */
        List f4243g;

        /* renamed from: h, reason: collision with root package name */
        boolean f4244h;

        /* renamed from: i, reason: collision with root package name */
        boolean f4245i;

        /* renamed from: j, reason: collision with root package name */
        boolean f4246j;

        static class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public e[] newArray(int i10) {
                return new e[i10];
            }
        }

        public e() {
        }

        e(Parcel parcel) {
            this.f4237a = parcel.readInt();
            this.f4238b = parcel.readInt();
            int readInt = parcel.readInt();
            this.f4239c = readInt;
            if (readInt > 0) {
                int[] iArr = new int[readInt];
                this.f4240d = iArr;
                parcel.readIntArray(iArr);
            }
            int readInt2 = parcel.readInt();
            this.f4241e = readInt2;
            if (readInt2 > 0) {
                int[] iArr2 = new int[readInt2];
                this.f4242f = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f4244h = parcel.readInt() == 1;
            this.f4245i = parcel.readInt() == 1;
            this.f4246j = parcel.readInt() == 1;
            this.f4243g = parcel.readArrayList(d.a.class.getClassLoader());
        }

        void a() {
            this.f4240d = null;
            this.f4239c = 0;
            this.f4237a = -1;
            this.f4238b = -1;
        }

        void b() {
            this.f4240d = null;
            this.f4239c = 0;
            this.f4241e = 0;
            this.f4242f = null;
            this.f4243g = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f4237a);
            parcel.writeInt(this.f4238b);
            parcel.writeInt(this.f4239c);
            if (this.f4239c > 0) {
                parcel.writeIntArray(this.f4240d);
            }
            parcel.writeInt(this.f4241e);
            if (this.f4241e > 0) {
                parcel.writeIntArray(this.f4242f);
            }
            parcel.writeInt(this.f4244h ? 1 : 0);
            parcel.writeInt(this.f4245i ? 1 : 0);
            parcel.writeInt(this.f4246j ? 1 : 0);
            parcel.writeList(this.f4243g);
        }

        public e(e eVar) {
            this.f4239c = eVar.f4239c;
            this.f4237a = eVar.f4237a;
            this.f4238b = eVar.f4238b;
            this.f4240d = eVar.f4240d;
            this.f4241e = eVar.f4241e;
            this.f4242f = eVar.f4242f;
            this.f4244h = eVar.f4244h;
            this.f4245i = eVar.f4245i;
            this.f4246j = eVar.f4246j;
            this.f4243g = eVar.f4243g;
        }
    }

    class f {

        /* renamed from: a, reason: collision with root package name */
        ArrayList f4247a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        int f4248b = Integer.MIN_VALUE;

        /* renamed from: c, reason: collision with root package name */
        int f4249c = Integer.MIN_VALUE;

        /* renamed from: d, reason: collision with root package name */
        int f4250d = 0;

        /* renamed from: e, reason: collision with root package name */
        final int f4251e;

        f(int i10) {
            this.f4251e = i10;
        }

        void a(View view) {
            c n10 = n(view);
            n10.f4229e = this;
            this.f4247a.add(view);
            this.f4249c = Integer.MIN_VALUE;
            if (this.f4247a.size() == 1) {
                this.f4248b = Integer.MIN_VALUE;
            }
            if (n10.c() || n10.b()) {
                this.f4250d += StaggeredGridLayoutManager.this.f4199c.e(view);
            }
        }

        void b(boolean z10, int i10) {
            int l10 = z10 ? l(Integer.MIN_VALUE) : p(Integer.MIN_VALUE);
            e();
            if (l10 == Integer.MIN_VALUE) {
                return;
            }
            if (!z10 || l10 >= StaggeredGridLayoutManager.this.f4199c.i()) {
                if (z10 || l10 <= StaggeredGridLayoutManager.this.f4199c.m()) {
                    if (i10 != Integer.MIN_VALUE) {
                        l10 += i10;
                    }
                    this.f4249c = l10;
                    this.f4248b = l10;
                }
            }
        }

        void c() {
            d.a f10;
            ArrayList arrayList = this.f4247a;
            View view = (View) arrayList.get(arrayList.size() - 1);
            c n10 = n(view);
            this.f4249c = StaggeredGridLayoutManager.this.f4199c.d(view);
            if (n10.f4230f && (f10 = StaggeredGridLayoutManager.this.f4209m.f(n10.a())) != null && f10.f4234b == 1) {
                this.f4249c += f10.a(this.f4251e);
            }
        }

        void d() {
            d.a f10;
            View view = (View) this.f4247a.get(0);
            c n10 = n(view);
            this.f4248b = StaggeredGridLayoutManager.this.f4199c.g(view);
            if (n10.f4230f && (f10 = StaggeredGridLayoutManager.this.f4209m.f(n10.a())) != null && f10.f4234b == -1) {
                this.f4248b -= f10.a(this.f4251e);
            }
        }

        void e() {
            this.f4247a.clear();
            q();
            this.f4250d = 0;
        }

        public int f() {
            return StaggeredGridLayoutManager.this.f4204h ? i(this.f4247a.size() - 1, -1, true) : i(0, this.f4247a.size(), true);
        }

        public int g() {
            return StaggeredGridLayoutManager.this.f4204h ? i(0, this.f4247a.size(), true) : i(this.f4247a.size() - 1, -1, true);
        }

        int h(int i10, int i11, boolean z10, boolean z11, boolean z12) {
            int m10 = StaggeredGridLayoutManager.this.f4199c.m();
            int i12 = StaggeredGridLayoutManager.this.f4199c.i();
            int i13 = i11 > i10 ? 1 : -1;
            while (i10 != i11) {
                View view = (View) this.f4247a.get(i10);
                int g10 = StaggeredGridLayoutManager.this.f4199c.g(view);
                int d10 = StaggeredGridLayoutManager.this.f4199c.d(view);
                boolean z13 = false;
                boolean z14 = !z12 ? g10 >= i12 : g10 > i12;
                if (!z12 ? d10 > m10 : d10 >= m10) {
                    z13 = true;
                }
                if (z14 && z13) {
                    if (!z10 || !z11) {
                        if (!z11 && g10 >= m10 && d10 <= i12) {
                        }
                        return StaggeredGridLayoutManager.this.getPosition(view);
                    }
                    if (g10 >= m10 && d10 <= i12) {
                        return StaggeredGridLayoutManager.this.getPosition(view);
                    }
                }
                i10 += i13;
            }
            return -1;
        }

        int i(int i10, int i11, boolean z10) {
            return h(i10, i11, false, false, z10);
        }

        public int j() {
            return this.f4250d;
        }

        int k() {
            int i10 = this.f4249c;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            c();
            return this.f4249c;
        }

        int l(int i10) {
            int i11 = this.f4249c;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f4247a.size() == 0) {
                return i10;
            }
            c();
            return this.f4249c;
        }

        public View m(int i10, int i11) {
            View view = null;
            if (i11 != -1) {
                int size = this.f4247a.size() - 1;
                while (size >= 0) {
                    View view2 = (View) this.f4247a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f4204h && staggeredGridLayoutManager.getPosition(view2) >= i10) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f4204h && staggeredGridLayoutManager2.getPosition(view2) <= i10) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f4247a.size();
                int i12 = 0;
                while (i12 < size2) {
                    View view3 = (View) this.f4247a.get(i12);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.f4204h && staggeredGridLayoutManager3.getPosition(view3) <= i10) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.f4204h && staggeredGridLayoutManager4.getPosition(view3) >= i10) || !view3.hasFocusable()) {
                        break;
                    }
                    i12++;
                    view = view3;
                }
            }
            return view;
        }

        c n(View view) {
            return (c) view.getLayoutParams();
        }

        int o() {
            int i10 = this.f4248b;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            d();
            return this.f4248b;
        }

        int p(int i10) {
            int i11 = this.f4248b;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f4247a.size() == 0) {
                return i10;
            }
            d();
            return this.f4248b;
        }

        void q() {
            this.f4248b = Integer.MIN_VALUE;
            this.f4249c = Integer.MIN_VALUE;
        }

        void r(int i10) {
            int i11 = this.f4248b;
            if (i11 != Integer.MIN_VALUE) {
                this.f4248b = i11 + i10;
            }
            int i12 = this.f4249c;
            if (i12 != Integer.MIN_VALUE) {
                this.f4249c = i12 + i10;
            }
        }

        void s() {
            int size = this.f4247a.size();
            View view = (View) this.f4247a.remove(size - 1);
            c n10 = n(view);
            n10.f4229e = null;
            if (n10.c() || n10.b()) {
                this.f4250d -= StaggeredGridLayoutManager.this.f4199c.e(view);
            }
            if (size == 1) {
                this.f4248b = Integer.MIN_VALUE;
            }
            this.f4249c = Integer.MIN_VALUE;
        }

        void t() {
            View view = (View) this.f4247a.remove(0);
            c n10 = n(view);
            n10.f4229e = null;
            if (this.f4247a.size() == 0) {
                this.f4249c = Integer.MIN_VALUE;
            }
            if (n10.c() || n10.b()) {
                this.f4250d -= StaggeredGridLayoutManager.this.f4199c.e(view);
            }
            this.f4248b = Integer.MIN_VALUE;
        }

        void u(View view) {
            c n10 = n(view);
            n10.f4229e = this;
            this.f4247a.add(0, view);
            this.f4248b = Integer.MIN_VALUE;
            if (this.f4247a.size() == 1) {
                this.f4249c = Integer.MIN_VALUE;
            }
            if (n10.c() || n10.b()) {
                this.f4250d += StaggeredGridLayoutManager.this.f4199c.e(view);
            }
        }

        void v(int i10) {
            this.f4248b = i10;
            this.f4249c = i10;
        }
    }

    public StaggeredGridLayoutManager(int i10, int i11) {
        this.f4201e = i11;
        Y(i10);
        this.f4203g = new l();
        t();
    }

    private void A(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10) {
        int i10;
        int E = E(Integer.MIN_VALUE);
        if (E != Integer.MIN_VALUE && (i10 = this.f4199c.i() - E) > 0) {
            int i11 = i10 - (-scrollBy(-i10, vVar, a0Var));
            if (!z10 || i11 <= 0) {
                return;
            }
            this.f4199c.r(i11);
        }
    }

    private void B(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10) {
        int m10;
        int H = H(Api.BaseClientBuilder.API_PRIORITY_OTHER);
        if (H != Integer.MAX_VALUE && (m10 = H - this.f4199c.m()) > 0) {
            int scrollBy = m10 - scrollBy(m10, vVar, a0Var);
            if (!z10 || scrollBy <= 0) {
                return;
            }
            this.f4199c.r(-scrollBy);
        }
    }

    private int E(int i10) {
        int l10 = this.f4198b[0].l(i10);
        for (int i11 = 1; i11 < this.f4197a; i11++) {
            int l11 = this.f4198b[i11].l(i10);
            if (l11 > l10) {
                l10 = l11;
            }
        }
        return l10;
    }

    private int F(int i10) {
        int p10 = this.f4198b[0].p(i10);
        for (int i11 = 1; i11 < this.f4197a; i11++) {
            int p11 = this.f4198b[i11].p(i10);
            if (p11 > p10) {
                p10 = p11;
            }
        }
        return p10;
    }

    private int G(int i10) {
        int l10 = this.f4198b[0].l(i10);
        for (int i11 = 1; i11 < this.f4197a; i11++) {
            int l11 = this.f4198b[i11].l(i10);
            if (l11 < l10) {
                l10 = l11;
            }
        }
        return l10;
    }

    private int H(int i10) {
        int p10 = this.f4198b[0].p(i10);
        for (int i11 = 1; i11 < this.f4197a; i11++) {
            int p11 = this.f4198b[i11].p(i10);
            if (p11 < p10) {
                p10 = p11;
            }
        }
        return p10;
    }

    private f I(l lVar) {
        int i10;
        int i11;
        int i12;
        if (P(lVar.f4414e)) {
            i11 = this.f4197a - 1;
            i10 = -1;
            i12 = -1;
        } else {
            i10 = this.f4197a;
            i11 = 0;
            i12 = 1;
        }
        f fVar = null;
        if (lVar.f4414e == 1) {
            int m10 = this.f4199c.m();
            int i13 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            while (i11 != i10) {
                f fVar2 = this.f4198b[i11];
                int l10 = fVar2.l(m10);
                if (l10 < i13) {
                    fVar = fVar2;
                    i13 = l10;
                }
                i11 += i12;
            }
            return fVar;
        }
        int i14 = this.f4199c.i();
        int i15 = Integer.MIN_VALUE;
        while (i11 != i10) {
            f fVar3 = this.f4198b[i11];
            int p10 = fVar3.p(i14);
            if (p10 > i15) {
                fVar = fVar3;
                i15 = p10;
            }
            i11 += i12;
        }
        return fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void J(int i10, int i11, int i12) {
        int i13;
        int i14;
        int D = this.f4205i ? D() : C();
        if (i12 != 8) {
            i13 = i10 + i11;
        } else {
            if (i10 >= i11) {
                i13 = i10 + 1;
                i14 = i11;
                this.f4209m.h(i14);
                if (i12 != 1) {
                    this.f4209m.j(i10, i11);
                } else if (i12 == 2) {
                    this.f4209m.k(i10, i11);
                } else if (i12 == 8) {
                    this.f4209m.k(i10, 1);
                    this.f4209m.j(i11, 1);
                }
                if (i13 > D) {
                    return;
                }
                if (i14 <= (this.f4205i ? C() : D())) {
                    requestLayout();
                    return;
                }
                return;
            }
            i13 = i11 + 1;
        }
        i14 = i10;
        this.f4209m.h(i14);
        if (i12 != 1) {
        }
        if (i13 > D) {
        }
    }

    private void M(View view, int i10, int i11, boolean z10) {
        calculateItemDecorationsForChild(view, this.f4215s);
        c cVar = (c) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect = this.f4215s;
        int g02 = g0(i10, i12 + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int i13 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect2 = this.f4215s;
        int g03 = g0(i11, i13 + rect2.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect2.bottom);
        if (z10 ? shouldReMeasureChild(view, g02, g03, cVar) : shouldMeasureChild(view, g02, g03, cVar)) {
            view.measure(g02, g03);
        }
    }

    private void N(View view, c cVar, boolean z10) {
        int childMeasureSpec;
        int childMeasureSpec2;
        if (cVar.f4230f) {
            if (this.f4201e != 1) {
                M(view, RecyclerView.o.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) cVar).width, true), this.f4214r, z10);
                return;
            }
            childMeasureSpec = this.f4214r;
        } else {
            if (this.f4201e != 1) {
                childMeasureSpec = RecyclerView.o.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) cVar).width, true);
                childMeasureSpec2 = RecyclerView.o.getChildMeasureSpec(this.f4202f, getHeightMode(), 0, ((ViewGroup.MarginLayoutParams) cVar).height, false);
                M(view, childMeasureSpec, childMeasureSpec2, z10);
            }
            childMeasureSpec = RecyclerView.o.getChildMeasureSpec(this.f4202f, getWidthMode(), 0, ((ViewGroup.MarginLayoutParams) cVar).width, false);
        }
        childMeasureSpec2 = RecyclerView.o.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) cVar).height, true);
        M(view, childMeasureSpec, childMeasureSpec2, z10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0147, code lost:
    
        if (m() != false) goto L88;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void O(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10) {
        e eVar;
        b bVar = this.f4216t;
        if (!(this.f4213q == null && this.f4207k == -1) && a0Var.b() == 0) {
            removeAndRecycleAllViews(vVar);
            bVar.c();
            return;
        }
        boolean z11 = true;
        boolean z12 = (bVar.f4226e && this.f4207k == -1 && this.f4213q == null) ? false : true;
        if (z12) {
            bVar.c();
            if (this.f4213q != null) {
                h(bVar);
            } else {
                W();
                bVar.f4224c = this.f4205i;
            }
            c0(a0Var, bVar);
            bVar.f4226e = true;
        }
        if (this.f4213q == null && this.f4207k == -1 && (bVar.f4224c != this.f4211o || isLayoutRTL() != this.f4212p)) {
            this.f4209m.b();
            bVar.f4225d = true;
        }
        if (getChildCount() > 0 && ((eVar = this.f4213q) == null || eVar.f4239c < 1)) {
            if (bVar.f4225d) {
                for (int i10 = 0; i10 < this.f4197a; i10++) {
                    this.f4198b[i10].e();
                    int i11 = bVar.f4223b;
                    if (i11 != Integer.MIN_VALUE) {
                        this.f4198b[i10].v(i11);
                    }
                }
            } else if (z12 || this.f4216t.f4227f == null) {
                for (int i12 = 0; i12 < this.f4197a; i12++) {
                    this.f4198b[i12].b(this.f4205i, bVar.f4223b);
                }
                this.f4216t.d(this.f4198b);
            } else {
                for (int i13 = 0; i13 < this.f4197a; i13++) {
                    f fVar = this.f4198b[i13];
                    fVar.e();
                    fVar.v(this.f4216t.f4227f[i13]);
                }
            }
        }
        detachAndScrapAttachedViews(vVar);
        this.f4203g.f4410a = false;
        this.f4217u = false;
        e0(this.f4200d.n());
        d0(bVar.f4222a, a0Var);
        if (bVar.f4224c) {
            X(-1);
            u(vVar, this.f4203g, a0Var);
            X(1);
        } else {
            X(1);
            u(vVar, this.f4203g, a0Var);
            X(-1);
        }
        l lVar = this.f4203g;
        lVar.f4412c = bVar.f4222a + lVar.f4413d;
        u(vVar, lVar, a0Var);
        V();
        if (getChildCount() > 0) {
            if (this.f4205i) {
                A(vVar, a0Var, true);
                B(vVar, a0Var, false);
            } else {
                B(vVar, a0Var, true);
                A(vVar, a0Var, false);
            }
        }
        if (z10 && !a0Var.e() && this.f4210n != 0 && getChildCount() > 0 && (this.f4217u || K() != null)) {
            removeCallbacks(this.f4220x);
        }
        z11 = false;
        if (a0Var.e()) {
            this.f4216t.c();
        }
        this.f4211o = bVar.f4224c;
        this.f4212p = isLayoutRTL();
        if (z11) {
            this.f4216t.c();
            O(vVar, a0Var, false);
        }
    }

    private boolean P(int i10) {
        if (this.f4201e == 0) {
            return (i10 == -1) != this.f4205i;
        }
        return ((i10 == -1) == this.f4205i) == isLayoutRTL();
    }

    private void R(View view) {
        for (int i10 = this.f4197a - 1; i10 >= 0; i10--) {
            this.f4198b[i10].u(view);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0010, code lost:
    
        if (r4.f4414e == (-1)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void S(RecyclerView.v vVar, l lVar) {
        int min;
        int min2;
        if (!lVar.f4410a || lVar.f4418i) {
            return;
        }
        if (lVar.f4411b != 0) {
            if (lVar.f4414e == -1) {
                int i10 = lVar.f4415f;
                int F = i10 - F(i10);
                if (F >= 0) {
                    min2 = lVar.f4416g - Math.min(F, lVar.f4411b);
                    T(vVar, min2);
                    return;
                }
                min2 = lVar.f4416g;
                T(vVar, min2);
                return;
            }
            int G = G(lVar.f4416g) - lVar.f4416g;
            if (G >= 0) {
                min = Math.min(G, lVar.f4411b) + lVar.f4415f;
                U(vVar, min);
            }
            min = lVar.f4415f;
            U(vVar, min);
        }
    }

    private void T(RecyclerView.v vVar, int i10) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.f4199c.g(childAt) < i10 || this.f4199c.q(childAt) < i10) {
                return;
            }
            c cVar = (c) childAt.getLayoutParams();
            if (cVar.f4230f) {
                for (int i11 = 0; i11 < this.f4197a; i11++) {
                    if (this.f4198b[i11].f4247a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f4197a; i12++) {
                    this.f4198b[i12].s();
                }
            } else if (cVar.f4229e.f4247a.size() == 1) {
                return;
            } else {
                cVar.f4229e.s();
            }
            removeAndRecycleView(childAt, vVar);
        }
    }

    private void U(RecyclerView.v vVar, int i10) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.f4199c.d(childAt) > i10 || this.f4199c.p(childAt) > i10) {
                return;
            }
            c cVar = (c) childAt.getLayoutParams();
            if (cVar.f4230f) {
                for (int i11 = 0; i11 < this.f4197a; i11++) {
                    if (this.f4198b[i11].f4247a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f4197a; i12++) {
                    this.f4198b[i12].t();
                }
            } else if (cVar.f4229e.f4247a.size() == 1) {
                return;
            } else {
                cVar.f4229e.t();
            }
            removeAndRecycleView(childAt, vVar);
        }
    }

    private void V() {
        if (this.f4200d.k() == 1073741824) {
            return;
        }
        int childCount = getChildCount();
        float f10 = 0.0f;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            float e10 = this.f4200d.e(childAt);
            if (e10 >= f10) {
                if (((c) childAt.getLayoutParams()).f()) {
                    e10 = (e10 * 1.0f) / this.f4197a;
                }
                f10 = Math.max(f10, e10);
            }
        }
        int i11 = this.f4202f;
        int round = Math.round(f10 * this.f4197a);
        if (this.f4200d.k() == Integer.MIN_VALUE) {
            round = Math.min(round, this.f4200d.n());
        }
        e0(round);
        if (this.f4202f == i11) {
            return;
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt2 = getChildAt(i12);
            c cVar = (c) childAt2.getLayoutParams();
            if (!cVar.f4230f) {
                if (isLayoutRTL() && this.f4201e == 1) {
                    int i13 = this.f4197a;
                    int i14 = cVar.f4229e.f4251e;
                    childAt2.offsetLeftAndRight(((-((i13 - 1) - i14)) * this.f4202f) - ((-((i13 - 1) - i14)) * i11));
                } else {
                    int i15 = cVar.f4229e.f4251e;
                    int i16 = this.f4201e;
                    int i17 = (this.f4202f * i15) - (i15 * i11);
                    if (i16 == 1) {
                        childAt2.offsetLeftAndRight(i17);
                    } else {
                        childAt2.offsetTopAndBottom(i17);
                    }
                }
            }
        }
    }

    private void W() {
        this.f4205i = (this.f4201e == 1 || !isLayoutRTL()) ? this.f4204h : !this.f4204h;
    }

    private void X(int i10) {
        l lVar = this.f4203g;
        lVar.f4414e = i10;
        lVar.f4413d = this.f4205i != (i10 == -1) ? -1 : 1;
    }

    private void Z(int i10, int i11) {
        for (int i12 = 0; i12 < this.f4197a; i12++) {
            if (!this.f4198b[i12].f4247a.isEmpty()) {
                f0(this.f4198b[i12], i10, i11);
            }
        }
    }

    private boolean a0(RecyclerView.a0 a0Var, b bVar) {
        boolean z10 = this.f4211o;
        int b10 = a0Var.b();
        bVar.f4222a = z10 ? z(b10) : v(b10);
        bVar.f4223b = Integer.MIN_VALUE;
        return true;
    }

    private int convertFocusDirectionToLayoutDirection(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 17 ? i10 != 33 ? i10 != 66 ? (i10 == 130 && this.f4201e == 1) ? 1 : Integer.MIN_VALUE : this.f4201e == 0 ? 1 : Integer.MIN_VALUE : this.f4201e == 1 ? -1 : Integer.MIN_VALUE : this.f4201e == 0 ? -1 : Integer.MIN_VALUE : (this.f4201e != 1 && isLayoutRTL()) ? -1 : 1 : (this.f4201e != 1 && isLayoutRTL()) ? 1 : -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void d0(int i10, RecyclerView.a0 a0Var) {
        int i11;
        int i12;
        int c10;
        l lVar = this.f4203g;
        boolean z10 = false;
        lVar.f4411b = 0;
        lVar.f4412c = i10;
        if (!isSmoothScrolling() || (c10 = a0Var.c()) == -1) {
            i11 = 0;
        } else {
            if (this.f4205i != (c10 < i10)) {
                i12 = this.f4199c.n();
                i11 = 0;
                if (getClipToPadding()) {
                    this.f4203g.f4416g = this.f4199c.h() + i11;
                    this.f4203g.f4415f = -i12;
                } else {
                    this.f4203g.f4415f = this.f4199c.m() - i12;
                    this.f4203g.f4416g = this.f4199c.i() + i11;
                }
                l lVar2 = this.f4203g;
                lVar2.f4417h = false;
                lVar2.f4410a = true;
                if (this.f4199c.k() == 0 && this.f4199c.h() == 0) {
                    z10 = true;
                }
                lVar2.f4418i = z10;
            }
            i11 = this.f4199c.n();
        }
        i12 = 0;
        if (getClipToPadding()) {
        }
        l lVar22 = this.f4203g;
        lVar22.f4417h = false;
        lVar22.f4410a = true;
        if (this.f4199c.k() == 0) {
            z10 = true;
        }
        lVar22.f4418i = z10;
    }

    private void f0(f fVar, int i10, int i11) {
        int j10 = fVar.j();
        if (i10 == -1) {
            if (fVar.o() + j10 > i11) {
                return;
            }
        } else if (fVar.k() - j10 < i11) {
            return;
        }
        this.f4206j.set(fVar.f4251e, false);
    }

    private void g(View view) {
        for (int i10 = this.f4197a - 1; i10 >= 0; i10--) {
            this.f4198b[i10].a(view);
        }
    }

    private int g0(int i10, int i11, int i12) {
        if (i11 == 0 && i12 == 0) {
            return i10;
        }
        int mode = View.MeasureSpec.getMode(i10);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - i11) - i12), mode) : i10;
    }

    private void h(b bVar) {
        boolean z10;
        e eVar = this.f4213q;
        int i10 = eVar.f4239c;
        if (i10 > 0) {
            if (i10 == this.f4197a) {
                for (int i11 = 0; i11 < this.f4197a; i11++) {
                    this.f4198b[i11].e();
                    e eVar2 = this.f4213q;
                    int i12 = eVar2.f4240d[i11];
                    if (i12 != Integer.MIN_VALUE) {
                        i12 += eVar2.f4245i ? this.f4199c.i() : this.f4199c.m();
                    }
                    this.f4198b[i11].v(i12);
                }
            } else {
                eVar.b();
                e eVar3 = this.f4213q;
                eVar3.f4237a = eVar3.f4238b;
            }
        }
        e eVar4 = this.f4213q;
        this.f4212p = eVar4.f4246j;
        setReverseLayout(eVar4.f4244h);
        W();
        e eVar5 = this.f4213q;
        int i13 = eVar5.f4237a;
        if (i13 != -1) {
            this.f4207k = i13;
            z10 = eVar5.f4245i;
        } else {
            z10 = this.f4205i;
        }
        bVar.f4224c = z10;
        if (eVar5.f4241e > 1) {
            d dVar = this.f4209m;
            dVar.f4231a = eVar5.f4242f;
            dVar.f4232b = eVar5.f4243g;
        }
    }

    private void k(View view, c cVar, l lVar) {
        if (lVar.f4414e == 1) {
            if (cVar.f4230f) {
                g(view);
                return;
            } else {
                cVar.f4229e.a(view);
                return;
            }
        }
        if (cVar.f4230f) {
            R(view);
        } else {
            cVar.f4229e.u(view);
        }
    }

    private int l(int i10) {
        if (getChildCount() == 0) {
            return this.f4205i ? 1 : -1;
        }
        return (i10 < C()) != this.f4205i ? -1 : 1;
    }

    private boolean n(f fVar) {
        if (this.f4205i) {
            if (fVar.k() < this.f4199c.i()) {
                ArrayList arrayList = fVar.f4247a;
                return !fVar.n((View) arrayList.get(arrayList.size() - 1)).f4230f;
            }
        } else if (fVar.o() > this.f4199c.m()) {
            return !fVar.n((View) fVar.f4247a.get(0)).f4230f;
        }
        return false;
    }

    private int o(RecyclerView.a0 a0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        return v.a(a0Var, this.f4199c, x(!this.f4218v), w(!this.f4218v), this, this.f4218v);
    }

    private int p(RecyclerView.a0 a0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        return v.b(a0Var, this.f4199c, x(!this.f4218v), w(!this.f4218v), this, this.f4218v, this.f4205i);
    }

    private int q(RecyclerView.a0 a0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        return v.c(a0Var, this.f4199c, x(!this.f4218v), w(!this.f4218v), this, this.f4218v);
    }

    private d.a r(int i10) {
        d.a aVar = new d.a();
        aVar.f4235c = new int[this.f4197a];
        for (int i11 = 0; i11 < this.f4197a; i11++) {
            aVar.f4235c[i11] = i10 - this.f4198b[i11].l(i10);
        }
        return aVar;
    }

    private d.a s(int i10) {
        d.a aVar = new d.a();
        aVar.f4235c = new int[this.f4197a];
        for (int i11 = 0; i11 < this.f4197a; i11++) {
            aVar.f4235c[i11] = this.f4198b[i11].p(i10) - i10;
        }
        return aVar;
    }

    private void t() {
        this.f4199c = r.b(this, this.f4201e);
        this.f4200d = r.b(this, 1 - this.f4201e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    private int u(RecyclerView.v vVar, l lVar, RecyclerView.a0 a0Var) {
        int i10;
        f fVar;
        int e10;
        int i11;
        int i12;
        int e11;
        RecyclerView.o oVar;
        View view;
        int i13;
        int i14;
        ?? r92 = 0;
        this.f4206j.set(0, this.f4197a, true);
        if (this.f4203g.f4418i) {
            i10 = lVar.f4414e == 1 ? Api.BaseClientBuilder.API_PRIORITY_OTHER : Integer.MIN_VALUE;
        } else {
            i10 = lVar.f4414e == 1 ? lVar.f4416g + lVar.f4411b : lVar.f4415f - lVar.f4411b;
        }
        Z(lVar.f4414e, i10);
        int i15 = this.f4205i ? this.f4199c.i() : this.f4199c.m();
        boolean z10 = false;
        while (lVar.a(a0Var) && (this.f4203g.f4418i || !this.f4206j.isEmpty())) {
            View b10 = lVar.b(vVar);
            c cVar = (c) b10.getLayoutParams();
            int a10 = cVar.a();
            int g10 = this.f4209m.g(a10);
            boolean z11 = g10 == -1;
            if (z11) {
                fVar = cVar.f4230f ? this.f4198b[r92] : I(lVar);
                this.f4209m.n(a10, fVar);
            } else {
                fVar = this.f4198b[g10];
            }
            f fVar2 = fVar;
            cVar.f4229e = fVar2;
            if (lVar.f4414e == 1) {
                addView(b10);
            } else {
                addView(b10, r92);
            }
            N(b10, cVar, r92);
            if (lVar.f4414e == 1) {
                int E = cVar.f4230f ? E(i15) : fVar2.l(i15);
                int e12 = this.f4199c.e(b10) + E;
                if (z11 && cVar.f4230f) {
                    d.a r10 = r(E);
                    r10.f4234b = -1;
                    r10.f4233a = a10;
                    this.f4209m.a(r10);
                }
                i11 = e12;
                e10 = E;
            } else {
                int H = cVar.f4230f ? H(i15) : fVar2.p(i15);
                e10 = H - this.f4199c.e(b10);
                if (z11 && cVar.f4230f) {
                    d.a s10 = s(H);
                    s10.f4234b = 1;
                    s10.f4233a = a10;
                    this.f4209m.a(s10);
                }
                i11 = H;
            }
            if (cVar.f4230f && lVar.f4413d == -1) {
                if (!z11) {
                    if (!(lVar.f4414e == 1 ? i() : j())) {
                        d.a f10 = this.f4209m.f(a10);
                        if (f10 != null) {
                            f10.f4236d = true;
                        }
                    }
                }
                this.f4217u = true;
            }
            k(b10, cVar, lVar);
            if (isLayoutRTL() && this.f4201e == 1) {
                int i16 = cVar.f4230f ? this.f4200d.i() : this.f4200d.i() - (((this.f4197a - 1) - fVar2.f4251e) * this.f4202f);
                e11 = i16;
                i12 = i16 - this.f4200d.e(b10);
            } else {
                int m10 = cVar.f4230f ? this.f4200d.m() : (fVar2.f4251e * this.f4202f) + this.f4200d.m();
                i12 = m10;
                e11 = this.f4200d.e(b10) + m10;
            }
            if (this.f4201e == 1) {
                oVar = this;
                view = b10;
                i13 = i12;
                i12 = e10;
                i14 = e11;
            } else {
                oVar = this;
                view = b10;
                i13 = e10;
                i14 = i11;
                i11 = e11;
            }
            oVar.layoutDecoratedWithMargins(view, i13, i12, i14, i11);
            if (cVar.f4230f) {
                Z(this.f4203g.f4414e, i10);
            } else {
                f0(fVar2, this.f4203g.f4414e, i10);
            }
            S(vVar, this.f4203g);
            if (this.f4203g.f4417h && b10.hasFocusable()) {
                if (cVar.f4230f) {
                    this.f4206j.clear();
                } else {
                    this.f4206j.set(fVar2.f4251e, false);
                    z10 = true;
                    r92 = 0;
                }
            }
            z10 = true;
            r92 = 0;
        }
        if (!z10) {
            S(vVar, this.f4203g);
        }
        int m11 = this.f4203g.f4414e == -1 ? this.f4199c.m() - H(this.f4199c.m()) : E(this.f4199c.i()) - this.f4199c.i();
        if (m11 > 0) {
            return Math.min(lVar.f4411b, m11);
        }
        return 0;
    }

    private int v(int i10) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            int position = getPosition(getChildAt(i11));
            if (position >= 0 && position < i10) {
                return position;
            }
        }
        return 0;
    }

    private int z(int i10) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            int position = getPosition(getChildAt(childCount));
            if (position >= 0 && position < i10) {
                return position;
            }
        }
        return 0;
    }

    int C() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    int D() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    View K() {
        int i10;
        int childCount = getChildCount();
        int i11 = childCount - 1;
        BitSet bitSet = new BitSet(this.f4197a);
        bitSet.set(0, this.f4197a, true);
        char c10 = (this.f4201e == 1 && isLayoutRTL()) ? (char) 1 : (char) 65535;
        if (this.f4205i) {
            childCount = -1;
        } else {
            i11 = 0;
        }
        int i12 = i11 < childCount ? 1 : -1;
        while (i11 != childCount) {
            View childAt = getChildAt(i11);
            c cVar = (c) childAt.getLayoutParams();
            if (bitSet.get(cVar.f4229e.f4251e)) {
                if (n(cVar.f4229e)) {
                    return childAt;
                }
                bitSet.clear(cVar.f4229e.f4251e);
            }
            if (!cVar.f4230f && (i10 = i11 + i12) != childCount) {
                View childAt2 = getChildAt(i10);
                if (this.f4205i) {
                    int d10 = this.f4199c.d(childAt);
                    int d11 = this.f4199c.d(childAt2);
                    if (d10 < d11) {
                        return childAt;
                    }
                    if (d10 != d11) {
                        continue;
                    }
                    if ((cVar.f4229e.f4251e - ((c) childAt2.getLayoutParams()).f4229e.f4251e >= 0) == (c10 >= 0)) {
                        return childAt;
                    }
                } else {
                    int g10 = this.f4199c.g(childAt);
                    int g11 = this.f4199c.g(childAt2);
                    if (g10 > g11) {
                        return childAt;
                    }
                    if (g10 != g11) {
                        continue;
                    }
                    if ((cVar.f4229e.f4251e - ((c) childAt2.getLayoutParams()).f4229e.f4251e >= 0) == (c10 >= 0)) {
                    }
                }
            }
            i11 += i12;
        }
        return null;
    }

    public void L() {
        this.f4209m.b();
        requestLayout();
    }

    void Q(int i10, RecyclerView.a0 a0Var) {
        int C;
        int i11;
        if (i10 > 0) {
            C = D();
            i11 = 1;
        } else {
            C = C();
            i11 = -1;
        }
        this.f4203g.f4410a = true;
        d0(C, a0Var);
        X(i11);
        l lVar = this.f4203g;
        lVar.f4412c = C + lVar.f4413d;
        lVar.f4411b = Math.abs(i10);
    }

    public void Y(int i10) {
        assertNotInLayoutOrScroll(null);
        if (i10 != this.f4197a) {
            L();
            this.f4197a = i10;
            this.f4206j = new BitSet(this.f4197a);
            this.f4198b = new f[this.f4197a];
            for (int i11 = 0; i11 < this.f4197a; i11++) {
                this.f4198b[i11] = new f(i11);
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void assertNotInLayoutOrScroll(String str) {
        if (this.f4213q == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    boolean b0(RecyclerView.a0 a0Var, b bVar) {
        int i10;
        int m10;
        int g10;
        if (!a0Var.e() && (i10 = this.f4207k) != -1) {
            if (i10 >= 0 && i10 < a0Var.b()) {
                e eVar = this.f4213q;
                if (eVar == null || eVar.f4237a == -1 || eVar.f4239c < 1) {
                    View findViewByPosition = findViewByPosition(this.f4207k);
                    if (findViewByPosition != null) {
                        bVar.f4222a = this.f4205i ? D() : C();
                        if (this.f4208l != Integer.MIN_VALUE) {
                            if (bVar.f4224c) {
                                m10 = this.f4199c.i() - this.f4208l;
                                g10 = this.f4199c.d(findViewByPosition);
                            } else {
                                m10 = this.f4199c.m() + this.f4208l;
                                g10 = this.f4199c.g(findViewByPosition);
                            }
                            bVar.f4223b = m10 - g10;
                            return true;
                        }
                        if (this.f4199c.e(findViewByPosition) > this.f4199c.n()) {
                            bVar.f4223b = bVar.f4224c ? this.f4199c.i() : this.f4199c.m();
                            return true;
                        }
                        int g11 = this.f4199c.g(findViewByPosition) - this.f4199c.m();
                        if (g11 < 0) {
                            bVar.f4223b = -g11;
                            return true;
                        }
                        int i11 = this.f4199c.i() - this.f4199c.d(findViewByPosition);
                        if (i11 < 0) {
                            bVar.f4223b = i11;
                            return true;
                        }
                        bVar.f4223b = Integer.MIN_VALUE;
                    } else {
                        int i12 = this.f4207k;
                        bVar.f4222a = i12;
                        int i13 = this.f4208l;
                        if (i13 == Integer.MIN_VALUE) {
                            bVar.f4224c = l(i12) == 1;
                            bVar.a();
                        } else {
                            bVar.b(i13);
                        }
                        bVar.f4225d = true;
                    }
                } else {
                    bVar.f4223b = Integer.MIN_VALUE;
                    bVar.f4222a = this.f4207k;
                }
                return true;
            }
            this.f4207k = -1;
            this.f4208l = Integer.MIN_VALUE;
        }
        return false;
    }

    void c0(RecyclerView.a0 a0Var, b bVar) {
        if (b0(a0Var, bVar) || a0(a0Var, bVar)) {
            return;
        }
        bVar.a();
        bVar.f4222a = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean canScrollHorizontally() {
        return this.f4201e == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean canScrollVertically() {
        return this.f4201e == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean checkLayoutParams(RecyclerView.p pVar) {
        return pVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void collectAdjacentPrefetchPositions(int i10, int i11, RecyclerView.a0 a0Var, RecyclerView.o.c cVar) {
        int l10;
        int i12;
        if (this.f4201e != 0) {
            i10 = i11;
        }
        if (getChildCount() == 0 || i10 == 0) {
            return;
        }
        Q(i10, a0Var);
        int[] iArr = this.f4219w;
        if (iArr == null || iArr.length < this.f4197a) {
            this.f4219w = new int[this.f4197a];
        }
        int i13 = 0;
        for (int i14 = 0; i14 < this.f4197a; i14++) {
            l lVar = this.f4203g;
            if (lVar.f4413d == -1) {
                l10 = lVar.f4415f;
                i12 = this.f4198b[i14].p(l10);
            } else {
                l10 = this.f4198b[i14].l(lVar.f4416g);
                i12 = this.f4203g.f4416g;
            }
            int i15 = l10 - i12;
            if (i15 >= 0) {
                this.f4219w[i13] = i15;
                i13++;
            }
        }
        Arrays.sort(this.f4219w, 0, i13);
        for (int i16 = 0; i16 < i13 && this.f4203g.a(a0Var); i16++) {
            cVar.a(this.f4203g.f4412c, this.f4219w[i16]);
            l lVar2 = this.f4203g;
            lVar2.f4412c += lVar2.f4413d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeHorizontalScrollExtent(RecyclerView.a0 a0Var) {
        return o(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeHorizontalScrollOffset(RecyclerView.a0 a0Var) {
        return p(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeHorizontalScrollRange(RecyclerView.a0 a0Var) {
        return q(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public PointF computeScrollVectorForPosition(int i10) {
        int l10 = l(i10);
        PointF pointF = new PointF();
        if (l10 == 0) {
            return null;
        }
        if (this.f4201e == 0) {
            pointF.x = l10;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = l10;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeVerticalScrollExtent(RecyclerView.a0 a0Var) {
        return o(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeVerticalScrollOffset(RecyclerView.a0 a0Var) {
        return p(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeVerticalScrollRange(RecyclerView.a0 a0Var) {
        return q(a0Var);
    }

    void e0(int i10) {
        this.f4202f = i10 / this.f4197a;
        this.f4214r = View.MeasureSpec.makeMeasureSpec(i10, this.f4200d.k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p generateDefaultLayoutParams() {
        return this.f4201e == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int getColumnCountForAccessibility(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return this.f4201e == 1 ? this.f4197a : super.getColumnCountForAccessibility(vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int getRowCountForAccessibility(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return this.f4201e == 0 ? this.f4197a : super.getRowCountForAccessibility(vVar, a0Var);
    }

    boolean i() {
        int l10 = this.f4198b[0].l(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f4197a; i10++) {
            if (this.f4198b[i10].l(Integer.MIN_VALUE) != l10) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean isAutoMeasureEnabled() {
        return this.f4210n != 0;
    }

    boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    boolean j() {
        int p10 = this.f4198b[0].p(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f4197a; i10++) {
            if (this.f4198b[i10].p(Integer.MIN_VALUE) != p10) {
                return false;
            }
        }
        return true;
    }

    boolean m() {
        int C;
        int D;
        if (getChildCount() == 0 || this.f4210n == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.f4205i) {
            C = D();
            D = C();
        } else {
            C = C();
            D = D();
        }
        if (C == 0 && K() != null) {
            this.f4209m.b();
        } else {
            if (!this.f4217u) {
                return false;
            }
            int i10 = this.f4205i ? -1 : 1;
            int i11 = D + 1;
            d.a e10 = this.f4209m.e(C, i11, i10, true);
            if (e10 == null) {
                this.f4217u = false;
                this.f4209m.d(i11);
                return false;
            }
            d.a e11 = this.f4209m.e(C, e10.f4233a, i10 * (-1), true);
            if (e11 == null) {
                this.f4209m.d(e10.f4233a);
            } else {
                this.f4209m.d(e11.f4233a + 1);
            }
        }
        requestSimpleAnimationsInNextLayout();
        requestLayout();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void offsetChildrenHorizontal(int i10) {
        super.offsetChildrenHorizontal(i10);
        for (int i11 = 0; i11 < this.f4197a; i11++) {
            this.f4198b[i11].r(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void offsetChildrenVertical(int i10) {
        super.offsetChildrenVertical(i10);
        for (int i11 = 0; i11 < this.f4197a; i11++) {
            this.f4198b[i11].r(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.v vVar) {
        super.onDetachedFromWindow(recyclerView, vVar);
        removeCallbacks(this.f4220x);
        for (int i10 = 0; i10 < this.f4197a; i10++) {
            this.f4198b[i10].e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View onFocusSearchFailed(View view, int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        View findContainingItemView;
        View m10;
        if (getChildCount() == 0 || (findContainingItemView = findContainingItemView(view)) == null) {
            return null;
        }
        W();
        int convertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i10);
        if (convertFocusDirectionToLayoutDirection == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) findContainingItemView.getLayoutParams();
        boolean z10 = cVar.f4230f;
        f fVar = cVar.f4229e;
        int D = convertFocusDirectionToLayoutDirection == 1 ? D() : C();
        d0(D, a0Var);
        X(convertFocusDirectionToLayoutDirection);
        l lVar = this.f4203g;
        lVar.f4412c = lVar.f4413d + D;
        lVar.f4411b = (int) (this.f4199c.n() * 0.33333334f);
        l lVar2 = this.f4203g;
        lVar2.f4417h = true;
        lVar2.f4410a = false;
        u(vVar, lVar2, a0Var);
        this.f4211o = this.f4205i;
        if (!z10 && (m10 = fVar.m(D, convertFocusDirectionToLayoutDirection)) != null && m10 != findContainingItemView) {
            return m10;
        }
        if (P(convertFocusDirectionToLayoutDirection)) {
            for (int i11 = this.f4197a - 1; i11 >= 0; i11--) {
                View m11 = this.f4198b[i11].m(D, convertFocusDirectionToLayoutDirection);
                if (m11 != null && m11 != findContainingItemView) {
                    return m11;
                }
            }
        } else {
            for (int i12 = 0; i12 < this.f4197a; i12++) {
                View m12 = this.f4198b[i12].m(D, convertFocusDirectionToLayoutDirection);
                if (m12 != null && m12 != findContainingItemView) {
                    return m12;
                }
            }
        }
        boolean z11 = (this.f4204h ^ true) == (convertFocusDirectionToLayoutDirection == -1);
        if (!z10) {
            View findViewByPosition = findViewByPosition(z11 ? fVar.f() : fVar.g());
            if (findViewByPosition != null && findViewByPosition != findContainingItemView) {
                return findViewByPosition;
            }
        }
        if (P(convertFocusDirectionToLayoutDirection)) {
            for (int i13 = this.f4197a - 1; i13 >= 0; i13--) {
                if (i13 != fVar.f4251e) {
                    f[] fVarArr = this.f4198b;
                    View findViewByPosition2 = findViewByPosition(z11 ? fVarArr[i13].f() : fVarArr[i13].g());
                    if (findViewByPosition2 != null && findViewByPosition2 != findContainingItemView) {
                        return findViewByPosition2;
                    }
                }
            }
        } else {
            for (int i14 = 0; i14 < this.f4197a; i14++) {
                f[] fVarArr2 = this.f4198b;
                View findViewByPosition3 = findViewByPosition(z11 ? fVarArr2[i14].f() : fVarArr2[i14].g());
                if (findViewByPosition3 != null && findViewByPosition3 != findContainingItemView) {
                    return findViewByPosition3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View x10 = x(false);
            View w10 = w(false);
            if (x10 == null || w10 == null) {
                return;
            }
            int position = getPosition(x10);
            int position2 = getPosition(w10);
            if (position < position2) {
                accessibilityEvent.setFromIndex(position);
                accessibilityEvent.setToIndex(position2);
            } else {
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.v vVar, RecyclerView.a0 a0Var, View view, g0 g0Var) {
        int i10;
        int i11;
        int e10;
        int i12;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, g0Var);
            return;
        }
        c cVar = (c) layoutParams;
        if (this.f4201e == 0) {
            i10 = cVar.e();
            i11 = cVar.f4230f ? this.f4197a : 1;
            e10 = -1;
            i12 = -1;
        } else {
            i10 = -1;
            i11 = -1;
            e10 = cVar.e();
            i12 = cVar.f4230f ? this.f4197a : 1;
        }
        g0Var.f0(g0.c.a(i10, i11, e10, i12, false, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
        J(i10, i11, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f4209m.b();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsMoved(RecyclerView recyclerView, int i10, int i11, int i12) {
        J(i10, i11, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
        J(i10, i11, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsUpdated(RecyclerView recyclerView, int i10, int i11, Object obj) {
        J(i10, i11, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onLayoutChildren(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        O(vVar, a0Var, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onLayoutCompleted(RecyclerView.a0 a0Var) {
        super.onLayoutCompleted(a0Var);
        this.f4207k = -1;
        this.f4208l = Integer.MIN_VALUE;
        this.f4213q = null;
        this.f4216t.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof e) {
            this.f4213q = (e) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable onSaveInstanceState() {
        int p10;
        int m10;
        int[] iArr;
        if (this.f4213q != null) {
            return new e(this.f4213q);
        }
        e eVar = new e();
        eVar.f4244h = this.f4204h;
        eVar.f4245i = this.f4211o;
        eVar.f4246j = this.f4212p;
        d dVar = this.f4209m;
        if (dVar == null || (iArr = dVar.f4231a) == null) {
            eVar.f4241e = 0;
        } else {
            eVar.f4242f = iArr;
            eVar.f4241e = iArr.length;
            eVar.f4243g = dVar.f4232b;
        }
        if (getChildCount() > 0) {
            eVar.f4237a = this.f4211o ? D() : C();
            eVar.f4238b = y();
            int i10 = this.f4197a;
            eVar.f4239c = i10;
            eVar.f4240d = new int[i10];
            for (int i11 = 0; i11 < this.f4197a; i11++) {
                if (this.f4211o) {
                    p10 = this.f4198b[i11].l(Integer.MIN_VALUE);
                    if (p10 != Integer.MIN_VALUE) {
                        m10 = this.f4199c.i();
                        p10 -= m10;
                        eVar.f4240d[i11] = p10;
                    } else {
                        eVar.f4240d[i11] = p10;
                    }
                } else {
                    p10 = this.f4198b[i11].p(Integer.MIN_VALUE);
                    if (p10 != Integer.MIN_VALUE) {
                        m10 = this.f4199c.m();
                        p10 -= m10;
                        eVar.f4240d[i11] = p10;
                    } else {
                        eVar.f4240d[i11] = p10;
                    }
                }
            }
        } else {
            eVar.f4237a = -1;
            eVar.f4238b = -1;
            eVar.f4239c = 0;
        }
        return eVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onScrollStateChanged(int i10) {
        if (i10 == 0) {
            m();
        }
    }

    int scrollBy(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        Q(i10, a0Var);
        int u10 = u(vVar, this.f4203g, a0Var);
        if (this.f4203g.f4411b >= u10) {
            i10 = i10 < 0 ? -u10 : u10;
        }
        this.f4199c.r(-i10);
        this.f4211o = this.f4205i;
        l lVar = this.f4203g;
        lVar.f4411b = 0;
        S(vVar, lVar);
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int scrollHorizontallyBy(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return scrollBy(i10, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void scrollToPosition(int i10) {
        e eVar = this.f4213q;
        if (eVar != null && eVar.f4237a != i10) {
            eVar.a();
        }
        this.f4207k = i10;
        this.f4208l = Integer.MIN_VALUE;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int scrollVerticallyBy(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return scrollBy(i10, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void setMeasuredDimension(Rect rect, int i10, int i11) {
        int chooseSize;
        int chooseSize2;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f4201e == 1) {
            chooseSize2 = RecyclerView.o.chooseSize(i11, rect.height() + paddingTop, getMinimumHeight());
            chooseSize = RecyclerView.o.chooseSize(i10, (this.f4202f * this.f4197a) + paddingLeft, getMinimumWidth());
        } else {
            chooseSize = RecyclerView.o.chooseSize(i10, rect.width() + paddingLeft, getMinimumWidth());
            chooseSize2 = RecyclerView.o.chooseSize(i11, (this.f4202f * this.f4197a) + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(chooseSize, chooseSize2);
    }

    public void setOrientation(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        assertNotInLayoutOrScroll(null);
        if (i10 == this.f4201e) {
            return;
        }
        this.f4201e = i10;
        r rVar = this.f4199c;
        this.f4199c = this.f4200d;
        this.f4200d = rVar;
        requestLayout();
    }

    public void setReverseLayout(boolean z10) {
        assertNotInLayoutOrScroll(null);
        e eVar = this.f4213q;
        if (eVar != null && eVar.f4244h != z10) {
            eVar.f4244h = z10;
        }
        this.f4204h = z10;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i10) {
        m mVar = new m(recyclerView.getContext());
        mVar.setTargetPosition(i10);
        startSmoothScroll(mVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean supportsPredictiveItemAnimations() {
        return this.f4213q == null;
    }

    View w(boolean z10) {
        int m10 = this.f4199c.m();
        int i10 = this.f4199c.i();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int g10 = this.f4199c.g(childAt);
            int d10 = this.f4199c.d(childAt);
            if (d10 > m10 && g10 < i10) {
                if (d10 <= i10 || !z10) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    View x(boolean z10) {
        int m10 = this.f4199c.m();
        int i10 = this.f4199c.i();
        int childCount = getChildCount();
        View view = null;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            int g10 = this.f4199c.g(childAt);
            if (this.f4199c.d(childAt) > m10 && g10 < i10) {
                if (g10 >= m10 || !z10) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    int y() {
        View w10 = this.f4205i ? w(true) : x(true);
        if (w10 == null) {
            return -1;
        }
        return getPosition(w10);
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        RecyclerView.o.d properties = RecyclerView.o.getProperties(context, attributeSet, i10, i11);
        setOrientation(properties.f4166a);
        Y(properties.f4167b);
        setReverseLayout(properties.f4168c);
        this.f4203g = new l();
        t();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }
}
