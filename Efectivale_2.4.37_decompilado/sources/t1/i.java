package t1;

import android.os.Bundle;
import com.google.android.gms.common.api.Api;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class i implements Api.ApiOptions.Optional {

    /* renamed from: e, reason: collision with root package name */
    public static final i f14680e = a().a();

    /* renamed from: b, reason: collision with root package name */
    private final String f14681b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private String f14682a;

        /* synthetic */ a(l lVar) {
        }

        public i a() {
            return new i(this.f14682a, null);
        }
    }

    /* synthetic */ i(String str, m mVar) {
        this.f14681b = str;
    }

    public static a a() {
        return new a(null);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        String str = this.f14681b;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        return d.a(this.f14681b, ((i) obj).f14681b);
    }

    public final int hashCode() {
        return d.b(this.f14681b);
    }
}
