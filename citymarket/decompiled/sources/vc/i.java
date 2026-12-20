package vc;

/* loaded from: classes3.dex */
public class i extends b implements uc.b {
    public i(int i10) {
        super(p(i10));
    }

    private static int p(int i10) {
        if (i10 == 128 || i10 == 256) {
            return i10;
        }
        throw new IllegalArgumentException("'bitLength' " + i10 + " not supported for SHAKE");
    }

    @Override // uc.a
    public int a(byte[] bArr, int i10) {
        return c(bArr, i10, e());
    }

    @Override // uc.b
    public int c(byte[] bArr, int i10, int i11) {
        int q10 = q(bArr, i10, i11);
        n();
        return q10;
    }

    @Override // uc.a
    public String d() {
        return "SHAKE" + this.f35251e;
    }

    public int q(byte[] bArr, int i10, int i11) {
        if (!this.f35252f) {
            j(15, 4);
        }
        o(bArr, i10, i11 * 8);
        return i11;
    }
}
