package com.google.crypto.tink.shaded.protobuf;

import java.io.Serializable;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class H {
    private static final /* synthetic */ H[] $VALUES;
    public static final H BOOLEAN;
    public static final H BYTE_STRING;
    public static final H DOUBLE;
    public static final H ENUM;
    public static final H FLOAT;
    public static final H INT;
    public static final H LONG;
    public static final H MESSAGE;
    public static final H STRING;
    public static final H VOID;
    private final Class<?> boxedType;
    private final Object defaultDefault;
    private final Class<?> type;

    static {
        H h6 = new H("VOID", 0, Void.class, Void.class, null);
        VOID = h6;
        Class cls = Integer.TYPE;
        H h7 = new H("INT", 1, cls, Integer.class, 0);
        INT = h7;
        H h8 = new H("LONG", 2, Long.TYPE, Long.class, 0L);
        LONG = h8;
        H h9 = new H("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        FLOAT = h9;
        H h10 = new H("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        DOUBLE = h10;
        H h11 = new H("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        BOOLEAN = h11;
        H h12 = new H("STRING", 6, String.class, String.class, "");
        STRING = h12;
        H h13 = new H("BYTE_STRING", 7, AbstractC0880h.class, AbstractC0880h.class, AbstractC0880h.f7017L);
        BYTE_STRING = h13;
        H h14 = new H("ENUM", 8, cls, Integer.class, null);
        ENUM = h14;
        H h15 = new H("MESSAGE", 9, Object.class, Object.class, null);
        MESSAGE = h15;
        $VALUES = new H[]{h6, h7, h8, h9, h10, h11, h12, h13, h14, h15};
    }

    public H(String str, int i6, Class cls, Class cls2, Serializable serializable) {
        this.type = cls;
        this.boxedType = cls2;
        this.defaultDefault = serializable;
    }

    public static H valueOf(String str) {
        return (H) Enum.valueOf(H.class, str);
    }

    public static H[] values() {
        return (H[]) $VALUES.clone();
    }

    public final Class a() {
        return this.boxedType;
    }
}
