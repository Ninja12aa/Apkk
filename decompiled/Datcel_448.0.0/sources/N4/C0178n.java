package N4;

import com.google.crypto.tink.shaded.protobuf.AbstractC0607x;
import com.google.crypto.tink.shaded.protobuf.C0606w;

/* renamed from: N4.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0178n extends AbstractC0607x {
    private static final C0178n DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER;
    private int keySize_;
    private C0180p params_;

    static {
        C0178n c0178n = new C0178n();
        DEFAULT_INSTANCE = c0178n;
        AbstractC0607x.t(C0178n.class, c0178n);
    }

    public static C0177m B() {
        return (C0177m) DEFAULT_INSTANCE.h();
    }

    public static void w(C0178n c0178n, C0180p c0180p) {
        c0178n.getClass();
        c0178n.params_ = c0180p;
    }

    public static void x(C0178n c0178n, int i9) {
        c0178n.keySize_ = i9;
    }

    public static C0178n y() {
        return DEFAULT_INSTANCE;
    }

    public final C0180p A() {
        C0180p c0180p = this.params_;
        return c0180p == null ? C0180p.x() : c0180p;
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
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\u000b", new Object[]{"params_", "keySize_"});
            case 3:
                return new C0178n();
            case 4:
                return new C0177m(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y9 = PARSER;
                if (y9 != null) {
                    return y9;
                }
                synchronized (C0178n.class) {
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

    public final int z() {
        return this.keySize_;
    }
}
