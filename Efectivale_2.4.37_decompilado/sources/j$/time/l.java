package j$.time;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class l implements j$.time.temporal.n, j$.time.temporal.o {
    public static final l APRIL;
    public static final l AUGUST;
    public static final l DECEMBER;
    public static final l FEBRUARY;
    public static final l JANUARY;
    public static final l JULY;
    public static final l JUNE;
    public static final l MARCH;
    public static final l MAY;
    public static final l NOVEMBER;
    public static final l OCTOBER;
    public static final l SEPTEMBER;

    /* renamed from: a, reason: collision with root package name */
    public static final l[] f12268a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ l[] f12269b;

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f12269b.clone();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, j$.time.l] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Enum, j$.time.l] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Enum, j$.time.l] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Enum, j$.time.l] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, j$.time.l] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Enum, j$.time.l] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, j$.time.l] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Enum, j$.time.l] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, j$.time.l] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Enum, j$.time.l] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, j$.time.l] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Enum, j$.time.l] */
    static {
        ?? r02 = new Enum("JANUARY", 0);
        JANUARY = r02;
        ?? r12 = new Enum("FEBRUARY", 1);
        FEBRUARY = r12;
        ?? r32 = new Enum("MARCH", 2);
        MARCH = r32;
        ?? r52 = new Enum("APRIL", 3);
        APRIL = r52;
        ?? r7 = new Enum("MAY", 4);
        MAY = r7;
        ?? r9 = new Enum("JUNE", 5);
        JUNE = r9;
        ?? r11 = new Enum("JULY", 6);
        JULY = r11;
        ?? r13 = new Enum("AUGUST", 7);
        AUGUST = r13;
        ?? r15 = new Enum("SEPTEMBER", 8);
        SEPTEMBER = r15;
        ?? r22 = new Enum("OCTOBER", 9);
        OCTOBER = r22;
        ?? r42 = new Enum("NOVEMBER", 10);
        NOVEMBER = r42;
        ?? r6 = new Enum("DECEMBER", 11);
        DECEMBER = r6;
        f12269b = new l[]{r02, r12, r32, r52, r7, r9, r11, r13, r15, r22, r42, r6};
        f12268a = values();
    }

    public static l E(int i6) {
        if (i6 < 1 || i6 > 12) {
            throw new RuntimeException("Invalid value for MonthOfYear: " + i6);
        }
        return f12268a[i6 - 1];
    }

    public final int getValue() {
        return ordinal() + 1;
    }

    @Override // j$.time.temporal.n
    public final boolean e(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? qVar == j$.time.temporal.a.MONTH_OF_YEAR : qVar != null && qVar.h(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.MONTH_OF_YEAR) {
            return qVar.j();
        }
        return j$.time.temporal.r.d(this, qVar);
    }

    @Override // j$.time.temporal.n
    public final int h(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.MONTH_OF_YEAR) {
            return getValue();
        }
        return j$.time.temporal.r.a(this, qVar);
    }

    @Override // j$.time.temporal.n
    public final long v(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.MONTH_OF_YEAR) {
            return getValue();
        }
        if (qVar instanceof j$.time.temporal.a) {
            throw new RuntimeException(b.a("Unsupported field: ", qVar));
        }
        return qVar.k(this);
    }

    public final int C(boolean z6) {
        int i6 = k.f12267a[ordinal()];
        return i6 != 1 ? (i6 == 2 || i6 == 3 || i6 == 4 || i6 == 5) ? 30 : 31 : z6 ? 29 : 28;
    }

    public final int D() {
        int i6 = k.f12267a[ordinal()];
        if (i6 != 1) {
            return (i6 == 2 || i6 == 3 || i6 == 4 || i6 == 5) ? 30 : 31;
        }
        return 29;
    }

    public final int B(boolean z6) {
        switch (k.f12267a[ordinal()]) {
            case 1:
                return 32;
            case 2:
                return (z6 ? 1 : 0) + 91;
            case 3:
                return (z6 ? 1 : 0) + 152;
            case 4:
                return (z6 ? 1 : 0) + 244;
            case 5:
                return (z6 ? 1 : 0) + 305;
            case 6:
                return 1;
            case 7:
                return (z6 ? 1 : 0) + 60;
            case 8:
                return (z6 ? 1 : 0) + 121;
            case 9:
                return (z6 ? 1 : 0) + 182;
            case 10:
                return (z6 ? 1 : 0) + 213;
            case 11:
                return (z6 ? 1 : 0) + 274;
            default:
                return (z6 ? 1 : 0) + 335;
        }
    }

    @Override // j$.time.temporal.n
    public final Object k(j$.time.format.a aVar) {
        if (aVar == j$.time.temporal.r.f12309b) {
            return j$.time.chrono.t.f12181c;
        }
        if (aVar == j$.time.temporal.r.f12310c) {
            return j$.time.temporal.b.MONTHS;
        }
        return j$.time.temporal.r.c(this, aVar);
    }

    @Override // j$.time.temporal.o
    public final j$.time.temporal.m n(j$.time.temporal.m mVar) {
        if (!j$.com.android.tools.r8.a.y(mVar).equals(j$.time.chrono.t.f12181c)) {
            throw new RuntimeException("Adjustment only supported on ISO date-time");
        }
        return mVar.c(getValue(), j$.time.temporal.a.MONTH_OF_YEAR);
    }
}
