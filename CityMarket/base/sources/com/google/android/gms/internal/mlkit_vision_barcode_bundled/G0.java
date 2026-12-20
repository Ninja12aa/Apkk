package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public class G0 extends F0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f19145c;

    public G0(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.f19145c = bArr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.F0
    public final boolean B(F0 f10, int i10, int i11) {
        if (i11 > f10.e()) {
            throw new IllegalArgumentException("Length too large: " + i11 + e());
        }
        int i12 = i10 + i11;
        if (i12 > f10.e()) {
            int iE = f10.e();
            StringBuilder sbL = E.z.l("Ran off end of other: ", i10, ", ", ", ", i11);
            sbL.append(iE);
            throw new IllegalArgumentException(sbL.toString());
        }
        if (!(f10 instanceof G0)) {
            return f10.q(i10, i12).equals(q(0, i11));
        }
        G0 g10 = (G0) f10;
        int iC = C() + i11;
        int iC2 = C();
        int iC3 = g10.C() + i10;
        while (iC2 < iC) {
            if (this.f19145c[iC2] != g10.f19145c[iC3]) {
                return false;
            }
            iC2++;
            iC3++;
        }
        return true;
    }

    public int C() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public byte b(int i10) {
        return this.f19145c[i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public byte c(int i10) {
        return this.f19145c[i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public int e() {
        return this.f19145c.length;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof H0) || e() != ((H0) obj).e()) {
            return false;
        }
        if (e() == 0) {
            return true;
        }
        if (!(obj instanceof G0)) {
            return obj.equals(this);
        }
        G0 g10 = (G0) obj;
        int i10 = this.f19147a;
        int i11 = g10.f19147a;
        if (i10 == 0 || i11 == 0 || i10 == i11) {
            return B(g10, 0, e());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public void f(int i10, byte[] bArr, int i11, int i12) {
        System.arraycopy(this.f19145c, i10, bArr, i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final int i(int i10, int i11, int i12) {
        int iC = C() + i11;
        Charset charset = C2312q1.f19299a;
        for (int i13 = iC; i13 < iC + i12; i13++) {
            i10 = (i10 * 31) + this.f19145c[i13];
        }
        return i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final int p(int i10, int i11, int i12) {
        int iC = C() + i11;
        return E2.f19141a.a(i10, this.f19145c, iC, i12 + iC);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final H0 q(int i10, int i11) {
        int iW = H0.w(i10, i11, e());
        if (iW == 0) {
            return H0.f19146b;
        }
        return new D0(this.f19145c, C() + i10, iW);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final String s(Charset charset) {
        return new String(this.f19145c, C(), e(), charset);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final void t(M0 m1) {
        m1.x(C(), e(), this.f19145c);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final boolean v() {
        int iC = C();
        return E2.d(iC, e() + iC, this.f19145c);
    }
}
