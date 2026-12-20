package androidx.recyclerview.widget;

import E0.L;
import E0.V;
import android.view.View;
import android.view.ViewGroup;
import androidx.datastore.preferences.protobuf.C1443e;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: ChildHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0198b f15761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15762b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f15763c = new ArrayList();

    /* JADX INFO: compiled from: ChildHelper.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f15764a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f15765b;

        public final void a(int i10) {
            if (i10 < 64) {
                this.f15764a &= ~(1 << i10);
                return;
            }
            a aVar = this.f15765b;
            if (aVar != null) {
                aVar.a(i10 - 64);
            }
        }

        public final int b(int i10) {
            a aVar = this.f15765b;
            if (aVar == null) {
                return i10 >= 64 ? Long.bitCount(this.f15764a) : Long.bitCount(this.f15764a & ((1 << i10) - 1));
            }
            if (i10 < 64) {
                return Long.bitCount(this.f15764a & ((1 << i10) - 1));
            }
            return Long.bitCount(this.f15764a) + aVar.b(i10 - 64);
        }

        public final void c() {
            if (this.f15765b == null) {
                this.f15765b = new a();
            }
        }

        public final boolean d(int i10) {
            if (i10 < 64) {
                return (this.f15764a & (1 << i10)) != 0;
            }
            c();
            return this.f15765b.d(i10 - 64);
        }

        public final void e(int i10, boolean z10) {
            if (i10 >= 64) {
                c();
                this.f15765b.e(i10 - 64, z10);
                return;
            }
            long j10 = this.f15764a;
            boolean z11 = (Long.MIN_VALUE & j10) != 0;
            long j11 = (1 << i10) - 1;
            this.f15764a = ((j10 & (~j11)) << 1) | (j10 & j11);
            if (z10) {
                h(i10);
            } else {
                a(i10);
            }
            if (z11 || this.f15765b != null) {
                c();
                this.f15765b.e(0, z11);
            }
        }

        public final boolean f(int i10) {
            if (i10 >= 64) {
                c();
                return this.f15765b.f(i10 - 64);
            }
            long j10 = 1 << i10;
            long j11 = this.f15764a;
            boolean z10 = (j11 & j10) != 0;
            long j12 = j11 & (~j10);
            this.f15764a = j12;
            long j13 = j10 - 1;
            this.f15764a = (j12 & j13) | Long.rotateRight((~j13) & j12, 1);
            a aVar = this.f15765b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f15765b.f(0);
            }
            return z10;
        }

        public final void g() {
            this.f15764a = 0L;
            a aVar = this.f15765b;
            if (aVar != null) {
                aVar.g();
            }
        }

        public final void h(int i10) {
            if (i10 < 64) {
                this.f15764a |= 1 << i10;
            } else {
                c();
                this.f15765b.h(i10 - 64);
            }
        }

        public final String toString() {
            if (this.f15765b == null) {
                return Long.toBinaryString(this.f15764a);
            }
            return this.f15765b.toString() + "xx" + Long.toBinaryString(this.f15764a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChildHelper.java */
    public interface InterfaceC0198b {
    }

    public b(InterfaceC0198b interfaceC0198b) {
        this.f15761a = interfaceC0198b;
    }

    public final void a(View view, int i10, boolean z10) {
        InterfaceC0198b interfaceC0198b = this.f15761a;
        int childCount = i10 < 0 ? ((r) interfaceC0198b).f15891a.getChildCount() : f(i10);
        this.f15762b.e(childCount, z10);
        if (z10) {
            i(view);
        }
        ((r) interfaceC0198b).f15891a.addView(view, childCount);
        RecyclerView.I(view);
    }

    public final void b(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        InterfaceC0198b interfaceC0198b = this.f15761a;
        int childCount = i10 < 0 ? ((r) interfaceC0198b).f15891a.getChildCount() : f(i10);
        this.f15762b.e(childCount, z10);
        if (z10) {
            i(view);
        }
        r rVar = (r) interfaceC0198b;
        rVar.getClass();
        RecyclerView.A aI = RecyclerView.I(view);
        RecyclerView recyclerView = rVar.f15891a;
        if (aI != null) {
            if (!aI.k() && !aI.p()) {
                StringBuilder sb2 = new StringBuilder("Called attach on a child which is not detached: ");
                sb2.append(aI);
                throw new IllegalArgumentException(C1443e.n(recyclerView, sb2));
            }
            aI.f15594j &= -257;
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public final void c(int i10) {
        RecyclerView.A aI;
        int iF = f(i10);
        this.f15762b.f(iF);
        RecyclerView recyclerView = ((r) this.f15761a).f15891a;
        View childAt = recyclerView.getChildAt(iF);
        if (childAt != null && (aI = RecyclerView.I(childAt)) != null) {
            if (aI.k() && !aI.p()) {
                StringBuilder sb2 = new StringBuilder("called detach on an already detached child ");
                sb2.append(aI);
                throw new IllegalArgumentException(C1443e.n(recyclerView, sb2));
            }
            aI.a(256);
        }
        recyclerView.detachViewFromParent(iF);
    }

    public final View d(int i10) {
        return ((r) this.f15761a).f15891a.getChildAt(f(i10));
    }

    public final int e() {
        return ((r) this.f15761a).f15891a.getChildCount() - this.f15763c.size();
    }

    public final int f(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int childCount = ((r) this.f15761a).f15891a.getChildCount();
        int i11 = i10;
        while (i11 < childCount) {
            a aVar = this.f15762b;
            int iB = i10 - (i11 - aVar.b(i11));
            if (iB == 0) {
                while (aVar.d(i11)) {
                    i11++;
                }
                return i11;
            }
            i11 += iB;
        }
        return -1;
    }

    public final View g(int i10) {
        return ((r) this.f15761a).f15891a.getChildAt(i10);
    }

    public final int h() {
        return ((r) this.f15761a).f15891a.getChildCount();
    }

    public final void i(View view) {
        this.f15763c.add(view);
        r rVar = (r) this.f15761a;
        rVar.getClass();
        RecyclerView.A aI = RecyclerView.I(view);
        if (aI != null) {
            int i10 = aI.f15601q;
            View view2 = aI.f15585a;
            if (i10 != -1) {
                aI.f15600p = i10;
            } else {
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                aI.f15600p = view2.getImportantForAccessibility();
            }
            RecyclerView recyclerView = rVar.f15891a;
            if (recyclerView.L()) {
                aI.f15601q = 4;
                recyclerView.f15570r0.add(aI);
            } else {
                WeakHashMap<View, V> weakHashMap2 = L.f1469a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    public final void j(View view) {
        if (this.f15763c.remove(view)) {
            r rVar = (r) this.f15761a;
            rVar.getClass();
            RecyclerView.A aI = RecyclerView.I(view);
            if (aI != null) {
                int i10 = aI.f15600p;
                RecyclerView recyclerView = rVar.f15891a;
                if (recyclerView.L()) {
                    aI.f15601q = i10;
                    recyclerView.f15570r0.add(aI);
                } else {
                    WeakHashMap<View, V> weakHashMap = L.f1469a;
                    aI.f15585a.setImportantForAccessibility(i10);
                }
                aI.f15600p = 0;
            }
        }
    }

    public final String toString() {
        return this.f15762b.toString() + ", hidden list:" + this.f15763c.size();
    }
}
