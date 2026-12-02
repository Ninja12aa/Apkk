package j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class b0 extends a implements Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final b0 f12139c = new b0();
    private static final long serialVersionUID = 1039765215346859963L;

    @Override // j$.time.chrono.m
    public final String getId() {
        return "Minguo";
    }

    @Override // j$.time.chrono.m
    public final n p(int i6) {
        if (i6 == 0) {
            return e0.BEFORE_ROC;
        }
        if (i6 == 1) {
            return e0.ROC;
        }
        throw new RuntimeException("Invalid era: " + i6);
    }

    @Override // j$.time.chrono.m
    public final String m() {
        return "roc";
    }

    @Override // j$.time.chrono.m
    public final b s(j$.time.temporal.n nVar) {
        if (nVar instanceof d0) {
            return (d0) nVar;
        }
        return new d0(j$.time.g.D(nVar));
    }

    public final j$.time.temporal.u i(j$.time.temporal.a aVar) {
        int i6 = a0.f12138a[aVar.ordinal()];
        if (i6 == 1) {
            j$.time.temporal.u uVar = j$.time.temporal.a.PROLEPTIC_MONTH.f12290b;
            return j$.time.temporal.u.e(uVar.f12315a - 22932, uVar.f12318d - 22932);
        }
        if (i6 == 2) {
            j$.time.temporal.u uVar2 = j$.time.temporal.a.YEAR.f12290b;
            return j$.time.temporal.u.f(uVar2.f12318d - 1911, (-uVar2.f12315a) + 1912);
        }
        if (i6 != 3) {
            return aVar.f12290b;
        }
        j$.time.temporal.u uVar3 = j$.time.temporal.a.YEAR.f12290b;
        return j$.time.temporal.u.e(uVar3.f12315a - 1911, uVar3.f12318d - 1911);
    }

    private b0() {
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public Object writeReplace() {
        return new f0((byte) 1, this);
    }
}
