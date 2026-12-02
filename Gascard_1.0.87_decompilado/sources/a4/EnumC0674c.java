package a4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: a4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0674c {
    private static final /* synthetic */ EnumC0674c[] $VALUES;
    public static final EnumC0674c BEGIN_ARRAY;
    public static final EnumC0674c BEGIN_OBJECT;
    public static final EnumC0674c BOOLEAN;
    public static final EnumC0674c END_ARRAY;
    public static final EnumC0674c END_DOCUMENT;
    public static final EnumC0674c END_OBJECT;
    public static final EnumC0674c NAME;
    public static final EnumC0674c NULL;
    public static final EnumC0674c NUMBER;
    public static final EnumC0674c STRING;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, a4.c] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, a4.c] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, a4.c] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, a4.c] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, a4.c] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, a4.c] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, a4.c] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Enum, a4.c] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Enum, a4.c] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Enum, a4.c] */
    static {
        ?? r02 = new Enum("BEGIN_ARRAY", 0);
        BEGIN_ARRAY = r02;
        ?? r12 = new Enum("END_ARRAY", 1);
        END_ARRAY = r12;
        ?? r22 = new Enum("BEGIN_OBJECT", 2);
        BEGIN_OBJECT = r22;
        ?? r32 = new Enum("END_OBJECT", 3);
        END_OBJECT = r32;
        ?? r42 = new Enum("NAME", 4);
        NAME = r42;
        ?? r52 = new Enum("STRING", 5);
        STRING = r52;
        ?? r6 = new Enum("NUMBER", 6);
        NUMBER = r6;
        ?? r7 = new Enum("BOOLEAN", 7);
        BOOLEAN = r7;
        ?? r8 = new Enum("NULL", 8);
        NULL = r8;
        ?? r9 = new Enum("END_DOCUMENT", 9);
        END_DOCUMENT = r9;
        $VALUES = new EnumC0674c[]{r02, r12, r22, r32, r42, r52, r6, r7, r8, r9};
    }

    public static EnumC0674c valueOf(String str) {
        return (EnumC0674c) Enum.valueOf(EnumC0674c.class, str);
    }

    public static EnumC0674c[] values() {
        return (EnumC0674c[]) $VALUES.clone();
    }
}
