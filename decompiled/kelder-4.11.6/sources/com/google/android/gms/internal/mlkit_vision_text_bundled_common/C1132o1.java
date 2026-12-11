package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.o1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1132o1 extends AbstractC1208y5 {
    private static final C1132o1 zbb;
    private long zbe;
    private long zbf;
    private AbstractC1096j5 zbd = AbstractC1096j5.f7893T;
    private E5 zbg = V5.f7786V;

    static {
        C1132o1 c1132o1 = new C1132o1();
        zbb = c1132o1;
        AbstractC1208y5.d(C1132o1.class, c1132o1);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\n\u0002\u0002\u0003\u0002\u0004\u001b", new Object[]{"zbd", "zbe", "zbf", "zbg", C1036c1.class});
        }
        if (i6 == 3) {
            return new C1132o1();
        }
        if (i6 == 4) {
            return new C1044d1(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
