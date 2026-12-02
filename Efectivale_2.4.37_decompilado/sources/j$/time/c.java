package j$.time;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class c implements j$.time.temporal.n, j$.time.temporal.o {
    public static final c FRIDAY;
    public static final c MONDAY;
    public static final c SATURDAY;
    public static final c SUNDAY;
    public static final c THURSDAY;
    public static final c TUESDAY;
    public static final c WEDNESDAY;

    /* renamed from: a, reason: collision with root package name */
    public static final c[] f12134a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ c[] f12135b;

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f12135b.clone();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, j$.time.c] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Enum, j$.time.c] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, j$.time.c] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, j$.time.c] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, j$.time.c] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, j$.time.c] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Enum, j$.time.c] */
    static {
        ?? r02 = new Enum("MONDAY", 0);
        MONDAY = r02;
        ?? r12 = new Enum("TUESDAY", 1);
        TUESDAY = r12;
        ?? r32 = new Enum("WEDNESDAY", 2);
        WEDNESDAY = r32;
        ?? r52 = new Enum("THURSDAY", 3);
        THURSDAY = r52;
        ?? r7 = new Enum("FRIDAY", 4);
        FRIDAY = r7;
        ?? r9 = new Enum("SATURDAY", 5);
        SATURDAY = r9;
        ?? r11 = new Enum("SUNDAY", 6);
        SUNDAY = r11;
        f12135b = new c[]{r02, r12, r32, r52, r7, r9, r11};
        f12134a = values();
    }

    public static c B(int i6) {
        if (i6 < 1 || i6 > 7) {
            throw new RuntimeException("Invalid value for DayOfWeek: " + i6);
        }
        return f12134a[i6 - 1];
    }

    public final int getValue() {
        return ordinal() + 1;
    }

    @Override // j$.time.temporal.n
    public final boolean e(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? qVar == j$.time.temporal.a.DAY_OF_WEEK : qVar != null && qVar.h(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.DAY_OF_WEEK) {
            return qVar.j();
        }
        return j$.time.temporal.r.d(this, qVar);
    }

    @Override // j$.time.temporal.n
    public final int h(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.DAY_OF_WEEK) {
            return getValue();
        }
        return j$.time.temporal.r.a(this, qVar);
    }

    @Override // j$.time.temporal.n
    public final long v(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.DAY_OF_WEEK) {
            return getValue();
        }
        if (qVar instanceof j$.time.temporal.a) {
            throw new RuntimeException(b.a("Unsupported field: ", qVar));
        }
        return qVar.k(this);
    }

    @Override // j$.time.temporal.n
    public final Object k(j$.time.format.a aVar) {
        if (aVar == j$.time.temporal.r.f12310c) {
            return j$.time.temporal.b.DAYS;
        }
        return j$.time.temporal.r.c(this, aVar);
    }

    @Override // j$.time.temporal.o
    public final j$.time.temporal.m n(j$.time.temporal.m mVar) {
        return mVar.c(getValue(), j$.time.temporal.a.DAY_OF_WEEK);
    }
}
