package L0;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import j0.AbstractC1358f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: L0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0122i implements Runnable {

    /* renamed from: X, reason: collision with root package name */
    public static final ThreadLocal f1831X = new ThreadLocal();

    /* renamed from: Y, reason: collision with root package name */
    public static final A4.c f1832Y = new A4.c(1);

    /* renamed from: H, reason: collision with root package name */
    public ArrayList f1833H;

    /* renamed from: L, reason: collision with root package name */
    public long f1834L;

    /* renamed from: M, reason: collision with root package name */
    public long f1835M;

    /* renamed from: Q, reason: collision with root package name */
    public ArrayList f1836Q;

    public final void a(RecyclerView recyclerView, int i6, int i7) {
        if (recyclerView.f6137i0 && this.f1834L == 0) {
            this.f1834L = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        G2.d dVar = recyclerView.f6119P0;
        dVar.f1090a = i6;
        dVar.f1091b = i7;
    }

    public final void b(long j) {
        C0121h c0121h;
        RecyclerView recyclerView;
        ArrayList arrayList = this.f1836Q;
        ArrayList arrayList2 = this.f1833H;
        int size = arrayList2.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            RecyclerView recyclerView2 = (RecyclerView) arrayList2.get(i7);
            int windowVisibility = recyclerView2.getWindowVisibility();
            G2.d dVar = recyclerView2.f6119P0;
            if (windowVisibility == 0) {
                dVar.f1092c = 0;
                i6 += dVar.f1092c;
            }
        }
        arrayList.ensureCapacity(i6);
        for (int i8 = 0; i8 < size; i8++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i8);
            if (recyclerView3.getWindowVisibility() == 0) {
                G2.d dVar2 = recyclerView3.f6119P0;
                Math.abs(dVar2.f1090a);
                Math.abs(dVar2.f1091b);
                if (dVar2.f1092c * 2 > 0) {
                    if (arrayList.size() <= 0) {
                        arrayList.add(new Object());
                    }
                    throw null;
                }
            }
        }
        Collections.sort(arrayList, f1832Y);
        if (arrayList.size() > 0 && (recyclerView = (c0121h = (C0121h) arrayList.get(0)).f1829d) != null) {
            int i9 = c0121h.f1830e;
            if (recyclerView.f6120Q.x() <= 0) {
                y yVar = recyclerView.f6108H;
                try {
                    recyclerView.f6147s0++;
                    yVar.a(i9);
                    throw null;
                } catch (Throwable th) {
                    int i10 = recyclerView.f6147s0 - 1;
                    recyclerView.f6147s0 = i10;
                    if (i10 < 1) {
                        recyclerView.f6147s0 = 0;
                    }
                    throw th;
                }
            }
            RecyclerView.j(recyclerView.f6120Q.w(0));
            throw null;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f1833H;
        try {
            int i6 = AbstractC1358f.f11354a;
            Trace.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long j = 0;
                for (int i7 = 0; i7 < size; i7++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i7);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j = Math.max(recyclerView.getDrawingTime(), j);
                    }
                }
                if (j != 0) {
                    b(TimeUnit.MILLISECONDS.toNanos(j) + this.f1835M);
                }
            }
            this.f1834L = 0L;
            Trace.endSection();
        } catch (Throwable th) {
            this.f1834L = 0L;
            int i8 = AbstractC1358f.f11354a;
            Trace.endSection();
            throw th;
        }
    }
}
