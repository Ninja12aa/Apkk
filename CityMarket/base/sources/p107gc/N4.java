package p107gc;

import p183l7.i;

/* JADX INFO: loaded from: classes3.dex */
public class N4 extends AbstractC2717c4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC2821u1 f27882d;

    public N4(InterfaceC2821u1 interfaceC2821u1) {
        this.f27882d = interfaceC2821u1;
    }

    @Override // p107gc.AbstractC2717c4
    public final C2819u a(int i10) {
        int i11 = i10 / 8;
        if (i11 > this.f27882d.d()) {
            throw new IllegalArgumentException(i.h("Can't generate a derived key ", i11, " bytes long."));
        }
        byte[] bArrC = c();
        return new C2819u(new C2801q4(bArrC, 0, 0), bArrC, 0, i11);
    }

    @Override // p107gc.AbstractC2717c4
    public final C2801q4 b() {
        if (this.f27882d.d() >= 0) {
            return new C2801q4(c(), 0, 0);
        }
        throw new IllegalArgumentException(i.h("Can't generate a derived key ", 0, " bytes long."));
    }

    public final byte[] c() {
        InterfaceC2821u1 interfaceC2821u1 = this.f27882d;
        int iD = interfaceC2821u1.d();
        byte[] bArr = new byte[iD];
        byte[] bArr2 = this.f28166a;
        interfaceC2821u1.b(0, bArr2.length, bArr2);
        byte[] bArr3 = this.f28167b;
        interfaceC2821u1.b(0, bArr3.length, bArr3);
        interfaceC2821u1.a(0, bArr);
        for (int i10 = 1; i10 < this.f28168c; i10++) {
            interfaceC2821u1.b(0, iD, bArr);
            interfaceC2821u1.a(0, bArr);
        }
        return bArr;
    }
}
