package ld;

import java.io.IOException;

/* loaded from: classes3.dex */
public final class s extends q implements xd.c {

    /* renamed from: c, reason: collision with root package name */
    private final r f30667c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f30668d;

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f30669e;

    /* renamed from: f, reason: collision with root package name */
    private final byte[] f30670f;

    /* renamed from: g, reason: collision with root package name */
    private final byte[] f30671g;

    /* renamed from: h, reason: collision with root package name */
    private volatile long f30672h;

    /* renamed from: i, reason: collision with root package name */
    private volatile ld.b f30673i;

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final r f30674a;

        /* renamed from: b, reason: collision with root package name */
        private long f30675b = 0;

        /* renamed from: c, reason: collision with root package name */
        private long f30676c = -1;

        /* renamed from: d, reason: collision with root package name */
        private byte[] f30677d = null;

        /* renamed from: e, reason: collision with root package name */
        private byte[] f30678e = null;

        /* renamed from: f, reason: collision with root package name */
        private byte[] f30679f = null;

        /* renamed from: g, reason: collision with root package name */
        private byte[] f30680g = null;

        /* renamed from: h, reason: collision with root package name */
        private ld.b f30681h = null;

        /* renamed from: i, reason: collision with root package name */
        private byte[] f30682i = null;

        /* renamed from: j, reason: collision with root package name */
        private x f30683j = null;

        public b(r rVar) {
            this.f30674a = rVar;
        }

        public s k() {
            return new s(this);
        }

        public b l(ld.b bVar) {
            if (bVar.b() == 0) {
                this.f30681h = new ld.b(bVar, (1 << this.f30674a.a()) - 1);
            } else {
                this.f30681h = bVar;
            }
            return this;
        }

        public b m(long j10) {
            this.f30675b = j10;
            return this;
        }

        public b n(long j10) {
            this.f30676c = j10;
            return this;
        }

        public b o(byte[] bArr) {
            this.f30679f = a0.c(bArr);
            return this;
        }

        public b p(byte[] bArr) {
            this.f30680g = a0.c(bArr);
            return this;
        }

        public b q(byte[] bArr) {
            this.f30678e = a0.c(bArr);
            return this;
        }

        public b r(byte[] bArr) {
            this.f30677d = a0.c(bArr);
            return this;
        }
    }

    private s(b bVar) {
        super(true, bVar.f30674a.e());
        r rVar = bVar.f30674a;
        this.f30667c = rVar;
        if (rVar == null) {
            throw new NullPointerException("params == null");
        }
        int f10 = rVar.f();
        byte[] bArr = bVar.f30682i;
        if (bArr != null) {
            if (bVar.f30683j == null) {
                throw new NullPointerException("xmss == null");
            }
            int a10 = rVar.a();
            int i10 = (a10 + 7) / 8;
            this.f30672h = a0.a(bArr, 0, i10);
            if (!a0.l(a10, this.f30672h)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            this.f30668d = a0.g(bArr, i10, f10);
            int i11 = i10 + f10;
            this.f30669e = a0.g(bArr, i11, f10);
            int i12 = i11 + f10;
            this.f30670f = a0.g(bArr, i12, f10);
            int i13 = i12 + f10;
            this.f30671g = a0.g(bArr, i13, f10);
            int i14 = i13 + f10;
            try {
                this.f30673i = ((ld.b) a0.f(a0.g(bArr, i14, bArr.length - i14), ld.b.class)).f(bVar.f30683j.g());
                return;
            } catch (IOException e10) {
                throw new IllegalArgumentException(e10.getMessage(), e10);
            } catch (ClassNotFoundException e11) {
                throw new IllegalArgumentException(e11.getMessage(), e11);
            }
        }
        this.f30672h = bVar.f30675b;
        byte[] bArr2 = bVar.f30677d;
        if (bArr2 == null) {
            this.f30668d = new byte[f10];
        } else {
            if (bArr2.length != f10) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.f30668d = bArr2;
        }
        byte[] bArr3 = bVar.f30678e;
        if (bArr3 == null) {
            this.f30669e = new byte[f10];
        } else {
            if (bArr3.length != f10) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.f30669e = bArr3;
        }
        byte[] bArr4 = bVar.f30679f;
        if (bArr4 == null) {
            this.f30670f = new byte[f10];
        } else {
            if (bArr4.length != f10) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.f30670f = bArr4;
        }
        byte[] bArr5 = bVar.f30680g;
        if (bArr5 == null) {
            this.f30671g = new byte[f10];
        } else {
            if (bArr5.length != f10) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.f30671g = bArr5;
        }
        ld.b bVar2 = bVar.f30681h;
        if (bVar2 == null) {
            bVar2 = (!a0.l(rVar.a(), bVar.f30675b) || bArr4 == null || bArr2 == null) ? new ld.b(bVar.f30676c + 1) : new ld.b(rVar, bVar.f30675b, bArr4, bArr2);
        }
        this.f30673i = bVar2;
        if (bVar.f30676c >= 0 && bVar.f30676c != this.f30673i.b()) {
            throw new IllegalArgumentException("maxIndex set but not reflected in state");
        }
    }

    public r b() {
        return this.f30667c;
    }

    public byte[] c() {
        byte[] f10;
        synchronized (this) {
            try {
                int f11 = this.f30667c.f();
                int a10 = (this.f30667c.a() + 7) / 8;
                byte[] bArr = new byte[a10 + f11 + f11 + f11 + f11];
                a0.e(bArr, a0.q(this.f30672h, a10), 0);
                a0.e(bArr, this.f30668d, a10);
                int i10 = a10 + f11;
                a0.e(bArr, this.f30669e, i10);
                int i11 = i10 + f11;
                a0.e(bArr, this.f30670f, i11);
                a0.e(bArr, this.f30671g, i11 + f11);
                try {
                    f10 = xd.a.f(bArr, a0.p(this.f30673i));
                } catch (IOException e10) {
                    throw new IllegalStateException("error serializing bds state: " + e10.getMessage(), e10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f10;
    }

    @Override // xd.c
    public byte[] getEncoded() {
        byte[] c10;
        synchronized (this) {
            c10 = c();
        }
        return c10;
    }
}
