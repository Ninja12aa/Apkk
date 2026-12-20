package nc;

/* loaded from: classes3.dex */
public class r0 extends i {
    public r0(byte[] bArr) {
        super(bArr);
    }

    private byte[] I() {
        byte[] bArr = this.f31991a;
        if (bArr[bArr.length - 1] != 90) {
            return bArr;
        }
        if (!D()) {
            byte[] bArr2 = this.f31991a;
            byte[] bArr3 = new byte[bArr2.length + 4];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length - 1);
            System.arraycopy(xd.g.d("0000Z"), 0, bArr3, this.f31991a.length - 1, 5);
            return bArr3;
        }
        if (!E()) {
            byte[] bArr4 = this.f31991a;
            byte[] bArr5 = new byte[bArr4.length + 2];
            System.arraycopy(bArr4, 0, bArr5, 0, bArr4.length - 1);
            System.arraycopy(xd.g.d("00Z"), 0, bArr5, this.f31991a.length - 1, 3);
            return bArr5;
        }
        if (!C()) {
            return this.f31991a;
        }
        int length = this.f31991a.length - 2;
        while (length > 0 && this.f31991a[length] == 48) {
            length--;
        }
        byte[] bArr6 = this.f31991a;
        if (bArr6[length] == 46) {
            byte[] bArr7 = new byte[length + 1];
            System.arraycopy(bArr6, 0, bArr7, 0, length);
            bArr7[length] = 90;
            return bArr7;
        }
        byte[] bArr8 = new byte[length + 2];
        int i10 = length + 1;
        System.arraycopy(bArr6, 0, bArr8, 0, i10);
        bArr8[i10] = 90;
        return bArr8;
    }

    @Override // nc.i, nc.s
    s A() {
        return this;
    }

    @Override // nc.i, nc.s
    s B() {
        return this;
    }

    @Override // nc.i, nc.s
    void v(q qVar, boolean z10) {
        qVar.n(z10, 24, I());
    }

    @Override // nc.i, nc.s
    int w() {
        int length = I().length;
        return b2.a(length) + 1 + length;
    }
}
