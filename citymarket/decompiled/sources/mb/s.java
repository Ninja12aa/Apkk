package mb;

import java.util.ArrayList;
import java.util.Hashtable;

/* loaded from: classes3.dex */
public class s extends e0 implements z {
    private static final int[] W = new int[2049];
    protected transient int H;
    protected transient int[][] I;
    protected transient Object[][] J;
    protected transient Object[][] K;
    protected transient int[][] L;
    protected transient int[][] M;
    protected transient int[][] N;
    protected transient Object[][] O;
    protected transient int[][] P;
    protected transient int Q;
    protected transient String[] R;
    protected transient int[] S;
    protected boolean T;
    private final transient StringBuffer U;
    private final transient ArrayList V;

    static final class a {

        /* renamed from: a, reason: collision with root package name */
        private int[] f31411a;

        /* renamed from: b, reason: collision with root package name */
        private int f31412b;

        a() {
        }

        private void c(int i10) {
            int[] iArr = this.f31411a;
            if (iArr == null) {
                this.f31411a = new int[i10 + 15];
            } else if (i10 > iArr.length) {
                int[] iArr2 = new int[i10 + 15];
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                this.f31411a = iArr2;
            }
        }

        public void a(int i10) {
            c(this.f31412b + 1);
            int[] iArr = this.f31411a;
            int i11 = this.f31412b;
            this.f31412b = i11 + 1;
            iArr[i11] = i10;
        }

        public int b(int i10) {
            return this.f31411a[i10];
        }

        public void d() {
            this.f31412b = 0;
        }

        public int e() {
            return this.f31412b;
        }
    }

    static final class b {

        /* renamed from: a, reason: collision with root package name */
        int f31413a;

        b() {
        }
    }

    static {
        for (int i10 = 0; i10 < 2048; i10++) {
            W[i10] = -1;
        }
    }

    public s(boolean z10) {
        this(z10, false);
    }

    private final int K2(int[][] iArr, int i10, int i11) {
        int[] iArr2 = iArr[i10];
        if (iArr2 != null) {
            return iArr2[i11];
        }
        return -1;
    }

    private final String L2(Object[][] objArr, int i10, int i11) {
        Object[] objArr2 = objArr[i10];
        if (objArr2 != null) {
            return (String) objArr2[i11];
        }
        return null;
    }

    private final void l3(String str, he.j jVar) {
        if (this.f31349q == null) {
            this.f31349q = new Hashtable();
        }
        this.f31349q.put(str, jVar);
    }

    private final int n3(int[][] iArr, int i10, int i11, int i12) {
        if (i10 == -1) {
            return r2(iArr, i11, i12);
        }
        int[] iArr2 = iArr[i11];
        if (iArr2 == null) {
            u2(iArr, i11);
            iArr2 = iArr[i11];
        }
        int i13 = iArr2[i12];
        if (i13 == -1) {
            iArr2[2048] = iArr2[2048] + 1;
        }
        iArr2[i12] = i10;
        return i13;
    }

    private final String o3(Object[][] objArr, Object obj, int i10, int i11) {
        if (obj == null) {
            return s2(objArr, i10, i11);
        }
        Object[] objArr2 = objArr[i10];
        if (objArr2 == null) {
            v2(objArr, i10);
            objArr2 = objArr[i10];
        }
        String str = (String) objArr2[i11];
        if (str == null) {
            ((b) objArr2[2048]).f31413a++;
        }
        objArr2[i11] = obj;
        return str;
    }

    protected static int q2(int[] iArr, int i10, int i11, int i12) {
        while (i10 <= i11) {
            int i13 = (i10 + i11) >>> 1;
            int i14 = iArr[i13];
            if (i14 == i12) {
                while (i13 > 0 && iArr[i13 - 1] == i12) {
                    i13--;
                }
                return i13;
            }
            if (i14 > i12) {
                i11 = i13 - 1;
            } else {
                i10 = i13 + 1;
            }
        }
        return -1;
    }

    private final int r2(int[][] iArr, int i10, int i11) {
        int[] iArr2 = iArr[i10];
        int i12 = iArr2 != null ? iArr2[i11] : -1;
        if (i12 != -1) {
            iArr2[2048] = iArr2[2048] - 1;
            iArr2[i11] = -1;
            if (iArr2[2048] == 0) {
                iArr[i10] = null;
            }
        }
        return i12;
    }

    private final String s2(Object[][] objArr, int i10, int i11) {
        Object[] objArr2 = objArr[i10];
        String str = objArr2 != null ? (String) objArr2[i11] : null;
        if (str != null) {
            objArr2[i11] = null;
            b bVar = (b) objArr[i10][2048];
            int i12 = bVar.f31413a - 1;
            bVar.f31413a = i12;
            if (i12 == 0) {
                objArr[i10] = null;
            }
        }
        return str;
    }

    private final void u2(int[][] iArr, int i10) {
        int[] iArr2 = new int[2049];
        iArr[i10] = iArr2;
        System.arraycopy(W, 0, iArr2, 0, 2048);
    }

    private final void v2(Object[][] objArr, int i10) {
        Object[] objArr2 = new Object[2049];
        objArr[i10] = objArr2;
        objArr2[2048] = new b();
    }

    public int A2(String str, String str2, String str3) {
        int I2 = I2((short) 10);
        int i10 = I2 >> 11;
        int i11 = I2 & 2047;
        o3(this.J, str, i10, i11);
        o3(this.K, str2, i10, i11);
        o3(this.O, str3, i10, i11);
        return I2;
    }

    public int B2(String str, String str2) {
        int I2 = I2((short) 1);
        int i10 = I2 >> 11;
        int i11 = I2 & 2047;
        o3(this.J, str2, i10, i11);
        o3(this.O, str, i10, i11);
        return I2;
    }

    public int C2(String str) {
        int I2 = I2((short) 21);
        o3(this.J, str, I2 >> 11, I2 & 2047);
        return I2;
    }

    public int D2(String str, String str2, String str3, String str4, String str5) {
        int I2 = I2((short) 6);
        int i10 = I2 >> 11;
        int i11 = I2 & 2047;
        int I22 = I2((short) 6);
        int i12 = I22 >> 11;
        int i13 = I22 & 2047;
        o3(this.J, str, i10, i11);
        o3(this.K, str2, i10, i11);
        o3(this.O, str3, i10, i11);
        n3(this.P, I22, i10, i11);
        o3(this.J, str4, i12, i13);
        o3(this.K, null, i12, i13);
        o3(this.O, null, i12, i13);
        int I23 = I2((short) 6);
        n3(this.P, I23, i12, i13);
        o3(this.J, str5, I23 >> 11, I23 & 2047);
        return I2;
    }

    public int E2(String str, String str2) {
        int I2 = I2((short) 5);
        int i10 = I2 >> 11;
        int i11 = I2 & 2047;
        o3(this.J, str, i10, i11);
        o3(this.K, str2, i10, i11);
        return I2;
    }

    public int F2(String str, String str2, String str3, String str4) {
        int I2 = I2((short) 12);
        int i10 = I2 >> 11;
        int i11 = I2 & 2047;
        int I22 = I2((short) 12);
        o3(this.J, str, i10, i11);
        o3(this.K, str2, i10, i11);
        o3(this.O, str3, i10, i11);
        n3(this.P, I22, i10, i11);
        o3(this.J, str4, I22 >> 11, I22 & 2047);
        return I2;
    }

    public int G2(String str, String str2) {
        int I2 = I2((short) 7);
        int i10 = I2 >> 11;
        int i11 = I2 & 2047;
        o3(this.J, str, i10, i11);
        o3(this.K, str2, i10, i11);
        return I2;
    }

    @Override // mb.z
    public int H() {
        return 0;
    }

    public int H2(String str, boolean z10) {
        int I2 = I2((short) 3);
        int i10 = I2 >> 11;
        int i11 = I2 & 2047;
        o3(this.K, str, i10, i11);
        n3(this.P, z10 ? 1 : 0, i10, i11);
        return I2;
    }

    protected int I2(short s10) {
        int i10 = this.H;
        int i11 = i10 >> 11;
        J2(i11);
        n3(this.I, s10, i11, i10 & 2047);
        int i12 = this.H;
        this.H = i12 + 1;
        return i12;
    }

    protected void J2(int i10) {
        int[][] iArr = this.I;
        if (iArr == null) {
            this.I = new int[32][];
            this.J = new Object[32][];
            this.K = new Object[32][];
            this.L = new int[32][];
            this.M = new int[32][];
            this.N = new int[32][];
            this.O = new Object[32][];
            this.P = new int[32][];
        } else if (iArr.length <= i10) {
            int i11 = i10 * 2;
            int[][] iArr2 = new int[i11][];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            this.I = iArr2;
            Object[][] objArr = new Object[i11][];
            System.arraycopy(this.J, 0, objArr, 0, i10);
            this.J = objArr;
            Object[][] objArr2 = new Object[i11][];
            System.arraycopy(this.K, 0, objArr2, 0, i10);
            this.K = objArr2;
            int[][] iArr3 = new int[i11][];
            System.arraycopy(this.L, 0, iArr3, 0, i10);
            this.L = iArr3;
            int[][] iArr4 = new int[i11][];
            System.arraycopy(this.M, 0, iArr4, 0, i10);
            this.M = iArr4;
            int[][] iArr5 = new int[i11][];
            System.arraycopy(this.N, 0, iArr5, 0, i10);
            this.N = iArr5;
            Object[][] objArr3 = new Object[i11][];
            System.arraycopy(this.O, 0, objArr3, 0, i10);
            this.O = objArr3;
            int[][] iArr6 = new int[i11][];
            System.arraycopy(this.P, 0, iArr6, 0, i10);
            this.P = iArr6;
        } else if (iArr[i10] != null) {
            return;
        }
        u2(this.I, i10);
        v2(this.J, i10);
        v2(this.K, i10);
        u2(this.L, i10);
        u2(this.M, i10);
        u2(this.N, i10);
        v2(this.O, i10);
        u2(this.P, i10);
    }

    public String M2(int i10) {
        if (i10 != -1) {
            return S2(Q2(Q2(i10, false), false), false);
        }
        return null;
    }

    public int N2(int i10) {
        return O2(i10, true);
    }

    public int O2(int i10, boolean z10) {
        if (i10 == -1) {
            return -1;
        }
        int i11 = i10 >> 11;
        int i12 = i10 & 2047;
        return z10 ? r2(this.M, i11, i12) : K2(this.M, i11, i12);
    }

    public int P2(int i10) {
        return Q2(i10, true);
    }

    public int Q2(int i10, boolean z10) {
        if (i10 == -1) {
            return -1;
        }
        int i11 = i10 >> 11;
        int i12 = i10 & 2047;
        return z10 ? r2(this.P, i11, i12) : K2(this.P, i11, i12);
    }

    public String R2(int i10) {
        return S2(i10, true);
    }

    public String S2(int i10, boolean z10) {
        if (i10 == -1) {
            return null;
        }
        int i11 = i10 >> 11;
        int i12 = i10 & 2047;
        return z10 ? s2(this.J, i11, i12) : L2(this.J, i11, i12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [mb.z] */
    public z T2(int i10) {
        if (i10 == -1) {
            return null;
        }
        int i11 = i10 >> 11;
        int i12 = i10 & 2047;
        int K2 = K2(this.I, i11, i12);
        if (K2 != 3 && K2 != 4) {
            r2(this.I, i11, i12);
        }
        if (K2 == 12) {
            return new a0(this, i10);
        }
        if (K2 == 21) {
            return new u(this, i10);
        }
        switch (K2) {
            case 1:
                he.j wVar = this.T ? new w(this, i10) : new v(this, i10);
                int[] iArr = this.S;
                if (iArr != null) {
                    int q22 = q2(iArr, 0, this.Q - 1, i10);
                    while (q22 != -1) {
                        String str = this.R[q22];
                        if (str != null) {
                            l3(str, wVar);
                            this.R[q22] = null;
                        }
                        q22++;
                        if (q22 >= this.Q || this.S[q22] != i10) {
                            q22 = -1;
                        }
                    }
                }
                return wVar;
            case 2:
                return this.T ? new o(this, i10) : new n(this, i10);
            case 3:
                return new c0(this, i10);
            case 4:
                return new p(this, i10);
            case 5:
                return new y(this, i10);
            case 6:
                return new x(this, i10);
            case 7:
                return new b0(this, i10);
            case 8:
                return new q(this, i10);
            case 9:
                return this;
            case 10:
                t tVar = new t(this, i10);
                this.f31340h = tVar;
                return tVar;
            default:
                throw new IllegalArgumentException("type: " + K2);
        }
    }

    public short U2(int i10) {
        return V2(i10, true);
    }

    public short V2(int i10, boolean z10) {
        if (i10 == -1) {
            return (short) -1;
        }
        int i11 = i10 >> 11;
        int i12 = i10 & 2047;
        return (short) (z10 ? r2(this.I, i11, i12) : K2(this.I, i11, i12));
    }

    public String W2(int i10) {
        return X2(i10, true);
    }

    public String X2(int i10, boolean z10) {
        if (i10 == -1) {
            return null;
        }
        int i11 = i10 >> 11;
        int i12 = i10 & 2047;
        return z10 ? s2(this.O, i11, i12) : L2(this.O, i11, i12);
    }

    public String Y2(int i10) {
        return Z2(i10, true);
    }

    @Override // mb.n0
    protected void Z0() {
        int i10 = 0;
        T0(false);
        if (this.S != null) {
            a aVar = new a();
            while (i10 < this.Q) {
                int i11 = this.S[i10];
                String str = this.R[i10];
                if (str != null) {
                    aVar.d();
                    int i12 = i11;
                    do {
                        aVar.a(i12);
                        i12 = K2(this.L, i12 >> 11, i12 & 2047);
                    } while (i12 != -1);
                    he.j jVar = this;
                    for (int e10 = aVar.e() - 2; e10 >= 0; e10--) {
                        int b10 = aVar.b(e10);
                        he.n h02 = jVar.h0();
                        while (true) {
                            if (h02 == null) {
                                break;
                            }
                            if ((h02 instanceof z) && ((z) h02).H() == b10) {
                                jVar = h02;
                                break;
                            }
                            h02 = h02.g0();
                        }
                    }
                    he.j jVar2 = jVar;
                    l3(str, jVar2);
                    this.R[i10] = null;
                    while (true) {
                        int i13 = i10 + 1;
                        if (i13 < this.Q && this.S[i13] == i11) {
                            String str2 = this.R[i13];
                            if (str2 != null) {
                                l3(str2, jVar2);
                            }
                            i10 = i13;
                        }
                    }
                }
                i10++;
            }
        }
    }

    public String Z2(int i10, boolean z10) {
        if (i10 == -1) {
            return null;
        }
        int i11 = i10 >> 11;
        int i12 = i10 & 2047;
        return z10 ? s2(this.K, i11, i12) : L2(this.K, i11, i12);
    }

    public String a3(int i10) {
        return b3(i10, true);
    }

    public String b3(int i10, boolean z10) {
        int O2;
        if (i10 == -1) {
            return null;
        }
        int i11 = i10 >> 11;
        int i12 = i10 & 2047;
        String s22 = z10 ? s2(this.K, i11, i12) : L2(this.K, i11, i12);
        if (s22 == null) {
            return null;
        }
        int K2 = K2(this.I, i11, i12);
        if (K2 != 3) {
            if (K2 == 4 && (O2 = O2(i10, false)) != -1) {
                this.U.append(s22);
                while (O2 != -1) {
                    int i13 = O2 >> 11;
                    int i14 = O2 & 2047;
                    this.V.add(L2(this.K, i13, i14));
                    O2 = K2(this.N, i13, i14);
                }
                for (int size = this.V.size() - 1; size >= 0; size--) {
                    this.U.append((String) this.V.get(size));
                }
                String stringBuffer = this.U.toString();
                this.V.clear();
                this.U.setLength(0);
                return stringBuffer;
            }
            return s22;
        }
        int f32 = f3(i10);
        if (f32 != -1 && V2(f32, false) == 3) {
            this.V.add(s22);
            do {
                int i15 = f32 >> 11;
                int i16 = f32 & 2047;
                this.V.add(L2(this.K, i15, i16));
                f32 = K2(this.N, i15, i16);
                if (f32 == -1) {
                    break;
                }
            } while (V2(f32, false) == 3);
            for (int size2 = this.V.size() - 1; size2 >= 0; size2--) {
                this.U.append((String) this.V.get(size2));
            }
            String stringBuffer2 = this.U.toString();
            this.V.clear();
            this.U.setLength(0);
            return stringBuffer2;
        }
        return s22;
    }

    public int c3(int i10, boolean z10) {
        if (i10 == -1) {
            return -1;
        }
        int i11 = i10 >> 11;
        int i12 = i10 & 2047;
        return z10 ? r2(this.L, i11, i12) : K2(this.L, i11, i12);
    }

    public int d3(int i10) {
        return e3(i10, true);
    }

    public int e3(int i10, boolean z10) {
        if (i10 == -1) {
            return -1;
        }
        int i11 = i10 >> 11;
        int i12 = i10 & 2047;
        if (K2(this.I, i11, i12) != 3) {
            return K2(this.N, i11, i12);
        }
        while (true) {
            int K2 = K2(this.N, i11, i12);
            if (K2 == -1) {
                return K2;
            }
            i11 = K2 >> 11;
            int i13 = K2 & 2047;
            if (K2(this.I, i11, i13) != 3) {
                return K2;
            }
            i12 = i13;
        }
    }

    public int f3(int i10) {
        return g3(i10, true);
    }

    public int g3(int i10, boolean z10) {
        if (i10 == -1) {
            return -1;
        }
        int i11 = i10 >> 11;
        int i12 = i10 & 2047;
        return z10 ? r2(this.N, i11, i12) : K2(this.N, i11, i12);
    }

    public Object h3(int i10) {
        if (i10 == -1) {
            return null;
        }
        int i11 = i10 >> 11;
        int i12 = i10 & 2047;
        Object[][] objArr = this.K;
        Object[] objArr2 = objArr[i11];
        Object obj = objArr2 != null ? objArr2[i12] : null;
        if (obj != null) {
            objArr2[i12] = null;
            b bVar = (b) objArr[i11][2048];
            int i13 = bVar.f31413a - 1;
            bVar.f31413a = i13;
            if (i13 == 0) {
                objArr[i11] = null;
            }
        }
        return obj;
    }

    public int i3(int i10, int i11, int i12) {
        if (i12 == -1) {
            p2(i10, i11);
            return i11;
        }
        int i13 = i12 >> 11;
        int i14 = i12 & 2047;
        int K2 = K2(this.N, i13, i14);
        n3(this.N, i11, i13, i14);
        n3(this.N, K2, i11 >> 11, i11 & 2047);
        return i11;
    }

    @Override // mb.v0
    protected void j1() {
        if (V0()) {
            Z0();
            if (!S0()) {
                return;
            }
        }
        boolean z10 = this.F;
        this.F = false;
        R0(false);
        U2(0);
        int N2 = N2(0);
        f fVar = null;
        f fVar2 = null;
        while (N2 != -1) {
            f fVar3 = (f) T2(N2);
            if (fVar2 == null) {
                fVar2 = fVar3;
            } else {
                fVar.f31307c = fVar3;
            }
            fVar3.f31384a = this;
            fVar3.L0(true);
            fVar3.f31308d = fVar;
            short t02 = fVar3.t0();
            if (t02 == 1) {
                this.f31341i = (h0) fVar3;
            } else if (t02 == 10) {
                this.f31340h = (f0) fVar3;
            }
            N2 = d3(N2);
            fVar = fVar3;
        }
        if (fVar != null) {
            this.f31431f = fVar;
            fVar.E0(true);
            g1(fVar2);
        }
        this.F = z10;
    }

    public int j3(String str) {
        if (this.H > 1) {
            int K2 = K2(this.M, 0, 0);
            while (true) {
                if (K2 == -1) {
                    K2 = -1;
                    break;
                }
                int i10 = K2 >> 11;
                int i11 = K2 & 2047;
                if (K2(this.I, i10, i11) == 10) {
                    break;
                }
                K2 = K2(this.N, i10, i11);
            }
            if (K2 == -1) {
                return -1;
            }
            int K22 = K2(this.M, K2 >> 11, K2 & 2047);
            while (K22 != -1) {
                int i12 = K22 >> 11;
                int i13 = K22 & 2047;
                if (K2(this.I, i12, i13) == 21 && L2(this.J, i12, i13) == str) {
                    return K22;
                }
                K22 = K2(this.N, i12, i13);
            }
        }
        return -1;
    }

    public void k3(String str, int i10) {
        if (this.R == null) {
            this.R = new String[64];
            this.S = new int[64];
        }
        int i11 = this.Q;
        String[] strArr = this.R;
        if (i11 == strArr.length) {
            int i12 = i11 * 2;
            String[] strArr2 = new String[i12];
            System.arraycopy(strArr, 0, strArr2, 0, i11);
            this.R = strArr2;
            int[] iArr = new int[i12];
            System.arraycopy(this.S, 0, iArr, 0, this.Q);
            this.S = iArr;
        }
        String[] strArr3 = this.R;
        int i13 = this.Q;
        strArr3[i13] = str;
        this.S[i13] = i10;
        this.Q = i13 + 1;
    }

    public void m3(int i10, int i11) {
        n3(this.M, i11, i10 >> 11, i10 & 2047);
    }

    public void p2(int i10, int i11) {
        int i12 = i10 >> 11;
        int i13 = i10 & 2047;
        int i14 = i11 >> 11;
        int i15 = i11 & 2047;
        n3(this.L, i10, i14, i15);
        n3(this.N, K2(this.M, i12, i13), i14, i15);
        n3(this.M, i11, i12, i13);
    }

    public int p3(int i10, String str, String str2, String str3, boolean z10) {
        int w22 = w2(str, str2, str3, z10);
        int i11 = w22 >> 11;
        int i12 = w22 & 2047;
        n3(this.L, i10, i11, i12);
        int i13 = i10 >> 11;
        int i14 = i10 & 2047;
        int K2 = K2(this.P, i13, i14);
        if (K2 != 0) {
            n3(this.N, K2, i11, i12);
        }
        n3(this.P, w22, i13, i14);
        return w22;
    }

    public int q3(int i10, String str, String str2, String str3, boolean z10, boolean z11, Object obj) {
        int w22 = w2(str, str2, str3, z10);
        int i11 = w22 >> 11;
        int i12 = w22 & 2047;
        n3(this.L, i10, i11, i12);
        int i13 = i10 >> 11;
        int i14 = i10 & 2047;
        int K2 = K2(this.P, i13, i14);
        if (K2 != 0) {
            n3(this.N, K2, i11, i12);
        }
        n3(this.P, w22, i13, i14);
        int K22 = K2(this.P, i11, i12);
        if (z11) {
            n3(this.P, K22 | 512, i11, i12);
            k3(L2(this.K, i11, i12), i10);
        }
        if (obj != null) {
            int I2 = I2((short) 20);
            n3(this.M, I2, i11, i12);
            o3(this.K, obj, I2 >> 11, I2 & 2047);
        }
        return w22;
    }

    public void r3(int i10, String str, String str2) {
        int Q2 = Q2(i10, false);
        if (Q2 != -1) {
            int i11 = Q2 >> 11;
            int i12 = Q2 & 2047;
            o3(this.K, str, i11, i12);
            o3(this.O, str2, i11, i12);
        }
    }

    public void s3(int i10) {
        int i11 = i10 >> 11;
        int i12 = i10 & 2047;
        n3(this.P, K2(this.P, i11, i12) | 512, i11, i12);
    }

    public int t2(int i10, boolean z10) {
        int i11 = i10 >> 11;
        int i12 = i10 & 2047;
        int i13 = this.I[i11][i12];
        int I2 = I2((short) i13);
        int i14 = I2 >> 11;
        int i15 = I2 & 2047;
        Object[][] objArr = this.J;
        o3(objArr, objArr[i11][i12], i14, i15);
        Object[][] objArr2 = this.K;
        o3(objArr2, objArr2[i11][i12], i14, i15);
        Object[][] objArr3 = this.O;
        o3(objArr3, objArr3[i11][i12], i14, i15);
        int i16 = this.P[i11][i12];
        if (i16 != -1) {
            if (i13 != 2 && i13 != 3) {
                i16 = t2(i16, false);
            }
            n3(this.P, i16, i14, i15);
        }
        if (z10) {
            int O2 = O2(i10, false);
            int i17 = -1;
            while (O2 != -1) {
                int t22 = t2(O2, z10);
                i3(I2, t22, i17);
                O2 = g3(O2, false);
                i17 = t22;
            }
        }
        return I2;
    }

    public void t3(int i10, String str) {
        int Q2 = Q2(Q2(i10, false), false);
        o3(this.K, str, Q2 >> 11, Q2 & 2047);
    }

    public void u3(int i10, String str) {
        int I2 = I2((short) 10);
        n3(this.P, I2, i10 >> 11, i10 & 2047);
        o3(this.K, str, I2 >> 11, I2 & 2047);
    }

    public void v3(int i10, Object obj) {
        o3(this.K, obj, i10 >> 11, i10 & 2047);
    }

    public int w2(String str, String str2, String str3, boolean z10) {
        int I2 = I2((short) 2);
        int i10 = I2 >> 11;
        int i11 = I2 & 2047;
        o3(this.J, str, i10, i11);
        o3(this.O, str2, i10, i11);
        o3(this.K, str3, i10, i11);
        n3(this.P, z10 ? 32 : 0, i10, i11);
        return I2;
    }

    protected final void w3(mb.a aVar, int i10) {
        boolean A1 = A1();
        U1(false);
        aVar.R0(false);
        int N2 = N2(i10);
        if (d3(N2) == -1) {
            aVar.f31294c = a3(i10);
            aVar.C0(true);
        } else {
            f fVar = null;
            int i11 = N2;
            f fVar2 = null;
            while (i11 != -1) {
                f fVar3 = (f) T2(i11);
                if (fVar == null) {
                    fVar = fVar3;
                } else {
                    fVar2.f31307c = fVar3;
                }
                fVar3.f31384a = aVar;
                fVar3.L0(true);
                fVar3.f31308d = fVar2;
                i11 = d3(i11);
                fVar2 = fVar3;
            }
            if (fVar != null) {
                aVar.f31294c = fVar2;
                fVar2.E0(true);
                aVar.f1(fVar);
            }
            aVar.C0(false);
        }
        U1(A1);
    }

    public int x2(String str) {
        int I2 = I2((short) 4);
        o3(this.K, str, I2 >> 11, I2 & 2047);
        return I2;
    }

    protected final void x3(v0 v0Var, int i10) {
        boolean A1 = A1();
        U1(false);
        v0Var.R0(false);
        int N2 = N2(i10);
        f fVar = null;
        f fVar2 = null;
        while (N2 != -1) {
            f fVar3 = (f) T2(N2);
            if (fVar == null) {
                fVar = fVar3;
            } else {
                fVar2.f31307c = fVar3;
            }
            fVar3.f31384a = v0Var;
            fVar3.L0(true);
            fVar3.f31308d = fVar2;
            N2 = d3(N2);
            fVar2 = fVar3;
        }
        if (fVar != null) {
            v0Var.f31431f = fVar2;
            fVar2.E0(true);
            v0Var.g1(fVar);
        }
        U1(A1);
    }

    @Override // mb.e0, he.g
    public he.f y() {
        return r.b();
    }

    public int y2(String str) {
        int I2 = I2((short) 8);
        o3(this.K, str, I2 >> 11, I2 & 2047);
        return I2;
    }

    public int z2() {
        return I2((short) 9);
    }

    public s(boolean z10, boolean z11) {
        super(z11);
        this.H = 0;
        this.T = false;
        this.U = new StringBuffer();
        this.V = new ArrayList();
        T0(true);
        R0(true);
        this.T = z10;
    }
}
