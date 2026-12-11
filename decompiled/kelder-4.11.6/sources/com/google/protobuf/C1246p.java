package com.google.protobuf;

import com.google.firebase.perf.util.Constants;

/* renamed from: com.google.protobuf.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1246p extends AbstractC1251s {

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f8387f;

    /* renamed from: g, reason: collision with root package name */
    public final int f8388g;

    /* renamed from: h, reason: collision with root package name */
    public int f8389h;

    public C1246p(byte[] bArr, int i5) {
        if (((bArr.length - i5) | i5) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i5)));
        }
        this.f8387f = bArr;
        this.f8389h = 0;
        this.f8388g = i5;
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void H(byte b2) {
        try {
            byte[] bArr = this.f8387f;
            int i5 = this.f8389h;
            this.f8389h = i5 + 1;
            bArr[i5] = b2;
        } catch (IndexOutOfBoundsException e6) {
            throw new C1248q(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8389h), Integer.valueOf(this.f8388g), 1), e6);
        }
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void I(int i5, boolean z2) {
        W(i5, 0);
        H(z2 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void J(byte[] bArr, int i5) {
        Y(i5);
        c0(bArr, 0, i5);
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
        W(i5, 5);
        N(i6);
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void N(int i5) {
        try {
            byte[] bArr = this.f8387f;
            int i6 = this.f8389h;
            int i7 = i6 + 1;
            this.f8389h = i7;
            bArr[i6] = (byte) (i5 & Constants.MAX_HOST_LENGTH);
            int i8 = i6 + 2;
            this.f8389h = i8;
            bArr[i7] = (byte) ((i5 >> 8) & Constants.MAX_HOST_LENGTH);
            int i9 = i6 + 3;
            this.f8389h = i9;
            bArr[i8] = (byte) ((i5 >> 16) & Constants.MAX_HOST_LENGTH);
            this.f8389h = i6 + 4;
            bArr[i9] = (byte) ((i5 >> 24) & Constants.MAX_HOST_LENGTH);
        } catch (IndexOutOfBoundsException e6) {
            throw new C1248q(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8389h), Integer.valueOf(this.f8388g), 1), e6);
        }
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void O(int i5, long j) {
        W(i5, 1);
        P(j);
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void P(long j) {
        try {
            byte[] bArr = this.f8387f;
            int i5 = this.f8389h;
            int i6 = i5 + 1;
            this.f8389h = i6;
            bArr[i5] = (byte) (((int) j) & Constants.MAX_HOST_LENGTH);
            int i7 = i5 + 2;
            this.f8389h = i7;
            bArr[i6] = (byte) (((int) (j >> 8)) & Constants.MAX_HOST_LENGTH);
            int i8 = i5 + 3;
            this.f8389h = i8;
            bArr[i7] = (byte) (((int) (j >> 16)) & Constants.MAX_HOST_LENGTH);
            int i9 = i5 + 4;
            this.f8389h = i9;
            bArr[i8] = (byte) (((int) (j >> 24)) & Constants.MAX_HOST_LENGTH);
            int i10 = i5 + 5;
            this.f8389h = i10;
            bArr[i9] = (byte) (((int) (j >> 32)) & Constants.MAX_HOST_LENGTH);
            int i11 = i5 + 6;
            this.f8389h = i11;
            bArr[i10] = (byte) (((int) (j >> 40)) & Constants.MAX_HOST_LENGTH);
            int i12 = i5 + 7;
            this.f8389h = i12;
            bArr[i11] = (byte) (((int) (j >> 48)) & Constants.MAX_HOST_LENGTH);
            this.f8389h = i5 + 8;
            bArr[i12] = (byte) (((int) (j >> 56)) & Constants.MAX_HOST_LENGTH);
        } catch (IndexOutOfBoundsException e6) {
            throw new C1248q(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8389h), Integer.valueOf(this.f8388g), 1), e6);
        }
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void Q(int i5, int i6) {
        W(i5, 0);
        R(i6);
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
        int i5 = this.f8389h;
        try {
            int E5 = AbstractC1251s.E(str.length() * 3);
            int E6 = AbstractC1251s.E(str.length());
            byte[] bArr = this.f8387f;
            if (E6 != E5) {
                Y(U0.b(str));
                this.f8389h = U0.f8299a.q(str, bArr, this.f8389h, b0());
                return;
            }
            int i6 = i5 + E6;
            this.f8389h = i6;
            int q2 = U0.f8299a.q(str, bArr, i6, b0());
            this.f8389h = i5;
            Y((q2 - i5) - E6);
            this.f8389h = q2;
        } catch (T0 e6) {
            this.f8389h = i5;
            G(str, e6);
        } catch (IndexOutOfBoundsException e7) {
            throw new C1248q(e7);
        }
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void W(int i5, int i6) {
        Y((i5 << 3) | i6);
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void X(int i5, int i6) {
        W(i5, 0);
        Y(i6);
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void Y(int i5) {
        while (true) {
            int i6 = i5 & (-128);
            byte[] bArr = this.f8387f;
            if (i6 == 0) {
                int i7 = this.f8389h;
                this.f8389h = i7 + 1;
                bArr[i7] = (byte) i5;
                return;
            } else {
                try {
                    int i8 = this.f8389h;
                    this.f8389h = i8 + 1;
                    bArr[i8] = (byte) ((i5 & 127) | 128);
                    i5 >>>= 7;
                } catch (IndexOutOfBoundsException e6) {
                    throw new C1248q(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8389h), Integer.valueOf(this.f8388g), 1), e6);
                }
            }
            throw new C1248q(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8389h), Integer.valueOf(this.f8388g), 1), e6);
        }
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void Z(int i5, long j) {
        W(i5, 0);
        a0(j);
    }

    @Override // com.google.protobuf.AbstractC1251s
    public final void a0(long j) {
        byte[] bArr = this.f8387f;
        if (AbstractC1251s.f8410e && b0() >= 10) {
            while ((j & (-128)) != 0) {
                int i5 = this.f8389h;
                this.f8389h = i5 + 1;
                R0.k(bArr, i5, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            int i6 = this.f8389h;
            this.f8389h = i6 + 1;
            R0.k(bArr, i6, (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            try {
                int i7 = this.f8389h;
                this.f8389h = i7 + 1;
                bArr[i7] = (byte) ((((int) j) & 127) | 128);
                j >>>= 7;
            } catch (IndexOutOfBoundsException e6) {
                throw new C1248q(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8389h), Integer.valueOf(this.f8388g), 1), e6);
            }
        }
        int i8 = this.f8389h;
        this.f8389h = i8 + 1;
        bArr[i8] = (byte) j;
    }

    public final int b0() {
        return this.f8388g - this.f8389h;
    }

    public final void c0(byte[] bArr, int i5, int i6) {
        try {
            System.arraycopy(bArr, i5, this.f8387f, this.f8389h, i6);
            this.f8389h += i6;
        } catch (IndexOutOfBoundsException e6) {
            throw new C1248q(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8389h), Integer.valueOf(this.f8388g), Integer.valueOf(i6)), e6);
        }
    }

    @Override // com.google.protobuf.F0
    public final void y(byte[] bArr, int i5, int i6) {
        c0(bArr, i5, i6);
    }
}
