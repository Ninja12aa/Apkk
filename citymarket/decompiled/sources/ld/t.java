package ld;

/* loaded from: classes3.dex */
public final class t extends q implements xd.c {

    /* renamed from: c, reason: collision with root package name */
    private final r f30684c;

    /* renamed from: d, reason: collision with root package name */
    private final int f30685d;

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f30686e;

    /* renamed from: f, reason: collision with root package name */
    private final byte[] f30687f;

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final r f30688a;

        /* renamed from: b, reason: collision with root package name */
        private byte[] f30689b = null;

        /* renamed from: c, reason: collision with root package name */
        private byte[] f30690c = null;

        /* renamed from: d, reason: collision with root package name */
        private byte[] f30691d = null;

        public b(r rVar) {
            this.f30688a = rVar;
        }

        public t e() {
            return new t(this);
        }

        public b f(byte[] bArr) {
            this.f30691d = a0.c(bArr);
            return this;
        }

        public b g(byte[] bArr) {
            this.f30690c = a0.c(bArr);
            return this;
        }

        public b h(byte[] bArr) {
            this.f30689b = a0.c(bArr);
            return this;
        }
    }

    private t(b bVar) {
        super(false, bVar.f30688a.e());
        r rVar = bVar.f30688a;
        this.f30684c = rVar;
        if (rVar == null) {
            throw new NullPointerException("params == null");
        }
        int f10 = rVar.f();
        byte[] bArr = bVar.f30691d;
        if (bArr != null) {
            if (bArr.length == f10 + f10) {
                this.f30685d = 0;
                this.f30686e = a0.g(bArr, 0, f10);
                this.f30687f = a0.g(bArr, f10, f10);
                return;
            } else {
                if (bArr.length != f10 + 4 + f10) {
                    throw new IllegalArgumentException("public key has wrong size");
                }
                this.f30685d = xd.e.a(bArr, 0);
                this.f30686e = a0.g(bArr, 4, f10);
                this.f30687f = a0.g(bArr, 4 + f10, f10);
                return;
            }
        }
        if (rVar.d() != null) {
            this.f30685d = rVar.d().a();
        } else {
            this.f30685d = 0;
        }
        byte[] bArr2 = bVar.f30689b;
        if (bArr2 == null) {
            this.f30686e = new byte[f10];
        } else {
            if (bArr2.length != f10) {
                throw new IllegalArgumentException("length of root must be equal to length of digest");
            }
            this.f30686e = bArr2;
        }
        byte[] bArr3 = bVar.f30690c;
        if (bArr3 == null) {
            this.f30687f = new byte[f10];
        } else {
            if (bArr3.length != f10) {
                throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
            }
            this.f30687f = bArr3;
        }
    }

    public r b() {
        return this.f30684c;
    }

    public byte[] c() {
        return a0.c(this.f30687f);
    }

    public byte[] d() {
        return a0.c(this.f30686e);
    }

    public byte[] e() {
        byte[] bArr;
        int f10 = this.f30684c.f();
        int i10 = this.f30685d;
        int i11 = 0;
        if (i10 != 0) {
            bArr = new byte[f10 + 4 + f10];
            xd.e.c(i10, bArr, 0);
            i11 = 4;
        } else {
            bArr = new byte[f10 + f10];
        }
        a0.e(bArr, this.f30686e, i11);
        a0.e(bArr, this.f30687f, i11 + f10);
        return bArr;
    }

    @Override // xd.c
    public byte[] getEncoded() {
        return e();
    }
}
