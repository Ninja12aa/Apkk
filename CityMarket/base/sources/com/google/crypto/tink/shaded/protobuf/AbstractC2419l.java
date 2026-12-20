package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CodedOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2419l extends AbstractC2414g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Logger f21345b = Logger.getLogger(AbstractC2419l.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f21346c = o0.f21365e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2420m f21347a;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.l$a */
    /* JADX INFO: compiled from: CodedOutputStream.java */
    public static class a extends AbstractC2419l {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f21348d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f21349e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f21350f;

        public a(byte[] bArr, int i10, int i11) {
            super(0);
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i12 = i10 + i11;
            if ((i10 | i11 | (bArr.length - i12)) >= 0) {
                this.f21348d = bArr;
                this.f21350f = i10;
                this.f21349e = i12;
            } else {
                Locale locale = Locale.US;
                StringBuilder sbL = E.z.l("Array range is invalid. Buffer.length=", bArr.length, ", offset=", ", length=", i10);
                sbL.append(i11);
                throw new IllegalArgumentException(sbL.toString());
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2419l
        public final void A(int i10, boolean z10) throws b {
            P(i10, 0);
            z(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2419l
        public final void B(int i10, byte[] bArr) throws b {
            R(i10);
            V(bArr, 0, i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2419l
        public final void C(int i10, AbstractC2416i abstractC2416i) throws b {
            P(i10, 2);
            D(abstractC2416i);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2419l
        public final void D(AbstractC2416i abstractC2416i) throws b {
            R(abstractC2416i.size());
            abstractC2416i.q(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2419l
        public final void E(int i10, int i11) throws b {
            P(i10, 5);
            F(i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2419l
        public final void F(int i10) throws b {
            int i11 = this.f21350f;
            try {
                byte[] bArr = this.f21348d;
                bArr[i11] = (byte) i10;
                bArr[i11 + 1] = (byte) (i10 >> 8);
                bArr[i11 + 2] = (byte) (i10 >> 16);
                bArr[i11 + 3] = (byte) (i10 >> 24);
                this.f21350f = i11 + 4;
            } catch (IndexOutOfBoundsException e10) {
                throw new b(i11, this.f21349e, 4, (Throwable) e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2419l
        public final void G(int i10, long j10) throws b {
            P(i10, 1);
            H(j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2419l
        public final void H(long j10) throws b {
            int i10 = this.f21350f;
            try {
                byte[] bArr = this.f21348d;
                bArr[i10] = (byte) j10;
                bArr[i10 + 1] = (byte) (j10 >> 8);
                bArr[i10 + 2] = (byte) (j10 >> 16);
                bArr[i10 + 3] = (byte) (j10 >> 24);
                bArr[i10 + 4] = (byte) (j10 >> 32);
                bArr[i10 + 5] = (byte) (j10 >> 40);
                bArr[i10 + 6] = (byte) (j10 >> 48);
                bArr[i10 + 7] = (byte) (j10 >> 56);
                this.f21350f = i10 + 8;
            } catch (IndexOutOfBoundsException e10) {
                throw new b(i10, this.f21349e, 8, (Throwable) e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2419l
        public final void I(int i10, int i11) throws b {
            P(i10, 0);
            J(i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2419l
        public final void J(int i10) throws b {
            if (i10 >= 0) {
                R(i10);
            } else {
                T(i10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2419l
        public final void K(Q q10) throws b {
            R(q10.d());
            q10.j(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2419l
        public final void L(int i10, Q q10) throws b {
            P(1, 3);
            Q(2, i10);
            P(3, 2);
            K(q10);
            P(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2419l
        public final void M(int i10, AbstractC2416i abstractC2416i) throws b {
            P(1, 3);
            Q(2, i10);
            C(3, abstractC2416i);
            P(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2419l
        public final void N(int i10, String str) throws b {
            P(i10, 2);
            O(str);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2419l
        public final void O(String str) throws b {
            int i10 = this.f21350f;
            try {
                int iW = AbstractC2419l.w(str.length() * 3);
                int iW2 = AbstractC2419l.w(str.length());
                byte[] bArr = this.f21348d;
                if (iW2 == iW) {
                    int i11 = i10 + iW2;
                    this.f21350f = i11;
                    int iB = p0.f21370a.b(str, bArr, i11, U());
                    this.f21350f = i10;
                    R((iB - i10) - iW2);
                    this.f21350f = iB;
                } else {
                    R(p0.b(str));
                    this.f21350f = p0.f21370a.b(str, bArr, this.f21350f, U());
                }
            } catch (p0.d e10) {
                this.f21350f = i10;
                AbstractC2419l.f21345b.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e10);
                byte[] bytes = str.getBytes(C2432z.f21406a);
                try {
                    R(bytes.length);
                    V(bytes, 0, bytes.length);
                } catch (IndexOutOfBoundsException e11) {
                    throw new b(e11);
                }
            } catch (IndexOutOfBoundsException e12) {
                throw new b(e12);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2419l
        public final void P(int i10, int i11) throws b {
            R((i10 << 3) | i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2419l
        public final void Q(int i10, int i11) throws b {
            P(i10, 0);
            R(i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2419l
        public final void R(int i10) throws b {
            int i11;
            int i12 = this.f21350f;
            while (true) {
                int i13 = i10 & (-128);
                byte[] bArr = this.f21348d;
                if (i13 == 0) {
                    i11 = i12 + 1;
                    bArr[i12] = (byte) i10;
                    this.f21350f = i11;
                    return;
                } else {
                    i11 = i12 + 1;
                    try {
                        bArr[i12] = (byte) (i10 | 128);
                        i10 >>>= 7;
                        i12 = i11;
                    } catch (IndexOutOfBoundsException e10) {
                        throw new b(i11, this.f21349e, 1, (Throwable) e10);
                    }
                }
                throw new b(i11, this.f21349e, 1, (Throwable) e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2419l
        public final void S(int i10, long j10) throws b {
            P(i10, 0);
            T(j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2419l
        public final void T(long j10) throws b {
            int i10;
            int i11 = this.f21350f;
            byte[] bArr = this.f21348d;
            if (!AbstractC2419l.f21346c || U() < 10) {
                while ((j10 & (-128)) != 0) {
                    int i12 = i11 + 1;
                    try {
                        bArr[i11] = (byte) (((int) j10) | 128);
                        j10 >>>= 7;
                        i11 = i12;
                    } catch (IndexOutOfBoundsException e10) {
                        e = e10;
                        i10 = i12;
                        throw new b(i10, this.f21349e, 1, (Throwable) e);
                    }
                }
                i10 = i11 + 1;
                try {
                    bArr[i11] = (byte) j10;
                } catch (IndexOutOfBoundsException e11) {
                    e = e11;
                    throw new b(i10, this.f21349e, 1, (Throwable) e);
                }
            } else {
                while ((j10 & (-128)) != 0) {
                    o0.l(bArr, (byte) (((int) j10) | 128), i11);
                    j10 >>>= 7;
                    i11++;
                }
                i10 = i11 + 1;
                o0.l(bArr, (byte) j10, i11);
            }
            this.f21350f = i10;
        }

        public final int U() {
            return this.f21349e - this.f21350f;
        }

        public final void V(byte[] bArr, int i10, int i11) {
            try {
                System.arraycopy(bArr, i10, this.f21348d, this.f21350f, i11);
                this.f21350f += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new b(this.f21350f, this.f21349e, i11, (Throwable) e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2419l
        public final void z(byte b10) throws b {
            int i10 = this.f21350f;
            try {
                int i11 = i10 + 1;
                try {
                    this.f21348d[i10] = b10;
                    this.f21350f = i11;
                } catch (IndexOutOfBoundsException e10) {
                    e = e10;
                    i10 = i11;
                    throw new b(i10, this.f21349e, 1, (Throwable) e);
                }
            } catch (IndexOutOfBoundsException e11) {
                e = e11;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.l$b */
    /* JADX INFO: compiled from: CodedOutputStream.java */
    public static class b extends IOException {
        public b() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        public b(int i10, int i11, int i12) {
            this(i10, i11, i12, (Throwable) null);
        }

        public b(int i10, int i11, int i12, Throwable th) {
            this(i10, i11, i12, th);
        }

        public b(long j10, long j11, int i10) {
            this(j10, j11, i10, (Throwable) null);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public b(long j10, long j11, int i10, Throwable th) {
            Locale locale = Locale.US;
            StringBuilder sbM = android.support.v4.media.session.c.m(j10, "Pos: ", ", limit: ");
            sbM.append(j11);
            sbM.append(", len: ");
            sbM.append(i10);
            this(sbM.toString(), th);
        }

        public b(String str) {
            super(B.l.k("CodedOutputStream was writing to a flat byte array and ran out of space.: ", str));
        }

        public b(String str, Throwable th) {
            super(B.l.k("CodedOutputStream was writing to a flat byte array and ran out of space.: ", str), th);
        }

        public b(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }

    private AbstractC2419l() {
    }

    public /* synthetic */ AbstractC2419l(int i10) {
        this();
    }

    public static int a(int i10) {
        return u(i10) + 1;
    }

    public static int b(int i10, AbstractC2416i abstractC2416i) {
        return c(abstractC2416i) + u(i10);
    }

    public static int c(AbstractC2416i abstractC2416i) {
        int size = abstractC2416i.size();
        return w(size) + size;
    }

    public static int d(int i10) {
        return u(i10) + 8;
    }

    public static int e(int i10, int i11) {
        return y(i11) + u(i10);
    }

    public static int f(int i10) {
        return u(i10) + 4;
    }

    public static int g(int i10) {
        return u(i10) + 8;
    }

    public static int h(int i10) {
        return u(i10) + 4;
    }

    @Deprecated
    public static int i(int i10, Q q10, e0 e0Var) {
        return ((AbstractC2408a) q10).k(e0Var) + (u(i10) * 2);
    }

    public static int j(int i10, int i11) {
        return y(i11) + u(i10);
    }

    public static int k(int i10, long j10) {
        return y(j10) + u(i10);
    }

    public static int l(C c10) {
        int iD;
        if (c10.f21168d != null) {
            iD = c10.f21168d.size();
        } else {
            AbstractC2416i abstractC2416i = c10.f21165a;
            if (abstractC2416i != null) {
                iD = abstractC2416i.size();
            } else {
                iD = c10.f21167c != null ? c10.f21167c.d() : 0;
            }
        }
        return w(iD) + iD;
    }

    public static int m(int i10) {
        return u(i10) + 4;
    }

    public static int n(int i10) {
        return u(i10) + 8;
    }

    public static int o(int i10, int i11) {
        return p(i11) + u(i10);
    }

    public static int p(int i10) {
        return w((i10 >> 31) ^ (i10 << 1));
    }

    public static int q(int i10, long j10) {
        return r(j10) + u(i10);
    }

    public static int r(long j10) {
        return y((j10 >> 63) ^ (j10 << 1));
    }

    public static int s(int i10, String str) {
        return t(str) + u(i10);
    }

    public static int t(String str) {
        int length;
        try {
            length = p0.b(str);
        } catch (p0.d unused) {
            length = str.getBytes(C2432z.f21406a).length;
        }
        return w(length) + length;
    }

    public static int u(int i10) {
        return w(i10 << 3);
    }

    public static int v(int i10, int i11) {
        return w(i11) + u(i10);
    }

    public static int w(int i10) {
        return androidx.camera.camera2.pipe.internal.j.c(i10, 9, 352) >>> 6;
    }

    public static int x(int i10, long j10) {
        return y(j10) + u(i10);
    }

    public static int y(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    public abstract void A(int i10, boolean z10);

    public abstract void B(int i10, byte[] bArr);

    public abstract void C(int i10, AbstractC2416i abstractC2416i);

    public abstract void D(AbstractC2416i abstractC2416i);

    public abstract void E(int i10, int i11);

    public abstract void F(int i10);

    public abstract void G(int i10, long j10);

    public abstract void H(long j10);

    public abstract void I(int i10, int i11);

    public abstract void J(int i10);

    public abstract void K(Q q10);

    public abstract void L(int i10, Q q10);

    public abstract void M(int i10, AbstractC2416i abstractC2416i);

    public abstract void N(int i10, String str);

    public abstract void O(String str);

    public abstract void P(int i10, int i11);

    public abstract void Q(int i10, int i11);

    public abstract void R(int i10);

    public abstract void S(int i10, long j10);

    public abstract void T(long j10);

    public abstract void z(byte b10);
}
