package o1;

import S0.f0;
import a1.K;
import j1.C0856a;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.utils.StringUtils;
import u7.AbstractC1330t;
import v0.AbstractC1341D;
import v0.C1340C;
import v0.InterfaceC1339B;
import x4.AbstractC1451L;
import x4.C1447H;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class i extends android.support.v4.media.session.b {

    /* renamed from: f, reason: collision with root package name */
    public static final f0 f14523f = new f0(28);

    /* renamed from: e, reason: collision with root package name */
    public final g f14524e;

    public i(g gVar) {
        this.f14524e = gVar;
    }

    public static C1023a F(C1521p c1521p, int i9, int i10) {
        int X6;
        String concat;
        int x8 = c1521p.x();
        Charset U8 = U(x8);
        int i11 = i9 - 1;
        byte[] bArr = new byte[i11];
        c1521p.i(bArr, 0, i11);
        if (i10 == 2) {
            concat = "image/" + s8.k.v(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(concat)) {
                concat = "image/jpeg";
            }
            X6 = 2;
        } else {
            X6 = X(bArr, 0);
            String v9 = s8.k.v(new String(bArr, 0, X6, StandardCharsets.ISO_8859_1));
            concat = v9.indexOf(47) == -1 ? "image/".concat(v9) : v9;
        }
        int i12 = bArr[X6 + 1] & ForkServer.ERROR;
        int i13 = X6 + 2;
        int W7 = W(bArr, i13, x8);
        String str = new String(bArr, i13, W7 - i13, U8);
        int T2 = T(x8) + W7;
        return new C1023a(i12, concat, str, i11 <= T2 ? AbstractC1527v.f17732b : Arrays.copyOfRange(bArr, T2, i11));
    }

    public static C1025c G(C1521p c1521p, int i9, int i10, boolean z8, int i11, g gVar) {
        int i12 = c1521p.f17718b;
        int X6 = X(c1521p.f17717a, i12);
        String str = new String(c1521p.f17717a, i12, X6 - i12, StandardCharsets.ISO_8859_1);
        c1521p.J(X6 + 1);
        int k2 = c1521p.k();
        int k8 = c1521p.k();
        long z9 = c1521p.z();
        if (z9 == 4294967295L) {
            z9 = -1;
        }
        long z10 = c1521p.z();
        long j9 = z10 == 4294967295L ? -1L : z10;
        ArrayList arrayList = new ArrayList();
        int i13 = i12 + i9;
        while (c1521p.f17718b < i13) {
            j J8 = J(i10, c1521p, z8, i11, gVar);
            if (J8 != null) {
                arrayList.add(J8);
            }
        }
        return new C1025c(str, k2, k8, z9, j9, (j[]) arrayList.toArray(new j[0]));
    }

    public static C1026d H(C1521p c1521p, int i9, int i10, boolean z8, int i11, g gVar) {
        int i12 = c1521p.f17718b;
        int X6 = X(c1521p.f17717a, i12);
        String str = new String(c1521p.f17717a, i12, X6 - i12, StandardCharsets.ISO_8859_1);
        c1521p.J(X6 + 1);
        int x8 = c1521p.x();
        boolean z9 = (x8 & 2) != 0;
        boolean z10 = (x8 & 1) != 0;
        int x9 = c1521p.x();
        String[] strArr = new String[x9];
        for (int i13 = 0; i13 < x9; i13++) {
            int i14 = c1521p.f17718b;
            int X8 = X(c1521p.f17717a, i14);
            strArr[i13] = new String(c1521p.f17717a, i14, X8 - i14, StandardCharsets.ISO_8859_1);
            c1521p.J(X8 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i15 = i12 + i9;
        while (c1521p.f17718b < i15) {
            j J8 = J(i10, c1521p, z8, i11, gVar);
            if (J8 != null) {
                arrayList.add(J8);
            }
        }
        return new C1026d(str, z9, z10, strArr, (j[]) arrayList.toArray(new j[0]));
    }

    public static C1027e I(int i9, C1521p c1521p) {
        if (i9 < 4) {
            return null;
        }
        int x8 = c1521p.x();
        Charset U8 = U(x8);
        byte[] bArr = new byte[3];
        c1521p.i(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i10 = i9 - 4;
        byte[] bArr2 = new byte[i10];
        c1521p.i(bArr2, 0, i10);
        int W7 = W(bArr2, 0, x8);
        String str2 = new String(bArr2, 0, W7, U8);
        int T2 = T(x8) + W7;
        return new C1027e(str, str2, N(bArr2, T2, W(bArr2, T2, x8), U8));
    }

    /* JADX WARN: Code restructure failed: missing block: B:157:0x01a8, code lost:
    
        if (r5 == 67) goto L144;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0247  */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [o1.j] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20, types: [y0.p] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static j J(int i9, C1521p c1521p, boolean z8, int i10, g gVar) {
        int B8;
        int i11;
        ?? r12;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i12;
        int i13;
        int i14;
        Throwable th;
        C1521p c1521p2;
        int i15;
        C1521p c1521p3;
        ?? r122;
        C1521p c1521p4;
        InterfaceC1339B c1024b;
        int i16 = i9;
        int x8 = c1521p.x();
        int x9 = c1521p.x();
        int x10 = c1521p.x();
        int x11 = i16 >= 3 ? c1521p.x() : 0;
        if (i16 == 4) {
            B8 = c1521p.B();
            if (!z8) {
                B8 = (((B8 >> 24) & 255) << 21) | (B8 & 255) | (((B8 >> 8) & 255) << 7) | (((B8 >> 16) & 255) << 14);
            }
        } else {
            B8 = i16 == 3 ? c1521p.B() : c1521p.A();
        }
        int i17 = B8;
        int D8 = i16 >= 3 ? c1521p.D() : 0;
        if (x8 == 0 && x9 == 0 && x10 == 0 && x11 == 0 && i17 == 0 && D8 == 0) {
            c1521p.J(c1521p.f17719c);
            return null;
        }
        int i18 = c1521p.f17718b + i17;
        if (i18 > c1521p.f17719c) {
            AbstractC1506a.A("Id3Decoder", "Frame size exceeds remaining tag data");
            c1521p.J(c1521p.f17719c);
            return null;
        }
        if (gVar != null) {
            boolean b9 = gVar.b(i16, x8, x9, x10, x11);
            i16 = i16;
            r12 = x8;
            i11 = x9;
            if (!b9) {
                c1521p.J(i18);
                return null;
            }
        } else {
            i11 = x9;
            r12 = x8;
        }
        if (i16 == 3) {
            z9 = (D8 & 128) != 0;
            z12 = (D8 & 64) != 0;
            z13 = false;
            z11 = (D8 & 32) != 0;
            z10 = z9;
        } else if (i16 == 4) {
            boolean z14 = (D8 & 64) != 0;
            boolean z15 = (D8 & 8) != 0;
            z12 = (D8 & 4) != 0;
            z13 = (D8 & 2) != 0;
            z10 = (D8 & 1) != 0;
            boolean z16 = z15;
            z11 = z14;
            z9 = z16;
        } else {
            z9 = false;
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = false;
        }
        if (z9 || z12) {
            AbstractC1506a.A("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            c1521p.J(i18);
            return null;
        }
        if (z11) {
            i17--;
            c1521p.K(1);
        }
        if (z10) {
            i17 -= 4;
            c1521p.K(4);
        }
        if (z13) {
            i17 = Y(i17, c1521p);
        }
        try {
            try {
            } catch (Throwable th2) {
                th = th2;
                c1521p2 = c1521p;
            }
        } catch (Exception e9) {
            e = e9;
            i12 = i11;
            i13 = x10;
            i14 = x11;
            i11 = i17;
            th = null;
            i15 = r12;
            c1521p3 = c1521p;
            c1521p3.J(i18);
            r122 = th;
            if (r122 == 0) {
            }
            return r122;
        } catch (OutOfMemoryError e10) {
            e = e10;
            i12 = i11;
            i13 = x10;
            i14 = x11;
            i11 = i17;
            th = null;
            i15 = r12;
            c1521p3 = c1521p;
            c1521p3.J(i18);
            r122 = th;
            if (r122 == 0) {
            }
            return r122;
        }
        if (r12 == 84 && i11 == 88 && x10 == 88 && (i16 == 2 || x11 == 88)) {
            c1024b = Q(i17, c1521p);
        } else if (r12 == 84) {
            c1024b = O(i17, V(i16, r12, i11, x10, x11), c1521p);
        } else if (r12 == 87 && i11 == 88 && x10 == 88 && (i16 == 2 || x11 == 88)) {
            c1024b = S(i17, c1521p);
        } else if (r12 == 87) {
            c1024b = R(i17, V(i16, r12, i11, x10, x11), c1521p);
        } else {
            if (r12 != 80 || i11 != 82 || x10 != 73 || x11 != 86) {
                th = null;
                try {
                } catch (Exception e11) {
                    e = e11;
                    i12 = i11;
                    i13 = x10;
                    i14 = x11;
                    i11 = i17;
                    i15 = r12;
                    c1521p3 = c1521p;
                    c1521p3.J(i18);
                    r122 = th;
                    if (r122 == 0) {
                    }
                    return r122;
                } catch (OutOfMemoryError e12) {
                    e = e12;
                    i12 = i11;
                    i13 = x10;
                    i14 = x11;
                    i11 = i17;
                    i15 = r12;
                    c1521p3 = c1521p;
                    c1521p3.J(i18);
                    r122 = th;
                    if (r122 == 0) {
                    }
                    return r122;
                }
                if (r12 != 71 || i11 != 69 || x10 != 79 || (x11 != 66 && i16 != 2)) {
                    if (i16 == 2) {
                        if (r12 == 80 && i11 == 73 && x10 == 67) {
                            c1024b = F(c1521p, i17, i16);
                        }
                        if (r12 != 67 && i11 == 79 && x10 == 77 && (x11 == 77 || i16 == 2)) {
                            c1024b = I(i17, c1521p);
                        } else if (r12 != 67 && i11 == 72 && x10 == 65 && x11 == 80) {
                            i12 = i11;
                            i13 = x10;
                            i14 = x11;
                            i11 = i17;
                            i15 = r12;
                            try {
                                c1024b = G(c1521p, i11, i16, z8, i10, gVar);
                                i16 = i9;
                                r12 = c1521p;
                            } catch (Exception e13) {
                                e = e13;
                                i16 = i9;
                                c1521p3 = c1521p;
                                c1521p3.J(i18);
                                r122 = th;
                                if (r122 == 0) {
                                }
                                return r122;
                            } catch (OutOfMemoryError e14) {
                                e = e14;
                                i16 = i9;
                                c1521p3 = c1521p;
                                c1521p3.J(i18);
                                r122 = th;
                                if (r122 == 0) {
                                }
                                return r122;
                            } catch (Throwable th3) {
                                th = th3;
                                c1521p2 = c1521p;
                                c1521p2.J(i18);
                                throw th;
                            }
                        } else {
                            i12 = i11;
                            i13 = x10;
                            i14 = x11;
                            i11 = i17;
                            i15 = r12;
                            try {
                                if (i15 != 67 && i12 == 84 && i13 == 79 && i14 == 67) {
                                    i16 = i9;
                                    C1521p c1521p5 = c1521p;
                                    c1024b = H(c1521p5, i11, i16, z8, i10, gVar);
                                    r12 = c1521p5;
                                } else {
                                    i16 = i9;
                                    c1521p4 = c1521p;
                                    if (i15 != 77 && i12 == 76 && i13 == 76 && i14 == 84) {
                                        c1024b = L(i11, c1521p4);
                                        r12 = c1521p4;
                                    } else {
                                        String V4 = V(i16, i15, i12, i13, i14);
                                        byte[] bArr = new byte[i11];
                                        c1521p4.i(bArr, 0, i11);
                                        c1024b = new C1024b(V4, bArr);
                                        r12 = c1521p4;
                                    }
                                }
                            } catch (Exception e15) {
                                e = e15;
                                c1521p3 = r12;
                                c1521p3.J(i18);
                                r122 = th;
                                if (r122 == 0) {
                                }
                                return r122;
                            } catch (OutOfMemoryError e16) {
                                e = e16;
                                c1521p3 = r12;
                                c1521p3.J(i18);
                                r122 = th;
                                if (r122 == 0) {
                                }
                                return r122;
                            } catch (Throwable th4) {
                                th = th4;
                                c1521p2 = r12;
                                c1521p2.J(i18);
                                throw th;
                            }
                        }
                    } else {
                        if (r12 == 65) {
                            if (i11 == 80) {
                                if (x10 == 73) {
                                }
                            }
                        }
                        if (r12 != 67) {
                        }
                        if (r12 != 67) {
                        }
                        i12 = i11;
                        i13 = x10;
                        i14 = x11;
                        i11 = i17;
                        i15 = r12;
                        if (i15 != 67) {
                        }
                        i16 = i9;
                        c1521p4 = c1521p;
                        if (i15 != 77) {
                        }
                        String V42 = V(i16, i15, i12, i13, i14);
                        byte[] bArr2 = new byte[i11];
                        c1521p4.i(bArr2, 0, i11);
                        c1024b = new C1024b(V42, bArr2);
                        r12 = c1521p4;
                    }
                    r12.J(i18);
                    r122 = c1024b;
                    e = th;
                    if (r122 == 0) {
                        AbstractC1506a.B("Id3Decoder", "Failed to decode frame: id=" + V(i16, i15, i12, i13, i14) + ", frameSize=" + i11, e);
                    }
                    return r122;
                }
                c1024b = K(i17, c1521p);
                i12 = i11;
                i13 = x10;
                i14 = x11;
                i11 = i17;
                i15 = r12;
                r12 = c1521p;
                r12.J(i18);
                r122 = c1024b;
                e = th;
                if (r122 == 0) {
                }
                return r122;
            }
            c1024b = M(i17, c1521p);
        }
        i12 = i11;
        i13 = x10;
        i14 = x11;
        i11 = i17;
        th = null;
        i15 = r12;
        r12 = c1521p;
        r12.J(i18);
        r122 = c1024b;
        e = th;
        if (r122 == 0) {
        }
        return r122;
    }

    public static C1028f K(int i9, C1521p c1521p) {
        int x8 = c1521p.x();
        Charset U8 = U(x8);
        int i10 = i9 - 1;
        byte[] bArr = new byte[i10];
        c1521p.i(bArr, 0, i10);
        int X6 = X(bArr, 0);
        String n2 = AbstractC1341D.n(new String(bArr, 0, X6, StandardCharsets.ISO_8859_1));
        int i11 = X6 + 1;
        int W7 = W(bArr, i11, x8);
        String N8 = N(bArr, i11, W7, U8);
        int T2 = T(x8) + W7;
        int W8 = W(bArr, T2, x8);
        String N9 = N(bArr, T2, W8, U8);
        int T4 = T(x8) + W8;
        return new C1028f(n2, N8, N9, i10 <= T4 ? AbstractC1527v.f17732b : Arrays.copyOfRange(bArr, T4, i10));
    }

    public static m L(int i9, C1521p c1521p) {
        int D8 = c1521p.D();
        int A8 = c1521p.A();
        int A9 = c1521p.A();
        int x8 = c1521p.x();
        int x9 = c1521p.x();
        K k2 = new K();
        k2.o(c1521p);
        int i10 = ((i9 - 10) * 8) / (x8 + x9);
        int[] iArr = new int[i10];
        int[] iArr2 = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = k2.i(x8);
            int i13 = k2.i(x9);
            iArr[i11] = i12;
            iArr2[i11] = i13;
        }
        return new m(D8, A8, A9, iArr, iArr2);
    }

    public static n M(int i9, C1521p c1521p) {
        byte[] bArr = new byte[i9];
        c1521p.i(bArr, 0, i9);
        int X6 = X(bArr, 0);
        String str = new String(bArr, 0, X6, StandardCharsets.ISO_8859_1);
        int i10 = X6 + 1;
        return new n(str, i9 <= i10 ? AbstractC1527v.f17732b : Arrays.copyOfRange(bArr, i10, i9));
    }

    public static String N(byte[] bArr, int i9, int i10, Charset charset) {
        return (i10 <= i9 || i10 > bArr.length) ? StringUtils.EMPTY : new String(bArr, i9, i10 - i9, charset);
    }

    public static o O(int i9, String str, C1521p c1521p) {
        if (i9 < 1) {
            return null;
        }
        int x8 = c1521p.x();
        int i10 = i9 - 1;
        byte[] bArr = new byte[i10];
        c1521p.i(bArr, 0, i10);
        return new o(str, null, P(bArr, x8, 0));
    }

    public static i0 P(byte[] bArr, int i9, int i10) {
        if (i10 >= bArr.length) {
            return AbstractC1451L.H(StringUtils.EMPTY);
        }
        C1447H C8 = AbstractC1451L.C();
        int W7 = W(bArr, i10, i9);
        while (i10 < W7) {
            C8.a(new String(bArr, i10, W7 - i10, U(i9)));
            i10 = T(i9) + W7;
            W7 = W(bArr, i10, i9);
        }
        i0 f9 = C8.f();
        return f9.isEmpty() ? AbstractC1451L.H(StringUtils.EMPTY) : f9;
    }

    public static o Q(int i9, C1521p c1521p) {
        if (i9 < 1) {
            return null;
        }
        int x8 = c1521p.x();
        int i10 = i9 - 1;
        byte[] bArr = new byte[i10];
        c1521p.i(bArr, 0, i10);
        int W7 = W(bArr, 0, x8);
        return new o("TXXX", new String(bArr, 0, W7, U(x8)), P(bArr, x8, T(x8) + W7));
    }

    public static p R(int i9, String str, C1521p c1521p) {
        byte[] bArr = new byte[i9];
        c1521p.i(bArr, 0, i9);
        return new p(str, null, new String(bArr, 0, X(bArr, 0), StandardCharsets.ISO_8859_1));
    }

    public static p S(int i9, C1521p c1521p) {
        if (i9 < 1) {
            return null;
        }
        int x8 = c1521p.x();
        int i10 = i9 - 1;
        byte[] bArr = new byte[i10];
        c1521p.i(bArr, 0, i10);
        int W7 = W(bArr, 0, x8);
        String str = new String(bArr, 0, W7, U(x8));
        int T2 = T(x8) + W7;
        return new p("WXXX", str, N(bArr, T2, X(bArr, T2), StandardCharsets.ISO_8859_1));
    }

    public static int T(int i9) {
        return (i9 == 0 || i9 == 3) ? 1 : 2;
    }

    public static Charset U(int i9) {
        return i9 != 1 ? i9 != 2 ? i9 != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8 : StandardCharsets.UTF_16BE : StandardCharsets.UTF_16;
    }

    public static String V(int i9, int i10, int i11, int i12, int i13) {
        return i9 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
    }

    public static int W(byte[] bArr, int i9, int i10) {
        int X6 = X(bArr, i9);
        if (i10 == 0 || i10 == 3) {
            return X6;
        }
        while (X6 < bArr.length - 1) {
            if ((X6 - i9) % 2 == 0 && bArr[X6 + 1] == 0) {
                return X6;
            }
            X6 = X(bArr, X6 + 1);
        }
        return bArr.length;
    }

    public static int X(byte[] bArr, int i9) {
        while (i9 < bArr.length) {
            if (bArr[i9] == 0) {
                return i9;
            }
            i9++;
        }
        return bArr.length;
    }

    public static int Y(int i9, C1521p c1521p) {
        byte[] bArr = c1521p.f17717a;
        int i10 = c1521p.f17718b;
        int i11 = i10;
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= i10 + i9) {
                return i9;
            }
            if ((bArr[i11] & ForkServer.ERROR) == 255 && bArr[i12] == 0) {
                System.arraycopy(bArr, i11 + 2, bArr, i12, (i9 - (i11 - i10)) - 2);
                i9--;
            }
            i11 = i12;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0077, code lost:
    
        if ((r10 & 1) != 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007a, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0087, code lost:
    
        if ((r10 & 128) != 0) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean Z(C1521p c1521p, int i9, int i10, boolean z8) {
        int A8;
        long A9;
        int i11;
        int i12;
        int i13 = c1521p.f17718b;
        while (true) {
            try {
                boolean z9 = true;
                if (c1521p.a() < i10) {
                    c1521p.J(i13);
                    return true;
                }
                if (i9 >= 3) {
                    A8 = c1521p.k();
                    A9 = c1521p.z();
                    i11 = c1521p.D();
                } else {
                    A8 = c1521p.A();
                    A9 = c1521p.A();
                    i11 = 0;
                }
                if (A8 == 0 && A9 == 0 && i11 == 0) {
                    c1521p.J(i13);
                    return true;
                }
                if (i9 == 4 && !z8) {
                    if ((8421504 & A9) != 0) {
                        c1521p.J(i13);
                        return false;
                    }
                    A9 = (((A9 >> 24) & 255) << 21) | (A9 & 255) | (((A9 >> 8) & 255) << 7) | (((A9 >> 16) & 255) << 14);
                }
                if (i9 == 4) {
                    i12 = (i11 & 64) != 0 ? 1 : 0;
                } else {
                    if (i9 == 3) {
                        i12 = (i11 & 32) != 0 ? 1 : 0;
                    } else {
                        i12 = 0;
                        z9 = false;
                    }
                    if (z9) {
                        i12 += 4;
                    }
                    if (A9 < i12) {
                        c1521p.J(i13);
                        return false;
                    }
                    if (c1521p.a() < A9) {
                        c1521p.J(i13);
                        return false;
                    }
                    c1521p.K((int) A9);
                }
            } catch (Throwable th) {
                c1521p.J(i13);
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1340C E(byte[] bArr, int i9) {
        h hVar;
        ArrayList arrayList = new ArrayList();
        C1521p c1521p = new C1521p(bArr, i9);
        boolean z8 = false;
        if (c1521p.a() < 10) {
            AbstractC1506a.A("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int A8 = c1521p.A();
            if (A8 == 4801587) {
                int x8 = c1521p.x();
                c1521p.K(1);
                int x9 = c1521p.x();
                int w9 = c1521p.w();
                if (x8 == 2) {
                    if ((x9 & 64) != 0) {
                        AbstractC1506a.A("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                    }
                    hVar = new h(x8, w9, x8 >= 4 && (x9 & 128) != 0);
                } else {
                    if (x8 == 3) {
                        if ((x9 & 64) != 0) {
                            int k2 = c1521p.k();
                            c1521p.K(k2);
                            w9 -= k2 + 4;
                        }
                    } else if (x8 == 4) {
                        if ((x9 & 64) != 0) {
                            int w10 = c1521p.w();
                            c1521p.K(w10 - 4);
                            w9 -= w10;
                        }
                        if ((x9 & 16) != 0) {
                            w9 -= 10;
                        }
                    } else {
                        AbstractC1330t.i("Skipped ID3 tag with unsupported majorVersion=", x8, "Id3Decoder");
                    }
                    hVar = new h(x8, w9, x8 >= 4 && (x9 & 128) != 0);
                }
                if (hVar != null) {
                    return null;
                }
                int i10 = c1521p.f17718b;
                int i11 = hVar.f14520a;
                int i12 = i11 == 2 ? 6 : 10;
                boolean z9 = hVar.f14521b;
                int i13 = hVar.f14522c;
                if (z9) {
                    i13 = Y(i13, c1521p);
                }
                c1521p.I(i10 + i13);
                if (!Z(c1521p, i11, i12, false)) {
                    if (i11 != 4 || !Z(c1521p, 4, i12, true)) {
                        AbstractC1330t.i("Failed to validate ID3 tag with majorVersion=", i11, "Id3Decoder");
                        return null;
                    }
                    z8 = true;
                }
                while (c1521p.a() >= i12) {
                    j J8 = J(i11, c1521p, z8, i12, this.f14524e);
                    if (J8 != null) {
                        arrayList.add(J8);
                    }
                }
                return new C1340C(arrayList);
            }
            AbstractC1506a.A("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(A8))));
        }
        hVar = null;
        if (hVar != null) {
        }
    }

    @Override // android.support.v4.media.session.b
    public final C1340C j(C0856a c0856a, ByteBuffer byteBuffer) {
        return E(byteBuffer.array(), byteBuffer.limit());
    }
}
