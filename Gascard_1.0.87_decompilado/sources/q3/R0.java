package q3;

import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;
import com.google.crypto.tink.shaded.protobuf.C0888p;
import com.google.crypto.tink.shaded.protobuf.EnumC0897z;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class R0 extends com.google.crypto.tink.shaded.protobuf.A {
    private static final R0 DEFAULT_INSTANCE;
    public static final int KEY_URI_FIELD_NUMBER = 1;
    private static volatile com.google.crypto.tink.shaded.protobuf.b0 PARSER;
    private String keyUri_ = "";

    static {
        R0 r02 = new R0();
        DEFAULT_INSTANCE = r02;
        com.google.crypto.tink.shaded.protobuf.A.t(R0.class, r02);
    }

    public static R0 w() {
        return DEFAULT_INSTANCE;
    }

    public static R0 y(AbstractC0880h abstractC0880h, C0888p c0888p) {
        return (R0) com.google.crypto.tink.shaded.protobuf.A.r(DEFAULT_INSTANCE, abstractC0880h, c0888p);
    }

    /* JADX WARN: Type inference failed for: r4v12, types: [com.google.crypto.tink.shaded.protobuf.b0, java.lang.Object] */
    @Override // com.google.crypto.tink.shaded.protobuf.A
    public final Object i(EnumC0897z enumC0897z) {
        com.google.crypto.tink.shaded.protobuf.b0 b0Var;
        switch (Q0.f12452a[enumC0897z.ordinal()]) {
            case 1:
                return new R0();
            case 2:
                return new C1580e0(DEFAULT_INSTANCE, 2);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g0(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"keyUri_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.b0 b0Var2 = PARSER;
                if (b0Var2 == null) {
                    synchronized (R0.class) {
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

    public final String x() {
        return this.keyUri_;
    }
}
