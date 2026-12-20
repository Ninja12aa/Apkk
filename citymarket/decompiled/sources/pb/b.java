package pb;

import com.google.android.gms.common.api.Api;
import com.google.api.client.http.HttpStatusCodes;
import com.medallia.digital.mobilesdk.j3;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Random;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class b implements ic.f, ic.e, ub.b, jc.a {
    private boolean T;

    /* renamed from: c, reason: collision with root package name */
    protected int f32701c;

    /* renamed from: d, reason: collision with root package name */
    protected int f32703d;

    /* renamed from: f, reason: collision with root package name */
    private hc.q f32707f;

    /* renamed from: g, reason: collision with root package name */
    protected i f32709g;

    /* renamed from: a, reason: collision with root package name */
    protected kc.f f32697a = null;

    /* renamed from: b, reason: collision with root package name */
    protected kc.d f32699b = null;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f32705e = false;

    /* renamed from: h, reason: collision with root package name */
    private int f32711h = 0;

    /* renamed from: i, reason: collision with root package name */
    private ic.c[][] f32713i = new ic.c[4][];

    /* renamed from: j, reason: collision with root package name */
    private short[][] f32715j = new short[4][];

    /* renamed from: k, reason: collision with root package name */
    private int[][] f32717k = new int[4][];

    /* renamed from: l, reason: collision with root package name */
    private qb.g[][] f32719l = new qb.g[4][];

    /* renamed from: m, reason: collision with root package name */
    private int[][] f32721m = new int[4][];

    /* renamed from: n, reason: collision with root package name */
    private int[][] f32723n = new int[4][];

    /* renamed from: o, reason: collision with root package name */
    private int f32725o = 0;

    /* renamed from: p, reason: collision with root package name */
    private ic.c[][] f32727p = new ic.c[4][];

    /* renamed from: q, reason: collision with root package name */
    private boolean f32728q = false;

    /* renamed from: r, reason: collision with root package name */
    private short[][] f32729r = new short[4][];

    /* renamed from: s, reason: collision with root package name */
    private String[][][] f32730s = new String[4][][];

    /* renamed from: t, reason: collision with root package name */
    private short[][] f32731t = new short[4][];

    /* renamed from: u, reason: collision with root package name */
    private org.apache.xerces.impl.dv.d[][] f32732u = new org.apache.xerces.impl.dv.d[4][];

    /* renamed from: v, reason: collision with root package name */
    private String[][] f32733v = new String[4][];

    /* renamed from: w, reason: collision with root package name */
    private String[][] f32734w = new String[4][];

    /* renamed from: x, reason: collision with root package name */
    private int[][] f32735x = new int[4][];

    /* renamed from: y, reason: collision with root package name */
    private int f32736y = 0;

    /* renamed from: z, reason: collision with root package name */
    private short[][] f32737z = new short[4][];
    private Object[][] A = new Object[4][];
    private Object[][] B = new Object[4][];
    private int C = 0;
    private String[][] D = new String[4][];
    private String[][] E = new String[4][];
    private String[][] F = new String[4][];
    private String[][] G = new String[4][];
    private String[][] H = new String[4][];
    private String[][] I = new String[4][];
    private byte[][] J = new byte[4][];
    private byte[][] K = new byte[4][];
    private int L = 0;
    private String[][] M = new String[4][];
    private String[][] N = new String[4][];
    private String[][] O = new String[4][];
    private String[][] P = new String[4][];
    private C0276b Q = new C0276b();
    private C0276b R = new C0276b();
    private C0276b S = new C0276b();
    private final ic.c U = new ic.c();
    private final ic.c V = new ic.c();
    protected final g W = new g();
    private int X = 0;
    private int Y = -1;
    private n Z = new n();

    /* renamed from: a0, reason: collision with root package name */
    private o f32698a0 = new o();

    /* renamed from: b0, reason: collision with root package name */
    private r f32700b0 = new r();

    /* renamed from: c0, reason: collision with root package name */
    private h f32702c0 = new h();

    /* renamed from: d0, reason: collision with root package name */
    Hashtable f32704d0 = new Hashtable();

    /* renamed from: e0, reason: collision with root package name */
    private short[] f32706e0 = null;

    /* renamed from: f0, reason: collision with root package name */
    private int[] f32708f0 = null;

    /* renamed from: g0, reason: collision with root package name */
    private int[] f32710g0 = null;

    /* renamed from: h0, reason: collision with root package name */
    private int f32712h0 = 0;

    /* renamed from: i0, reason: collision with root package name */
    private boolean[] f32714i0 = new boolean[4];

    /* renamed from: j0, reason: collision with root package name */
    private int f32716j0 = 0;

    /* renamed from: k0, reason: collision with root package name */
    private int[][] f32718k0 = new int[4][];

    /* renamed from: l0, reason: collision with root package name */
    private int[][] f32720l0 = new int[4][];

    /* renamed from: m0, reason: collision with root package name */
    int f32722m0 = -1;

    /* renamed from: n0, reason: collision with root package name */
    int f32724n0 = -1;

    /* renamed from: o0, reason: collision with root package name */
    int f32726o0 = -1;

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        public int f32738a = 0;

        /* renamed from: b, reason: collision with root package name */
        public ic.c[] f32739b = new ic.c[2];

        /* renamed from: c, reason: collision with root package name */
        public int[] f32740c = new int[2];
    }

    /* renamed from: pb.b$b, reason: collision with other inner class name */
    protected static final class C0276b {

        /* renamed from: a, reason: collision with root package name */
        private Object[][] f32741a = new Object[101][];

        /* renamed from: b, reason: collision with root package name */
        private int f32742b = 101;

        /* renamed from: c, reason: collision with root package name */
        private int f32743c = 0;

        /* renamed from: d, reason: collision with root package name */
        private int[] f32744d;

        /* renamed from: pb.b$b$a */
        private static final class a {

            /* renamed from: a, reason: collision with root package name */
            private static int[] f32745a = {3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97, 101, 103, 107, 109, 113, j3.f23712d, 131, 137, 139, 149, 151, 157, 163, 167, 173, 179, 181, 191, 193, 197, 199, 211, 223, 227, 229, 233, 239, 241, 251, 257, 263, 269, 271, 277, 281, 283, 293, HttpStatusCodes.STATUS_CODE_TEMPORARY_REDIRECT, 311, 313, 317, 331, 337, 347, 349, 353, 359, 367, 373, 379, 383, 389, 397, HttpStatusCodes.STATUS_CODE_UNAUTHORIZED, 409, 419, 421, 431, 433, 439, 443, 449, 457, 461, 463, 467, 479, 487, 491, 499, HttpStatusCodes.STATUS_CODE_SERVICE_UNAVAILABLE, 509, 521, 523, 541, 547, 557, 563, 569, 571, 577, 587, 593, 599, 601, 607, 613, 617, 619, 631, 641, 643, 647, 653, 659, 661, 673, 677, 683, 691, 701, 709, 719, 727};

            static void a(int[] iArr) {
                Random random = new Random();
                for (int i10 = 0; i10 < iArr.length; i10++) {
                    int[] iArr2 = f32745a;
                    iArr[i10] = iArr2[random.nextInt(iArr2.length)];
                }
            }
        }

        protected C0276b() {
        }

        private int c(String str) {
            int length = str.length();
            int[] iArr = this.f32744d;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                i10 = (i10 * iArr[i11 & 31]) + str.charAt(i11);
            }
            return i10;
        }

        private void e() {
            if (this.f32744d == null) {
                this.f32744d = new int[32];
            }
            a.a(this.f32744d);
            g(this.f32741a.length);
        }

        private void f() {
            g((this.f32741a.length * 2) + 1);
        }

        private void g(int i10) {
            Object[][] objArr;
            char c10;
            Object[] objArr2;
            Object[][] objArr3 = this.f32741a;
            int length = objArr3.length;
            Object[][] objArr4 = new Object[i10][];
            this.f32741a = objArr4;
            this.f32742b = objArr4.length;
            char c11 = 0;
            int i11 = 0;
            while (i11 < length) {
                Object[] objArr5 = objArr3[i11];
                if (objArr5 != null) {
                    int i12 = ((int[]) objArr5[c11])[c11];
                    int i13 = 1;
                    int i14 = 0;
                    int i15 = 1;
                    boolean z10 = false;
                    while (i14 < i12) {
                        String str = (String) objArr5[i15];
                        Object obj = objArr5[i15 + 1];
                        int b10 = (b(str) & Api.BaseClientBuilder.API_PRIORITY_OTHER) % this.f32742b;
                        Object[][] objArr6 = this.f32741a;
                        Object[] objArr7 = objArr6[b10];
                        if (objArr7 == null) {
                            if (z10) {
                                objArr2 = new Object[9];
                                objArr2[c11] = new int[]{i13};
                            } else {
                                ((int[]) objArr5[c11])[c11] = i13;
                                objArr2 = objArr5;
                                z10 = true;
                            }
                            objArr2[i13] = str;
                            objArr2[2] = obj;
                            objArr6[b10] = objArr2;
                            objArr = objArr3;
                        } else {
                            int i16 = ((int[]) objArr7[c11])[c11];
                            int i17 = i16 * 2;
                            int i18 = i17 + 1;
                            if (i18 == objArr7.length) {
                                Object[] objArr8 = new Object[((i16 + 4) * 2) + 1];
                                objArr = objArr3;
                                c10 = 0;
                                System.arraycopy(objArr7, 0, objArr8, 0, i18);
                                this.f32741a[b10] = objArr8;
                                objArr7 = objArr8;
                            } else {
                                objArr = objArr3;
                                c10 = 0;
                            }
                            objArr7[i18] = str;
                            objArr7[i17 + 2] = obj;
                            ((int[]) objArr7[c10])[c10] = i16 + 1;
                        }
                        i15 += 2;
                        i14++;
                        objArr3 = objArr;
                        c11 = 0;
                        i13 = 1;
                    }
                }
                i11++;
                objArr3 = objArr3;
                c11 = 0;
            }
        }

        public int a(String str) {
            Object[] objArr = this.f32741a[(b(str) & Api.BaseClientBuilder.API_PRIORITY_OTHER) % this.f32742b];
            if (objArr == null) {
                return -1;
            }
            int i10 = ((int[]) objArr[0])[0];
            int i11 = 1;
            for (int i12 = 0; i12 < i10; i12++) {
                if (((String) objArr[i11]) == str) {
                    return ((int[]) objArr[i11 + 1])[0];
                }
                i11 += 2;
            }
            return -1;
        }

        public int b(String str) {
            return this.f32744d == null ? str.hashCode() : c(str);
        }

        public void d(String str, int i10) {
            int b10 = b(str) & Api.BaseClientBuilder.API_PRIORITY_OTHER;
            int i11 = this.f32742b;
            int i12 = b10 % i11;
            Object[][] objArr = this.f32741a;
            Object[] objArr2 = objArr[i12];
            if (objArr2 == null) {
                Object[] objArr3 = new Object[9];
                objArr3[0] = new int[]{1};
                objArr3[1] = str;
                objArr3[2] = new int[]{i10};
                objArr[i12] = objArr3;
                int i13 = this.f32743c + 1;
                this.f32743c = i13;
                if (i13 <= i11) {
                    return;
                }
            } else {
                int i14 = ((int[]) objArr2[0])[0];
                int i15 = i14 * 2;
                int i16 = i15 + 1;
                if (i16 == objArr2.length) {
                    Object[] objArr4 = new Object[((i14 + 4) * 2) + 1];
                    System.arraycopy(objArr2, 0, objArr4, 0, i16);
                    this.f32741a[i12] = objArr4;
                    objArr2 = objArr4;
                }
                int i17 = 1;
                for (int i18 = 0; i18 < i14; i18++) {
                    if (((String) objArr2[i17]) == str) {
                        ((int[]) objArr2[i17 + 1])[0] = i10;
                        return;
                    }
                    i17 += 2;
                }
                objArr2[i16] = str;
                objArr2[i15 + 2] = new int[]{i10};
                int i19 = i14 + 1;
                ((int[]) objArr2[0])[0] = i19;
                int i20 = this.f32743c + 1;
                this.f32743c = i20;
                if (i20 <= this.f32742b) {
                    if (i19 > 40) {
                        e();
                        return;
                    }
                    return;
                }
            }
            f();
        }
    }

    public b(hc.q qVar, i iVar) {
        this.f32709g = null;
        this.f32707f = qVar;
        this.f32709g = iVar;
    }

    private static String[][] A0(String[][] strArr, int i10) {
        String[][] strArr2 = new String[i10][];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        return strArr2;
    }

    private static org.apache.xerces.impl.dv.d[][] B0(org.apache.xerces.impl.dv.d[][] dVarArr, int i10) {
        org.apache.xerces.impl.dv.d[][] dVarArr2 = new org.apache.xerces.impl.dv.d[i10][];
        System.arraycopy(dVarArr, 0, dVarArr2, 0, dVarArr.length);
        return dVarArr2;
    }

    private static qb.g[][] C0(qb.g[][] gVarArr, int i10) {
        qb.g[][] gVarArr2 = new qb.g[i10][];
        System.arraycopy(gVarArr, 0, gVarArr2, 0, gVarArr.length);
        return gVarArr2;
    }

    private static short[][] D0(short[][] sArr, int i10) {
        short[][] sArr2 = new short[i10][];
        System.arraycopy(sArr, 0, sArr2, 0, sArr.length);
        return sArr2;
    }

    private static String[][][] E0(String[][][] strArr, int i10) {
        String[][][] strArr2 = new String[i10][][];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        return strArr2;
    }

    private void F(int i10) {
        ic.c[][] cVarArr = this.f32727p;
        if (i10 >= cVarArr.length) {
            int[][] iArr = this.f32720l0;
            this.f32720l0 = x0(iArr, iArr.length * 2);
            ic.c[][] cVarArr2 = this.f32727p;
            this.f32727p = y0(cVarArr2, cVarArr2.length * 2);
            short[][] sArr = this.f32729r;
            this.f32729r = D0(sArr, sArr.length * 2);
            String[][][] strArr = this.f32730s;
            this.f32730s = E0(strArr, strArr.length * 2);
            short[][] sArr2 = this.f32731t;
            this.f32731t = D0(sArr2, sArr2.length * 2);
            org.apache.xerces.impl.dv.d[][] dVarArr = this.f32732u;
            this.f32732u = B0(dVarArr, dVarArr.length * 2);
            String[][] strArr2 = this.f32733v;
            this.f32733v = A0(strArr2, strArr2.length * 2);
            String[][] strArr3 = this.f32734w;
            this.f32734w = A0(strArr3, strArr3.length * 2);
            int[][] iArr2 = this.f32735x;
            this.f32735x = x0(iArr2, iArr2.length * 2);
        } else if (cVarArr[i10] != null) {
            return;
        }
        this.f32720l0[i10] = new int[256];
        this.f32727p[i10] = new ic.c[256];
        this.f32729r[i10] = new short[256];
        this.f32730s[i10] = new String[256][];
        this.f32731t[i10] = new short[256];
        this.f32732u[i10] = new org.apache.xerces.impl.dv.d[256];
        this.f32733v[i10] = new String[256];
        this.f32734w[i10] = new String[256];
        this.f32735x[i10] = new int[256];
    }

    private void I(int i10) {
        short[][] sArr = this.f32737z;
        if (i10 >= sArr.length) {
            this.f32737z = D0(sArr, sArr.length * 2);
            Object[][] objArr = this.A;
            this.A = z0(objArr, objArr.length * 2);
            Object[][] objArr2 = this.B;
            this.B = z0(objArr2, objArr2.length * 2);
        } else if (sArr[i10] != null) {
            return;
        }
        this.f32737z[i10] = new short[256];
        this.A[i10] = new Object[256];
        this.B[i10] = new Object[256];
    }

    private void M(int i10) {
        ic.c[][] cVarArr = this.f32713i;
        if (i10 >= cVarArr.length) {
            int[][] iArr = this.f32718k0;
            this.f32718k0 = x0(iArr, iArr.length * 2);
            ic.c[][] cVarArr2 = this.f32713i;
            this.f32713i = y0(cVarArr2, cVarArr2.length * 2);
            short[][] sArr = this.f32715j;
            this.f32715j = D0(sArr, sArr.length * 2);
            qb.g[][] gVarArr = this.f32719l;
            this.f32719l = C0(gVarArr, gVarArr.length * 2);
            int[][] iArr2 = this.f32717k;
            this.f32717k = x0(iArr2, iArr2.length * 2);
            int[][] iArr3 = this.f32721m;
            this.f32721m = x0(iArr3, iArr3.length * 2);
            int[][] iArr4 = this.f32723n;
            this.f32723n = x0(iArr4, iArr4.length * 2);
        } else if (cVarArr[i10] != null) {
            return;
        }
        this.f32718k0[i10] = new int[256];
        this.f32713i[i10] = new ic.c[256];
        this.f32715j[i10] = new short[256];
        this.f32719l[i10] = new qb.g[256];
        this.f32717k[i10] = new int[256];
        this.f32721m[i10] = new int[256];
        this.f32723n[i10] = new int[256];
    }

    private void N(int i10) {
        String[][] strArr = this.D;
        if (i10 >= strArr.length) {
            this.D = A0(strArr, strArr.length * 2);
            String[][] strArr2 = this.E;
            this.E = A0(strArr2, strArr2.length * 2);
            String[][] strArr3 = this.F;
            this.F = A0(strArr3, strArr3.length * 2);
            String[][] strArr4 = this.G;
            this.G = A0(strArr4, strArr4.length * 2);
            String[][] strArr5 = this.H;
            this.H = A0(strArr5, strArr5.length * 2);
            String[][] strArr6 = this.I;
            this.I = A0(strArr6, strArr6.length * 2);
            byte[][] bArr = this.J;
            this.J = w0(bArr, bArr.length * 2);
            byte[][] bArr2 = this.K;
            this.K = w0(bArr2, bArr2.length * 2);
        } else if (strArr[i10] != null) {
            return;
        }
        this.D[i10] = new String[256];
        this.E[i10] = new String[256];
        this.F[i10] = new String[256];
        this.G[i10] = new String[256];
        this.H[i10] = new String[256];
        this.I[i10] = new String[256];
        this.J[i10] = new byte[256];
        this.K[i10] = new byte[256];
    }

    private void O(int i10) {
        String[][] strArr = this.M;
        if (i10 >= strArr.length) {
            this.M = A0(strArr, strArr.length * 2);
            String[][] strArr2 = this.N;
            this.N = A0(strArr2, strArr2.length * 2);
            String[][] strArr3 = this.O;
            this.O = A0(strArr3, strArr3.length * 2);
            String[][] strArr4 = this.P;
            this.P = A0(strArr4, strArr4.length * 2);
        } else if (strArr[i10] != null) {
            return;
        }
        this.M[i10] = new String[256];
        this.N[i10] = new String[256];
        this.O[i10] = new String[256];
        this.P[i10] = new String[256];
    }

    private void j(h hVar, StringBuffer stringBuffer, boolean z10, int i10) {
        String str;
        String str2;
        char c10;
        int i11 = hVar.f32753a & 15;
        switch (i11) {
            case 0:
                Object obj = hVar.f32754b;
                if (obj == null && hVar.f32755c == null) {
                    str2 = "#PCDATA";
                    stringBuffer.append(str2);
                    return;
                } else if (obj == null && hVar.f32755c != null) {
                    str = "##any:uri=";
                    stringBuffer.append(str);
                    stringBuffer.append(hVar.f32755c);
                    return;
                } else if (obj == null) {
                    stringBuffer.append("##any");
                    return;
                } else {
                    stringBuffer.append(obj);
                    return;
                }
            case 1:
                if (i10 == 3 || i10 == 2 || i10 == 1) {
                    Y(((int[]) hVar.f32754b)[0], hVar);
                    stringBuffer.append(PolyshapeWriter.KEY_ARG_START);
                    j(hVar, stringBuffer, true, i11);
                    stringBuffer.append(PolyshapeWriter.KEY_ARG_END);
                } else {
                    Y(((int[]) hVar.f32754b)[0], hVar);
                    j(hVar, stringBuffer, true, i11);
                }
                c10 = '?';
                stringBuffer.append(c10);
                return;
            case 2:
                if (i10 == 3 || i10 == 2 || i10 == 1) {
                    Y(((int[]) hVar.f32754b)[0], hVar);
                    stringBuffer.append(PolyshapeWriter.KEY_ARG_START);
                    j(hVar, stringBuffer, true, i11);
                    stringBuffer.append(PolyshapeWriter.KEY_ARG_END);
                } else {
                    Y(((int[]) hVar.f32754b)[0], hVar);
                    j(hVar, stringBuffer, true, i11);
                }
                c10 = '*';
                stringBuffer.append(c10);
                return;
            case 3:
                if (i10 == 3 || i10 == 2 || i10 == 1) {
                    stringBuffer.append(PolyshapeWriter.KEY_ARG_START);
                    Y(((int[]) hVar.f32754b)[0], hVar);
                    j(hVar, stringBuffer, true, i11);
                    stringBuffer.append(PolyshapeWriter.KEY_ARG_END);
                } else {
                    Y(((int[]) hVar.f32754b)[0], hVar);
                    j(hVar, stringBuffer, true, i11);
                }
                c10 = '+';
                stringBuffer.append(c10);
                return;
            case 4:
            case 5:
                if (z10) {
                    stringBuffer.append(PolyshapeWriter.KEY_ARG_START);
                }
                short s10 = hVar.f32753a;
                int i12 = ((int[]) hVar.f32755c)[0];
                Y(((int[]) hVar.f32754b)[0], hVar);
                j(hVar, stringBuffer, hVar.f32753a != s10, i11);
                stringBuffer.append(s10 == 4 ? '|' : ',');
                Y(i12, hVar);
                j(hVar, stringBuffer, true, i11);
                if (z10) {
                    stringBuffer.append(PolyshapeWriter.KEY_ARG_END);
                    return;
                }
                return;
            case 6:
                stringBuffer.append("##any");
                if (hVar.f32755c != null) {
                    str = ":uri=";
                    stringBuffer.append(str);
                    stringBuffer.append(hVar.f32755c);
                    return;
                }
                return;
            case 7:
                str = "##other:uri=";
                stringBuffer.append(str);
                stringBuffer.append(hVar.f32755c);
                return;
            case 8:
                str2 = "##local";
                stringBuffer.append(str2);
                return;
            default:
                str2 = "???";
                stringBuffer.append(str2);
                return;
        }
    }

    private final qb.d l(int i10, h hVar) {
        qb.f fVar;
        Y(i10, hVar);
        short s10 = hVar.f32753a;
        if ((s10 & 15) == 6) {
            String str = (String) hVar.f32755c;
            int i11 = this.X;
            this.X = i11 + 1;
            return new qb.a(s10, str, i11);
        }
        if ((s10 & 15) == 7) {
            String str2 = (String) hVar.f32755c;
            int i12 = this.X;
            this.X = i12 + 1;
            return new qb.a(s10, str2, i12);
        }
        if ((s10 & 15) == 8) {
            int i13 = this.X;
            this.X = i13 + 1;
            return new qb.a(s10, null, i13);
        }
        if (s10 == 0) {
            ic.c cVar = this.U;
            Object obj = hVar.f32754b;
            cVar.c(null, (String) obj, (String) obj, (String) hVar.f32755c);
            ic.c cVar2 = this.U;
            int i14 = this.X;
            this.X = i14 + 1;
            return new qb.c(cVar2, i14);
        }
        int i15 = ((int[]) hVar.f32754b)[0];
        int i16 = ((int[]) hVar.f32755c)[0];
        if (s10 == 4 || s10 == 5) {
            return new qb.b(s10, l(i15, hVar), l(i16, hVar));
        }
        if (s10 == 2) {
            fVar = new qb.f(s10, l(i15, hVar));
        } else {
            if (s10 != 2 && s10 != 1 && s10 != 3) {
                throw new RuntimeException("ImplementationMessages.VAL_CST");
            }
            fVar = new qb.f(s10, l(i15, hVar));
        }
        return fVar;
    }

    private void n(int i10, h hVar, a aVar) {
        Y(i10, hVar);
        short s10 = hVar.f32753a;
        if (s10 == 0 || (s10 & 15) == 6 || (s10 & 15) == 8 || (s10 & 15) == 7) {
            int i11 = aVar.f32738a;
            ic.c[] cVarArr = aVar.f32739b;
            if (i11 == cVarArr.length) {
                ic.c[] cVarArr2 = new ic.c[i11 * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, 0, i11);
                aVar.f32739b = cVarArr2;
                int i12 = aVar.f32738a;
                int[] iArr = new int[i12 * 2];
                System.arraycopy(aVar.f32740c, 0, iArr, 0, i12);
                aVar.f32740c = iArr;
            }
            ic.c[] cVarArr3 = aVar.f32739b;
            int i13 = aVar.f32738a;
            Object obj = hVar.f32754b;
            cVarArr3[i13] = new ic.c(null, (String) obj, (String) obj, (String) hVar.f32755c);
            int[] iArr2 = aVar.f32740c;
            int i14 = aVar.f32738a;
            iArr2[i14] = hVar.f32753a;
            aVar.f32738a = i14 + 1;
            return;
        }
        Object obj2 = hVar.f32754b;
        int i15 = obj2 != null ? ((int[]) obj2)[0] : -1;
        Object obj3 = hVar.f32755c;
        if (obj3 != null) {
            int i16 = ((int[]) obj3)[0];
            if (s10 == 4 || s10 == 5) {
                n(i15, hVar, aVar);
                n(i16, hVar, aVar);
            } else {
                if (s10 == 1 || s10 == 2 || s10 == 3) {
                    n(i15, hVar, aVar);
                    return;
                }
                throw new RuntimeException("Invalid content spec type seen in contentSpecTree() method of AbstractDTDGrammar class : " + ((int) hVar.f32753a));
            }
        }
    }

    private synchronized qb.g r(int i10) {
        try {
            h hVar = new h();
            Y(i10, hVar);
            short s10 = hVar.f32753a;
            if ((s10 & 15) != 6 && (s10 & 15) != 7 && (s10 & 15) != 8) {
                if (s10 == 0) {
                    Object obj = hVar.f32754b;
                    if (obj == null && hVar.f32755c == null) {
                        throw new RuntimeException("ImplementationMessages.VAL_NPCD");
                    }
                    this.U.c(null, (String) obj, (String) obj, (String) hVar.f32755c);
                    return new qb.j(hVar.f32753a, this.U, null);
                }
                if (s10 == 4 || s10 == 5) {
                    h hVar2 = new h();
                    h hVar3 = new h();
                    Y(((int[]) hVar.f32754b)[0], hVar2);
                    Y(((int[]) hVar.f32755c)[0], hVar3);
                    if (hVar2.f32753a == 0 && hVar3.f32753a == 0) {
                        ic.c cVar = this.U;
                        Object obj2 = hVar2.f32754b;
                        cVar.c(null, (String) obj2, (String) obj2, (String) hVar2.f32755c);
                        ic.c cVar2 = this.V;
                        Object obj3 = hVar3.f32754b;
                        cVar2.c(null, (String) obj3, (String) obj3, (String) hVar3.f32755c);
                        return new qb.j(hVar.f32753a, this.U, this.V);
                    }
                } else {
                    if (s10 != 1 && s10 != 2 && s10 != 3) {
                        throw new RuntimeException("ImplementationMessages.VAL_CST");
                    }
                    h hVar4 = new h();
                    Y(((int[]) hVar.f32754b)[0], hVar4);
                    if (hVar4.f32753a == 0) {
                        ic.c cVar3 = this.U;
                        Object obj4 = hVar4.f32754b;
                        cVar3.c(null, (String) obj4, (String) obj4, (String) hVar4.f32755c);
                        return new qb.j(hVar.f32753a, this.U, null);
                    }
                }
            }
            this.X = 0;
            return new qb.h(l(i10, hVar), this.X, false);
        } catch (Throwable th) {
            throw th;
        }
    }

    private static byte[][] w0(byte[][] bArr, int i10) {
        byte[][] bArr2 = new byte[i10][];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private static int[][] x0(int[][] iArr, int i10) {
        int[][] iArr2 = new int[i10][];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    private static ic.c[][] y0(ic.c[][] cVarArr, int i10) {
        ic.c[][] cVarArr2 = new ic.c[i10][];
        System.arraycopy(cVarArr, 0, cVarArr2, 0, cVarArr.length);
        return cVarArr2;
    }

    private static Object[][] z0(Object[][] objArr, int i10) {
        Object[][] objArr2 = new Object[i10][];
        System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        return objArr2;
    }

    protected int A() {
        int i10 = this.f32711h;
        int i11 = i10 >> 8;
        int i12 = i10 & j3.f23711c;
        M(i11);
        this.f32713i[i11][i12] = new ic.c();
        this.f32715j[i11][i12] = -1;
        this.f32719l[i11][i12] = null;
        this.f32721m[i11][i12] = -1;
        this.f32723n[i11][i12] = -1;
        int i13 = this.f32711h;
        this.f32711h = i13 + 1;
        return i13;
    }

    protected int B() {
        int i10 = this.C;
        int i11 = i10 >> 8;
        int i12 = i10 & j3.f23711c;
        N(i11);
        this.J[i11][i12] = 0;
        this.K[i11][i12] = 0;
        int i13 = this.C;
        this.C = i13 + 1;
        return i13;
    }

    @Override // ic.f
    public void C(ic.a aVar) {
    }

    protected int D() {
        O(this.L >> 8);
        int i10 = this.L;
        this.L = i10 + 1;
        return i10;
    }

    public void E(short s10, ic.a aVar) {
        if (this.T) {
            return;
        }
        short[] sArr = this.f32706e0;
        int i10 = this.f32712h0;
        short s11 = sArr[i10];
        if (s11 != 5 && s10 == 0) {
            int i11 = this.f32710g0[i10];
            if (i11 != -1) {
                int[] iArr = this.f32708f0;
                iArr[i10] = c(s11, i11, iArr[i10]);
            }
            int[] iArr2 = this.f32710g0;
            int i12 = this.f32712h0;
            iArr2[i12] = this.f32708f0[i12];
            this.f32706e0[i12] = 4;
            return;
        }
        if (s11 == 4 || s10 != 1) {
            return;
        }
        int i13 = this.f32710g0[i10];
        if (i13 != -1) {
            int[] iArr3 = this.f32708f0;
            iArr3[i10] = c(s11, i13, iArr3[i10]);
        }
        int[] iArr4 = this.f32710g0;
        int i14 = this.f32712h0;
        iArr4[i14] = this.f32708f0[i14];
        this.f32706e0[i14] = 5;
    }

    protected void F0(int i10, int i11, g gVar) {
        int i12 = i11 >> 8;
        int i13 = i11 & j3.f23711c;
        this.f32727p[i12][i13].b(gVar.f32750a);
        short[] sArr = this.f32729r[i12];
        r rVar = gVar.f32751b;
        short s10 = rVar.f32828a;
        sArr[i13] = s10;
        if (rVar.f32831d) {
            sArr[i13] = (short) (s10 | 128);
        }
        this.f32730s[i12][i13] = rVar.f32830c;
        this.f32731t[i12][i13] = rVar.f32832e;
        this.f32732u[i12][i13] = rVar.f32835h;
        this.f32733v[i12][i13] = rVar.f32833f;
        this.f32734w[i12][i13] = rVar.f32834g;
        int i14 = i10 >> 8;
        int i15 = i10 & j3.f23711c;
        int i16 = this.f32721m[i14][i15];
        while (i16 != -1 && i16 != i11) {
            int i17 = i16 >> 8;
            i16 = this.f32735x[i17][i16 & j3.f23711c];
        }
        if (i16 == -1) {
            int[] iArr = this.f32721m[i14];
            if (iArr[i15] == -1) {
                iArr[i15] = i11;
            } else {
                int i18 = this.f32723n[i14][i15];
                int i19 = i18 >> 8;
                this.f32735x[i19][i18 & j3.f23711c] = i11;
            }
            this.f32723n[i14][i15] = i11;
        }
    }

    @Override // ic.f
    public void G(String str, ic.i iVar, ic.a aVar) {
        if (n0(str) == -1) {
            int B = B();
            boolean startsWith = str.startsWith("%");
            boolean z10 = this.f32705e || this.f32716j0 > 0;
            o oVar = new o();
            oVar.a(str, iVar.a(), iVar.c(), iVar.d(), null, null, startsWith, z10);
            J0(B, oVar);
        }
    }

    protected void G0(int i10, h hVar) {
        int i11 = i10 >> 8;
        int i12 = i10 & j3.f23711c;
        this.f32737z[i11][i12] = hVar.f32753a;
        this.A[i11][i12] = hVar.f32754b;
        this.B[i11][i12] = hVar.f32755c;
    }

    @Override // ic.f
    public void H(String str, String str2, String str3, String[] strArr, String str4, ic.j jVar, ic.j jVar2, ic.a aVar) {
        r rVar;
        short s10;
        r rVar2;
        if (!this.f32704d0.containsKey(str)) {
            this.f32701c = A();
            n nVar = new n();
            nVar.f32810a.c(null, str, str, null);
            nVar.f32811b = -1;
            this.f32704d0.put(str, nVar);
            I0(this.f32701c, nVar);
        }
        int j02 = j0(str);
        if (Q(j02, str2) != -1) {
            return;
        }
        this.f32703d = p();
        this.f32700b0.a();
        if (str4 != null) {
            if (str4.equals("#FIXED")) {
                this.f32700b0.f32832e = (short) 1;
            } else if (str4.equals("#IMPLIED")) {
                this.f32700b0.f32832e = (short) 0;
            } else if (str4.equals("#REQUIRED")) {
                this.f32700b0.f32832e = (short) 2;
            }
        }
        this.f32700b0.f32833f = jVar != null ? jVar.toString() : null;
        this.f32700b0.f32834g = jVar2 != null ? jVar2.toString() : null;
        this.f32700b0.f32830c = strArr;
        if (str3.equals("CDATA")) {
            this.f32700b0.f32828a = (short) 0;
        } else {
            if (str3.equals("ID")) {
                rVar = this.f32700b0;
                s10 = 3;
            } else if (str3.startsWith("IDREF")) {
                this.f32700b0.f32828a = (short) 4;
                if (str3.indexOf("S") > 0) {
                    rVar2 = this.f32700b0;
                    rVar2.f32831d = true;
                }
            } else {
                if (str3.equals("ENTITIES")) {
                    rVar2 = this.f32700b0;
                    rVar2.f32828a = (short) 1;
                } else if (str3.equals("ENTITY")) {
                    this.f32700b0.f32828a = (short) 1;
                } else if (str3.equals("NMTOKENS")) {
                    rVar2 = this.f32700b0;
                    rVar2.f32828a = (short) 5;
                } else if (str3.equals("NMTOKEN")) {
                    this.f32700b0.f32828a = (short) 5;
                } else if (str3.startsWith("NOTATION")) {
                    rVar = this.f32700b0;
                    s10 = 6;
                } else if (str3.startsWith("ENUMERATION")) {
                    this.f32700b0.f32828a = (short) 2;
                } else {
                    System.err.println("!!! unknown attribute type " + str3);
                }
                rVar2.f32831d = true;
            }
            rVar.f32828a = s10;
        }
        this.U.c(null, str2, str2, null);
        this.W.a(this.U, this.f32700b0, false);
        F0(j02, this.f32703d, this.W);
        int i10 = this.f32703d;
        int i11 = i10 >> 8;
        int i12 = i10 & j3.f23711c;
        F(i11);
        this.f32720l0[i11][i12] = (this.f32705e || this.f32716j0 > 0) ? 1 : 0;
    }

    protected void H0(int i10, int i11) {
        if (i10 < 0 || i10 >= this.f32711h) {
            return;
        }
        int i12 = i10 >> 8;
        this.f32717k[i12][i10 & j3.f23711c] = i11;
    }

    protected void I0(int i10, n nVar) {
        if (i10 < 0 || i10 >= this.f32711h) {
            return;
        }
        int i11 = i10 >> 8;
        int i12 = i10 & j3.f23711c;
        this.f32713i[i11][i12].b(nVar.f32810a);
        short[][] sArr = this.f32715j;
        sArr[i11][i12] = nVar.f32812c;
        this.f32719l[i11][i12] = nVar.f32813d;
        if (nVar.f32814e.f32831d) {
            short[] sArr2 = sArr[i11];
            sArr2[i12] = (short) (sArr2[i12] | 128);
        }
        this.Q.d(nVar.f32810a.f29470c, i10);
    }

    public void J(String str, ic.a aVar) {
        if (!this.T) {
            this.f32708f0[this.f32712h0] = d((short) 0, str);
            return;
        }
        int[] iArr = this.f32708f0;
        int i10 = this.f32712h0;
        int i11 = iArr[i10];
        if (i11 == -1) {
            iArr[i10] = h(str);
        } else {
            iArr[i10] = c((short) 4, i11, h(str));
        }
    }

    protected void J0(int i10, o oVar) {
        int i11 = i10 >> 8;
        int i12 = i10 & j3.f23711c;
        String[] strArr = this.D[i11];
        String str = oVar.f32815a;
        strArr[i12] = str;
        this.E[i11][i12] = oVar.f32822h;
        this.F[i11][i12] = oVar.f32816b;
        this.G[i11][i12] = oVar.f32817c;
        this.H[i11][i12] = oVar.f32818d;
        this.I[i11][i12] = oVar.f32819e;
        this.J[i11][i12] = oVar.f32820f;
        this.K[i11][i12] = oVar.f32821g;
        this.R.d(str, i10);
    }

    @Override // ic.e
    public void K(ic.a aVar) {
    }

    protected void K0(int i10, q qVar) {
        int i11 = i10 >> 8;
        int i12 = i10 & j3.f23711c;
        String[] strArr = this.M[i11];
        String str = qVar.f32824a;
        strArr[i12] = str;
        this.N[i11][i12] = qVar.f32825b;
        this.O[i11][i12] = qVar.f32826c;
        this.P[i11][i12] = qVar.f32827d;
        this.S.d(str, i10);
    }

    @Override // ic.f
    public void L(ic.a aVar) {
    }

    public boolean P(int i10, g gVar) {
        boolean z10;
        short s10;
        if (i10 < 0 || i10 >= this.f32725o) {
            return false;
        }
        int i11 = i10 >> 8;
        int i12 = i10 & j3.f23711c;
        gVar.f32750a.b(this.f32727p[i11][i12]);
        short s11 = this.f32729r[i11][i12];
        if (s11 == -1) {
            s10 = -1;
            z10 = false;
        } else {
            short s12 = (short) (s11 & (-129));
            z10 = (s11 & 128) != 0;
            s10 = s12;
        }
        gVar.f32751b.c(s10, this.f32727p[i11][i12].f29469b, this.f32730s[i11][i12], z10, this.f32731t[i11][i12], this.f32733v[i11][i12], this.f32734w[i11][i12], this.f32732u[i11][i12]);
        return true;
    }

    public int Q(int i10, String str) {
        if (i10 == -1) {
            return -1;
        }
        int o02 = o0(i10);
        while (o02 != -1) {
            P(o02, this.W);
            String str2 = this.W.f32750a.f29470c;
            if (str2 == str || str.equals(str2)) {
                return o02;
            }
            o02 = r0(o02);
        }
        return -1;
    }

    public void R(ic.a aVar) {
        this.T = true;
    }

    @Override // ic.f
    public void S(String str, ic.j jVar, ic.j jVar2, ic.a aVar) {
        if (n0(str) == -1) {
            int B = B();
            boolean startsWith = str.startsWith("%");
            boolean z10 = this.f32705e || this.f32716j0 > 0;
            o oVar = new o();
            oVar.a(str, null, null, null, null, jVar.toString(), startsWith, z10);
            J0(B, oVar);
        }
    }

    @Override // ic.f
    public void T(String str, ic.a aVar) {
        int i10 = this.f32716j0 - 1;
        this.f32716j0 = i10;
        this.f32705e = this.f32714i0[i10];
    }

    @Override // ic.e
    public void U(ic.a aVar) {
    }

    @Override // ic.f
    public void V(short s10, ic.a aVar) {
    }

    public boolean W(int i10) {
        if (i10 < 0) {
            return false;
        }
        return this.f32720l0[i10 >> 8][i10 & j3.f23711c] != 0;
    }

    @Override // ic.f
    public void X(ic.j jVar, ic.a aVar) {
    }

    public boolean Y(int i10, h hVar) {
        if (i10 < 0 || i10 >= this.f32736y) {
            return false;
        }
        int i11 = i10 >> 8;
        int i12 = i10 & j3.f23711c;
        hVar.f32753a = this.f32737z[i11][i12];
        hVar.f32754b = this.A[i11][i12];
        hVar.f32755c = this.B[i11][i12];
        return true;
    }

    @Override // ic.f
    public void Z(ic.a aVar) {
        this.f32705e = false;
    }

    @Override // ic.f
    public void a(String str, ic.j jVar, ic.a aVar) {
    }

    public String a0(int i10) {
        char c10;
        String str;
        String str2;
        if (i10 >= 0 && i10 < this.f32711h) {
            int i11 = i10 >> 8;
            int i12 = this.f32717k[i11][i10 & j3.f23711c];
            h hVar = new h();
            if (Y(i12, hVar)) {
                StringBuffer stringBuffer = new StringBuffer();
                int i13 = hVar.f32753a & 15;
                switch (i13) {
                    case 0:
                        stringBuffer.append(PolyshapeWriter.KEY_ARG_START);
                        Object obj = hVar.f32754b;
                        if (obj == null && hVar.f32755c == null) {
                            stringBuffer.append("#PCDATA");
                        } else {
                            stringBuffer.append(obj);
                        }
                        stringBuffer.append(PolyshapeWriter.KEY_ARG_END);
                        break;
                    case 1:
                        Y(((int[]) hVar.f32754b)[0], hVar);
                        short s10 = hVar.f32753a;
                        if (s10 != 0) {
                            if (s10 != 3 && s10 != 2 && s10 != 1) {
                                j(hVar, stringBuffer, true, i13);
                                c10 = '?';
                                stringBuffer.append(c10);
                                break;
                            } else {
                                stringBuffer.append(PolyshapeWriter.KEY_ARG_START);
                                j(hVar, stringBuffer, true, i13);
                            }
                        } else {
                            stringBuffer.append(PolyshapeWriter.KEY_ARG_START);
                            stringBuffer.append(hVar.f32754b);
                        }
                        stringBuffer.append(PolyshapeWriter.KEY_ARG_END);
                        c10 = '?';
                        stringBuffer.append(c10);
                    case 2:
                        Y(((int[]) hVar.f32754b)[0], hVar);
                        short s11 = hVar.f32753a;
                        if (s11 == 0) {
                            stringBuffer.append(PolyshapeWriter.KEY_ARG_START);
                            Object obj2 = hVar.f32754b;
                            if (obj2 == null && hVar.f32755c == null) {
                                stringBuffer.append("#PCDATA");
                            } else if (hVar.f32755c != null) {
                                stringBuffer.append("##any:uri=");
                                stringBuffer.append(hVar.f32755c);
                            } else if (obj2 == null) {
                                stringBuffer.append("##any");
                            }
                            stringBuffer.append(PolyshapeWriter.KEY_ARG_END);
                            c10 = '*';
                            stringBuffer.append(c10);
                            break;
                        } else if (s11 == 3 || s11 == 2 || s11 == 1) {
                            stringBuffer.append(PolyshapeWriter.KEY_ARG_START);
                        } else {
                            j(hVar, stringBuffer, true, i13);
                            c10 = '*';
                            stringBuffer.append(c10);
                        }
                        j(hVar, stringBuffer, true, i13);
                        stringBuffer.append(PolyshapeWriter.KEY_ARG_END);
                        c10 = '*';
                        stringBuffer.append(c10);
                        break;
                    case 3:
                        Y(((int[]) hVar.f32754b)[0], hVar);
                        short s12 = hVar.f32753a;
                        if (s12 != 0) {
                            if (s12 != 3 && s12 != 2 && s12 != 1) {
                                j(hVar, stringBuffer, true, i13);
                                c10 = '+';
                                stringBuffer.append(c10);
                                break;
                            } else {
                                stringBuffer.append(PolyshapeWriter.KEY_ARG_START);
                                j(hVar, stringBuffer, true, i13);
                            }
                        } else {
                            stringBuffer.append(PolyshapeWriter.KEY_ARG_START);
                            Object obj3 = hVar.f32754b;
                            if (obj3 == null && hVar.f32755c == null) {
                                stringBuffer.append("#PCDATA");
                            } else {
                                if (hVar.f32755c != null) {
                                    stringBuffer.append("##any:uri=");
                                    obj3 = hVar.f32755c;
                                } else if (obj3 == null) {
                                    stringBuffer.append("##any");
                                }
                                stringBuffer.append(obj3);
                            }
                        }
                        stringBuffer.append(PolyshapeWriter.KEY_ARG_END);
                        c10 = '+';
                        stringBuffer.append(c10);
                        break;
                    case 4:
                    case 5:
                        j(hVar, stringBuffer, true, i13);
                        break;
                    case 6:
                        stringBuffer.append("##any");
                        if (hVar.f32755c != null) {
                            str = ":uri=";
                            stringBuffer.append(str);
                            stringBuffer.append(hVar.f32755c);
                            break;
                        }
                        break;
                    case 7:
                        str = "##other:uri=";
                        stringBuffer.append(str);
                        stringBuffer.append(hVar.f32755c);
                        break;
                    case 8:
                        str2 = "##local";
                        stringBuffer.append(str2);
                        break;
                    default:
                        str2 = "???";
                        stringBuffer.append(str2);
                        break;
                }
                return stringBuffer.toString();
            }
        }
        return null;
    }

    @Override // ub.b
    public boolean b(String str) {
        int n02 = n0(str);
        if (n02 > -1) {
            return this.I[n02 >> 8][n02 & j3.f23711c] != null;
        }
        return false;
    }

    @Override // ic.f
    public void b0(String str, ic.i iVar, String str2, ic.a aVar) {
        o oVar = new o();
        oVar.a(str, iVar.a(), iVar.c(), iVar.d(), str2, null, str.startsWith("%"), this.f32705e || this.f32716j0 > 0);
        if (n0(str) == -1) {
            J0(B(), oVar);
        }
    }

    protected int c(short s10, int i10, int i11) {
        int y10 = y();
        this.f32702c0.b(s10, new int[]{i10}, new int[]{i11});
        G0(y10, this.f32702c0);
        return y10;
    }

    @Override // ic.f
    public void c0(String str, ic.a aVar) {
    }

    protected int d(short s10, String str) {
        int y10 = y();
        this.f32702c0.b(s10, str, null);
        G0(y10, this.f32702c0);
        return y10;
    }

    public void d0(short s10, ic.a aVar) {
        if (this.T) {
            return;
        }
        if (s10 == 2) {
            int[] iArr = this.f32708f0;
            int i10 = this.f32712h0;
            iArr[i10] = c((short) 1, iArr[i10], -1);
        } else if (s10 == 3) {
            int[] iArr2 = this.f32708f0;
            int i11 = this.f32712h0;
            iArr2[i11] = c((short) 2, iArr2[i11], -1);
        } else if (s10 == 4) {
            int[] iArr3 = this.f32708f0;
            int i12 = this.f32712h0;
            iArr3[i12] = c((short) 3, iArr3[i12], -1);
        }
    }

    @Override // ic.f
    public void e(String str, String str2, ic.a aVar) {
    }

    public int e0(int i10) {
        if (i10 < 0 || i10 >= this.f32711h) {
            return -1;
        }
        int i11 = i10 >> 8;
        return this.f32717k[i11][i10 & j3.f23711c];
    }

    protected void f(n nVar) {
        int i10 = this.f32712h0;
        if ((i10 == 0 || (i10 == 1 && nVar.f32812c == 2)) && this.f32708f0 != null) {
            if (nVar.f32812c == 2) {
                int h10 = h(null);
                int[] iArr = this.f32708f0;
                int i11 = iArr[0];
                if (i11 == -1) {
                    iArr[0] = h10;
                } else {
                    iArr[0] = c((short) 4, h10, i11);
                }
            }
            H0(this.f32701c, this.f32708f0[this.f32712h0]);
        }
    }

    public short f0(int i10) {
        if (i10 < 0 || i10 >= this.f32711h) {
            return (short) -1;
        }
        int i11 = i10 >> 8;
        short s10 = this.f32715j[i11][i10 & j3.f23711c];
        if (s10 == -1) {
            return (short) -1;
        }
        return (short) (s10 & (-129));
    }

    @Override // ic.f
    public void g(ic.j jVar, ic.a aVar) {
    }

    protected qb.g g0(int i10) {
        qb.g r10;
        int i11 = i10 >> 8;
        int i12 = i10 & j3.f23711c;
        qb.g gVar = this.f32719l[i11][i12];
        if (gVar != null) {
            return gVar;
        }
        short s10 = this.f32715j[i11][i12];
        if (s10 == 4) {
            return null;
        }
        int i13 = this.f32717k[i11][i12];
        h hVar = new h();
        Y(i13, hVar);
        if (s10 == 2) {
            a aVar = new a();
            n(i13, hVar, aVar);
            r10 = new qb.i(aVar.f32739b, aVar.f32740c, 0, aVar.f32738a, false);
        } else {
            if (s10 != 3) {
                throw new RuntimeException("Unknown content type for a element decl in getElementContentModelValidator() in AbstractDTDGrammar class");
            }
            r10 = r(i13);
        }
        this.f32719l[i11][i12] = r10;
        return r10;
    }

    protected int h(String str) {
        int y10 = y();
        this.f32702c0.b((short) 0, str, null);
        G0(y10, this.f32702c0);
        return y10;
    }

    public boolean h0(int i10, n nVar) {
        if (i10 < 0 || i10 >= this.f32711h) {
            return false;
        }
        int i11 = i10 >> 8;
        int i12 = i10 & j3.f23711c;
        nVar.f32810a.b(this.f32713i[i11][i12]);
        short s10 = this.f32715j[i11][i12];
        if (s10 == -1) {
            nVar.f32812c = (short) -1;
            nVar.f32814e.f32831d = false;
        } else {
            nVar.f32812c = (short) (s10 & (-129));
            nVar.f32814e.f32831d = (s10 & 128) != 0;
        }
        short s11 = nVar.f32812c;
        if (s11 == 3 || s11 == 2) {
            nVar.f32813d = g0(i10);
        }
        r rVar = nVar.f32814e;
        rVar.f32835h = null;
        rVar.f32832e = (short) -1;
        rVar.f32833f = null;
        return true;
    }

    public void i(ic.a aVar) {
        this.f32712h0++;
        u0();
        this.T = false;
    }

    public int i0(ic.c cVar) {
        return j0(cVar.f29470c);
    }

    public int j0(String str) {
        return this.Q.a(str);
    }

    public void k(ic.a aVar) {
        if (this.T) {
            return;
        }
        int[] iArr = this.f32710g0;
        int i10 = this.f32712h0;
        int i11 = iArr[i10];
        if (i11 != -1) {
            int[] iArr2 = this.f32708f0;
            iArr2[i10] = c(this.f32706e0[i10], i11, iArr2[i10]);
        }
        int[] iArr3 = this.f32708f0;
        int i12 = this.f32712h0;
        int i13 = i12 - 1;
        this.f32712h0 = i13;
        iArr3[i13] = iArr3[i12];
    }

    public boolean k0(int i10) {
        if (i10 < 0) {
            return false;
        }
        return this.f32718k0[i10 >> 8][i10 & j3.f23711c] != 0;
    }

    ic.c l0(int i10) {
        if (i10 < 0 || i10 >= this.f32711h) {
            return null;
        }
        int i11 = i10 >> 8;
        return this.f32713i[i11][i10 & j3.f23711c];
    }

    @Override // ic.f
    public void m(ic.i iVar, ic.a aVar) {
        this.f32705e = true;
    }

    public boolean m0(int i10, o oVar) {
        if (i10 < 0 || i10 >= this.C) {
            return false;
        }
        int i11 = i10 >> 8;
        int i12 = i10 & j3.f23711c;
        oVar.a(this.D[i11][i12], this.F[i11][i12], this.G[i11][i12], this.H[i11][i12], this.I[i11][i12], this.E[i11][i12], this.J[i11][i12] != 0, this.K[i11][i12] != 0);
        return true;
    }

    public int n0(String str) {
        if (str == null) {
            return -1;
        }
        return this.R.a(str);
    }

    @Override // ic.f
    public void o(kc.f fVar) {
        this.f32697a = fVar;
    }

    public int o0(int i10) {
        int i11 = i10 >> 8;
        return this.f32721m[i11][i10 & j3.f23711c];
    }

    protected int p() {
        int i10 = this.f32725o;
        int i11 = i10 >> 8;
        int i12 = i10 & j3.f23711c;
        F(i11);
        this.f32727p[i11][i12] = new ic.c();
        this.f32729r[i11][i12] = -1;
        this.f32732u[i11][i12] = null;
        this.f32730s[i11][i12] = null;
        this.f32731t[i11][i12] = 0;
        this.f32733v[i11][i12] = null;
        this.f32734w[i11][i12] = null;
        this.f32735x[i11][i12] = -1;
        int i13 = this.f32725o;
        this.f32725o = i13 + 1;
        return i13;
    }

    public int p0() {
        return this.f32711h >= 0 ? 0 : -1;
    }

    @Override // ic.f
    public void q(String str, String str2, ic.a aVar) {
        int A;
        n nVar = (n) this.f32704d0.get(str);
        if (nVar == null) {
            A = A();
        } else if (nVar.f32812c != -1) {
            return;
        } else {
            A = j0(str);
        }
        this.f32701c = A;
        n nVar2 = new n();
        this.U.c(null, str, str, null);
        nVar2.f32810a.b(this.U);
        nVar2.f32813d = null;
        nVar2.f32811b = -1;
        if (str2.equals("EMPTY")) {
            nVar2.f32812c = (short) 1;
        } else if (str2.equals("ANY")) {
            nVar2.f32812c = (short) 0;
        } else if (str2.startsWith("(")) {
            nVar2.f32812c = str2.indexOf("#PCDATA") > 0 ? (short) 2 : (short) 3;
        }
        this.f32704d0.put(str, nVar2);
        this.Z = nVar2;
        f(nVar2);
        I0(this.f32701c, this.Z);
        int i10 = this.f32701c;
        int i11 = i10 >> 8;
        int i12 = i10 & j3.f23711c;
        M(i11);
        this.f32718k0[i11][i12] = (this.f32705e || this.f32716j0 > 0) ? 1 : 0;
    }

    public jc.c q0() {
        return this.f32709g;
    }

    public int r0(int i10) {
        int i11 = i10 >> 8;
        return this.f32735x[i11][i10 & j3.f23711c];
    }

    @Override // ic.e
    public void s(kc.d dVar) {
        this.f32699b = dVar;
    }

    public int s0(int i10) {
        if (i10 < this.f32711h - 1) {
            return i10 + 1;
        }
        return -1;
    }

    @Override // ic.e
    public void t(ic.a aVar) {
    }

    public int t0(String str) {
        if (str == null) {
            return -1;
        }
        return this.S.a(str);
    }

    @Override // ic.f
    public void u(String str, ic.i iVar, ic.a aVar) {
        q qVar = new q();
        qVar.a(str, iVar.a(), iVar.c(), iVar.d());
        if (t0(str) == -1) {
            K0(D(), qVar);
        }
    }

    protected void u0() {
        short[] sArr = this.f32706e0;
        if (sArr == null) {
            this.f32706e0 = new short[8];
            this.f32708f0 = new int[8];
            this.f32710g0 = new int[8];
        } else {
            int i10 = this.f32712h0;
            if (i10 == sArr.length) {
                short[] sArr2 = new short[i10 * 2];
                System.arraycopy(sArr, 0, sArr2, 0, i10);
                this.f32706e0 = sArr2;
                int i11 = this.f32712h0;
                int[] iArr = new int[i11 * 2];
                System.arraycopy(this.f32708f0, 0, iArr, 0, i11);
                this.f32708f0 = iArr;
                int i12 = this.f32712h0;
                int[] iArr2 = new int[i12 * 2];
                System.arraycopy(this.f32710g0, 0, iArr2, 0, i12);
                this.f32710g0 = iArr2;
            }
        }
        short[] sArr3 = this.f32706e0;
        int i13 = this.f32712h0;
        sArr3[i13] = -1;
        this.f32708f0[i13] = -1;
        this.f32710g0[i13] = -1;
    }

    @Override // ic.f
    public void v(ic.h hVar, ic.a aVar) {
        this.f32706e0 = null;
        this.f32708f0 = null;
        this.f32710g0 = null;
    }

    boolean v0() {
        return this.f32728q;
    }

    @Override // ic.f
    public void w(String str, ic.i iVar, String str2, ic.a aVar) {
        int i10 = this.f32716j0;
        boolean[] zArr = this.f32714i0;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[zArr.length * 2];
            System.arraycopy(zArr, 0, zArr2, 0, zArr.length);
            this.f32714i0 = zArr2;
        }
        boolean[] zArr3 = this.f32714i0;
        int i11 = this.f32716j0;
        zArr3[i11] = this.f32705e;
        this.f32716j0 = i11 + 1;
    }

    public void x(String str, ic.a aVar) {
        n nVar = (n) this.f32704d0.get(str);
        if (nVar != null) {
            this.Z = nVar;
        }
        this.f32712h0 = 0;
        u0();
    }

    protected int y() {
        int i10 = this.f32736y;
        int i11 = i10 >> 8;
        int i12 = i10 & j3.f23711c;
        I(i11);
        this.f32737z[i11][i12] = -1;
        this.A[i11][i12] = null;
        this.B[i11][i12] = null;
        int i13 = this.f32736y;
        this.f32736y = i13 + 1;
        return i13;
    }

    @Override // ic.f
    public void z(ic.a aVar) {
        this.f32728q = true;
        if (this.f32709g.v() == null) {
            int i10 = this.f32711h;
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(this.f32713i[i11 >> 8][i11 & j3.f23711c].f29470c);
            }
            this.f32709g.o(arrayList);
        }
    }
}
