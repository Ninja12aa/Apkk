package j$.time.chrono;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class r implements m {
    public static final r AH;

    /* renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ r[] f13070a;

    @Override // j$.time.chrono.m
    public final int q() {
        return 1;
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f13070a.clone();
    }

    static {
        r rVar = new r("AH", 0);
        AH = rVar;
        f13070a = new r[]{rVar};
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.t l(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.ERA) {
            return j$.time.temporal.t.j(1L, 1L);
        }
        return super.l(pVar);
    }
}
