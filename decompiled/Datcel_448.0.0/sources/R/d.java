package R;

import android.util.Base64;
import java.util.List;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f5632a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5633b;

    /* renamed from: c, reason: collision with root package name */
    public final String f5634c;

    /* renamed from: d, reason: collision with root package name */
    public final List f5635d;

    /* renamed from: e, reason: collision with root package name */
    public final String f5636e;

    /* renamed from: f, reason: collision with root package name */
    public final String f5637f;

    /* renamed from: g, reason: collision with root package name */
    public final String f5638g;

    public d(String str, String str2, String str3, List list, String str4, String str5) {
        str.getClass();
        this.f5632a = str;
        str2.getClass();
        this.f5633b = str2;
        this.f5634c = str3;
        list.getClass();
        this.f5635d = list;
        this.f5636e = str4;
        this.f5637f = str5;
        this.f5638g = str + "-" + str2 + "-" + str3 + "-" + str4 + "-" + str5;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f5632a + ", mProviderPackage: " + this.f5633b + ", mQuery: " + this.f5634c + ", mSystemFont: " + this.f5636e + ", mVariationSettings: " + this.f5637f + ", mCertificates:");
        int i9 = 0;
        while (true) {
            List list = this.f5635d;
            if (i9 >= list.size()) {
                sb.append("}mCertificatesArray: 0");
                return sb.toString();
            }
            sb.append(" [");
            List list2 = (List) list.get(i9);
            for (int i10 = 0; i10 < list2.size(); i10++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString((byte[]) list2.get(i10), 0));
                sb.append("\"");
            }
            sb.append(" ]");
            i9++;
        }
    }
}
