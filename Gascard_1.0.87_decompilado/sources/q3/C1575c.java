package q3;

import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;
import com.google.crypto.tink.shaded.protobuf.AbstractC0895x;
import com.google.crypto.tink.shaded.protobuf.C0879g;
import com.google.crypto.tink.shaded.protobuf.C0888p;
import com.google.crypto.tink.shaded.protobuf.EnumC0897z;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: q3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1575c extends com.google.crypto.tink.shaded.protobuf.A {
    private static final C1575c DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.b0 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC0880h keyValue_ = AbstractC0880h.f7017L;
    private C1587i params_;
    private int version_;

    static {
        C1575c c1575c = new C1575c();
        DEFAULT_INSTANCE = c1575c;
        com.google.crypto.tink.shaded.protobuf.A.t(C1575c.class, c1575c);
    }

    public static C1573b C() {
        return (C1573b) DEFAULT_INSTANCE.h();
    }

    public static C1575c D(AbstractC0880h abstractC0880h, C0888p c0888p) {
        return (C1575c) com.google.crypto.tink.shaded.protobuf.A.r(DEFAULT_INSTANCE, abstractC0880h, c0888p);
    }

    public static void w(C1575c c1575c) {
        c1575c.version_ = 0;
    }

    public static void x(C1575c c1575c, C0879g c0879g) {
        c1575c.getClass();
        c1575c.keyValue_ = c0879g;
    }

    public static void y(C1575c c1575c, C1587i c1587i) {
        c1575c.getClass();
        c1587i.getClass();
        c1575c.params_ = c1587i;
    }

    public final C1587i A() {
        C1587i c1587i = this.params_;
        if (c1587i == null) {
            return C1587i.x();
        }
        return c1587i;
    }

    public final int B() {
        return this.version_;
    }

    /* JADX WARN: Type inference failed for: r4v12, types: [com.google.crypto.tink.shaded.protobuf.b0, java.lang.Object] */
    @Override // com.google.crypto.tink.shaded.protobuf.A
    public final Object i(EnumC0897z enumC0897z) {
        com.google.crypto.tink.shaded.protobuf.b0 b0Var;
        switch (AbstractC1571a.f12458a[enumC0897z.ordinal()]) {
            case 1:
                return new C1575c();
            case 2:
                return new AbstractC0895x(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003\t", new Object[]{"version_", "keyValue_", "params_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.b0 b0Var2 = PARSER;
                if (b0Var2 == null) {
                    synchronized (C1575c.class) {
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

    public final AbstractC0880h z() {
        return this.keyValue_;
    }
}
