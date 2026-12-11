package X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: S, reason: collision with root package name */
    public static final b f3642S;

    /* renamed from: T, reason: collision with root package name */
    public static final b f3643T;

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ b[] f3644U;

    static {
        b bVar = new b("ACTIVE", 0);
        f3642S = bVar;
        b bVar2 = new b("INACTIVE", 1);
        f3643T = bVar2;
        f3644U = new b[]{bVar, bVar2};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f3644U.clone();
    }
}
