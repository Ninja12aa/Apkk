package com.google.protobuf;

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
/* loaded from: classes.dex */
public final class A {

    /* renamed from: T, reason: collision with root package name */
    public static final A f8239T;

    /* renamed from: U, reason: collision with root package name */
    public static final A f8240U;

    /* renamed from: V, reason: collision with root package name */
    public static final A[] f8241V;

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ A[] f8242W;

    /* renamed from: S, reason: collision with root package name */
    public final int f8243S;

    /* JADX INFO: Fake field, exist only in values array */
    A EF0;

    static {
        Y y6 = Y.DOUBLE;
        A a3 = new A("DOUBLE", 0, 0, 1, y6);
        Y y7 = Y.FLOAT;
        A a6 = new A("FLOAT", 1, 1, 1, y7);
        Y y8 = Y.LONG;
        A a7 = new A("INT64", 2, 2, 1, y8);
        A a8 = new A("UINT64", 3, 3, 1, y8);
        Y y9 = Y.INT;
        A a9 = new A("INT32", 4, 4, 1, y9);
        A a10 = new A("FIXED64", 5, 5, 1, y8);
        A a11 = new A("FIXED32", 6, 6, 1, y9);
        Y y10 = Y.BOOLEAN;
        A a12 = new A("BOOL", 7, 7, 1, y10);
        Y y11 = Y.STRING;
        A a13 = new A("STRING", 8, 8, 1, y11);
        Y y12 = Y.MESSAGE;
        A a14 = new A("MESSAGE", 9, 9, 1, y12);
        Y y13 = Y.BYTE_STRING;
        A a15 = new A("BYTES", 10, 10, 1, y13);
        A a16 = new A("UINT32", 11, 11, 1, y9);
        Y y14 = Y.ENUM;
        A a17 = new A("ENUM", 12, 12, 1, y14);
        A a18 = new A("SFIXED32", 13, 13, 1, y9);
        A a19 = new A("SFIXED64", 14, 14, 1, y8);
        A a20 = new A("SINT32", 15, 15, 1, y9);
        A a21 = new A("SINT64", 16, 16, 1, y8);
        A a22 = new A("GROUP", 17, 17, 1, y12);
        A a23 = new A("DOUBLE_LIST", 18, 18, 2, y6);
        A a24 = new A("FLOAT_LIST", 19, 19, 2, y7);
        A a25 = new A("INT64_LIST", 20, 20, 2, y8);
        A a26 = new A("UINT64_LIST", 21, 21, 2, y8);
        A a27 = new A("INT32_LIST", 22, 22, 2, y9);
        A a28 = new A("FIXED64_LIST", 23, 23, 2, y8);
        A a29 = new A("FIXED32_LIST", 24, 24, 2, y9);
        A a30 = new A("BOOL_LIST", 25, 25, 2, y10);
        A a31 = new A("STRING_LIST", 26, 26, 2, y11);
        A a32 = new A("MESSAGE_LIST", 27, 27, 2, y12);
        A a33 = new A("BYTES_LIST", 28, 28, 2, y13);
        A a34 = new A("UINT32_LIST", 29, 29, 2, y9);
        A a35 = new A("ENUM_LIST", 30, 30, 2, y14);
        A a36 = new A("SFIXED32_LIST", 31, 31, 2, y9);
        A a37 = new A("SFIXED64_LIST", 32, 32, 2, y8);
        A a38 = new A("SINT32_LIST", 33, 33, 2, y9);
        A a39 = new A("SINT64_LIST", 34, 34, 2, y8);
        A a40 = new A("DOUBLE_LIST_PACKED", 35, 35, 3, y6);
        f8239T = a40;
        A a41 = new A("FLOAT_LIST_PACKED", 36, 36, 3, y7);
        A a42 = new A("INT64_LIST_PACKED", 37, 37, 3, y8);
        A a43 = new A("UINT64_LIST_PACKED", 38, 38, 3, y8);
        A a44 = new A("INT32_LIST_PACKED", 39, 39, 3, y9);
        A a45 = new A("FIXED64_LIST_PACKED", 40, 40, 3, y8);
        A a46 = new A("FIXED32_LIST_PACKED", 41, 41, 3, y9);
        A a47 = new A("BOOL_LIST_PACKED", 42, 42, 3, y10);
        A a48 = new A("UINT32_LIST_PACKED", 43, 43, 3, y9);
        A a49 = new A("ENUM_LIST_PACKED", 44, 44, 3, y14);
        A a50 = new A("SFIXED32_LIST_PACKED", 45, 45, 3, y9);
        A a51 = new A("SFIXED64_LIST_PACKED", 46, 46, 3, y8);
        A a52 = new A("SINT32_LIST_PACKED", 47, 47, 3, y9);
        A a53 = new A("SINT64_LIST_PACKED", 48, 48, 3, y8);
        f8240U = a53;
        f8242W = new A[]{a3, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16, a17, a18, a19, a20, a21, a22, a23, a24, a25, a26, a27, a28, a29, a30, a31, a32, a33, a34, a35, a36, a37, a38, a39, a40, a41, a42, a43, a44, a45, a46, a47, a48, a49, a50, a51, a52, a53, new A("GROUP_LIST", 49, 49, 2, y12), new A("MAP", 50, 50, 4, Y.VOID)};
        A[] values = values();
        f8241V = new A[values.length];
        for (A a54 : values) {
            f8241V[a54.f8243S] = a54;
        }
    }

    public A(String str, int i5, int i6, int i7, Y y6) {
        this.f8243S = i6;
        int j = AbstractC1781v.j(i7);
        if (j == 1) {
            y6.getClass();
        } else if (j == 3) {
            y6.getClass();
        }
        if (i7 == 1) {
            y6.ordinal();
        }
    }

    public static A valueOf(String str) {
        return (A) Enum.valueOf(A.class, str);
    }

    public static A[] values() {
        return (A[]) f8242W.clone();
    }
}
