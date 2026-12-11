package P1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: S, reason: collision with root package name */
    public static final a f2840S;

    /* renamed from: T, reason: collision with root package name */
    public static final a f2841T;

    /* renamed from: U, reason: collision with root package name */
    public static final a f2842U;

    /* renamed from: V, reason: collision with root package name */
    public static final a f2843V;

    /* renamed from: W, reason: collision with root package name */
    public static final a f2844W;

    /* renamed from: X, reason: collision with root package name */
    public static final a f2845X;

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ a[] f2846Y;

    static {
        a aVar = new a("Unknown", 0);
        f2840S = aVar;
        a aVar2 = new a("Analysis", 1);
        f2841T = aVar2;
        a aVar3 = new a("AnrReport", 2);
        f2842U = aVar3;
        a aVar4 = new a("CrashReport", 3);
        f2843V = aVar4;
        a aVar5 = new a("CrashShield", 4);
        f2844W = aVar5;
        a aVar6 = new a("ThreadCheck", 5);
        f2845X = aVar6;
        f2846Y = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f2846Y.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        return ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? ordinal != 5 ? "Unknown" : "ThreadCheck" : "CrashShield" : "CrashReport" : "AnrReport" : "Analysis";
    }
}
