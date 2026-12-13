package androidx.datastore.preferences.protobuf;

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
/* renamed from: androidx.datastore.preferences.protobuf.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0383t {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0383t f9010b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC0383t f9011c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC0383t[] f9012d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC0383t[] f9013e;

    /* renamed from: a, reason: collision with root package name */
    public final int f9014a;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0383t EF0;

    static {
        C c3 = C.DOUBLE;
        EnumC0383t enumC0383t = new EnumC0383t("DOUBLE", 0, 0, 1, c3);
        C c9 = C.FLOAT;
        EnumC0383t enumC0383t2 = new EnumC0383t("FLOAT", 1, 1, 1, c9);
        C c10 = C.LONG;
        EnumC0383t enumC0383t3 = new EnumC0383t("INT64", 2, 2, 1, c10);
        EnumC0383t enumC0383t4 = new EnumC0383t("UINT64", 3, 3, 1, c10);
        C c11 = C.INT;
        EnumC0383t enumC0383t5 = new EnumC0383t("INT32", 4, 4, 1, c11);
        EnumC0383t enumC0383t6 = new EnumC0383t("FIXED64", 5, 5, 1, c10);
        EnumC0383t enumC0383t7 = new EnumC0383t("FIXED32", 6, 6, 1, c11);
        C c12 = C.BOOLEAN;
        EnumC0383t enumC0383t8 = new EnumC0383t("BOOL", 7, 7, 1, c12);
        C c13 = C.STRING;
        EnumC0383t enumC0383t9 = new EnumC0383t("STRING", 8, 8, 1, c13);
        C c14 = C.MESSAGE;
        EnumC0383t enumC0383t10 = new EnumC0383t("MESSAGE", 9, 9, 1, c14);
        C c15 = C.BYTE_STRING;
        EnumC0383t enumC0383t11 = new EnumC0383t("BYTES", 10, 10, 1, c15);
        EnumC0383t enumC0383t12 = new EnumC0383t("UINT32", 11, 11, 1, c11);
        C c16 = C.ENUM;
        EnumC0383t enumC0383t13 = new EnumC0383t("ENUM", 12, 12, 1, c16);
        EnumC0383t enumC0383t14 = new EnumC0383t("SFIXED32", 13, 13, 1, c11);
        EnumC0383t enumC0383t15 = new EnumC0383t("SFIXED64", 14, 14, 1, c10);
        EnumC0383t enumC0383t16 = new EnumC0383t("SINT32", 15, 15, 1, c11);
        EnumC0383t enumC0383t17 = new EnumC0383t("SINT64", 16, 16, 1, c10);
        EnumC0383t enumC0383t18 = new EnumC0383t("GROUP", 17, 17, 1, c14);
        EnumC0383t enumC0383t19 = new EnumC0383t("DOUBLE_LIST", 18, 18, 2, c3);
        EnumC0383t enumC0383t20 = new EnumC0383t("FLOAT_LIST", 19, 19, 2, c9);
        EnumC0383t enumC0383t21 = new EnumC0383t("INT64_LIST", 20, 20, 2, c10);
        EnumC0383t enumC0383t22 = new EnumC0383t("UINT64_LIST", 21, 21, 2, c10);
        EnumC0383t enumC0383t23 = new EnumC0383t("INT32_LIST", 22, 22, 2, c11);
        EnumC0383t enumC0383t24 = new EnumC0383t("FIXED64_LIST", 23, 23, 2, c10);
        EnumC0383t enumC0383t25 = new EnumC0383t("FIXED32_LIST", 24, 24, 2, c11);
        EnumC0383t enumC0383t26 = new EnumC0383t("BOOL_LIST", 25, 25, 2, c12);
        EnumC0383t enumC0383t27 = new EnumC0383t("STRING_LIST", 26, 26, 2, c13);
        EnumC0383t enumC0383t28 = new EnumC0383t("MESSAGE_LIST", 27, 27, 2, c14);
        EnumC0383t enumC0383t29 = new EnumC0383t("BYTES_LIST", 28, 28, 2, c15);
        EnumC0383t enumC0383t30 = new EnumC0383t("UINT32_LIST", 29, 29, 2, c11);
        EnumC0383t enumC0383t31 = new EnumC0383t("ENUM_LIST", 30, 30, 2, c16);
        EnumC0383t enumC0383t32 = new EnumC0383t("SFIXED32_LIST", 31, 31, 2, c11);
        EnumC0383t enumC0383t33 = new EnumC0383t("SFIXED64_LIST", 32, 32, 2, c10);
        EnumC0383t enumC0383t34 = new EnumC0383t("SINT32_LIST", 33, 33, 2, c11);
        EnumC0383t enumC0383t35 = new EnumC0383t("SINT64_LIST", 34, 34, 2, c10);
        EnumC0383t enumC0383t36 = new EnumC0383t("DOUBLE_LIST_PACKED", 35, 35, 3, c3);
        f9010b = enumC0383t36;
        EnumC0383t enumC0383t37 = new EnumC0383t("FLOAT_LIST_PACKED", 36, 36, 3, c9);
        EnumC0383t enumC0383t38 = new EnumC0383t("INT64_LIST_PACKED", 37, 37, 3, c10);
        EnumC0383t enumC0383t39 = new EnumC0383t("UINT64_LIST_PACKED", 38, 38, 3, c10);
        EnumC0383t enumC0383t40 = new EnumC0383t("INT32_LIST_PACKED", 39, 39, 3, c11);
        EnumC0383t enumC0383t41 = new EnumC0383t("FIXED64_LIST_PACKED", 40, 40, 3, c10);
        EnumC0383t enumC0383t42 = new EnumC0383t("FIXED32_LIST_PACKED", 41, 41, 3, c11);
        EnumC0383t enumC0383t43 = new EnumC0383t("BOOL_LIST_PACKED", 42, 42, 3, c12);
        EnumC0383t enumC0383t44 = new EnumC0383t("UINT32_LIST_PACKED", 43, 43, 3, c11);
        EnumC0383t enumC0383t45 = new EnumC0383t("ENUM_LIST_PACKED", 44, 44, 3, c16);
        EnumC0383t enumC0383t46 = new EnumC0383t("SFIXED32_LIST_PACKED", 45, 45, 3, c11);
        EnumC0383t enumC0383t47 = new EnumC0383t("SFIXED64_LIST_PACKED", 46, 46, 3, c10);
        EnumC0383t enumC0383t48 = new EnumC0383t("SINT32_LIST_PACKED", 47, 47, 3, c11);
        EnumC0383t enumC0383t49 = new EnumC0383t("SINT64_LIST_PACKED", 48, 48, 3, c10);
        f9011c = enumC0383t49;
        f9013e = new EnumC0383t[]{enumC0383t, enumC0383t2, enumC0383t3, enumC0383t4, enumC0383t5, enumC0383t6, enumC0383t7, enumC0383t8, enumC0383t9, enumC0383t10, enumC0383t11, enumC0383t12, enumC0383t13, enumC0383t14, enumC0383t15, enumC0383t16, enumC0383t17, enumC0383t18, enumC0383t19, enumC0383t20, enumC0383t21, enumC0383t22, enumC0383t23, enumC0383t24, enumC0383t25, enumC0383t26, enumC0383t27, enumC0383t28, enumC0383t29, enumC0383t30, enumC0383t31, enumC0383t32, enumC0383t33, enumC0383t34, enumC0383t35, enumC0383t36, enumC0383t37, enumC0383t38, enumC0383t39, enumC0383t40, enumC0383t41, enumC0383t42, enumC0383t43, enumC0383t44, enumC0383t45, enumC0383t46, enumC0383t47, enumC0383t48, enumC0383t49, new EnumC0383t("GROUP_LIST", 49, 49, 2, c14), new EnumC0383t("MAP", 50, 50, 4, C.VOID)};
        EnumC0383t[] values = values();
        f9012d = new EnumC0383t[values.length];
        for (EnumC0383t enumC0383t50 : values) {
            f9012d[enumC0383t50.f9014a] = enumC0383t50;
        }
    }

    public EnumC0383t(String str, int i9, int i10, int i11, C c3) {
        this.f9014a = i10;
        int d4 = B.j.d(i11);
        if (d4 == 1) {
            c3.getClass();
        } else if (d4 == 3) {
            c3.getClass();
        }
        if (i11 == 1) {
            c3.ordinal();
        }
    }

    public static EnumC0383t valueOf(String str) {
        return (EnumC0383t) Enum.valueOf(EnumC0383t.class, str);
    }

    public static EnumC0383t[] values() {
        return (EnumC0383t[]) f9013e.clone();
    }
}
