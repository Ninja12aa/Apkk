package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.nio.charset.Charset;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class S extends T {

    /* renamed from: M, reason: collision with root package name */
    public final byte[] f6766M;

    public S(byte[] bArr) {
        bArr.getClass();
        this.f6766M = bArr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public byte d(int i6) {
        return this.f6766M[i6];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public byte e(int i6) {
        return this.f6766M[i6];
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof T) && g() == ((T) obj).g()) {
                if (g() == 0) {
                    return true;
                }
                if (obj instanceof S) {
                    S s6 = (S) obj;
                    int i6 = this.f6769H;
                    int i7 = s6.f6769H;
                    if (i6 == 0 || i7 == 0 || i6 == i7) {
                        return z(s6, 0, g());
                    }
                } else {
                    return obj.equals(this);
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public int g() {
        return this.f6766M.length;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public void h(int i6, int i7, int i8, byte[] bArr) {
        System.arraycopy(this.f6766M, i6, bArr, i7, i8);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final int i() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final boolean j() {
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final int k(int i6, int i7, int i8) {
        int y2 = y() + i7;
        Charset charset = AbstractC0851o0.f6879a;
        for (int i9 = y2; i9 < y2 + i8; i9++) {
            i6 = (i6 * 31) + this.f6766M[i9];
        }
        return i6;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final int l(int i6, int i7, int i8) {
        int y2 = y() + i7;
        V0.f6783a.getClass();
        return C0826c0.c(i6, y2, i8 + y2, this.f6766M);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final T m(int i6, int i7) {
        int s6 = T.s(i6, i7, g());
        if (s6 == 0) {
            return T.f6768L;
        }
        return new Q(this.f6766M, y() + i6, s6);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final String n(Charset charset) {
        return new String(this.f6766M, y(), g(), charset);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final void p(U u6) {
        u6.u(this.f6766M, y(), g());
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final boolean r() {
        int y2 = y();
        int g6 = g() + y2;
        V0.f6783a.getClass();
        if (C0826c0.c(0, y2, g6, this.f6766M) != 0) {
            return false;
        }
        return true;
    }

    public int y() {
        return 0;
    }

    public final boolean z(S s6, int i6, int i7) {
        if (i7 <= s6.g()) {
            if (i6 + i7 <= s6.g()) {
                byte[] bArr = s6.f6766M;
                int y2 = y() + i7;
                int y6 = y();
                int y7 = s6.y() + i6;
                while (y6 < y2) {
                    if (this.f6766M[y6] != bArr[y7]) {
                        return false;
                    }
                    y6++;
                    y7++;
                }
                return true;
            }
            throw new IllegalArgumentException("Ran off end of other: " + i6 + ", " + i7 + ", " + s6.g());
        }
        throw new IllegalArgumentException("Length too large: " + i7 + g());
    }
}
