package p107gc;

/* JADX INFO: renamed from: gc.l3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2770l3 extends B4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2777m4 f28324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4 f28325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2777m4 f28326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[][] f28327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[][] f28328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f28329f;

    public C2770l3(int i10, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.f28324a = new C2777m4(0L);
        this.f28326c = new C2777m4(i10);
        this.f28327d = C2807s.j(sArr);
        this.f28328e = C2807s.j(sArr2);
        this.f28329f = C2807s.g(sArr3);
    }

    private C2770l3(AbstractC2730f abstractC2730f) {
        if (abstractC2730f.t(0) instanceof C2777m4) {
            this.f28324a = C2777m4.s(abstractC2730f.t(0));
        } else {
            this.f28325b = C4.s(abstractC2730f.t(0));
        }
        this.f28326c = C2777m4.s(abstractC2730f.t(1));
        AbstractC2730f abstractC2730fS = AbstractC2730f.s(abstractC2730f.t(2));
        this.f28327d = new byte[abstractC2730fS.size()][];
        for (int i10 = 0; i10 < abstractC2730fS.size(); i10++) {
            this.f28327d[i10] = P4.s(abstractC2730fS.t(i10)).t();
        }
        AbstractC2730f abstractC2730f2 = (AbstractC2730f) abstractC2730f.t(3);
        this.f28328e = new byte[abstractC2730f2.size()][];
        for (int i11 = 0; i11 < abstractC2730f2.size(); i11++) {
            this.f28328e[i11] = P4.s(abstractC2730f2.t(i11)).t();
        }
        this.f28329f = P4.s(((AbstractC2730f) abstractC2730f.t(4)).t(0)).t();
    }

    public static C2770l3 e(o5 o5Var) {
        if (o5Var != null) {
            return new C2770l3(AbstractC2730f.s(o5Var));
        }
        return null;
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        B3 b10 = new B3();
        InterfaceC2823u3 interfaceC2823u3 = this.f28324a;
        if (interfaceC2823u3 == null) {
            interfaceC2823u3 = this.f28325b;
        }
        b10.b(interfaceC2823u3);
        b10.b(this.f28326c);
        B3 b11 = new B3();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            byte[][] bArr = this.f28327d;
            if (i11 >= bArr.length) {
                break;
            }
            b11.b(new R4(bArr[i11]));
            i11++;
        }
        b10.b(new C2706b(b11));
        B3 b12 = new B3();
        while (true) {
            byte[][] bArr2 = this.f28328e;
            if (i10 >= bArr2.length) {
                b10.b(new C2706b(b12));
                B3 b13 = new B3();
                b13.b(new R4(this.f28329f));
                b10.b(new C2706b(b13));
                return new C2706b(b10);
            }
            b12.b(new R4(bArr2[i10]));
            i10++;
        }
    }
}
