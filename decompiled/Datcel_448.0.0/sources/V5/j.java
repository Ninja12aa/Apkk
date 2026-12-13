package V5;

/* loaded from: classes.dex */
public final class j extends g {

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f7081c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7082d;

    /* renamed from: e, reason: collision with root package name */
    public final int f7083e;

    /* renamed from: f, reason: collision with root package name */
    public final int f7084f;

    /* renamed from: g, reason: collision with root package name */
    public final int f7085g;

    public j(int i9, int i10, int i11, int i12, int i13, int i14, byte[] bArr) {
        super(i13, i14);
        if (i13 + i11 > i9 || i14 + i12 > i10) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f7081c = bArr;
        this.f7082d = i9;
        this.f7083e = i10;
        this.f7084f = i11;
        this.f7085g = i12;
    }

    @Override // V5.g
    public final byte[] a() {
        int i9 = this.f7082d;
        byte[] bArr = this.f7081c;
        int i10 = this.f7076a;
        int i11 = this.f7077b;
        if (i10 == i9 && i11 == this.f7083e) {
            return bArr;
        }
        int i12 = i10 * i11;
        byte[] bArr2 = new byte[i12];
        int i13 = (this.f7085g * i9) + this.f7084f;
        if (i10 == i9) {
            System.arraycopy(bArr, i13, bArr2, 0, i12);
            return bArr2;
        }
        for (int i14 = 0; i14 < i11; i14++) {
            System.arraycopy(bArr, i13, bArr2, i14 * i10, i10);
            i13 += i9;
        }
        return bArr2;
    }

    @Override // V5.g
    public final byte[] b(byte[] bArr, int i9) {
        if (i9 < 0 || i9 >= this.f7077b) {
            throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i9)));
        }
        int i10 = this.f7076a;
        if (bArr == null || bArr.length < i10) {
            bArr = new byte[i10];
        }
        System.arraycopy(this.f7081c, ((i9 + this.f7085g) * this.f7082d) + this.f7084f, bArr, 0, i10);
        return bArr;
    }
}
