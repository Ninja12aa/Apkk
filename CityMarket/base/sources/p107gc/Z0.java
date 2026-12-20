package p107gc;

import p183l7.i;

/* JADX INFO: loaded from: classes3.dex */
public final class Z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2762k1 f28106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e5 f28107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f28108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f28109d;

    public Z0(C2762k1 c2762k1) {
        if (c2762k1 == null) {
            throw new NullPointerException("params == null");
        }
        this.f28106a = c2762k1;
        InterfaceC2821u1 interfaceC2821u1 = c2762k1.f28308a;
        int i10 = c2762k1.f28309b;
        this.f28107b = new e5(interfaceC2821u1, i10);
        this.f28108c = new byte[i10];
        this.f28109d = new byte[i10];
    }

    public final C2780n1 a(C2728e3 c2728e3) {
        C2762k1 c2762k1 = this.f28106a;
        byte[][] bArr = new byte[c2762k1.f28311d][];
        int i10 = 0;
        while (true) {
            int i11 = c2762k1.f28311d;
            if (i10 >= i11) {
                return new C2780n1(c2762k1, bArr);
            }
            C2728e3.b bVar = new C2728e3.b();
            bVar.f27944b = c2728e3.f27939a;
            bVar.f27945c = c2728e3.f27940b;
            bVar.f28221e = c2728e3.f28218e;
            bVar.f28222f = i10;
            bVar.f28223g = c2728e3.f28220g;
            bVar.f27946d = c2728e3.f27942d;
            c2728e3 = (C2728e3) bVar.a();
            if (i10 < 0 || i10 >= i11) {
                throw new IllegalArgumentException("index out of bounds");
            }
            bArr[i10] = c(this.f28107b.b(this.f28108c, C2852z2.u(32, i10)), c2762k1.f28310c - 1, c2728e3);
            i10++;
        }
    }

    public final void b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i10 = this.f28106a.f28309b;
        if (length != i10) {
            throw new IllegalArgumentException("size of secretKeySeed needs to be equal to size of digest");
        }
        if (bArr2 == null) {
            throw new NullPointerException("publicSeed == null");
        }
        if (bArr2.length != i10) {
            throw new IllegalArgumentException("size of publicSeed needs to be equal to size of digest");
        }
        this.f28108c = bArr;
        this.f28109d = bArr2;
    }

    public final byte[] c(byte[] bArr, int i10, C2728e3 c2728e3) {
        C2762k1 c2762k1 = this.f28106a;
        int i11 = c2762k1.f28309b;
        if (bArr.length != i11) {
            throw new IllegalArgumentException(i.h("startHash needs to be ", i11, "bytes"));
        }
        c2728e3.a();
        if (i10 > c2762k1.f28310c - 1) {
            throw new IllegalArgumentException("max chain length must not be greater than w");
        }
        if (i10 == 0) {
            return bArr;
        }
        byte[] bArrC = c(bArr, i10 - 1, c2728e3);
        C2728e3.b bVar = new C2728e3.b();
        bVar.f27944b = c2728e3.f27939a;
        bVar.f27945c = c2728e3.f27940b;
        bVar.f28221e = c2728e3.f28218e;
        bVar.f28222f = c2728e3.f28219f;
        bVar.f28223g = i10 - 1;
        bVar.f27946d = 0;
        C2728e3 c2728e4 = (C2728e3) bVar.a();
        byte[] bArr2 = this.f28109d;
        byte[] bArrA = c2728e4.a();
        e5 e5Var = this.f28107b;
        byte[] bArrB = e5Var.b(bArr2, bArrA);
        C2728e3.b bVar2 = new C2728e3.b();
        bVar2.f27944b = c2728e4.f27939a;
        bVar2.f27945c = c2728e4.f27940b;
        bVar2.f28221e = c2728e4.f28218e;
        bVar2.f28222f = c2728e4.f28219f;
        bVar2.f28223g = c2728e4.f28220g;
        bVar2.f27946d = 1;
        byte[] bArrB2 = e5Var.b(this.f28109d, ((C2728e3) bVar2.a()).a());
        byte[] bArr3 = new byte[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            bArr3[i12] = (byte) (bArrC[i12] ^ bArrB2[i12]);
        }
        int length = bArrB.length;
        int i13 = e5Var.f28228b;
        if (length != i13) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (i11 == i13) {
            return e5Var.a(bArrB, 0, bArr3);
        }
        throw new IllegalArgumentException("wrong in length");
    }

    public final byte[] d(byte[] bArr, C2728e3 c2728e3) {
        C2728e3.b bVar = new C2728e3.b();
        bVar.f27944b = c2728e3.f27939a;
        bVar.f27945c = c2728e3.f27940b;
        bVar.f28221e = c2728e3.f28218e;
        return this.f28107b.b(bArr, ((C2728e3) bVar.a()).a());
    }
}
