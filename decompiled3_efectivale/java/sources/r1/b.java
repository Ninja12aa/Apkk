package r1;

import com.google.android.gms.common.api.Api;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final int f14481a;

    /* renamed from: b, reason: collision with root package name */
    private final Api f14482b;

    /* renamed from: c, reason: collision with root package name */
    private final Api.ApiOptions f14483c;

    /* renamed from: d, reason: collision with root package name */
    private final String f14484d;

    private b(Api api, Api.ApiOptions apiOptions, String str) {
        this.f14482b = api;
        this.f14483c = apiOptions;
        this.f14484d = str;
        this.f14481a = t1.d.b(api, apiOptions, str);
    }

    public static b a(Api api, Api.ApiOptions apiOptions, String str) {
        return new b(api, apiOptions, str);
    }

    public final String b() {
        return this.f14482b.d();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (!t1.d.a(this.f14482b, bVar.f14482b) || !t1.d.a(this.f14483c, bVar.f14483c) || !t1.d.a(this.f14484d, bVar.f14484d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f14481a;
    }
}
