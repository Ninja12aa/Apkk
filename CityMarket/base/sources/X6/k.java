package X6;

/* JADX INFO: compiled from: InsecureNonceChaCha20.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends l {
    public k(byte[] bArr, int i10) {
        super(bArr, i10);
    }

    @Override // X6.l
    public final int[] b(int[] iArr, int i10) {
        if (iArr.length != 3) {
            throw new IllegalArgumentException(String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", Integer.valueOf(iArr.length * 32)));
        }
        int[] iArr2 = new int[16];
        int[] iArr3 = this.f9572a;
        int[] iArr4 = i.f9569a;
        System.arraycopy(iArr4, 0, iArr2, 0, iArr4.length);
        System.arraycopy(iArr3, 0, iArr2, iArr4.length, 8);
        iArr2[12] = i10;
        System.arraycopy(iArr, 0, iArr2, 13, iArr.length);
        return iArr2;
    }

    @Override // X6.l
    public final int c() {
        return 12;
    }
}
