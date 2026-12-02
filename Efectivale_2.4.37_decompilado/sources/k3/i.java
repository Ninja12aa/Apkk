package k3;

import a2.o;
import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    private final String f13207a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13208b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13209c;

    /* renamed from: d, reason: collision with root package name */
    private final String f13210d;

    /* renamed from: e, reason: collision with root package name */
    private final String f13211e;

    /* renamed from: f, reason: collision with root package name */
    private final String f13212f;

    /* renamed from: g, reason: collision with root package name */
    private final String f13213g;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private String f13214a;

        /* renamed from: b, reason: collision with root package name */
        private String f13215b;

        /* renamed from: c, reason: collision with root package name */
        private String f13216c;

        /* renamed from: d, reason: collision with root package name */
        private String f13217d;

        /* renamed from: e, reason: collision with root package name */
        private String f13218e;

        /* renamed from: f, reason: collision with root package name */
        private String f13219f;

        /* renamed from: g, reason: collision with root package name */
        private String f13220g;

        public i a() {
            return new i(this.f13215b, this.f13214a, this.f13216c, this.f13217d, this.f13218e, this.f13219f, this.f13220g);
        }

        public b b(String str) {
            this.f13214a = t1.e.h(str, "ApiKey must be set.");
            return this;
        }

        public b c(String str) {
            this.f13215b = t1.e.h(str, "ApplicationId must be set.");
            return this;
        }

        public b d(String str) {
            this.f13218e = str;
            return this;
        }

        public b e(String str) {
            this.f13220g = str;
            return this;
        }
    }

    public static i a(Context context) {
        t1.g gVar = new t1.g(context);
        String a7 = gVar.a("google_app_id");
        if (TextUtils.isEmpty(a7)) {
            return null;
        }
        return new i(a7, gVar.a("google_api_key"), gVar.a("firebase_database_url"), gVar.a("ga_trackingId"), gVar.a("gcm_defaultSenderId"), gVar.a("google_storage_bucket"), gVar.a("project_id"));
    }

    public String b() {
        return this.f13207a;
    }

    public String c() {
        return this.f13208b;
    }

    public String d() {
        return this.f13211e;
    }

    public String e() {
        return this.f13213g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (!t1.d.a(this.f13208b, iVar.f13208b) || !t1.d.a(this.f13207a, iVar.f13207a) || !t1.d.a(this.f13209c, iVar.f13209c) || !t1.d.a(this.f13210d, iVar.f13210d) || !t1.d.a(this.f13211e, iVar.f13211e) || !t1.d.a(this.f13212f, iVar.f13212f) || !t1.d.a(this.f13213g, iVar.f13213g)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return t1.d.b(this.f13208b, this.f13207a, this.f13209c, this.f13210d, this.f13211e, this.f13212f, this.f13213g);
    }

    public String toString() {
        return t1.d.c(this).a("applicationId", this.f13208b).a("apiKey", this.f13207a).a("databaseUrl", this.f13209c).a("gcmSenderId", this.f13211e).a("storageBucket", this.f13212f).a("projectId", this.f13213g).toString();
    }

    private i(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        t1.e.r(!o.a(str), "ApplicationId must be set.");
        this.f13208b = str;
        this.f13207a = str2;
        this.f13209c = str3;
        this.f13210d = str4;
        this.f13211e = str5;
        this.f13212f = str6;
        this.f13213g = str7;
    }
}
