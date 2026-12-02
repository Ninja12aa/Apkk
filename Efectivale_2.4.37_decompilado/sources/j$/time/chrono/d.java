package j$.time.chrono;

import java.io.Serializable;

/* loaded from: classes2.dex */
public abstract class d implements b, j$.time.temporal.m, j$.time.temporal.o, Serializable {
    private static final long serialVersionUID = 6282433883239719096L;

    public abstract b E(long j6);

    public abstract b F(long j6);

    public abstract b G(long j6);

    @Override // j$.time.chrono.b, j$.time.temporal.n
    public /* synthetic */ boolean e(j$.time.temporal.q qVar) {
        return j$.com.android.tools.r8.a.p(this, qVar);
    }

    @Override // j$.time.temporal.n
    public final /* synthetic */ int h(j$.time.temporal.q qVar) {
        return j$.time.temporal.r.a(this, qVar);
    }

    @Override // j$.time.temporal.n
    public /* synthetic */ j$.time.temporal.u j(j$.time.temporal.q qVar) {
        return j$.time.temporal.r.d(this, qVar);
    }

    @Override // j$.time.temporal.n
    public final /* synthetic */ Object k(j$.time.format.a aVar) {
        return j$.com.android.tools.r8.a.s(this, aVar);
    }

    @Override // j$.time.temporal.o
    public final /* synthetic */ j$.time.temporal.m n(j$.time.temporal.m mVar) {
        return j$.com.android.tools.r8.a.a(this, mVar);
    }

    @Override // java.lang.Comparable
    /* renamed from: z */
    public final /* synthetic */ int compareTo(b bVar) {
        return j$.com.android.tools.r8.a.i(this, bVar);
    }

    public static b B(m mVar, j$.time.temporal.m mVar2) {
        b bVar = (b) mVar2;
        if (mVar.equals(bVar.a())) {
            return bVar;
        }
        throw new ClassCastException("Chronology mismatch, expected: " + mVar.getId() + ", actual: " + bVar.a().getId());
    }

    @Override // j$.time.chrono.b
    public e x(j$.time.j jVar) {
        return new g(this, jVar);
    }

    @Override // j$.time.temporal.m
    public b d(long j6, j$.time.temporal.s sVar) {
        boolean z6 = sVar instanceof j$.time.temporal.b;
        if (!z6) {
            if (z6) {
                throw new RuntimeException("Unsupported unit: " + sVar);
            }
            return B(a(), sVar.h(this, j6));
        }
        switch (c.f12140a[((j$.time.temporal.b) sVar).ordinal()]) {
            case 1:
                return E(j6);
            case 2:
                return E(j$.com.android.tools.r8.a.z(j6, 7));
            case 3:
                return F(j6);
            case 4:
                return G(j6);
            case 5:
                return G(j$.com.android.tools.r8.a.z(j6, 10));
            case 6:
                return G(j$.com.android.tools.r8.a.z(j6, 100));
            case 7:
                return G(j$.com.android.tools.r8.a.z(j6, 1000));
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return c(j$.com.android.tools.r8.a.A(v(aVar), j6), (j$.time.temporal.q) aVar);
            default:
                throw new RuntimeException("Unsupported unit: " + sVar);
        }
    }

    public n C() {
        return a().p(j$.time.temporal.r.a(this, j$.time.temporal.a.ERA));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && j$.com.android.tools.r8.a.i(this, (b) obj) == 0;
    }

    @Override // j$.time.chrono.b
    public int hashCode() {
        long w6 = w();
        return ((int) (w6 ^ (w6 >>> 32))) ^ a().hashCode();
    }

    @Override // j$.time.temporal.m
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public b i(j$.time.temporal.o oVar) {
        return B(a(), oVar.n(this));
    }

    @Override // j$.time.chrono.b
    public final String toString() {
        long v6 = v(j$.time.temporal.a.YEAR_OF_ERA);
        long v7 = v(j$.time.temporal.a.MONTH_OF_YEAR);
        long v8 = v(j$.time.temporal.a.DAY_OF_MONTH);
        StringBuilder sb = new StringBuilder(30);
        sb.append(a().toString());
        sb.append(" ");
        sb.append(C());
        sb.append(" ");
        sb.append(v6);
        sb.append(v7 < 10 ? "-0" : "-");
        sb.append(v7);
        sb.append(v8 < 10 ? "-0" : "-");
        sb.append(v8);
        return sb.toString();
    }

    @Override // j$.time.temporal.m
    public b c(long j6, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            throw new RuntimeException(j$.time.b.a("Unsupported field: ", qVar));
        }
        return B(a(), qVar.n(this, j6));
    }

    @Override // j$.time.temporal.m
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public b r(long j6, j$.time.temporal.s sVar) {
        return B(a(), j$.time.temporal.r.b(this, j6, sVar));
    }

    @Override // j$.time.chrono.b
    public long w() {
        return v(j$.time.temporal.a.EPOCH_DAY);
    }
}
