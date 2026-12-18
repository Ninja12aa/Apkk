package t1;

import android.os.Bundle;
import com.google.android.gms.common.api.Api;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class i implements Api.ApiOptions.Optional {

    /* renamed from: e, reason: collision with root package name */
    public static final i f14678e = a().a();

    /* renamed from: b, reason: collision with root package name */
    private final String f14679b;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private String f14680a;

        /* synthetic */ a(l lVar) {
        }

        public i a() {
            return new i(this.f14680a, null);
        }
    }

    /* synthetic */ i(String str, m mVar) {
        this.f14679b = str;
    }

    public static a a() {
        return new a(null);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        String str = this.f14679b;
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
        return d.a(this.f14679b, ((i) obj).f14679b);
    }

    public final int hashCode() {
        return d.b(this.f14679b);
    }
}
