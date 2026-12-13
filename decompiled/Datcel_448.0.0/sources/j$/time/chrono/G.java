package j$.time.chrono;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class G extends AbstractC0836a implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public static final G f13035d = new G();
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

    @Override // j$.time.chrono.l
    public final m P(int i9) {
        if (i9 == 0) {
            return J.BEFORE_BE;
        }
        if (i9 == 1) {
            return J.BE;
        }
        throw new j$.time.c("Invalid era: " + i9);
    }

    @Override // j$.time.chrono.l
    public final String t() {
        return "ThaiBuddhist";
    }

    @Override // j$.time.chrono.l
    public final String T() {
        return "buddhist";
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0837b G(int i9, int i10, int i11) {
        return new I(j$.time.h.l0(i9 - 543, i10, i11));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0837b A(int i9, int i10) {
        return new I(j$.time.h.o0(i9 - 543, i10));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0837b r(long j9) {
        return new I(j$.time.h.n0(j9));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0837b N() {
        return new I(j$.time.h.K(j$.time.h.k0(j$.time.b.c())));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0837b u(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof I) {
            return (I) temporalAccessor;
        }
        return new I(j$.time.h.K(temporalAccessor));
    }

    @Override // j$.time.chrono.l
    public final int x(m mVar, int i9) {
        if (mVar instanceof J) {
            return mVar == J.BE ? i9 : 1 - i9;
        }
        throw new ClassCastException("Era must be BuddhistEra");
    }

    private G() {
    }

    @Override // j$.time.chrono.l
    public final List D() {
        return j$.time.b.b(J.values());
    }

    @Override // j$.time.chrono.l
    public final j$.time.temporal.t W(j$.time.temporal.a aVar) {
        int i9 = F.f13034a[aVar.ordinal()];
        if (i9 == 1) {
            j$.time.temporal.t C8 = j$.time.temporal.a.PROLEPTIC_MONTH.C();
            return j$.time.temporal.t.j(C8.e() + 6516, C8.d() + 6516);
        }
        if (i9 == 2) {
            j$.time.temporal.t C9 = j$.time.temporal.a.YEAR.C();
            return j$.time.temporal.t.k((-(C9.e() + 543)) + 1, C9.d() + 543);
        }
        if (i9 == 3) {
            j$.time.temporal.t C10 = j$.time.temporal.a.YEAR.C();
            return j$.time.temporal.t.j(C10.e() + 543, C10.d() + 543);
        }
        return aVar.C();
    }

    @Override // j$.time.chrono.AbstractC0836a, j$.time.chrono.l
    public final InterfaceC0837b R(Map map, j$.time.format.y yVar) {
        return (I) super.R(map, yVar);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.l
    public final ChronoZonedDateTime y(Instant instant, ZoneId zoneId) {
        return k.K(this, instant, zoneId);
    }

    Object writeReplace() {
        return new E((byte) 1, this);
    }
}
