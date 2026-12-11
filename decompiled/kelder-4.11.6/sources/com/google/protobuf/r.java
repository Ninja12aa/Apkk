package com.google.protobuf;

import com.google.firebase.perf.util.Constants;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class r extends AbstractC1251s {

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f8391f;

    /* renamed from: g, reason: collision with root package name */
    public final int f8392g;

    /* renamed from: h, reason: collision with root package name */
    public int f8393h;

    /* renamed from: i, reason: collision with root package name */
    public final OutputStream f8394i;

    public r(OutputStream outputStream, int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int max = Math.max(i5, 20);
        this.f8391f = new byte[max];
        this.f8392g = max;
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.f8394i = outputStream;
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void H(byte b2) {
        if (this.f8393h == this.f8392g) {
            g0();
        }
        int i5 = this.f8393h;
        this.f8393h = i5 + 1;
        this.f8391f[i5] = b2;
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void I(int i5, boolean z2) {
        h0(11);
        d0(i5, 0);
        byte b2 = z2 ? (byte) 1 : (byte) 0;
        int i6 = this.f8393h;
        this.f8393h = i6 + 1;
        this.f8391f[i6] = b2;
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void J(byte[] bArr, int i5) {
        Y(i5);
        i0(bArr, 0, i5);
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void K(int i5, AbstractC1236k abstractC1236k) {
        W(i5, 2);
        L(abstractC1236k);
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void L(AbstractC1236k abstractC1236k) {
        Y(abstractC1236k.size());
        abstractC1236k.s(this);
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void M(int i5, int i6) {
        h0(14);
        d0(i5, 5);
        b0(i6);
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void N(int i5) {
        h0(4);
        b0(i5);
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void O(int i5, long j) {
        h0(18);
        d0(i5, 1);
        c0(j);
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void P(long j) {
        h0(8);
        c0(j);
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void Q(int i5, int i6) {
        h0(20);
        d0(i5, 0);
        if (i6 >= 0) {
            e0(i6);
        } else {
            f0(i6);
        }
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void R(int i5) {
        if (i5 >= 0) {
            Y(i5);
        } else {
            a0(i5);
        }
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void S(int i5, InterfaceC1245o0 interfaceC1245o0, A0 a02) {
        W(i5, 2);
        Y(((AbstractC1220c) interfaceC1245o0).getSerializedSize(a02));
        a02.f(interfaceC1245o0, this.f8411c);
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void T(InterfaceC1245o0 interfaceC1245o0) {
        Y(interfaceC1245o0.getSerializedSize());
        interfaceC1245o0.writeTo(this);
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void U(int i5, String str) {
        W(i5, 2);
        V(str);
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void V(String str) {
        try {
            int length = str.length() * 3;
            int E5 = AbstractC1251s.E(length);
            int i5 = E5 + length;
            int i6 = this.f8392g;
            if (i5 > i6) {
                byte[] bArr = new byte[length];
                int q2 = U0.f8299a.q(str, bArr, 0, length);
                Y(q2);
                i0(bArr, 0, q2);
                return;
            }
            if (i5 > i6 - this.f8393h) {
                g0();
            }
            int E6 = AbstractC1251s.E(str.length());
            int i7 = this.f8393h;
            byte[] bArr2 = this.f8391f;
            try {
                try {
                    if (E6 == E5) {
                        int i8 = i7 + E6;
                        this.f8393h = i8;
                        int q6 = U0.f8299a.q(str, bArr2, i8, i6 - i8);
                        this.f8393h = i7;
                        e0((q6 - i7) - E6);
                        this.f8393h = q6;
                    } else {
                        int b2 = U0.b(str);
                        e0(b2);
                        this.f8393h = U0.f8299a.q(str, bArr2, this.f8393h, b2);
                    }
                } catch (T0 e6) {
                    this.f8393h = i7;
                    throw e6;
                }
            } catch (ArrayIndexOutOfBoundsException e7) {
                throw new C1248q(e7);
            }
        } catch (T0 e8) {
            G(str, e8);
        }
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void W(int i5, int i6) {
        Y((i5 << 3) | i6);
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void X(int i5, int i6) {
        h0(20);
        d0(i5, 0);
        e0(i6);
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void Y(int i5) {
        h0(5);
        e0(i5);
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void Z(int i5, long j) {
        h0(20);
        d0(i5, 0);
        f0(j);
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void a0(long j) {
        h0(10);
        f0(j);
    }

    public final void b0(int i5) {
        int i6 = this.f8393h;
        int i7 = i6 + 1;
        this.f8393h = i7;
        byte b2 = (byte) (i5 & Constants.MAX_HOST_LENGTH);
        byte[] bArr = this.f8391f;
        bArr[i6] = b2;
        int i8 = i6 + 2;
        this.f8393h = i8;
        bArr[i7] = (byte) ((i5 >> 8) & Constants.MAX_HOST_LENGTH);
        int i9 = i6 + 3;
        this.f8393h = i9;
        bArr[i8] = (byte) ((i5 >> 16) & Constants.MAX_HOST_LENGTH);
        this.f8393h = i6 + 4;
        bArr[i9] = (byte) ((i5 >> 24) & Constants.MAX_HOST_LENGTH);
    }

    public final void c0(long j) {
        int i5 = this.f8393h;
        int i6 = i5 + 1;
        this.f8393h = i6;
        byte[] bArr = this.f8391f;
        bArr[i5] = (byte) (j & 255);
        int i7 = i5 + 2;
        this.f8393h = i7;
        bArr[i6] = (byte) ((j >> 8) & 255);
        int i8 = i5 + 3;
        this.f8393h = i8;
        bArr[i7] = (byte) ((j >> 16) & 255);
        int i9 = i5 + 4;
        this.f8393h = i9;
        bArr[i8] = (byte) (255 & (j >> 24));
        int i10 = i5 + 5;
        this.f8393h = i10;
        bArr[i9] = (byte) (((int) (j >> 32)) & Constants.MAX_HOST_LENGTH);
        int i11 = i5 + 6;
        this.f8393h = i11;
        bArr[i10] = (byte) (((int) (j >> 40)) & Constants.MAX_HOST_LENGTH);
        int i12 = i5 + 7;
        this.f8393h = i12;
        bArr[i11] = (byte) (((int) (j >> 48)) & Constants.MAX_HOST_LENGTH);
        this.f8393h = i5 + 8;
        bArr[i12] = (byte) (((int) (j >> 56)) & Constants.MAX_HOST_LENGTH);
    }

    public final void d0(int i5, int i6) {
        e0((i5 << 3) | i6);
    }

    public final void e0(int i5) {
        boolean z2 = AbstractC1251s.f8410e;
        byte[] bArr = this.f8391f;
        if (z2) {
            while ((i5 & (-128)) != 0) {
                int i6 = this.f8393h;
                this.f8393h = i6 + 1;
                R0.k(bArr, i6, (byte) ((i5 & 127) | 128));
                i5 >>>= 7;
            }
            int i7 = this.f8393h;
            this.f8393h = i7 + 1;
            R0.k(bArr, i7, (byte) i5);
            return;
        }
        while ((i5 & (-128)) != 0) {
            int i8 = this.f8393h;
            this.f8393h = i8 + 1;
            bArr[i8] = (byte) ((i5 & 127) | 128);
            i5 >>>= 7;
        }
        int i9 = this.f8393h;
        this.f8393h = i9 + 1;
        bArr[i9] = (byte) i5;
    }

    public final void f0(long j) {
        boolean z2 = AbstractC1251s.f8410e;
        byte[] bArr = this.f8391f;
        if (z2) {
            while ((j & (-128)) != 0) {
                int i5 = this.f8393h;
                this.f8393h = i5 + 1;
                R0.k(bArr, i5, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            int i6 = this.f8393h;
            this.f8393h = i6 + 1;
            R0.k(bArr, i6, (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            int i7 = this.f8393h;
            this.f8393h = i7 + 1;
            bArr[i7] = (byte) ((((int) j) & 127) | 128);
            j >>>= 7;
        }
        int i8 = this.f8393h;
        this.f8393h = i8 + 1;
        bArr[i8] = (byte) j;
    }

    public final void g0() {
        this.f8394i.write(this.f8391f, 0, this.f8393h);
        this.f8393h = 0;
    }

    public final void h0(int i5) {
        if (this.f8392g - this.f8393h < i5) {
            g0();
        }
    }

    public final void i0(byte[] bArr, int i5, int i6) {
        int i7 = this.f8393h;
        int i8 = this.f8392g;
        int i9 = i8 - i7;
        byte[] bArr2 = this.f8391f;
        if (i9 >= i6) {
            System.arraycopy(bArr, i5, bArr2, i7, i6);
            this.f8393h += i6;
            return;
        }
        System.arraycopy(bArr, i5, bArr2, i7, i9);
        int i10 = i5 + i9;
        int i11 = i6 - i9;
        this.f8393h = i8;
        g0();
        if (i11 > i8) {
            this.f8394i.write(bArr, i10, i11);
        } else {
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            this.f8393h = i11;
        }
    }

    @Override // com.google.protobuf.F0
    public final void y(byte[] bArr, int i5, int i6) {
        i0(bArr, i5, i6);
    }
}
