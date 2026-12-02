package com.google.crypto.tink.shaded.protobuf;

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
/* renamed from: com.google.crypto.tink.shaded.protobuf.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0892u {
    private static final /* synthetic */ EnumC0892u[] $VALUES;
    public static final EnumC0892u BOOL;
    public static final EnumC0892u BOOL_LIST;
    public static final EnumC0892u BOOL_LIST_PACKED;
    public static final EnumC0892u BYTES;
    public static final EnumC0892u BYTES_LIST;
    public static final EnumC0892u DOUBLE;
    public static final EnumC0892u DOUBLE_LIST;
    public static final EnumC0892u DOUBLE_LIST_PACKED;
    private static final Type[] EMPTY_TYPES;
    public static final EnumC0892u ENUM;
    public static final EnumC0892u ENUM_LIST;
    public static final EnumC0892u ENUM_LIST_PACKED;
    public static final EnumC0892u FIXED32;
    public static final EnumC0892u FIXED32_LIST;
    public static final EnumC0892u FIXED32_LIST_PACKED;
    public static final EnumC0892u FIXED64;
    public static final EnumC0892u FIXED64_LIST;
    public static final EnumC0892u FIXED64_LIST_PACKED;
    public static final EnumC0892u FLOAT;
    public static final EnumC0892u FLOAT_LIST;
    public static final EnumC0892u FLOAT_LIST_PACKED;
    public static final EnumC0892u GROUP;
    public static final EnumC0892u GROUP_LIST;
    public static final EnumC0892u INT32;
    public static final EnumC0892u INT32_LIST;
    public static final EnumC0892u INT32_LIST_PACKED;
    public static final EnumC0892u INT64;
    public static final EnumC0892u INT64_LIST;
    public static final EnumC0892u INT64_LIST_PACKED;
    public static final EnumC0892u MAP;
    public static final EnumC0892u MESSAGE;
    public static final EnumC0892u MESSAGE_LIST;
    public static final EnumC0892u SFIXED32;
    public static final EnumC0892u SFIXED32_LIST;
    public static final EnumC0892u SFIXED32_LIST_PACKED;
    public static final EnumC0892u SFIXED64;
    public static final EnumC0892u SFIXED64_LIST;
    public static final EnumC0892u SFIXED64_LIST_PACKED;
    public static final EnumC0892u SINT32;
    public static final EnumC0892u SINT32_LIST;
    public static final EnumC0892u SINT32_LIST_PACKED;
    public static final EnumC0892u SINT64;
    public static final EnumC0892u SINT64_LIST;
    public static final EnumC0892u SINT64_LIST_PACKED;
    public static final EnumC0892u STRING;
    public static final EnumC0892u STRING_LIST;
    public static final EnumC0892u UINT32;
    public static final EnumC0892u UINT32_LIST;
    public static final EnumC0892u UINT32_LIST_PACKED;
    public static final EnumC0892u UINT64;
    public static final EnumC0892u UINT64_LIST;
    public static final EnumC0892u UINT64_LIST_PACKED;
    private static final EnumC0892u[] VALUES;
    private final EnumC0891t collection;
    private final Class<?> elementType;
    private final int id;
    private final H javaType;
    private final boolean primitiveScalar;

    static {
        EnumC0891t enumC0891t = EnumC0891t.SCALAR;
        H h6 = H.DOUBLE;
        EnumC0892u enumC0892u = new EnumC0892u("DOUBLE", 0, 0, enumC0891t, h6);
        DOUBLE = enumC0892u;
        H h7 = H.FLOAT;
        EnumC0892u enumC0892u2 = new EnumC0892u("FLOAT", 1, 1, enumC0891t, h7);
        FLOAT = enumC0892u2;
        H h8 = H.LONG;
        EnumC0892u enumC0892u3 = new EnumC0892u("INT64", 2, 2, enumC0891t, h8);
        INT64 = enumC0892u3;
        EnumC0892u enumC0892u4 = new EnumC0892u("UINT64", 3, 3, enumC0891t, h8);
        UINT64 = enumC0892u4;
        H h9 = H.INT;
        EnumC0892u enumC0892u5 = new EnumC0892u("INT32", 4, 4, enumC0891t, h9);
        INT32 = enumC0892u5;
        EnumC0892u enumC0892u6 = new EnumC0892u("FIXED64", 5, 5, enumC0891t, h8);
        FIXED64 = enumC0892u6;
        EnumC0892u enumC0892u7 = new EnumC0892u("FIXED32", 6, 6, enumC0891t, h9);
        FIXED32 = enumC0892u7;
        H h10 = H.BOOLEAN;
        EnumC0892u enumC0892u8 = new EnumC0892u("BOOL", 7, 7, enumC0891t, h10);
        BOOL = enumC0892u8;
        H h11 = H.STRING;
        EnumC0892u enumC0892u9 = new EnumC0892u("STRING", 8, 8, enumC0891t, h11);
        STRING = enumC0892u9;
        H h12 = H.MESSAGE;
        EnumC0892u enumC0892u10 = new EnumC0892u("MESSAGE", 9, 9, enumC0891t, h12);
        MESSAGE = enumC0892u10;
        H h13 = H.BYTE_STRING;
        EnumC0892u enumC0892u11 = new EnumC0892u("BYTES", 10, 10, enumC0891t, h13);
        BYTES = enumC0892u11;
        EnumC0892u enumC0892u12 = new EnumC0892u("UINT32", 11, 11, enumC0891t, h9);
        UINT32 = enumC0892u12;
        H h14 = H.ENUM;
        EnumC0892u enumC0892u13 = new EnumC0892u("ENUM", 12, 12, enumC0891t, h14);
        ENUM = enumC0892u13;
        EnumC0892u enumC0892u14 = new EnumC0892u("SFIXED32", 13, 13, enumC0891t, h9);
        SFIXED32 = enumC0892u14;
        EnumC0892u enumC0892u15 = new EnumC0892u("SFIXED64", 14, 14, enumC0891t, h8);
        SFIXED64 = enumC0892u15;
        EnumC0892u enumC0892u16 = new EnumC0892u("SINT32", 15, 15, enumC0891t, h9);
        SINT32 = enumC0892u16;
        EnumC0892u enumC0892u17 = new EnumC0892u("SINT64", 16, 16, enumC0891t, h8);
        SINT64 = enumC0892u17;
        EnumC0892u enumC0892u18 = new EnumC0892u("GROUP", 17, 17, enumC0891t, h12);
        GROUP = enumC0892u18;
        EnumC0891t enumC0891t2 = EnumC0891t.VECTOR;
        EnumC0892u enumC0892u19 = new EnumC0892u("DOUBLE_LIST", 18, 18, enumC0891t2, h6);
        DOUBLE_LIST = enumC0892u19;
        EnumC0892u enumC0892u20 = new EnumC0892u("FLOAT_LIST", 19, 19, enumC0891t2, h7);
        FLOAT_LIST = enumC0892u20;
        EnumC0892u enumC0892u21 = new EnumC0892u("INT64_LIST", 20, 20, enumC0891t2, h8);
        INT64_LIST = enumC0892u21;
        EnumC0892u enumC0892u22 = new EnumC0892u("UINT64_LIST", 21, 21, enumC0891t2, h8);
        UINT64_LIST = enumC0892u22;
        EnumC0892u enumC0892u23 = new EnumC0892u("INT32_LIST", 22, 22, enumC0891t2, h9);
        INT32_LIST = enumC0892u23;
        EnumC0892u enumC0892u24 = new EnumC0892u("FIXED64_LIST", 23, 23, enumC0891t2, h8);
        FIXED64_LIST = enumC0892u24;
        EnumC0892u enumC0892u25 = new EnumC0892u("FIXED32_LIST", 24, 24, enumC0891t2, h9);
        FIXED32_LIST = enumC0892u25;
        EnumC0892u enumC0892u26 = new EnumC0892u("BOOL_LIST", 25, 25, enumC0891t2, h10);
        BOOL_LIST = enumC0892u26;
        EnumC0892u enumC0892u27 = new EnumC0892u("STRING_LIST", 26, 26, enumC0891t2, h11);
        STRING_LIST = enumC0892u27;
        EnumC0892u enumC0892u28 = new EnumC0892u("MESSAGE_LIST", 27, 27, enumC0891t2, h12);
        MESSAGE_LIST = enumC0892u28;
        EnumC0892u enumC0892u29 = new EnumC0892u("BYTES_LIST", 28, 28, enumC0891t2, h13);
        BYTES_LIST = enumC0892u29;
        EnumC0892u enumC0892u30 = new EnumC0892u("UINT32_LIST", 29, 29, enumC0891t2, h9);
        UINT32_LIST = enumC0892u30;
        EnumC0892u enumC0892u31 = new EnumC0892u("ENUM_LIST", 30, 30, enumC0891t2, h14);
        ENUM_LIST = enumC0892u31;
        EnumC0892u enumC0892u32 = new EnumC0892u("SFIXED32_LIST", 31, 31, enumC0891t2, h9);
        SFIXED32_LIST = enumC0892u32;
        EnumC0892u enumC0892u33 = new EnumC0892u("SFIXED64_LIST", 32, 32, enumC0891t2, h8);
        SFIXED64_LIST = enumC0892u33;
        EnumC0892u enumC0892u34 = new EnumC0892u("SINT32_LIST", 33, 33, enumC0891t2, h9);
        SINT32_LIST = enumC0892u34;
        EnumC0892u enumC0892u35 = new EnumC0892u("SINT64_LIST", 34, 34, enumC0891t2, h8);
        SINT64_LIST = enumC0892u35;
        EnumC0891t enumC0891t3 = EnumC0891t.PACKED_VECTOR;
        EnumC0892u enumC0892u36 = new EnumC0892u("DOUBLE_LIST_PACKED", 35, 35, enumC0891t3, h6);
        DOUBLE_LIST_PACKED = enumC0892u36;
        EnumC0892u enumC0892u37 = new EnumC0892u("FLOAT_LIST_PACKED", 36, 36, enumC0891t3, h7);
        FLOAT_LIST_PACKED = enumC0892u37;
        EnumC0892u enumC0892u38 = new EnumC0892u("INT64_LIST_PACKED", 37, 37, enumC0891t3, h8);
        INT64_LIST_PACKED = enumC0892u38;
        EnumC0892u enumC0892u39 = new EnumC0892u("UINT64_LIST_PACKED", 38, 38, enumC0891t3, h8);
        UINT64_LIST_PACKED = enumC0892u39;
        EnumC0892u enumC0892u40 = new EnumC0892u("INT32_LIST_PACKED", 39, 39, enumC0891t3, h9);
        INT32_LIST_PACKED = enumC0892u40;
        EnumC0892u enumC0892u41 = new EnumC0892u("FIXED64_LIST_PACKED", 40, 40, enumC0891t3, h8);
        FIXED64_LIST_PACKED = enumC0892u41;
        EnumC0892u enumC0892u42 = new EnumC0892u("FIXED32_LIST_PACKED", 41, 41, enumC0891t3, h9);
        FIXED32_LIST_PACKED = enumC0892u42;
        EnumC0892u enumC0892u43 = new EnumC0892u("BOOL_LIST_PACKED", 42, 42, enumC0891t3, h10);
        BOOL_LIST_PACKED = enumC0892u43;
        EnumC0892u enumC0892u44 = new EnumC0892u("UINT32_LIST_PACKED", 43, 43, enumC0891t3, h9);
        UINT32_LIST_PACKED = enumC0892u44;
        EnumC0892u enumC0892u45 = new EnumC0892u("ENUM_LIST_PACKED", 44, 44, enumC0891t3, h14);
        ENUM_LIST_PACKED = enumC0892u45;
        EnumC0892u enumC0892u46 = new EnumC0892u("SFIXED32_LIST_PACKED", 45, 45, enumC0891t3, h9);
        SFIXED32_LIST_PACKED = enumC0892u46;
        EnumC0892u enumC0892u47 = new EnumC0892u("SFIXED64_LIST_PACKED", 46, 46, enumC0891t3, h8);
        SFIXED64_LIST_PACKED = enumC0892u47;
        EnumC0892u enumC0892u48 = new EnumC0892u("SINT32_LIST_PACKED", 47, 47, enumC0891t3, h9);
        SINT32_LIST_PACKED = enumC0892u48;
        EnumC0892u enumC0892u49 = new EnumC0892u("SINT64_LIST_PACKED", 48, 48, enumC0891t3, h8);
        SINT64_LIST_PACKED = enumC0892u49;
        EnumC0892u enumC0892u50 = new EnumC0892u("GROUP_LIST", 49, 49, enumC0891t2, h12);
        GROUP_LIST = enumC0892u50;
        EnumC0892u enumC0892u51 = new EnumC0892u("MAP", 50, 50, EnumC0891t.MAP, H.VOID);
        MAP = enumC0892u51;
        $VALUES = new EnumC0892u[]{enumC0892u, enumC0892u2, enumC0892u3, enumC0892u4, enumC0892u5, enumC0892u6, enumC0892u7, enumC0892u8, enumC0892u9, enumC0892u10, enumC0892u11, enumC0892u12, enumC0892u13, enumC0892u14, enumC0892u15, enumC0892u16, enumC0892u17, enumC0892u18, enumC0892u19, enumC0892u20, enumC0892u21, enumC0892u22, enumC0892u23, enumC0892u24, enumC0892u25, enumC0892u26, enumC0892u27, enumC0892u28, enumC0892u29, enumC0892u30, enumC0892u31, enumC0892u32, enumC0892u33, enumC0892u34, enumC0892u35, enumC0892u36, enumC0892u37, enumC0892u38, enumC0892u39, enumC0892u40, enumC0892u41, enumC0892u42, enumC0892u43, enumC0892u44, enumC0892u45, enumC0892u46, enumC0892u47, enumC0892u48, enumC0892u49, enumC0892u50, enumC0892u51};
        EMPTY_TYPES = new Type[0];
        EnumC0892u[] values = values();
        VALUES = new EnumC0892u[values.length];
        for (EnumC0892u enumC0892u52 : values) {
            VALUES[enumC0892u52.id] = enumC0892u52;
        }
    }

    public EnumC0892u(String str, int i6, int i7, EnumC0891t enumC0891t, H h6) {
        int i8;
        this.id = i7;
        this.collection = enumC0891t;
        this.javaType = h6;
        int i9 = AbstractC0890s.f7063a[enumC0891t.ordinal()];
        if (i9 != 1) {
            if (i9 != 2) {
                this.elementType = null;
            } else {
                this.elementType = h6.a();
            }
        } else {
            this.elementType = h6.a();
        }
        this.primitiveScalar = (enumC0891t != EnumC0891t.SCALAR || (i8 = AbstractC0890s.f7064b[h6.ordinal()]) == 1 || i8 == 2 || i8 == 3) ? false : true;
    }

    public static EnumC0892u valueOf(String str) {
        return (EnumC0892u) Enum.valueOf(EnumC0892u.class, str);
    }

    public static EnumC0892u[] values() {
        return (EnumC0892u[]) $VALUES.clone();
    }

    public final int a() {
        return this.id;
    }
}
