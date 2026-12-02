package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Type;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DOUBLE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.datastore.preferences.protobuf.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0699w {
    private static final /* synthetic */ EnumC0699w[] $VALUES;
    public static final EnumC0699w BOOL;
    public static final EnumC0699w BOOL_LIST;
    public static final EnumC0699w BOOL_LIST_PACKED;
    public static final EnumC0699w BYTES;
    public static final EnumC0699w BYTES_LIST;
    public static final EnumC0699w DOUBLE;
    public static final EnumC0699w DOUBLE_LIST;
    public static final EnumC0699w DOUBLE_LIST_PACKED;
    private static final Type[] EMPTY_TYPES;
    public static final EnumC0699w ENUM;
    public static final EnumC0699w ENUM_LIST;
    public static final EnumC0699w ENUM_LIST_PACKED;
    public static final EnumC0699w FIXED32;
    public static final EnumC0699w FIXED32_LIST;
    public static final EnumC0699w FIXED32_LIST_PACKED;
    public static final EnumC0699w FIXED64;
    public static final EnumC0699w FIXED64_LIST;
    public static final EnumC0699w FIXED64_LIST_PACKED;
    public static final EnumC0699w FLOAT;
    public static final EnumC0699w FLOAT_LIST;
    public static final EnumC0699w FLOAT_LIST_PACKED;
    public static final EnumC0699w GROUP;
    public static final EnumC0699w GROUP_LIST;
    public static final EnumC0699w INT32;
    public static final EnumC0699w INT32_LIST;
    public static final EnumC0699w INT32_LIST_PACKED;
    public static final EnumC0699w INT64;
    public static final EnumC0699w INT64_LIST;
    public static final EnumC0699w INT64_LIST_PACKED;
    public static final EnumC0699w MAP;
    public static final EnumC0699w MESSAGE;
    public static final EnumC0699w MESSAGE_LIST;
    public static final EnumC0699w SFIXED32;
    public static final EnumC0699w SFIXED32_LIST;
    public static final EnumC0699w SFIXED32_LIST_PACKED;
    public static final EnumC0699w SFIXED64;
    public static final EnumC0699w SFIXED64_LIST;
    public static final EnumC0699w SFIXED64_LIST_PACKED;
    public static final EnumC0699w SINT32;
    public static final EnumC0699w SINT32_LIST;
    public static final EnumC0699w SINT32_LIST_PACKED;
    public static final EnumC0699w SINT64;
    public static final EnumC0699w SINT64_LIST;
    public static final EnumC0699w SINT64_LIST_PACKED;
    public static final EnumC0699w STRING;
    public static final EnumC0699w STRING_LIST;
    public static final EnumC0699w UINT32;
    public static final EnumC0699w UINT32_LIST;
    public static final EnumC0699w UINT32_LIST_PACKED;
    public static final EnumC0699w UINT64;
    public static final EnumC0699w UINT64_LIST;
    public static final EnumC0699w UINT64_LIST_PACKED;
    private static final EnumC0699w[] VALUES;
    private final EnumC0698v collection;
    private final Class<?> elementType;
    private final int id;
    private final F javaType;
    private final boolean primitiveScalar;

    static {
        EnumC0698v enumC0698v = EnumC0698v.SCALAR;
        F f2 = F.DOUBLE;
        EnumC0699w enumC0699w = new EnumC0699w("DOUBLE", 0, 0, enumC0698v, f2);
        DOUBLE = enumC0699w;
        F f6 = F.FLOAT;
        EnumC0699w enumC0699w2 = new EnumC0699w("FLOAT", 1, 1, enumC0698v, f6);
        FLOAT = enumC0699w2;
        F f7 = F.LONG;
        EnumC0699w enumC0699w3 = new EnumC0699w("INT64", 2, 2, enumC0698v, f7);
        INT64 = enumC0699w3;
        EnumC0699w enumC0699w4 = new EnumC0699w("UINT64", 3, 3, enumC0698v, f7);
        UINT64 = enumC0699w4;
        F f8 = F.INT;
        EnumC0699w enumC0699w5 = new EnumC0699w("INT32", 4, 4, enumC0698v, f8);
        INT32 = enumC0699w5;
        EnumC0699w enumC0699w6 = new EnumC0699w("FIXED64", 5, 5, enumC0698v, f7);
        FIXED64 = enumC0699w6;
        EnumC0699w enumC0699w7 = new EnumC0699w("FIXED32", 6, 6, enumC0698v, f8);
        FIXED32 = enumC0699w7;
        F f9 = F.BOOLEAN;
        EnumC0699w enumC0699w8 = new EnumC0699w("BOOL", 7, 7, enumC0698v, f9);
        BOOL = enumC0699w8;
        F f10 = F.STRING;
        EnumC0699w enumC0699w9 = new EnumC0699w("STRING", 8, 8, enumC0698v, f10);
        STRING = enumC0699w9;
        F f11 = F.MESSAGE;
        EnumC0699w enumC0699w10 = new EnumC0699w("MESSAGE", 9, 9, enumC0698v, f11);
        MESSAGE = enumC0699w10;
        F f12 = F.BYTE_STRING;
        EnumC0699w enumC0699w11 = new EnumC0699w("BYTES", 10, 10, enumC0698v, f12);
        BYTES = enumC0699w11;
        EnumC0699w enumC0699w12 = new EnumC0699w("UINT32", 11, 11, enumC0698v, f8);
        UINT32 = enumC0699w12;
        F f13 = F.ENUM;
        EnumC0699w enumC0699w13 = new EnumC0699w("ENUM", 12, 12, enumC0698v, f13);
        ENUM = enumC0699w13;
        EnumC0699w enumC0699w14 = new EnumC0699w("SFIXED32", 13, 13, enumC0698v, f8);
        SFIXED32 = enumC0699w14;
        EnumC0699w enumC0699w15 = new EnumC0699w("SFIXED64", 14, 14, enumC0698v, f7);
        SFIXED64 = enumC0699w15;
        EnumC0699w enumC0699w16 = new EnumC0699w("SINT32", 15, 15, enumC0698v, f8);
        SINT32 = enumC0699w16;
        EnumC0699w enumC0699w17 = new EnumC0699w("SINT64", 16, 16, enumC0698v, f7);
        SINT64 = enumC0699w17;
        EnumC0699w enumC0699w18 = new EnumC0699w("GROUP", 17, 17, enumC0698v, f11);
        GROUP = enumC0699w18;
        EnumC0698v enumC0698v2 = EnumC0698v.VECTOR;
        EnumC0699w enumC0699w19 = new EnumC0699w("DOUBLE_LIST", 18, 18, enumC0698v2, f2);
        DOUBLE_LIST = enumC0699w19;
        EnumC0699w enumC0699w20 = new EnumC0699w("FLOAT_LIST", 19, 19, enumC0698v2, f6);
        FLOAT_LIST = enumC0699w20;
        EnumC0699w enumC0699w21 = new EnumC0699w("INT64_LIST", 20, 20, enumC0698v2, f7);
        INT64_LIST = enumC0699w21;
        EnumC0699w enumC0699w22 = new EnumC0699w("UINT64_LIST", 21, 21, enumC0698v2, f7);
        UINT64_LIST = enumC0699w22;
        EnumC0699w enumC0699w23 = new EnumC0699w("INT32_LIST", 22, 22, enumC0698v2, f8);
        INT32_LIST = enumC0699w23;
        EnumC0699w enumC0699w24 = new EnumC0699w("FIXED64_LIST", 23, 23, enumC0698v2, f7);
        FIXED64_LIST = enumC0699w24;
        EnumC0699w enumC0699w25 = new EnumC0699w("FIXED32_LIST", 24, 24, enumC0698v2, f8);
        FIXED32_LIST = enumC0699w25;
        EnumC0699w enumC0699w26 = new EnumC0699w("BOOL_LIST", 25, 25, enumC0698v2, f9);
        BOOL_LIST = enumC0699w26;
        EnumC0699w enumC0699w27 = new EnumC0699w("STRING_LIST", 26, 26, enumC0698v2, f10);
        STRING_LIST = enumC0699w27;
        EnumC0699w enumC0699w28 = new EnumC0699w("MESSAGE_LIST", 27, 27, enumC0698v2, f11);
        MESSAGE_LIST = enumC0699w28;
        EnumC0699w enumC0699w29 = new EnumC0699w("BYTES_LIST", 28, 28, enumC0698v2, f12);
        BYTES_LIST = enumC0699w29;
        EnumC0699w enumC0699w30 = new EnumC0699w("UINT32_LIST", 29, 29, enumC0698v2, f8);
        UINT32_LIST = enumC0699w30;
        EnumC0699w enumC0699w31 = new EnumC0699w("ENUM_LIST", 30, 30, enumC0698v2, f13);
        ENUM_LIST = enumC0699w31;
        EnumC0699w enumC0699w32 = new EnumC0699w("SFIXED32_LIST", 31, 31, enumC0698v2, f8);
        SFIXED32_LIST = enumC0699w32;
        EnumC0699w enumC0699w33 = new EnumC0699w("SFIXED64_LIST", 32, 32, enumC0698v2, f7);
        SFIXED64_LIST = enumC0699w33;
        EnumC0699w enumC0699w34 = new EnumC0699w("SINT32_LIST", 33, 33, enumC0698v2, f8);
        SINT32_LIST = enumC0699w34;
        EnumC0699w enumC0699w35 = new EnumC0699w("SINT64_LIST", 34, 34, enumC0698v2, f7);
        SINT64_LIST = enumC0699w35;
        EnumC0698v enumC0698v3 = EnumC0698v.PACKED_VECTOR;
        EnumC0699w enumC0699w36 = new EnumC0699w("DOUBLE_LIST_PACKED", 35, 35, enumC0698v3, f2);
        DOUBLE_LIST_PACKED = enumC0699w36;
        EnumC0699w enumC0699w37 = new EnumC0699w("FLOAT_LIST_PACKED", 36, 36, enumC0698v3, f6);
        FLOAT_LIST_PACKED = enumC0699w37;
        EnumC0699w enumC0699w38 = new EnumC0699w("INT64_LIST_PACKED", 37, 37, enumC0698v3, f7);
        INT64_LIST_PACKED = enumC0699w38;
        EnumC0699w enumC0699w39 = new EnumC0699w("UINT64_LIST_PACKED", 38, 38, enumC0698v3, f7);
        UINT64_LIST_PACKED = enumC0699w39;
        EnumC0699w enumC0699w40 = new EnumC0699w("INT32_LIST_PACKED", 39, 39, enumC0698v3, f8);
        INT32_LIST_PACKED = enumC0699w40;
        EnumC0699w enumC0699w41 = new EnumC0699w("FIXED64_LIST_PACKED", 40, 40, enumC0698v3, f7);
        FIXED64_LIST_PACKED = enumC0699w41;
        EnumC0699w enumC0699w42 = new EnumC0699w("FIXED32_LIST_PACKED", 41, 41, enumC0698v3, f8);
        FIXED32_LIST_PACKED = enumC0699w42;
        EnumC0699w enumC0699w43 = new EnumC0699w("BOOL_LIST_PACKED", 42, 42, enumC0698v3, f9);
        BOOL_LIST_PACKED = enumC0699w43;
        EnumC0699w enumC0699w44 = new EnumC0699w("UINT32_LIST_PACKED", 43, 43, enumC0698v3, f8);
        UINT32_LIST_PACKED = enumC0699w44;
        EnumC0699w enumC0699w45 = new EnumC0699w("ENUM_LIST_PACKED", 44, 44, enumC0698v3, f13);
        ENUM_LIST_PACKED = enumC0699w45;
        EnumC0699w enumC0699w46 = new EnumC0699w("SFIXED32_LIST_PACKED", 45, 45, enumC0698v3, f8);
        SFIXED32_LIST_PACKED = enumC0699w46;
        EnumC0699w enumC0699w47 = new EnumC0699w("SFIXED64_LIST_PACKED", 46, 46, enumC0698v3, f7);
        SFIXED64_LIST_PACKED = enumC0699w47;
        EnumC0699w enumC0699w48 = new EnumC0699w("SINT32_LIST_PACKED", 47, 47, enumC0698v3, f8);
        SINT32_LIST_PACKED = enumC0699w48;
        EnumC0699w enumC0699w49 = new EnumC0699w("SINT64_LIST_PACKED", 48, 48, enumC0698v3, f7);
        SINT64_LIST_PACKED = enumC0699w49;
        EnumC0699w enumC0699w50 = new EnumC0699w("GROUP_LIST", 49, 49, enumC0698v2, f11);
        GROUP_LIST = enumC0699w50;
        EnumC0699w enumC0699w51 = new EnumC0699w("MAP", 50, 50, EnumC0698v.MAP, F.VOID);
        MAP = enumC0699w51;
        $VALUES = new EnumC0699w[]{enumC0699w, enumC0699w2, enumC0699w3, enumC0699w4, enumC0699w5, enumC0699w6, enumC0699w7, enumC0699w8, enumC0699w9, enumC0699w10, enumC0699w11, enumC0699w12, enumC0699w13, enumC0699w14, enumC0699w15, enumC0699w16, enumC0699w17, enumC0699w18, enumC0699w19, enumC0699w20, enumC0699w21, enumC0699w22, enumC0699w23, enumC0699w24, enumC0699w25, enumC0699w26, enumC0699w27, enumC0699w28, enumC0699w29, enumC0699w30, enumC0699w31, enumC0699w32, enumC0699w33, enumC0699w34, enumC0699w35, enumC0699w36, enumC0699w37, enumC0699w38, enumC0699w39, enumC0699w40, enumC0699w41, enumC0699w42, enumC0699w43, enumC0699w44, enumC0699w45, enumC0699w46, enumC0699w47, enumC0699w48, enumC0699w49, enumC0699w50, enumC0699w51};
        EMPTY_TYPES = new Type[0];
        EnumC0699w[] values = values();
        VALUES = new EnumC0699w[values.length];
        for (EnumC0699w enumC0699w52 : values) {
            VALUES[enumC0699w52.id] = enumC0699w52;
        }
    }

    public EnumC0699w(String str, int i6, int i7, EnumC0698v enumC0698v, F f2) {
        int i8;
        this.id = i7;
        this.collection = enumC0698v;
        this.javaType = f2;
        int i9 = AbstractC0697u.f5969a[enumC0698v.ordinal()];
        if (i9 != 1) {
            if (i9 != 2) {
                this.elementType = null;
            } else {
                this.elementType = f2.a();
            }
        } else {
            this.elementType = f2.a();
        }
        this.primitiveScalar = (enumC0698v != EnumC0698v.SCALAR || (i8 = AbstractC0697u.f5970b[f2.ordinal()]) == 1 || i8 == 2 || i8 == 3) ? false : true;
    }

    public static EnumC0699w valueOf(String str) {
        return (EnumC0699w) Enum.valueOf(EnumC0699w.class, str);
    }

    public static EnumC0699w[] values() {
        return (EnumC0699w[]) $VALUES.clone();
    }

    public final int a() {
        return this.id;
    }
}
