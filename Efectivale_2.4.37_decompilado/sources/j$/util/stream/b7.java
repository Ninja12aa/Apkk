package j$.util.stream;

import java.util.Comparator;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public abstract class b7 implements j$.util.i1 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f12557a;

    /* renamed from: b, reason: collision with root package name */
    public final a f12558b;

    /* renamed from: c, reason: collision with root package name */
    public Supplier f12559c;

    /* renamed from: d, reason: collision with root package name */
    public j$.util.i1 f12560d;

    /* renamed from: e, reason: collision with root package name */
    public k5 f12561e;

    /* renamed from: f, reason: collision with root package name */
    public BooleanSupplier f12562f;

    /* renamed from: g, reason: collision with root package name */
    public long f12563g;

    /* renamed from: h, reason: collision with root package name */
    public c f12564h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f12565i;

    public abstract void d();

    public abstract b7 e(j$.util.i1 i1Var);

    @Override // j$.util.i1
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return j$.util.c.e(this, i6);
    }

    public b7(a aVar, Supplier supplier, boolean z6) {
        this.f12558b = aVar;
        this.f12559c = supplier;
        this.f12560d = null;
        this.f12557a = z6;
    }

    public b7(a aVar, j$.util.i1 i1Var, boolean z6) {
        this.f12558b = aVar;
        this.f12559c = null;
        this.f12560d = i1Var;
        this.f12557a = z6;
    }

    public final void c() {
        if (this.f12560d == null) {
            this.f12560d = (j$.util.i1) this.f12559c.get();
            this.f12559c = null;
        }
    }

    public final boolean a() {
        c cVar = this.f12564h;
        if (cVar == null) {
            if (this.f12565i) {
                return false;
            }
            c();
            d();
            this.f12563g = 0L;
            this.f12561e.c(this.f12560d.getExactSizeIfKnown());
            return b();
        }
        long j6 = this.f12563g + 1;
        this.f12563g = j6;
        boolean z6 = j6 < cVar.count();
        if (z6) {
            return z6;
        }
        this.f12563g = 0L;
        this.f12564h.clear();
        return b();
    }

    @Override // j$.util.i1
    public j$.util.i1 trySplit() {
        if (!this.f12557a || this.f12564h != null || this.f12565i) {
            return null;
        }
        c();
        j$.util.i1 trySplit = this.f12560d.trySplit();
        if (trySplit == null) {
            return null;
        }
        return e(trySplit);
    }

    public final boolean b() {
        while (this.f12564h.count() == 0) {
            if (this.f12561e.e() || !this.f12562f.getAsBoolean()) {
                if (this.f12565i) {
                    return false;
                }
                this.f12561e.end();
                this.f12565i = true;
            }
        }
        return true;
    }

    @Override // j$.util.i1
    public final long estimateSize() {
        c();
        return this.f12560d.estimateSize();
    }

    @Override // j$.util.i1
    public final long getExactSizeIfKnown() {
        c();
        if (z6.SIZED.k(this.f12558b.f12535m)) {
            return this.f12560d.getExactSizeIfKnown();
        }
        return -1L;
    }

    @Override // j$.util.i1
    public final int characteristics() {
        c();
        int i6 = this.f12558b.f12535m;
        int i7 = i6 & ((~i6) >> 1) & z6.f12909j & z6.f12905f;
        return (i7 & 64) != 0 ? (i7 & (-16449)) | (this.f12560d.characteristics() & 16448) : i7;
    }

    @Override // j$.util.i1
    public final Comparator getComparator() {
        if (j$.util.c.e(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }

    public final String toString() {
        return String.format("%s[%s]", getClass().getName(), this.f12560d);
    }
}
