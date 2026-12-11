package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.perf.util.Constants;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.k5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1104k5 extends X2.Z3 {

    /* renamed from: e, reason: collision with root package name */
    public static final Logger f7895e = Logger.getLogger(C1104k5.class.getName());

    /* renamed from: f, reason: collision with root package name */
    public static final boolean f7896f = AbstractC1089i6.f7890e;

    /* renamed from: a, reason: collision with root package name */
    public L5 f7897a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f7898b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7899c;

    /* renamed from: d, reason: collision with root package name */
    public int f7900d;

    public C1104k5(byte[] bArr, int i5) {
        int length = bArr.length;
        if (((length - i5) | i5) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i5)));
        }
        this.f7898b = bArr;
        this.f7900d = 0;
        this.f7899c = i5;
    }

    public static int a(String str) {
        int length;
        try {
            length = AbstractC1105k6.c(str);
        } catch (C1097j6 unused) {
            length = str.getBytes(F5.f7706a).length;
        }
        return b(length) + length;
    }

    public static int b(int i5) {
        return (352 - (Integer.numberOfLeadingZeros(i5) * 9)) >>> 6;
    }

    public static int c(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public final void d(byte b2) {
        try {
            byte[] bArr = this.f7898b;
            int i5 = this.f7900d;
            this.f7900d = i5 + 1;
            bArr[i5] = b2;
        } catch (IndexOutOfBoundsException e6) {
            throw new P4.c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7900d), Integer.valueOf(this.f7899c), 1), e6);
        }
    }

    public final void e(byte[] bArr, int i5) {
        try {
            System.arraycopy(bArr, 0, this.f7898b, this.f7900d, i5);
            this.f7900d += i5;
        } catch (IndexOutOfBoundsException e6) {
            throw new P4.c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7900d), Integer.valueOf(this.f7899c), Integer.valueOf(i5)), e6);
        }
    }

    public final void f(AbstractC1096j5 abstractC1096j5) {
        p(abstractC1096j5.c());
        C1088i5 c1088i5 = (C1088i5) abstractC1096j5;
        e(c1088i5.f7885U, c1088i5.c());
    }

    public final void g(int i5, int i6) {
        p((i5 << 3) | 5);
        h(i6);
    }

    public final void h(int i5) {
        try {
            byte[] bArr = this.f7898b;
            int i6 = this.f7900d;
            int i7 = i6 + 1;
            this.f7900d = i7;
            bArr[i6] = (byte) (i5 & Constants.MAX_HOST_LENGTH);
            int i8 = i6 + 2;
            this.f7900d = i8;
            bArr[i7] = (byte) ((i5 >> 8) & Constants.MAX_HOST_LENGTH);
            int i9 = i6 + 3;
            this.f7900d = i9;
            bArr[i8] = (byte) ((i5 >> 16) & Constants.MAX_HOST_LENGTH);
            this.f7900d = i6 + 4;
            bArr[i9] = (byte) ((i5 >> 24) & Constants.MAX_HOST_LENGTH);
        } catch (IndexOutOfBoundsException e6) {
            throw new P4.c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7900d), Integer.valueOf(this.f7899c), 1), e6);
        }
    }

    public final void i(int i5, long j) {
        p((i5 << 3) | 1);
        j(j);
    }

    public final void j(long j) {
        try {
            byte[] bArr = this.f7898b;
            int i5 = this.f7900d;
            int i6 = i5 + 1;
            this.f7900d = i6;
            bArr[i5] = (byte) (((int) j) & Constants.MAX_HOST_LENGTH);
            int i7 = i5 + 2;
            this.f7900d = i7;
            bArr[i6] = (byte) (((int) (j >> 8)) & Constants.MAX_HOST_LENGTH);
            int i8 = i5 + 3;
            this.f7900d = i8;
            bArr[i7] = (byte) (((int) (j >> 16)) & Constants.MAX_HOST_LENGTH);
            int i9 = i5 + 4;
            this.f7900d = i9;
            bArr[i8] = (byte) (((int) (j >> 24)) & Constants.MAX_HOST_LENGTH);
            int i10 = i5 + 5;
            this.f7900d = i10;
            bArr[i9] = (byte) (((int) (j >> 32)) & Constants.MAX_HOST_LENGTH);
            int i11 = i5 + 6;
            this.f7900d = i11;
            bArr[i10] = (byte) (((int) (j >> 40)) & Constants.MAX_HOST_LENGTH);
            int i12 = i5 + 7;
            this.f7900d = i12;
            bArr[i11] = (byte) (((int) (j >> 48)) & Constants.MAX_HOST_LENGTH);
            this.f7900d = i5 + 8;
            bArr[i12] = (byte) (((int) (j >> 56)) & Constants.MAX_HOST_LENGTH);
        } catch (IndexOutOfBoundsException e6) {
            throw new P4.c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7900d), Integer.valueOf(this.f7899c), 1), e6);
        }
    }

    public final void k(int i5, int i6) {
        p(i5 << 3);
        l(i6);
    }

    public final void l(int i5) {
        if (i5 >= 0) {
            p(i5);
        } else {
            r(i5);
        }
    }

    public final void m(String str) {
        int i5 = this.f7900d;
        try {
            int b2 = b(str.length() * 3);
            int b4 = b(str.length());
            byte[] bArr = this.f7898b;
            int i6 = this.f7899c;
            if (b4 != b2) {
                p(AbstractC1105k6.c(str));
                int i7 = this.f7900d;
                this.f7900d = AbstractC1105k6.b(str, bArr, i7, i6 - i7);
            } else {
                int i8 = i5 + b4;
                this.f7900d = i8;
                int b6 = AbstractC1105k6.b(str, bArr, i8, i6 - i8);
                this.f7900d = i5;
                p((b6 - i5) - b4);
                this.f7900d = b6;
            }
        } catch (C1097j6 e6) {
            this.f7900d = i5;
            f7895e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e6);
            byte[] bytes = str.getBytes(F5.f7706a);
            try {
                int length = bytes.length;
                p(length);
                e(bytes, length);
            } catch (IndexOutOfBoundsException e7) {
                throw new P4.c(e7);
            }
        } catch (IndexOutOfBoundsException e8) {
            throw new P4.c(e8);
        }
    }

    public final void n(int i5, int i6) {
        p((i5 << 3) | i6);
    }

    public final void o(int i5, int i6) {
        p(i5 << 3);
        p(i6);
    }

    public final void p(int i5) {
        while (true) {
            int i6 = i5 & (-128);
            byte[] bArr = this.f7898b;
            if (i6 == 0) {
                int i7 = this.f7900d;
                this.f7900d = i7 + 1;
                bArr[i7] = (byte) i5;
                return;
            } else {
                try {
                    int i8 = this.f7900d;
                    this.f7900d = i8 + 1;
                    bArr[i8] = (byte) ((i5 | 128) & Constants.MAX_HOST_LENGTH);
                    i5 >>>= 7;
                } catch (IndexOutOfBoundsException e6) {
                    throw new P4.c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7900d), Integer.valueOf(this.f7899c), 1), e6);
                }
            }
            throw new P4.c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7900d), Integer.valueOf(this.f7899c), 1), e6);
        }
    }

    public final void q(int i5, long j) {
        p(i5 << 3);
        r(j);
    }

    public final void r(long j) {
        byte[] bArr = this.f7898b;
        boolean z2 = f7896f;
        int i5 = this.f7899c;
        if (!z2 || i5 - this.f7900d < 10) {
            while ((j & (-128)) != 0) {
                try {
                    int i6 = this.f7900d;
                    this.f7900d = i6 + 1;
                    bArr[i6] = (byte) ((((int) j) | 128) & Constants.MAX_HOST_LENGTH);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e6) {
                    throw new P4.c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7900d), Integer.valueOf(i5), 1), e6);
                }
            }
            int i7 = this.f7900d;
            this.f7900d = i7 + 1;
            bArr[i7] = (byte) j;
            return;
        }
        while (true) {
            int i8 = (int) j;
            if ((j & (-128)) == 0) {
                int i9 = this.f7900d;
                this.f7900d = i9 + 1;
                AbstractC1089i6.f7888c.d(bArr, AbstractC1089i6.f7891f + i9, (byte) i8);
                return;
            }
            int i10 = this.f7900d;
            this.f7900d = i10 + 1;
            long j6 = i10;
            AbstractC1089i6.f7888c.d(bArr, AbstractC1089i6.f7891f + j6, (byte) ((i8 | 128) & Constants.MAX_HOST_LENGTH));
            j >>>= 7;
        }
    }
}
