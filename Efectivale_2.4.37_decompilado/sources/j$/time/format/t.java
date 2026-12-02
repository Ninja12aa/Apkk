package j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class t {
    public static final t LENIENT;
    public static final t SMART;
    public static final t STRICT;

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ t[] f12248a;

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f12248a.clone();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, j$.time.format.t] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, j$.time.format.t] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, j$.time.format.t] */
    static {
        ?? r02 = new Enum("STRICT", 0);
        STRICT = r02;
        ?? r12 = new Enum("SMART", 1);
        SMART = r12;
        ?? r32 = new Enum("LENIENT", 2);
        LENIENT = r32;
        f12248a = new t[]{r02, r12, r32};
    }
}
