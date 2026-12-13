package N4;

import com.google.crypto.tink.shaded.protobuf.AbstractC0607x;
import com.google.crypto.tink.shaded.protobuf.C0606w;

/* renamed from: N4.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0180p extends AbstractC0607x {
    private static final C0180p DEFAULT_INSTANCE;
    public static final int IV_SIZE_FIELD_NUMBER = 1;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER;
    private int ivSize_;

    static {
        C0180p c0180p = new C0180p();
        DEFAULT_INSTANCE = c0180p;
        AbstractC0607x.t(C0180p.class, c0180p);
    }

    public static void w(C0180p c0180p) {
        c0180p.ivSize_ = 16;
    }

    public static C0180p x() {
        return DEFAULT_INSTANCE;
    }

    public static C0179o z() {
        return (C0179o) DEFAULT_INSTANCE.h();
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
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"ivSize_"});
            case 3:
                return new C0180p();
            case 4:
                return new C0179o(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y9 = PARSER;
                if (y9 != null) {
                    return y9;
                }
                synchronized (C0180p.class) {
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
        return this.ivSize_;
    }
}
