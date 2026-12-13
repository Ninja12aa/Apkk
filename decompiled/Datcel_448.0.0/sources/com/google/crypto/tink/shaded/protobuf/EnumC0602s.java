package com.google.crypto.tink.shaded.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: com.google.crypto.tink.shaded.protobuf.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0602s {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0602s f10910b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC0602s f10911c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC0602s[] f10912d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC0602s[] f10913e;

    /* renamed from: a, reason: collision with root package name */
    public final int f10914a;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0602s EF0;

    static {
        E e9 = E.DOUBLE;
        EnumC0602s enumC0602s = new EnumC0602s("DOUBLE", 0, 0, 1, e9);
        E e10 = E.FLOAT;
        EnumC0602s enumC0602s2 = new EnumC0602s("FLOAT", 1, 1, 1, e10);
        E e11 = E.LONG;
        EnumC0602s enumC0602s3 = new EnumC0602s("INT64", 2, 2, 1, e11);
        EnumC0602s enumC0602s4 = new EnumC0602s("UINT64", 3, 3, 1, e11);
        E e12 = E.INT;
        EnumC0602s enumC0602s5 = new EnumC0602s("INT32", 4, 4, 1, e12);
        EnumC0602s enumC0602s6 = new EnumC0602s("FIXED64", 5, 5, 1, e11);
        EnumC0602s enumC0602s7 = new EnumC0602s("FIXED32", 6, 6, 1, e12);
        E e13 = E.BOOLEAN;
        EnumC0602s enumC0602s8 = new EnumC0602s("BOOL", 7, 7, 1, e13);
        E e14 = E.STRING;
        EnumC0602s enumC0602s9 = new EnumC0602s("STRING", 8, 8, 1, e14);
        E e15 = E.MESSAGE;
        EnumC0602s enumC0602s10 = new EnumC0602s("MESSAGE", 9, 9, 1, e15);
        E e16 = E.BYTE_STRING;
        EnumC0602s enumC0602s11 = new EnumC0602s("BYTES", 10, 10, 1, e16);
        EnumC0602s enumC0602s12 = new EnumC0602s("UINT32", 11, 11, 1, e12);
        E e17 = E.ENUM;
        EnumC0602s enumC0602s13 = new EnumC0602s("ENUM", 12, 12, 1, e17);
        EnumC0602s enumC0602s14 = new EnumC0602s("SFIXED32", 13, 13, 1, e12);
        EnumC0602s enumC0602s15 = new EnumC0602s("SFIXED64", 14, 14, 1, e11);
        EnumC0602s enumC0602s16 = new EnumC0602s("SINT32", 15, 15, 1, e12);
        EnumC0602s enumC0602s17 = new EnumC0602s("SINT64", 16, 16, 1, e11);
        EnumC0602s enumC0602s18 = new EnumC0602s("GROUP", 17, 17, 1, e15);
        EnumC0602s enumC0602s19 = new EnumC0602s("DOUBLE_LIST", 18, 18, 2, e9);
        EnumC0602s enumC0602s20 = new EnumC0602s("FLOAT_LIST", 19, 19, 2, e10);
        EnumC0602s enumC0602s21 = new EnumC0602s("INT64_LIST", 20, 20, 2, e11);
        EnumC0602s enumC0602s22 = new EnumC0602s("UINT64_LIST", 21, 21, 2, e11);
        EnumC0602s enumC0602s23 = new EnumC0602s("INT32_LIST", 22, 22, 2, e12);
        EnumC0602s enumC0602s24 = new EnumC0602s("FIXED64_LIST", 23, 23, 2, e11);
        EnumC0602s enumC0602s25 = new EnumC0602s("FIXED32_LIST", 24, 24, 2, e12);
        EnumC0602s enumC0602s26 = new EnumC0602s("BOOL_LIST", 25, 25, 2, e13);
        EnumC0602s enumC0602s27 = new EnumC0602s("STRING_LIST", 26, 26, 2, e14);
        EnumC0602s enumC0602s28 = new EnumC0602s("MESSAGE_LIST", 27, 27, 2, e15);
        EnumC0602s enumC0602s29 = new EnumC0602s("BYTES_LIST", 28, 28, 2, e16);
        EnumC0602s enumC0602s30 = new EnumC0602s("UINT32_LIST", 29, 29, 2, e12);
        EnumC0602s enumC0602s31 = new EnumC0602s("ENUM_LIST", 30, 30, 2, e17);
        EnumC0602s enumC0602s32 = new EnumC0602s("SFIXED32_LIST", 31, 31, 2, e12);
        EnumC0602s enumC0602s33 = new EnumC0602s("SFIXED64_LIST", 32, 32, 2, e11);
        EnumC0602s enumC0602s34 = new EnumC0602s("SINT32_LIST", 33, 33, 2, e12);
        EnumC0602s enumC0602s35 = new EnumC0602s("SINT64_LIST", 34, 34, 2, e11);
        EnumC0602s enumC0602s36 = new EnumC0602s("DOUBLE_LIST_PACKED", 35, 35, 3, e9);
        f10910b = enumC0602s36;
        EnumC0602s enumC0602s37 = new EnumC0602s("FLOAT_LIST_PACKED", 36, 36, 3, e10);
        EnumC0602s enumC0602s38 = new EnumC0602s("INT64_LIST_PACKED", 37, 37, 3, e11);
        EnumC0602s enumC0602s39 = new EnumC0602s("UINT64_LIST_PACKED", 38, 38, 3, e11);
        EnumC0602s enumC0602s40 = new EnumC0602s("INT32_LIST_PACKED", 39, 39, 3, e12);
        EnumC0602s enumC0602s41 = new EnumC0602s("FIXED64_LIST_PACKED", 40, 40, 3, e11);
        EnumC0602s enumC0602s42 = new EnumC0602s("FIXED32_LIST_PACKED", 41, 41, 3, e12);
        EnumC0602s enumC0602s43 = new EnumC0602s("BOOL_LIST_PACKED", 42, 42, 3, e13);
        EnumC0602s enumC0602s44 = new EnumC0602s("UINT32_LIST_PACKED", 43, 43, 3, e12);
        EnumC0602s enumC0602s45 = new EnumC0602s("ENUM_LIST_PACKED", 44, 44, 3, e17);
        EnumC0602s enumC0602s46 = new EnumC0602s("SFIXED32_LIST_PACKED", 45, 45, 3, e12);
        EnumC0602s enumC0602s47 = new EnumC0602s("SFIXED64_LIST_PACKED", 46, 46, 3, e11);
        EnumC0602s enumC0602s48 = new EnumC0602s("SINT32_LIST_PACKED", 47, 47, 3, e12);
        EnumC0602s enumC0602s49 = new EnumC0602s("SINT64_LIST_PACKED", 48, 48, 3, e11);
        f10911c = enumC0602s49;
        f10913e = new EnumC0602s[]{enumC0602s, enumC0602s2, enumC0602s3, enumC0602s4, enumC0602s5, enumC0602s6, enumC0602s7, enumC0602s8, enumC0602s9, enumC0602s10, enumC0602s11, enumC0602s12, enumC0602s13, enumC0602s14, enumC0602s15, enumC0602s16, enumC0602s17, enumC0602s18, enumC0602s19, enumC0602s20, enumC0602s21, enumC0602s22, enumC0602s23, enumC0602s24, enumC0602s25, enumC0602s26, enumC0602s27, enumC0602s28, enumC0602s29, enumC0602s30, enumC0602s31, enumC0602s32, enumC0602s33, enumC0602s34, enumC0602s35, enumC0602s36, enumC0602s37, enumC0602s38, enumC0602s39, enumC0602s40, enumC0602s41, enumC0602s42, enumC0602s43, enumC0602s44, enumC0602s45, enumC0602s46, enumC0602s47, enumC0602s48, enumC0602s49, new EnumC0602s("GROUP_LIST", 49, 49, 2, e15), new EnumC0602s("MAP", 50, 50, 4, E.VOID)};
        EnumC0602s[] values = values();
        f10912d = new EnumC0602s[values.length];
        for (EnumC0602s enumC0602s50 : values) {
            f10912d[enumC0602s50.f10914a] = enumC0602s50;
        }
    }

    public EnumC0602s(String str, int i9, int i10, int i11, E e9) {
        this.f10914a = i10;
        int d4 = B.j.d(i11);
        if (d4 == 1) {
            e9.getClass();
        } else if (d4 == 3) {
            e9.getClass();
        }
        if (i11 == 1) {
            e9.ordinal();
        }
    }

    public static EnumC0602s valueOf(String str) {
        return (EnumC0602s) Enum.valueOf(EnumC0602s.class, str);
    }

    public static EnumC0602s[] values() {
        return (EnumC0602s[]) f10913e.clone();
    }
}
