package androidx.datastore.preferences.protobuf;

import u.AbstractC1781v;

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
/* renamed from: androidx.datastore.preferences.protobuf.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0637u {

    /* renamed from: T, reason: collision with root package name */
    public static final EnumC0637u f5793T;

    /* renamed from: U, reason: collision with root package name */
    public static final EnumC0637u f5794U;

    /* renamed from: V, reason: collision with root package name */
    public static final EnumC0637u[] f5795V;

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ EnumC0637u[] f5796W;

    /* renamed from: S, reason: collision with root package name */
    public final int f5797S;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0637u EF0;

    static {
        D d4 = D.DOUBLE;
        EnumC0637u enumC0637u = new EnumC0637u("DOUBLE", 0, 0, 1, d4);
        D d6 = D.FLOAT;
        EnumC0637u enumC0637u2 = new EnumC0637u("FLOAT", 1, 1, 1, d6);
        D d7 = D.LONG;
        EnumC0637u enumC0637u3 = new EnumC0637u("INT64", 2, 2, 1, d7);
        EnumC0637u enumC0637u4 = new EnumC0637u("UINT64", 3, 3, 1, d7);
        D d8 = D.INT;
        EnumC0637u enumC0637u5 = new EnumC0637u("INT32", 4, 4, 1, d8);
        EnumC0637u enumC0637u6 = new EnumC0637u("FIXED64", 5, 5, 1, d7);
        EnumC0637u enumC0637u7 = new EnumC0637u("FIXED32", 6, 6, 1, d8);
        D d9 = D.BOOLEAN;
        EnumC0637u enumC0637u8 = new EnumC0637u("BOOL", 7, 7, 1, d9);
        D d10 = D.STRING;
        EnumC0637u enumC0637u9 = new EnumC0637u("STRING", 8, 8, 1, d10);
        D d11 = D.MESSAGE;
        EnumC0637u enumC0637u10 = new EnumC0637u("MESSAGE", 9, 9, 1, d11);
        D d12 = D.BYTE_STRING;
        EnumC0637u enumC0637u11 = new EnumC0637u("BYTES", 10, 10, 1, d12);
        EnumC0637u enumC0637u12 = new EnumC0637u("UINT32", 11, 11, 1, d8);
        D d13 = D.ENUM;
        EnumC0637u enumC0637u13 = new EnumC0637u("ENUM", 12, 12, 1, d13);
        EnumC0637u enumC0637u14 = new EnumC0637u("SFIXED32", 13, 13, 1, d8);
        EnumC0637u enumC0637u15 = new EnumC0637u("SFIXED64", 14, 14, 1, d7);
        EnumC0637u enumC0637u16 = new EnumC0637u("SINT32", 15, 15, 1, d8);
        EnumC0637u enumC0637u17 = new EnumC0637u("SINT64", 16, 16, 1, d7);
        EnumC0637u enumC0637u18 = new EnumC0637u("GROUP", 17, 17, 1, d11);
        EnumC0637u enumC0637u19 = new EnumC0637u("DOUBLE_LIST", 18, 18, 2, d4);
        EnumC0637u enumC0637u20 = new EnumC0637u("FLOAT_LIST", 19, 19, 2, d6);
        EnumC0637u enumC0637u21 = new EnumC0637u("INT64_LIST", 20, 20, 2, d7);
        EnumC0637u enumC0637u22 = new EnumC0637u("UINT64_LIST", 21, 21, 2, d7);
        EnumC0637u enumC0637u23 = new EnumC0637u("INT32_LIST", 22, 22, 2, d8);
        EnumC0637u enumC0637u24 = new EnumC0637u("FIXED64_LIST", 23, 23, 2, d7);
        EnumC0637u enumC0637u25 = new EnumC0637u("FIXED32_LIST", 24, 24, 2, d8);
        EnumC0637u enumC0637u26 = new EnumC0637u("BOOL_LIST", 25, 25, 2, d9);
        EnumC0637u enumC0637u27 = new EnumC0637u("STRING_LIST", 26, 26, 2, d10);
        EnumC0637u enumC0637u28 = new EnumC0637u("MESSAGE_LIST", 27, 27, 2, d11);
        EnumC0637u enumC0637u29 = new EnumC0637u("BYTES_LIST", 28, 28, 2, d12);
        EnumC0637u enumC0637u30 = new EnumC0637u("UINT32_LIST", 29, 29, 2, d8);
        EnumC0637u enumC0637u31 = new EnumC0637u("ENUM_LIST", 30, 30, 2, d13);
        EnumC0637u enumC0637u32 = new EnumC0637u("SFIXED32_LIST", 31, 31, 2, d8);
        EnumC0637u enumC0637u33 = new EnumC0637u("SFIXED64_LIST", 32, 32, 2, d7);
        EnumC0637u enumC0637u34 = new EnumC0637u("SINT32_LIST", 33, 33, 2, d8);
        EnumC0637u enumC0637u35 = new EnumC0637u("SINT64_LIST", 34, 34, 2, d7);
        EnumC0637u enumC0637u36 = new EnumC0637u("DOUBLE_LIST_PACKED", 35, 35, 3, d4);
        f5793T = enumC0637u36;
        EnumC0637u enumC0637u37 = new EnumC0637u("FLOAT_LIST_PACKED", 36, 36, 3, d6);
        EnumC0637u enumC0637u38 = new EnumC0637u("INT64_LIST_PACKED", 37, 37, 3, d7);
        EnumC0637u enumC0637u39 = new EnumC0637u("UINT64_LIST_PACKED", 38, 38, 3, d7);
        EnumC0637u enumC0637u40 = new EnumC0637u("INT32_LIST_PACKED", 39, 39, 3, d8);
        EnumC0637u enumC0637u41 = new EnumC0637u("FIXED64_LIST_PACKED", 40, 40, 3, d7);
        EnumC0637u enumC0637u42 = new EnumC0637u("FIXED32_LIST_PACKED", 41, 41, 3, d8);
        EnumC0637u enumC0637u43 = new EnumC0637u("BOOL_LIST_PACKED", 42, 42, 3, d9);
        EnumC0637u enumC0637u44 = new EnumC0637u("UINT32_LIST_PACKED", 43, 43, 3, d8);
        EnumC0637u enumC0637u45 = new EnumC0637u("ENUM_LIST_PACKED", 44, 44, 3, d13);
        EnumC0637u enumC0637u46 = new EnumC0637u("SFIXED32_LIST_PACKED", 45, 45, 3, d8);
        EnumC0637u enumC0637u47 = new EnumC0637u("SFIXED64_LIST_PACKED", 46, 46, 3, d7);
        EnumC0637u enumC0637u48 = new EnumC0637u("SINT32_LIST_PACKED", 47, 47, 3, d8);
        EnumC0637u enumC0637u49 = new EnumC0637u("SINT64_LIST_PACKED", 48, 48, 3, d7);
        f5794U = enumC0637u49;
        f5796W = new EnumC0637u[]{enumC0637u, enumC0637u2, enumC0637u3, enumC0637u4, enumC0637u5, enumC0637u6, enumC0637u7, enumC0637u8, enumC0637u9, enumC0637u10, enumC0637u11, enumC0637u12, enumC0637u13, enumC0637u14, enumC0637u15, enumC0637u16, enumC0637u17, enumC0637u18, enumC0637u19, enumC0637u20, enumC0637u21, enumC0637u22, enumC0637u23, enumC0637u24, enumC0637u25, enumC0637u26, enumC0637u27, enumC0637u28, enumC0637u29, enumC0637u30, enumC0637u31, enumC0637u32, enumC0637u33, enumC0637u34, enumC0637u35, enumC0637u36, enumC0637u37, enumC0637u38, enumC0637u39, enumC0637u40, enumC0637u41, enumC0637u42, enumC0637u43, enumC0637u44, enumC0637u45, enumC0637u46, enumC0637u47, enumC0637u48, enumC0637u49, new EnumC0637u("GROUP_LIST", 49, 49, 2, d11), new EnumC0637u("MAP", 50, 50, 4, D.VOID)};
        EnumC0637u[] values = values();
        f5795V = new EnumC0637u[values.length];
        for (EnumC0637u enumC0637u50 : values) {
            f5795V[enumC0637u50.f5797S] = enumC0637u50;
        }
    }

    public EnumC0637u(String str, int i5, int i6, int i7, D d4) {
        this.f5797S = i6;
        int j = AbstractC1781v.j(i7);
        if (j == 1) {
            d4.getClass();
        } else if (j == 3) {
            d4.getClass();
        }
        if (i7 == 1) {
            d4.ordinal();
        }
    }

    public static EnumC0637u valueOf(String str) {
        return (EnumC0637u) Enum.valueOf(EnumC0637u.class, str);
    }

    public static EnumC0637u[] values() {
        return (EnumC0637u[]) f5796W.clone();
    }
}
