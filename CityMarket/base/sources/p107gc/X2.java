package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public class X2 extends B4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2777m4 f28083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4 f28084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[][] f28085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f28086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[][] f28087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f28088f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f28089g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C2712c[] f28090h;

    private X2(AbstractC2730f abstractC2730f) {
        int i10 = 0;
        if (abstractC2730f.t(0) instanceof C2777m4) {
            this.f28083a = C2777m4.s(abstractC2730f.t(0));
        } else {
            this.f28084b = C4.s(abstractC2730f.t(0));
        }
        AbstractC2730f abstractC2730f2 = (AbstractC2730f) abstractC2730f.t(1);
        this.f28085c = new byte[abstractC2730f2.size()][];
        for (int i11 = 0; i11 < abstractC2730f2.size(); i11++) {
            this.f28085c[i11] = ((P4) abstractC2730f2.t(i11)).t();
        }
        this.f28086d = ((P4) ((AbstractC2730f) abstractC2730f.t(2)).t(0)).t();
        AbstractC2730f abstractC2730f3 = (AbstractC2730f) abstractC2730f.t(3);
        this.f28087e = new byte[abstractC2730f3.size()][];
        for (int i12 = 0; i12 < abstractC2730f3.size(); i12++) {
            this.f28087e[i12] = ((P4) abstractC2730f3.t(i12)).t();
        }
        this.f28088f = ((P4) ((AbstractC2730f) abstractC2730f.t(4)).t(0)).t();
        this.f28089g = ((P4) ((AbstractC2730f) abstractC2730f.t(5)).t(0)).t();
        AbstractC2730f abstractC2730f4 = (AbstractC2730f) abstractC2730f.t(6);
        byte[][][][] bArr = new byte[abstractC2730f4.size()][][][];
        byte[][][][] bArr2 = new byte[abstractC2730f4.size()][][][];
        byte[][][] bArr3 = new byte[abstractC2730f4.size()][][];
        byte[][] bArr4 = new byte[abstractC2730f4.size()][];
        int i13 = 0;
        while (i13 < abstractC2730f4.size()) {
            AbstractC2730f abstractC2730f5 = (AbstractC2730f) abstractC2730f4.t(i13);
            AbstractC2730f abstractC2730f6 = (AbstractC2730f) abstractC2730f5.t(i10);
            bArr[i13] = new byte[abstractC2730f6.size()][][];
            for (int i14 = i10; i14 < abstractC2730f6.size(); i14++) {
                AbstractC2730f abstractC2730f7 = (AbstractC2730f) abstractC2730f6.t(i14);
                bArr[i13][i14] = new byte[abstractC2730f7.size()][];
                for (int i15 = 0; i15 < abstractC2730f7.size(); i15++) {
                    bArr[i13][i14][i15] = ((P4) abstractC2730f7.t(i15)).t();
                }
            }
            AbstractC2730f abstractC2730f8 = (AbstractC2730f) abstractC2730f5.t(1);
            bArr2[i13] = new byte[abstractC2730f8.size()][][];
            for (int i16 = 0; i16 < abstractC2730f8.size(); i16++) {
                AbstractC2730f abstractC2730f9 = (AbstractC2730f) abstractC2730f8.t(i16);
                bArr2[i13][i16] = new byte[abstractC2730f9.size()][];
                for (int i17 = 0; i17 < abstractC2730f9.size(); i17++) {
                    bArr2[i13][i16][i17] = ((P4) abstractC2730f9.t(i17)).t();
                }
            }
            AbstractC2730f abstractC2730f10 = (AbstractC2730f) abstractC2730f5.t(2);
            bArr3[i13] = new byte[abstractC2730f10.size()][];
            for (int i18 = 0; i18 < abstractC2730f10.size(); i18++) {
                bArr3[i13][i18] = ((P4) abstractC2730f10.t(i18)).t();
            }
            bArr4[i13] = ((P4) abstractC2730f5.t(3)).t();
            i13++;
            i10 = 0;
        }
        int length = this.f28089g.length - 1;
        this.f28090h = new C2712c[length];
        int i19 = 0;
        while (i19 < length) {
            byte[] bArr5 = this.f28089g;
            int i20 = i19 + 1;
            this.f28090h[i19] = new C2712c(bArr5[i19], bArr5[i20], C2807s.m(bArr[i19]), C2807s.m(bArr2[i19]), C2807s.k(bArr3[i19]), C2807s.i(bArr4[i19]));
            i19 = i20;
        }
    }

    public X2(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, C2712c[] c2712cArr) {
        this.f28083a = new C2777m4(1L);
        this.f28085c = C2807s.j(sArr);
        this.f28086d = C2807s.g(sArr2);
        this.f28087e = C2807s.j(sArr3);
        this.f28088f = C2807s.g(sArr4);
        byte[] bArr = new byte[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            bArr[i10] = (byte) iArr[i10];
        }
        this.f28089g = bArr;
        this.f28090h = c2712cArr;
    }

    public static X2 e(o5 o5Var) {
        if (o5Var != null) {
            return new X2(AbstractC2730f.s(o5Var));
        }
        return null;
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        B3 b10 = new B3();
        InterfaceC2823u3 interfaceC2823u3 = this.f28083a;
        if (interfaceC2823u3 == null) {
            interfaceC2823u3 = this.f28084b;
        }
        b10.b(interfaceC2823u3);
        B3 b11 = new B3();
        int i10 = 0;
        while (true) {
            byte[][] bArr = this.f28085c;
            if (i10 >= bArr.length) {
                break;
            }
            b11.b(new R4(bArr[i10]));
            i10++;
        }
        b10.b(new C2706b(b11));
        B3 b12 = new B3();
        b12.b(new R4(this.f28086d));
        b10.b(new C2706b(b12));
        B3 b13 = new B3();
        int i11 = 0;
        while (true) {
            byte[][] bArr2 = this.f28087e;
            if (i11 >= bArr2.length) {
                break;
            }
            b13.b(new R4(bArr2[i11]));
            i11++;
        }
        b10.b(new C2706b(b13));
        B3 b14 = new B3();
        b14.b(new R4(this.f28088f));
        b10.b(new C2706b(b14));
        B3 b15 = new B3();
        b15.b(new R4(this.f28089g));
        b10.b(new C2706b(b15));
        B3 b16 = new B3();
        int i12 = 0;
        while (true) {
            C2712c[] c2712cArr = this.f28090h;
            if (i12 >= c2712cArr.length) {
                b10.b(new C2706b(b16));
                return new C2706b(b10);
            }
            B3 b17 = new B3();
            byte[][][] bArrL = C2807s.l(c2712cArr[i12].f28152d);
            B3 b18 = new B3();
            for (byte[][] bArr3 : bArrL) {
                B3 b19 = new B3();
                int i13 = 0;
                while (true) {
                    if (i13 < bArr3.length) {
                        b19.b(new R4(bArr3[i13]));
                        i13++;
                    }
                }
                b18.b(new C2706b(b19));
            }
            b17.b(new C2706b(b18));
            byte[][][] bArrL2 = C2807s.l(c2712cArr[i12].f28153e);
            B3 b20 = new B3();
            for (byte[][] bArr4 : bArrL2) {
                B3 b21 = new B3();
                int i14 = 0;
                while (true) {
                    if (i14 < bArr4.length) {
                        b21.b(new R4(bArr4[i14]));
                        i14++;
                    }
                }
                b20.b(new C2706b(b21));
            }
            b17.b(new C2706b(b20));
            byte[][] bArrJ = C2807s.j(c2712cArr[i12].f28154f);
            B3 b22 = new B3();
            for (byte[] bArr5 : bArrJ) {
                b22.b(new R4(bArr5));
            }
            b17.b(new C2706b(b22));
            b17.b(new R4(C2807s.g(c2712cArr[i12].f28155g)));
            b16.b(new C2706b(b17));
            i12++;
        }
    }
}
