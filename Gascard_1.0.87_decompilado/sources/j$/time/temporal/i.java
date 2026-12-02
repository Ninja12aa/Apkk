package j$.time.temporal;

/* loaded from: classes2.dex */
public enum i implements s {
    WEEK_BASED_YEARS("WeekBasedYears"),
    QUARTER_YEARS("QuarterYears");


    /* renamed from: a, reason: collision with root package name */
    public final String f10698a;

    static {
        j$.time.d.A(31556952L, 0);
        j$.time.d.A(7889238L, 0);
    }

    i(String str) {
        this.f10698a = str;
    }

    @Override // j$.time.temporal.s
    public final m s(m mVar, long j) {
        int i6 = c.f10694a[ordinal()];
        if (i6 == 1) {
            return mVar.c(j$.com.android.tools.r8.a.a(mVar.g(r0), j), j.f10701c);
        }
        if (i6 == 2) {
            return mVar.d(j / 4, b.YEARS).d((j % 4) * 3, b.MONTHS);
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f10698a;
    }
}
