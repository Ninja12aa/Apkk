package a1;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import s0.AbstractC1731f;

/* renamed from: a1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0609h implements Runnable {

    /* renamed from: W, reason: collision with root package name */
    public static final ThreadLocal f5201W = new ThreadLocal();

    /* renamed from: X, reason: collision with root package name */
    public static final J2.b f5202X = new J2.b(3);

    /* renamed from: S, reason: collision with root package name */
    public ArrayList f5203S;

    /* renamed from: T, reason: collision with root package name */
    public long f5204T;

    /* renamed from: U, reason: collision with root package name */
    public long f5205U;

    /* renamed from: V, reason: collision with root package name */
    public ArrayList f5206V;

    public final void a(RecyclerView recyclerView, int i5, int i6) {
        if (recyclerView.f6275h0 && this.f5204T == 0) {
            this.f5204T = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        P2.d dVar = recyclerView.f6253O0;
        dVar.f2855a = i5;
        dVar.f2856b = i6;
    }

    public final void b(long j) {
        C0608g c0608g;
        RecyclerView recyclerView;
        ArrayList arrayList = this.f5203S;
        int size = arrayList.size();
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            RecyclerView recyclerView2 = (RecyclerView) arrayList.get(i6);
            if (recyclerView2.getWindowVisibility() == 0) {
                P2.d dVar = recyclerView2.f6253O0;
                dVar.f2857c = 0;
                i5 += dVar.f2857c;
            }
        }
        ArrayList arrayList2 = this.f5206V;
        arrayList2.ensureCapacity(i5);
        for (int i7 = 0; i7 < size; i7++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList.get(i7);
            if (recyclerView3.getWindowVisibility() == 0) {
                P2.d dVar2 = recyclerView3.f6253O0;
                Math.abs(dVar2.f2855a);
                Math.abs(dVar2.f2856b);
                if (dVar2.f2857c * 2 > 0) {
                    if (arrayList2.size() <= 0) {
                        arrayList2.add(new C0608g());
                    }
                    throw null;
                }
            }
        }
        Collections.sort(arrayList2, f5202X);
        if (arrayList2.size() <= 0 || (recyclerView = (c0608g = (C0608g) arrayList2.get(0)).f5199d) == null) {
            return;
        }
        int i8 = c0608g.f5200e;
        if (recyclerView.f6263V.y() > 0) {
            RecyclerView.j(recyclerView.f6263V.x(0));
            throw null;
        }
        z zVar = recyclerView.f6257S;
        try {
            recyclerView.f6282r0++;
            zVar.a(i8);
            throw null;
        } catch (Throwable th) {
            int i9 = recyclerView.f6282r0 - 1;
            recyclerView.f6282r0 = i9;
            if (i9 < 1) {
                recyclerView.f6282r0 = 0;
            }
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i5 = AbstractC1731f.f11714a;
            Trace.beginSection("RV Prefetch");
            ArrayList arrayList = this.f5203S;
            if (arrayList.isEmpty()) {
                this.f5204T = 0L;
                Trace.endSection();
                return;
            }
            int size = arrayList.size();
            long j = 0;
            for (int i6 = 0; i6 < size; i6++) {
                RecyclerView recyclerView = (RecyclerView) arrayList.get(i6);
                if (recyclerView.getWindowVisibility() == 0) {
                    j = Math.max(recyclerView.getDrawingTime(), j);
                }
            }
            if (j == 0) {
                this.f5204T = 0L;
                Trace.endSection();
            } else {
                b(TimeUnit.MILLISECONDS.toNanos(j) + this.f5205U);
                this.f5204T = 0L;
                Trace.endSection();
            }
        } catch (Throwable th) {
            this.f5204T = 0L;
            int i7 = AbstractC1731f.f11714a;
            Trace.endSection();
            throw th;
        }
    }
}
