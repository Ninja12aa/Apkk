package N4;

import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import com.google.crypto.tink.shaded.protobuf.AbstractC0607x;
import com.google.crypto.tink.shaded.protobuf.C0600p;
import com.google.crypto.tink.shaded.protobuf.C0606w;

/* loaded from: classes.dex */
public final class L extends AbstractC0607x {
    private static final L DEFAULT_INSTANCE;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER;

    static {
        L l = new L();
        DEFAULT_INSTANCE = l;
        AbstractC0607x.t(L.class, l);
    }

    public static L w() {
        return DEFAULT_INSTANCE;
    }

    public static L x(AbstractC0593i abstractC0593i, C0600p c0600p) {
        return (L) AbstractC0607x.r(DEFAULT_INSTANCE, abstractC0593i, c0600p);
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
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0000", null);
            case 3:
                return new L();
            case 4:
                return new K(DEFAULT_INSTANCE, 0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y9 = PARSER;
                if (y9 != null) {
                    return y9;
                }
                synchronized (L.class) {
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
}
