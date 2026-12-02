package j$.util.stream;

import j$.util.Spliterator;
import java.util.Comparator;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

/* renamed from: j$.util.stream.w3, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1334w3 implements Spliterator {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f11313a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC1231c f11314b;

    /* renamed from: c, reason: collision with root package name */
    public Supplier f11315c;

    /* renamed from: d, reason: collision with root package name */
    public Spliterator f11316d;

    /* renamed from: e, reason: collision with root package name */
    public D2 f11317e;

    /* renamed from: f, reason: collision with root package name */
    public BooleanSupplier f11318f;

    /* renamed from: g, reason: collision with root package name */
    public long f11319g;

    /* renamed from: h, reason: collision with root package name */
    public AbstractC1241e f11320h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f11321i;

    public abstract void d();

    public abstract AbstractC1334w3 e(Spliterator spliterator);

    public AbstractC1334w3(AbstractC1231c abstractC1231c, Supplier supplier, boolean z3) {
        this.f11314b = abstractC1231c;
        this.f11315c = supplier;
        this.f11316d = null;
        this.f11313a = z3;
    }

    public AbstractC1334w3(AbstractC1231c abstractC1231c, Spliterator spliterator, boolean z3) {
        this.f11314b = abstractC1231c;
        this.f11315c = null;
        this.f11316d = spliterator;
        this.f11313a = z3;
    }

    public final void c() {
        if (this.f11316d == null) {
            this.f11316d = (Spliterator) this.f11315c.get();
            this.f11315c = null;
        }
    }

    public final boolean a() {
        AbstractC1241e abstractC1241e = this.f11320h;
        if (abstractC1241e == null) {
            if (this.f11321i) {
                return false;
            }
            c();
            d();
            this.f11319g = 0L;
            this.f11317e.f(this.f11316d.getExactSizeIfKnown());
            return b();
        }
        long j = this.f11319g + 1;
        this.f11319g = j;
        boolean z3 = j < abstractC1241e.count();
        if (z3) {
            return z3;
        }
        this.f11319g = 0L;
        this.f11320h.clear();
        return b();
    }

    @Override // j$.util.Spliterator
    public Spliterator trySplit() {
        if (!this.f11313a || this.f11320h != null || this.f11321i) {
            return null;
        }
        c();
        Spliterator trySplit = this.f11316d.trySplit();
        if (trySplit == null) {
            return null;
        }
        return e(trySplit);
    }

    public final boolean b() {
        while (this.f11320h.count() == 0) {
            if (this.f11317e.h() || !this.f11318f.getAsBoolean()) {
                if (this.f11321i) {
                    return false;
                }
                this.f11317e.end();
                this.f11321i = true;
            }
        }
        return true;
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        c();
        return this.f11316d.estimateSize();
    }

    @Override // j$.util.Spliterator
    public final long getExactSizeIfKnown() {
        c();
        if (EnumC1324u3.SIZED.I(this.f11314b.f11123m)) {
            return this.f11316d.getExactSizeIfKnown();
        }
        return -1L;
    }

    @Override // j$.util.Spliterator
    public final int characteristics() {
        c();
        int i6 = this.f11314b.f11123m;
        int i7 = i6 & ((~i6) >> 1) & EnumC1324u3.j & EnumC1324u3.f11282f;
        return (i7 & 64) != 0 ? (i7 & (-16449)) | (this.f11316d.characteristics() & 16448) : i7;
    }

    @Override // j$.util.Spliterator
    public final Comparator getComparator() {
        if (hasCharacteristics(4)) {
            return null;
        }
        throw new IllegalStateException();
    }

    public final String toString() {
        return String.format("%s[%s]", getClass().getName(), this.f11316d);
    }
}
