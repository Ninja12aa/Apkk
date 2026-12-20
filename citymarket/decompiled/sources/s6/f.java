package s6;

import com.medallia.digital.mobilesdk.o2;
import java.net.URI;
import java.util.Date;

/* loaded from: classes.dex */
public class f extends e {
    private g T = null;

    private URI u() {
        String x10 = b2.a.f5233a.x();
        if (!x10.endsWith(o2.f23978c)) {
            x10 = x10 + o2.f23978c;
        }
        return URI.create(x10);
    }

    @Override // h2.p0
    public String a(String str) {
        return "";
    }

    @Override // h2.p0
    public String b(String str) {
        return "";
    }

    @Override // h2.p0
    public String f(String str) {
        return "";
    }

    @Override // s6.e
    public String k() {
        return "";
    }

    @Override // s6.e
    public g l() {
        g gVar = this.T;
        return gVar == null ? new g(this) : gVar;
    }

    @Override // s6.e
    public int m() {
        return u().getScheme().equalsIgnoreCase("https") ? 1 : 0;
    }

    @Override // s6.e
    public String n(String str) {
        return str;
    }

    @Override // s6.e
    public byte s(String str, String str2, String str3, Date date, String str4, double d10) {
        return (byte) 0;
    }
}
