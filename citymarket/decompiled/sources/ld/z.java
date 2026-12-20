package ld;

/* loaded from: classes3.dex */
public final class z extends p implements xd.c {

    /* renamed from: c, reason: collision with root package name */
    private final x f30718c;

    /* renamed from: d, reason: collision with root package name */
    private final int f30719d;

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f30720e;

    /* renamed from: f, reason: collision with root package name */
    private final byte[] f30721f;

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final x f30722a;

        /* renamed from: b, reason: collision with root package name */
        private byte[] f30723b = null;

        /* renamed from: c, reason: collision with root package name */
        private byte[] f30724c = null;

        /* renamed from: d, reason: collision with root package name */
        private byte[] f30725d = null;

        public b(x xVar) {
            this.f30722a = xVar;
        }

        public z e() {
            return new z(this);
        }

        public b f(byte[] bArr) {
            this.f30725d = a0.c(bArr);
            return this;
        }

        public b g(byte[] bArr) {
            this.f30724c = a0.c(bArr);
            return this;
        }

        public b h(byte[] bArr) {
            this.f30723b = a0.c(bArr);
            return this;
        }
    }

    private z(b bVar) {
        super(false, bVar.f30722a.f());
        x xVar = bVar.f30722a;
        this.f30718c = xVar;
        if (xVar == null) {
            throw new NullPointerException("params == null");
        }
        int h10 = xVar.h();
        byte[] bArr = bVar.f30725d;
        if (bArr == null) {
            if (xVar.e() != null) {
                this.f30719d = xVar.e().a();
            } else {
                this.f30719d = 0;
            }
            byte[] bArr2 = bVar.f30723b;
            if (bArr2 == null) {
                this.f30720e = new byte[h10];
            } else {
                if (bArr2.length != h10) {
                    throw new IllegalArgumentException("length of root must be equal to length of digest");
                }
                this.f30720e = bArr2;
            }
            byte[] bArr3 = bVar.f30724c;
            if (bArr3 == null) {
                this.f30721f = new byte[h10];
                return;
            } else {
                if (bArr3.length != h10) {
                    throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
                }
                this.f30721f = bArr3;
                return;
            }
        }
        if (bArr.length == h10 + h10) {
            this.f30719d = 0;
            this.f30720e = a0.g(bArr, 0, h10);
            this.f30721f = a0.g(bArr, h10, h10);
            return;
        }
        int i10 = h10 + 4 + h10;
        if (bArr.length == i10) {
            this.f30719d = xd.e.a(bArr, 0);
            this.f30720e = a0.g(bArr, 4, h10);
            this.f30721f = a0.g(bArr, 4 + h10, h10);
        } else {
            System.err.println(bArr.length + " " + i10);
            throw new IllegalArgumentException("public key has wrong size");
        }
    }

    public x b() {
        return this.f30718c;
    }

    public byte[] c() {
        return a0.c(this.f30721f);
    }

    public byte[] d() {
        return a0.c(this.f30720e);
    }

    public byte[] e() {
        byte[] bArr;
        int h10 = this.f30718c.h();
        int i10 = this.f30719d;
        int i11 = 0;
        if (i10 != 0) {
            bArr = new byte[h10 + 4 + h10];
            xd.e.c(i10, bArr, 0);
            i11 = 4;
        } else {
            bArr = new byte[h10 + h10];
        }
        a0.e(bArr, this.f30720e, i11);
        a0.e(bArr, this.f30721f, i11 + h10);
        return bArr;
    }

    @Override // xd.c
    public byte[] getEncoded() {
        return e();
    }
}
