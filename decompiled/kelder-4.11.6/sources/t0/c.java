package t0;

import android.util.Base64;
import java.util.List;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f11784a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11785b;

    /* renamed from: c, reason: collision with root package name */
    public final String f11786c;

    /* renamed from: d, reason: collision with root package name */
    public final List f11787d;

    /* renamed from: e, reason: collision with root package name */
    public final String f11788e;

    /* renamed from: f, reason: collision with root package name */
    public final String f11789f;

    /* renamed from: g, reason: collision with root package name */
    public final String f11790g;

    public c(String str, String str2, String str3, List list, String str4, String str5) {
        str.getClass();
        this.f11784a = str;
        str2.getClass();
        this.f11785b = str2;
        this.f11786c = str3;
        list.getClass();
        this.f11787d = list;
        this.f11788e = str4;
        this.f11789f = str5;
        this.f11790g = str + "-" + str2 + "-" + str3 + "-" + str4 + "-" + str5;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f11784a + ", mProviderPackage: " + this.f11785b + ", mQuery: " + this.f11786c + ", mSystemFont: " + this.f11788e + ", mVariationSettings: " + this.f11789f + ", mCertificates:");
        int i5 = 0;
        while (true) {
            List list = this.f11787d;
            if (i5 >= list.size()) {
                sb.append("}mCertificatesArray: 0");
                return sb.toString();
            }
            sb.append(" [");
            List list2 = (List) list.get(i5);
            for (int i6 = 0; i6 < list2.size(); i6++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString((byte[]) list2.get(i6), 0));
                sb.append("\"");
            }
            sb.append(" ]");
            i5++;
        }
    }
}
