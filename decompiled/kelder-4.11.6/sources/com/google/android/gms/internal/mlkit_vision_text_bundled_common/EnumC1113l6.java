package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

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
/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.l6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1113l6 {

    /* renamed from: U, reason: collision with root package name */
    public static final EnumC1113l6 f7905U;

    /* renamed from: V, reason: collision with root package name */
    public static final EnumC1113l6 f7906V;

    /* renamed from: W, reason: collision with root package name */
    public static final EnumC1113l6 f7907W;

    /* renamed from: X, reason: collision with root package name */
    public static final EnumC1113l6 f7908X;

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ EnumC1113l6[] f7909Y;

    /* renamed from: S, reason: collision with root package name */
    public final EnumC1121m6 f7910S;

    /* renamed from: T, reason: collision with root package name */
    public final int f7911T;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1113l6 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1113l6 EF2;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1113l6 EF0;

    static {
        EnumC1113l6 enumC1113l6 = new EnumC1113l6("DOUBLE", 0, EnumC1121m6.f7923V, 1);
        EnumC1113l6 enumC1113l62 = new EnumC1113l6("FLOAT", 1, EnumC1121m6.f7922U, 5);
        EnumC1121m6 enumC1121m6 = EnumC1121m6.f7921T;
        EnumC1113l6 enumC1113l63 = new EnumC1113l6("INT64", 2, enumC1121m6, 0);
        EnumC1113l6 enumC1113l64 = new EnumC1113l6("UINT64", 3, enumC1121m6, 0);
        EnumC1121m6 enumC1121m62 = EnumC1121m6.f7920S;
        EnumC1113l6 enumC1113l65 = new EnumC1113l6("INT32", 4, enumC1121m62, 0);
        f7905U = enumC1113l65;
        EnumC1113l6 enumC1113l66 = new EnumC1113l6("FIXED64", 5, enumC1121m6, 1);
        EnumC1113l6 enumC1113l67 = new EnumC1113l6("FIXED32", 6, enumC1121m62, 5);
        EnumC1113l6 enumC1113l68 = new EnumC1113l6("BOOL", 7, EnumC1121m6.f7924W, 0);
        EnumC1113l6 enumC1113l69 = new EnumC1113l6("STRING", 8, EnumC1121m6.f7925X, 2);
        f7906V = enumC1113l69;
        EnumC1121m6 enumC1121m63 = EnumC1121m6.f7928a0;
        EnumC1113l6 enumC1113l610 = new EnumC1113l6("GROUP", 9, enumC1121m63, 3);
        f7907W = enumC1113l610;
        EnumC1113l6 enumC1113l611 = new EnumC1113l6("MESSAGE", 10, enumC1121m63, 2);
        f7908X = enumC1113l611;
        f7909Y = new EnumC1113l6[]{enumC1113l6, enumC1113l62, enumC1113l63, enumC1113l64, enumC1113l65, enumC1113l66, enumC1113l67, enumC1113l68, enumC1113l69, enumC1113l610, enumC1113l611, new EnumC1113l6("BYTES", 11, EnumC1121m6.f7926Y, 2), new EnumC1113l6("UINT32", 12, enumC1121m62, 0), new EnumC1113l6("ENUM", 13, EnumC1121m6.f7927Z, 0), new EnumC1113l6("SFIXED32", 14, enumC1121m62, 5), new EnumC1113l6("SFIXED64", 15, enumC1121m6, 1), new EnumC1113l6("SINT32", 16, enumC1121m62, 0), new EnumC1113l6("SINT64", 17, enumC1121m6, 0)};
    }

    public EnumC1113l6(String str, int i5, EnumC1121m6 enumC1121m6, int i6) {
        this.f7910S = enumC1121m6;
        this.f7911T = i6;
    }

    public static EnumC1113l6[] values() {
        return (EnumC1113l6[]) f7909Y.clone();
    }
}
