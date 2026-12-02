package q3;

import com.google.crypto.tink.shaded.protobuf.AbstractC0895x;
import com.google.crypto.tink.shaded.protobuf.EnumC0897z;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class L0 extends com.google.crypto.tink.shaded.protobuf.A {
    private static final L0 DEFAULT_INSTANCE;
    public static final int KEY_ID_FIELD_NUMBER = 3;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
    private static volatile com.google.crypto.tink.shaded.protobuf.b0 PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 2;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    private int keyId_;
    private int outputPrefixType_;
    private int status_;
    private String typeUrl_ = "";

    static {
        L0 l02 = new L0();
        DEFAULT_INSTANCE = l02;
        com.google.crypto.tink.shaded.protobuf.A.t(L0.class, l02);
    }

    public static K0 B() {
        return (K0) DEFAULT_INSTANCE.h();
    }

    public static void w(L0 l02, String str) {
        l02.getClass();
        str.getClass();
        l02.typeUrl_ = str;
    }

    public static void x(L0 l02, X0 x02) {
        l02.getClass();
        l02.outputPrefixType_ = x02.b();
    }

    public static void y(L0 l02, EnumC1617x0 enumC1617x0) {
        l02.getClass();
        l02.status_ = enumC1617x0.a();
    }

    public static void z(L0 l02, int i6) {
        l02.keyId_ = i6;
    }

    public final int A() {
        return this.keyId_;
    }

    /* JADX WARN: Type inference failed for: r4v12, types: [com.google.crypto.tink.shaded.protobuf.b0, java.lang.Object] */
    @Override // com.google.crypto.tink.shaded.protobuf.A
    public final Object i(EnumC0897z enumC0897z) {
        com.google.crypto.tink.shaded.protobuf.b0 b0Var;
        switch (I0.f12447a[enumC0897z.ordinal()]) {
            case 1:
                return new L0();
            case 2:
                return new AbstractC0895x(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g0(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"typeUrl_", "status_", "keyId_", "outputPrefixType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.b0 b0Var2 = PARSER;
                if (b0Var2 == null) {
                    synchronized (L0.class) {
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
