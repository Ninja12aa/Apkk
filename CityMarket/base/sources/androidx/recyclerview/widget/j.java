package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: GapWorker.java */
/* JADX INFO: loaded from: classes.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadLocal<j> f15852e = new ThreadLocal<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f15853f = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f15855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f15856c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<RecyclerView> f15854a = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<c> f15857d = new ArrayList<>();

    /* JADX INFO: compiled from: GapWorker.java */
    public class a implements Comparator<c> {
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0017, code lost:
        
            if (r0 == null) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0023, code lost:
        
            if (r0 != false) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
        
            return 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
        
            return -1;
         */
        @Override // java.util.Comparator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final int compare(androidx.recyclerview.widget.j.c r7, androidx.recyclerview.widget.j.c r8) {
            /*
                r6 = this;
                androidx.recyclerview.widget.j$c r7 = (androidx.recyclerview.widget.j.c) r7
                androidx.recyclerview.widget.j$c r8 = (androidx.recyclerview.widget.j.c) r8
                androidx.recyclerview.widget.RecyclerView r0 = r7.f15865d
                r1 = 0
                r2 = 1
                if (r0 != 0) goto Lc
                r3 = r2
                goto Ld
            Lc:
                r3 = r1
            Ld:
                androidx.recyclerview.widget.RecyclerView r4 = r8.f15865d
                if (r4 != 0) goto L13
                r4 = r2
                goto L14
            L13:
                r4 = r1
            L14:
                r5 = -1
                if (r3 == r4) goto L1d
                if (r0 != 0) goto L1b
            L19:
                r1 = r2
                goto L37
            L1b:
                r1 = r5
                goto L37
            L1d:
                boolean r0 = r7.f15862a
                boolean r3 = r8.f15862a
                if (r0 == r3) goto L26
                if (r0 == 0) goto L19
                goto L1b
            L26:
                int r0 = r8.f15863b
                int r2 = r7.f15863b
                int r0 = r0 - r2
                if (r0 == 0) goto L2f
                r1 = r0
                goto L37
            L2f:
                int r7 = r7.f15864c
                int r8 = r8.f15864c
                int r7 = r7 - r8
                if (r7 == 0) goto L37
                r1 = r7
            L37:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.j.a.compare(java.lang.Object, java.lang.Object):int");
        }
    }

    /* JADX INFO: compiled from: GapWorker.java */
    @SuppressLint({"VisibleForTests"})
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15859b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int[] f15860c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f15861d;

        public final void a(int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i11 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i12 = this.f15861d;
            int i13 = i12 * 2;
            int[] iArr = this.f15860c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f15860c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i13 >= iArr.length) {
                int[] iArr3 = new int[i12 * 4];
                this.f15860c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f15860c;
            iArr4[i13] = i10;
            iArr4[i13 + 1] = i11;
            this.f15861d++;
        }

        public final void b(RecyclerView recyclerView, boolean z10) {
            this.f15861d = 0;
            int[] iArr = this.f15860c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.m mVar = recyclerView.f15557l;
            if (recyclerView.f15555k == null || mVar == null || !mVar.f15628i) {
                return;
            }
            if (z10) {
                if (!recyclerView.f15541d.f()) {
                    mVar.i(recyclerView.f15555k.a(), this);
                }
            } else if (!recyclerView.K()) {
                mVar.h(this.f15858a, this.f15859b, recyclerView.f15544e0, this);
            }
            int i10 = this.f15861d;
            if (i10 > mVar.f15629j) {
                mVar.f15629j = i10;
                mVar.f15630k = z10;
                recyclerView.f15537b.k();
            }
        }
    }

    /* JADX INFO: compiled from: GapWorker.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f15862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15863b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15864c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RecyclerView f15865d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f15866e;
    }

    public static RecyclerView.A c(RecyclerView recyclerView, int i10, long j10) {
        int iH = recyclerView.f15543e.h();
        for (int i11 = 0; i11 < iH; i11++) {
            RecyclerView.A aI = RecyclerView.I(recyclerView.f15543e.g(i11));
            if (aI.f15587c == i10 && !aI.g()) {
                return null;
            }
        }
        RecyclerView.s sVar = recyclerView.f15537b;
        try {
            recyclerView.P();
            RecyclerView.A aI2 = sVar.i(i10, j10);
            if (aI2 != null) {
                if (!aI2.f() || aI2.g()) {
                    sVar.a(aI2, false);
                } else {
                    sVar.f(aI2.f15585a);
                }
            }
            return aI2;
        } finally {
            recyclerView.Q(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i10, int i11) {
        if (recyclerView.f15569r && this.f15855b == 0) {
            this.f15855b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        b bVar = recyclerView.f15542d0;
        bVar.f15858a = i10;
        bVar.f15859b = i11;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0135  */
    public final void b(long j10) {
        c cVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        c cVar2;
        ArrayList<RecyclerView> arrayList = this.f15854a;
        int size = arrayList.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView3 = arrayList.get(i11);
            if (recyclerView3.getWindowVisibility() == 0) {
                b bVar = recyclerView3.f15542d0;
                bVar.b(recyclerView3, false);
                i10 += bVar.f15861d;
            }
        }
        ArrayList<c> arrayList2 = this.f15857d;
        arrayList2.ensureCapacity(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView recyclerView4 = arrayList.get(i13);
            if (recyclerView4.getWindowVisibility() == 0) {
                b bVar2 = recyclerView4.f15542d0;
                int iAbs = Math.abs(bVar2.f15859b) + Math.abs(bVar2.f15858a);
                for (int i14 = 0; i14 < bVar2.f15861d * 2; i14 += 2) {
                    if (i12 >= arrayList2.size()) {
                        cVar2 = new c();
                        arrayList2.add(cVar2);
                    } else {
                        cVar2 = arrayList2.get(i12);
                    }
                    int[] iArr = bVar2.f15860c;
                    int i15 = iArr[i14 + 1];
                    cVar2.f15862a = i15 <= iAbs;
                    cVar2.f15863b = iAbs;
                    cVar2.f15864c = i15;
                    cVar2.f15865d = recyclerView4;
                    cVar2.f15866e = iArr[i14];
                    i12++;
                }
            }
        }
        Collections.sort(arrayList2, f15853f);
        for (int i16 = 0; i16 < arrayList2.size() && (recyclerView = (cVar = arrayList2.get(i16)).f15865d) != null; i16++) {
            RecyclerView.A aC = c(recyclerView, cVar.f15866e, cVar.f15862a ? Long.MAX_VALUE : j10);
            if (aC != null && aC.f15586b != null && aC.f() && !aC.g() && (recyclerView2 = aC.f15586b.get()) != null) {
                if (recyclerView2.f15512A && recyclerView2.f15543e.h() != 0) {
                    RecyclerView.j jVar = recyclerView2.f15521J;
                    if (jVar != null) {
                        jVar.j();
                    }
                    RecyclerView.m mVar = recyclerView2.f15557l;
                    RecyclerView.s sVar = recyclerView2.f15537b;
                    if (mVar != null) {
                        mVar.f0(sVar);
                        recyclerView2.f15557l.g0(sVar);
                    }
                    sVar.f15651a.clear();
                    sVar.d();
                }
                b bVar3 = recyclerView2.f15542d0;
                bVar3.b(recyclerView2, true);
                if (bVar3.f15861d != 0) {
                    try {
                        int i17 = A0.l.f77a;
                        Trace.beginSection("RV Nested Prefetch");
                        RecyclerView.x xVar = recyclerView2.f15544e0;
                        RecyclerView.Adapter adapter = recyclerView2.f15555k;
                        xVar.f15680d = 1;
                        xVar.f15681e = adapter.a();
                        xVar.f15683g = false;
                        xVar.f15684h = false;
                        xVar.f15685i = false;
                        for (int i18 = 0; i18 < bVar3.f15861d * 2; i18 += 2) {
                            c(recyclerView2, bVar3.f15860c[i18], j10);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i19 = A0.l.f77a;
                        Trace.endSection();
                        throw th;
                    }
                }
            }
            cVar.f15862a = false;
            cVar.f15863b = 0;
            cVar.f15864c = 0;
            cVar.f15865d = null;
            cVar.f15866e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i10 = A0.l.f77a;
            Trace.beginSection("RV Prefetch");
            ArrayList<RecyclerView> arrayList = this.f15854a;
            if (arrayList.isEmpty()) {
                this.f15855b = 0L;
                return;
            }
            int size = arrayList.size();
            long jMax = 0;
            for (int i11 = 0; i11 < size; i11++) {
                RecyclerView recyclerView = arrayList.get(i11);
                if (recyclerView.getWindowVisibility() == 0) {
                    jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                this.f15855b = 0L;
            } else {
                b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f15856c);
                this.f15855b = 0L;
            }
        } finally {
            this.f15855b = 0L;
            int i12 = A0.l.f77a;
            Trace.endSection();
        }
    }
}
