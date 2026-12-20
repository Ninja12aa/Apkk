package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public class T4 extends AbstractC2717c4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2837x f27995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f27996e;

    public T4(InterfaceC2821u1 interfaceC2821u1) {
        C2837x c2837x = new C2837x(interfaceC2821u1);
        this.f27995d = c2837x;
        this.f27996e = new byte[c2837x.f28492b];
    }

    @Override // p107gc.AbstractC2717c4
    public final C2819u a(int i10) {
        int i11 = i10 / 8;
        byte[] bArrC = c(i11);
        return new C2819u(new C2801q4(bArrC, 0, 0), bArrC, 0, i11);
    }

    @Override // p107gc.AbstractC2717c4
    public final C2801q4 b() {
        byte[] bArrC = c(0);
        byte[] bArr = new byte[0];
        if (bArrC.length < 0) {
            System.arraycopy(bArrC, 0, bArr, 0, bArrC.length);
        } else {
            System.arraycopy(bArrC, 0, bArr, 0, 0);
        }
        return new C2801q4(bArr, 0, 0);
    }

    public final byte[] c(int i10) {
        C2837x c2837x = this.f27995d;
        int i11 = c2837x.f28492b;
        byte b10 = 1;
        int i12 = ((i10 + i11) - 1) / i11;
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[i12 * i11];
        C2801q4 c2801q4 = new C2801q4(this.f28166a);
        InterfaceC2821u1 interfaceC2821u1 = c2837x.f28491a;
        interfaceC2821u1.b();
        byte[] bArr3 = c2801q4.f28402a;
        int length = bArr3.length;
        byte[] bArr4 = c2837x.f28496f;
        int i13 = c2837x.f28493c;
        if (length > i13) {
            interfaceC2821u1.b(0, length, bArr3);
            interfaceC2821u1.a(0, bArr4);
            length = c2837x.f28492b;
        } else {
            System.arraycopy(bArr3, 0, bArr4, 0, length);
        }
        while (length < bArr4.length) {
            bArr4[length] = 0;
            length++;
        }
        byte[] bArr5 = c2837x.f28497g;
        System.arraycopy(bArr4, 0, bArr5, 0, i13);
        for (int i14 = 0; i14 < i13; i14++) {
            bArr4[i14] = (byte) (bArr4[i14] ^ 54);
        }
        for (int i15 = 0; i15 < i13; i15++) {
            bArr5[i15] = (byte) (bArr5[i15] ^ 92);
        }
        boolean z10 = interfaceC2821u1 instanceof O1;
        if (z10) {
            O1 o1C = ((O1) interfaceC2821u1).c();
            c2837x.f28495e = o1C;
            ((InterfaceC2821u1) o1C).b(0, i13, bArr5);
        }
        interfaceC2821u1.b(0, bArr4.length, bArr4);
        if (z10) {
            c2837x.f28494d = ((O1) interfaceC2821u1).c();
        }
        int i16 = 1;
        int i17 = 0;
        while (i16 <= i12) {
            int i18 = 3;
            while (true) {
                byte b11 = (byte) (bArr[i18] + b10);
                bArr[i18] = b11;
                if (b11 != 0) {
                    break;
                }
                i18--;
            }
            byte[] bArr6 = this.f28167b;
            int i19 = this.f28168c;
            if (i19 == 0) {
                throw new IllegalArgumentException("iteration count must be at least 1.");
            }
            if (bArr6 != null) {
                c2837x.f28491a.b(0, bArr6.length, bArr6);
            }
            c2837x.f28491a.b(0, 4, bArr);
            byte[] bArr7 = this.f27996e;
            c2837x.a(bArr7);
            System.arraycopy(bArr7, 0, bArr2, i17, bArr7.length);
            for (int i20 = b10; i20 < i19; i20++) {
                c2837x.f28491a.b(0, bArr7.length, bArr7);
                c2837x.a(bArr7);
                for (int i21 = 0; i21 != bArr7.length; i21++) {
                    int i22 = i17 + i21;
                    bArr2[i22] = (byte) (bArr2[i22] ^ bArr7[i21]);
                }
            }
            i17 += i11;
            i16++;
            b10 = 1;
        }
        return bArr2;
    }
}
