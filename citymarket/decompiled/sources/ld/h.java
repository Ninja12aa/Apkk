package ld;

/* loaded from: classes3.dex */
final class h {

    /* renamed from: a, reason: collision with root package name */
    private final uc.a f30623a;

    /* renamed from: b, reason: collision with root package name */
    private final int f30624b;

    protected h(nc.n nVar, int i10) {
        if (nVar == null) {
            throw new NullPointerException("digest == null");
        }
        this.f30623a = f.a(nVar);
        this.f30624b = i10;
    }

    private byte[] d(int i10, byte[] bArr, byte[] bArr2) {
        byte[] q10 = a0.q(i10, this.f30624b);
        this.f30623a.update(q10, 0, q10.length);
        this.f30623a.update(bArr, 0, bArr.length);
        this.f30623a.update(bArr2, 0, bArr2.length);
        int i11 = this.f30624b;
        byte[] bArr3 = new byte[i11];
        uc.a aVar = this.f30623a;
        if (aVar instanceof uc.b) {
            ((uc.b) aVar).c(bArr3, 0, i11);
        } else {
            aVar.a(bArr3, 0);
        }
        return bArr3;
    }

    protected byte[] a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i10 = this.f30624b;
        if (length != i10) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == i10) {
            return d(0, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong in length");
    }

    protected byte[] b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i10 = this.f30624b;
        if (length != i10) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == i10 * 2) {
            return d(1, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong in length");
    }

    protected byte[] c(byte[] bArr, byte[] bArr2) {
        if (bArr.length != this.f30624b) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == 32) {
            return d(3, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong address length");
    }
}
