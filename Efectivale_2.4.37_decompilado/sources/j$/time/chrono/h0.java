package j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class h0 extends a implements Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final h0 f12155c = new h0();
    private static final long serialVersionUID = 2775954514031616474L;

    static {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        hashMap.put("en", new String[]{"BB", "BE"});
        hashMap.put("th", new String[]{"BB", "BE"});
        hashMap2.put("en", new String[]{"B.B.", "B.E."});
        hashMap2.put("th", new String[]{"พ.ศ.", "ปีก่อนคริสต์กาลที่"});
        hashMap3.put("en", new String[]{"Before Buddhist", "Budhhist Era"});
        hashMap3.put("th", new String[]{"พุทธศักราช", "ปีก่อนคริสต์กาลที่"});
    }

    @Override // j$.time.chrono.m
    public final n p(int i6) {
        if (i6 == 0) {
            return k0.BEFORE_BE;
        }
        if (i6 == 1) {
            return k0.BE;
        }
        throw new RuntimeException("Invalid era: " + i6);
    }

    @Override // j$.time.chrono.m
    public final String getId() {
        return "ThaiBuddhist";
    }

    @Override // j$.time.chrono.m
    public final String m() {
        return "buddhist";
    }

    @Override // j$.time.chrono.m
    public final b s(j$.time.temporal.n nVar) {
        if (nVar instanceof j0) {
            return (j0) nVar;
        }
        return new j0(j$.time.g.D(nVar));
    }

    private h0() {
    }

    public final j$.time.temporal.u i(j$.time.temporal.a aVar) {
        int i6 = g0.f12149a[aVar.ordinal()];
        if (i6 == 1) {
            j$.time.temporal.u uVar = j$.time.temporal.a.PROLEPTIC_MONTH.f12290b;
            return j$.time.temporal.u.e(uVar.f12315a + 6516, uVar.f12318d + 6516);
        }
        if (i6 == 2) {
            j$.time.temporal.u uVar2 = j$.time.temporal.a.YEAR.f12290b;
            return j$.time.temporal.u.f((-(uVar2.f12315a + 543)) + 1, uVar2.f12318d + 543);
        }
        if (i6 != 3) {
            return aVar.f12290b;
        }
        j$.time.temporal.u uVar3 = j$.time.temporal.a.YEAR.f12290b;
        return j$.time.temporal.u.e(uVar3.f12315a + 543, uVar3.f12318d + 543);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public Object writeReplace() {
        return new f0((byte) 1, this);
    }
}
