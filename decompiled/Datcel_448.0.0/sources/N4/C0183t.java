package N4;

import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import com.google.crypto.tink.shaded.protobuf.AbstractC0607x;
import com.google.crypto.tink.shaded.protobuf.C0600p;
import com.google.crypto.tink.shaded.protobuf.C0606w;

/* renamed from: N4.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0183t extends AbstractC0607x {
    private static final C0183t DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER;
    private int keySize_;
    private C0185v params_;

    static {
        C0183t c0183t = new C0183t();
        DEFAULT_INSTANCE = c0183t;
        AbstractC0607x.t(C0183t.class, c0183t);
    }

    public static C0182s A() {
        return (C0182s) DEFAULT_INSTANCE.h();
    }

    public static C0183t B(AbstractC0593i abstractC0593i, C0600p c0600p) {
        return (C0183t) AbstractC0607x.r(DEFAULT_INSTANCE, abstractC0593i, c0600p);
    }

    public static void w(C0183t c0183t, C0185v c0185v) {
        c0183t.getClass();
        c0183t.params_ = c0185v;
    }

    public static void x(C0183t c0183t, int i9) {
        c0183t.keySize_ = i9;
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
                return new C0183t();
            case 4:
                return new C0182s(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y9 = PARSER;
                if (y9 != null) {
                    return y9;
                }
                synchronized (C0183t.class) {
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

    public final int y() {
        return this.keySize_;
    }

    public final C0185v z() {
        C0185v c0185v = this.params_;
        return c0185v == null ? C0185v.x() : c0185v;
    }
}
