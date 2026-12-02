package f3;

import B0.AbstractC0050m;
import com.google.crypto.tink.shaded.protobuf.AbstractC0873a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;
import e3.InterfaceC0922a;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import k3.C1371b;
import q3.A0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f3.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0944E implements InterfaceC0922a {

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f7412c = new byte[0];

    /* renamed from: a, reason: collision with root package name */
    public final A0 f7413a;

    /* renamed from: b, reason: collision with root package name */
    public final C1371b f7414b;

    public C0944E(A0 a02, C1371b c1371b) {
        this.f7413a = a02;
        this.f7414b = c1371b;
    }

    @Override // e3.InterfaceC0922a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        AbstractC0873a b6;
        A0 a02 = this.f7413a;
        AtomicReference atomicReference = e3.s.f7349a;
        synchronized (e3.s.class) {
            try {
                l3.e eVar = ((e3.f) e3.s.f7349a.get()).a(a02.B()).f7322a;
                Class cls = (Class) eVar.f11504b;
                if (!((Map) eVar.f11505c).keySet().contains(cls) && !Void.class.equals(cls)) {
                    throw new IllegalArgumentException("Given internalKeyMananger " + eVar.toString() + " does not support primitive class " + cls.getName());
                }
                if (((Boolean) e3.s.f7351c.get(a02.B())).booleanValue()) {
                    AbstractC0880h C6 = a02.C();
                    try {
                        AbstractC0050m e5 = eVar.e();
                        AbstractC0873a l4 = e5.l(C6);
                        e5.n(l4);
                        b6 = e5.b(l4);
                    } catch (com.google.crypto.tink.shaded.protobuf.G e6) {
                        throw new GeneralSecurityException("Failures parsing proto of type ".concat(((Class) eVar.e().f602a).getName()), e6);
                    }
                } else {
                    throw new GeneralSecurityException("newKey-operation not permitted for key type " + a02.B());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        byte[] e7 = b6.e();
        byte[] a6 = this.f7414b.a(e7, f7412c);
        byte[] a7 = ((InterfaceC0922a) e3.s.d(this.f7413a.B(), e7)).a(bArr, bArr2);
        return ByteBuffer.allocate(a6.length + 4 + a7.length).putInt(a6.length).put(a6).put(a7).array();
    }

    @Override // e3.InterfaceC0922a
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            int i6 = wrap.getInt();
            if (i6 > 0 && i6 <= bArr.length - 4) {
                byte[] bArr3 = new byte[i6];
                wrap.get(bArr3, 0, i6);
                byte[] bArr4 = new byte[wrap.remaining()];
                wrap.get(bArr4, 0, wrap.remaining());
                return ((InterfaceC0922a) e3.s.d(this.f7413a.B(), this.f7414b.b(bArr3, f7412c))).b(bArr4, bArr2);
            }
            throw new GeneralSecurityException("invalid ciphertext");
        } catch (IndexOutOfBoundsException e5) {
            e = e5;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (NegativeArraySizeException e6) {
            e = e6;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (BufferUnderflowException e7) {
            e = e7;
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }
}
