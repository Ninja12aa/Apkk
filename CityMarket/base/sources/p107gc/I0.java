package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public class I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f27738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f27739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D0 f27741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final N f27742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f27743f;

    public I0(H h10, int i10) {
        this(h10, i10, null);
    }

    public I0(H h10, int i10, N n10) {
        if (i10 % 8 != 0) {
            throw new IllegalArgumentException("MAC size must be multiple of 8");
        }
        this.f27741d = new D0(h10);
        this.f27742e = n10;
        this.f27743f = i10 / 8;
        this.f27738a = new byte[h10.c()];
        this.f27739b = new byte[h10.c()];
        this.f27740c = 0;
    }

    public final void a(byte b10) {
        int i10 = this.f27740c;
        byte[] bArr = this.f27739b;
        if (i10 == bArr.length) {
            this.f27741d.a(0, 0, bArr, this.f27738a);
            this.f27740c = 0;
        }
        int i11 = this.f27740c;
        this.f27740c = i11 + 1;
        bArr[i11] = b10;
    }

    public final void b(int i10, int i11, byte[] bArr) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Can't have a negative input length!");
        }
        D0 d10 = this.f27741d;
        int iC = d10.f27657e.c();
        int i12 = this.f27740c;
        int i13 = iC - i12;
        byte[] bArr2 = this.f27739b;
        if (i11 > i13) {
            System.arraycopy(bArr, i10, bArr2, i12, i13);
            byte[] bArr3 = this.f27738a;
            d10.a(0, 0, bArr2, bArr3);
            this.f27740c = 0;
            i11 -= i13;
            i10 += i13;
            while (i11 > iC) {
                d10.a(i10, 0, bArr, bArr3);
                i11 -= iC;
                i10 += iC;
            }
        }
        System.arraycopy(bArr, i10, bArr2, this.f27740c, i11);
        this.f27740c += i11;
    }
}
