package androidx.core.provider;

import android.util.Base64;
import java.util.List;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private final String f2919a;

    /* renamed from: b, reason: collision with root package name */
    private final String f2920b;

    /* renamed from: c, reason: collision with root package name */
    private final String f2921c;

    /* renamed from: d, reason: collision with root package name */
    private final List f2922d;

    /* renamed from: e, reason: collision with root package name */
    private final int f2923e = 0;

    /* renamed from: f, reason: collision with root package name */
    private final String f2924f;

    public e(String str, String str2, String str3, List list) {
        this.f2919a = (String) androidx.core.util.h.g(str);
        this.f2920b = (String) androidx.core.util.h.g(str2);
        this.f2921c = (String) androidx.core.util.h.g(str3);
        this.f2922d = (List) androidx.core.util.h.g(list);
        this.f2924f = a(str, str2, str3);
    }

    private String a(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    public List b() {
        return this.f2922d;
    }

    public int c() {
        return this.f2923e;
    }

    String d() {
        return this.f2924f;
    }

    public String e() {
        return this.f2919a;
    }

    public String f() {
        return this.f2920b;
    }

    public String g() {
        return this.f2921c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f2919a + ", mProviderPackage: " + this.f2920b + ", mQuery: " + this.f2921c + ", mCertificates:");
        for (int i10 = 0; i10 < this.f2922d.size(); i10++) {
            sb2.append(" [");
            List list = (List) this.f2922d.get(i10);
            for (int i11 = 0; i11 < list.size(); i11++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString((byte[]) list.get(i11), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
        }
        sb2.append("}");
        sb2.append("mCertificatesArray: " + this.f2923e);
        return sb2.toString();
    }
}
