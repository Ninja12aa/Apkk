package q3;

import com.google.crypto.tink.shaded.protobuf.AbstractC0895x;
import com.google.crypto.tink.shaded.protobuf.EnumC0897z;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class G0 extends com.google.crypto.tink.shaded.protobuf.A {
    private static final G0 DEFAULT_INSTANCE;
    public static final int KEY_DATA_FIELD_NUMBER = 1;
    public static final int KEY_ID_FIELD_NUMBER = 3;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
    private static volatile com.google.crypto.tink.shaded.protobuf.b0 PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 2;
    private C1615w0 keyData_;
    private int keyId_;
    private int outputPrefixType_;
    private int status_;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.crypto.tink.shaded.protobuf.A, q3.G0] */
    static {
        ?? a6 = new com.google.crypto.tink.shaded.protobuf.A();
        DEFAULT_INSTANCE = a6;
        com.google.crypto.tink.shaded.protobuf.A.t(G0.class, a6);
    }

    public static F0 F() {
        return (F0) DEFAULT_INSTANCE.h();
    }

    public static void w(G0 g02, C1615w0 c1615w0) {
        g02.getClass();
        g02.keyData_ = c1615w0;
    }

    public static void x(G0 g02, X0 x02) {
        g02.getClass();
        g02.outputPrefixType_ = x02.b();
    }

    public static void y(G0 g02, EnumC1617x0 enumC1617x0) {
        g02.getClass();
        g02.status_ = enumC1617x0.a();
    }

    public static void z(G0 g02, int i6) {
        g02.keyId_ = i6;
    }

    public final C1615w0 A() {
        C1615w0 c1615w0 = this.keyData_;
        if (c1615w0 == null) {
            return C1615w0.z();
        }
        return c1615w0;
    }

    public final int B() {
        return this.keyId_;
    }

    public final X0 C() {
        X0 a6 = X0.a(this.outputPrefixType_);
        if (a6 == null) {
            return X0.UNRECOGNIZED;
        }
        return a6;
    }

    public final EnumC1617x0 D() {
        EnumC1617x0 enumC1617x0;
        int i6 = this.status_;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        enumC1617x0 = null;
                    } else {
                        enumC1617x0 = EnumC1617x0.DESTROYED;
                    }
                } else {
                    enumC1617x0 = EnumC1617x0.DISABLED;
                }
            } else {
                enumC1617x0 = EnumC1617x0.ENABLED;
            }
        } else {
            enumC1617x0 = EnumC1617x0.UNKNOWN_STATUS;
        }
        if (enumC1617x0 == null) {
            return EnumC1617x0.UNRECOGNIZED;
        }
        return enumC1617x0;
    }

    public final boolean E() {
        if (this.keyData_ != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v12, types: [com.google.crypto.tink.shaded.protobuf.b0, java.lang.Object] */
    @Override // com.google.crypto.tink.shaded.protobuf.A
    public final Object i(EnumC0897z enumC0897z) {
        com.google.crypto.tink.shaded.protobuf.b0 b0Var;
        switch (D0.f12444a[enumC0897z.ordinal()]) {
            case 1:
                return new com.google.crypto.tink.shaded.protobuf.A();
            case 2:
                return new AbstractC0895x(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g0(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\f\u0003\u000b\u0004\f", new Object[]{"keyData_", "status_", "keyId_", "outputPrefixType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.b0 b0Var2 = PARSER;
                if (b0Var2 == null) {
                    synchronized (G0.class) {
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
