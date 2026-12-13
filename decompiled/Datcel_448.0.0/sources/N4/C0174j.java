package N4;

import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import com.google.crypto.tink.shaded.protobuf.AbstractC0607x;
import com.google.crypto.tink.shaded.protobuf.C0600p;
import com.google.crypto.tink.shaded.protobuf.C0606w;

/* renamed from: N4.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0174j extends AbstractC0607x {
    public static final int AES_CTR_KEY_FORMAT_FIELD_NUMBER = 1;
    private static final C0174j DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FORMAT_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER;
    private C0178n aesCtrKeyFormat_;
    private T hmacKeyFormat_;

    static {
        C0174j c0174j = new C0174j();
        DEFAULT_INSTANCE = c0174j;
        AbstractC0607x.t(C0174j.class, c0174j);
    }

    public static C0173i A() {
        return (C0173i) DEFAULT_INSTANCE.h();
    }

    public static C0174j B(AbstractC0593i abstractC0593i, C0600p c0600p) {
        return (C0174j) AbstractC0607x.r(DEFAULT_INSTANCE, abstractC0593i, c0600p);
    }

    public static void w(C0174j c0174j, C0178n c0178n) {
        c0174j.getClass();
        c0174j.aesCtrKeyFormat_ = c0178n;
    }

    public static void x(C0174j c0174j, T t5) {
        c0174j.getClass();
        c0174j.hmacKeyFormat_ = t5;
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
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t", new Object[]{"aesCtrKeyFormat_", "hmacKeyFormat_"});
            case 3:
                return new C0174j();
            case 4:
                return new C0173i(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y9 = PARSER;
                if (y9 != null) {
                    return y9;
                }
                synchronized (C0174j.class) {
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

    public final C0178n y() {
        C0178n c0178n = this.aesCtrKeyFormat_;
        return c0178n == null ? C0178n.y() : c0178n;
    }

    public final T z() {
        T t5 = this.hmacKeyFormat_;
        return t5 == null ? T.y() : t5;
    }
}
