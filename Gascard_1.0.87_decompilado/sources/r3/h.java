package r3;

import B.AbstractC0025m0;
import O2.AbstractC0401y7;
import e3.InterfaceC0922a;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h implements InterfaceC0922a {

    /* renamed from: a, reason: collision with root package name */
    public final l f12560a;

    /* renamed from: b, reason: collision with root package name */
    public final e3.o f12561b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12562c;

    public h(l lVar, e3.o oVar, int i6) {
        this.f12560a = lVar;
        this.f12561b = oVar;
        this.f12562c = i6;
    }

    @Override // e3.InterfaceC0922a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        a aVar = (a) this.f12560a;
        aVar.getClass();
        int length = bArr.length;
        int i6 = aVar.f12538b;
        int i7 = Integer.MAX_VALUE - i6;
        if (length <= i7) {
            byte[] bArr3 = new byte[bArr.length + i6];
            byte[] a6 = q.a(i6);
            System.arraycopy(a6, 0, bArr3, 0, i6);
            aVar.a(bArr, 0, bArr.length, bArr3, aVar.f12538b, a6, true);
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            return AbstractC0401y7.a(bArr3, this.f12561b.b(AbstractC0401y7.a(bArr2, bArr3, Arrays.copyOf(ByteBuffer.allocate(8).putLong(bArr2.length * 8).array(), 8))));
        }
        throw new GeneralSecurityException(AbstractC0025m0.i(i7, "plaintext length can not exceed "));
    }

    @Override // e3.InterfaceC0922a
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i6 = this.f12562c;
        if (length >= i6) {
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length - i6);
            byte[] copyOfRange2 = Arrays.copyOfRange(bArr, bArr.length - i6, bArr.length);
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            this.f12561b.a(copyOfRange2, AbstractC0401y7.a(bArr2, copyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(bArr2.length * 8).array(), 8)));
            a aVar = (a) this.f12560a;
            aVar.getClass();
            int length2 = copyOfRange.length;
            int i7 = aVar.f12538b;
            if (length2 >= i7) {
                byte[] bArr3 = new byte[i7];
                System.arraycopy(copyOfRange, 0, bArr3, 0, i7);
                int length3 = copyOfRange.length;
                int i8 = aVar.f12538b;
                byte[] bArr4 = new byte[length3 - i8];
                aVar.a(copyOfRange, i8, copyOfRange.length - i8, bArr4, 0, bArr3, false);
                return bArr4;
            }
            throw new GeneralSecurityException("ciphertext too short");
        }
        throw new GeneralSecurityException("ciphertext too short");
    }
}
