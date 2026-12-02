package q3;

import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;
import com.google.crypto.tink.shaded.protobuf.AbstractC0895x;
import com.google.crypto.tink.shaded.protobuf.C0879g;
import com.google.crypto.tink.shaded.protobuf.EnumC0897z;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class A0 extends com.google.crypto.tink.shaded.protobuf.A {
    private static final A0 DEFAULT_INSTANCE;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.b0 PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int outputPrefixType_;
    private String typeUrl_ = "";
    private AbstractC0880h value_ = AbstractC0880h.f7017L;

    static {
        A0 a02 = new A0();
        DEFAULT_INSTANCE = a02;
        com.google.crypto.tink.shaded.protobuf.A.t(A0.class, a02);
    }

    public static C1621z0 D() {
        return (C1621z0) DEFAULT_INSTANCE.h();
    }

    public static void w(A0 a02, String str) {
        a02.getClass();
        str.getClass();
        a02.typeUrl_ = str;
    }

    public static void x(A0 a02, C0879g c0879g) {
        a02.getClass();
        a02.value_ = c0879g;
    }

    public static void y(A0 a02, X0 x02) {
        a02.getClass();
        a02.outputPrefixType_ = x02.b();
    }

    public static A0 z() {
        return DEFAULT_INSTANCE;
    }

    public final X0 A() {
        X0 a6 = X0.a(this.outputPrefixType_);
        if (a6 == null) {
            return X0.UNRECOGNIZED;
        }
        return a6;
    }

    public final String B() {
        return this.typeUrl_;
    }

    public final AbstractC0880h C() {
        return this.value_;
    }

    /* JADX WARN: Type inference failed for: r4v12, types: [com.google.crypto.tink.shaded.protobuf.b0, java.lang.Object] */
    @Override // com.google.crypto.tink.shaded.protobuf.A
    public final Object i(EnumC0897z enumC0897z) {
        com.google.crypto.tink.shaded.protobuf.b0 b0Var;
        switch (AbstractC1619y0.f12477a[enumC0897z.ordinal()]) {
            case 1:
                return new A0();
            case 2:
                return new AbstractC0895x(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "outputPrefixType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.b0 b0Var2 = PARSER;
                if (b0Var2 == null) {
                    synchronized (A0.class) {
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
