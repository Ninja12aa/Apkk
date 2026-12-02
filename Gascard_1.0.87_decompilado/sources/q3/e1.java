package q3;

import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;
import com.google.crypto.tink.shaded.protobuf.C0888p;
import com.google.crypto.tink.shaded.protobuf.EnumC0897z;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e1 extends com.google.crypto.tink.shaded.protobuf.A {
    private static final e1 DEFAULT_INSTANCE;
    private static volatile com.google.crypto.tink.shaded.protobuf.b0 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int version_;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.crypto.tink.shaded.protobuf.A, q3.e1] */
    static {
        ?? a6 = new com.google.crypto.tink.shaded.protobuf.A();
        DEFAULT_INSTANCE = a6;
        com.google.crypto.tink.shaded.protobuf.A.t(e1.class, a6);
    }

    public static e1 w() {
        return DEFAULT_INSTANCE;
    }

    public static e1 x(AbstractC0880h abstractC0880h, C0888p c0888p) {
        return (e1) com.google.crypto.tink.shaded.protobuf.A.r(DEFAULT_INSTANCE, abstractC0880h, c0888p);
    }

    /* JADX WARN: Type inference failed for: r4v12, types: [com.google.crypto.tink.shaded.protobuf.b0, java.lang.Object] */
    @Override // com.google.crypto.tink.shaded.protobuf.A
    public final Object i(EnumC0897z enumC0897z) {
        com.google.crypto.tink.shaded.protobuf.b0 b0Var;
        switch (d1.f12463a[enumC0897z.ordinal()]) {
            case 1:
                return new com.google.crypto.tink.shaded.protobuf.A();
            case 2:
                return new C1580e0(DEFAULT_INSTANCE, 5);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g0(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"version_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.b0 b0Var2 = PARSER;
                if (b0Var2 == null) {
                    synchronized (e1.class) {
                        try {
                            com.google.crypto.tink.shaded.protobuf.b0 b0Var3 = PARSER;
                            b0Var = b0Var3;
                            if (b0Var3 == null) {
                                ?? obj = new Object();
                                PARSER = obj;
                                b0Var = obj;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return b0Var;
                }
                return b0Var2;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return (byte) 1;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
