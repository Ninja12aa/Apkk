package q3;

import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;
import com.google.crypto.tink.shaded.protobuf.AbstractC0895x;
import com.google.crypto.tink.shaded.protobuf.C0888p;
import com.google.crypto.tink.shaded.protobuf.EnumC0897z;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: q3.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1593l extends com.google.crypto.tink.shaded.protobuf.A {
    public static final int AES_CTR_KEY_FIELD_NUMBER = 2;
    private static final C1593l DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.b0 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private r aesCtrKey_;
    private C1596m0 hmacKey_;
    private int version_;

    /* JADX WARN: Type inference failed for: r0v0, types: [q3.l, com.google.crypto.tink.shaded.protobuf.A] */
    static {
        ?? a6 = new com.google.crypto.tink.shaded.protobuf.A();
        DEFAULT_INSTANCE = a6;
        com.google.crypto.tink.shaded.protobuf.A.t(C1593l.class, a6);
    }

    public static C1591k C() {
        return (C1591k) DEFAULT_INSTANCE.h();
    }

    public static C1593l D(AbstractC0880h abstractC0880h, C0888p c0888p) {
        return (C1593l) com.google.crypto.tink.shaded.protobuf.A.r(DEFAULT_INSTANCE, abstractC0880h, c0888p);
    }

    public static void w(C1593l c1593l) {
        c1593l.version_ = 0;
    }

    public static void x(C1593l c1593l, r rVar) {
        c1593l.getClass();
        rVar.getClass();
        c1593l.aesCtrKey_ = rVar;
    }

    public static void y(C1593l c1593l, C1596m0 c1596m0) {
        c1593l.getClass();
        c1596m0.getClass();
        c1593l.hmacKey_ = c1596m0;
    }

    public final C1596m0 A() {
        C1596m0 c1596m0 = this.hmacKey_;
        if (c1596m0 == null) {
            return C1596m0.z();
        }
        return c1596m0;
    }

    public final int B() {
        return this.version_;
    }

    /* JADX WARN: Type inference failed for: r4v12, types: [com.google.crypto.tink.shaded.protobuf.b0, java.lang.Object] */
    @Override // com.google.crypto.tink.shaded.protobuf.A
    public final Object i(EnumC0897z enumC0897z) {
        com.google.crypto.tink.shaded.protobuf.b0 b0Var;
        switch (AbstractC1589j.f12467a[enumC0897z.ordinal()]) {
            case 1:
                return new com.google.crypto.tink.shaded.protobuf.A();
            case 2:
                return new AbstractC0895x(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\t", new Object[]{"version_", "aesCtrKey_", "hmacKey_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.b0 b0Var2 = PARSER;
                if (b0Var2 == null) {
                    synchronized (C1593l.class) {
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

    public final r z() {
        r rVar = this.aesCtrKey_;
        if (rVar == null) {
            return r.z();
        }
        return rVar;
    }
}
