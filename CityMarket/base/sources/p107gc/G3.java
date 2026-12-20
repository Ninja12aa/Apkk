package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public class G3 extends AbstractC2717c4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2713c0 f27728d = new C2713c0();

    @Override // p107gc.AbstractC2717c4
    public final C2819u a(int i10) {
        int i11 = i10 / 8;
        byte[] bArrC = c(i11);
        return new C2819u(new C2801q4(bArrC, 0, 0), bArrC, 0, i11);
    }

    @Override // p107gc.AbstractC2717c4
    public final C2801q4 b() {
        return new C2801q4(c(0), 0, 0);
    }

    public final byte[] c(int i10) {
        C2713c0 c2713c0 = this.f27728d;
        c2713c0.getClass();
        byte[] bArr = new byte[16];
        byte[] bArr2 = new byte[i10];
        int i11 = 0;
        while (true) {
            byte[] bArr3 = this.f28166a;
            c2713c0.b(0, bArr3.length, bArr3);
            byte[] bArr4 = this.f28167b;
            c2713c0.b(0, bArr4.length, bArr4);
            c2713c0.a(0, bArr);
            int i12 = i10 > 16 ? 16 : i10;
            System.arraycopy(bArr, 0, bArr2, i11, i12);
            i11 += i12;
            i10 -= i12;
            if (i10 == 0) {
                return bArr2;
            }
            c2713c0.b();
            c2713c0.b(0, 16, bArr);
        }
    }
}
