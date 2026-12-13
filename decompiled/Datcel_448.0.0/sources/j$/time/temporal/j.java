package j$.time.temporal;

import j$.time.format.y;
import java.util.HashMap;
import org.apache.tika.utils.StringUtils;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'JULIAN_DAY' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes2.dex */
final class j implements p {
    public static final j JULIAN_DAY;
    public static final j MODIFIED_JULIAN_DAY;
    public static final j RATA_DIE;

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ j[] f13209d;
    private static final long serialVersionUID = -7501623920830201812L;

    /* renamed from: a, reason: collision with root package name */
    private final transient String f13210a;

    /* renamed from: b, reason: collision with root package name */
    private final transient t f13211b;

    /* renamed from: c, reason: collision with root package name */
    private final transient long f13212c;

    @Override // j$.time.temporal.p
    public final boolean V() {
        return true;
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f13209d.clone();
    }

    static {
        ChronoUnit chronoUnit = ChronoUnit.DAYS;
        ChronoUnit chronoUnit2 = ChronoUnit.FOREVER;
        j jVar = new j("JULIAN_DAY", 0, "JulianDay", chronoUnit, chronoUnit2, 2440588L);
        JULIAN_DAY = jVar;
        j jVar2 = new j("MODIFIED_JULIAN_DAY", 1, "ModifiedJulianDay", chronoUnit, chronoUnit2, 40587L);
        MODIFIED_JULIAN_DAY = jVar2;
        j jVar3 = new j("RATA_DIE", 2, "RataDie", chronoUnit, chronoUnit2, 719163L);
        RATA_DIE = jVar3;
        f13209d = new j[]{jVar, jVar2, jVar3};
    }

    private j(String str, int i9, String str2, ChronoUnit chronoUnit, ChronoUnit chronoUnit2, long j9) {
        this.f13210a = str2;
        this.f13211b = t.j((-365243219162L) + j9, 365241780471L + j9);
        this.f13212c = j9;
    }

    @Override // j$.time.temporal.p
    public final t C() {
        return this.f13211b;
    }

    @Override // j$.time.temporal.p
    public final t K(TemporalAccessor temporalAccessor) {
        if (temporalAccessor.f(a.EPOCH_DAY)) {
            return this.f13211b;
        }
        throw new j$.time.c("Unsupported field: " + this);
    }

    @Override // j$.time.temporal.p
    public final boolean Y(TemporalAccessor temporalAccessor) {
        return temporalAccessor.f(a.EPOCH_DAY);
    }

    @Override // j$.time.temporal.p
    public final long s(TemporalAccessor temporalAccessor) {
        return temporalAccessor.g(a.EPOCH_DAY) + this.f13212c;
    }

    @Override // j$.time.temporal.p
    public final Temporal q(Temporal temporal, long j9) {
        if (!this.f13211b.i(j9)) {
            throw new j$.time.c("Invalid value: " + this.f13210a + StringUtils.SPACE + j9);
        }
        return temporal.b(Math.subtractExact(j9, this.f13212c), a.EPOCH_DAY);
    }

    @Override // j$.time.temporal.p
    public final TemporalAccessor U(HashMap hashMap, TemporalAccessor temporalAccessor, y yVar) {
        long longValue = ((Long) hashMap.remove(this)).longValue();
        j$.time.chrono.l F5 = j$.time.chrono.l.F(temporalAccessor);
        y yVar2 = y.LENIENT;
        long j9 = this.f13212c;
        if (yVar == yVar2) {
            return F5.r(Math.subtractExact(longValue, j9));
        }
        this.f13211b.b(longValue, this);
        return F5.r(longValue - j9);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f13210a;
    }
}
