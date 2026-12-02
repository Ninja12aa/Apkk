package q3;

import com.google.crypto.tink.shaded.protobuf.AbstractC0874b;
import com.google.crypto.tink.shaded.protobuf.AbstractC0895x;
import com.google.crypto.tink.shaded.protobuf.C0882j;
import com.google.crypto.tink.shaded.protobuf.C0888p;
import com.google.crypto.tink.shaded.protobuf.EnumC0897z;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class H0 extends com.google.crypto.tink.shaded.protobuf.A {
    private static final H0 DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.b0 PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private com.google.crypto.tink.shaded.protobuf.E key_ = com.google.crypto.tink.shaded.protobuf.f0.f7009Q;
    private int primaryKeyId_;

    static {
        H0 h0 = new H0();
        DEFAULT_INSTANCE = h0;
        com.google.crypto.tink.shaded.protobuf.A.t(H0.class, h0);
    }

    public static E0 C() {
        return (E0) DEFAULT_INSTANCE.h();
    }

    public static H0 D(ByteArrayInputStream byteArrayInputStream, C0888p c0888p) {
        com.google.crypto.tink.shaded.protobuf.A s6 = com.google.crypto.tink.shaded.protobuf.A.s(DEFAULT_INSTANCE, new C0882j(byteArrayInputStream), c0888p);
        com.google.crypto.tink.shaded.protobuf.A.g(s6);
        return (H0) s6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.google.android.gms.internal.auth.D, java.lang.Object] */
    public static H0 E(byte[] bArr, C0888p c0888p) {
        H0 h0 = DEFAULT_INSTANCE;
        int length = bArr.length;
        com.google.crypto.tink.shaded.protobuf.A q6 = h0.q();
        try {
            com.google.crypto.tink.shaded.protobuf.e0 e0Var = com.google.crypto.tink.shaded.protobuf.e0.f7004c;
            e0Var.getClass();
            com.google.crypto.tink.shaded.protobuf.h0 a6 = e0Var.a(q6.getClass());
            ?? obj = new Object();
            c0888p.getClass();
            a6.i(q6, bArr, 0, length, obj);
            a6.b(q6);
            com.google.crypto.tink.shaded.protobuf.A.g(q6);
            return (H0) q6;
        } catch (com.google.crypto.tink.shaded.protobuf.G e5) {
            if (e5.f6967H) {
                throw new IOException(e5.getMessage(), e5);
            }
            throw e5;
        } catch (com.google.crypto.tink.shaded.protobuf.j0 e6) {
            throw new IOException(e6.getMessage());
        } catch (IOException e7) {
            if (e7.getCause() instanceof com.google.crypto.tink.shaded.protobuf.G) {
                throw ((com.google.crypto.tink.shaded.protobuf.G) e7.getCause());
            }
            throw new IOException(e7.getMessage(), e7);
        } catch (IndexOutOfBoundsException unused) {
            throw com.google.crypto.tink.shaded.protobuf.G.g();
        }
    }

    public static void w(H0 h0, int i6) {
        h0.primaryKeyId_ = i6;
    }

    public static void x(H0 h0, G0 g02) {
        int i6;
        h0.getClass();
        com.google.crypto.tink.shaded.protobuf.E e5 = h0.key_;
        if (!((AbstractC0874b) e5).f7000H) {
            int size = e5.size();
            if (size == 0) {
                i6 = 10;
            } else {
                i6 = size * 2;
            }
            h0.key_ = e5.o(i6);
        }
        h0.key_.add(g02);
    }

    public final List A() {
        return this.key_;
    }

    public final int B() {
        return this.primaryKeyId_;
    }

    /* JADX WARN: Type inference failed for: r4v12, types: [com.google.crypto.tink.shaded.protobuf.b0, java.lang.Object] */
    @Override // com.google.crypto.tink.shaded.protobuf.A
    public final Object i(EnumC0897z enumC0897z) {
        com.google.crypto.tink.shaded.protobuf.b0 b0Var;
        switch (D0.f12444a[enumC0897z.ordinal()]) {
            case 1:
                return new H0();
            case 2:
                return new AbstractC0895x(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "key_", G0.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.b0 b0Var2 = PARSER;
                if (b0Var2 == null) {
                    synchronized (H0.class) {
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

    public final G0 y(int i6) {
        return (G0) this.key_.get(i6);
    }

    public final int z() {
        return this.key_.size();
    }
}
