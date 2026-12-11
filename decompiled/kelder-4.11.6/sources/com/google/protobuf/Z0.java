package com.google.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'U' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public class Z0 {

    /* renamed from: U, reason: collision with root package name */
    public static final Z0 f8315U;

    /* renamed from: V, reason: collision with root package name */
    public static final V0 f8316V;

    /* renamed from: W, reason: collision with root package name */
    public static final W0 f8317W;

    /* renamed from: X, reason: collision with root package name */
    public static final X0 f8318X;

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ Z0[] f8319Y;

    /* renamed from: S, reason: collision with root package name */
    public final a1 f8320S;

    /* renamed from: T, reason: collision with root package name */
    public final int f8321T;

    /* JADX INFO: Fake field, exist only in values array */
    Z0 EF10;

    /* JADX INFO: Fake field, exist only in values array */
    Z0 EF11;

    static {
        Z0 z02 = new Z0("DOUBLE", 0, a1.DOUBLE, 1);
        Z0 z03 = new Z0("FLOAT", 1, a1.FLOAT, 5);
        a1 a1Var = a1.LONG;
        Z0 z04 = new Z0("INT64", 2, a1Var, 0);
        f8315U = z04;
        Z0 z05 = new Z0("UINT64", 3, a1Var, 0);
        a1 a1Var2 = a1.INT;
        Z0 z06 = new Z0("INT32", 4, a1Var2, 0);
        Z0 z07 = new Z0("FIXED64", 5, a1Var, 1);
        Z0 z08 = new Z0("FIXED32", 6, a1Var2, 5);
        Z0 z09 = new Z0("BOOL", 7, a1.BOOLEAN, 0);
        V0 v02 = new V0("STRING", 8, a1.STRING, 2);
        f8316V = v02;
        a1 a1Var3 = a1.MESSAGE;
        W0 w02 = new W0("GROUP", 9, a1Var3, 3);
        f8317W = w02;
        X0 x02 = new X0("MESSAGE", 10, a1Var3, 2);
        f8318X = x02;
        f8319Y = new Z0[]{z02, z03, z04, z05, z06, z07, z08, z09, v02, w02, x02, new Y0("BYTES", 11, a1.BYTE_STRING, 2), new Z0("UINT32", 12, a1Var2, 0), new Z0("ENUM", 13, a1.ENUM, 0), new Z0("SFIXED32", 14, a1Var2, 5), new Z0("SFIXED64", 15, a1Var, 1), new Z0("SINT32", 16, a1Var2, 0), new Z0("SINT64", 17, a1Var, 0)};
    }

    public Z0(String str, int i5, a1 a1Var, int i6) {
        this.f8320S = a1Var;
        this.f8321T = i6;
    }

    public static Z0 valueOf(String str) {
        return (Z0) Enum.valueOf(Z0.class, str);
    }

    public static Z0[] values() {
        return (Z0[]) f8319Y.clone();
    }
}
