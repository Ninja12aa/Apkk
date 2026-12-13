package Q4;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.D;
import java.util.Arrays;
import org.apache.tika.metadata.ClimateForcast;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final String f5458a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5459b;

    /* renamed from: c, reason: collision with root package name */
    public final String f5460c;

    /* renamed from: d, reason: collision with root package name */
    public final String f5461d;

    /* renamed from: e, reason: collision with root package name */
    public final String f5462e;

    /* renamed from: f, reason: collision with root package name */
    public final String f5463f;

    /* renamed from: g, reason: collision with root package name */
    public final String f5464g;

    public l(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        int i9 = B3.e.f433a;
        D.i("ApplicationId must be set.", true ^ (str == null || str.trim().isEmpty()));
        this.f5459b = str;
        this.f5458a = str2;
        this.f5460c = str3;
        this.f5461d = str4;
        this.f5462e = str5;
        this.f5463f = str6;
        this.f5464g = str7;
    }

    public static l a(Context context) {
        b5.m mVar = new b5.m(context);
        String O5 = mVar.O("google_app_id");
        if (TextUtils.isEmpty(O5)) {
            return null;
        }
        return new l(O5, mVar.O("google_api_key"), mVar.O("firebase_database_url"), mVar.O("ga_trackingId"), mVar.O("gcm_defaultSenderId"), mVar.O("google_storage_bucket"), mVar.O(ClimateForcast.PROJECT_ID));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return D.j(this.f5459b, lVar.f5459b) && D.j(this.f5458a, lVar.f5458a) && D.j(this.f5460c, lVar.f5460c) && D.j(this.f5461d, lVar.f5461d) && D.j(this.f5462e, lVar.f5462e) && D.j(this.f5463f, lVar.f5463f) && D.j(this.f5464g, lVar.f5464g);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5459b, this.f5458a, this.f5460c, this.f5461d, this.f5462e, this.f5463f, this.f5464g});
    }

    public final String toString() {
        b5.m mVar = new b5.m(this);
        mVar.s(this.f5459b, "applicationId");
        mVar.s(this.f5458a, "apiKey");
        mVar.s(this.f5460c, "databaseUrl");
        mVar.s(this.f5462e, "gcmSenderId");
        mVar.s(this.f5463f, "storageBucket");
        mVar.s(this.f5464g, "projectId");
        return mVar.toString();
    }
}
