package j$.util.stream;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public abstract class b8 {

    /* renamed from: a, reason: collision with root package name */
    public final j$.util.i1 f12563a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f12564b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12565c;

    /* renamed from: d, reason: collision with root package name */
    public final long f12566d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicLong f12567e;

    public abstract j$.util.i1 b(j$.util.i1 i1Var);

    public b8(j$.util.i1 i1Var, long j6, long j7) {
        this.f12563a = i1Var;
        this.f12564b = j7 < 0;
        this.f12566d = j7 >= 0 ? j7 : 0L;
        this.f12565c = 128;
        this.f12567e = new AtomicLong(j7 >= 0 ? j6 + j7 : j6);
    }

    public b8(j$.util.i1 i1Var, b8 b8Var) {
        this.f12563a = i1Var;
        this.f12564b = b8Var.f12564b;
        this.f12567e = b8Var.f12567e;
        this.f12566d = b8Var.f12566d;
        this.f12565c = b8Var.f12565c;
    }

    public final long a(long j6) {
        long j7;
        boolean z6;
        long min;
        do {
            j7 = this.f12567e.get();
            z6 = this.f12564b;
            if (j7 != 0) {
                min = Math.min(j7, j6);
                if (min <= 0) {
                    break;
                }
            } else {
                if (z6) {
                    return j6;
                }
                return 0L;
            }
        } while (!this.f12567e.compareAndSet(j7, j7 - min));
        if (z6) {
            return Math.max(j6 - min, 0L);
        }
        long j8 = this.f12566d;
        return j7 > j8 ? Math.max(min - (j7 - j8), 0L) : min;
    }

    public final a8 f() {
        if (this.f12567e.get() > 0) {
            return a8.MAYBE_MORE;
        }
        return this.f12564b ? a8.UNLIMITED : a8.NO_MORE;
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public final j$.util.i1 m3trySplit() {
        j$.util.i1 trySplit;
        if (this.f12567e.get() == 0 || (trySplit = this.f12563a.trySplit()) == null) {
            return null;
        }
        return b(trySplit);
    }

    public final long estimateSize() {
        return this.f12563a.estimateSize();
    }

    public final int characteristics() {
        return this.f12563a.characteristics() & (-16465);
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ j$.util.f1 m2trySplit() {
        return (j$.util.f1) m3trySplit();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ j$.util.z0 m5trySplit() {
        return (j$.util.z0) m3trySplit();
    }

    public /* bridge */ /* synthetic */ j$.util.c1 trySplit() {
        return (j$.util.c1) m3trySplit();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ j$.util.w0 m4trySplit() {
        return (j$.util.w0) m3trySplit();
    }
}
