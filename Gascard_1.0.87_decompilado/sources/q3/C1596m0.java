package q3;

import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;
import com.google.crypto.tink.shaded.protobuf.AbstractC0895x;
import com.google.crypto.tink.shaded.protobuf.C0879g;
import com.google.crypto.tink.shaded.protobuf.C0888p;
import com.google.crypto.tink.shaded.protobuf.EnumC0897z;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: q3.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1596m0 extends com.google.crypto.tink.shaded.protobuf.A {
    private static final C1596m0 DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.b0 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC0880h keyValue_ = AbstractC0880h.f7017L;
    private C1607s0 params_;
    private int version_;

    static {
        C1596m0 c1596m0 = new C1596m0();
        DEFAULT_INSTANCE = c1596m0;
        com.google.crypto.tink.shaded.protobuf.A.t(C1596m0.class, c1596m0);
    }

    public static C1594l0 D() {
        return (C1594l0) DEFAULT_INSTANCE.h();
    }

    public static C1596m0 E(AbstractC0880h abstractC0880h, C0888p c0888p) {
        return (C1596m0) com.google.crypto.tink.shaded.protobuf.A.r(DEFAULT_INSTANCE, abstractC0880h, c0888p);
    }

    public static void w(C1596m0 c1596m0) {
        c1596m0.version_ = 0;
    }

    public static void x(C1596m0 c1596m0, C1607s0 c1607s0) {
        c1596m0.getClass();
        c1607s0.getClass();
        c1596m0.params_ = c1607s0;
    }

    public static void y(C1596m0 c1596m0, C0879g c0879g) {
        c1596m0.getClass();
        c1596m0.keyValue_ = c0879g;
    }

    public static C1596m0 z() {
        return DEFAULT_INSTANCE;
    }

    public final AbstractC0880h A() {
        return this.keyValue_;
    }

    public final C1607s0 B() {
        C1607s0 c1607s0 = this.params_;
        if (c1607s0 == null) {
            return C1607s0.y();
        }
        return c1607s0;
    }

    public final int C() {
        return this.version_;
    }

    /* JADX WARN: Type inference failed for: r4v12, types: [com.google.crypto.tink.shaded.protobuf.b0, java.lang.Object] */
    @Override // com.google.crypto.tink.shaded.protobuf.A
    public final Object i(EnumC0897z enumC0897z) {
        com.google.crypto.tink.shaded.protobuf.b0 b0Var;
        switch (AbstractC1592k0.f12468a[enumC0897z.ordinal()]) {
            case 1:
                return new C1596m0();
            case 2:
                return new AbstractC0895x(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"version_", "params_", "keyValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.b0 b0Var2 = PARSER;
                if (b0Var2 == null) {
                    synchronized (C1596m0.class) {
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
}
