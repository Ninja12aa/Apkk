package pb;

/* loaded from: classes3.dex */
final class a extends b {

    /* renamed from: p0, reason: collision with root package name */
    private boolean f32692p0;

    /* renamed from: q0, reason: collision with root package name */
    private int f32693q0;

    /* renamed from: r0, reason: collision with root package name */
    private short[] f32694r0;

    /* renamed from: s0, reason: collision with root package name */
    private int[][] f32695s0;

    /* renamed from: t0, reason: collision with root package name */
    private int[] f32696t0;

    public a(hc.q qVar, i iVar) {
        super(qVar, iVar);
        this.f32693q0 = 0;
        this.f32694r0 = null;
    }

    private int L0(int i10, int i11) {
        if (i10 == i11) {
            return this.f32695s0[this.f32693q0][i10];
        }
        int i12 = (i10 + i11) >>> 1;
        return c(this.f32694r0[this.f32693q0], L0(i10, i12), L0(i12 + 1, i11));
    }

    private void M0(int i10) {
        int[][] iArr = this.f32695s0;
        int i11 = this.f32693q0;
        int[] iArr2 = iArr[i11];
        int[] iArr3 = this.f32696t0;
        int i12 = iArr3[i11];
        iArr3[i11] = i12 + 1;
        if (iArr2 == null) {
            iArr2 = new int[8];
            iArr[i11] = iArr2;
        } else if (i12 == iArr2.length) {
            int[] iArr4 = new int[iArr2.length * 2];
            System.arraycopy(iArr2, 0, iArr4, 0, iArr2.length);
            this.f32695s0[this.f32693q0] = iArr4;
            iArr2 = iArr4;
        }
        iArr2[i12] = i10;
    }

    private void N0() {
        short[] sArr = this.f32694r0;
        if (sArr == null) {
            this.f32694r0 = new short[8];
            this.f32695s0 = new int[8][];
            this.f32696t0 = new int[8];
        } else {
            int i10 = this.f32693q0;
            if (i10 == sArr.length) {
                short[] sArr2 = new short[i10 * 2];
                System.arraycopy(sArr, 0, sArr2, 0, i10);
                this.f32694r0 = sArr2;
                int i11 = this.f32693q0;
                int[][] iArr = new int[i11 * 2][];
                System.arraycopy(this.f32695s0, 0, iArr, 0, i11);
                this.f32695s0 = iArr;
                int i12 = this.f32693q0;
                int[] iArr2 = new int[i12 * 2];
                System.arraycopy(this.f32696t0, 0, iArr2, 0, i12);
                this.f32696t0 = iArr2;
            }
        }
        short[] sArr3 = this.f32694r0;
        int i13 = this.f32693q0;
        sArr3[i13] = -1;
        this.f32696t0[i13] = 0;
    }

    @Override // pb.b, ic.e
    public final void E(short s10, ic.a aVar) {
        if (s10 == 0) {
            this.f32694r0[this.f32693q0] = 4;
        } else if (s10 == 1) {
            this.f32694r0[this.f32693q0] = 5;
        }
    }

    @Override // pb.b, ic.e
    public final void J(String str, ic.a aVar) {
        M0(h(str));
    }

    @Override // pb.b, ic.e
    public final void R(ic.a aVar) {
        this.f32692p0 = true;
    }

    @Override // pb.b, ic.e
    public final void d0(short s10, ic.a aVar) {
        if (this.f32692p0) {
            return;
        }
        int[] iArr = this.f32696t0;
        int i10 = this.f32693q0;
        int i11 = iArr[i10] - 1;
        if (s10 == 2) {
            int[] iArr2 = this.f32695s0[i10];
            iArr2[i11] = c((short) 1, iArr2[i11], -1);
        } else if (s10 == 3) {
            int[] iArr3 = this.f32695s0[i10];
            iArr3[i11] = c((short) 2, iArr3[i11], -1);
        } else if (s10 == 4) {
            int[] iArr4 = this.f32695s0[i10];
            iArr4[i11] = c((short) 3, iArr4[i11], -1);
        }
    }

    @Override // pb.b
    protected final void f(n nVar) {
        H0(this.f32701c, this.f32696t0[0] > 0 ? this.f32695s0[0][0] : -1);
    }

    @Override // pb.b, ic.e
    public final void i(ic.a aVar) {
        this.f32693q0++;
        N0();
        this.f32692p0 = false;
    }

    @Override // pb.b, ic.e
    public final void k(ic.a aVar) {
        int i10 = this.f32696t0[this.f32693q0];
        this.f32693q0--;
        M0(i10 > 0 ? L0(0, i10 - 1) : h(null));
    }

    @Override // pb.b, ic.e
    public final void x(String str, ic.a aVar) {
        this.f32693q0 = 0;
        N0();
        super.x(str, aVar);
    }

    @Override // pb.b, ic.f
    public final void z(ic.a aVar) {
        super.z(aVar);
        this.f32694r0 = null;
        this.f32695s0 = null;
        this.f32696t0 = null;
    }
}
