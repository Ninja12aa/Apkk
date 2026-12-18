package k3;

import a2.o;
import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    private final String f13204a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13205b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13206c;

    /* renamed from: d, reason: collision with root package name */
    private final String f13207d;

    /* renamed from: e, reason: collision with root package name */
    private final String f13208e;

    /* renamed from: f, reason: collision with root package name */
    private final String f13209f;

    /* renamed from: g, reason: collision with root package name */
    private final String f13210g;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private String f13211a;

        /* renamed from: b, reason: collision with root package name */
        private String f13212b;

        /* renamed from: c, reason: collision with root package name */
        private String f13213c;

        /* renamed from: d, reason: collision with root package name */
        private String f13214d;

        /* renamed from: e, reason: collision with root package name */
        private String f13215e;

        /* renamed from: f, reason: collision with root package name */
        private String f13216f;

        /* renamed from: g, reason: collision with root package name */
        private String f13217g;

        public i a() {
            return new i(this.f13212b, this.f13211a, this.f13213c, this.f13214d, this.f13215e, this.f13216f, this.f13217g);
        }

        public b b(String str) {
            this.f13211a = t1.e.h(str, "ApiKey must be set.");
            return this;
        }

        public b c(String str) {
            this.f13212b = t1.e.h(str, "ApplicationId must be set.");
            return this;
        }

        public b d(String str) {
            this.f13215e = str;
            return this;
        }

        public b e(String str) {
            this.f13217g = str;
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
        return this.f13204a;
    }

    public String c() {
        return this.f13205b;
    }

    public String d() {
        return this.f13208e;
    }

    public String e() {
        return this.f13210g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (!t1.d.a(this.f13205b, iVar.f13205b) || !t1.d.a(this.f13204a, iVar.f13204a) || !t1.d.a(this.f13206c, iVar.f13206c) || !t1.d.a(this.f13207d, iVar.f13207d) || !t1.d.a(this.f13208e, iVar.f13208e) || !t1.d.a(this.f13209f, iVar.f13209f) || !t1.d.a(this.f13210g, iVar.f13210g)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return t1.d.b(this.f13205b, this.f13204a, this.f13206c, this.f13207d, this.f13208e, this.f13209f, this.f13210g);
    }

    public String toString() {
        return t1.d.c(this).a("applicationId", this.f13205b).a("apiKey", this.f13204a).a("databaseUrl", this.f13206c).a("gcmSenderId", this.f13208e).a("storageBucket", this.f13209f).a("projectId", this.f13210g).toString();
    }

    private i(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        t1.e.r(!o.a(str), "ApplicationId must be set.");
        this.f13205b = str;
        this.f13204a = str2;
        this.f13206c = str3;
        this.f13207d = str4;
        this.f13208e = str5;
        this.f13209f = str6;
        this.f13210g = str7;
    }
}
