package m4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: S, reason: collision with root package name */
    public static final b f10949S;

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ b[] f10950T;

    static {
        b bVar = new b("track", 0);
        f10949S = bVar;
        f10950T = new b[]{bVar, new b("identify", 1)};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f10950T.clone();
    }
}
