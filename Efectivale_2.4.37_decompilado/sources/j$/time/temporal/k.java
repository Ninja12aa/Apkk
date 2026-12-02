package j$.time.temporal;

/* loaded from: classes2.dex */
public enum k implements q {
    JULIAN_DAY("JulianDay", 2440588),
    MODIFIED_JULIAN_DAY("ModifiedJulianDay", 40587),
    RATA_DIE("RataDie", 719163);

    private static final long serialVersionUID = -7501623920830201812L;

    /* renamed from: a, reason: collision with root package name */
    public final transient String f12302a;

    /* renamed from: b, reason: collision with root package name */
    public final transient u f12303b;

    /* renamed from: c, reason: collision with root package name */
    public final transient long f12304c;

    @Override // j$.time.temporal.q
    public final boolean isDateBased() {
        return true;
    }

    static {
        b bVar = b.NANOS;
    }

    k(String str, long j6) {
        this.f12302a = str;
        this.f12303b = u.e((-365243219162L) + j6, 365241780471L + j6);
        this.f12304c = j6;
    }

    @Override // j$.time.temporal.q
    public final u j() {
        return this.f12303b;
    }

    @Override // j$.time.temporal.q
    public final m n(m mVar, long j6) {
        if (!this.f12303b.d(j6)) {
            throw new RuntimeException("Invalid value: " + this.f12302a + " " + j6);
        }
        return mVar.c(j$.com.android.tools.r8.a.F(j6, this.f12304c), a.EPOCH_DAY);
    }

    @Override // j$.time.temporal.q
    public final boolean h(n nVar) {
        return nVar.e(a.EPOCH_DAY);
    }

    @Override // j$.time.temporal.q
    public final u i(n nVar) {
        if (nVar.e(a.EPOCH_DAY)) {
            return this.f12303b;
        }
        throw new RuntimeException("Unsupported field: " + this);
    }

    @Override // j$.time.temporal.q
    public final long k(n nVar) {
        return nVar.v(a.EPOCH_DAY) + this.f12304c;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f12302a;
    }
}
