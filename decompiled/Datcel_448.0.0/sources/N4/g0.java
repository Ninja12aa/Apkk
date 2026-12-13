package N4;

import com.google.crypto.tink.shaded.protobuf.AbstractC0586b;
import com.google.crypto.tink.shaded.protobuf.AbstractC0607x;
import com.google.crypto.tink.shaded.protobuf.C0588d;
import com.google.crypto.tink.shaded.protobuf.C0595k;
import com.google.crypto.tink.shaded.protobuf.C0600p;
import com.google.crypto.tink.shaded.protobuf.C0606w;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;

/* loaded from: classes.dex */
public final class g0 extends AbstractC0607x {
    private static final g0 DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private com.google.crypto.tink.shaded.protobuf.A key_ = com.google.crypto.tink.shaded.protobuf.b0.f10842d;
    private int primaryKeyId_;

    static {
        g0 g0Var = new g0();
        DEFAULT_INSTANCE = g0Var;
        AbstractC0607x.t(g0.class, g0Var);
    }

    public static d0 C() {
        return (d0) DEFAULT_INSTANCE.h();
    }

    public static g0 D(ByteArrayInputStream byteArrayInputStream, C0600p c0600p) {
        AbstractC0607x s5 = AbstractC0607x.s(DEFAULT_INSTANCE, new C0595k(byteArrayInputStream), c0600p);
        AbstractC0607x.g(s5);
        return (g0) s5;
    }

    public static g0 E(byte[] bArr, C0600p c0600p) {
        g0 g0Var = DEFAULT_INSTANCE;
        int length = bArr.length;
        AbstractC0607x q4 = g0Var.q();
        try {
            com.google.crypto.tink.shaded.protobuf.a0 a0Var = com.google.crypto.tink.shaded.protobuf.a0.f10838c;
            a0Var.getClass();
            com.google.crypto.tink.shaded.protobuf.d0 a2 = a0Var.a(q4.getClass());
            C0588d c0588d = new C0588d();
            c0600p.getClass();
            a2.e(q4, bArr, 0, length, c0588d);
            a2.b(q4);
            AbstractC0607x.g(q4);
            return (g0) q4;
        } catch (com.google.crypto.tink.shaded.protobuf.D e9) {
            if (e9.f10794a) {
                throw new com.google.crypto.tink.shaded.protobuf.D(e9.getMessage(), e9);
            }
            throw e9;
        } catch (com.google.crypto.tink.shaded.protobuf.f0 e10) {
            throw new com.google.crypto.tink.shaded.protobuf.D(e10.getMessage());
        } catch (IOException e11) {
            if (e11.getCause() instanceof com.google.crypto.tink.shaded.protobuf.D) {
                throw ((com.google.crypto.tink.shaded.protobuf.D) e11.getCause());
            }
            throw new com.google.crypto.tink.shaded.protobuf.D(e11.getMessage(), e11);
        } catch (IndexOutOfBoundsException unused) {
            throw com.google.crypto.tink.shaded.protobuf.D.g();
        }
    }

    public static void w(g0 g0Var, int i9) {
        g0Var.primaryKeyId_ = i9;
    }

    public static void x(g0 g0Var, f0 f0Var) {
        g0Var.getClass();
        com.google.crypto.tink.shaded.protobuf.A a2 = g0Var.key_;
        if (!((AbstractC0586b) a2).f10841a) {
            int size = a2.size();
            g0Var.key_ = a2.a(size == 0 ? 10 : size * 2);
        }
        g0Var.key_.add(f0Var);
    }

    public final List A() {
        return this.key_;
    }

    public final int B() {
        return this.primaryKeyId_;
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
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "key_", f0.class});
            case 3:
                return new g0();
            case 4:
                return new d0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y9 = PARSER;
                if (y9 != null) {
                    return y9;
                }
                synchronized (g0.class) {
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

    public final f0 y(int i9) {
        return (f0) this.key_.get(i9);
    }

    public final int z() {
        return this.key_.size();
    }
}
