package N4;

import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import com.google.crypto.tink.shaded.protobuf.AbstractC0607x;
import com.google.crypto.tink.shaded.protobuf.C0592h;
import com.google.crypto.tink.shaded.protobuf.C0606w;

/* renamed from: N4.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0176l extends AbstractC0607x {
    private static final C0176l DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC0593i keyValue_ = AbstractC0593i.f10868b;
    private C0180p params_;
    private int version_;

    static {
        C0176l c0176l = new C0176l();
        DEFAULT_INSTANCE = c0176l;
        AbstractC0607x.t(C0176l.class, c0176l);
    }

    public static C0175k D() {
        return (C0175k) DEFAULT_INSTANCE.h();
    }

    public static void w(C0176l c0176l) {
        c0176l.version_ = 0;
    }

    public static void x(C0176l c0176l, C0180p c0180p) {
        c0176l.getClass();
        c0180p.getClass();
        c0176l.params_ = c0180p;
    }

    public static void y(C0176l c0176l, C0592h c0592h) {
        c0176l.getClass();
        c0176l.keyValue_ = c0592h;
    }

    public static C0176l z() {
        return DEFAULT_INSTANCE;
    }

    public final AbstractC0593i A() {
        return this.keyValue_;
    }

    public final C0180p B() {
        C0180p c0180p = this.params_;
        return c0180p == null ? C0180p.x() : c0180p;
    }

    public final int C() {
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
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"version_", "params_", "keyValue_"});
            case 3:
                return new C0176l();
            case 4:
                return new C0175k(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y9 = PARSER;
                if (y9 != null) {
                    return y9;
                }
                synchronized (C0176l.class) {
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
