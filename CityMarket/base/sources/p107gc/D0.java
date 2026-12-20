package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public class D0 implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f27653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f27654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f27655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f27656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final H f27657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f27658f;

    public D0(H h10) {
        this.f27657e = h10;
        int iC = h10.c();
        this.f27656d = iC;
        this.f27653a = new byte[iC];
        this.f27654b = new byte[iC];
        this.f27655c = new byte[iC];
    }

    @Override // p107gc.H
    public final int a(int i10, int i11, byte[] bArr, byte[] bArr2) {
        boolean z10 = this.f27658f;
        H h10 = this.f27657e;
        int i12 = this.f27656d;
        if (z10) {
            if (i10 + i12 > bArr.length) {
                throw new Q0("input buffer too short");
            }
            for (int i13 = 0; i13 < i12; i13++) {
                byte[] bArr3 = this.f27654b;
                bArr3[i13] = (byte) (bArr3[i13] ^ bArr[i10 + i13]);
            }
            int iA = h10.a(0, i11, this.f27654b, bArr2);
            byte[] bArr4 = this.f27654b;
            System.arraycopy(bArr2, i11, bArr4, 0, bArr4.length);
            return iA;
        }
        if (i10 + i12 > bArr.length) {
            throw new Q0("input buffer too short");
        }
        System.arraycopy(bArr, i10, this.f27655c, 0, i12);
        int iA2 = h10.a(i10, i11, bArr, bArr2);
        for (int i14 = 0; i14 < i12; i14++) {
            int i15 = i11 + i14;
            bArr2[i15] = (byte) (bArr2[i15] ^ this.f27654b[i14]);
        }
        byte[] bArr5 = this.f27654b;
        this.f27654b = this.f27655c;
        this.f27655c = bArr5;
        return iA2;
    }

    @Override // p107gc.H
    public final String a() {
        return this.f27657e.a() + "/CBC";
    }

    @Override // p107gc.H
    public final void b() {
        byte[] bArr = this.f27654b;
        byte[] bArr2 = this.f27653a;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        C2761k0.b(this.f27655c);
        this.f27657e.b();
    }

    @Override // p107gc.H
    public final int c() {
        return this.f27657e.c();
    }

    @Override // p107gc.H
    public final void c(boolean z10, InterfaceC2815t1 interfaceC2815t1) {
        boolean z11 = this.f27658f;
        this.f27658f = z10;
        boolean z12 = interfaceC2815t1 instanceof C2819u;
        H h10 = this.f27657e;
        if (z12) {
            C2819u c2819u = (C2819u) interfaceC2815t1;
            byte[] bArr = c2819u.f28430a;
            if (bArr.length != this.f27656d) {
                throw new IllegalArgumentException("initialisation vector must be the same length as block size");
            }
            System.arraycopy(bArr, 0, this.f27653a, 0, bArr.length);
            b();
            interfaceC2815t1 = c2819u.f28431b;
            if (interfaceC2815t1 == null) {
                if (z11 != z10) {
                    throw new IllegalArgumentException("cannot change encrypting state without providing key.");
                }
                return;
            }
        } else {
            b();
            if (interfaceC2815t1 == null) {
                if (z11 != z10) {
                    throw new IllegalArgumentException("cannot change encrypting state without providing key.");
                }
                return;
            }
        }
        h10.c(z10, interfaceC2815t1);
    }
}
