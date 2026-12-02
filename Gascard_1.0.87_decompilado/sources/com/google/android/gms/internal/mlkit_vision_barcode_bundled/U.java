package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class U extends N {

    /* renamed from: e, reason: collision with root package name */
    public static final Logger f6777e = Logger.getLogger(U.class.getName());

    /* renamed from: f, reason: collision with root package name */
    public static final boolean f6778f = T0.f6774e;

    /* renamed from: a, reason: collision with root package name */
    public C0862u0 f6779a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f6780b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6781c;

    /* renamed from: d, reason: collision with root package name */
    public int f6782d;

    public U(byte[] bArr, int i6) {
        int length = bArr.length;
        if (((length - i6) | i6) >= 0) {
            this.f6780b = bArr;
            this.f6782d = 0;
            this.f6781c = i6;
            return;
        }
        throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i6)));
    }

    public static int I(String str) {
        int length;
        try {
            length = V0.c(str);
        } catch (U0 unused) {
            length = str.getBytes(AbstractC0851o0.f6879a).length;
        }
        return r(length) + length;
    }

    public static int r(int i6) {
        return (352 - (Integer.numberOfLeadingZeros(i6) * 9)) >>> 6;
    }

    public static int s(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public final void A(int i6, int i7) {
        F(i6 << 3);
        B(i7);
    }

    public final void B(int i6) {
        if (i6 >= 0) {
            F(i6);
        } else {
            H(i6);
        }
    }

    public final void C(int i6, String str) {
        F((i6 << 3) | 2);
        int i7 = this.f6782d;
        try {
            int r6 = r(str.length() * 3);
            int r7 = r(str.length());
            int i8 = this.f6781c;
            byte[] bArr = this.f6780b;
            if (r7 == r6) {
                int i9 = i7 + r7;
                this.f6782d = i9;
                int b6 = V0.b(str, bArr, i9, i8 - i9);
                this.f6782d = i7;
                F((b6 - i7) - r7);
                this.f6782d = b6;
                return;
            }
            F(V0.c(str));
            int i10 = this.f6782d;
            this.f6782d = V0.b(str, bArr, i10, i8 - i10);
        } catch (U0 e5) {
            this.f6782d = i7;
            f6777e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e5);
            byte[] bytes = str.getBytes(AbstractC0851o0.f6879a);
            try {
                int length = bytes.length;
                F(length);
                u(bytes, 0, length);
            } catch (IndexOutOfBoundsException e6) {
                throw new V(e6);
            }
        } catch (IndexOutOfBoundsException e7) {
            throw new V(e7);
        }
    }

    public final void D(int i6, int i7) {
        F((i6 << 3) | i7);
    }

    public final void E(int i6, int i7) {
        F(i6 << 3);
        F(i7);
    }

    public final void F(int i6) {
        while (true) {
            int i7 = i6 & (-128);
            byte[] bArr = this.f6780b;
            if (i7 == 0) {
                int i8 = this.f6782d;
                this.f6782d = i8 + 1;
                bArr[i8] = (byte) i6;
                return;
            } else {
                try {
                    int i9 = this.f6782d;
                    this.f6782d = i9 + 1;
                    bArr[i9] = (byte) ((i6 | RecognitionOptions.ITF) & 255);
                    i6 >>>= 7;
                } catch (IndexOutOfBoundsException e5) {
                    throw new V(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6782d), Integer.valueOf(this.f6781c), 1), e5);
                }
            }
            throw new V(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6782d), Integer.valueOf(this.f6781c), 1), e5);
        }
    }

    public final void G(long j, int i6) {
        F(i6 << 3);
        H(j);
    }

    public final void H(long j) {
        boolean z3 = f6778f;
        int i6 = this.f6781c;
        byte[] bArr = this.f6780b;
        if (!z3 || i6 - this.f6782d < 10) {
            while ((j & (-128)) != 0) {
                try {
                    int i7 = this.f6782d;
                    this.f6782d = i7 + 1;
                    bArr[i7] = (byte) ((((int) j) | RecognitionOptions.ITF) & 255);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e5) {
                    throw new V(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6782d), Integer.valueOf(i6), 1), e5);
                }
            }
            int i8 = this.f6782d;
            this.f6782d = i8 + 1;
            bArr[i8] = (byte) j;
            return;
        }
        while (true) {
            int i9 = (int) j;
            if ((j & (-128)) == 0) {
                int i10 = this.f6782d;
                this.f6782d = i10 + 1;
                T0.f6772c.d(bArr, T0.f6775f + i10, (byte) i9);
                return;
            }
            int i11 = this.f6782d;
            this.f6782d = i11 + 1;
            T0.f6772c.d(bArr, T0.f6775f + i11, (byte) ((i9 | RecognitionOptions.ITF) & 255));
            j >>>= 7;
        }
    }

    public final void t(byte b6) {
        try {
            byte[] bArr = this.f6780b;
            int i6 = this.f6782d;
            this.f6782d = i6 + 1;
            bArr[i6] = b6;
        } catch (IndexOutOfBoundsException e5) {
            throw new V(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6782d), Integer.valueOf(this.f6781c), 1), e5);
        }
    }

    public final void u(byte[] bArr, int i6, int i7) {
        try {
            System.arraycopy(bArr, i6, this.f6780b, this.f6782d, i7);
            this.f6782d += i7;
        } catch (IndexOutOfBoundsException e5) {
            throw new V(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6782d), Integer.valueOf(this.f6781c), Integer.valueOf(i7)), e5);
        }
    }

    public final void v(int i6, T t6) {
        F((i6 << 3) | 2);
        F(t6.g());
        t6.p(this);
    }

    public final void w(int i6, int i7) {
        F((i6 << 3) | 5);
        x(i7);
    }

    public final void x(int i6) {
        try {
            byte[] bArr = this.f6780b;
            int i7 = this.f6782d;
            int i8 = i7 + 1;
            this.f6782d = i8;
            bArr[i7] = (byte) (i6 & 255);
            int i9 = i7 + 2;
            this.f6782d = i9;
            bArr[i8] = (byte) ((i6 >> 8) & 255);
            int i10 = i7 + 3;
            this.f6782d = i10;
            bArr[i9] = (byte) ((i6 >> 16) & 255);
            this.f6782d = i7 + 4;
            bArr[i10] = (byte) ((i6 >> 24) & 255);
        } catch (IndexOutOfBoundsException e5) {
            throw new V(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6782d), Integer.valueOf(this.f6781c), 1), e5);
        }
    }

    public final void y(long j, int i6) {
        F((i6 << 3) | 1);
        z(j);
    }

    public final void z(long j) {
        try {
            byte[] bArr = this.f6780b;
            int i6 = this.f6782d;
            int i7 = i6 + 1;
            this.f6782d = i7;
            bArr[i6] = (byte) (((int) j) & 255);
            int i8 = i6 + 2;
            this.f6782d = i8;
            bArr[i7] = (byte) (((int) (j >> 8)) & 255);
            int i9 = i6 + 3;
            this.f6782d = i9;
            bArr[i8] = (byte) (((int) (j >> 16)) & 255);
            int i10 = i6 + 4;
            this.f6782d = i10;
            bArr[i9] = (byte) (((int) (j >> 24)) & 255);
            int i11 = i6 + 5;
            this.f6782d = i11;
            bArr[i10] = (byte) (((int) (j >> 32)) & 255);
            int i12 = i6 + 6;
            this.f6782d = i12;
            bArr[i11] = (byte) (((int) (j >> 40)) & 255);
            int i13 = i6 + 7;
            this.f6782d = i13;
            bArr[i12] = (byte) (((int) (j >> 48)) & 255);
            this.f6782d = i6 + 8;
            bArr[i13] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e5) {
            throw new V(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6782d), Integer.valueOf(this.f6781c), 1), e5);
        }
    }
}
