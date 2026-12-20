package We;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;
import p107gc.C2720d1;
import p107gc.C2738g1;
import p107gc.C2749i0;
import p107gc.C2750i1;
import p107gc.C2751i2;
import p107gc.C2759j4;
import p107gc.C2761k0;
import p107gc.C2767l0;
import p107gc.C2775m2;
import p107gc.C2779n0;
import p107gc.C2784o;
import p107gc.C2795p4;
import p107gc.C2801q4;
import p107gc.C2806r4;
import p107gc.C2810s2;
import p107gc.C2813t;
import p107gc.C2818t4;
import p107gc.C2819u;
import p107gc.C2843y;
import p107gc.C2851z1;
import p107gc.C2853z3;
import p107gc.C2854z4;
import p107gc.D0;
import p107gc.D2;
import p107gc.F;
import p107gc.F2;
import p107gc.H;
import p107gc.InterfaceC2733f2;
import p107gc.InterfaceC2815t1;
import p107gc.K1;
import p107gc.K2;
import p107gc.L;
import p107gc.M3;
import p107gc.N;
import p107gc.O3;
import p107gc.P0;
import p107gc.Q0;
import p107gc.R1;
import p107gc.S4;
import p107gc.U0;
import p107gc.U3;
import p107gc.U4;
import p107gc.V;
import p107gc.V0;
import p107gc.Y0;
import p107gc.Z;
import p107gc.d5;
import p183l7.h;

/* JADX INFO: loaded from: classes3.dex */
public class a extends We.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Class f9186p = C2851z1.a(a.class, "javax.crypto.spec.GCMParameterSpec");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F2 f9188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final V f9189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f9190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C2819u f9191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C2810s2 f9192i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f9195l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Class[] f9187d = {RC2ParameterSpec.class, RC5ParameterSpec.class, f9186p, d5.class, IvParameterSpec.class, PBEParameterSpec.class};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f9193j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9194k = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9196m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public PBEParameterSpec f9197n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f9198o = null;

    /* JADX INFO: renamed from: We.a$a, reason: collision with other inner class name */
    public static class C0124a implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Constructor f9199b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC2733f2 f9200a;

        static {
            Class clsA = C2851z1.a(a.class, "javax.crypto.AEADBadTagException");
            Constructor constructor = null;
            if (clsA != null) {
                try {
                    constructor = clsA.getConstructor(String.class);
                } catch (Exception unused) {
                }
            }
            f9199b = constructor;
        }

        public C0124a(InterfaceC2733f2 interfaceC2733f2) {
            this.f9200a = interfaceC2733f2;
        }

        @Override // We.a.c
        public final int a(int i10, byte[] bArr) throws BadPaddingException {
            BadPaddingException badPaddingException;
            try {
                return this.f9200a.a(i10, bArr);
            } catch (C2750i1 e10) {
                Constructor constructor = f9199b;
                if (constructor != null) {
                    try {
                        badPaddingException = (BadPaddingException) constructor.newInstance(e10.getMessage());
                    } catch (Exception unused) {
                        badPaddingException = null;
                    }
                    if (badPaddingException != null) {
                        throw badPaddingException;
                    }
                }
                throw new BadPaddingException(e10.getMessage());
            }
        }

        @Override // We.a.c
        public final String a() {
            return this.f9200a.b().a();
        }

        @Override // We.a.c
        public final H b() {
            return this.f9200a.b();
        }

        @Override // We.a.c
        public final void b(int i10, int i11, byte[] bArr) {
            this.f9200a.b(i10, i11, bArr);
        }

        @Override // We.a.c
        public final void c(boolean z10, InterfaceC2815t1 interfaceC2815t1) {
            this.f9200a.c(z10, interfaceC2815t1);
        }

        @Override // We.a.c
        public final boolean c() {
            return false;
        }

        @Override // We.a.c
        public final int d(int i10) {
            return this.f9200a.d(i10);
        }

        @Override // We.a.c
        public final int e(int i10) {
            return this.f9200a.e(i10);
        }

        @Override // We.a.c
        public final int f(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
            return this.f9200a.f(bArr, i10, i11, bArr2, i12);
        }
    }

    public static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C2767l0 f9201a;

        public b(H h10) {
            this.f9201a = new C2784o(h10);
        }

        public b(H h10, N n10) {
            this.f9201a = new C2784o(h10, n10);
        }

        public b(C2767l0 c2767l0) {
            this.f9201a = c2767l0;
        }

        @Override // We.a.c
        public final int a(int i10, byte[] bArr) throws BadPaddingException {
            try {
                return this.f9201a.b(i10, bArr);
            } catch (C2750i1 e10) {
                throw new BadPaddingException(e10.getMessage());
            }
        }

        @Override // We.a.c
        public final String a() {
            return this.f9201a.f28320d.a();
        }

        @Override // We.a.c
        public final H b() {
            return this.f9201a.f28320d;
        }

        @Override // We.a.c
        public final void b(int i10, int i11, byte[] bArr) {
            throw new UnsupportedOperationException("AAD is not supported in the current mode.");
        }

        @Override // We.a.c
        public final void c(boolean z10, InterfaceC2815t1 interfaceC2815t1) {
            this.f9201a.d(z10, interfaceC2815t1);
        }

        @Override // We.a.c
        public final boolean c() {
            return !(this.f9201a instanceof C2738g1);
        }

        @Override // We.a.c
        public final int d(int i10) {
            return this.f9201a.e(i10);
        }

        @Override // We.a.c
        public final int e(int i10) {
            return this.f9201a.a(i10);
        }

        @Override // We.a.c
        public final int f(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
            return this.f9201a.c(bArr, i10, i11, bArr2, i12);
        }
    }

    public interface c {
        int a(int i10, byte[] bArr);

        String a();

        H b();

        void b(int i10, int i11, byte[] bArr);

        void c(boolean z10, InterfaceC2815t1 interfaceC2815t1);

        boolean c();

        int d(int i10);

        int e(int i10);

        int f(byte[] bArr, int i10, int i11, byte[] bArr2, int i12);
    }

    public static class d extends InvalidKeyException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f9202a;

        public d(String str, Throwable th) {
            super(str);
            this.f9202a = th;
        }

        @Override // java.lang.Throwable
        public final Throwable getCause() {
            return this.f9202a;
        }
    }

    public a(V v10) {
        this.f9188e = v10.get();
        this.f9189f = v10;
        this.f9190g = new b(v10.get());
    }

    public static boolean a(String str) {
        return "CCM".equals(str) || "EAX".equals(str) || "GCM".equals(str) || "OCB".equals(str);
    }

    @Override // We.b, javax.crypto.CipherSpi
    public final int engineDoFinal(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws IllegalBlockSizeException, ShortBufferException {
        int iF;
        if (this.f9190g.e(i11) + i12 > bArr2.length) {
            throw new ShortBufferException("output buffer too short for input.");
        }
        if (i11 != 0) {
            try {
                iF = this.f9190g.f(bArr, i10, i11, bArr2, i12);
            } catch (O3 e10) {
                throw new IllegalBlockSizeException(e10.getMessage());
            } catch (Q0 e11) {
                throw new IllegalBlockSizeException(e11.getMessage());
            }
        } else {
            iF = 0;
        }
        return iF + this.f9190g.a(i12 + iF, bArr2);
    }

    @Override // We.b, javax.crypto.CipherSpi
    public final byte[] engineDoFinal(byte[] bArr, int i10, int i11) throws IllegalBlockSizeException {
        int iE = this.f9190g.e(i11);
        byte[] bArr2 = new byte[iE];
        int iF = i11 != 0 ? this.f9190g.f(bArr, i10, i11, bArr2, 0) : 0;
        try {
            int iA = iF + this.f9190g.a(iF, bArr2);
            if (iA == iE) {
                return bArr2;
            }
            byte[] bArr3 = new byte[iA];
            System.arraycopy(bArr2, 0, bArr3, 0, iA);
            return bArr3;
        } catch (Q0 e10) {
            throw new IllegalBlockSizeException(e10.getMessage());
        }
    }

    @Override // We.b, javax.crypto.CipherSpi
    public final int engineGetBlockSize() {
        this.f9188e.getClass();
        return 16;
    }

    @Override // We.b, javax.crypto.CipherSpi
    public final byte[] engineGetIV() {
        C2810s2 c2810s2 = this.f9192i;
        if (c2810s2 != null) {
            return c2810s2.f28415b;
        }
        C2819u c2819u = this.f9191h;
        if (c2819u != null) {
            return c2819u.f28430a;
        }
        return null;
    }

    @Override // We.b, javax.crypto.CipherSpi
    public final int engineGetKeySize(Key key) {
        return key.getEncoded().length * 8;
    }

    @Override // We.b, javax.crypto.CipherSpi
    public final int engineGetOutputSize(int i10) {
        return this.f9190g.e(i10);
    }

    @Override // We.b, javax.crypto.CipherSpi
    public final AlgorithmParameters engineGetParameters() {
        if (this.f9204b == null) {
            PBEParameterSpec pBEParameterSpec = this.f9197n;
            U0 u10 = this.f9205c;
            if (pBEParameterSpec != null) {
                try {
                    AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance((String) null, u10.f27981a);
                    this.f9204b = algorithmParameters;
                    algorithmParameters.init(this.f9197n);
                } catch (Exception unused) {
                    return null;
                }
            } else if (this.f9192i != null) {
                try {
                    AlgorithmParameters algorithmParameters2 = AlgorithmParameters.getInstance("GCM", u10.f27981a);
                    this.f9204b = algorithmParameters2;
                    C2810s2 c2810s2 = this.f9192i;
                    algorithmParameters2.init(new C2795p4(c2810s2.f28415b, c2810s2.f28417d / 8).d());
                } catch (Exception e10) {
                    throw new RuntimeException(e10.toString());
                }
            } else if (this.f9191h != null) {
                String strA = this.f9190g.b().a();
                if (strA.indexOf(47) >= 0) {
                    strA = strA.substring(0, strA.indexOf(47));
                }
                try {
                    AlgorithmParameters algorithmParameters3 = AlgorithmParameters.getInstance(strA, u10.f27981a);
                    this.f9204b = algorithmParameters3;
                    algorithmParameters3.init(new IvParameterSpec(this.f9191h.f28430a));
                } catch (Exception e11) {
                    throw new RuntimeException(e11.toString());
                }
            }
        }
        return this.f9204b;
    }

    @Override // We.b, javax.crypto.CipherSpi
    public final void engineInit(int i10, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec parameterSpec = null;
        if (algorithmParameters != null) {
            int i11 = 0;
            while (true) {
                Class[] clsArr = this.f9187d;
                if (i11 == clsArr.length) {
                    break;
                }
                Class cls = clsArr[i11];
                if (cls != null) {
                    try {
                        parameterSpec = algorithmParameters.getParameterSpec(cls);
                        break;
                    } catch (Exception unused) {
                        continue;
                        i11++;
                    }
                }
                i11++;
            }
            if (parameterSpec == null) {
                throw new InvalidAlgorithmParameterException("can't handle parameter " + algorithmParameters.toString());
            }
        }
        engineInit(i10, key, parameterSpec, secureRandom);
        this.f9204b = algorithmParameters;
    }

    @Override // We.b, javax.crypto.CipherSpi
    public final void engineInit(int i10, Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            engineInit(i10, key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException e10) {
            throw new InvalidKeyException(e10.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:188:0x0335 A[Catch: Exception -> 0x032c, TryCatch #0 {Exception -> 0x032c, blocks: (B:183:0x0315, B:184:0x032b, B:187:0x032e, B:189:0x033a, B:191:0x0340, B:193:0x0344, B:188:0x0335), top: B:201:0x030b }] */
    /* JADX WARN: Code duplicated, block: B:78:0x015b A[PHI: r8
      0x015b: PHI (r8v8 gc.t1) = (r8v42 gc.t1), (r8v43 gc.t1) binds: [B:77:0x0159, B:43:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [We.a$c] */
    /* JADX WARN: Type inference failed for: r0v21, types: [We.a$c] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v15, types: [gc.Y0, gc.t1] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [gc.F] */
    /* JADX WARN: Type inference failed for: r8v18, types: [gc.u] */
    /* JADX WARN: Type inference failed for: r8v20, types: [gc.t1] */
    /* JADX WARN: Type inference failed for: r8v21, types: [gc.t1] */
    /* JADX WARN: Type inference failed for: r8v22, types: [gc.t1] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25, types: [gc.s2] */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v40 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v9, types: [gc.t1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // We.b, javax.crypto.CipherSpi
    public final void engineInit(int i10, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        InterfaceC2815t1 interfaceC2815t1D;
        InterfaceC2815t1 interfaceC2815t1;
        ?? y10;
        InterfaceC2815t1 interfaceC2815t1D2;
        this.f9197n = null;
        this.f9204b = null;
        this.f9192i = null;
        if (!(key instanceof SecretKey)) {
            throw new InvalidKeyException(p246p8.a.h(key != null ? key.getAlgorithm() : null, " not suitable for symmetric enryption.", new StringBuilder("Key for algorithm ")));
        }
        F2 f10 = this.f9188e;
        if (algorithmParameterSpec == null) {
            f10.getClass();
        }
        int i11 = this.f9193j;
        if (i11 == 2) {
            try {
                SecretKey secretKey = (SecretKey) key;
                if (algorithmParameterSpec instanceof PBEParameterSpec) {
                    this.f9197n = (PBEParameterSpec) algorithmParameterSpec;
                }
                boolean z10 = secretKey instanceof PBEKey;
                if (z10 && this.f9197n == null) {
                    PBEKey pBEKey = (PBEKey) secretKey;
                    if (pBEKey.getSalt() == null) {
                        throw new InvalidAlgorithmParameterException("PBEKey requires parameters to specify salt");
                    }
                    this.f9197n = new PBEParameterSpec(pBEKey.getSalt(), pBEKey.getIterationCount());
                }
                if (this.f9197n == null && !z10) {
                    throw new InvalidKeyException("Algorithm requires a PBE key");
                }
                if (key instanceof R1) {
                    ((R1) key).getClass();
                    interfaceC2815t1D = C2813t.d(secretKey.getEncoded(), 2, this.f9194k * 8, this.f9197n, this.f9190g.a());
                } else {
                    interfaceC2815t1D = C2813t.d(secretKey.getEncoded(), 2, this.f9194k * 8, this.f9197n, this.f9190g.a());
                }
                boolean z11 = interfaceC2815t1D instanceof C2819u;
                y10 = interfaceC2815t1D;
                interfaceC2815t1 = interfaceC2815t1D;
                if (z11) {
                    y10 = interfaceC2815t1D2;
                    interfaceC2815t1 = interfaceC2815t1D2;
                    this.f9191h = (C2819u) interfaceC2815t1;
                    y10 = interfaceC2815t1;
                }
            } catch (Exception unused) {
                throw new InvalidKeyException("PKCS12 requires a SecretKey/PBEKey");
            }
        } else {
            if (key instanceof C2759j4) {
                C2759j4 c2759j4 = (C2759j4) key;
                if (algorithmParameterSpec instanceof PBEParameterSpec) {
                    this.f9197n = (PBEParameterSpec) algorithmParameterSpec;
                }
                if ((c2759j4 instanceof C2806r4) && this.f9197n == null) {
                    ((C2806r4) c2759j4).getClass();
                    this.f9197n = new PBEParameterSpec(null, 0);
                }
                c2759j4.getClass();
                throw null;
            }
            if (key instanceof R1) {
                ((R1) key).getClass();
                if (!(algorithmParameterSpec instanceof PBEParameterSpec)) {
                    throw new InvalidAlgorithmParameterException("PBE requires PBE parameters to be set.");
                }
                this.f9197n = (PBEParameterSpec) algorithmParameterSpec;
                this.f9190g.b().a();
                if (algorithmParameterSpec == null || !(algorithmParameterSpec instanceof PBEParameterSpec)) {
                    throw new IllegalArgumentException("Need a PBEParameter spec with a PBE key.");
                }
                C2813t.g(0);
                throw null;
            }
            if (key instanceof PBEKey) {
                this.f9197n = (PBEParameterSpec) algorithmParameterSpec;
                interfaceC2815t1D2 = C2813t.d(((PBEKey) key).getEncoded(), this.f9193j, this.f9194k * 8, this.f9197n, this.f9190g.a());
                if (interfaceC2815t1D2 instanceof C2819u) {
                    y10 = interfaceC2815t1D2;
                    interfaceC2815t1 = interfaceC2815t1D2;
                    this.f9191h = (C2819u) interfaceC2815t1;
                    y10 = interfaceC2815t1;
                }
            } else {
                if (i11 == 0 || i11 == 4 || i11 == 1 || i11 == 5) {
                    throw new InvalidKeyException("Algorithm requires a PBE key");
                }
                y10 = new C2801q4(key.getEncoded());
            }
        }
        y10 = interfaceC2815t1D2;
        interfaceC2815t1 = interfaceC2815t1D2;
        if (algorithmParameterSpec instanceof C2775m2) {
            if (!a(this.f9198o) && !(this.f9190g instanceof C0124a)) {
                throw new InvalidAlgorithmParameterException("AEADParameterSpec can only be used with AEAD modes.");
            }
            C2775m2 c2775m2 = (C2775m2) algorithmParameterSpec;
            y10 = new C2810s2(y10 instanceof C2819u ? (C2801q4) ((C2819u) y10).f28431b : (C2801q4) y10, c2775m2.f28338b, c2775m2.getIV(), C2761k0.d(c2775m2.f28337a));
            this.f9192i = y10;
        } else if (algorithmParameterSpec instanceof IvParameterSpec) {
            if (this.f9194k != 0) {
                IvParameterSpec ivParameterSpec = (IvParameterSpec) algorithmParameterSpec;
                if (ivParameterSpec.getIV().length != this.f9194k && !(this.f9190g instanceof C0124a) && this.f9196m) {
                    throw new InvalidAlgorithmParameterException(h.g(new StringBuilder("IV must be "), this.f9194k, " bytes long."));
                }
                y10 = y10 instanceof C2819u ? new C2819u(((C2819u) y10).f28431b, ivParameterSpec.getIV()) : new C2819u(y10, ivParameterSpec.getIV());
                this.f9191h = y10;
            } else {
                String str = this.f9198o;
                if (str != null && str.equals("ECB")) {
                    throw new InvalidAlgorithmParameterException("ECB mode does not use an IV");
                }
            }
        } else if (algorithmParameterSpec instanceof d5) {
            C2801q4 c2801q4 = new C2801q4(key.getEncoded());
            ((d5) algorithmParameterSpec).getClass();
            y10 = new F(c2801q4, null);
        } else if (algorithmParameterSpec instanceof RC2ParameterSpec) {
            RC2ParameterSpec rC2ParameterSpec = (RC2ParameterSpec) algorithmParameterSpec;
            y10 = new Y0(key.getEncoded(), rC2ParameterSpec.getEffectiveKeyBits());
            if (rC2ParameterSpec.getIV() != null && this.f9194k != 0) {
                C2819u c2819u = new C2819u(y10, rC2ParameterSpec.getIV());
                this.f9191h = c2819u;
                y10 = c2819u;
            }
        } else {
            if (algorithmParameterSpec instanceof RC5ParameterSpec) {
                new C2720d1(key.getEncoded(), ((RC5ParameterSpec) algorithmParameterSpec).getRounds());
                f10.getClass();
                throw new InvalidAlgorithmParameterException("RC5 parameters passed to a cipher that is not RC5.");
            }
            Class cls = f9186p;
            if (cls == null || !cls.isInstance(algorithmParameterSpec)) {
                if (algorithmParameterSpec != null && !(algorithmParameterSpec instanceof PBEParameterSpec)) {
                    throw new InvalidAlgorithmParameterException("unknown parameter type.");
                }
            } else {
                if (!a(this.f9198o) && !(this.f9190g instanceof C0124a)) {
                    throw new InvalidAlgorithmParameterException("GCMParameterSpec can only be used with AEAD modes.");
                }
                try {
                    Method declaredMethod = cls.getDeclaredMethod("getTLen", null);
                    Method declaredMethod2 = cls.getDeclaredMethod("getIV", null);
                    boolean z12 = y10 instanceof C2819u;
                    ?? r10 = y10;
                    if (z12) {
                        r10 = ((C2819u) y10).f28431b;
                    }
                    C2810s2 c2810s2 = new C2810s2((C2801q4) r10, ((Integer) declaredMethod.invoke(algorithmParameterSpec, null)).intValue(), (byte[]) declaredMethod2.invoke(algorithmParameterSpec, null));
                    this.f9192i = c2810s2;
                    y10 = c2810s2;
                } catch (Exception unused2) {
                    throw new InvalidAlgorithmParameterException("Cannot process GCMParameterSpec.");
                }
            }
        }
        ?? c2843y = y10;
        if (this.f9194k != 0 && !(y10 instanceof C2819u) && !(y10 instanceof C2810s2)) {
            SecureRandom secureRandom2 = secureRandom == null ? new SecureRandom() : secureRandom;
            if (i10 == 1 || i10 == 3) {
                byte[] bArr = new byte[this.f9194k];
                secureRandom2.nextBytes(bArr);
                C2819u c2819u2 = new C2819u(y10, bArr);
                this.f9191h = c2819u2;
                c2843y = c2819u2;
            } else if (this.f9190g.b().a().indexOf("PGPCFB") < 0) {
                c2843y = y10;
                throw new InvalidAlgorithmParameterException("no IV set when one expected");
            }
        }
        if (secureRandom != null && this.f9195l) {
            c2843y = new C2843y(c2843y, secureRandom);
        }
        try {
            if (i10 == 1) {
                this.f9190g.c(true, c2843y);
            } else {
                if (i10 != 2) {
                    if (i10 == 3) {
                        this.f9190g.c(true, c2843y);
                    } else if (i10 != 4) {
                        throw new InvalidParameterException("unknown opmode " + i10 + " passed");
                    }
                }
                this.f9190g.c(false, c2843y);
            }
            c cVar = this.f9190g;
            if ((cVar instanceof C0124a) && this.f9192i == null) {
                this.f9192i = new C2810s2((C2801q4) this.f9191h.f28431b, ((C0124a) cVar).f9200a.c().length * 8, this.f9191h.f28430a);
            }
        } catch (Exception e10) {
            throw new d(e10.getMessage(), e10);
        }
    }

    @Override // We.b, javax.crypto.CipherSpi
    public final void engineSetMode(String str) throws NoSuchAlgorithmException {
        c c0124a;
        b bVar;
        String strD = L.d(str);
        this.f9198o = strD;
        boolean zEquals = strD.equals("ECB");
        F2 f10 = this.f9188e;
        if (zEquals) {
            this.f9194k = 0;
            c0124a = new b(f10);
        } else if (this.f9198o.equals("CBC")) {
            f10.getClass();
            this.f9194k = 16;
            c0124a = new b(new D0(f10));
        } else if (this.f9198o.startsWith("OFB")) {
            f10.getClass();
            this.f9194k = 16;
            if (this.f9198o.length() != 3) {
                bVar = new b(new K2(f10, Integer.parseInt(this.f9198o.substring(3))));
                c0124a = bVar;
            } else {
                f10.getClass();
                c0124a = new b(new K2(f10, 128));
            }
        } else if (this.f9198o.startsWith("CFB")) {
            f10.getClass();
            this.f9194k = 16;
            if (this.f9198o.length() != 3) {
                bVar = new b(new V0(f10, Integer.parseInt(this.f9198o.substring(3))));
                c0124a = bVar;
            } else {
                f10.getClass();
                c0124a = new b(new V0(f10, 128));
            }
        } else if (this.f9198o.startsWith("PGP")) {
            boolean zEqualsIgnoreCase = this.f9198o.equalsIgnoreCase("PGPCFBwithIV");
            f10.getClass();
            this.f9194k = 16;
            bVar = new b(new C2854z4(f10, zEqualsIgnoreCase));
            c0124a = bVar;
        } else if (this.f9198o.equalsIgnoreCase("OpenPGPCFB")) {
            this.f9194k = 0;
            c0124a = new b(new C2853z3(f10));
        } else if (this.f9198o.startsWith("SIC") || this.f9198o.startsWith("CTR")) {
            f10.getClass();
            this.f9194k = 16;
            this.f9196m = false;
            c0124a = new b(new C2767l0(new U4(f10)));
        } else if (this.f9198o.startsWith("GOFB")) {
            f10.getClass();
            this.f9194k = 16;
            c0124a = new b(new C2767l0(new S4(f10)));
        } else if (this.f9198o.startsWith("GCFB")) {
            f10.getClass();
            this.f9194k = 16;
            c0124a = new b(new C2767l0(new M3(f10)));
        } else if (this.f9198o.startsWith("CTS")) {
            f10.getClass();
            this.f9194k = 16;
            c0124a = new b(new C2738g1(new D0(f10)));
        } else if (this.f9198o.startsWith("CCM")) {
            this.f9194k = 13;
            c0124a = new C0124a(new P0(f10));
        } else if (this.f9198o.startsWith("OCB")) {
            V v10 = this.f9189f;
            if (v10 == null) {
                throw new NoSuchAlgorithmException("can't support mode ".concat(str));
            }
            this.f9194k = 15;
            c0124a = new C0124a(new D2(f10, v10.get()));
        } else if (this.f9198o.startsWith("EAX")) {
            f10.getClass();
            this.f9194k = 16;
            c0124a = new C0124a(new C2751i2(f10));
        } else {
            if (!this.f9198o.startsWith("GCM")) {
                throw new NoSuchAlgorithmException("can't support mode ".concat(str));
            }
            f10.getClass();
            this.f9194k = 16;
            c0124a = new C0124a(new U3(f10));
        }
        this.f9190g = c0124a;
    }

    @Override // We.b, javax.crypto.CipherSpi
    public final void engineSetPadding(String str) throws NoSuchPaddingException {
        b bVar;
        b bVar2;
        String strD = L.d(str);
        if (strD.equals("NOPADDING")) {
            if (!this.f9190g.c()) {
                return;
            } else {
                bVar2 = new b(new C2767l0(this.f9190g.b()));
            }
        } else {
            if (!strD.equals("WITHCTS")) {
                this.f9195l = true;
                if (a(this.f9198o)) {
                    throw new NoSuchPaddingException("Only NoPadding can be used with AEAD modes.");
                }
                if (strD.equals("PKCS5PADDING") || strD.equals("PKCS7PADDING")) {
                    bVar = new b(this.f9190g.b());
                } else if (strD.equals("ZEROBYTEPADDING")) {
                    bVar2 = new b(this.f9190g.b(), new C2818t4());
                } else if (strD.equals("ISO10126PADDING") || strD.equals("ISO10126-2PADDING")) {
                    bVar = new b(this.f9190g.b(), new C2749i0());
                } else if (strD.equals("X9.23PADDING") || strD.equals("X923PADDING")) {
                    bVar = new b(this.f9190g.b(), new K1());
                } else if (strD.equals("ISO7816-4PADDING") || strD.equals("ISO9797-1PADDING")) {
                    bVar = new b(this.f9190g.b(), new C2779n0());
                } else {
                    if (!strD.equals("TBCPADDING")) {
                        throw new NoSuchPaddingException(android.support.v4.media.session.c.k("Padding ", str, " unknown."));
                    }
                    bVar2 = new b(this.f9190g.b(), new Z());
                }
                this.f9190g = bVar;
                return;
            }
            bVar2 = new b(new C2738g1(this.f9190g.b()));
        }
        this.f9190g = bVar2;
    }

    @Override // We.b, javax.crypto.CipherSpi
    public final int engineUpdate(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws ShortBufferException {
        if (this.f9190g.d(i11) + i12 > bArr2.length) {
            throw new ShortBufferException("output buffer too short for input.");
        }
        try {
            return this.f9190g.f(bArr, i10, i11, bArr2, i12);
        } catch (Q0 e10) {
            throw new IllegalStateException(e10.toString());
        }
    }

    @Override // We.b, javax.crypto.CipherSpi
    public final byte[] engineUpdate(byte[] bArr, int i10, int i11) {
        int iD = this.f9190g.d(i11);
        if (iD <= 0) {
            this.f9190g.f(bArr, i10, i11, null, 0);
            return null;
        }
        byte[] bArr2 = new byte[iD];
        int iF = this.f9190g.f(bArr, i10, i11, bArr2, 0);
        if (iF == 0) {
            return null;
        }
        if (iF == iD) {
            return bArr2;
        }
        byte[] bArr3 = new byte[iF];
        System.arraycopy(bArr2, 0, bArr3, 0, iF);
        return bArr3;
    }

    @Override // javax.crypto.CipherSpi
    public final void engineUpdateAAD(ByteBuffer byteBuffer) {
        engineUpdateAAD(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.limit() - byteBuffer.position());
    }

    @Override // javax.crypto.CipherSpi
    public final void engineUpdateAAD(byte[] bArr, int i10, int i11) {
        this.f9190g.b(i10, i11, bArr);
    }
}
