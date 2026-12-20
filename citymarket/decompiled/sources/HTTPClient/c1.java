package HTTPClient;

import com.google.common.net.HttpHeaders;
import java.io.IOException;

/* loaded from: classes.dex */
class c1 implements t {

    /* renamed from: a, reason: collision with root package name */
    private String f71a;

    /* renamed from: b, reason: collision with root package name */
    private String f72b;

    /* renamed from: c, reason: collision with root package name */
    private String f73c;

    /* renamed from: d, reason: collision with root package name */
    private String f74d;

    /* renamed from: e, reason: collision with root package name */
    private String f75e;

    /* renamed from: f, reason: collision with root package name */
    private q0 f76f;

    public c1(String str, String str2, String str3, String str4, String str5, q0 q0Var) {
        this.f71a = str;
        this.f72b = str2;
        this.f73c = str3;
        this.f74d = str4;
        this.f75e = str5;
        this.f76f = q0Var;
    }

    private static final String b(String str, q0 q0Var) {
        String a10 = q0Var.a(str);
        String b10 = q0Var.b(str);
        return a10 != null ? a10 : b10 != null ? b10 : "";
    }

    @Override // HTTPClient.t
    public void a(byte[] bArr, long j10) {
        String a10 = this.f76f.a(this.f75e);
        if (a10 == null) {
            a10 = this.f76f.b(this.f75e);
        }
        if (a10 == null) {
            return;
        }
        try {
            u f10 = b1.f(b1.l(a10), "digest");
            if (f10 == null || f10.d() == null) {
                return;
            }
            byte[] D = o.D(f10.d());
            byte[] a11 = e0.a(this.f71a + ":" + this.f72b + ":" + this.f73c + ":" + b(HttpHeaders.DATE, this.f76f) + ":" + e0.d(this.f74d + ":" + b(HttpHeaders.CONTENT_TYPE, this.f76f) + ":" + b(HttpHeaders.CONTENT_LENGTH, this.f76f) + ":" + b(HttpHeaders.CONTENT_ENCODING, this.f76f) + ":" + b(HttpHeaders.LAST_MODIFIED, this.f76f) + ":" + b(HttpHeaders.EXPIRES, this.f76f)) + ":" + e0.g(bArr));
            for (int i10 = 0; i10 < a11.length; i10++) {
                if (a11[i10] != D[i10]) {
                    throw new IOException("MD5-Digest mismatch: expected " + o.v(D) + " but calculated " + o.v(a11));
                }
            }
            b0.c(8, "Auth:  digest from " + this.f75e + " successfully verified");
        } catch (i0 e10) {
            throw new IOException(e10.toString());
        }
    }
}
