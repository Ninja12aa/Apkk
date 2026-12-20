package androidx.datastore.preferences.protobuf;

import com.medallia.digital.mobilesdk.C2606t1;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CodedOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1450l extends AbstractC1445g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Logger f14774b = Logger.getLogger(AbstractC1450l.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f14775c = p0.f14799e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1451m f14776a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l$b */
    /* JADX INFO: compiled from: CodedOutputStream.java */
    public static abstract class b extends AbstractC1450l {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f14777d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f14778e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f14779f;

        public b(int i10) {
            super();
            if (i10 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i10, 20)];
            this.f14777d = bArr;
            this.f14778e = bArr.length;
        }

        public final void X(int i10) {
            int i11 = this.f14779f;
            int i12 = i11 + 1;
            this.f14779f = i12;
            byte b10 = (byte) (i10 & C2606t1.f25309c);
            byte[] bArr = this.f14777d;
            bArr[i11] = b10;
            int i13 = i11 + 2;
            this.f14779f = i13;
            bArr[i12] = (byte) ((i10 >> 8) & C2606t1.f25309c);
            int i14 = i11 + 3;
            this.f14779f = i14;
            bArr[i13] = (byte) ((i10 >> 16) & C2606t1.f25309c);
            this.f14779f = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & C2606t1.f25309c);
        }

        public final void Y(long j10) {
            int i10 = this.f14779f;
            int i11 = i10 + 1;
            this.f14779f = i11;
            byte[] bArr = this.f14777d;
            bArr[i10] = (byte) (j10 & 255);
            int i12 = i10 + 2;
            this.f14779f = i12;
            bArr[i11] = (byte) ((j10 >> 8) & 255);
            int i13 = i10 + 3;
            this.f14779f = i13;
            bArr[i12] = (byte) ((j10 >> 16) & 255);
            int i14 = i10 + 4;
            this.f14779f = i14;
            bArr[i13] = (byte) (255 & (j10 >> 24));
            int i15 = i10 + 5;
            this.f14779f = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & C2606t1.f25309c);
            int i16 = i10 + 6;
            this.f14779f = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & C2606t1.f25309c);
            int i17 = i10 + 7;
            this.f14779f = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & C2606t1.f25309c);
            this.f14779f = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & C2606t1.f25309c);
        }

        public final void Z(int i10, int i11) {
            a0((i10 << 3) | i11);
        }

        public final void a0(int i10) {
            boolean z10 = AbstractC1450l.f14775c;
            byte[] bArr = this.f14777d;
            if (!z10) {
                while ((i10 & (-128)) != 0) {
                    int i11 = this.f14779f;
                    this.f14779f = i11 + 1;
                    bArr[i11] = (byte) ((i10 | 128) & C2606t1.f25309c);
                    i10 >>>= 7;
                }
                int i12 = this.f14779f;
                this.f14779f = i12 + 1;
                bArr[i12] = (byte) i10;
                return;
            }
            while ((i10 & (-128)) != 0) {
                int i13 = this.f14779f;
                this.f14779f = i13 + 1;
                p0.j(bArr, (byte) ((i10 | 128) & C2606t1.f25309c), i13);
                i10 >>>= 7;
            }
            int i14 = this.f14779f;
            this.f14779f = i14 + 1;
            p0.j(bArr, (byte) i10, i14);
        }

        public final void b0(long j10) {
            boolean z10 = AbstractC1450l.f14775c;
            byte[] bArr = this.f14777d;
            if (!z10) {
                while ((j10 & (-128)) != 0) {
                    int i10 = this.f14779f;
                    this.f14779f = i10 + 1;
                    bArr[i10] = (byte) ((((int) j10) | 128) & C2606t1.f25309c);
                    j10 >>>= 7;
                }
                int i11 = this.f14779f;
                this.f14779f = i11 + 1;
                bArr[i11] = (byte) j10;
                return;
            }
            while ((j10 & (-128)) != 0) {
                int i12 = this.f14779f;
                this.f14779f = i12 + 1;
                p0.j(bArr, (byte) ((((int) j10) | 128) & C2606t1.f25309c), i12);
                j10 >>>= 7;
            }
            int i13 = this.f14779f;
            this.f14779f = i13 + 1;
            p0.j(bArr, (byte) j10, i13);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l$c */
    /* JADX INFO: compiled from: CodedOutputStream.java */
    public static class c extends AbstractC1450l {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f14780d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f14781e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f14782f;

        public c(byte[] bArr, int i10, int i11) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i12 = i10 + i11;
            if ((i10 | i11 | (bArr.length - i12)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            this.f14780d = bArr;
            this.f14782f = i10;
            this.f14781e = i12;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void B(byte b10) throws d {
            try {
                byte[] bArr = this.f14780d;
                int i10 = this.f14782f;
                this.f14782f = i10 + 1;
                bArr[i10] = b10;
            } catch (IndexOutOfBoundsException e10) {
                throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f14782f), Integer.valueOf(this.f14781e), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void C(int i10, boolean z10) throws d {
            S(i10, 0);
            B(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void D(int i10, byte[] bArr) throws d {
            U(i10);
            X(bArr, 0, i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void E(int i10, AbstractC1447i abstractC1447i) throws d {
            S(i10, 2);
            F(abstractC1447i);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void F(AbstractC1447i abstractC1447i) throws d {
            U(abstractC1447i.size());
            abstractC1447i.p(this);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void G(int i10, int i11) throws d {
            S(i10, 5);
            H(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void H(int i10) throws d {
            try {
                byte[] bArr = this.f14780d;
                int i11 = this.f14782f;
                int i12 = i11 + 1;
                this.f14782f = i12;
                bArr[i11] = (byte) (i10 & C2606t1.f25309c);
                int i13 = i11 + 2;
                this.f14782f = i13;
                bArr[i12] = (byte) ((i10 >> 8) & C2606t1.f25309c);
                int i14 = i11 + 3;
                this.f14782f = i14;
                bArr[i13] = (byte) ((i10 >> 16) & C2606t1.f25309c);
                this.f14782f = i11 + 4;
                bArr[i14] = (byte) ((i10 >> 24) & C2606t1.f25309c);
            } catch (IndexOutOfBoundsException e10) {
                throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f14782f), Integer.valueOf(this.f14781e), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void I(int i10, long j10) throws d {
            S(i10, 1);
            J(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void J(long j10) throws d {
            try {
                byte[] bArr = this.f14780d;
                int i10 = this.f14782f;
                int i11 = i10 + 1;
                this.f14782f = i11;
                bArr[i10] = (byte) (((int) j10) & C2606t1.f25309c);
                int i12 = i10 + 2;
                this.f14782f = i12;
                bArr[i11] = (byte) (((int) (j10 >> 8)) & C2606t1.f25309c);
                int i13 = i10 + 3;
                this.f14782f = i13;
                bArr[i12] = (byte) (((int) (j10 >> 16)) & C2606t1.f25309c);
                int i14 = i10 + 4;
                this.f14782f = i14;
                bArr[i13] = (byte) (((int) (j10 >> 24)) & C2606t1.f25309c);
                int i15 = i10 + 5;
                this.f14782f = i15;
                bArr[i14] = (byte) (((int) (j10 >> 32)) & C2606t1.f25309c);
                int i16 = i10 + 6;
                this.f14782f = i16;
                bArr[i15] = (byte) (((int) (j10 >> 40)) & C2606t1.f25309c);
                int i17 = i10 + 7;
                this.f14782f = i17;
                bArr[i16] = (byte) (((int) (j10 >> 48)) & C2606t1.f25309c);
                this.f14782f = i10 + 8;
                bArr[i17] = (byte) (((int) (j10 >> 56)) & C2606t1.f25309c);
            } catch (IndexOutOfBoundsException e10) {
                throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f14782f), Integer.valueOf(this.f14781e), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void K(int i10, int i11) throws d {
            S(i10, 0);
            L(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void L(int i10) throws d {
            if (i10 >= 0) {
                U(i10);
            } else {
                W(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void M(int i10, Q q10, f0 f0Var) throws d {
            S(i10, 2);
            U(((AbstractC1439a) q10).e(f0Var));
            f0Var.g(q10, this.f14776a);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void N(Q q10) throws d {
            U(q10.d());
            q10.j(this);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void O(int i10, Q q10) throws d {
            S(1, 3);
            T(2, i10);
            S(3, 2);
            N(q10);
            S(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void P(int i10, AbstractC1447i abstractC1447i) throws d {
            S(1, 3);
            T(2, i10);
            E(3, abstractC1447i);
            S(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void Q(int i10, String str) throws d {
            S(i10, 2);
            R(str);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void R(String str) throws d {
            int i10 = this.f14782f;
            try {
                int iX = AbstractC1450l.x(str.length() * 3);
                int iX2 = AbstractC1450l.x(str.length());
                int i11 = this.f14781e;
                byte[] bArr = this.f14780d;
                if (iX2 == iX) {
                    int i12 = i10 + iX2;
                    this.f14782f = i12;
                    int iB = q0.f14808a.b(str, bArr, i12, i11 - i12);
                    this.f14782f = i10;
                    U((iB - i10) - iX2);
                    this.f14782f = iB;
                } else {
                    U(q0.a(str));
                    int i13 = this.f14782f;
                    this.f14782f = q0.f14808a.b(str, bArr, i13, i11 - i13);
                }
            } catch (q0.d e10) {
                this.f14782f = i10;
                A(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new d(e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void S(int i10, int i11) throws d {
            U((i10 << 3) | i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void T(int i10, int i11) throws d {
            S(i10, 0);
            U(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void U(int i10) throws d {
            while (true) {
                int i11 = i10 & (-128);
                byte[] bArr = this.f14780d;
                if (i11 == 0) {
                    int i12 = this.f14782f;
                    this.f14782f = i12 + 1;
                    bArr[i12] = (byte) i10;
                    return;
                } else {
                    try {
                        int i13 = this.f14782f;
                        this.f14782f = i13 + 1;
                        bArr[i13] = (byte) ((i10 | 128) & C2606t1.f25309c);
                        i10 >>>= 7;
                    } catch (IndexOutOfBoundsException e10) {
                        throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f14782f), Integer.valueOf(this.f14781e), 1), e10);
                    }
                }
                throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f14782f), Integer.valueOf(this.f14781e), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void V(int i10, long j10) throws d {
            S(i10, 0);
            W(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void W(long j10) throws d {
            boolean z10 = AbstractC1450l.f14775c;
            int i10 = this.f14781e;
            byte[] bArr = this.f14780d;
            if (!z10 || i10 - this.f14782f < 10) {
                while ((j10 & (-128)) != 0) {
                    try {
                        int i11 = this.f14782f;
                        this.f14782f = i11 + 1;
                        bArr[i11] = (byte) ((((int) j10) | 128) & C2606t1.f25309c);
                        j10 >>>= 7;
                    } catch (IndexOutOfBoundsException e10) {
                        throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f14782f), Integer.valueOf(i10), 1), e10);
                    }
                }
                int i12 = this.f14782f;
                this.f14782f = i12 + 1;
                bArr[i12] = (byte) j10;
                return;
            }
            while ((j10 & (-128)) != 0) {
                int i13 = this.f14782f;
                this.f14782f = i13 + 1;
                p0.j(bArr, (byte) ((((int) j10) | 128) & C2606t1.f25309c), i13);
                j10 >>>= 7;
            }
            int i14 = this.f14782f;
            this.f14782f = i14 + 1;
            p0.j(bArr, (byte) j10, i14);
        }

        public final void X(byte[] bArr, int i10, int i11) throws d {
            try {
                System.arraycopy(bArr, i10, this.f14780d, this.f14782f, i11);
                this.f14782f += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f14782f), Integer.valueOf(this.f14781e), Integer.valueOf(i11)), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1445g
        public final void a(int i10, int i11, byte[] bArr) throws d {
            X(bArr, i10, i11);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l$d */
    /* JADX INFO: compiled from: CodedOutputStream.java */
    public static class d extends IOException {
        public d() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        public d(String str) {
            super(B.l.k("CodedOutputStream was writing to a flat byte array and ran out of space.: ", str));
        }

        public d(String str, Throwable th) {
            super(B.l.k("CodedOutputStream was writing to a flat byte array and ran out of space.: ", str), th);
        }

        public d(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l$e */
    /* JADX INFO: compiled from: CodedOutputStream.java */
    public static final class e extends b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final OutputStream f14783g;

        public e(OutputStream outputStream, int i10) {
            super(i10);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f14783g = outputStream;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void B(byte b10) throws IOException {
            if (this.f14779f == this.f14778e) {
                c0();
            }
            int i10 = this.f14779f;
            this.f14779f = i10 + 1;
            this.f14777d[i10] = b10;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void C(int i10, boolean z10) throws IOException {
            d0(11);
            Z(i10, 0);
            byte b10 = z10 ? (byte) 1 : (byte) 0;
            int i11 = this.f14779f;
            this.f14779f = i11 + 1;
            this.f14777d[i11] = b10;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void D(int i10, byte[] bArr) throws IOException {
            U(i10);
            e0(bArr, 0, i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void E(int i10, AbstractC1447i abstractC1447i) throws IOException {
            S(i10, 2);
            F(abstractC1447i);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void F(AbstractC1447i abstractC1447i) throws IOException {
            U(abstractC1447i.size());
            abstractC1447i.p(this);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void G(int i10, int i11) throws IOException {
            d0(14);
            Z(i10, 5);
            X(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void H(int i10) throws IOException {
            d0(4);
            X(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void I(int i10, long j10) throws IOException {
            d0(18);
            Z(i10, 1);
            Y(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void J(long j10) throws IOException {
            d0(8);
            Y(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void K(int i10, int i11) throws IOException {
            d0(20);
            Z(i10, 0);
            if (i11 >= 0) {
                a0(i11);
            } else {
                b0(i11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void L(int i10) throws IOException {
            if (i10 >= 0) {
                U(i10);
            } else {
                W(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void M(int i10, Q q10, f0 f0Var) throws IOException {
            S(i10, 2);
            U(((AbstractC1439a) q10).e(f0Var));
            f0Var.g(q10, this.f14776a);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void N(Q q10) throws IOException {
            U(q10.d());
            q10.j(this);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void O(int i10, Q q10) throws IOException {
            S(1, 3);
            T(2, i10);
            S(3, 2);
            N(q10);
            S(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void P(int i10, AbstractC1447i abstractC1447i) throws IOException {
            S(1, 3);
            T(2, i10);
            E(3, abstractC1447i);
            S(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void Q(int i10, String str) throws IOException {
            S(i10, 2);
            R(str);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void R(String str) throws IOException {
            try {
                int length = str.length() * 3;
                int iX = AbstractC1450l.x(length);
                int i10 = iX + length;
                int i11 = this.f14778e;
                if (i10 > i11) {
                    byte[] bArr = new byte[length];
                    int iB = q0.f14808a.b(str, bArr, 0, length);
                    U(iB);
                    e0(bArr, 0, iB);
                    return;
                }
                if (i10 > i11 - this.f14779f) {
                    c0();
                }
                int iX2 = AbstractC1450l.x(str.length());
                int i12 = this.f14779f;
                byte[] bArr2 = this.f14777d;
                try {
                    try {
                        if (iX2 == iX) {
                            int i13 = i12 + iX2;
                            this.f14779f = i13;
                            int iB2 = q0.f14808a.b(str, bArr2, i13, i11 - i13);
                            this.f14779f = i12;
                            a0((iB2 - i12) - iX2);
                            this.f14779f = iB2;
                        } else {
                            int iA = q0.a(str);
                            a0(iA);
                            this.f14779f = q0.f14808a.b(str, bArr2, this.f14779f, iA);
                        }
                    } catch (q0.d e10) {
                        this.f14779f = i12;
                        throw e10;
                    }
                } catch (ArrayIndexOutOfBoundsException e11) {
                    throw new d(e11);
                }
            } catch (q0.d e12) {
                A(str, e12);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void S(int i10, int i11) throws IOException {
            U((i10 << 3) | i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void T(int i10, int i11) throws IOException {
            d0(20);
            Z(i10, 0);
            a0(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void U(int i10) throws IOException {
            d0(5);
            a0(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void V(int i10, long j10) throws IOException {
            d0(20);
            Z(i10, 0);
            b0(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1450l
        public final void W(long j10) throws IOException {
            d0(10);
            b0(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1445g
        public final void a(int i10, int i11, byte[] bArr) throws IOException {
            e0(bArr, i10, i11);
        }

        public final void c0() throws IOException {
            this.f14783g.write(this.f14777d, 0, this.f14779f);
            this.f14779f = 0;
        }

        public final void d0(int i10) throws IOException {
            if (this.f14778e - this.f14779f < i10) {
                c0();
            }
        }

        public final void e0(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f14779f;
            int i13 = this.f14778e;
            int i14 = i13 - i12;
            byte[] bArr2 = this.f14777d;
            if (i14 >= i11) {
                System.arraycopy(bArr, i10, bArr2, i12, i11);
                this.f14779f += i11;
                return;
            }
            System.arraycopy(bArr, i10, bArr2, i12, i14);
            int i15 = i10 + i14;
            int i16 = i11 - i14;
            this.f14779f = i13;
            c0();
            if (i16 > i13) {
                this.f14783g.write(bArr, i15, i16);
            } else {
                System.arraycopy(bArr, i15, bArr2, 0, i16);
                this.f14779f = i16;
            }
        }
    }

    private AbstractC1450l() {
    }

    public static int b(int i10) {
        return v(i10) + 1;
    }

    public static int c(int i10, AbstractC1447i abstractC1447i) {
        return d(abstractC1447i) + v(i10);
    }

    public static int d(AbstractC1447i abstractC1447i) {
        int size = abstractC1447i.size();
        return x(size) + size;
    }

    public static int e(int i10) {
        return v(i10) + 8;
    }

    public static int f(int i10, int i11) {
        return z(i11) + v(i10);
    }

    public static int g(int i10) {
        return v(i10) + 4;
    }

    public static int h(int i10) {
        return v(i10) + 8;
    }

    public static int i(int i10) {
        return v(i10) + 4;
    }

    @Deprecated
    public static int j(int i10, Q q10, f0 f0Var) {
        return ((AbstractC1439a) q10).e(f0Var) + (v(i10) * 2);
    }

    public static int k(int i10, int i11) {
        return z(i11) + v(i10);
    }

    public static int l(int i10, long j10) {
        return z(j10) + v(i10);
    }

    public static int m(C c10) {
        int iD;
        if (c10.f14611d != null) {
            iD = c10.f14611d.size();
        } else {
            AbstractC1447i abstractC1447i = c10.f14608a;
            if (abstractC1447i != null) {
                iD = abstractC1447i.size();
            } else {
                iD = c10.f14610c != null ? c10.f14610c.d() : 0;
            }
        }
        return x(iD) + iD;
    }

    public static int n(int i10) {
        return v(i10) + 4;
    }

    public static int o(int i10) {
        return v(i10) + 8;
    }

    public static int p(int i10, int i11) {
        return q(i11) + v(i10);
    }

    public static int q(int i10) {
        return x((i10 >> 31) ^ (i10 << 1));
    }

    public static int r(int i10, long j10) {
        return s(j10) + v(i10);
    }

    public static int s(long j10) {
        return z((j10 >> 63) ^ (j10 << 1));
    }

    public static int t(int i10, String str) {
        return u(str) + v(i10);
    }

    public static int u(String str) {
        int length;
        try {
            length = q0.a(str);
        } catch (q0.d unused) {
            length = str.getBytes(C1463z.f14837a).length;
        }
        return x(length) + length;
    }

    public static int v(int i10) {
        return x(i10 << 3);
    }

    public static int w(int i10, int i11) {
        return x(i11) + v(i10);
    }

    public static int x(int i10) {
        return androidx.camera.camera2.pipe.internal.j.c(i10, 9, 352) >>> 6;
    }

    public static int y(int i10, long j10) {
        return z(j10) + v(i10);
    }

    public static int z(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    public final void A(String str, q0.d dVar) throws d {
        f14774b.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(C1463z.f14837a);
        try {
            U(bytes.length);
            a(0, bytes.length, bytes);
        } catch (IndexOutOfBoundsException e10) {
            throw new d(e10);
        }
    }

    public abstract void B(byte b10);

    public abstract void C(int i10, boolean z10);

    public abstract void D(int i10, byte[] bArr);

    public abstract void E(int i10, AbstractC1447i abstractC1447i);

    public abstract void F(AbstractC1447i abstractC1447i);

    public abstract void G(int i10, int i11);

    public abstract void H(int i10);

    public abstract void I(int i10, long j10);

    public abstract void J(long j10);

    public abstract void K(int i10, int i11);

    public abstract void L(int i10);

    public abstract void M(int i10, Q q10, f0 f0Var);

    public abstract void N(Q q10);

    public abstract void O(int i10, Q q10);

    public abstract void P(int i10, AbstractC1447i abstractC1447i);

    public abstract void Q(int i10, String str);

    public abstract void R(String str);

    public abstract void S(int i10, int i11);

    public abstract void T(int i10, int i11);

    public abstract void U(int i10);

    public abstract void V(int i10, long j10);

    public abstract void W(long j10);
}
