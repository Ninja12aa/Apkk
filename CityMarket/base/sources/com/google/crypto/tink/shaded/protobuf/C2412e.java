package com.google.crypto.tink.shaded.protobuf;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ArrayDecoders.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2412e {

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.e$a */
    /* JADX INFO: compiled from: ArrayDecoders.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21271a;

        static {
            int[] iArr = new int[WireFormat$FieldType.values().length];
            f21271a = iArr;
            try {
                iArr[WireFormat$FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21271a[WireFormat$FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21271a[WireFormat$FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21271a[WireFormat$FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21271a[WireFormat$FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21271a[WireFormat$FieldType.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21271a[WireFormat$FieldType.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f21271a[WireFormat$FieldType.SFIXED64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f21271a[WireFormat$FieldType.FIXED32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f21271a[WireFormat$FieldType.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f21271a[WireFormat$FieldType.BOOL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f21271a[WireFormat$FieldType.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f21271a[WireFormat$FieldType.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f21271a[WireFormat$FieldType.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f21271a[WireFormat$FieldType.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f21271a[WireFormat$FieldType.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f21271a[WireFormat$FieldType.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f21271a[WireFormat$FieldType.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.e$b */
    /* JADX INFO: compiled from: ArrayDecoders.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f21272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f21273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f21274c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final C2424q f21275d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f21276e;

        public b() {
            this.f21275d = C2424q.a();
        }

        public b(C2424q c2424q) {
            c2424q.getClass();
            this.f21275d = c2424q;
        }
    }

    private C2412e() {
    }

    public static int A(byte[] bArr, int i10, b bVar) throws A {
        int iG = G(bArr, i10, bVar);
        int i11 = bVar.f21272a;
        if (i11 < 0) {
            throw A.e();
        }
        if (i11 == 0) {
            bVar.f21274c = "";
            return iG;
        }
        bVar.f21274c = new String(bArr, iG, i11, C2432z.f21406a);
        return iG + i11;
    }

    public static int B(int i10, byte[] bArr, int i11, int i12, C2432z.d<?> dVar, b bVar) throws A {
        int iG = G(bArr, i11, bVar);
        int i13 = bVar.f21272a;
        if (i13 < 0) {
            throw A.e();
        }
        if (i13 == 0) {
            dVar.add("");
        } else {
            dVar.add(new String(bArr, iG, i13, C2432z.f21406a));
            iG += i13;
        }
        while (iG < i12) {
            int iG2 = G(bArr, iG, bVar);
            if (i10 != bVar.f21272a) {
                break;
            }
            iG = G(bArr, iG2, bVar);
            int i14 = bVar.f21272a;
            if (i14 < 0) {
                throw A.e();
            }
            if (i14 == 0) {
                dVar.add("");
            } else {
                dVar.add(new String(bArr, iG, i14, C2432z.f21406a));
                iG += i14;
            }
        }
        return iG;
    }

    public static int C(int i10, byte[] bArr, int i11, int i12, C2432z.d<?> dVar, b bVar) throws A {
        int iG = G(bArr, i11, bVar);
        int i13 = bVar.f21272a;
        if (i13 < 0) {
            throw A.e();
        }
        if (i13 == 0) {
            dVar.add("");
        } else {
            int i14 = iG + i13;
            if (!p0.e(iG, i14, bArr)) {
                throw A.b();
            }
            dVar.add(new String(bArr, iG, i13, C2432z.f21406a));
            iG = i14;
        }
        while (iG < i12) {
            int iG2 = G(bArr, iG, bVar);
            if (i10 != bVar.f21272a) {
                break;
            }
            iG = G(bArr, iG2, bVar);
            int i15 = bVar.f21272a;
            if (i15 < 0) {
                throw A.e();
            }
            if (i15 == 0) {
                dVar.add("");
            } else {
                int i16 = iG + i15;
                if (!p0.e(iG, i16, bArr)) {
                    throw A.b();
                }
                dVar.add(new String(bArr, iG, i15, C2432z.f21406a));
                iG = i16;
            }
        }
        return iG;
    }

    public static int D(byte[] bArr, int i10, b bVar) throws A {
        int iG = G(bArr, i10, bVar);
        int i11 = bVar.f21272a;
        if (i11 < 0) {
            throw A.e();
        }
        if (i11 == 0) {
            bVar.f21274c = "";
            return iG;
        }
        bVar.f21274c = p0.f21370a.a(iG, i11, bArr);
        return iG + i11;
    }

    public static int E(int i10, byte[] bArr, int i11, int i12, m0 m0Var, b bVar) throws A {
        if ((i10 >>> 3) == 0) {
            throw A.a();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int I10 = I(bArr, i11, bVar);
            m0Var.e(i10, Long.valueOf(bVar.f21273b));
            return I10;
        }
        if (i13 == 1) {
            m0Var.e(i10, Long.valueOf(i(i11, bArr)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iG = G(bArr, i11, bVar);
            int i14 = bVar.f21272a;
            if (i14 < 0) {
                throw A.e();
            }
            if (i14 > bArr.length - iG) {
                throw A.g();
            }
            if (i14 == 0) {
                m0Var.e(i10, AbstractC2416i.f21305b);
            } else {
                m0Var.e(i10, AbstractC2416i.d(iG, i14, bArr));
            }
            return iG + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw A.a();
            }
            m0Var.e(i10, Integer.valueOf(g(i11, bArr)));
            return i11 + 4;
        }
        m0 m0VarD = m0.d();
        int i15 = (i10 & (-8)) | 4;
        int i16 = bVar.f21276e + 1;
        bVar.f21276e = i16;
        if (i16 >= 100) {
            throw new A("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i17 = 0;
        while (i11 < i12) {
            int iG2 = G(bArr, i11, bVar);
            int i18 = bVar.f21272a;
            if (i18 == i15) {
                i17 = i18;
                i11 = iG2;
                break;
            }
            i17 = i18;
            i11 = E(i18, bArr, iG2, i12, m0VarD, bVar);
        }
        bVar.f21276e--;
        if (i11 > i12 || i17 != i15) {
            throw A.f();
        }
        m0Var.e(i10, m0VarD);
        return i11;
    }

    public static int F(int i10, byte[] bArr, int i11, b bVar) {
        int i12 = i10 & 127;
        int i13 = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            bVar.f21272a = i12 | (b10 << 7);
            return i13;
        }
        int i14 = i12 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            bVar.f21272a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            bVar.f21272a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            bVar.f21272a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                bVar.f21272a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    public static int G(byte[] bArr, int i10, b bVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return F(b10, bArr, i11, bVar);
        }
        bVar.f21272a = b10;
        return i11;
    }

    public static int H(int i10, byte[] bArr, int i11, int i12, C2432z.d<?> dVar, b bVar) {
        C2431y c2431y = (C2431y) dVar;
        int iG = G(bArr, i11, bVar);
        c2431y.c(bVar.f21272a);
        while (iG < i12) {
            int iG2 = G(bArr, iG, bVar);
            if (i10 != bVar.f21272a) {
                break;
            }
            iG = G(bArr, iG2, bVar);
            c2431y.c(bVar.f21272a);
        }
        return iG;
    }

    public static int I(byte[] bArr, int i10, b bVar) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 >= 0) {
            bVar.f21273b = j10;
            return i11;
        }
        int i12 = i10 + 2;
        byte b10 = bArr[i11];
        long j11 = (j10 & 127) | (((long) (b10 & 127)) << 7);
        int i13 = 7;
        while (b10 < 0) {
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            i13 += 7;
            j11 |= ((long) (b11 & 127)) << i13;
            b10 = b11;
            i12 = i14;
        }
        bVar.f21273b = j11;
        return i12;
    }

    public static int J(int i10, byte[] bArr, int i11, int i12, C2432z.d<?> dVar, b bVar) {
        H h10 = (H) dVar;
        int I10 = I(bArr, i11, bVar);
        h10.c(bVar.f21273b);
        while (I10 < i12) {
            int iG = G(bArr, I10, bVar);
            if (i10 != bVar.f21272a) {
                break;
            }
            I10 = I(bArr, iG, bVar);
            h10.c(bVar.f21273b);
        }
        return I10;
    }

    public static <T> int K(Object obj, e0<T> e0Var, byte[] bArr, int i10, int i11, int i12, b bVar) throws A {
        U u10 = (U) e0Var;
        int i13 = bVar.f21276e + 1;
        bVar.f21276e = i13;
        if (i13 >= 100) {
            throw new A("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int I10 = u10.I(obj, bArr, i10, i11, i12, bVar);
        bVar.f21276e--;
        bVar.f21274c = obj;
        return I10;
    }

    public static <T> int L(Object obj, e0<T> e0Var, byte[] bArr, int i10, int i11, b bVar) throws A {
        int iF = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iF = F(i12, bArr, iF, bVar);
            i12 = bVar.f21272a;
        }
        int i13 = iF;
        if (i12 < 0 || i12 > i11 - i13) {
            throw A.g();
        }
        int i14 = bVar.f21276e + 1;
        bVar.f21276e = i14;
        if (i14 >= 100) {
            throw new A("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i15 = i12 + i13;
        e0Var.f(obj, bArr, i13, i15, bVar);
        bVar.f21276e--;
        bVar.f21274c = obj;
        return i15;
    }

    public static int M(int i10, byte[] bArr, int i11, int i12, b bVar) throws A {
        if ((i10 >>> 3) == 0) {
            throw A.a();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return I(bArr, i11, bVar);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return G(bArr, i11, bVar) + bVar.f21272a;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw A.a();
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = 0;
        while (i11 < i12) {
            i11 = G(bArr, i11, bVar);
            i15 = bVar.f21272a;
            if (i15 == i14) {
                break;
            }
            i11 = M(i15, bArr, i11, i12, bVar);
        }
        if (i11 > i12 || i15 != i14) {
            throw A.f();
        }
        return i11;
    }

    public static int a(int i10, byte[] bArr, int i11, int i12, C2432z.d<?> dVar, b bVar) {
        C2413f c2413f = (C2413f) dVar;
        int I10 = I(bArr, i11, bVar);
        c2413f.c(bVar.f21273b != 0);
        while (I10 < i12) {
            int iG = G(bArr, I10, bVar);
            if (i10 != bVar.f21272a) {
                break;
            }
            I10 = I(bArr, iG, bVar);
            c2413f.c(bVar.f21273b != 0);
        }
        return I10;
    }

    public static int b(byte[] bArr, int i10, b bVar) throws A {
        int iG = G(bArr, i10, bVar);
        int i11 = bVar.f21272a;
        if (i11 < 0) {
            throw A.e();
        }
        if (i11 > bArr.length - iG) {
            throw A.g();
        }
        if (i11 == 0) {
            bVar.f21274c = AbstractC2416i.f21305b;
            return iG;
        }
        bVar.f21274c = AbstractC2416i.d(iG, i11, bArr);
        return iG + i11;
    }

    public static int c(int i10, byte[] bArr, int i11, int i12, C2432z.d<?> dVar, b bVar) throws A {
        int iG = G(bArr, i11, bVar);
        int i13 = bVar.f21272a;
        if (i13 < 0) {
            throw A.e();
        }
        if (i13 > bArr.length - iG) {
            throw A.g();
        }
        if (i13 == 0) {
            dVar.add(AbstractC2416i.f21305b);
        } else {
            dVar.add(AbstractC2416i.d(iG, i13, bArr));
            iG += i13;
        }
        while (iG < i12) {
            int iG2 = G(bArr, iG, bVar);
            if (i10 != bVar.f21272a) {
                break;
            }
            iG = G(bArr, iG2, bVar);
            int i14 = bVar.f21272a;
            if (i14 < 0) {
                throw A.e();
            }
            if (i14 > bArr.length - iG) {
                throw A.g();
            }
            if (i14 == 0) {
                dVar.add(AbstractC2416i.f21305b);
            } else {
                dVar.add(AbstractC2416i.d(iG, i14, bArr));
                iG += i14;
            }
        }
        return iG;
    }

    public static double d(int i10, byte[] bArr) {
        return Double.longBitsToDouble(i(i10, bArr));
    }

    public static int e(int i10, byte[] bArr, int i11, int i12, C2432z.d<?> dVar, b bVar) {
        C2421n c2421n = (C2421n) dVar;
        c2421n.c(d(i11, bArr));
        int i13 = i11 + 8;
        while (i13 < i12) {
            int iG = G(bArr, i13, bVar);
            if (i10 != bVar.f21272a) {
                break;
            }
            c2421n.c(Double.longBitsToDouble(i(iG, bArr)));
            i13 = iG + 8;
        }
        return i13;
    }

    public static int f(int i10, byte[] bArr, int i11, int i12, Object obj, Q q10, l0<m0, m0> l0Var, b bVar) throws A {
        int I10;
        int iK;
        int iQ;
        int i13 = i10 >>> 3;
        C2424q c2424q = bVar.f21275d;
        c2424q.getClass();
        GeneratedMessageLite.e<?, ?> eVar = c2424q.f21373a.get(new C2424q.a(q10, i13));
        if (eVar == null) {
            return E(i10, bArr, i11, i12, U.r(obj), bVar);
        }
        GeneratedMessageLite.c cVar = (GeneratedMessageLite.c) obj;
        C2428v<GeneratedMessageLite.d> c2428v = cVar.extensions;
        if (c2428v.f21395b) {
            cVar.extensions = c2428v.clone();
        }
        C2428v<GeneratedMessageLite.d> c2428v2 = cVar.extensions;
        GeneratedMessageLite.d dVar = eVar.f21206d;
        boolean z10 = dVar.f21201d;
        WireFormat$FieldType wireFormat$FieldType = dVar.f21200c;
        if (z10 && dVar.f21202e) {
            switch (a.f21271a[wireFormat$FieldType.ordinal()]) {
                case 1:
                    C2421n c2421n = new C2421n();
                    iQ = q(bArr, i11, c2421n, bVar);
                    c2428v2.o(dVar, c2421n);
                    break;
                case 2:
                    C2429w c2429w = new C2429w();
                    iQ = t(bArr, i11, c2429w, bVar);
                    c2428v2.o(dVar, c2429w);
                    break;
                case 3:
                case 4:
                    H h10 = new H();
                    iQ = x(bArr, i11, h10, bVar);
                    c2428v2.o(dVar, h10);
                    break;
                case 5:
                case 6:
                    C2431y c2431y = new C2431y();
                    iQ = w(bArr, i11, c2431y, bVar);
                    c2428v2.o(dVar, c2431y);
                    break;
                case 7:
                case 8:
                    H h11 = new H();
                    iQ = s(bArr, i11, h11, bVar);
                    c2428v2.o(dVar, h11);
                    break;
                case 9:
                case 10:
                    C2431y c2431y2 = new C2431y();
                    iQ = r(bArr, i11, c2431y2, bVar);
                    c2428v2.o(dVar, c2431y2);
                    break;
                case 11:
                    C2413f c2413f = new C2413f();
                    iQ = p(bArr, i11, c2413f, bVar);
                    c2428v2.o(dVar, c2413f);
                    break;
                case 12:
                    C2431y c2431y3 = new C2431y();
                    iQ = u(bArr, i11, c2431y3, bVar);
                    c2428v2.o(dVar, c2431y3);
                    break;
                case 13:
                    H h12 = new H();
                    iQ = v(bArr, i11, h12, bVar);
                    c2428v2.o(dVar, h12);
                    break;
                case 14:
                    C2431y c2431y4 = new C2431y();
                    iQ = w(bArr, i11, c2431y4, bVar);
                    f0.z(cVar, i13, c2431y4, dVar.f21198a, null, l0Var);
                    c2428v2.o(dVar, c2431y4);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: ".concat(String.valueOf(wireFormat$FieldType)));
            }
        } else {
            WireFormat$FieldType wireFormat$FieldType2 = WireFormat$FieldType.ENUM;
            boolean z11 = dVar.f21201d;
            Object objValueOf = null;
            if (wireFormat$FieldType != wireFormat$FieldType2) {
                int i14 = a.f21271a[wireFormat$FieldType.ordinal()];
                Q q11 = eVar.f21205c;
                switch (i14) {
                    case 1:
                        objValueOf = Double.valueOf(d(i11, bArr));
                        I10 = i11 + 8;
                        break;
                    case 2:
                        objValueOf = Float.valueOf(k(i11, bArr));
                        I10 = i11 + 4;
                        break;
                    case 3:
                    case 4:
                        I10 = I(bArr, i11, bVar);
                        objValueOf = Long.valueOf(bVar.f21273b);
                        break;
                    case 5:
                    case 6:
                        I10 = G(bArr, i11, bVar);
                        objValueOf = Integer.valueOf(bVar.f21272a);
                        break;
                    case 7:
                    case 8:
                        objValueOf = Long.valueOf(i(i11, bArr));
                        I10 = i11 + 8;
                        break;
                    case 9:
                    case 10:
                        objValueOf = Integer.valueOf(g(i11, bArr));
                        I10 = i11 + 4;
                        break;
                    case 11:
                        I10 = I(bArr, i11, bVar);
                        objValueOf = Boolean.valueOf(bVar.f21273b != 0);
                        break;
                    case 12:
                        I10 = G(bArr, i11, bVar);
                        objValueOf = Integer.valueOf(AbstractC2417j.b(bVar.f21272a));
                        break;
                    case 13:
                        I10 = I(bArr, i11, bVar);
                        objValueOf = Long.valueOf(AbstractC2417j.c(bVar.f21273b));
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        I10 = b(bArr, i11, bVar);
                        objValueOf = bVar.f21274c;
                        break;
                    case 16:
                        I10 = A(bArr, i11, bVar);
                        objValueOf = bVar.f21274c;
                        break;
                    case 17:
                        int i15 = (i13 << 3) | 4;
                        e0 e0VarA = b0.f21257c.a(q11.getClass());
                        if (z11) {
                            Object objB = e0VarA.b();
                            iK = K(objB, e0VarA, bArr, i11, i12, i15, bVar);
                            e0VarA.c(objB);
                            bVar.f21274c = objB;
                            c2428v2.a(dVar, objB);
                        } else {
                            Object objF = c2428v2.f(dVar);
                            if (objF == null) {
                                objF = e0VarA.b();
                                c2428v2.o(dVar, objF);
                            }
                            iK = K(objF, e0VarA, bArr, i11, i12, i15, bVar);
                        }
                        return iK;
                    case 18:
                        e0 e0VarA2 = b0.f21257c.a(q11.getClass());
                        if (z11) {
                            iK = n(e0VarA2, bArr, i11, i12, bVar);
                            c2428v2.a(dVar, bVar.f21274c);
                        } else {
                            Object objF2 = c2428v2.f(dVar);
                            if (objF2 == null) {
                                objF2 = e0VarA2.b();
                                c2428v2.o(dVar, objF2);
                            }
                            iK = L(objF2, e0VarA2, bArr, i11, i12, bVar);
                        }
                        return iK;
                    default:
                        I10 = i11;
                        break;
                }
            } else {
                int iG = G(bArr, i11, bVar);
                if (dVar.f21198a.a(bVar.f21272a) == null) {
                    f0.D(cVar, i13, bVar.f21272a, null, l0Var);
                    return iG;
                }
                objValueOf = Integer.valueOf(bVar.f21272a);
                I10 = iG;
            }
            if (z11) {
                c2428v2.a(dVar, objValueOf);
            } else {
                c2428v2.o(dVar, objValueOf);
            }
            iQ = I10;
        }
        return iQ;
    }

    public static int g(int i10, byte[] bArr) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public static int h(int i10, byte[] bArr, int i11, int i12, C2432z.d<?> dVar, b bVar) {
        C2431y c2431y = (C2431y) dVar;
        c2431y.c(g(i11, bArr));
        int i13 = i11 + 4;
        while (i13 < i12) {
            int iG = G(bArr, i13, bVar);
            if (i10 != bVar.f21272a) {
                break;
            }
            c2431y.c(g(iG, bArr));
            i13 = iG + 4;
        }
        return i13;
    }

    public static long i(int i10, byte[] bArr) {
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    public static int j(int i10, byte[] bArr, int i11, int i12, C2432z.d<?> dVar, b bVar) {
        H h10 = (H) dVar;
        h10.c(i(i11, bArr));
        int i13 = i11 + 8;
        while (i13 < i12) {
            int iG = G(bArr, i13, bVar);
            if (i10 != bVar.f21272a) {
                break;
            }
            h10.c(i(iG, bArr));
            i13 = iG + 8;
        }
        return i13;
    }

    public static float k(int i10, byte[] bArr) {
        return Float.intBitsToFloat(g(i10, bArr));
    }

    public static int l(int i10, byte[] bArr, int i11, int i12, C2432z.d<?> dVar, b bVar) {
        C2429w c2429w = (C2429w) dVar;
        c2429w.c(k(i11, bArr));
        int i13 = i11 + 4;
        while (i13 < i12) {
            int iG = G(bArr, i13, bVar);
            if (i10 != bVar.f21272a) {
                break;
            }
            c2429w.c(Float.intBitsToFloat(g(iG, bArr)));
            i13 = iG + 4;
        }
        return i13;
    }

    public static int m(e0<?> e0Var, int i10, byte[] bArr, int i11, int i12, C2432z.d<Object> dVar, b bVar) throws A {
        int i13 = (i10 & (-8)) | 4;
        Object objB = e0Var.b();
        int iK = K(objB, e0Var, bArr, i11, i12, i13, bVar);
        e0Var.c(objB);
        bVar.f21274c = objB;
        dVar.add(objB);
        while (iK < i12) {
            int iG = G(bArr, iK, bVar);
            if (i10 != bVar.f21272a) {
                break;
            }
            Object objB2 = e0Var.b();
            int iK2 = K(objB2, e0Var, bArr, iG, i12, i13, bVar);
            e0Var.c(objB2);
            bVar.f21274c = objB2;
            dVar.add(objB2);
            iK = iK2;
        }
        return iK;
    }

    public static <T> int n(e0<T> e0Var, byte[] bArr, int i10, int i11, b bVar) throws A {
        T tB = e0Var.b();
        int iL = L(tB, e0Var, bArr, i10, i11, bVar);
        e0Var.c(tB);
        bVar.f21274c = tB;
        return iL;
    }

    public static int o(e0<?> e0Var, int i10, byte[] bArr, int i11, int i12, C2432z.d<?> dVar, b bVar) throws A {
        int iN = n(e0Var, bArr, i11, i12, bVar);
        dVar.add(bVar.f21274c);
        while (iN < i12) {
            int iG = G(bArr, iN, bVar);
            if (i10 != bVar.f21272a) {
                break;
            }
            iN = n(e0Var, bArr, iG, i12, bVar);
            dVar.add(bVar.f21274c);
        }
        return iN;
    }

    public static int p(byte[] bArr, int i10, C2432z.d<?> dVar, b bVar) throws A {
        C2413f c2413f = (C2413f) dVar;
        int iG = G(bArr, i10, bVar);
        int i11 = bVar.f21272a + iG;
        while (iG < i11) {
            iG = I(bArr, iG, bVar);
            c2413f.c(bVar.f21273b != 0);
        }
        if (iG == i11) {
            return iG;
        }
        throw A.g();
    }

    public static int q(byte[] bArr, int i10, C2432z.d<?> dVar, b bVar) throws A {
        C2421n c2421n = (C2421n) dVar;
        int iG = G(bArr, i10, bVar);
        int i11 = bVar.f21272a;
        int i12 = iG + i11;
        if (i12 > bArr.length) {
            throw A.g();
        }
        int i13 = (i11 / 8) + c2421n.f21360c;
        double[] dArr = c2421n.f21359b;
        if (i13 > dArr.length) {
            if (dArr.length == 0) {
                c2421n.f21359b = new double[Math.max(i13, 10)];
            } else {
                int length = dArr.length;
                while (length < i13) {
                    length = android.support.v4.media.session.c.a(length, 3, 2, 1, 10);
                }
                c2421n.f21359b = Arrays.copyOf(c2421n.f21359b, length);
            }
        }
        while (iG < i12) {
            c2421n.c(Double.longBitsToDouble(i(iG, bArr)));
            iG += 8;
        }
        if (iG == i12) {
            return iG;
        }
        throw A.g();
    }

    public static int r(byte[] bArr, int i10, C2432z.d<?> dVar, b bVar) throws A {
        C2431y c2431y = (C2431y) dVar;
        int iG = G(bArr, i10, bVar);
        int i11 = bVar.f21272a;
        int i12 = iG + i11;
        if (i12 > bArr.length) {
            throw A.g();
        }
        int i13 = (i11 / 4) + c2431y.f21405c;
        int[] iArr = c2431y.f21404b;
        if (i13 > iArr.length) {
            if (iArr.length == 0) {
                c2431y.f21404b = new int[Math.max(i13, 10)];
            } else {
                int length = iArr.length;
                while (length < i13) {
                    length = android.support.v4.media.session.c.a(length, 3, 2, 1, 10);
                }
                c2431y.f21404b = Arrays.copyOf(c2431y.f21404b, length);
            }
        }
        while (iG < i12) {
            c2431y.c(g(iG, bArr));
            iG += 4;
        }
        if (iG == i12) {
            return iG;
        }
        throw A.g();
    }

    public static int s(byte[] bArr, int i10, C2432z.d<?> dVar, b bVar) throws A {
        H h10 = (H) dVar;
        int iG = G(bArr, i10, bVar);
        int i11 = bVar.f21272a;
        int i12 = iG + i11;
        if (i12 > bArr.length) {
            throw A.g();
        }
        int i13 = (i11 / 8) + h10.f21209c;
        long[] jArr = h10.f21208b;
        if (i13 > jArr.length) {
            if (jArr.length == 0) {
                h10.f21208b = new long[Math.max(i13, 10)];
            } else {
                int length = jArr.length;
                while (length < i13) {
                    length = android.support.v4.media.session.c.a(length, 3, 2, 1, 10);
                }
                h10.f21208b = Arrays.copyOf(h10.f21208b, length);
            }
        }
        while (iG < i12) {
            h10.c(i(iG, bArr));
            iG += 8;
        }
        if (iG == i12) {
            return iG;
        }
        throw A.g();
    }

    public static int t(byte[] bArr, int i10, C2432z.d<?> dVar, b bVar) throws A {
        C2429w c2429w = (C2429w) dVar;
        int iG = G(bArr, i10, bVar);
        int i11 = bVar.f21272a;
        int i12 = iG + i11;
        if (i12 > bArr.length) {
            throw A.g();
        }
        int i13 = (i11 / 4) + c2429w.f21401c;
        float[] fArr = c2429w.f21400b;
        if (i13 > fArr.length) {
            if (fArr.length == 0) {
                c2429w.f21400b = new float[Math.max(i13, 10)];
            } else {
                int length = fArr.length;
                while (length < i13) {
                    length = android.support.v4.media.session.c.a(length, 3, 2, 1, 10);
                }
                c2429w.f21400b = Arrays.copyOf(c2429w.f21400b, length);
            }
        }
        while (iG < i12) {
            c2429w.c(Float.intBitsToFloat(g(iG, bArr)));
            iG += 4;
        }
        if (iG == i12) {
            return iG;
        }
        throw A.g();
    }

    public static int u(byte[] bArr, int i10, C2432z.d<?> dVar, b bVar) throws A {
        C2431y c2431y = (C2431y) dVar;
        int iG = G(bArr, i10, bVar);
        int i11 = bVar.f21272a + iG;
        while (iG < i11) {
            iG = G(bArr, iG, bVar);
            c2431y.c(AbstractC2417j.b(bVar.f21272a));
        }
        if (iG == i11) {
            return iG;
        }
        throw A.g();
    }

    public static int v(byte[] bArr, int i10, C2432z.d<?> dVar, b bVar) throws A {
        H h10 = (H) dVar;
        int iG = G(bArr, i10, bVar);
        int i11 = bVar.f21272a + iG;
        while (iG < i11) {
            iG = I(bArr, iG, bVar);
            h10.c(AbstractC2417j.c(bVar.f21273b));
        }
        if (iG == i11) {
            return iG;
        }
        throw A.g();
    }

    public static int w(byte[] bArr, int i10, C2432z.d<?> dVar, b bVar) throws A {
        C2431y c2431y = (C2431y) dVar;
        int iG = G(bArr, i10, bVar);
        int i11 = bVar.f21272a + iG;
        while (iG < i11) {
            iG = G(bArr, iG, bVar);
            c2431y.c(bVar.f21272a);
        }
        if (iG == i11) {
            return iG;
        }
        throw A.g();
    }

    public static int x(byte[] bArr, int i10, C2432z.d<?> dVar, b bVar) throws A {
        H h10 = (H) dVar;
        int iG = G(bArr, i10, bVar);
        int i11 = bVar.f21272a + iG;
        while (iG < i11) {
            iG = I(bArr, iG, bVar);
            h10.c(bVar.f21273b);
        }
        if (iG == i11) {
            return iG;
        }
        throw A.g();
    }

    public static int y(int i10, byte[] bArr, int i11, int i12, C2432z.d<?> dVar, b bVar) {
        C2431y c2431y = (C2431y) dVar;
        int iG = G(bArr, i11, bVar);
        c2431y.c(AbstractC2417j.b(bVar.f21272a));
        while (iG < i12) {
            int iG2 = G(bArr, iG, bVar);
            if (i10 != bVar.f21272a) {
                break;
            }
            iG = G(bArr, iG2, bVar);
            c2431y.c(AbstractC2417j.b(bVar.f21272a));
        }
        return iG;
    }

    public static int z(int i10, byte[] bArr, int i11, int i12, C2432z.d<?> dVar, b bVar) {
        H h10 = (H) dVar;
        int I10 = I(bArr, i11, bVar);
        h10.c(AbstractC2417j.c(bVar.f21273b));
        while (I10 < i12) {
            int iG = G(bArr, I10, bVar);
            if (i10 != bVar.f21272a) {
                break;
            }
            I10 = I(bArr, iG, bVar);
            h10.c(AbstractC2417j.c(bVar.f21273b));
        }
        return I10;
    }
}
