package k0;

import android.util.Base64;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f11390a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11391b;

    /* renamed from: c, reason: collision with root package name */
    public final String f11392c;

    /* renamed from: d, reason: collision with root package name */
    public final List f11393d;

    /* renamed from: e, reason: collision with root package name */
    public final String f11394e;

    /* renamed from: f, reason: collision with root package name */
    public final String f11395f;

    /* renamed from: g, reason: collision with root package name */
    public final String f11396g;

    public c(String str, String str2, String str3, List list, String str4, String str5) {
        str.getClass();
        this.f11390a = str;
        str2.getClass();
        this.f11391b = str2;
        this.f11392c = str3;
        list.getClass();
        this.f11393d = list;
        this.f11394e = str4;
        this.f11395f = str5;
        this.f11396g = str + "-" + str2 + "-" + str3 + "-" + str4 + "-" + str5;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f11390a + ", mProviderPackage: " + this.f11391b + ", mQuery: " + this.f11392c + ", mSystemFont: " + this.f11394e + ", mVariationSettings: " + this.f11395f + ", mCertificates:");
        int i6 = 0;
        while (true) {
            List list = this.f11393d;
            if (i6 < list.size()) {
                sb.append(" [");
                List list2 = (List) list.get(i6);
                for (int i7 = 0; i7 < list2.size(); i7++) {
                    sb.append(" \"");
                    sb.append(Base64.encodeToString((byte[]) list2.get(i7), 0));
                    sb.append("\"");
                }
                sb.append(" ]");
                i6++;
            } else {
                sb.append("}mCertificatesArray: 0");
                return sb.toString();
            }
        }
    }
}
