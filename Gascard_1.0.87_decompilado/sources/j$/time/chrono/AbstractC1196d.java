package j$.time.chrono;

import java.io.Serializable;

/* renamed from: j$.time.chrono.d, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1196d implements InterfaceC1194b, j$.time.temporal.m, j$.time.temporal.n, Serializable {
    private static final long serialVersionUID = 6282433883239719096L;

    public abstract InterfaceC1194b A(long j);

    public abstract InterfaceC1194b F(long j);

    public abstract InterfaceC1194b I(long j);

    @Override // j$.time.chrono.InterfaceC1194b, j$.time.temporal.m
    public /* bridge */ /* synthetic */ j$.time.temporal.m a(long j, j$.time.temporal.s sVar) {
        return a(j, sVar);
    }

    public static InterfaceC1194b s(l lVar, j$.time.temporal.m mVar) {
        InterfaceC1194b interfaceC1194b = (InterfaceC1194b) mVar;
        if (lVar.equals(interfaceC1194b.f())) {
            return interfaceC1194b;
        }
        throw new ClassCastException("Chronology mismatch, expected: " + lVar.q() + ", actual: " + interfaceC1194b.f().q());
    }

    @Override // j$.time.temporal.m
    public InterfaceC1194b d(long j, j$.time.temporal.s sVar) {
        boolean z3 = sVar instanceof j$.time.temporal.b;
        if (!z3) {
            if (!z3) {
                return s(f(), sVar.s(this, j));
            }
            throw new RuntimeException("Unsupported unit: " + sVar);
        }
        switch (AbstractC1195c.f10532a[((j$.time.temporal.b) sVar).ordinal()]) {
            case 1:
                return A(j);
            case 2:
                return A(Math.multiplyExact(j, 7));
            case 3:
                return F(j);
            case 4:
                return I(j);
            case 5:
                return I(Math.multiplyExact(j, 10));
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return I(Math.multiplyExact(j, 100));
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return I(Math.multiplyExact(j, 1000));
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return c(j$.com.android.tools.r8.a.a(i(aVar), j), (j$.time.temporal.q) aVar);
            default:
                throw new RuntimeException("Unsupported unit: " + sVar);
        }
    }

    @Override // j$.time.chrono.InterfaceC1194b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterfaceC1194b) && compareTo((InterfaceC1194b) obj) == 0;
    }

    @Override // j$.time.chrono.InterfaceC1194b
    public int hashCode() {
        long K6 = K();
        return ((int) (K6 ^ (K6 >>> 32))) ^ f().hashCode();
    }

    @Override // j$.time.temporal.m
    public InterfaceC1194b m(j$.time.temporal.n nVar) {
        return s(f(), nVar.e(this));
    }

    @Override // j$.time.chrono.InterfaceC1194b
    public final String toString() {
        long i6 = i(j$.time.temporal.a.YEAR_OF_ERA);
        long i7 = i(j$.time.temporal.a.MONTH_OF_YEAR);
        long i8 = i(j$.time.temporal.a.DAY_OF_MONTH);
        StringBuilder sb = new StringBuilder(30);
        sb.append(f().toString());
        sb.append(" ");
        sb.append(N());
        sb.append(" ");
        sb.append(i6);
        sb.append(i7 < 10 ? "-0" : "-");
        sb.append(i7);
        sb.append(i8 < 10 ? "-0" : "-");
        sb.append(i8);
        return sb.toString();
    }

    @Override // j$.time.temporal.m
    public InterfaceC1194b c(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            throw new RuntimeException(j$.time.c.a("Unsupported field: ", qVar));
        }
        return s(f(), qVar.V(this, j));
    }

    @Override // j$.time.chrono.InterfaceC1194b
    public InterfaceC1194b R(j$.time.temporal.p pVar) {
        return s(f(), pVar.s(this));
    }
}
