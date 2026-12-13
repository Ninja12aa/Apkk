package V5;

import org.apache.tika.fork.ForkServer;

/* loaded from: classes.dex */
public final class f extends g {

    /* renamed from: c, reason: collision with root package name */
    public final g f7075c;

    public f(g gVar) {
        super(gVar.f7076a, gVar.f7077b);
        this.f7075c = gVar;
    }

    @Override // V5.g
    public final byte[] a() {
        byte[] a2 = this.f7075c.a();
        int i9 = this.f7076a * this.f7077b;
        byte[] bArr = new byte[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            bArr[i10] = (byte) (255 - (a2[i10] & ForkServer.ERROR));
        }
        return bArr;
    }

    @Override // V5.g
    public final byte[] b(byte[] bArr, int i9) {
        byte[] b9 = this.f7075c.b(bArr, i9);
        for (int i10 = 0; i10 < this.f7076a; i10++) {
            b9[i10] = (byte) (255 - (b9[i10] & ForkServer.ERROR));
        }
        return b9;
    }

    @Override // V5.g
    public final boolean c() {
        return this.f7075c.c();
    }

    @Override // V5.g
    public final g d() {
        return new f(this.f7075c.d());
    }
}
