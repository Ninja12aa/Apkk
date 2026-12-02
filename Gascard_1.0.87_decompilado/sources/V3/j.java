package V3;

import a4.C0675d;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j extends C0675d {
    public static final i h0 = new i();

    /* renamed from: i0, reason: collision with root package name */
    public static final S3.s f4610i0 = new S3.s("closed");

    /* renamed from: e0, reason: collision with root package name */
    public final ArrayList f4611e0;

    /* renamed from: f0, reason: collision with root package name */
    public String f4612f0;

    /* renamed from: g0, reason: collision with root package name */
    public S3.n f4613g0;

    public j() {
        super(h0);
        this.f4611e0 = new ArrayList();
        this.f4613g0 = S3.p.f4068H;
    }

    @Override // a4.C0675d
    public final void E(double d6) {
        if (!this.f5497X && (Double.isNaN(d6) || Double.isInfinite(d6))) {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d6);
        }
        T(new S3.s(Double.valueOf(d6)));
    }

    @Override // a4.C0675d
    public final void F() {
        ArrayList arrayList = this.f4611e0;
        if (!arrayList.isEmpty() && this.f4612f0 == null) {
            if (S() instanceof S3.m) {
                arrayList.remove(arrayList.size() - 1);
                return;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // a4.C0675d
    public final void H(long j) {
        T(new S3.s(Long.valueOf(j)));
    }

    @Override // a4.C0675d
    public final void J() {
        S3.m mVar = new S3.m();
        T(mVar);
        this.f4611e0.add(mVar);
    }

    @Override // a4.C0675d
    public final void L(Boolean bool) {
        if (bool == null) {
            T(S3.p.f4068H);
        } else {
            T(new S3.s(bool));
        }
    }

    @Override // a4.C0675d
    public final void N(Number number) {
        if (number == null) {
            T(S3.p.f4068H);
            return;
        }
        if (!this.f5497X) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        T(new S3.s(number));
    }

    @Override // a4.C0675d
    public final void P(String str) {
        if (str == null) {
            T(S3.p.f4068H);
        } else {
            T(new S3.s(str));
        }
    }

    @Override // a4.C0675d
    public final void Q(boolean z3) {
        T(new S3.s(Boolean.valueOf(z3)));
    }

    public final S3.n S() {
        return (S3.n) this.f4611e0.get(r0.size() - 1);
    }

    public final void T(S3.n nVar) {
        if (this.f4612f0 != null) {
            if (!(nVar instanceof S3.p) || this.f5500a0) {
                S3.q qVar = (S3.q) S();
                qVar.f4069H.put(this.f4612f0, nVar);
            }
            this.f4612f0 = null;
            return;
        }
        if (this.f4611e0.isEmpty()) {
            this.f4613g0 = nVar;
            return;
        }
        S3.n S2 = S();
        if (S2 instanceof S3.m) {
            ((S3.m) S2).f4067H.add(nVar);
            return;
        }
        throw new IllegalStateException();
    }

    @Override // a4.C0675d
    public final void c(String str) {
        Objects.requireNonNull(str, "name == null");
        if (!this.f4611e0.isEmpty() && this.f4612f0 == null) {
            if (S() instanceof S3.q) {
                this.f4612f0 = str;
                return;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // a4.C0675d, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ArrayList arrayList = this.f4611e0;
        if (arrayList.isEmpty()) {
            arrayList.add(f4610i0);
            return;
        }
        throw new IOException("Incomplete document");
    }

    @Override // a4.C0675d
    public final void d() {
        S3.q qVar = new S3.q();
        T(qVar);
        this.f4611e0.add(qVar);
    }

    @Override // a4.C0675d
    public final void f() {
        ArrayList arrayList = this.f4611e0;
        if (!arrayList.isEmpty() && this.f4612f0 == null) {
            if (S() instanceof S3.q) {
                arrayList.remove(arrayList.size() - 1);
                return;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // a4.C0675d
    public final C0675d q() {
        T(S3.p.f4068H);
        return this;
    }

    @Override // a4.C0675d, java.io.Flushable
    public final void flush() {
    }
}
