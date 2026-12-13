package N1;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* renamed from: N1.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0154o implements Runnable {

    /* renamed from: e, reason: collision with root package name */
    public static final ThreadLocal f4639e = new ThreadLocal();

    /* renamed from: f, reason: collision with root package name */
    public static final B.g f4640f = new B.g(2);

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f4641a;

    /* renamed from: b, reason: collision with root package name */
    public long f4642b;

    /* renamed from: c, reason: collision with root package name */
    public long f4643c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f4644d;

    public static X c(RecyclerView recyclerView, int i9, long j9) {
        int H8 = recyclerView.f9237e.H();
        for (int i10 = 0; i10 < H8; i10++) {
            X I8 = RecyclerView.I(recyclerView.f9237e.G(i10));
            if (I8.f4494c == i9 && !I8.f()) {
                return null;
            }
        }
        O o8 = recyclerView.f9232b;
        try {
            recyclerView.P();
            X i11 = o8.i(i9, j9);
            if (i11 != null) {
                if (!i11.e() || i11.f()) {
                    o8.a(i11, false);
                } else {
                    o8.f(i11.f4492a);
                }
            }
            recyclerView.Q(false);
            return i11;
        } catch (Throwable th) {
            recyclerView.Q(false);
            throw th;
        }
    }

    public final void a(RecyclerView recyclerView, int i9, int i10) {
        if (recyclerView.f9207C && this.f4642b == 0) {
            this.f4642b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        C0152m c0152m = recyclerView.f9249o0;
        c0152m.f4631b = i9;
        c0152m.f4632c = i10;
    }

    public final void b(long j9) {
        C0153n c0153n;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        C0153n c0153n2;
        ArrayList arrayList = this.f4641a;
        int size = arrayList.size();
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList.get(i10);
            if (recyclerView3.getWindowVisibility() == 0) {
                C0152m c0152m = recyclerView3.f9249o0;
                c0152m.c(recyclerView3, false);
                i9 += c0152m.f4633d;
            }
        }
        ArrayList arrayList2 = this.f4644d;
        arrayList2.ensureCapacity(i9);
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList.get(i12);
            if (recyclerView4.getWindowVisibility() == 0) {
                C0152m c0152m2 = recyclerView4.f9249o0;
                int abs = Math.abs(c0152m2.f4632c) + Math.abs(c0152m2.f4631b);
                for (int i13 = 0; i13 < c0152m2.f4633d * 2; i13 += 2) {
                    if (i11 >= arrayList2.size()) {
                        c0153n2 = new C0153n();
                        arrayList2.add(c0153n2);
                    } else {
                        c0153n2 = (C0153n) arrayList2.get(i11);
                    }
                    int[] iArr = c0152m2.f4630a;
                    int i14 = iArr[i13 + 1];
                    c0153n2.f4634a = i14 <= abs;
                    c0153n2.f4635b = abs;
                    c0153n2.f4636c = i14;
                    c0153n2.f4637d = recyclerView4;
                    c0153n2.f4638e = iArr[i13];
                    i11++;
                }
            }
        }
        Collections.sort(arrayList2, f4640f);
        for (int i15 = 0; i15 < arrayList2.size() && (recyclerView = (c0153n = (C0153n) arrayList2.get(i15)).f4637d) != null; i15++) {
            X c3 = c(recyclerView, c0153n.f4638e, c0153n.f4634a ? Long.MAX_VALUE : j9);
            if (c3 != null && c3.f4493b != null && c3.e() && !c3.f() && (recyclerView2 = (RecyclerView) c3.f4493b.get()) != null) {
                if (recyclerView2.f9219L && recyclerView2.f9237e.H() != 0) {
                    F f9 = recyclerView2.f9227U;
                    if (f9 != null) {
                        f9.e();
                    }
                    I i16 = recyclerView2.f9264y;
                    O o8 = recyclerView2.f9232b;
                    if (i16 != null) {
                        i16.e0(o8);
                        recyclerView2.f9264y.f0(o8);
                    }
                    o8.f4456a.clear();
                    o8.d();
                }
                C0152m c0152m3 = recyclerView2.f9249o0;
                c0152m3.c(recyclerView2, true);
                if (c0152m3.f4633d != 0) {
                    try {
                        int i17 = Q.f.f5375a;
                        Trace.beginSection("RV Nested Prefetch");
                        U u6 = recyclerView2.f9250p0;
                        B b9 = recyclerView2.f9262x;
                        u6.f4475d = 1;
                        u6.f4476e = b9.a();
                        u6.f4478g = false;
                        u6.f4479h = false;
                        u6.f4480i = false;
                        for (int i18 = 0; i18 < c0152m3.f4633d * 2; i18 += 2) {
                            c(recyclerView2, c0152m3.f4630a[i18], j9);
                        }
                        Trace.endSection();
                        c0153n.f4634a = false;
                        c0153n.f4635b = 0;
                        c0153n.f4636c = 0;
                        c0153n.f4637d = null;
                        c0153n.f4638e = 0;
                    } catch (Throwable th) {
                        int i19 = Q.f.f5375a;
                        Trace.endSection();
                        throw th;
                    }
                }
            }
            c0153n.f4634a = false;
            c0153n.f4635b = 0;
            c0153n.f4636c = 0;
            c0153n.f4637d = null;
            c0153n.f4638e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i9 = Q.f.f5375a;
            Trace.beginSection("RV Prefetch");
            ArrayList arrayList = this.f4641a;
            if (arrayList.isEmpty()) {
                this.f4642b = 0L;
                Trace.endSection();
                return;
            }
            int size = arrayList.size();
            long j9 = 0;
            for (int i10 = 0; i10 < size; i10++) {
                RecyclerView recyclerView = (RecyclerView) arrayList.get(i10);
                if (recyclerView.getWindowVisibility() == 0) {
                    j9 = Math.max(recyclerView.getDrawingTime(), j9);
                }
            }
            if (j9 == 0) {
                this.f4642b = 0L;
                Trace.endSection();
            } else {
                b(TimeUnit.MILLISECONDS.toNanos(j9) + this.f4643c);
                this.f4642b = 0L;
                Trace.endSection();
            }
        } catch (Throwable th) {
            this.f4642b = 0L;
            int i11 = Q.f.f5375a;
            Trace.endSection();
            throw th;
        }
    }
}
