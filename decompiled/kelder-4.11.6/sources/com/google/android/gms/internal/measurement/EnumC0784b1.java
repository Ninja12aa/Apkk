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
/* renamed from: com.google.android.gms.internal.measurement.b1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0784b1 {

    /* renamed from: U, reason: collision with root package name */
    public static final EnumC0784b1 f7250U;

    /* renamed from: V, reason: collision with root package name */
    public static final EnumC0784b1 f7251V;

    /* renamed from: W, reason: collision with root package name */
    public static final EnumC0784b1 f7252W;

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ EnumC0784b1[] f7253X;

    /* renamed from: S, reason: collision with root package name */
    public final EnumC0794c1 f7254S;

    /* renamed from: T, reason: collision with root package name */
    public final int f7255T;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0784b1 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0784b1 EF2;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0784b1 EF0;

    static {
        EnumC0784b1 enumC0784b1 = new EnumC0784b1("DOUBLE", 0, EnumC0794c1.f7268V, 1);
        EnumC0784b1 enumC0784b12 = new EnumC0784b1("FLOAT", 1, EnumC0794c1.f7267U, 5);
        EnumC0794c1 enumC0794c1 = EnumC0794c1.f7266T;
        EnumC0784b1 enumC0784b13 = new EnumC0784b1("INT64", 2, enumC0794c1, 0);
        EnumC0784b1 enumC0784b14 = new EnumC0784b1("UINT64", 3, enumC0794c1, 0);
        EnumC0794c1 enumC0794c12 = EnumC0794c1.f7265S;
        EnumC0784b1 enumC0784b15 = new EnumC0784b1("INT32", 4, enumC0794c12, 0);
        EnumC0784b1 enumC0784b16 = new EnumC0784b1("FIXED64", 5, enumC0794c1, 1);
        EnumC0784b1 enumC0784b17 = new EnumC0784b1("FIXED32", 6, enumC0794c12, 5);
        EnumC0784b1 enumC0784b18 = new EnumC0784b1("BOOL", 7, EnumC0794c1.f7269W, 0);
        EnumC0784b1 enumC0784b19 = new EnumC0784b1("STRING", 8, EnumC0794c1.f7270X, 2);
        f7250U = enumC0784b19;
        EnumC0794c1 enumC0794c13 = EnumC0794c1.f7273a0;
        EnumC0784b1 enumC0784b110 = new EnumC0784b1("GROUP", 9, enumC0794c13, 3);
        f7251V = enumC0784b110;
        EnumC0784b1 enumC0784b111 = new EnumC0784b1("MESSAGE", 10, enumC0794c13, 2);
        f7252W = enumC0784b111;
        f7253X = new EnumC0784b1[]{enumC0784b1, enumC0784b12, enumC0784b13, enumC0784b14, enumC0784b15, enumC0784b16, enumC0784b17, enumC0784b18, enumC0784b19, enumC0784b110, enumC0784b111, new EnumC0784b1("BYTES", 11, EnumC0794c1.f7271Y, 2), new EnumC0784b1("UINT32", 12, enumC0794c12, 0), new EnumC0784b1("ENUM", 13, EnumC0794c1.f7272Z, 0), new EnumC0784b1("SFIXED32", 14, enumC0794c12, 5), new EnumC0784b1("SFIXED64", 15, enumC0794c1, 1), new EnumC0784b1("SINT32", 16, enumC0794c12, 0), new EnumC0784b1("SINT64", 17, enumC0794c1, 0)};
    }

    public EnumC0784b1(String str, int i5, EnumC0794c1 enumC0794c1, int i6) {
        this.f7254S = enumC0794c1;
        this.f7255T = i6;
    }

    public static EnumC0784b1[] values() {
        return (EnumC0784b1[]) f7253X.clone();
    }
}
