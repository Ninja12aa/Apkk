package dd;

/* loaded from: classes3.dex */
class n {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f26488a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f26489b;

    /* renamed from: c, reason: collision with root package name */
    private final uc.a f26490c;

    /* renamed from: d, reason: collision with root package name */
    private int f26491d;

    /* renamed from: e, reason: collision with root package name */
    private int f26492e;

    public n(byte[] bArr, byte[] bArr2, uc.a aVar) {
        this.f26488a = bArr;
        this.f26489b = bArr2;
        this.f26490c = aVar;
    }

    public void a(byte[] bArr, boolean z10, int i10) {
        b(bArr, i10);
        if (z10) {
            this.f26492e++;
        }
    }

    public byte[] b(byte[] bArr, int i10) {
        if (bArr.length < this.f26490c.e()) {
            throw new IllegalArgumentException("target length is less than digest size.");
        }
        uc.a aVar = this.f26490c;
        byte[] bArr2 = this.f26488a;
        aVar.update(bArr2, 0, bArr2.length);
        this.f26490c.b((byte) (this.f26491d >>> 24));
        this.f26490c.b((byte) (this.f26491d >>> 16));
        this.f26490c.b((byte) (this.f26491d >>> 8));
        this.f26490c.b((byte) this.f26491d);
        this.f26490c.b((byte) (this.f26492e >>> 8));
        this.f26490c.b((byte) this.f26492e);
        this.f26490c.b((byte) -1);
        uc.a aVar2 = this.f26490c;
        byte[] bArr3 = this.f26489b;
        aVar2.update(bArr3, 0, bArr3.length);
        this.f26490c.a(bArr, i10);
        return bArr;
    }

    public void c(int i10) {
        this.f26492e = i10;
    }

    public void d(int i10) {
        this.f26491d = i10;
    }
}
