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
public final class G extends AbstractC1193a implements Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final G f10526c = new G();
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
    public final m B(int i6) {
        if (i6 == 0) {
            return J.BEFORE_BE;
        }
        if (i6 == 1) {
            return J.BE;
        }
        throw new RuntimeException("Invalid era: " + i6);
    }

    @Override // j$.time.chrono.l
    public final String q() {
        return "ThaiBuddhist";
    }

    @Override // j$.time.chrono.l
    public final String u() {
        return "buddhist";
    }

    @Override // j$.time.chrono.l
    public final InterfaceC1194b Q(int i6, int i7, int i8) {
        return new I(j$.time.g.b0(i6 - 543, i7, i8));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC1194b v(int i6, int i7) {
        return new I(j$.time.g.d0(i6 - 543, i7));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC1194b p(long j) {
        return new I(j$.time.g.c0(j));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC1194b M() {
        return new I(j$.time.g.F(j$.time.g.a0(j$.com.android.tools.r8.a.r())));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC1194b G(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof I) {
            return (I) temporalAccessor;
        }
        return new I(j$.time.g.F(temporalAccessor));
    }

    @Override // j$.time.chrono.l
    public final int C(m mVar, int i6) {
        if (mVar instanceof J) {
            return mVar == J.BE ? i6 : 1 - i6;
        }
        throw new ClassCastException("Era must be BuddhistEra");
    }

    private G() {
    }

    @Override // j$.time.chrono.l
    public final List z() {
        return j$.com.android.tools.r8.a.m(J.values());
    }

    @Override // j$.time.chrono.l
    public final j$.time.temporal.u y(j$.time.temporal.a aVar) {
        int i6 = F.f10525a[aVar.ordinal()];
        if (i6 == 1) {
            j$.time.temporal.u uVar = j$.time.temporal.a.PROLEPTIC_MONTH.f10691b;
            return j$.time.temporal.u.f(uVar.f10716a + 6516, uVar.f10719d + 6516);
        }
        if (i6 == 2) {
            j$.time.temporal.u uVar2 = j$.time.temporal.a.YEAR.f10691b;
            return j$.time.temporal.u.g((-(uVar2.f10716a + 543)) + 1, uVar2.f10719d + 543);
        }
        if (i6 != 3) {
            return aVar.f10691b;
        }
        j$.time.temporal.u uVar3 = j$.time.temporal.a.YEAR.f10691b;
        return j$.time.temporal.u.f(uVar3.f10716a + 543, uVar3.f10719d + 543);
    }

    @Override // j$.time.chrono.AbstractC1193a, j$.time.chrono.l
    public final InterfaceC1194b S(Map map, j$.time.format.x xVar) {
        return (I) super.S(map, xVar);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.l
    public final ChronoZonedDateTime T(Instant instant, ZoneId zoneId) {
        return k.F(this, instant, zoneId);
    }

    public Object writeReplace() {
        return new E((byte) 1, this);
    }
}
