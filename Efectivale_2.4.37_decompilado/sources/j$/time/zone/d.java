package j$.time.zone;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class d {
    public static final d STANDARD;
    public static final d UTC;
    public static final d WALL;

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ d[] f12339a;

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f12339a.clone();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, j$.time.zone.d] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, j$.time.zone.d] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, j$.time.zone.d] */
    static {
        ?? r02 = new Enum("UTC", 0);
        UTC = r02;
        ?? r12 = new Enum("WALL", 1);
        WALL = r12;
        ?? r32 = new Enum("STANDARD", 2);
        STANDARD = r32;
        f12339a = new d[]{r02, r12, r32};
    }
}
