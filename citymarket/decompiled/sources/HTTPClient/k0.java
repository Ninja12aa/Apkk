package HTTPClient;

import com.google.api.client.http.HttpMethods;
import com.medallia.digital.mobilesdk.o2;

/* loaded from: classes.dex */
public final class k0 implements p0, Cloneable {

    /* renamed from: l, reason: collision with root package name */
    private static final h0[] f124l = new h0[0];

    /* renamed from: a, reason: collision with root package name */
    private r f125a;

    /* renamed from: b, reason: collision with root package name */
    private String f126b;

    /* renamed from: c, reason: collision with root package name */
    private String f127c;

    /* renamed from: d, reason: collision with root package name */
    private h0[] f128d;

    /* renamed from: e, reason: collision with root package name */
    private byte[] f129e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f130f;

    /* renamed from: g, reason: collision with root package name */
    long f131g = 0;

    /* renamed from: h, reason: collision with root package name */
    int f132h = 0;

    /* renamed from: i, reason: collision with root package name */
    boolean f133i = false;

    /* renamed from: j, reason: collision with root package name */
    boolean f134j = false;

    /* renamed from: k, reason: collision with root package name */
    boolean f135k = false;

    public k0(r rVar, String str, String str2, h0[] h0VarArr, byte[] bArr, v vVar, boolean z10) {
        this.f125a = rVar;
        this.f126b = str;
        i(str2);
        g(h0VarArr);
        this.f129e = bArr;
        this.f130f = z10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0022, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final boolean d(String str) {
        int length = str.length();
        char c10 = 0;
        for (int i10 = 0; i10 < length && (c10 = str.charAt(i10)) != ':' && c10 != '/' && c10 != '?' && c10 != '#'; i10++) {
        }
        return false;
    }

    @Override // HTTPClient.p0
    public h0[] a() {
        return this.f128d;
    }

    @Override // HTTPClient.p0
    public boolean b() {
        return this.f130f;
    }

    @Override // HTTPClient.p0
    public String c() {
        return this.f127c;
    }

    public Object clone() {
        try {
            k0 k0Var = (k0) super.clone();
            h0[] h0VarArr = new h0[this.f128d.length];
            k0Var.f128d = h0VarArr;
            h0[] h0VarArr2 = this.f128d;
            System.arraycopy(h0VarArr2, 0, h0VarArr, 0, h0VarArr2.length);
            return k0Var;
        } catch (CloneNotSupportedException e10) {
            throw new InternalError(e10.toString());
        }
    }

    public void e(r rVar) {
        this.f125a = rVar;
    }

    public void f(byte[] bArr) {
        this.f129e = bArr;
    }

    public void g(h0[] h0VarArr) {
        if (h0VarArr != null) {
            this.f128d = h0VarArr;
        } else {
            this.f128d = f124l;
        }
    }

    @Override // HTTPClient.p0
    public r getConnection() {
        return this.f125a;
    }

    @Override // HTTPClient.p0
    public byte[] getData() {
        return this.f129e;
    }

    @Override // HTTPClient.p0
    public String getMethod() {
        return this.f126b;
    }

    @Override // HTTPClient.p0
    public v getStream() {
        return null;
    }

    public void h(String str) {
        this.f126b = str;
    }

    public void i(String str) {
        if (str == null || str.trim().length() <= 0) {
            this.f127c = o2.f23978c;
            return;
        }
        String trim = str.trim();
        if (trim.charAt(0) != '/' && !trim.equals("*") && !this.f126b.equals(HttpMethods.CONNECT) && !d(trim)) {
            trim = o2.f23978c + trim;
        }
        this.f127c = trim;
    }

    public void j(v vVar) {
    }

    public String toString() {
        return k0.class.getName() + ": " + this.f126b + " " + this.f127c;
    }
}
