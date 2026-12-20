package p107gc;

import I8.AbstractC0635c;

/* JADX INFO: loaded from: classes3.dex */
public class A4 extends Q {
    public A4() {
    }

    public A4(A4 a10) {
        super(a10);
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
        AbstractC0635c.j(bArr, i10 + 48, this.f27935k);
        AbstractC0635c.j(bArr, i10 + 56, this.f27936l);
        b();
        return 64;
    }

    @Override // p107gc.InterfaceC2821u1
    public final String a() {
        return "SHA-512";
    }

    @Override // p107gc.Q, p107gc.InterfaceC2821u1
    public final void b() {
        super.b();
        this.f27929e = 7640891576956012808L;
        this.f27930f = -4942790177534073029L;
        this.f27931g = 4354685564936845355L;
        this.f27932h = -6534734903238641935L;
        this.f27933i = 5840696475078001361L;
        this.f27934j = -7276294671716946913L;
        this.f27935k = 2270897969802886507L;
        this.f27936l = 6620516959819538809L;
    }

    @Override // p107gc.O1
    public final O1 c() {
        return new A4(this);
    }

    @Override // p107gc.InterfaceC2821u1
    public final int d() {
        return 64;
    }

    @Override // p107gc.O1
    public final void e(O1 o10) {
        g((A4) o10);
    }
}
