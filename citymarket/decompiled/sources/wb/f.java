package wb;

/* loaded from: classes3.dex */
public class f extends hc.k {

    /* renamed from: h, reason: collision with root package name */
    private a f35543h;

    static final class a {

        /* renamed from: d, reason: collision with root package name */
        private final he.j f35547d;

        /* renamed from: e, reason: collision with root package name */
        private final hc.q f35548e;

        /* renamed from: a, reason: collision with root package name */
        String[] f35544a = new String[32];

        /* renamed from: b, reason: collision with root package name */
        int f35545b = 0;

        /* renamed from: c, reason: collision with root package name */
        boolean f35546c = false;

        /* renamed from: f, reason: collision with root package name */
        private final ic.c f35549f = new ic.c();

        a(he.j jVar, hc.q qVar) {
            this.f35547d = jVar;
            this.f35548e = qVar;
        }

        private void a(String str, String str2) {
            int i10 = this.f35545b;
            String[] strArr = this.f35544a;
            if (i10 == strArr.length) {
                String[] strArr2 = new String[i10 * 2];
                System.arraycopy(strArr, 0, strArr2, 0, i10);
                this.f35544a = strArr2;
            }
            String[] strArr3 = this.f35544a;
            int i11 = this.f35545b;
            strArr3[i11] = str;
            this.f35545b = i11 + 2;
            strArr3[i11 + 1] = str2;
        }

        private void c(ic.c cVar, he.n nVar) {
            String g10 = nVar.g();
            String T = nVar.T();
            String U = nVar.U();
            String P = nVar.P();
            cVar.f29468a = g10 != null ? this.f35548e.a(g10) : hc.y.f28836a;
            cVar.f29469b = T != null ? this.f35548e.a(T) : hc.y.f28836a;
            cVar.f29470c = U != null ? this.f35548e.a(U) : hc.y.f28836a;
            cVar.f29471d = (P == null || P.length() <= 0) ? null : this.f35548e.a(P);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
        
            if (r5.length() != 0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
        
            r8 = r9.f35548e.a(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
        
            a(r4, r8);
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0056, code lost:
        
            if (r5.length() != 0) goto L19;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void b() {
            String str;
            he.n nVar = this.f35547d;
            if (nVar == null) {
                return;
            }
            while (true) {
                nVar = nVar.z();
                if (nVar == null) {
                    return;
                }
                if (1 == nVar.t0()) {
                    he.m e10 = nVar.e();
                    int length = e10.getLength();
                    for (int i10 = 0; i10 < length; i10++) {
                        he.a aVar = (he.a) e10.d(i10);
                        String value = aVar.getValue();
                        if (value == null) {
                            value = hc.y.f28836a;
                        }
                        c(this.f35549f, aVar);
                        ic.c cVar = this.f35549f;
                        if (cVar.f29471d == ic.b.f29467b) {
                            String str2 = null;
                            if (cVar.f29468a == hc.y.f28838c) {
                                str = cVar.f29469b;
                            } else {
                                str = hc.y.f28836a;
                            }
                        }
                    }
                }
            }
        }

        String d(String str) {
            for (int i10 = 0; i10 < this.f35545b; i10 += 2) {
                String[] strArr = this.f35544a;
                if (strArr[i10] == str) {
                    return strArr[i10 + 1];
                }
            }
            return null;
        }
    }

    public f(he.j jVar, hc.q qVar) {
        he.g r02;
        this.f35543h = null;
        if (jVar == null || (jVar instanceof zb.f) || (r02 = jVar.r0()) == null || jVar == r02.G()) {
            return;
        }
        this.f35543h = new a(jVar, qVar);
    }

    @Override // hc.k, ic.b
    public String e(String str) {
        a aVar;
        String e10 = super.e(str);
        if (e10 != null || (aVar = this.f35543h) == null) {
            return e10;
        }
        if (!aVar.f35546c) {
            aVar.b();
            this.f35543h.f35546c = true;
        }
        return (this.f35543h.f35545b <= 0 || i(str)) ? e10 : this.f35543h.d(str);
    }

    public String[] j() {
        int i10;
        int i11;
        if (this.f28772f < 3 || (i11 = this.f28770d - (i10 = this.f28771e[3])) <= 0) {
            return null;
        }
        String[] strArr = new String[i11];
        System.arraycopy(this.f28769c, i10, strArr, 0, i11);
        return strArr;
    }

    public void k() {
        if (this.f28772f >= 3) {
            this.f28772f = 3;
            this.f28770d = this.f28771e[3];
        }
    }

    public void l(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        d();
        int length = this.f28770d + strArr.length;
        String[] strArr2 = this.f28769c;
        if (strArr2.length < length) {
            String[] strArr3 = new String[length];
            System.arraycopy(strArr2, 0, strArr3, 0, strArr2.length);
            this.f28769c = strArr3;
        }
        System.arraycopy(strArr, 0, this.f28769c, this.f28770d, strArr.length);
        this.f28770d = length;
    }

    public f(f fVar) {
        this.f35543h = null;
        this.f35543h = fVar.f35543h;
        int i10 = fVar.f28770d;
        this.f28770d = i10;
        if (this.f28769c.length < i10) {
            this.f28769c = new String[i10];
        }
        System.arraycopy(fVar.f28769c, 0, this.f28769c, 0, i10);
        int i11 = fVar.f28772f;
        this.f28772f = i11;
        if (this.f28771e.length <= i11) {
            this.f28771e = new int[i11 + 1];
        }
        System.arraycopy(fVar.f28771e, 0, this.f28771e, 0, i11 + 1);
    }
}
