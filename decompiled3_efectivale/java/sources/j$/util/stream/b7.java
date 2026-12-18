package j$.util.stream;

import java.util.Comparator;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public abstract class b7 implements j$.util.i1 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f12554a;

    /* renamed from: b, reason: collision with root package name */
    public final a f12555b;

    /* renamed from: c, reason: collision with root package name */
    public Supplier f12556c;

    /* renamed from: d, reason: collision with root package name */
    public j$.util.i1 f12557d;

    /* renamed from: e, reason: collision with root package name */
    public k5 f12558e;

    /* renamed from: f, reason: collision with root package name */
    public BooleanSupplier f12559f;

    /* renamed from: g, reason: collision with root package name */
    public long f12560g;

    /* renamed from: h, reason: collision with root package name */
    public c f12561h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f12562i;

    public abstract void d();

    public abstract b7 e(j$.util.i1 i1Var);

    @Override // j$.util.i1
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return j$.util.c.e(this, i6);
    }

    public b7(a aVar, Supplier supplier, boolean z6) {
        this.f12555b = aVar;
        this.f12556c = supplier;
        this.f12557d = null;
        this.f12554a = z6;
    }

    public b7(a aVar, j$.util.i1 i1Var, boolean z6) {
        this.f12555b = aVar;
        this.f12556c = null;
        this.f12557d = i1Var;
        this.f12554a = z6;
    }

    public final void c() {
        if (this.f12557d == null) {
            this.f12557d = (j$.util.i1) this.f12556c.get();
            this.f12556c = null;
        }
    }

    public final boolean a() {
        c cVar = this.f12561h;
        if (cVar == null) {
            if (this.f12562i) {
                return false;
            }
            c();
            d();
            this.f12560g = 0L;
            this.f12558e.c(this.f12557d.getExactSizeIfKnown());
            return b();
        }
        long j6 = this.f12560g + 1;
        this.f12560g = j6;
        boolean z6 = j6 < cVar.count();
        if (z6) {
            return z6;
        }
        this.f12560g = 0L;
        this.f12561h.clear();
        return b();
    }

    @Override // j$.util.i1
    public j$.util.i1 trySplit() {
        if (!this.f12554a || this.f12561h != null || this.f12562i) {
            return null;
        }
        c();
        j$.util.i1 trySplit = this.f12557d.trySplit();
        if (trySplit == null) {
            return null;
        }
        return e(trySplit);
    }

    public final boolean b() {
        while (this.f12561h.count() == 0) {
            if (this.f12558e.e() || !this.f12559f.getAsBoolean()) {
                if (this.f12562i) {
                    return false;
                }
                this.f12558e.end();
                this.f12562i = true;
            }
        }
        return true;
    }

    @Override // j$.util.i1
    public final long estimateSize() {
        c();
        return this.f12557d.estimateSize();
    }

    @Override // j$.util.i1
    public final long getExactSizeIfKnown() {
        c();
        if (z6.SIZED.k(this.f12555b.f12532m)) {
            return this.f12557d.getExactSizeIfKnown();
        }
        return -1L;
    }

    @Override // j$.util.i1
    public final int characteristics() {
        c();
        int i6 = this.f12555b.f12532m;
        int i7 = i6 & ((~i6) >> 1) & z6.f12906j & z6.f12902f;
        return (i7 & 64) != 0 ? (i7 & (-16449)) | (this.f12557d.characteristics() & 16448) : i7;
    }

    @Override // j$.util.i1
    public final Comparator getComparator() {
        if (j$.util.c.e(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }

    public final String toString() {
        return String.format("%s[%s]", getClass().getName(), this.f12557d);
    }
}
