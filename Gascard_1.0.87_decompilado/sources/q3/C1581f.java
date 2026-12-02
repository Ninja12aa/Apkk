package q3;

import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;
import com.google.crypto.tink.shaded.protobuf.AbstractC0895x;
import com.google.crypto.tink.shaded.protobuf.C0888p;
import com.google.crypto.tink.shaded.protobuf.EnumC0897z;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: q3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1581f extends com.google.crypto.tink.shaded.protobuf.A {
    private static final C1581f DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 1;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.b0 PARSER;
    private int keySize_;
    private C1587i params_;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.crypto.tink.shaded.protobuf.A, q3.f] */
    static {
        ?? a6 = new com.google.crypto.tink.shaded.protobuf.A();
        DEFAULT_INSTANCE = a6;
        com.google.crypto.tink.shaded.protobuf.A.t(C1581f.class, a6);
    }

    public static C1579e A() {
        return (C1579e) DEFAULT_INSTANCE.h();
    }

    public static C1581f B(AbstractC0880h abstractC0880h, C0888p c0888p) {
        return (C1581f) com.google.crypto.tink.shaded.protobuf.A.r(DEFAULT_INSTANCE, abstractC0880h, c0888p);
    }

    public static void w(C1581f c1581f) {
        c1581f.keySize_ = 32;
    }

    public static void x(C1581f c1581f, C1587i c1587i) {
        c1581f.getClass();
        c1581f.params_ = c1587i;
    }

    /* JADX WARN: Type inference failed for: r4v12, types: [com.google.crypto.tink.shaded.protobuf.b0, java.lang.Object] */
    @Override // com.google.crypto.tink.shaded.protobuf.A
    public final Object i(EnumC0897z enumC0897z) {
        com.google.crypto.tink.shaded.protobuf.b0 b0Var;
        switch (AbstractC1577d.f12461a[enumC0897z.ordinal()]) {
            case 1:
                return new com.google.crypto.tink.shaded.protobuf.A();
            case 2:
                return new AbstractC0895x(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"keySize_", "params_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.b0 b0Var2 = PARSER;
                if (b0Var2 == null) {
                    synchronized (C1581f.class) {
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

    public final int y() {
        return this.keySize_;
    }

    public final C1587i z() {
        C1587i c1587i = this.params_;
        if (c1587i == null) {
            return C1587i.x();
        }
        return c1587i;
    }
}
