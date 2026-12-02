package r1;

import com.google.android.gms.common.api.Api;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final int f14484a;

    /* renamed from: b, reason: collision with root package name */
    private final Api f14485b;

    /* renamed from: c, reason: collision with root package name */
    private final Api.ApiOptions f14486c;

    /* renamed from: d, reason: collision with root package name */
    private final String f14487d;

    private b(Api api, Api.ApiOptions apiOptions, String str) {
        this.f14485b = api;
        this.f14486c = apiOptions;
        this.f14487d = str;
        this.f14484a = t1.d.b(api, apiOptions, str);
    }

    public static b a(Api api, Api.ApiOptions apiOptions, String str) {
        return new b(api, apiOptions, str);
    }

    public final String b() {
        return this.f14485b.d();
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
        if (!t1.d.a(this.f14485b, bVar.f14485b) || !t1.d.a(this.f14486c, bVar.f14486c) || !t1.d.a(this.f14487d, bVar.f14487d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f14484a;
    }
}
