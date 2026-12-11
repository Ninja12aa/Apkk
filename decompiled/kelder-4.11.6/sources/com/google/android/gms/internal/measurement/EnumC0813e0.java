package com.google.android.gms.internal.measurement;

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
/* renamed from: com.google.android.gms.internal.measurement.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0813e0 {

    /* renamed from: T, reason: collision with root package name */
    public static final EnumC0813e0 f7303T;

    /* renamed from: U, reason: collision with root package name */
    public static final EnumC0813e0 f7304U;

    /* renamed from: V, reason: collision with root package name */
    public static final EnumC0813e0[] f7305V;

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ EnumC0813e0[] f7306W;

    /* renamed from: S, reason: collision with root package name */
    public final int f7307S;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0813e0 EF0;

    static {
        EnumC0983w0 enumC0983w0 = EnumC0983w0.f7636W;
        EnumC0813e0 enumC0813e0 = new EnumC0813e0("DOUBLE", 0, 0, 1, enumC0983w0);
        EnumC0983w0 enumC0983w02 = EnumC0983w0.f7635V;
        EnumC0813e0 enumC0813e02 = new EnumC0813e0("FLOAT", 1, 1, 1, enumC0983w02);
        EnumC0983w0 enumC0983w03 = EnumC0983w0.f7634U;
        EnumC0813e0 enumC0813e03 = new EnumC0813e0("INT64", 2, 2, 1, enumC0983w03);
        EnumC0813e0 enumC0813e04 = new EnumC0813e0("UINT64", 3, 3, 1, enumC0983w03);
        EnumC0983w0 enumC0983w04 = EnumC0983w0.f7633T;
        EnumC0813e0 enumC0813e05 = new EnumC0813e0("INT32", 4, 4, 1, enumC0983w04);
        EnumC0813e0 enumC0813e06 = new EnumC0813e0("FIXED64", 5, 5, 1, enumC0983w03);
        EnumC0813e0 enumC0813e07 = new EnumC0813e0("FIXED32", 6, 6, 1, enumC0983w04);
        EnumC0983w0 enumC0983w05 = EnumC0983w0.f7637X;
        EnumC0813e0 enumC0813e08 = new EnumC0813e0("BOOL", 7, 7, 1, enumC0983w05);
        EnumC0983w0 enumC0983w06 = EnumC0983w0.f7638Y;
        EnumC0813e0 enumC0813e09 = new EnumC0813e0("STRING", 8, 8, 1, enumC0983w06);
        EnumC0983w0 enumC0983w07 = EnumC0983w0.f7641b0;
        EnumC0813e0 enumC0813e010 = new EnumC0813e0("MESSAGE", 9, 9, 1, enumC0983w07);
        EnumC0983w0 enumC0983w08 = EnumC0983w0.f7639Z;
        EnumC0813e0 enumC0813e011 = new EnumC0813e0("BYTES", 10, 10, 1, enumC0983w08);
        EnumC0813e0 enumC0813e012 = new EnumC0813e0("UINT32", 11, 11, 1, enumC0983w04);
        EnumC0983w0 enumC0983w09 = EnumC0983w0.f7640a0;
        EnumC0813e0 enumC0813e013 = new EnumC0813e0("ENUM", 12, 12, 1, enumC0983w09);
        EnumC0813e0 enumC0813e014 = new EnumC0813e0("SFIXED32", 13, 13, 1, enumC0983w04);
        EnumC0813e0 enumC0813e015 = new EnumC0813e0("SFIXED64", 14, 14, 1, enumC0983w03);
        EnumC0813e0 enumC0813e016 = new EnumC0813e0("SINT32", 15, 15, 1, enumC0983w04);
        EnumC0813e0 enumC0813e017 = new EnumC0813e0("SINT64", 16, 16, 1, enumC0983w03);
        EnumC0813e0 enumC0813e018 = new EnumC0813e0("GROUP", 17, 17, 1, enumC0983w07);
        EnumC0813e0 enumC0813e019 = new EnumC0813e0("DOUBLE_LIST", 18, 18, 2, enumC0983w0);
        EnumC0813e0 enumC0813e020 = new EnumC0813e0("FLOAT_LIST", 19, 19, 2, enumC0983w02);
        EnumC0813e0 enumC0813e021 = new EnumC0813e0("INT64_LIST", 20, 20, 2, enumC0983w03);
        EnumC0813e0 enumC0813e022 = new EnumC0813e0("UINT64_LIST", 21, 21, 2, enumC0983w03);
        EnumC0813e0 enumC0813e023 = new EnumC0813e0("INT32_LIST", 22, 22, 2, enumC0983w04);
        EnumC0813e0 enumC0813e024 = new EnumC0813e0("FIXED64_LIST", 23, 23, 2, enumC0983w03);
        EnumC0813e0 enumC0813e025 = new EnumC0813e0("FIXED32_LIST", 24, 24, 2, enumC0983w04);
        EnumC0813e0 enumC0813e026 = new EnumC0813e0("BOOL_LIST", 25, 25, 2, enumC0983w05);
        EnumC0813e0 enumC0813e027 = new EnumC0813e0("STRING_LIST", 26, 26, 2, enumC0983w06);
        EnumC0813e0 enumC0813e028 = new EnumC0813e0("MESSAGE_LIST", 27, 27, 2, enumC0983w07);
        EnumC0813e0 enumC0813e029 = new EnumC0813e0("BYTES_LIST", 28, 28, 2, enumC0983w08);
        EnumC0813e0 enumC0813e030 = new EnumC0813e0("UINT32_LIST", 29, 29, 2, enumC0983w04);
        EnumC0813e0 enumC0813e031 = new EnumC0813e0("ENUM_LIST", 30, 30, 2, enumC0983w09);
        EnumC0813e0 enumC0813e032 = new EnumC0813e0("SFIXED32_LIST", 31, 31, 2, enumC0983w04);
        EnumC0813e0 enumC0813e033 = new EnumC0813e0("SFIXED64_LIST", 32, 32, 2, enumC0983w03);
        EnumC0813e0 enumC0813e034 = new EnumC0813e0("SINT32_LIST", 33, 33, 2, enumC0983w04);
        EnumC0813e0 enumC0813e035 = new EnumC0813e0("SINT64_LIST", 34, 34, 2, enumC0983w03);
        EnumC0813e0 enumC0813e036 = new EnumC0813e0("DOUBLE_LIST_PACKED", 35, 35, 3, enumC0983w0);
        f7303T = enumC0813e036;
        EnumC0813e0 enumC0813e037 = new EnumC0813e0("FLOAT_LIST_PACKED", 36, 36, 3, enumC0983w02);
        EnumC0813e0 enumC0813e038 = new EnumC0813e0("INT64_LIST_PACKED", 37, 37, 3, enumC0983w03);
        EnumC0813e0 enumC0813e039 = new EnumC0813e0("UINT64_LIST_PACKED", 38, 38, 3, enumC0983w03);
        EnumC0813e0 enumC0813e040 = new EnumC0813e0("INT32_LIST_PACKED", 39, 39, 3, enumC0983w04);
        EnumC0813e0 enumC0813e041 = new EnumC0813e0("FIXED64_LIST_PACKED", 40, 40, 3, enumC0983w03);
        EnumC0813e0 enumC0813e042 = new EnumC0813e0("FIXED32_LIST_PACKED", 41, 41, 3, enumC0983w04);
        EnumC0813e0 enumC0813e043 = new EnumC0813e0("BOOL_LIST_PACKED", 42, 42, 3, enumC0983w05);
        EnumC0813e0 enumC0813e044 = new EnumC0813e0("UINT32_LIST_PACKED", 43, 43, 3, enumC0983w04);
        EnumC0813e0 enumC0813e045 = new EnumC0813e0("ENUM_LIST_PACKED", 44, 44, 3, enumC0983w09);
        EnumC0813e0 enumC0813e046 = new EnumC0813e0("SFIXED32_LIST_PACKED", 45, 45, 3, enumC0983w04);
        EnumC0813e0 enumC0813e047 = new EnumC0813e0("SFIXED64_LIST_PACKED", 46, 46, 3, enumC0983w03);
        EnumC0813e0 enumC0813e048 = new EnumC0813e0("SINT32_LIST_PACKED", 47, 47, 3, enumC0983w04);
        EnumC0813e0 enumC0813e049 = new EnumC0813e0("SINT64_LIST_PACKED", 48, 48, 3, enumC0983w03);
        f7304U = enumC0813e049;
        f7306W = new EnumC0813e0[]{enumC0813e0, enumC0813e02, enumC0813e03, enumC0813e04, enumC0813e05, enumC0813e06, enumC0813e07, enumC0813e08, enumC0813e09, enumC0813e010, enumC0813e011, enumC0813e012, enumC0813e013, enumC0813e014, enumC0813e015, enumC0813e016, enumC0813e017, enumC0813e018, enumC0813e019, enumC0813e020, enumC0813e021, enumC0813e022, enumC0813e023, enumC0813e024, enumC0813e025, enumC0813e026, enumC0813e027, enumC0813e028, enumC0813e029, enumC0813e030, enumC0813e031, enumC0813e032, enumC0813e033, enumC0813e034, enumC0813e035, enumC0813e036, enumC0813e037, enumC0813e038, enumC0813e039, enumC0813e040, enumC0813e041, enumC0813e042, enumC0813e043, enumC0813e044, enumC0813e045, enumC0813e046, enumC0813e047, enumC0813e048, enumC0813e049, new EnumC0813e0("GROUP_LIST", 49, 49, 2, enumC0983w07), new EnumC0813e0("MAP", 50, 50, 4, EnumC0983w0.f7632S)};
        EnumC0813e0[] values = values();
        f7305V = new EnumC0813e0[values.length];
        for (EnumC0813e0 enumC0813e050 : values) {
            f7305V[enumC0813e050.f7307S] = enumC0813e050;
        }
    }

    public EnumC0813e0(String str, int i5, int i6, int i7, EnumC0983w0 enumC0983w0) {
        this.f7307S = i6;
        int i8 = i7 - 1;
        if (i8 == 1) {
            enumC0983w0.getClass();
        } else if (i8 == 3) {
            enumC0983w0.getClass();
        }
        if (i7 == 1) {
            EnumC0983w0 enumC0983w02 = EnumC0983w0.f7632S;
            enumC0983w0.ordinal();
        }
    }

    public static EnumC0813e0[] values() {
        return (EnumC0813e0[]) f7306W.clone();
    }
}
