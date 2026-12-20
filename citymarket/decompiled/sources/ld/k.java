package ld;

import ld.j;

/* loaded from: classes3.dex */
final class k {

    /* renamed from: a, reason: collision with root package name */
    private final m f30637a;

    /* renamed from: b, reason: collision with root package name */
    private final h f30638b;

    /* renamed from: c, reason: collision with root package name */
    private byte[] f30639c;

    /* renamed from: d, reason: collision with root package name */
    private byte[] f30640d;

    k(m mVar) {
        if (mVar == null) {
            throw new NullPointerException("params == null");
        }
        this.f30637a = mVar;
        int c10 = mVar.c();
        this.f30638b = new h(mVar.b(), c10);
        this.f30639c = new byte[c10];
        this.f30640d = new byte[c10];
    }

    private byte[] a(byte[] bArr, int i10, int i11, j jVar) {
        int c10 = this.f30637a.c();
        if (bArr == null) {
            throw new NullPointerException("startHash == null");
        }
        if (bArr.length != c10) {
            throw new IllegalArgumentException("startHash needs to be " + c10 + "bytes");
        }
        if (jVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (jVar.d() == null) {
            throw new NullPointerException("otsHashAddress byte array == null");
        }
        int i12 = i10 + i11;
        if (i12 > this.f30637a.d() - 1) {
            throw new IllegalArgumentException("max chain length must not be greater than w");
        }
        if (i11 == 0) {
            return bArr;
        }
        byte[] a10 = a(bArr, i10, i11 - 1, jVar);
        j jVar2 = (j) ((j.b) ((j.b) ((j.b) new j.b().g(jVar.b())).h(jVar.c())).p(jVar.g()).n(jVar.e()).o(i12 - 1).f(0)).l();
        byte[] c11 = this.f30638b.c(this.f30640d, jVar2.d());
        byte[] c12 = this.f30638b.c(this.f30640d, ((j) ((j.b) ((j.b) ((j.b) new j.b().g(jVar2.b())).h(jVar2.c())).p(jVar2.g()).n(jVar2.e()).o(jVar2.f()).f(1)).l()).d());
        byte[] bArr2 = new byte[c10];
        for (int i13 = 0; i13 < c10; i13++) {
            bArr2[i13] = (byte) (a10[i13] ^ c12[i13]);
        }
        return this.f30638b.a(c11, bArr2);
    }

    private byte[] b(int i10) {
        if (i10 < 0 || i10 >= this.f30637a.a()) {
            throw new IllegalArgumentException("index out of bounds");
        }
        return this.f30638b.c(this.f30639c, a0.q(i10, 32));
    }

    protected h c() {
        return this.f30638b;
    }

    protected m d() {
        return this.f30637a;
    }

    n e(j jVar) {
        if (jVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        byte[][] bArr = new byte[this.f30637a.a()][];
        for (int i10 = 0; i10 < this.f30637a.a(); i10++) {
            jVar = (j) ((j.b) ((j.b) ((j.b) new j.b().g(jVar.b())).h(jVar.c())).p(jVar.g()).n(i10).o(jVar.f()).f(jVar.a())).l();
            bArr[i10] = a(b(i10), 0, this.f30637a.d() - 1, jVar);
        }
        return new n(this.f30637a, bArr);
    }

    protected byte[] f() {
        return xd.a.d(this.f30640d);
    }

    protected byte[] g(byte[] bArr, j jVar) {
        return this.f30638b.c(bArr, ((j) ((j.b) ((j.b) new j.b().g(jVar.b())).h(jVar.c())).p(jVar.g()).l()).d());
    }

    void h(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            throw new NullPointerException("secretKeySeed == null");
        }
        if (bArr.length != this.f30637a.c()) {
            throw new IllegalArgumentException("size of secretKeySeed needs to be equal to size of digest");
        }
        if (bArr2 == null) {
            throw new NullPointerException("publicSeed == null");
        }
        if (bArr2.length != this.f30637a.c()) {
            throw new IllegalArgumentException("size of publicSeed needs to be equal to size of digest");
        }
        this.f30639c = bArr;
        this.f30640d = bArr2;
    }
}
