package j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class v {
    public static final v FULL;
    public static final v FULL_STANDALONE;
    public static final v NARROW;
    public static final v NARROW_STANDALONE;
    public static final v SHORT;
    public static final v SHORT_STANDALONE;

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ v[] f12250a;

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) f12250a.clone();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [j$.time.format.v, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [j$.time.format.v, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v1, types: [j$.time.format.v, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v1, types: [j$.time.format.v, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r7v1, types: [j$.time.format.v, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r9v1, types: [j$.time.format.v, java.lang.Enum] */
    static {
        ?? r02 = new Enum("FULL", 0);
        FULL = r02;
        ?? r12 = new Enum("FULL_STANDALONE", 1);
        FULL_STANDALONE = r12;
        ?? r32 = new Enum("SHORT", 2);
        SHORT = r32;
        ?? r52 = new Enum("SHORT_STANDALONE", 3);
        SHORT_STANDALONE = r52;
        ?? r7 = new Enum("NARROW", 4);
        NARROW = r7;
        ?? r9 = new Enum("NARROW_STANDALONE", 5);
        NARROW_STANDALONE = r9;
        f12250a = new v[]{r02, r12, r32, r52, r7, r9};
    }
}
