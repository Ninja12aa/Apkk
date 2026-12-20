package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public class K2 extends AbstractC2790p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f27819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f27820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f27821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f27822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final H f27823g;

    public K2(H h10, int i10) {
        super(h10);
        this.f27823g = h10;
        this.f27822f = i10 / 8;
        this.f27819c = new byte[h10.c()];
        this.f27820d = new byte[h10.c()];
        this.f27821e = new byte[h10.c()];
    }

    @Override // p107gc.H
    public final int a(int i10, int i11, byte[] bArr, byte[] bArr2) {
        d(bArr, i10, this.f27822f, bArr2, i11);
        return this.f27822f;
    }

    @Override // p107gc.H
    public final String a() {
        return this.f27823g.a() + "/OFB" + (this.f27822f * 8);
    }

    @Override // p107gc.AbstractC2790p
    public final byte b(byte b10) {
        int i10 = this.f27818b;
        byte[] bArr = this.f27821e;
        byte[] bArr2 = this.f27820d;
        if (i10 == 0) {
            this.f27823g.a(0, 0, bArr2, bArr);
        }
        int i11 = this.f27818b;
        int i12 = i11 + 1;
        this.f27818b = i12;
        byte b11 = (byte) (b10 ^ bArr[i11]);
        int i13 = this.f27822f;
        if (i12 == i13) {
            this.f27818b = 0;
            System.arraycopy(bArr2, i13, bArr2, 0, bArr2.length - i13);
            System.arraycopy(bArr, 0, bArr2, bArr2.length - i13, i13);
        }
        return b11;
    }

    @Override // p107gc.H
    public final void b() {
        byte[] bArr = this.f27819c;
        System.arraycopy(bArr, 0, this.f27820d, 0, bArr.length);
        this.f27818b = 0;
        this.f27823g.b();
    }

    @Override // p107gc.H
    public final int c() {
        return this.f27822f;
    }

    @Override // p107gc.H
    public final void c(boolean z10, InterfaceC2815t1 interfaceC2815t1) {
        boolean z11 = interfaceC2815t1 instanceof C2819u;
        H h10 = this.f27823g;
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
        byte[] bArr2 = this.f27819c;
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
