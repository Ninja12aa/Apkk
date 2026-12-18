package j$.time.temporal;

/* loaded from: classes2.dex */
public enum i implements s {
    WEEK_BASED_YEARS("WeekBasedYears"),
    QUARTER_YEARS("QuarterYears");


    /* renamed from: a, reason: collision with root package name */
    public final String f12294a;

    static {
        j$.time.d.h(31556952L, 0);
        j$.time.d.h(7889238L, 0);
    }

    i(String str) {
        this.f12294a = str;
    }

    @Override // j$.time.temporal.s
    public final m h(m mVar, long j6) {
        int i6 = c.f12290a[ordinal()];
        if (i6 == 1) {
            return mVar.c(j$.com.android.tools.r8.a.A(mVar.h(r0), j6), j.f12297c);
        }
        if (i6 == 2) {
            return mVar.d(j6 / 4, b.YEARS).d((j6 % 4) * 3, b.MONTHS);
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f12294a;
    }
}
