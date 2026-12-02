package j$.util.stream;

import com.google.android.libraries.barhopper.RecognitionOptions;
import j$.util.InterfaceC1352v;
import j$.util.Spliterator;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public abstract class X3 {

    /* renamed from: a, reason: collision with root package name */
    public final Spliterator f11069a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f11070b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11071c;

    /* renamed from: d, reason: collision with root package name */
    public final long f11072d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicLong f11073e;

    public abstract Spliterator b(Spliterator spliterator);

    public X3(Spliterator spliterator, long j, long j6) {
        this.f11069a = spliterator;
        this.f11070b = j6 < 0;
        this.f11072d = j6 >= 0 ? j6 : 0L;
        this.f11071c = RecognitionOptions.ITF;
        this.f11073e = new AtomicLong(j6 >= 0 ? j + j6 : j);
    }

    public X3(Spliterator spliterator, X3 x32) {
        this.f11069a = spliterator;
        this.f11070b = x32.f11070b;
        this.f11073e = x32.f11073e;
        this.f11072d = x32.f11072d;
        this.f11071c = x32.f11071c;
    }

    public final long a(long j) {
        long j6;
        boolean z3;
        long min;
        do {
            j6 = this.f11073e.get();
            z3 = this.f11070b;
            if (j6 != 0) {
                min = Math.min(j6, j);
                if (min <= 0) {
                    break;
                }
            } else {
                if (z3) {
                    return j;
                }
                return 0L;
            }
        } while (!this.f11073e.compareAndSet(j6, j6 - min));
        if (z3) {
            return Math.max(j - min, 0L);
        }
        long j7 = this.f11072d;
        return j6 > j7 ? Math.max(min - (j6 - j7), 0L) : min;
    }

    public final W3 c() {
        if (this.f11073e.get() > 0) {
            return W3.MAYBE_MORE;
        }
        return this.f11070b ? W3.UNLIMITED : W3.NO_MORE;
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public final Spliterator m25trySplit() {
        Spliterator trySplit;
        if (this.f11073e.get() == 0 || (trySplit = this.f11069a.trySplit()) == null) {
            return null;
        }
        return b(trySplit);
    }

    public final long estimateSize() {
        return this.f11069a.estimateSize();
    }

    public final int characteristics() {
        return this.f11069a.characteristics() & (-16465);
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ j$.util.E m24trySplit() {
        return (j$.util.E) m25trySplit();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ j$.util.y m27trySplit() {
        return (j$.util.y) m25trySplit();
    }

    public /* bridge */ /* synthetic */ j$.util.B trySplit() {
        return (j$.util.B) m25trySplit();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ InterfaceC1352v m26trySplit() {
        return (InterfaceC1352v) m25trySplit();
    }
}
