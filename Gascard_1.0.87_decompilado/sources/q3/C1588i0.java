package q3;

import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;
import com.google.crypto.tink.shaded.protobuf.AbstractC0895x;
import com.google.crypto.tink.shaded.protobuf.C0879g;
import com.google.crypto.tink.shaded.protobuf.C0882j;
import com.google.crypto.tink.shaded.protobuf.C0888p;
import com.google.crypto.tink.shaded.protobuf.EnumC0897z;
import java.io.ByteArrayInputStream;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: q3.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1588i0 extends com.google.crypto.tink.shaded.protobuf.A {
    private static final C1588i0 DEFAULT_INSTANCE;
    public static final int ENCRYPTED_KEYSET_FIELD_NUMBER = 2;
    public static final int KEYSET_INFO_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.b0 PARSER;
    private AbstractC0880h encryptedKeyset_ = AbstractC0880h.f7017L;
    private M0 keysetInfo_;

    static {
        C1588i0 c1588i0 = new C1588i0();
        DEFAULT_INSTANCE = c1588i0;
        com.google.crypto.tink.shaded.protobuf.A.t(C1588i0.class, c1588i0);
    }

    public static C1588i0 A(ByteArrayInputStream byteArrayInputStream, C0888p c0888p) {
        com.google.crypto.tink.shaded.protobuf.A s6 = com.google.crypto.tink.shaded.protobuf.A.s(DEFAULT_INSTANCE, new C0882j(byteArrayInputStream), c0888p);
        com.google.crypto.tink.shaded.protobuf.A.g(s6);
        return (C1588i0) s6;
    }

    public static void w(C1588i0 c1588i0, C0879g c0879g) {
        c1588i0.getClass();
        c1588i0.encryptedKeyset_ = c0879g;
    }

    public static void x(C1588i0 c1588i0, M0 m02) {
        c1588i0.getClass();
        c1588i0.keysetInfo_ = m02;
    }

    public static C1586h0 z() {
        return (C1586h0) DEFAULT_INSTANCE.h();
    }

    /* JADX WARN: Type inference failed for: r4v12, types: [com.google.crypto.tink.shaded.protobuf.b0, java.lang.Object] */
    @Override // com.google.crypto.tink.shaded.protobuf.A
    public final Object i(EnumC0897z enumC0897z) {
        com.google.crypto.tink.shaded.protobuf.b0 b0Var;
        switch (AbstractC1584g0.f12466a[enumC0897z.ordinal()]) {
            case 1:
                return new C1588i0();
            case 2:
                return new AbstractC0895x(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003\t", new Object[]{"encryptedKeyset_", "keysetInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.b0 b0Var2 = PARSER;
                if (b0Var2 == null) {
                    synchronized (C1588i0.class) {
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

    public final AbstractC0880h y() {
        return this.encryptedKeyset_;
    }
}
