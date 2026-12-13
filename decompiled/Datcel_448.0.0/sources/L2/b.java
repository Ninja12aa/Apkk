package L2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f4311a;

    /* renamed from: b, reason: collision with root package name */
    public static final b f4312b;

    /* renamed from: c, reason: collision with root package name */
    public static final b f4313c;

    /* renamed from: d, reason: collision with root package name */
    public static final b f4314d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f4315e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f4316f;

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ b[] f4317t;

    static {
        b bVar = new b("Unknown", 0);
        f4311a = bVar;
        b bVar2 = new b("Analysis", 1);
        f4312b = bVar2;
        b bVar3 = new b("AnrReport", 2);
        f4313c = bVar3;
        b bVar4 = new b("CrashReport", 3);
        f4314d = bVar4;
        b bVar5 = new b("CrashShield", 4);
        f4315e = bVar5;
        b bVar6 = new b("ThreadCheck", 5);
        f4316f = bVar6;
        f4317t = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f4317t.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        return ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? ordinal != 5 ? "Unknown" : "ThreadCheck" : "CrashShield" : "CrashReport" : "AnrReport" : "Analysis";
    }
}
