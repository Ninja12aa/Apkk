package p107gc;

import I8.AbstractC0635c;

/* JADX INFO: renamed from: gc.k4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2765k4 extends Q {
    public C2765k4() {
    }

    public C2765k4(C2765k4 c2765k4) {
        super(c2765k4);
    }

    @Override // p107gc.InterfaceC2821u1
    public final int a(int i10, byte[] bArr) {
        l();
        AbstractC0635c.j(bArr, i10, this.f27929e);
        AbstractC0635c.j(bArr, i10 + 8, this.f27930f);
        AbstractC0635c.j(bArr, i10 + 16, this.f27931g);
        AbstractC0635c.j(bArr, i10 + 24, this.f27932h);
        AbstractC0635c.j(bArr, i10 + 32, this.f27933i);
        AbstractC0635c.j(bArr, i10 + 40, this.f27934j);
        b();
        return 48;
    }

    @Override // p107gc.InterfaceC2821u1
    public final String a() {
        return "SHA-384";
    }

    @Override // p107gc.Q, p107gc.InterfaceC2821u1
    public final void b() {
        super.b();
        this.f27929e = -3766243637369397544L;
        this.f27930f = 7105036623409894663L;
        this.f27931g = -7973340178411365097L;
        this.f27932h = 1526699215303891257L;
        this.f27933i = 7436329637833083697L;
        this.f27934j = -8163818279084223215L;
        this.f27935k = -2662702644619276377L;
        this.f27936l = 5167115440072839076L;
    }

    @Override // p107gc.O1
    public final O1 c() {
        return new C2765k4(this);
    }

    @Override // p107gc.InterfaceC2821u1
    public final int d() {
        return 48;
    }

    @Override // p107gc.O1
    public final void e(O1 o10) {
        g((C2765k4) o10);
    }
}
