package t3;

import android.content.Context;
import android.text.TextUtils;
import io.sentry.util.q;
import java.util.Arrays;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f13060a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13061b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13062c;

    /* renamed from: d, reason: collision with root package name */
    public final String f13063d;

    /* renamed from: e, reason: collision with root package name */
    public final String f13064e;

    /* renamed from: f, reason: collision with root package name */
    public final String f13065f;

    /* renamed from: g, reason: collision with root package name */
    public final String f13066g;

    public h(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        boolean z3;
        int i6 = C2.d.f692a;
        if (str != null && !str.trim().isEmpty()) {
            z3 = false;
        } else {
            z3 = true;
        }
        v.i("ApplicationId must be set.", true ^ z3);
        this.f13061b = str;
        this.f13060a = str2;
        this.f13062c = str3;
        this.f13063d = str4;
        this.f13064e = str5;
        this.f13065f = str6;
        this.f13066g = str7;
    }

    public static h a(Context context) {
        q qVar = new q(context);
        String u6 = qVar.u("google_app_id");
        if (TextUtils.isEmpty(u6)) {
            return null;
        }
        return new h(u6, qVar.u("google_api_key"), qVar.u("firebase_database_url"), qVar.u("ga_trackingId"), qVar.u("gcm_defaultSenderId"), qVar.u("google_storage_bucket"), qVar.u("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (!v.k(this.f13061b, hVar.f13061b) || !v.k(this.f13060a, hVar.f13060a) || !v.k(this.f13062c, hVar.f13062c) || !v.k(this.f13063d, hVar.f13063d) || !v.k(this.f13064e, hVar.f13064e) || !v.k(this.f13065f, hVar.f13065f) || !v.k(this.f13066g, hVar.f13066g)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f13061b, this.f13060a, this.f13062c, this.f13063d, this.f13064e, this.f13065f, this.f13066g});
    }

    public final String toString() {
        q qVar = new q(this);
        qVar.n("applicationId", this.f13061b);
        qVar.n("apiKey", this.f13060a);
        qVar.n("databaseUrl", this.f13062c);
        qVar.n("gcmSenderId", this.f13064e);
        qVar.n("storageBucket", this.f13065f);
        qVar.n("projectId", this.f13066g);
        return qVar.toString();
    }
}
