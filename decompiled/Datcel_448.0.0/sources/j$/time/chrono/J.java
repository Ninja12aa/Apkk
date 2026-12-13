package j$.time.chrono;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class J implements m {
    public static final J BE;
    public static final J BEFORE_BE;

    /* renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ J[] f13038a;

    public static J valueOf(String str) {
        return (J) Enum.valueOf(J.class, str);
    }

    public static J[] values() {
        return (J[]) f13038a.clone();
    }

    static {
        J j9 = new J("BEFORE_BE", 0);
        BEFORE_BE = j9;
        J j10 = new J("BE", 1);
        BE = j10;
        f13038a = new J[]{j9, j10};
    }

    @Override // j$.time.chrono.m
    public final int q() {
        return ordinal();
    }
}
