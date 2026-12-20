package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public class H4 extends AbstractC2717c4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC2821u1 f27734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f27735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f27736f;

    public H4(InterfaceC2821u1 interfaceC2821u1) {
        this.f27734d = interfaceC2821u1;
        if (interfaceC2821u1 instanceof E3) {
            this.f27735e = interfaceC2821u1.d();
            this.f27736f = ((E3) interfaceC2821u1).e();
        } else {
            throw new IllegalArgumentException("Digest " + interfaceC2821u1.a() + " unsupported");
        }
    }

    @Override // p107gc.AbstractC2717c4
    public final C2819u a(int i10) {
        int i11 = i10 / 8;
        byte[] bArrC = c(1, 0);
        return new C2819u(new C2801q4(bArrC, 0, 0), c(2, i11), 0, i11);
    }

    @Override // p107gc.AbstractC2717c4
    public final C2801q4 b() {
        return new C2801q4(c(1, 0), 0, 0);
    }

    public final byte[] c(int i10, int i11) {
        byte[] bArr;
        byte[] bArr2;
        H4 h10 = this;
        int i12 = h10.f27736f;
        byte[] bArr3 = new byte[i12];
        byte[] bArr4 = new byte[i11];
        int i13 = 0;
        for (int i14 = 0; i14 != i12; i14++) {
            bArr3[i14] = (byte) i10;
        }
        byte[] bArr5 = h10.f28167b;
        int i15 = 1;
        if (bArr5 == null || bArr5.length == 0) {
            bArr = new byte[0];
        } else {
            int length = (((bArr5.length + i12) - 1) / i12) * i12;
            bArr = new byte[length];
            for (int i16 = 0; i16 != length; i16++) {
                byte[] bArr6 = h10.f28167b;
                bArr[i16] = bArr6[i16 % bArr6.length];
            }
        }
        byte[] bArr7 = h10.f28166a;
        if (bArr7 == null || bArr7.length == 0) {
            bArr2 = new byte[0];
        } else {
            int length2 = (((bArr7.length + i12) - 1) / i12) * i12;
            bArr2 = new byte[length2];
            for (int i17 = 0; i17 != length2; i17++) {
                byte[] bArr8 = h10.f28166a;
                bArr2[i17] = bArr8[i17 % bArr8.length];
            }
        }
        int length3 = bArr.length + bArr2.length;
        byte[] bArr9 = new byte[length3];
        System.arraycopy(bArr, 0, bArr9, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr9, bArr.length, bArr2.length);
        byte[] bArr10 = new byte[i12];
        int i18 = h10.f27735e;
        int i19 = ((i11 + i18) - 1) / i18;
        byte[] bArr11 = new byte[i18];
        int i20 = 1;
        while (i20 <= i19) {
            InterfaceC2821u1 interfaceC2821u1 = h10.f27734d;
            interfaceC2821u1.b(i13, i12, bArr3);
            interfaceC2821u1.b(i13, length3, bArr9);
            interfaceC2821u1.a(i13, bArr11);
            for (int i21 = i15; i21 < h10.f28168c; i21++) {
                interfaceC2821u1.b(i13, i18, bArr11);
                interfaceC2821u1.a(i13, bArr11);
            }
            for (int i22 = i13; i22 != i12; i22++) {
                bArr10[i22] = bArr11[i22 % i18];
            }
            for (int i23 = i13; i23 != length3 / i12; i23++) {
                int i24 = i23 * i12;
                int i25 = (i24 + i12) - 1;
                int i26 = (bArr10[i12 - 1] & 255) + (bArr9[i25] & 255) + 1;
                bArr9[i25] = (byte) i26;
                int i27 = i26 >>> 8;
                int i28 = i12 - 2;
                while (i28 >= 0) {
                    int i29 = i24 + i28;
                    int i30 = (bArr10[i28] & 255) + (bArr9[i29] & 255) + i27;
                    bArr9[i29] = (byte) i30;
                    i27 = i30 >>> 8;
                    i28--;
                    i12 = i12;
                }
            }
            int i31 = i12;
            if (i20 == i19) {
                int i32 = (i20 - 1) * i18;
                i13 = 0;
                System.arraycopy(bArr11, 0, bArr4, i32, i11 - i32);
            } else {
                i13 = 0;
                System.arraycopy(bArr11, 0, bArr4, (i20 - 1) * i18, i18);
            }
            i20++;
            h10 = this;
            i15 = 1;
            i12 = i31;
        }
        return bArr4;
    }
}
