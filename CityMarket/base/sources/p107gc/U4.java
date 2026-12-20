package p107gc;

import p183l7.i;

/* JADX INFO: loaded from: classes3.dex */
public class U4 extends AbstractC2790p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f28026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f28028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f28029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f28030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f28031g;

    public U4(H h10) {
        super(h10);
        this.f28026b = h10;
        int iC = h10.c();
        this.f28027c = iC;
        this.f28028d = new byte[iC];
        this.f28029e = new byte[iC];
        this.f28030f = new byte[iC];
        this.f28031g = 0;
    }

    @Override // p107gc.H
    public final int a(int i10, int i11, byte[] bArr, byte[] bArr2) {
        d(bArr, i10, this.f28027c, bArr2, i11);
        return this.f28027c;
    }

    @Override // p107gc.H
    public final String a() {
        return this.f28026b.a() + "/SIC";
    }

    @Override // p107gc.AbstractC2790p
    public final byte b(byte b10) {
        byte b11;
        int i10 = this.f28031g;
        byte[] bArr = this.f28030f;
        byte[] bArr2 = this.f28029e;
        int i11 = 0;
        if (i10 == 0) {
            this.f28026b.a(0, 0, bArr2, bArr);
            int i12 = this.f28031g;
            this.f28031g = i12 + 1;
            return (byte) (b10 ^ bArr[i12]);
        }
        int i13 = i10 + 1;
        this.f28031g = i13;
        byte b12 = (byte) (b10 ^ bArr[i10]);
        if (i13 == bArr2.length) {
            this.f28031g = 0;
            int length = bArr2.length;
            do {
                length--;
                if (length < 0) {
                    break;
                }
                b11 = (byte) (bArr2[length] + 1);
                bArr2[length] = b11;
            } while (b11 == 0);
            if (this.f28028d.length < this.f28027c) {
                while (true) {
                    byte[] bArr3 = this.f28028d;
                    if (i11 == bArr3.length) {
                        break;
                    }
                    if (bArr2[i11] != bArr3[i11]) {
                        throw new IllegalStateException("Counter in CTR/SIC mode out of range.");
                    }
                    i11++;
                }
            }
        }
        return b12;
    }

    @Override // p107gc.H
    public final void b() {
        byte[] bArr = this.f28029e;
        C2761k0.b(bArr);
        byte[] bArr2 = this.f28028d;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        this.f28026b.b();
        this.f28031g = 0;
    }

    @Override // p107gc.H
    public final int c() {
        return this.f28026b.c();
    }

    @Override // p107gc.H
    public final void c(boolean z10, InterfaceC2815t1 interfaceC2815t1) {
        if (!(interfaceC2815t1 instanceof C2819u)) {
            throw new IllegalArgumentException("CTR/SIC mode requires ParametersWithIV");
        }
        C2819u c2819u = (C2819u) interfaceC2815t1;
        byte[] bArrD = C2761k0.d(c2819u.f28430a);
        this.f28028d = bArrD;
        int length = bArrD.length;
        int i10 = this.f28027c;
        if (i10 < length) {
            throw new IllegalArgumentException(i.h("CTR/SIC mode requires IV no greater than: ", i10, " bytes."));
        }
        int i11 = i10 / 2;
        if (8 <= i11) {
            i11 = 8;
        }
        if (i10 - bArrD.length > i11) {
            throw new IllegalArgumentException("CTR/SIC mode requires IV of at least: " + (i10 - i11) + " bytes.");
        }
        InterfaceC2815t1 interfaceC2815t2 = c2819u.f28431b;
        if (interfaceC2815t2 != null) {
            this.f28026b.c(true, interfaceC2815t2);
        }
        b();
    }
}
