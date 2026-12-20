package p107gc;

/* JADX INFO: renamed from: gc.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2748i implements E3, O1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f28254c;

    public AbstractC2748i() {
        this.f28252a = new byte[4];
        this.f28253b = 0;
    }

    public AbstractC2748i(AbstractC2748i abstractC2748i) {
        this.f28252a = new byte[4];
        g(abstractC2748i);
    }

    @Override // p107gc.InterfaceC2821u1
    public void b() {
        this.f28254c = 0L;
        this.f28253b = 0;
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f28252a;
            if (i10 >= bArr.length) {
                return;
            }
            bArr[i10] = 0;
            i10++;
        }
    }

    @Override // p107gc.InterfaceC2821u1
    public final void b(int i10, int i11, byte[] bArr) {
        int i12 = 0;
        int iMax = Math.max(0, i11);
        int i13 = this.f28253b;
        byte[] bArr2 = this.f28252a;
        if (i13 != 0) {
            int i14 = 0;
            while (true) {
                if (i14 >= iMax) {
                    i12 = i14;
                    break;
                }
                int i15 = this.f28253b;
                int i16 = i15 + 1;
                this.f28253b = i16;
                int i17 = i14 + 1;
                bArr2[i15] = bArr[i14 + i10];
                if (i16 == 4) {
                    h(0, bArr2);
                    this.f28253b = 0;
                    i12 = i17;
                    break;
                }
                i14 = i17;
            }
        }
        int i18 = ((iMax - i12) & (-4)) + i12;
        while (i12 < i18) {
            h(i10 + i12, bArr);
            i12 += 4;
        }
        while (i12 < iMax) {
            int i19 = this.f28253b;
            this.f28253b = i19 + 1;
            bArr2[i19] = bArr[i12 + i10];
            i12++;
        }
        this.f28254c += (long) iMax;
    }

    @Override // p107gc.InterfaceC2821u1
    public final void c(byte b10) {
        int i10 = this.f28253b;
        int i11 = i10 + 1;
        this.f28253b = i11;
        byte[] bArr = this.f28252a;
        bArr[i10] = b10;
        if (i11 == bArr.length) {
            h(0, bArr);
            this.f28253b = 0;
        }
        this.f28254c++;
    }

    @Override // p107gc.E3
    public final int e() {
        return 64;
    }

    public abstract void f(long j10);

    public final void g(AbstractC2748i abstractC2748i) {
        byte[] bArr = abstractC2748i.f28252a;
        System.arraycopy(bArr, 0, this.f28252a, 0, bArr.length);
        this.f28253b = abstractC2748i.f28253b;
        this.f28254c = abstractC2748i.f28254c;
    }

    public abstract void h(int i10, byte[] bArr);

    public final void i() {
        long j10 = this.f28254c << 3;
        byte b10 = -128;
        while (true) {
            c(b10);
            if (this.f28253b == 0) {
                f(j10);
                j();
                return;
            }
            b10 = 0;
        }
    }

    public abstract void j();
}
