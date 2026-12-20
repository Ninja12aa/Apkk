package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.medallia.digital.mobilesdk.C2606t1;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class M0 extends P0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f19155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19157f;

    public M0(byte[] bArr, int i10, int i11) {
        super(null);
        int length = bArr.length;
        if (((length - i11) | i11) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i11)));
        }
        this.f19155d = bArr;
        this.f19157f = 0;
        this.f19156e = i11;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P0
    public final void c(byte b10) throws N0 {
        try {
            byte[] bArr = this.f19155d;
            int i10 = this.f19157f;
            this.f19157f = i10 + 1;
            bArr[i10] = b10;
        } catch (IndexOutOfBoundsException e10) {
            throw new N0(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f19157f), Integer.valueOf(this.f19156e), 1), e10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P0
    public final void d(int i10, boolean z10) throws N0 {
        r(i10 << 3);
        c(z10 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P0
    public final void e(int i10, H0 h10) throws N0 {
        r((i10 << 3) | 2);
        r(h10.e());
        h10.t(this);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P0
    public final void f(int i10, int i11) throws N0 {
        r((i10 << 3) | 5);
        g(i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P0
    public final void g(int i10) throws N0 {
        try {
            byte[] bArr = this.f19155d;
            int i11 = this.f19157f;
            int i12 = i11 + 1;
            this.f19157f = i12;
            bArr[i11] = (byte) (i10 & C2606t1.f25309c);
            int i13 = i11 + 2;
            this.f19157f = i13;
            bArr[i12] = (byte) ((i10 >> 8) & C2606t1.f25309c);
            int i14 = i11 + 3;
            this.f19157f = i14;
            bArr[i13] = (byte) ((i10 >> 16) & C2606t1.f25309c);
            this.f19157f = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & C2606t1.f25309c);
        } catch (IndexOutOfBoundsException e10) {
            throw new N0(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f19157f), Integer.valueOf(this.f19156e), 1), e10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P0
    public final void h(int i10, long j10) throws N0 {
        r((i10 << 3) | 1);
        i(j10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P0
    public final void i(long j10) throws N0 {
        try {
            byte[] bArr = this.f19155d;
            int i10 = this.f19157f;
            int i11 = i10 + 1;
            this.f19157f = i11;
            bArr[i10] = (byte) (((int) j10) & C2606t1.f25309c);
            int i12 = i10 + 2;
            this.f19157f = i12;
            bArr[i11] = (byte) (((int) (j10 >> 8)) & C2606t1.f25309c);
            int i13 = i10 + 3;
            this.f19157f = i13;
            bArr[i12] = (byte) (((int) (j10 >> 16)) & C2606t1.f25309c);
            int i14 = i10 + 4;
            this.f19157f = i14;
            bArr[i13] = (byte) (((int) (j10 >> 24)) & C2606t1.f25309c);
            int i15 = i10 + 5;
            this.f19157f = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & C2606t1.f25309c);
            int i16 = i10 + 6;
            this.f19157f = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & C2606t1.f25309c);
            int i17 = i10 + 7;
            this.f19157f = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & C2606t1.f25309c);
            this.f19157f = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & C2606t1.f25309c);
        } catch (IndexOutOfBoundsException e10) {
            throw new N0(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f19157f), Integer.valueOf(this.f19156e), 1), e10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P0
    public final void j(int i10, int i11) throws N0 {
        r(i10 << 3);
        k(i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P0
    public final void k(int i10) throws N0 {
        if (i10 >= 0) {
            r(i10);
        } else {
            t(i10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P0
    public final void l(int i10, N1 n10, InterfaceC2263g2 interfaceC2263g2) throws N0 {
        r((i10 << 3) | 2);
        r(((AbstractC2320s0) n10).b(interfaceC2263g2));
        interfaceC2263g2.d(n10, this.f19160a);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P0
    public final void m(int i10, N1 n10) throws N0 {
        r(11);
        q(2, i10);
        r(26);
        r(n10.c());
        n10.a(this);
        r(12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P0
    public final void n(int i10, H0 h10) throws N0 {
        r(11);
        q(2, i10);
        e(3, h10);
        r(12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P0
    public final void o(int i10, String str) throws N0 {
        r((i10 << 3) | 2);
        int i11 = this.f19157f;
        try {
            int iA = P0.a(str.length() * 3);
            int iA2 = P0.a(str.length());
            int i12 = this.f19156e;
            byte[] bArr = this.f19155d;
            if (iA2 == iA) {
                int i13 = i11 + iA2;
                this.f19157f = i13;
                int iB = E2.b(str, bArr, i13, i12 - i13);
                this.f19157f = i11;
                r((iB - i11) - iA2);
                this.f19157f = iB;
            } else {
                r(E2.c(str));
                int i14 = this.f19157f;
                this.f19157f = E2.b(str, bArr, i14, i12 - i14);
            }
        } catch (D2 e10) {
            this.f19157f = i11;
            P0.f19158b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e10);
            byte[] bytes = str.getBytes(C2312q1.f19299a);
            try {
                int length = bytes.length;
                r(length);
                x(0, length, bytes);
            } catch (IndexOutOfBoundsException e11) {
                throw new N0(e11);
            }
        } catch (IndexOutOfBoundsException e12) {
            throw new N0(e12);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P0
    public final void p(int i10, int i11) throws N0 {
        r((i10 << 3) | i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P0
    public final void q(int i10, int i11) throws N0 {
        r(i10 << 3);
        r(i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P0
    public final void r(int i10) throws N0 {
        while (true) {
            int i11 = i10 & (-128);
            byte[] bArr = this.f19155d;
            if (i11 == 0) {
                int i12 = this.f19157f;
                this.f19157f = i12 + 1;
                bArr[i12] = (byte) i10;
                return;
            } else {
                try {
                    int i13 = this.f19157f;
                    this.f19157f = i13 + 1;
                    bArr[i13] = (byte) ((i10 | 128) & C2606t1.f25309c);
                    i10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new N0(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f19157f), Integer.valueOf(this.f19156e), 1), e10);
                }
            }
            throw new N0(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f19157f), Integer.valueOf(this.f19156e), 1), e10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P0
    public final void s(int i10, long j10) throws N0 {
        r(i10 << 3);
        t(j10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P0
    public final void t(long j10) throws N0 {
        boolean z10 = P0.f19159c;
        int i10 = this.f19156e;
        byte[] bArr = this.f19155d;
        if (!z10 || i10 - this.f19157f < 10) {
            while ((j10 & (-128)) != 0) {
                try {
                    int i11 = this.f19157f;
                    this.f19157f = i11 + 1;
                    bArr[i11] = (byte) ((((int) j10) | 128) & C2606t1.f25309c);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new N0(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f19157f), Integer.valueOf(i10), 1), e10);
                }
            }
            int i12 = this.f19157f;
            this.f19157f = i12 + 1;
            bArr[i12] = (byte) j10;
            return;
        }
        while (true) {
            int i13 = (int) j10;
            if ((j10 & (-128)) == 0) {
                int i14 = this.f19157f;
                this.f19157f = i14 + 1;
                C2357z2.f19377c.d(bArr, C2357z2.f19380f + ((long) i14), (byte) i13);
                return;
            }
            int i15 = this.f19157f;
            this.f19157f = i15 + 1;
            long j11 = i15;
            C2357z2.f19377c.d(bArr, C2357z2.f19380f + j11, (byte) ((i13 | 128) & C2606t1.f25309c));
            j10 >>>= 7;
        }
    }

    public final void x(int i10, int i11, byte[] bArr) {
        try {
            System.arraycopy(bArr, i10, this.f19155d, this.f19157f, i11);
            this.f19157f += i11;
        } catch (IndexOutOfBoundsException e10) {
            throw new N0(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f19157f), Integer.valueOf(this.f19156e), Integer.valueOf(i11)), e10);
        }
    }
}
