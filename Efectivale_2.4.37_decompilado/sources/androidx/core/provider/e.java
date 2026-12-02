package androidx.core.provider;

import android.util.Base64;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private final String f2821a;

    /* renamed from: b, reason: collision with root package name */
    private final String f2822b;

    /* renamed from: c, reason: collision with root package name */
    private final String f2823c;

    /* renamed from: d, reason: collision with root package name */
    private final List f2824d;

    /* renamed from: e, reason: collision with root package name */
    private final int f2825e = 0;

    /* renamed from: f, reason: collision with root package name */
    private final String f2826f;

    public e(String str, String str2, String str3, List list) {
        this.f2821a = (String) androidx.core.util.f.f(str);
        this.f2822b = (String) androidx.core.util.f.f(str2);
        this.f2823c = (String) androidx.core.util.f.f(str3);
        this.f2824d = (List) androidx.core.util.f.f(list);
        this.f2826f = a(str, str2, str3);
    }

    private String a(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    public List b() {
        return this.f2824d;
    }

    public int c() {
        return this.f2825e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String d() {
        return this.f2826f;
    }

    public String e() {
        return this.f2821a;
    }

    public String f() {
        return this.f2822b;
    }

    public String g() {
        return this.f2823c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f2821a + ", mProviderPackage: " + this.f2822b + ", mQuery: " + this.f2823c + ", mCertificates:");
        for (int i6 = 0; i6 < this.f2824d.size(); i6++) {
            sb.append(" [");
            List list = (List) this.f2824d.get(i6);
            for (int i7 = 0; i7 < list.size(); i7++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString((byte[]) list.get(i7), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f2825e);
        return sb.toString();
    }
}
