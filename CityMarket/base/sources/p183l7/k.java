package p183l7;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.Objects;
import p275r5.C3246o;
import p275r5.C3247p;
import p275r5.C3249s;
import p370x5.f;

/* JADX INFO: compiled from: FirebaseOptions.java */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f33089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f33090g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f33091h;

    /* JADX INFO: compiled from: FirebaseOptions.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f33092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f33093b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f33094c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f33095d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f33096e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f33097f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f33098g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f33099h;

        public b() {
        }

        public b(@NonNull k kVar) {
            this.f33093b = kVar.f33085b;
            this.f33092a = kVar.f33084a;
            this.f33094c = kVar.f33086c;
            this.f33095d = kVar.f33087d;
            this.f33096e = kVar.f33088e;
            this.f33097f = kVar.f33089f;
            this.f33098g = kVar.f33090g;
            this.f33099h = kVar.f33091h;
        }

        @NonNull
        public final k a() {
            return new k(this.f33093b, this.f33092a, this.f33094c, this.f33095d, this.f33096e, this.f33097f, this.f33098g, this.f33099h);
        }

        @NonNull
        public final void b(@NonNull String str) {
            C3247p.f(str, "ApiKey must be set.");
            this.f33092a = str;
        }

        @NonNull
        public final void c(@NonNull String str) {
            C3247p.f(str, "ApplicationId must be set.");
            this.f33093b = str;
        }
    }

    private k(@NonNull String str, @NonNull String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        int i10 = f.f37351a;
        C3247p.j("ApplicationId must be set.", true ^ (str == null || str.trim().isEmpty()));
        this.f33085b = str;
        this.f33084a = str2;
        this.f33086c = str3;
        this.f33087d = str4;
        this.f33088e = str5;
        this.f33089f = str6;
        this.f33090g = str7;
        this.f33091h = str8;
    }

    public static k a(@NonNull Context context) {
        C3249s c3249s = new C3249s(context);
        String strA = c3249s.a("google_app_id");
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return new k(strA, c3249s.a("google_api_key"), c3249s.a("firebase_database_url"), c3249s.a("ga_trackingId"), c3249s.a("gcm_defaultSenderId"), c3249s.a("google_storage_bucket"), c3249s.a("recaptcha_site_key"), c3249s.a("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Objects.equals(this.f33085b, kVar.f33085b) && Objects.equals(this.f33084a, kVar.f33084a) && Objects.equals(this.f33086c, kVar.f33086c) && Objects.equals(this.f33087d, kVar.f33087d) && Objects.equals(this.f33088e, kVar.f33088e) && Objects.equals(this.f33089f, kVar.f33089f) && Objects.equals(this.f33090g, kVar.f33090g) && Objects.equals(this.f33091h, kVar.f33091h);
    }

    public final int hashCode() {
        return Objects.hash(this.f33085b, this.f33084a, this.f33086c, this.f33087d, this.f33088e, this.f33089f, this.f33090g, this.f33091h);
    }

    public final String toString() {
        C3246o.a aVarB = C3246o.b(this);
        aVarB.a(this.f33085b, "applicationId");
        aVarB.a(this.f33084a, "apiKey");
        aVarB.a(this.f33086c, "databaseUrl");
        aVarB.a(this.f33088e, "gcmSenderId");
        aVarB.a(this.f33089f, "storageBucket");
        aVarB.a(this.f33090g, "recaptchaSiteKey");
        aVarB.a(this.f33091h, "projectId");
        return aVarB.toString();
    }
}
