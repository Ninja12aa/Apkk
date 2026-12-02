package j$.time.temporal;

import j$.time.format.w;
import j$.time.format.x;
import java.util.Map;

/* loaded from: classes2.dex */
public enum k implements q {
    JULIAN_DAY("JulianDay", 2440588),
    MODIFIED_JULIAN_DAY("ModifiedJulianDay", 40587),
    RATA_DIE("RataDie", 719163);

    private static final long serialVersionUID = -7501623920830201812L;

    /* renamed from: a, reason: collision with root package name */
    public final transient String f10703a;

    /* renamed from: b, reason: collision with root package name */
    public final transient u f10704b;

    /* renamed from: c, reason: collision with root package name */
    public final transient long f10705c;

    @Override // j$.time.temporal.q
    public final boolean isDateBased() {
        return true;
    }

    static {
        b bVar = b.NANOS;
    }

    k(String str, long j) {
        this.f10703a = str;
        this.f10704b = u.f((-365243219162L) + j, 365241780471L + j);
        this.f10705c = j;
    }

    @Override // j$.time.temporal.q
    public final u I() {
        return this.f10704b;
    }

    @Override // j$.time.temporal.q
    public final m V(m mVar, long j) {
        if (!this.f10704b.e(j)) {
            throw new RuntimeException("Invalid value: " + this.f10703a + " " + j);
        }
        return mVar.c(j$.com.android.tools.r8.a.q(j, this.f10705c), a.EPOCH_DAY);
    }

    @Override // j$.time.temporal.q
    public final u A(TemporalAccessor temporalAccessor) {
        if (temporalAccessor.h(a.EPOCH_DAY)) {
            return this.f10704b;
        }
        throw new RuntimeException("Unsupported field: " + this);
    }

    @Override // j$.time.temporal.q
    public final boolean s(TemporalAccessor temporalAccessor) {
        return temporalAccessor.h(a.EPOCH_DAY);
    }

    @Override // j$.time.temporal.q
    public final long P(TemporalAccessor temporalAccessor) {
        return temporalAccessor.i(a.EPOCH_DAY) + this.f10705c;
    }

    @Override // j$.time.temporal.q
    public final TemporalAccessor F(Map map, w wVar, x xVar) {
        long longValue = ((Long) map.remove(this)).longValue();
        j$.time.chrono.l r6 = j$.time.chrono.l.r(wVar);
        x xVar2 = x.LENIENT;
        long j = this.f10705c;
        if (xVar == xVar2) {
            return r6.p(j$.com.android.tools.r8.a.q(longValue, j));
        }
        this.f10704b.b(longValue, this);
        return r6.p(longValue - j);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f10703a;
    }
}
