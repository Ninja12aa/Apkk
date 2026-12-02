package q3;

import com.google.crypto.tink.shaded.protobuf.AbstractC0874b;
import com.google.crypto.tink.shaded.protobuf.AbstractC0895x;
import com.google.crypto.tink.shaded.protobuf.EnumC0897z;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class M0 extends com.google.crypto.tink.shaded.protobuf.A {
    private static final M0 DEFAULT_INSTANCE;
    public static final int KEY_INFO_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.b0 PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private com.google.crypto.tink.shaded.protobuf.E keyInfo_ = com.google.crypto.tink.shaded.protobuf.f0.f7009Q;
    private int primaryKeyId_;

    static {
        M0 m02 = new M0();
        DEFAULT_INSTANCE = m02;
        com.google.crypto.tink.shaded.protobuf.A.t(M0.class, m02);
    }

    public static void w(M0 m02, int i6) {
        m02.primaryKeyId_ = i6;
    }

    public static void x(M0 m02, L0 l02) {
        int i6;
        m02.getClass();
        com.google.crypto.tink.shaded.protobuf.E e5 = m02.keyInfo_;
        if (!((AbstractC0874b) e5).f7000H) {
            int size = e5.size();
            if (size == 0) {
                i6 = 10;
            } else {
                i6 = size * 2;
            }
            m02.keyInfo_ = e5.o(i6);
        }
        m02.keyInfo_.add(l02);
    }

    public static J0 z() {
        return (J0) DEFAULT_INSTANCE.h();
    }

    /* JADX WARN: Type inference failed for: r4v12, types: [com.google.crypto.tink.shaded.protobuf.b0, java.lang.Object] */
    @Override // com.google.crypto.tink.shaded.protobuf.A
    public final Object i(EnumC0897z enumC0897z) {
        com.google.crypto.tink.shaded.protobuf.b0 b0Var;
        switch (I0.f12447a[enumC0897z.ordinal()]) {
            case 1:
                return new M0();
            case 2:
                return new AbstractC0895x(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "keyInfo_", L0.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.b0 b0Var2 = PARSER;
                if (b0Var2 == null) {
                    synchronized (M0.class) {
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

    public final L0 y() {
        return (L0) this.keyInfo_.get(0);
    }
}
