package g3;

import androidx.datastore.preferences.protobuf.AbstractC0687j;
import java.security.InvalidKeyException;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c extends AbstractC0687j {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7609c;

    public c(byte[] bArr, int i6, int i7) {
        this.f7609c = i7;
        if (bArr.length == 32) {
            this.f5929b = AbstractC1006a.c(bArr);
            this.f5928a = i6;
            return;
        }
        throw new InvalidKeyException("The key length in bytes must be 32.");
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final int[] c(int[] iArr, int i6) {
        switch (this.f7609c) {
            case 0:
                if (iArr.length == 3) {
                    int[] iArr2 = new int[16];
                    int[] iArr3 = (int[]) this.f5929b;
                    int[] iArr4 = AbstractC1006a.f7604a;
                    System.arraycopy(iArr4, 0, iArr2, 0, iArr4.length);
                    System.arraycopy(iArr3, 0, iArr2, iArr4.length, 8);
                    iArr2[12] = i6;
                    System.arraycopy(iArr, 0, iArr2, 13, iArr.length);
                    return iArr2;
                }
                throw new IllegalArgumentException(String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", Integer.valueOf(iArr.length * 32)));
            default:
                if (iArr.length == 6) {
                    int[] iArr5 = new int[16];
                    int[] iArr6 = (int[]) this.f5929b;
                    int[] iArr7 = AbstractC1006a.f7604a;
                    System.arraycopy(iArr7, 0, r0, 0, iArr7.length);
                    System.arraycopy(iArr6, 0, r0, iArr7.length, 8);
                    int[] iArr8 = {0, 0, 0, 0, iArr8[12], iArr8[13], iArr8[14], iArr8[15], 0, 0, 0, 0, iArr[0], iArr[1], iArr[2], iArr[3]};
                    AbstractC1006a.b(iArr8);
                    int[] copyOf = Arrays.copyOf(iArr8, 8);
                    System.arraycopy(iArr7, 0, iArr5, 0, iArr7.length);
                    System.arraycopy(copyOf, 0, iArr5, iArr7.length, 8);
                    iArr5[12] = i6;
                    iArr5[13] = 0;
                    iArr5[14] = iArr[4];
                    iArr5[15] = iArr[5];
                    return iArr5;
                }
                throw new IllegalArgumentException(String.format("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", Integer.valueOf(iArr.length * 32)));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final int i() {
        switch (this.f7609c) {
            case 0:
                return 12;
            default:
                return 24;
        }
    }
}
