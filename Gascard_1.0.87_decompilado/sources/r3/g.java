package r3;

import e3.InterfaceC0922a;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g implements InterfaceC0922a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12558a;

    /* renamed from: b, reason: collision with root package name */
    public final g3.d f12559b;

    public g(byte[] bArr, int i6) {
        this.f12558a = i6;
        switch (i6) {
            case 1:
                this.f12559b = new g3.d(bArr, 1);
                return;
            default:
                this.f12559b = new g3.d(bArr, 0);
                return;
        }
    }

    @Override // e3.InterfaceC0922a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        switch (this.f12558a) {
            case 0:
                ByteBuffer allocate = ByteBuffer.allocate(bArr.length + 28);
                byte[] a6 = q.a(12);
                allocate.put(a6);
                this.f12559b.b(allocate, a6, bArr, bArr2);
                return allocate.array();
            default:
                ByteBuffer allocate2 = ByteBuffer.allocate(bArr.length + 40);
                byte[] a7 = q.a(24);
                allocate2.put(a7);
                this.f12559b.b(allocate2, a7, bArr, bArr2);
                return allocate2.array();
        }
    }

    @Override // e3.InterfaceC0922a
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        switch (this.f12558a) {
            case 0:
                if (bArr.length >= 28) {
                    byte[] copyOf = Arrays.copyOf(bArr, 12);
                    return this.f12559b.a(ByteBuffer.wrap(bArr, 12, bArr.length - 12), copyOf, bArr2);
                }
                throw new GeneralSecurityException("ciphertext too short");
            default:
                if (bArr.length >= 40) {
                    byte[] copyOf2 = Arrays.copyOf(bArr, 24);
                    return this.f12559b.a(ByteBuffer.wrap(bArr, 24, bArr.length - 24), copyOf2, bArr2);
                }
                throw new GeneralSecurityException("ciphertext too short");
        }
    }
}
