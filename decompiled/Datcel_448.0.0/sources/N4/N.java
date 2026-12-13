package N4;

import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import com.google.crypto.tink.shaded.protobuf.AbstractC0607x;
import com.google.crypto.tink.shaded.protobuf.C0592h;
import com.google.crypto.tink.shaded.protobuf.C0595k;
import com.google.crypto.tink.shaded.protobuf.C0600p;
import com.google.crypto.tink.shaded.protobuf.C0606w;
import java.io.ByteArrayInputStream;

/* loaded from: classes.dex */
public final class N extends AbstractC0607x {
    private static final N DEFAULT_INSTANCE;
    public static final int ENCRYPTED_KEYSET_FIELD_NUMBER = 2;
    public static final int KEYSET_INFO_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER;
    private AbstractC0593i encryptedKeyset_ = AbstractC0593i.f10868b;
    private k0 keysetInfo_;

    static {
        N n2 = new N();
        DEFAULT_INSTANCE = n2;
        AbstractC0607x.t(N.class, n2);
    }

    public static N A(ByteArrayInputStream byteArrayInputStream, C0600p c0600p) {
        AbstractC0607x s5 = AbstractC0607x.s(DEFAULT_INSTANCE, new C0595k(byteArrayInputStream), c0600p);
        AbstractC0607x.g(s5);
        return (N) s5;
    }

    public static void w(N n2, C0592h c0592h) {
        n2.getClass();
        n2.encryptedKeyset_ = c0592h;
    }

    public static void x(N n2, k0 k0Var) {
        n2.getClass();
        n2.keysetInfo_ = k0Var;
    }

    public static M z() {
        return (M) DEFAULT_INSTANCE.h();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0607x
    public final Object i(int i9) {
        com.google.crypto.tink.shaded.protobuf.Y y8;
        switch (B.j.d(i9)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003\t", new Object[]{"encryptedKeyset_", "keysetInfo_"});
            case 3:
                return new N();
            case 4:
                return new M(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y9 = PARSER;
                if (y9 != null) {
                    return y9;
                }
                synchronized (N.class) {
                    try {
                        y8 = PARSER;
                        if (y8 == null) {
                            y8 = new C0606w();
                            PARSER = y8;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return y8;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final AbstractC0593i y() {
        return this.encryptedKeyset_;
    }
}
