package N4;

import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import com.google.crypto.tink.shaded.protobuf.AbstractC0607x;
import com.google.crypto.tink.shaded.protobuf.C0592h;
import com.google.crypto.tink.shaded.protobuf.C0600p;
import com.google.crypto.tink.shaded.protobuf.C0606w;

/* renamed from: N4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0166b extends AbstractC0607x {
    private static final C0166b DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC0593i keyValue_ = AbstractC0593i.f10868b;
    private C0170f params_;
    private int version_;

    static {
        C0166b c0166b = new C0166b();
        DEFAULT_INSTANCE = c0166b;
        AbstractC0607x.t(C0166b.class, c0166b);
    }

    public static C0165a C() {
        return (C0165a) DEFAULT_INSTANCE.h();
    }

    public static C0166b D(AbstractC0593i abstractC0593i, C0600p c0600p) {
        return (C0166b) AbstractC0607x.r(DEFAULT_INSTANCE, abstractC0593i, c0600p);
    }

    public static void w(C0166b c0166b) {
        c0166b.version_ = 0;
    }

    public static void x(C0166b c0166b, C0592h c0592h) {
        c0166b.getClass();
        c0166b.keyValue_ = c0592h;
    }

    public static void y(C0166b c0166b, C0170f c0170f) {
        c0166b.getClass();
        c0170f.getClass();
        c0166b.params_ = c0170f;
    }

    public final C0170f A() {
        C0170f c0170f = this.params_;
        return c0170f == null ? C0170f.x() : c0170f;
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
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003\t", new Object[]{"version_", "keyValue_", "params_"});
            case 3:
                return new C0166b();
            case 4:
                return new C0165a(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y9 = PARSER;
                if (y9 != null) {
                    return y9;
                }
                synchronized (C0166b.class) {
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

    public final AbstractC0593i z() {
        return this.keyValue_;
    }
}
