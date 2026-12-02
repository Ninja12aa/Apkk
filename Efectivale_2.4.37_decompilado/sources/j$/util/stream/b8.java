package j$.util.stream;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public abstract class b8 {

    /* renamed from: a, reason: collision with root package name */
    public final j$.util.i1 f12566a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f12567b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12568c;

    /* renamed from: d, reason: collision with root package name */
    public final long f12569d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicLong f12570e;

    public abstract j$.util.i1 b(j$.util.i1 i1Var);

    public b8(j$.util.i1 i1Var, long j6, long j7) {
        this.f12566a = i1Var;
        this.f12567b = j7 < 0;
        this.f12569d = j7 >= 0 ? j7 : 0L;
        this.f12568c = 128;
        this.f12570e = new AtomicLong(j7 >= 0 ? j6 + j7 : j6);
    }

    public b8(j$.util.i1 i1Var, b8 b8Var) {
        this.f12566a = i1Var;
        this.f12567b = b8Var.f12567b;
        this.f12570e = b8Var.f12570e;
        this.f12569d = b8Var.f12569d;
        this.f12568c = b8Var.f12568c;
    }

    public final long a(long j6) {
        long j7;
        boolean z6;
        long min;
        do {
            j7 = this.f12570e.get();
            z6 = this.f12567b;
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
        } while (!this.f12570e.compareAndSet(j7, j7 - min));
        if (z6) {
            return Math.max(j6 - min, 0L);
        }
        long j8 = this.f12569d;
        return j7 > j8 ? Math.max(min - (j7 - j8), 0L) : min;
    }

    public final a8 f() {
        if (this.f12570e.get() > 0) {
            return a8.MAYBE_MORE;
        }
        return this.f12567b ? a8.UNLIMITED : a8.NO_MORE;
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public final j$.util.i1 m3trySplit() {
        j$.util.i1 trySplit;
        if (this.f12570e.get() == 0 || (trySplit = this.f12566a.trySplit()) == null) {
            return null;
        }
        return b(trySplit);
    }

    public final long estimateSize() {
        return this.f12566a.estimateSize();
    }

    public final int characteristics() {
        return this.f12566a.characteristics() & (-16465);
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
