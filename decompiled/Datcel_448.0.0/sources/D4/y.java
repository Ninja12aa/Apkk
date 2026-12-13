package D4;

import N4.b0;
import com.google.crypto.tink.shaded.protobuf.AbstractC0585a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import com.google.crypto.tink.shaded.protobuf.D;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class y implements C4.a {

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f1508c = new byte[0];

    /* renamed from: a, reason: collision with root package name */
    public final b0 f1509a;

    /* renamed from: b, reason: collision with root package name */
    public final I4.b f1510b;

    public y(b0 b0Var, I4.b bVar) {
        this.f1509a = b0Var;
        this.f1510b = bVar;
    }

    @Override // C4.a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        AbstractC0585a a2;
        b0 b0Var = this.f1509a;
        AtomicReference atomicReference = C4.o.f1110a;
        synchronized (C4.o.class) {
            try {
                com.google.crypto.tink.internal.h hVar = ((C4.e) C4.o.f1110a.get()).a(b0Var.B()).f1085a;
                Class cls = hVar.f10760c;
                if (!hVar.f10759b.keySet().contains(cls) && !Void.class.equals(cls)) {
                    throw new IllegalArgumentException("Given internalKeyMananger " + hVar.toString() + " does not support primitive class " + cls.getName());
                }
                if (!((Boolean) C4.o.f1112c.get(b0Var.B())).booleanValue()) {
                    throw new GeneralSecurityException("newKey-operation not permitted for key type " + b0Var.B());
                }
                AbstractC0593i C8 = b0Var.C();
                try {
                    com.google.crypto.tink.internal.g d4 = hVar.d();
                    AbstractC0585a g2 = d4.g(C8);
                    d4.k(g2);
                    a2 = d4.a(g2);
                } catch (D e9) {
                    throw new GeneralSecurityException("Failures parsing proto of type ".concat(((Class) hVar.d().f10757a).getName()), e9);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        byte[] e10 = a2.e();
        byte[] a4 = this.f1510b.a(e10, f1508c);
        byte[] a6 = ((C4.a) C4.o.d(this.f1509a.B(), e10)).a(bArr, bArr2);
        return ByteBuffer.allocate(a4.length + 4 + a6.length).putInt(a4.length).put(a4).put(a6).array();
    }

    @Override // C4.a
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            int i9 = wrap.getInt();
            if (i9 <= 0 || i9 > bArr.length - 4) {
                throw new GeneralSecurityException("invalid ciphertext");
            }
            byte[] bArr3 = new byte[i9];
            wrap.get(bArr3, 0, i9);
            byte[] bArr4 = new byte[wrap.remaining()];
            wrap.get(bArr4, 0, wrap.remaining());
            return ((C4.a) C4.o.d(this.f1509a.B(), this.f1510b.b(bArr3, f1508c))).b(bArr4, bArr2);
        } catch (IndexOutOfBoundsException e9) {
            e = e9;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (NegativeArraySizeException e10) {
            e = e10;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (BufferUnderflowException e11) {
            e = e11;
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }
}
