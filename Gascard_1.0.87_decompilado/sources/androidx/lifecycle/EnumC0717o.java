package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.lifecycle.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0717o {
    private static final /* synthetic */ EnumC0717o[] $VALUES;
    public static final EnumC0717o CREATED;
    public static final EnumC0717o DESTROYED;
    public static final EnumC0717o INITIALIZED;
    public static final EnumC0717o RESUMED;
    public static final EnumC0717o STARTED;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, androidx.lifecycle.o] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, androidx.lifecycle.o] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, androidx.lifecycle.o] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, androidx.lifecycle.o] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, androidx.lifecycle.o] */
    static {
        ?? r02 = new Enum("DESTROYED", 0);
        DESTROYED = r02;
        ?? r12 = new Enum("INITIALIZED", 1);
        INITIALIZED = r12;
        ?? r22 = new Enum("CREATED", 2);
        CREATED = r22;
        ?? r32 = new Enum("STARTED", 3);
        STARTED = r32;
        ?? r42 = new Enum("RESUMED", 4);
        RESUMED = r42;
        $VALUES = new EnumC0717o[]{r02, r12, r22, r32, r42};
    }

    public static EnumC0717o valueOf(String str) {
        return (EnumC0717o) Enum.valueOf(EnumC0717o.class, str);
    }

    public static EnumC0717o[] values() {
        return (EnumC0717o[]) $VALUES.clone();
    }

    public final boolean a(EnumC0717o enumC0717o) {
        G5.i.f("state", enumC0717o);
        if (compareTo(enumC0717o) >= 0) {
            return true;
        }
        return false;
    }
}
