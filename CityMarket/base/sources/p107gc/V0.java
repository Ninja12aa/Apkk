package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public class V0 extends AbstractC2790p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f28032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f28033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f28034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f28035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f28036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final H f28037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f28038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f28039i;

    public V0(H h10, int i10) {
        super(h10);
        this.f28037g = h10;
        int i11 = i10 / 8;
        this.f28036f = i11;
        this.f28032b = new byte[h10.c()];
        this.f28033c = new byte[h10.c()];
        this.f28034d = new byte[h10.c()];
        this.f28035e = new byte[i11];
    }

    @Override // p107gc.H
    public final int a(int i10, int i11, byte[] bArr, byte[] bArr2) {
        d(bArr, i10, this.f28036f, bArr2, i11);
        return this.f28036f;
    }

    @Override // p107gc.H
    public final String a() {
        return this.f28037g.a() + "/CFB" + (this.f28036f * 8);
    }

    @Override // p107gc.AbstractC2790p
    public final byte b(byte b10) {
        byte b11;
        boolean z10 = this.f28038h;
        int i10 = this.f28036f;
        byte[] bArr = this.f28035e;
        H h10 = this.f28037g;
        byte[] bArr2 = this.f28033c;
        byte[] bArr3 = this.f28034d;
        if (z10) {
            if (this.f28039i == 0) {
                h10.a(0, 0, bArr2, bArr3);
            }
            int i11 = this.f28039i;
            b11 = (byte) (b10 ^ bArr3[i11]);
            int i12 = i11 + 1;
            this.f28039i = i12;
            bArr[i11] = b11;
            if (i12 == i10) {
                this.f28039i = 0;
                System.arraycopy(bArr2, i10, bArr2, 0, bArr2.length - i10);
                System.arraycopy(bArr, 0, bArr2, bArr2.length - i10, i10);
            }
        } else {
            if (this.f28039i == 0) {
                h10.a(0, 0, bArr2, bArr3);
            }
            int i13 = this.f28039i;
            bArr[i13] = b10;
            int i14 = i13 + 1;
            this.f28039i = i14;
            b11 = (byte) (b10 ^ bArr3[i13]);
            if (i14 == i10) {
                this.f28039i = 0;
                System.arraycopy(bArr2, i10, bArr2, 0, bArr2.length - i10);
                System.arraycopy(bArr, 0, bArr2, bArr2.length - i10, i10);
            }
        }
        return b11;
    }

    @Override // p107gc.H
    public final void b() {
        byte[] bArr = this.f28032b;
        System.arraycopy(bArr, 0, this.f28033c, 0, bArr.length);
        C2761k0.b(this.f28035e);
        this.f28039i = 0;
        this.f28037g.b();
    }

    @Override // p107gc.H
    public final int c() {
        return this.f28036f;
    }

    @Override // p107gc.H
    public final void c(boolean z10, InterfaceC2815t1 interfaceC2815t1) {
        this.f28038h = z10;
        boolean z11 = interfaceC2815t1 instanceof C2819u;
        H h10 = this.f28037g;
        if (!z11) {
            b();
            if (interfaceC2815t1 != null) {
                h10.c(true, interfaceC2815t1);
                return;
            }
            return;
        }
        C2819u c2819u = (C2819u) interfaceC2815t1;
        byte[] bArr = c2819u.f28430a;
        int length = bArr.length;
        byte[] bArr2 = this.f28032b;
        if (length < bArr2.length) {
            System.arraycopy(bArr, 0, bArr2, bArr2.length - bArr.length, bArr.length);
            for (int i10 = 0; i10 < bArr2.length - bArr.length; i10++) {
                bArr2[i10] = 0;
            }
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        }
        b();
        InterfaceC2815t1 interfaceC2815t2 = c2819u.f28431b;
        if (interfaceC2815t2 != null) {
            h10.c(true, interfaceC2815t2);
        }
    }
}
