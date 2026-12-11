package B4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: S, reason: collision with root package name */
    public static final e f392S;

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ e[] f393T;

    static {
        e eVar = new e("COMPLETE", 0);
        f392S = eVar;
        f393T = new e[]{eVar};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f393T.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "NotificationLite.Complete";
    }
}
