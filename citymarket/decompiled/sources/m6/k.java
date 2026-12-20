package m6;

import h2.u0;
import java.util.Date;
import java.util.UUID;

/* loaded from: classes.dex */
public class k extends b {

    /* renamed from: g, reason: collision with root package name */
    boolean f31134g;

    /* renamed from: h, reason: collision with root package name */
    boolean f31135h;

    /* renamed from: i, reason: collision with root package name */
    Object[] f31136i;

    /* renamed from: j, reason: collision with root package name */
    n6.h f31137j;

    /* renamed from: k, reason: collision with root package name */
    m f31138k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f31139l;

    /* renamed from: m, reason: collision with root package name */
    private int f31140m;

    class a implements p {

        /* renamed from: a, reason: collision with root package name */
        private final String[] f31141a;

        /* renamed from: b, reason: collision with root package name */
        private final n6.a f31142b;

        /* renamed from: c, reason: collision with root package name */
        String[] f31143c = null;

        a(n6.a aVar, String[] strArr) {
            this.f31142b = aVar;
            this.f31141a = strArr;
        }

        @Override // m6.p
        public void a(int i10, String str, int i11) {
        }

        @Override // m6.p
        public void c(int i10, String str, int i11) {
        }

        @Override // m6.p
        public void d(int i10, String str, boolean z10) {
        }

        @Override // m6.p
        public void e(int i10, Date date, boolean z10) {
        }

        @Override // m6.p
        public void h(int i10, String str) {
        }

        @Override // m6.p
        public void i(int i10, String str, int i11, boolean z10) {
        }

        @Override // m6.p
        public void p(int i10, UUID uuid) {
        }

        @Override // m6.p
        public void setByte(int i10, byte b10) {
        }

        @Override // m6.p
        public void setInt(int i10, int i11) {
        }

        @Override // m6.p
        public void setLong(int i10, long j10) {
        }

        @Override // m6.p
        public void setNull(int i10, int i11) {
        }

        @Override // m6.p
        public void setShort(int i10, short s10) {
        }
    }

    public k(String str, String str2, boolean z10, int i10) {
        super(str, str2, i10);
        this.f31135h = false;
        this.f31139l = false;
        this.f31134g = z10;
    }

    private Object[] i(byte[] bArr, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length + bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            objArr2[i10] = new Byte(bArr[i10]);
        }
        System.arraycopy(objArr, 0, objArr2, bArr.length, objArr.length);
        return objArr2;
    }

    @Override // m6.b
    protected void a() {
        n6.h hVar = this.f31137j;
        if (hVar != null) {
            hVar.close();
            this.f31137j = null;
        }
    }

    @Override // m6.b
    public boolean e() {
        return this.f31134g;
    }

    @Override // m6.b
    void f(k6.b bVar, k6.a aVar) {
        this.f31137j = (n6.h) this.f31106f.n(this.f31135h);
    }

    @Override // m6.b
    byte[] g(int i10, k6.b bVar, k6.a aVar, Object[] objArr) {
        byte[] bArr;
        g gVar = (g) bVar;
        n6.a aVar2 = (n6.a) aVar;
        a();
        String[] strArr = {this.f31103c};
        if (this.f31104d) {
            m mVar = this.f31138k;
            u0 u0Var = gVar.f31123b;
            Object[] d10 = mVar.d(i10, u0Var, gVar.f31124c, u0Var.j(), gVar.l());
            strArr[0] = (String) d10[0];
            bArr = (byte[]) d10[1];
        } else {
            bArr = null;
        }
        m mVar2 = this.f31138k;
        if (mVar2 != null) {
            a aVar3 = new a(aVar2, strArr);
            if (bArr != null) {
                objArr = i(bArr, objArr);
            }
            mVar2.h(i10, aVar3, objArr);
        }
        k6.h c10 = v.c(gVar, this.f31102b, strArr[0], this.f31134g);
        this.f31106f = c10;
        int i11 = this.f31140m;
        if (i11 != 0) {
            c10.setFetchSize(i11);
        }
        return bArr;
    }

    void h() {
        for (int length = this.f31136i.length - 1; length >= 0; length--) {
            Object obj = this.f31136i[length];
            if (obj instanceof byte[]) {
                ((byte[]) obj)[0] = 0;
            } else if (obj instanceof short[]) {
                ((short[]) obj)[0] = 0;
            } else if (obj instanceof int[]) {
                ((int[]) obj)[0] = 0;
            } else if (obj instanceof long[]) {
                ((long[]) obj)[0] = 0;
            } else if (obj instanceof float[]) {
                ((float[]) obj)[0] = 0.0f;
            } else if (obj instanceof double[]) {
                ((double[]) obj)[0] = 0.0d;
            } else if (obj instanceof String[]) {
                ((String[]) obj)[0] = "";
            } else if (obj instanceof Date[]) {
                ((Date[]) obj)[0] = h2.g.D1();
            }
        }
    }

    boolean j(n6.a aVar) {
        return this.f31137j.next();
    }

    public void k(Object[] objArr) {
        this.f31136i = objArr;
    }

    public k(String str, String str2, boolean z10, int i10, boolean z11, m mVar, int i11, int i12, boolean z12) {
        this(str, str2, z10, i10);
        this.f31135h = z11;
        this.f31138k = mVar;
        this.f31104d = str2.equalsIgnoreCase("scmdbuf");
        this.f31140m = i11;
        this.f31139l = z12;
    }
}
