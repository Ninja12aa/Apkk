package androidx.datastore.preferences.protobuf;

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
public final class F {
    private static final /* synthetic */ F[] $VALUES;
    public static final F BOOLEAN;
    public static final F BYTE_STRING;
    public static final F DOUBLE;
    public static final F ENUM;
    public static final F FLOAT;
    public static final F INT;
    public static final F LONG;
    public static final F MESSAGE;
    public static final F STRING;
    public static final F VOID;
    private final Class<?> boxedType;
    private final Object defaultDefault;
    private final Class<?> type;

    static {
        F f2 = new F("VOID", 0, Void.class, Void.class, null);
        VOID = f2;
        Class cls = Integer.TYPE;
        F f6 = new F("INT", 1, cls, Integer.class, 0);
        INT = f6;
        F f7 = new F("LONG", 2, Long.TYPE, Long.class, 0L);
        LONG = f7;
        F f8 = new F("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        FLOAT = f8;
        F f9 = new F("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        DOUBLE = f9;
        F f10 = new F("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        BOOLEAN = f10;
        F f11 = new F("STRING", 6, String.class, String.class, "");
        STRING = f11;
        F f12 = new F("BYTE_STRING", 7, C0684g.class, C0684g.class, C0684g.f5905M);
        BYTE_STRING = f12;
        F f13 = new F("ENUM", 8, cls, Integer.class, null);
        ENUM = f13;
        F f14 = new F("MESSAGE", 9, Object.class, Object.class, null);
        MESSAGE = f14;
        $VALUES = new F[]{f2, f6, f7, f8, f9, f10, f11, f12, f13, f14};
    }

    public F(String str, int i6, Class cls, Class cls2, Serializable serializable) {
        this.type = cls;
        this.boxedType = cls2;
        this.defaultDefault = serializable;
    }

    public static F valueOf(String str) {
        return (F) Enum.valueOf(F.class, str);
    }

    public static F[] values() {
        return (F[]) $VALUES.clone();
    }

    public final Class a() {
        return this.boxedType;
    }
}
