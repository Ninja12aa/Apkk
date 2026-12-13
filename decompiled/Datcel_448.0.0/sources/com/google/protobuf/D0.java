package com.google.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF12' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public class D0 {

    /* renamed from: c, reason: collision with root package name */
    public static final z0 f11276c;

    /* renamed from: d, reason: collision with root package name */
    public static final A0 f11277d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ D0[] f11278e;

    /* renamed from: a, reason: collision with root package name */
    public final E0 f11279a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11280b;

    /* JADX INFO: Fake field, exist only in values array */
    D0 EF10;

    /* JADX INFO: Fake field, exist only in values array */
    D0 EF11;

    /* JADX INFO: Fake field, exist only in values array */
    D0 EF12;

    static {
        D0 d0 = new D0("DOUBLE", 0, E0.DOUBLE, 1);
        D0 d02 = new D0("FLOAT", 1, E0.FLOAT, 5);
        E0 e02 = E0.LONG;
        D0 d03 = new D0("INT64", 2, e02, 0);
        D0 d04 = new D0("UINT64", 3, e02, 0);
        E0 e03 = E0.INT;
        D0 d05 = new D0("INT32", 4, e03, 0);
        D0 d06 = new D0("FIXED64", 5, e02, 1);
        D0 d07 = new D0("FIXED32", 6, e03, 5);
        D0 d08 = new D0("BOOL", 7, E0.BOOLEAN, 0);
        z0 z0Var = new z0("STRING", 8, E0.STRING, 2);
        f11276c = z0Var;
        E0 e04 = E0.MESSAGE;
        A0 a02 = new A0("GROUP", 9, e04, 3);
        f11277d = a02;
        f11278e = new D0[]{d0, d02, d03, d04, d05, d06, d07, d08, z0Var, a02, new B0("MESSAGE", 10, e04, 2), new C0("BYTES", 11, E0.BYTE_STRING, 2), new D0("UINT32", 12, e03, 0), new D0("ENUM", 13, E0.ENUM, 0), new D0("SFIXED32", 14, e03, 5), new D0("SFIXED64", 15, e02, 1), new D0("SINT32", 16, e03, 0), new D0("SINT64", 17, e02, 0)};
    }

    public D0(String str, int i9, E0 e02, int i10) {
        this.f11279a = e02;
        this.f11280b = i10;
    }

    public static D0 valueOf(String str) {
        return (D0) Enum.valueOf(D0.class, str);
    }

    public static D0[] values() {
        return (D0[]) f11278e.clone();
    }
}
