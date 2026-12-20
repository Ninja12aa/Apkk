package vc;

import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes3.dex */
public class g extends c {
    @Override // uc.a
    public int a(byte[] bArr, int i10) {
        m();
        xd.e.h(this.f35258e, bArr, i10);
        xd.e.h(this.f35259f, bArr, i10 + 8);
        xd.e.h(this.f35260g, bArr, i10 + 16);
        xd.e.h(this.f35261h, bArr, i10 + 24);
        xd.e.h(this.f35262i, bArr, i10 + 32);
        xd.e.h(this.f35263j, bArr, i10 + 40);
        q();
        return 48;
    }

    @Override // uc.a
    public String d() {
        return MessageDigestAlgorithms.SHA_384;
    }

    @Override // uc.a
    public int e() {
        return 48;
    }

    @Override // vc.c
    public void q() {
        super.q();
        this.f35258e = -3766243637369397544L;
        this.f35259f = 7105036623409894663L;
        this.f35260g = -7973340178411365097L;
        this.f35261h = 1526699215303891257L;
        this.f35262i = 7436329637833083697L;
        this.f35263j = -8163818279084223215L;
        this.f35264k = -2662702644619276377L;
        this.f35265l = 5167115440072839076L;
    }
}
