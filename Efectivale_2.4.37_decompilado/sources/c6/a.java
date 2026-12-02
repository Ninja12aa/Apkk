package c6;

import okio.e;
import okio.m0;
import okio.t0;
import okio.z0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a */
    private static final byte[] f5737a = z0.a("0123456789abcdef");

    /* renamed from: b */
    private static final long[] f5738b = {-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};

    public static final long b(okio.e eVar, okio.f fVar, long j6, long j7, int i6, int i7) {
        t0 t0Var;
        int i8;
        long j8 = j6;
        long j9 = j7;
        s5.h.f(eVar, "<this>");
        s5.h.f(fVar, "bytes");
        long j10 = i7;
        okio.b.b(fVar.z(), i6, j10);
        if (i7 > 0) {
            long j11 = 0;
            if (j8 >= 0) {
                if (j8 <= j9) {
                    if (j9 > eVar.size()) {
                        j9 = eVar.size();
                    }
                    long j12 = -1;
                    if (j8 == j9 || (t0Var = eVar.f14166b) == null) {
                        return -1L;
                    }
                    if (eVar.size() - j8 < j8) {
                        j11 = eVar.size();
                        while (j11 > j8) {
                            t0Var = t0Var.f14252g;
                            s5.h.c(t0Var);
                            j11 -= t0Var.f14248c - t0Var.f14247b;
                            j12 = j12;
                        }
                        long j13 = j12;
                        byte[] n6 = fVar.n();
                        byte b7 = n6[i6];
                        long min = Math.min(j9, (eVar.size() - j10) + 1);
                        while (j11 < min) {
                            byte[] bArr = t0Var.f14246a;
                            int min2 = (int) Math.min(t0Var.f14248c, (t0Var.f14247b + min) - j11);
                            i8 = (int) ((t0Var.f14247b + j8) - j11);
                            while (i8 < min2) {
                                if (bArr[i8] != b7 || !f(t0Var, i8 + 1, n6, i6 + 1, i7)) {
                                    i8++;
                                }
                            }
                            j11 += t0Var.f14248c - t0Var.f14247b;
                            t0Var = t0Var.f14251f;
                            s5.h.c(t0Var);
                            j8 = j11;
                        }
                        return j13;
                    }
                    while (true) {
                        long j14 = (t0Var.f14248c - t0Var.f14247b) + j11;
                        if (j14 > j8) {
                            break;
                        }
                        t0Var = t0Var.f14251f;
                        s5.h.c(t0Var);
                        j11 = j14;
                    }
                    byte[] n7 = fVar.n();
                    byte b8 = n7[i6];
                    long min3 = Math.min(j9, (eVar.size() - j10) + 1);
                    while (j11 < min3) {
                        byte[] bArr2 = t0Var.f14246a;
                        int min4 = (int) Math.min(t0Var.f14248c, (t0Var.f14247b + min3) - j11);
                        i8 = (int) ((t0Var.f14247b + j8) - j11);
                        while (i8 < min4) {
                            if (bArr2[i8] != b8 || !f(t0Var, i8 + 1, n7, i6 + 1, i7)) {
                                i8++;
                            }
                        }
                        j11 += t0Var.f14248c - t0Var.f14247b;
                        t0Var = t0Var.f14251f;
                        s5.h.c(t0Var);
                        j8 = j11;
                    }
                    return -1L;
                    return (i8 - t0Var.f14247b) + j11;
                }
                throw new IllegalArgumentException(("fromIndex > toIndex: " + j8 + " > " + j9).toString());
            }
            throw new IllegalArgumentException(("fromIndex < 0: " + j8).toString());
        }
        throw new IllegalArgumentException("byteCount == 0");
    }

    public static final e.a c(okio.e eVar, e.a aVar) {
        s5.h.f(eVar, "<this>");
        s5.h.f(aVar, "unsafeCursor");
        e.a g6 = okio.b.g(aVar);
        if (g6.f14168b == null) {
            g6.f14168b = eVar;
            g6.f14169e = true;
            return g6;
        }
        throw new IllegalStateException("already attached to a buffer");
    }

    public static final int d(long j6) {
        int i6;
        int numberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j6)) * 10) >>> 5;
        if (j6 > f5738b[numberOfLeadingZeros]) {
            i6 = 1;
        } else {
            i6 = 0;
        }
        return numberOfLeadingZeros + i6;
    }

    public static final byte[] e() {
        return f5737a;
    }

    public static final boolean f(t0 t0Var, int i6, byte[] bArr, int i7, int i8) {
        s5.h.f(t0Var, "segment");
        s5.h.f(bArr, "bytes");
        int i9 = t0Var.f14248c;
        byte[] bArr2 = t0Var.f14246a;
        while (i7 < i8) {
            if (i6 == i9) {
                t0Var = t0Var.f14251f;
                s5.h.c(t0Var);
                byte[] bArr3 = t0Var.f14246a;
                bArr2 = bArr3;
                i6 = t0Var.f14247b;
                i9 = t0Var.f14248c;
            }
            if (bArr2[i6] != bArr[i7]) {
                return false;
            }
            i6++;
            i7++;
        }
        return true;
    }

    public static final String g(okio.e eVar, long j6) {
        s5.h.f(eVar, "<this>");
        if (j6 > 0) {
            long j7 = j6 - 1;
            if (eVar.R(j7) == 13) {
                String f6 = eVar.f(j7);
                eVar.skip(2L);
                return f6;
            }
        }
        String f7 = eVar.f(j6);
        eVar.skip(1L);
        return f7;
    }

    public static final int h(okio.e eVar, m0 m0Var, boolean z6) {
        int i6;
        int i7;
        boolean z7;
        t0 t0Var;
        int i8;
        int i9;
        s5.h.f(eVar, "<this>");
        s5.h.f(m0Var, "options");
        t0 t0Var2 = eVar.f14166b;
        if (t0Var2 == null) {
            if (z6) {
                return -2;
            }
            return -1;
        }
        byte[] bArr = t0Var2.f14246a;
        int i10 = t0Var2.f14247b;
        int i11 = t0Var2.f14248c;
        int[] g6 = m0Var.g();
        t0 t0Var3 = t0Var2;
        int i12 = -1;
        int i13 = 0;
        loop0: while (true) {
            int i14 = i13 + 1;
            int i15 = g6[i13];
            int i16 = i13 + 2;
            int i17 = g6[i14];
            if (i17 != -1) {
                i12 = i17;
            }
            if (t0Var3 == null) {
                break;
            }
            if (i15 < 0) {
                int i18 = i16 + (i15 * (-1));
                while (true) {
                    int i19 = i10 + 1;
                    int i20 = i16 + 1;
                    if ((bArr[i10] & 255) != g6[i16]) {
                        break loop0;
                    }
                    if (i20 == i18) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (i19 == i11) {
                        s5.h.c(t0Var3);
                        t0 t0Var4 = t0Var3.f14251f;
                        s5.h.c(t0Var4);
                        i9 = t0Var4.f14247b;
                        byte[] bArr2 = t0Var4.f14246a;
                        i8 = t0Var4.f14248c;
                        if (t0Var4 == t0Var2) {
                            if (!z7) {
                                break loop0;
                            }
                            bArr = bArr2;
                            t0Var = null;
                        } else {
                            t0Var = t0Var4;
                            bArr = bArr2;
                        }
                    } else {
                        t0Var = t0Var3;
                        i8 = i11;
                        i9 = i19;
                    }
                    if (z7) {
                        i7 = g6[i20];
                        i6 = i9;
                        i11 = i8;
                        t0Var3 = t0Var;
                        break;
                    }
                    i10 = i9;
                    i11 = i8;
                    t0Var3 = t0Var;
                    i16 = i20;
                }
            } else {
                i6 = i10 + 1;
                int i21 = bArr[i10] & 255;
                int i22 = i16 + i15;
                while (i16 != i22) {
                    if (i21 == g6[i16]) {
                        i7 = g6[i16 + i15];
                        if (i6 == i11) {
                            t0Var3 = t0Var3.f14251f;
                            s5.h.c(t0Var3);
                            i6 = t0Var3.f14247b;
                            bArr = t0Var3.f14246a;
                            i11 = t0Var3.f14248c;
                            if (t0Var3 == t0Var2) {
                                t0Var3 = null;
                            }
                        }
                        if (i7 >= 0) {
                            return i7;
                        }
                        i13 = -i7;
                        i10 = i6;
                    } else {
                        i16++;
                    }
                }
                break loop0;
            }
        }
        if (z6) {
            return -2;
        }
        return i12;
    }

    public static /* synthetic */ int i(okio.e eVar, m0 m0Var, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        return h(eVar, m0Var, z6);
    }
}
