package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
final class k implements Runnable {

    /* renamed from: e, reason: collision with root package name */
    static final ThreadLocal f4395e = new ThreadLocal();

    /* renamed from: f, reason: collision with root package name */
    static Comparator f4396f = new a();

    /* renamed from: b, reason: collision with root package name */
    long f4398b;

    /* renamed from: c, reason: collision with root package name */
    long f4399c;

    /* renamed from: a, reason: collision with root package name */
    ArrayList f4397a = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private ArrayList f4400d = new ArrayList();

    static class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f4408d;
            if ((recyclerView == null) != (cVar2.f4408d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z10 = cVar.f4405a;
            if (z10 != cVar2.f4405a) {
                return z10 ? -1 : 1;
            }
            int i10 = cVar2.f4406b - cVar.f4406b;
            if (i10 != 0) {
                return i10;
            }
            int i11 = cVar.f4407c - cVar2.f4407c;
            if (i11 != 0) {
                return i11;
            }
            return 0;
        }
    }

    static class b implements RecyclerView.o.c {

        /* renamed from: a, reason: collision with root package name */
        int f4401a;

        /* renamed from: b, reason: collision with root package name */
        int f4402b;

        /* renamed from: c, reason: collision with root package name */
        int[] f4403c;

        /* renamed from: d, reason: collision with root package name */
        int f4404d;

        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o.c
        public void a(int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i11 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i12 = this.f4404d;
            int i13 = i12 * 2;
            int[] iArr = this.f4403c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f4403c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i13 >= iArr.length) {
                int[] iArr3 = new int[i12 * 4];
                this.f4403c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f4403c;
            iArr4[i13] = i10;
            iArr4[i13 + 1] = i11;
            this.f4404d++;
        }

        void b() {
            int[] iArr = this.f4403c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f4404d = 0;
        }

        void c(RecyclerView recyclerView, boolean z10) {
            this.f4404d = 0;
            int[] iArr = this.f4403c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.o oVar = recyclerView.mLayout;
            if (recyclerView.mAdapter == null || oVar == null || !oVar.isItemPrefetchEnabled()) {
                return;
            }
            if (z10) {
                if (!recyclerView.mAdapterHelper.p()) {
                    oVar.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
                }
            } else if (!recyclerView.hasPendingAdapterUpdates()) {
                oVar.collectAdjacentPrefetchPositions(this.f4401a, this.f4402b, recyclerView.mState, this);
            }
            int i10 = this.f4404d;
            if (i10 > oVar.mPrefetchMaxCountObserved) {
                oVar.mPrefetchMaxCountObserved = i10;
                oVar.mPrefetchMaxObservedInInitialPrefetch = z10;
                recyclerView.mRecycler.K();
            }
        }

        boolean d(int i10) {
            if (this.f4403c != null) {
                int i11 = this.f4404d * 2;
                for (int i12 = 0; i12 < i11; i12 += 2) {
                    if (this.f4403c[i12] == i10) {
                        return true;
                    }
                }
            }
            return false;
        }

        void e(int i10, int i11) {
            this.f4401a = i10;
            this.f4402b = i11;
        }
    }

    static class c {

        /* renamed from: a, reason: collision with root package name */
        public boolean f4405a;

        /* renamed from: b, reason: collision with root package name */
        public int f4406b;

        /* renamed from: c, reason: collision with root package name */
        public int f4407c;

        /* renamed from: d, reason: collision with root package name */
        public RecyclerView f4408d;

        /* renamed from: e, reason: collision with root package name */
        public int f4409e;

        c() {
        }

        public void a() {
            this.f4405a = false;
            this.f4406b = 0;
            this.f4407c = 0;
            this.f4408d = null;
            this.f4409e = 0;
        }
    }

    k() {
    }

    private void b() {
        c cVar;
        int size = this.f4397a.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView = (RecyclerView) this.f4397a.get(i11);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.mPrefetchRegistry.c(recyclerView, false);
                i10 += recyclerView.mPrefetchRegistry.f4404d;
            }
        }
        this.f4400d.ensureCapacity(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView recyclerView2 = (RecyclerView) this.f4397a.get(i13);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.mPrefetchRegistry;
                int abs = Math.abs(bVar.f4401a) + Math.abs(bVar.f4402b);
                for (int i14 = 0; i14 < bVar.f4404d * 2; i14 += 2) {
                    if (i12 >= this.f4400d.size()) {
                        cVar = new c();
                        this.f4400d.add(cVar);
                    } else {
                        cVar = (c) this.f4400d.get(i12);
                    }
                    int[] iArr = bVar.f4403c;
                    int i15 = iArr[i14 + 1];
                    cVar.f4405a = i15 <= abs;
                    cVar.f4406b = abs;
                    cVar.f4407c = i15;
                    cVar.f4408d = recyclerView2;
                    cVar.f4409e = iArr[i14];
                    i12++;
                }
            }
        }
        Collections.sort(this.f4400d, f4396f);
    }

    private void c(c cVar, long j10) {
        RecyclerView.d0 i10 = i(cVar.f4408d, cVar.f4409e, cVar.f4405a ? Long.MAX_VALUE : j10);
        if (i10 == null || i10.mNestedRecyclerView == null || !i10.isBound() || i10.isInvalid()) {
            return;
        }
        h(i10.mNestedRecyclerView.get(), j10);
    }

    private void d(long j10) {
        for (int i10 = 0; i10 < this.f4400d.size(); i10++) {
            c cVar = (c) this.f4400d.get(i10);
            if (cVar.f4408d == null) {
                return;
            }
            c(cVar, j10);
            cVar.a();
        }
    }

    static boolean e(RecyclerView recyclerView, int i10) {
        int j10 = recyclerView.mChildHelper.j();
        for (int i11 = 0; i11 < j10; i11++) {
            RecyclerView.d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.i(i11));
            if (childViewHolderInt.mPosition == i10 && !childViewHolderInt.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    private void h(RecyclerView recyclerView, long j10) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.mDataSetHasChangedAfterLayout && recyclerView.mChildHelper.j() != 0) {
            recyclerView.removeAndRecycleViews();
        }
        b bVar = recyclerView.mPrefetchRegistry;
        bVar.c(recyclerView, true);
        if (bVar.f4404d != 0) {
            try {
                androidx.core.os.s.a("RV Nested Prefetch");
                recyclerView.mState.f(recyclerView.mAdapter);
                for (int i10 = 0; i10 < bVar.f4404d * 2; i10 += 2) {
                    i(recyclerView, bVar.f4403c[i10], j10);
                }
            } finally {
                androidx.core.os.s.b();
            }
        }
    }

    private RecyclerView.d0 i(RecyclerView recyclerView, int i10, long j10) {
        if (e(recyclerView, i10)) {
            return null;
        }
        RecyclerView.v vVar = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            RecyclerView.d0 I = vVar.I(i10, false, j10);
            if (I != null) {
                if (!I.isBound() || I.isInvalid()) {
                    vVar.a(I, false);
                } else {
                    vVar.B(I.itemView);
                }
            }
            recyclerView.onExitLayoutOrScroll(false);
            return I;
        } catch (Throwable th) {
            recyclerView.onExitLayoutOrScroll(false);
            throw th;
        }
    }

    public void a(RecyclerView recyclerView) {
        this.f4397a.add(recyclerView);
    }

    void f(RecyclerView recyclerView, int i10, int i11) {
        if (recyclerView.isAttachedToWindow() && this.f4398b == 0) {
            this.f4398b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.mPrefetchRegistry.e(i10, i11);
    }

    void g(long j10) {
        b();
        d(j10);
    }

    public void j(RecyclerView recyclerView) {
        this.f4397a.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            androidx.core.os.s.a("RV Prefetch");
            if (!this.f4397a.isEmpty()) {
                int size = this.f4397a.size();
                long j10 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    RecyclerView recyclerView = (RecyclerView) this.f4397a.get(i10);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j10 = Math.max(recyclerView.getDrawingTime(), j10);
                    }
                }
                if (j10 != 0) {
                    g(TimeUnit.MILLISECONDS.toNanos(j10) + this.f4399c);
                    this.f4398b = 0L;
                    androidx.core.os.s.b();
                }
            }
        } finally {
            this.f4398b = 0L;
            androidx.core.os.s.b();
        }
    }
}
