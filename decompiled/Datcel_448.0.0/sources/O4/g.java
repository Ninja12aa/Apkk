package O4;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class g implements C4.a {

    /* renamed from: a, reason: collision with root package name */
    public final k f5031a;

    /* renamed from: b, reason: collision with root package name */
    public final C4.j f5032b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5033c;

    public g(k kVar, C4.j jVar, int i9) {
        this.f5031a = kVar;
        this.f5032b = jVar;
        this.f5033c = i9;
    }

    @Override // C4.a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        a aVar = (a) this.f5031a;
        aVar.getClass();
        int length = bArr.length;
        int i9 = aVar.f5013b;
        int i10 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER - i9;
        if (length > i10) {
            throw new GeneralSecurityException(h.e.i(i10, "plaintext length can not exceed "));
        }
        byte[] bArr3 = new byte[bArr.length + i9];
        byte[] a2 = n.a(i9);
        System.arraycopy(a2, 0, bArr3, 0, i9);
        aVar.a(bArr, 0, bArr.length, bArr3, aVar.f5013b, a2, true);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return u2.i.n(bArr3, this.f5032b.b(u2.i.n(bArr2, bArr3, Arrays.copyOf(ByteBuffer.allocate(8).putLong(bArr2.length * 8).array(), 8))));
    }

    @Override // C4.a
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i9 = this.f5033c;
        if (length < i9) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length - i9);
        byte[] copyOfRange2 = Arrays.copyOfRange(bArr, bArr.length - i9, bArr.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        this.f5032b.a(copyOfRange2, u2.i.n(bArr2, copyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(bArr2.length * 8).array(), 8)));
        a aVar = (a) this.f5031a;
        aVar.getClass();
        int length2 = copyOfRange.length;
        int i10 = aVar.f5013b;
        if (length2 < i10) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr3 = new byte[i10];
        System.arraycopy(copyOfRange, 0, bArr3, 0, i10);
        int length3 = copyOfRange.length;
        int i11 = aVar.f5013b;
        byte[] bArr4 = new byte[length3 - i11];
        aVar.a(copyOfRange, i11, copyOfRange.length - i11, bArr4, 0, bArr3, false);
        return bArr4;
    }
}
