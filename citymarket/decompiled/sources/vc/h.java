package vc;

import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes3.dex */
public class h extends c {
    @Override // uc.a
    public int a(byte[] bArr, int i10) {
        m();
        xd.e.h(this.f35258e, bArr, i10);
        xd.e.h(this.f35259f, bArr, i10 + 8);
        xd.e.h(this.f35260g, bArr, i10 + 16);
        xd.e.h(this.f35261h, bArr, i10 + 24);
        xd.e.h(this.f35262i, bArr, i10 + 32);
        xd.e.h(this.f35263j, bArr, i10 + 40);
        xd.e.h(this.f35264k, bArr, i10 + 48);
        xd.e.h(this.f35265l, bArr, i10 + 56);
        q();
        return 64;
    }

    @Override // uc.a
    public String d() {
        return MessageDigestAlgorithms.SHA_512;
    }

    @Override // uc.a
    public int e() {
        return 64;
    }

    @Override // vc.c
    public void q() {
        super.q();
        this.f35258e = 7640891576956012808L;
        this.f35259f = -4942790177534073029L;
        this.f35260g = 4354685564936845355L;
        this.f35261h = -6534734903238641935L;
        this.f35262i = 5840696475078001361L;
        this.f35263j = -7276294671716946913L;
        this.f35264k = 2270897969802886507L;
        this.f35265l = 6620516959819538809L;
    }
}
