package N4;

import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import com.google.crypto.tink.shaded.protobuf.AbstractC0607x;
import com.google.crypto.tink.shaded.protobuf.C0600p;
import com.google.crypto.tink.shaded.protobuf.C0606w;

/* renamed from: N4.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0172h extends AbstractC0607x {
    public static final int AES_CTR_KEY_FIELD_NUMBER = 2;
    private static final C0172h DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private C0176l aesCtrKey_;
    private Q hmacKey_;
    private int version_;

    static {
        C0172h c0172h = new C0172h();
        DEFAULT_INSTANCE = c0172h;
        AbstractC0607x.t(C0172h.class, c0172h);
    }

    public static C0171g C() {
        return (C0171g) DEFAULT_INSTANCE.h();
    }

    public static C0172h D(AbstractC0593i abstractC0593i, C0600p c0600p) {
        return (C0172h) AbstractC0607x.r(DEFAULT_INSTANCE, abstractC0593i, c0600p);
    }

    public static void w(C0172h c0172h) {
        c0172h.version_ = 0;
    }

    public static void x(C0172h c0172h, C0176l c0176l) {
        c0172h.getClass();
        c0176l.getClass();
        c0172h.aesCtrKey_ = c0176l;
    }

    public static void y(C0172h c0172h, Q q4) {
        c0172h.getClass();
        q4.getClass();
        c0172h.hmacKey_ = q4;
    }

    public final Q A() {
        Q q4 = this.hmacKey_;
        return q4 == null ? Q.z() : q4;
    }

    public final int B() {
        return this.version_;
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
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\t", new Object[]{"version_", "aesCtrKey_", "hmacKey_"});
            case 3:
                return new C0172h();
            case 4:
                return new C0171g(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y9 = PARSER;
                if (y9 != null) {
                    return y9;
                }
                synchronized (C0172h.class) {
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

    public final C0176l z() {
        C0176l c0176l = this.aesCtrKey_;
        return c0176l == null ? C0176l.z() : c0176l;
    }
}
