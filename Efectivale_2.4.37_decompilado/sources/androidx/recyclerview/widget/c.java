package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: h, reason: collision with root package name */
    static final ThreadLocal f4269h = new ThreadLocal();

    /* renamed from: i, reason: collision with root package name */
    static Comparator f4270i = new a();

    /* renamed from: e, reason: collision with root package name */
    long f4272e;

    /* renamed from: f, reason: collision with root package name */
    long f4273f;

    /* renamed from: b, reason: collision with root package name */
    ArrayList f4271b = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private ArrayList f4274g = new ArrayList();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C0051c c0051c, C0051c c0051c2) {
            boolean z6;
            boolean z7;
            RecyclerView recyclerView = c0051c.f4282d;
            if (recyclerView == null) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (c0051c2.f4282d == null) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (z6 != z7) {
                if (recyclerView == null) {
                    return 1;
                }
                return -1;
            }
            boolean z8 = c0051c.f4279a;
            if (z8 != c0051c2.f4279a) {
                if (!z8) {
                    return 1;
                }
                return -1;
            }
            int i6 = c0051c2.f4280b - c0051c.f4280b;
            if (i6 != 0) {
                return i6;
            }
            int i7 = c0051c.f4281c - c0051c2.f4281c;
            if (i7 == 0) {
                return 0;
            }
            return i7;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b implements RecyclerView.LayoutManager.LayoutPrefetchRegistry {

        /* renamed from: a, reason: collision with root package name */
        int f4275a;

        /* renamed from: b, reason: collision with root package name */
        int f4276b;

        /* renamed from: c, reason: collision with root package name */
        int[] f4277c;

        /* renamed from: d, reason: collision with root package name */
        int f4278d;

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager.LayoutPrefetchRegistry
        public void a(int i6, int i7) {
            if (i6 >= 0) {
                if (i7 >= 0) {
                    int i8 = this.f4278d;
                    int i9 = i8 * 2;
                    int[] iArr = this.f4277c;
                    if (iArr == null) {
                        int[] iArr2 = new int[4];
                        this.f4277c = iArr2;
                        Arrays.fill(iArr2, -1);
                    } else if (i9 >= iArr.length) {
                        int[] iArr3 = new int[i8 * 4];
                        this.f4277c = iArr3;
                        System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                    }
                    int[] iArr4 = this.f4277c;
                    iArr4[i9] = i6;
                    iArr4[i9 + 1] = i7;
                    this.f4278d++;
                    return;
                }
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void b() {
            int[] iArr = this.f4277c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f4278d = 0;
        }

        void c(RecyclerView recyclerView, boolean z6) {
            this.f4278d = 0;
            int[] iArr = this.f4277c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.f4013p;
            if (recyclerView.f4011o != null && layoutManager != null && layoutManager.u0()) {
                if (z6) {
                    if (!recyclerView.f3995g.p()) {
                        layoutManager.p(recyclerView.f4011o.getItemCount(), this);
                    }
                } else if (!recyclerView.m0()) {
                    layoutManager.o(this.f4275a, this.f4276b, recyclerView.f4004k0, this);
                }
                int i6 = this.f4278d;
                if (i6 > layoutManager.f4057m) {
                    layoutManager.f4057m = i6;
                    layoutManager.f4058n = z6;
                    recyclerView.f3991e.K();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean d(int i6) {
            if (this.f4277c != null) {
                int i7 = this.f4278d * 2;
                for (int i8 = 0; i8 < i7; i8 += 2) {
                    if (this.f4277c[i8] == i6) {
                        return true;
                    }
                }
            }
            return false;
        }

        void e(int i6, int i7) {
            this.f4275a = i6;
            this.f4276b = i7;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.recyclerview.widget.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0051c {

        /* renamed from: a, reason: collision with root package name */
        public boolean f4279a;

        /* renamed from: b, reason: collision with root package name */
        public int f4280b;

        /* renamed from: c, reason: collision with root package name */
        public int f4281c;

        /* renamed from: d, reason: collision with root package name */
        public RecyclerView f4282d;

        /* renamed from: e, reason: collision with root package name */
        public int f4283e;

        C0051c() {
        }

        public void a() {
            this.f4279a = false;
            this.f4280b = 0;
            this.f4281c = 0;
            this.f4282d = null;
            this.f4283e = 0;
        }
    }

    private void b() {
        C0051c c0051c;
        boolean z6;
        int size = this.f4271b.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            RecyclerView recyclerView = (RecyclerView) this.f4271b.get(i7);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f4002j0.c(recyclerView, false);
                i6 += recyclerView.f4002j0.f4278d;
            }
        }
        this.f4274g.ensureCapacity(i6);
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            RecyclerView recyclerView2 = (RecyclerView) this.f4271b.get(i9);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.f4002j0;
                int abs = Math.abs(bVar.f4275a) + Math.abs(bVar.f4276b);
                for (int i10 = 0; i10 < bVar.f4278d * 2; i10 += 2) {
                    if (i8 >= this.f4274g.size()) {
                        c0051c = new C0051c();
                        this.f4274g.add(c0051c);
                    } else {
                        c0051c = (C0051c) this.f4274g.get(i8);
                    }
                    int[] iArr = bVar.f4277c;
                    int i11 = iArr[i10 + 1];
                    if (i11 <= abs) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    c0051c.f4279a = z6;
                    c0051c.f4280b = abs;
                    c0051c.f4281c = i11;
                    c0051c.f4282d = recyclerView2;
                    c0051c.f4283e = iArr[i10];
                    i8++;
                }
            }
        }
        Collections.sort(this.f4274g, f4270i);
    }

    private void c(C0051c c0051c, long j6) {
        long j7;
        if (c0051c.f4279a) {
            j7 = Long.MAX_VALUE;
        } else {
            j7 = j6;
        }
        RecyclerView.u i6 = i(c0051c.f4282d, c0051c.f4283e, j7);
        if (i6 != null && i6.mNestedRecyclerView != null && i6.isBound() && !i6.isInvalid()) {
            h(i6.mNestedRecyclerView.get(), j6);
        }
    }

    private void d(long j6) {
        for (int i6 = 0; i6 < this.f4274g.size(); i6++) {
            C0051c c0051c = (C0051c) this.f4274g.get(i6);
            if (c0051c.f4282d != null) {
                c(c0051c, j6);
                c0051c.a();
            } else {
                return;
            }
        }
    }

    static boolean e(RecyclerView recyclerView, int i6) {
        int j6 = recyclerView.f3997h.j();
        for (int i7 = 0; i7 < j6; i7++) {
            RecyclerView.u g02 = RecyclerView.g0(recyclerView.f3997h.i(i7));
            if (g02.mPosition == i6 && !g02.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    private void h(RecyclerView recyclerView, long j6) {
        if (recyclerView != null) {
            if (recyclerView.G && recyclerView.f3997h.j() != 0) {
                recyclerView.U0();
            }
            b bVar = recyclerView.f4002j0;
            bVar.c(recyclerView, true);
            if (bVar.f4278d != 0) {
                try {
                    androidx.core.os.k.a("RV Nested Prefetch");
                    recyclerView.f4004k0.f(recyclerView.f4011o);
                    for (int i6 = 0; i6 < bVar.f4278d * 2; i6 += 2) {
                        i(recyclerView, bVar.f4277c[i6], j6);
                    }
                } finally {
                    androidx.core.os.k.b();
                }
            }
        }
    }

    private RecyclerView.u i(RecyclerView recyclerView, int i6, long j6) {
        if (e(recyclerView, i6)) {
            return null;
        }
        RecyclerView.p pVar = recyclerView.f3991e;
        try {
            recyclerView.G0();
            RecyclerView.u I = pVar.I(i6, false, j6);
            if (I != null) {
                if (I.isBound() && !I.isInvalid()) {
                    pVar.B(I.itemView);
                } else {
                    pVar.a(I, false);
                }
            }
            recyclerView.I0(false);
            return I;
        } catch (Throwable th) {
            recyclerView.I0(false);
            throw th;
        }
    }

    public void a(RecyclerView recyclerView) {
        this.f4271b.add(recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(RecyclerView recyclerView, int i6, int i7) {
        if (recyclerView.isAttachedToWindow() && this.f4272e == 0) {
            this.f4272e = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.f4002j0.e(i6, i7);
    }

    void g(long j6) {
        b();
        d(j6);
    }

    public void j(RecyclerView recyclerView) {
        this.f4271b.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            androidx.core.os.k.a("RV Prefetch");
            if (!this.f4271b.isEmpty()) {
                int size = this.f4271b.size();
                long j6 = 0;
                for (int i6 = 0; i6 < size; i6++) {
                    RecyclerView recyclerView = (RecyclerView) this.f4271b.get(i6);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j6 = Math.max(recyclerView.getDrawingTime(), j6);
                    }
                }
                if (j6 != 0) {
                    g(TimeUnit.MILLISECONDS.toNanos(j6) + this.f4273f);
                }
            }
        } finally {
            this.f4272e = 0L;
            androidx.core.os.k.b();
        }
    }
}
