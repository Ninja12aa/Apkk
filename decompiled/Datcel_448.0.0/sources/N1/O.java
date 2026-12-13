package N1;

import U.C0276a;
import U.C0277b;
import android.os.Trace;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f4456a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f4457b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f4458c;

    /* renamed from: d, reason: collision with root package name */
    public final List f4459d;

    /* renamed from: e, reason: collision with root package name */
    public int f4460e;

    /* renamed from: f, reason: collision with root package name */
    public int f4461f;

    /* renamed from: g, reason: collision with root package name */
    public N f4462g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f4463h;

    public O(RecyclerView recyclerView) {
        this.f4463h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f4456a = arrayList;
        this.f4457b = null;
        this.f4458c = new ArrayList();
        this.f4459d = Collections.unmodifiableList(arrayList);
        this.f4460e = 2;
        this.f4461f = 2;
    }

    public final void a(X x8, boolean z8) {
        RecyclerView.j(x8);
        RecyclerView recyclerView = this.f4463h;
        Z z9 = recyclerView.f9261w0;
        if (z9 != null) {
            Y y8 = z9.f4511e;
            View view = x8.f4492a;
            U.L.m(view, y8 != null ? (C0277b) y8.f4509e.remove(view) : null);
        }
        if (z8 && recyclerView.f9250p0 != null) {
            recyclerView.f9239f.d0(x8);
        }
        x8.f4507r = null;
        N c3 = c();
        c3.getClass();
        int i9 = x8.f4497f;
        ArrayList arrayList = c3.a(i9).f4450a;
        if (((M) c3.f4454a.get(i9)).f4451b <= arrayList.size()) {
            return;
        }
        x8.m();
        arrayList.add(x8);
    }

    public final int b(int i9) {
        RecyclerView recyclerView = this.f4463h;
        if (i9 >= 0 && i9 < recyclerView.f9250p0.b()) {
            return !recyclerView.f9250p0.f4478g ? i9 : recyclerView.f9236d.m(i9, 0);
        }
        StringBuilder k2 = U4.e.k("invalid position ", i9, ". State item count is ");
        k2.append(recyclerView.f9250p0.b());
        k2.append(recyclerView.y());
        throw new IndexOutOfBoundsException(k2.toString());
    }

    public final N c() {
        if (this.f4462g == null) {
            N n2 = new N();
            n2.f4454a = new SparseArray();
            n2.f4455b = 0;
            this.f4462g = n2;
        }
        return this.f4462g;
    }

    public final void d() {
        ArrayList arrayList = this.f4458c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            e(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.f9200F0;
        C0152m c0152m = this.f4463h.f9249o0;
        int[] iArr2 = c0152m.f4630a;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        c0152m.f4633d = 0;
    }

    public final void e(int i9) {
        ArrayList arrayList = this.f4458c;
        a((X) arrayList.get(i9), true);
        arrayList.remove(i9);
    }

    public final void f(View view) {
        X I8 = RecyclerView.I(view);
        boolean j9 = I8.j();
        RecyclerView recyclerView = this.f4463h;
        if (j9) {
            recyclerView.removeDetachedView(view, false);
        }
        if (I8.i()) {
            I8.f4503n.j(I8);
        } else if (I8.p()) {
            I8.f4501j &= -33;
        }
        g(I8);
        if (recyclerView.f9227U == null || I8.g()) {
            return;
        }
        recyclerView.f9227U.d(I8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0090, code lost:
    
        r5 = r5 - 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(X x8) {
        boolean z8;
        boolean z9;
        boolean i9 = x8.i();
        boolean z10 = true;
        RecyclerView recyclerView = this.f4463h;
        View view = x8.f4492a;
        if (i9 || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(x8.i());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.y());
            throw new IllegalArgumentException(sb.toString());
        }
        if (x8.j()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + x8 + recyclerView.y());
        }
        if (x8.o()) {
            throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + recyclerView.y());
        }
        if ((x8.f4501j & 16) == 0) {
            WeakHashMap weakHashMap = U.L.f6624a;
            if (view.hasTransientState()) {
                z8 = true;
                B b9 = recyclerView.f9262x;
                if (x8.g()) {
                    z10 = false;
                } else {
                    if (this.f4461f <= 0 || (x8.f4501j & 526) != 0) {
                        z9 = false;
                    } else {
                        ArrayList arrayList = this.f4458c;
                        int size = arrayList.size();
                        if (size >= this.f4461f && size > 0) {
                            e(0);
                            size--;
                        }
                        int[] iArr = RecyclerView.f9200F0;
                        if (size > 0) {
                            C0152m c0152m = recyclerView.f9249o0;
                            int i10 = x8.f4494c;
                            if (c0152m.f4630a != null) {
                                int i11 = c0152m.f4633d * 2;
                                for (int i12 = 0; i12 < i11; i12 += 2) {
                                    if (c0152m.f4630a[i12] == i10) {
                                        break;
                                    }
                                }
                            }
                            int i13 = size - 1;
                            loop1: while (i13 >= 0) {
                                int i14 = ((X) arrayList.get(i13)).f4494c;
                                C0152m c0152m2 = recyclerView.f9249o0;
                                if (c0152m2.f4630a == null) {
                                    break;
                                }
                                int i15 = c0152m2.f4633d * 2;
                                for (int i16 = 0; i16 < i15; i16 += 2) {
                                    if (c0152m2.f4630a[i16] == i14) {
                                        break;
                                    }
                                }
                                break loop1;
                            }
                            size = i13 + 1;
                        }
                        arrayList.add(size, x8);
                        z9 = true;
                    }
                    if (z9) {
                        z10 = false;
                    } else {
                        a(x8, true);
                    }
                    r1 = z9;
                }
                recyclerView.f9239f.d0(x8);
                if (r1 && !z10 && z8) {
                    x8.f4507r = null;
                    return;
                }
                return;
            }
        }
        z8 = false;
        B b92 = recyclerView.f9262x;
        if (x8.g()) {
        }
        recyclerView.f9239f.d0(x8);
        if (r1) {
        }
    }

    public final void h(View view) {
        F f9;
        X I8 = RecyclerView.I(view);
        boolean z8 = (I8.f4501j & 12) != 0;
        RecyclerView recyclerView = this.f4463h;
        if (!z8 && I8.k() && (f9 = recyclerView.f9227U) != null) {
            C0147h c0147h = (C0147h) f9;
            if (I8.c().isEmpty() && c0147h.f4582g && !I8.f()) {
                if (this.f4457b == null) {
                    this.f4457b = new ArrayList();
                }
                I8.f4503n = this;
                I8.f4504o = true;
                this.f4457b.add(I8);
                return;
            }
        }
        if (I8.f() && !I8.h() && !recyclerView.f9262x.f4422b) {
            throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + recyclerView.y());
        }
        I8.f4503n = this;
        I8.f4504o = false;
        this.f4456a.add(I8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:234:0x0420, code lost:
    
        if (r12.f() == false) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0448, code lost:
    
        if ((r13 + r9) >= r30) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01d2, code lost:
    
        if (r15.f4497f != 0) goto L110;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0146  */
    /* JADX WARN: Type inference failed for: r3v13, types: [U.b] */
    /* JADX WARN: Type inference failed for: r9v5, types: [U.b] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final X i(int i9, long j9) {
        boolean z8;
        X x8;
        Y y8;
        long j10;
        boolean z9;
        ViewGroup.LayoutParams layoutParams;
        J j11;
        X x9;
        X x10;
        View view;
        X x11;
        int F5;
        boolean z10;
        int size;
        int m;
        RecyclerView recyclerView = this.f4463h;
        if (i9 < 0 || i9 >= recyclerView.f9250p0.b()) {
            StringBuilder o8 = B2.v.o("Invalid item position ", i9, "(", i9, "). Item count:");
            o8.append(recyclerView.f9250p0.b());
            o8.append(recyclerView.y());
            throw new IndexOutOfBoundsException(o8.toString());
        }
        U u6 = recyclerView.f9250p0;
        if (u6.f4478g) {
            ArrayList arrayList = this.f4457b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                int i10 = 0;
                while (true) {
                    if (i10 < size) {
                        x8 = (X) this.f4457b.get(i10);
                        if (!x8.p() && x8.b() == i9) {
                            x8.a(32);
                            break;
                        }
                        i10++;
                    } else if (recyclerView.f9262x.f4422b && (m = recyclerView.f9236d.m(i9, 0)) > 0 && m < recyclerView.f9262x.a()) {
                        long b9 = recyclerView.f9262x.b(m);
                        for (int i11 = 0; i11 < size; i11++) {
                            X x12 = (X) this.f4457b.get(i11);
                            if (!x12.p() && x12.f4496e == b9) {
                                x12.a(32);
                                x8 = x12;
                                break;
                            }
                        }
                    }
                }
                z8 = x8 == null;
            }
            x8 = null;
            if (x8 == null) {
            }
        } else {
            z8 = false;
            x8 = null;
        }
        ArrayList arrayList2 = this.f4458c;
        ArrayList arrayList3 = this.f4456a;
        if (x8 == null) {
            int size2 = arrayList3.size();
            for (int i12 = 0; i12 < size2; i12++) {
                X x13 = (X) arrayList3.get(i12);
                if (!x13.p() && x13.b() == i9 && !x13.f() && (u6.f4478g || !x13.h())) {
                    x13.a(32);
                    x11 = x13;
                    break;
                }
            }
            ArrayList arrayList4 = (ArrayList) recyclerView.f9237e.f16023d;
            int size3 = arrayList4.size();
            int i13 = 0;
            while (true) {
                if (i13 >= size3) {
                    view = null;
                    break;
                }
                View view2 = (View) arrayList4.get(i13);
                X I8 = RecyclerView.I(view2);
                if (I8.b() == i9 && !I8.f() && !I8.h()) {
                    view = view2;
                    break;
                }
                i13++;
            }
            if (view == null) {
                int size4 = arrayList2.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size4) {
                        x11 = null;
                        break;
                    }
                    x11 = (X) arrayList2.get(i14);
                    if (!x11.f() && x11.b() == i9 && !x11.d()) {
                        arrayList2.remove(i14);
                        break;
                    }
                    i14++;
                }
            } else {
                X I9 = RecyclerView.I(view);
                s3.k kVar = recyclerView.f9237e;
                int indexOfChild = ((RecyclerView) ((E0.x) kVar.f16021b).f2012b).indexOfChild(view);
                if (indexOfChild < 0) {
                    throw new IllegalArgumentException("view is not a child, cannot hide " + view);
                }
                F0.l lVar = (F0.l) kVar.f16022c;
                if (!lVar.I(indexOfChild)) {
                    throw new RuntimeException("trying to unhide a view that was not hidden" + view);
                }
                lVar.E(indexOfChild);
                kVar.W(view);
                s3.k kVar2 = recyclerView.f9237e;
                int indexOfChild2 = ((RecyclerView) ((E0.x) kVar2.f16021b).f2012b).indexOfChild(view);
                if (indexOfChild2 != -1) {
                    F0.l lVar2 = (F0.l) kVar2.f16022c;
                    if (!lVar2.I(indexOfChild2)) {
                        F5 = indexOfChild2 - lVar2.F(indexOfChild2);
                        if (F5 != -1) {
                            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + I9 + recyclerView.y());
                        }
                        recyclerView.f9237e.v(F5);
                        h(view);
                        I9.a(8224);
                        x11 = I9;
                    }
                }
                F5 = -1;
                if (F5 != -1) {
                }
            }
            if (x11 != null) {
                if (x11.h()) {
                    z10 = u6.f4478g;
                } else {
                    int i15 = x11.f4494c;
                    if (i15 < 0 || i15 >= recyclerView.f9262x.a()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + x11 + recyclerView.y());
                    }
                    if (!u6.f4478g) {
                        recyclerView.f9262x.getClass();
                    }
                    B b10 = recyclerView.f9262x;
                    if (!b10.f4422b || x11.f4496e == b10.b(x11.f4494c)) {
                        z10 = true;
                    }
                    z10 = false;
                }
                if (z10) {
                    z8 = true;
                } else {
                    x11.a(4);
                    if (x11.i()) {
                        recyclerView.removeDetachedView(x11.f4492a, false);
                        x11.f4503n.j(x11);
                    } else if (x11.p()) {
                        x11.f4501j &= -33;
                    }
                    g(x11);
                    x8 = null;
                }
            }
            x8 = x11;
        }
        if (x8 == null) {
            int m2 = recyclerView.f9236d.m(i9, 0);
            if (m2 < 0 || m2 >= recyclerView.f9262x.a()) {
                StringBuilder o9 = B2.v.o("Inconsistency detected. Invalid item position ", i9, "(offset:", m2, ").state:");
                o9.append(u6.b());
                o9.append(recyclerView.y());
                throw new IndexOutOfBoundsException(o9.toString());
            }
            recyclerView.f9262x.getClass();
            B b11 = recyclerView.f9262x;
            if (b11.f4422b) {
                long b12 = b11.b(m2);
                int size5 = arrayList3.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        X x14 = (X) arrayList3.get(size5);
                        j10 = 3;
                        if (x14.f4496e == b12 && !x14.p()) {
                            if (x14.f4497f == 0) {
                                x14.a(32);
                                if (x14.h() && !u6.f4478g) {
                                    x14.f4501j = (x14.f4501j & (-15)) | 2;
                                }
                                x10 = x14;
                            } else {
                                arrayList3.remove(size5);
                                View view3 = x14.f4492a;
                                recyclerView.removeDetachedView(view3, false);
                                X I10 = RecyclerView.I(view3);
                                I10.f4503n = null;
                                I10.f4504o = false;
                                I10.f4501j &= -33;
                                g(I10);
                            }
                        }
                        size5--;
                    } else {
                        j10 = 3;
                        int size6 = arrayList2.size() - 1;
                        while (true) {
                            if (size6 < 0) {
                                break;
                            }
                            x10 = (X) arrayList2.get(size6);
                            if (x10.f4496e != b12 || x10.d()) {
                                size6--;
                            } else if (x10.f4497f == 0) {
                                arrayList2.remove(size6);
                            } else {
                                e(size6);
                            }
                        }
                        x10 = null;
                    }
                }
                if (x10 != null) {
                    x10.f4494c = m2;
                    z8 = true;
                }
                x8 = x10;
            } else {
                j10 = 3;
            }
            if (x8 == null) {
                M m8 = (M) c().f4454a.get(0);
                if (m8 != null) {
                    ArrayList arrayList5 = m8.f4450a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((X) arrayList5.get(size7)).d()) {
                                x9 = (X) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                x9 = null;
                if (x9 != null) {
                    x9.m();
                    int[] iArr = RecyclerView.f9200F0;
                }
                x8 = x9;
            }
            if (x8 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j9 != Long.MAX_VALUE) {
                    long j12 = this.f4462g.a(0).f4452c;
                    if (!(j12 == 0 || j12 + nanoTime < j9)) {
                        return null;
                    }
                }
                y8 = null;
                B b13 = recyclerView.f9262x;
                b13.getClass();
                try {
                    int i16 = Q.f.f5375a;
                    Trace.beginSection("RV CreateView");
                    x8 = b13.d(recyclerView);
                    View view4 = x8.f4492a;
                    if (view4.getParent() != null) {
                        throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                    }
                    x8.f4497f = 0;
                    Trace.endSection();
                    int[] iArr2 = RecyclerView.f9200F0;
                    RecyclerView D8 = RecyclerView.D(view4);
                    if (D8 != null) {
                        x8.f4493b = new WeakReference(D8);
                    }
                    long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                    M a2 = this.f4462g.a(0);
                    long j13 = a2.f4452c;
                    if (j13 != 0) {
                        nanoTime2 = (nanoTime2 / 4) + ((j13 / 4) * j10);
                    }
                    a2.f4452c = nanoTime2;
                } catch (Throwable th) {
                    int i17 = Q.f.f5375a;
                    Trace.endSection();
                    throw th;
                }
            } else {
                y8 = null;
            }
        } else {
            y8 = null;
            j10 = 3;
        }
        if (z8 && !u6.f4478g) {
            int i18 = x8.f4501j;
            if ((i18 & 8192) != 0) {
                x8.f4501j = i18 & (-8193);
                if (u6.f4481j) {
                    F.b(x8);
                    F f9 = recyclerView.f9227U;
                    x8.c();
                    f9.getClass();
                    D0.j jVar = new D0.j(2);
                    jVar.b(x8);
                    recyclerView.T(x8, jVar);
                }
            }
        }
        boolean z11 = u6.f4478g;
        View view5 = x8.f4492a;
        if (!z11 || !x8.e()) {
            if (x8.e()) {
                if (!((2 & x8.f4501j) != 0)) {
                }
            }
            int m9 = recyclerView.f9236d.m(i9, 0);
            x8.f4507r = recyclerView;
            int i19 = x8.f4497f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j9 != Long.MAX_VALUE) {
                long j14 = this.f4462g.a(i19).f4453d;
                if (j14 != 0) {
                }
            }
            B b14 = recyclerView.f9262x;
            b14.getClass();
            x8.f4494c = m9;
            if (b14.f4422b) {
                x8.f4496e = b14.b(m9);
            }
            x8.f4501j = (x8.f4501j & (-520)) | 1;
            int i20 = Q.f.f5375a;
            Trace.beginSection("RV OnBindView");
            x8.c();
            b14.c(x8, m9);
            ArrayList arrayList6 = x8.f4502k;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            x8.f4501j &= -1025;
            ViewGroup.LayoutParams layoutParams2 = view5.getLayoutParams();
            if (layoutParams2 instanceof J) {
                ((J) layoutParams2).f4448c = true;
            }
            Trace.endSection();
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            M a4 = this.f4462g.a(x8.f4497f);
            long j15 = a4.f4453d;
            if (j15 != 0) {
                nanoTime4 = (nanoTime4 / 4) + ((j15 / 4) * j10);
            }
            a4.f4453d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.f9218K;
            if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                WeakHashMap weakHashMap = U.L.f6624a;
                if (view5.getImportantForAccessibility() == 0) {
                    view5.setImportantForAccessibility(1);
                }
                Z z12 = recyclerView.f9261w0;
                if (z12 != null) {
                    Y y9 = z12.f4511e;
                    if (y9 != null) {
                        View.AccessibilityDelegate d4 = U.L.d(view5);
                        if (d4 != null) {
                            y8 = d4 instanceof C0276a ? ((C0276a) d4).f6662a : new C0277b(d4);
                        }
                        if (y8 != null && y8 != y9) {
                            y9.f4509e.put(view5, y8);
                        }
                    }
                    U.L.m(view5, y9);
                }
            }
            if (u6.f4478g) {
                x8.f4498g = i9;
            }
            z9 = true;
            layoutParams = view5.getLayoutParams();
            if (layoutParams != null) {
                j11 = (J) recyclerView.generateDefaultLayoutParams();
                view5.setLayoutParams(j11);
            } else if (recyclerView.checkLayoutParams(layoutParams)) {
                j11 = (J) layoutParams;
            } else {
                j11 = (J) recyclerView.generateLayoutParams(layoutParams);
                view5.setLayoutParams(j11);
            }
            j11.f4446a = x8;
            j11.f4449d = !z8 && z9;
            return x8;
        }
        x8.f4498g = i9;
        z9 = false;
        layoutParams = view5.getLayoutParams();
        if (layoutParams != null) {
        }
        j11.f4446a = x8;
        j11.f4449d = !z8 && z9;
        return x8;
    }

    public final void j(X x8) {
        if (x8.f4504o) {
            this.f4457b.remove(x8);
        } else {
            this.f4456a.remove(x8);
        }
        x8.f4503n = null;
        x8.f4504o = false;
        x8.f4501j &= -33;
    }

    public final void k() {
        I i9 = this.f4463h.f9264y;
        this.f4461f = this.f4460e + (i9 != null ? i9.f4442j : 0);
        ArrayList arrayList = this.f4458c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f4461f; size--) {
            e(size);
        }
    }
}
