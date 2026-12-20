package b7;

import aa.g;
import aa.k;
import android.os.Bundle;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public static final a f5267b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final Bundle f5268a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public c(Bundle bundle) {
        k.f(bundle, "mOriginalBundle");
        this.f5268a = bundle;
    }

    public final long a() {
        return this.f5268a.getLong("install_begin_timestamp_seconds");
    }

    public final long b() {
        return this.f5268a.getLong("install_begin_timestamp_server_seconds");
    }

    public final String c() {
        return this.f5268a.getString("install_referrer");
    }

    public final String d() {
        return this.f5268a.getString("install_version");
    }

    public final long e() {
        return this.f5268a.getLong("referrer_click_timestamp_seconds");
    }

    public final long f() {
        return this.f5268a.getLong("referrer_click_timestamp_server_seconds");
    }
}
