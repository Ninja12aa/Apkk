package Ya;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.security.SecureRandom;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationGenerationJob.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\n¨\u0006\u000b"}, d2 = {"LYa/d;", "", "LKa/c;", "inNotification", "Lorg/json/JSONObject;", "jsonPayload", "<init>", "(LKa/c;Lorg/json/JSONObject;)V", "LN9/a;", CrashHianalyticsData.TIME, "(Lorg/json/JSONObject;LN9/a;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final JSONObject f10111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Ka.c f10112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public Long f10115e;

    public d(@NotNull Ka.c inNotification, @NotNull JSONObject jsonPayload) {
        Intrinsics.checkNotNullParameter(inNotification, "inNotification");
        Intrinsics.checkNotNullParameter(jsonPayload, "jsonPayload");
        this.f10111a = jsonPayload;
        if (inNotification != null && inNotification.f4301c == 0) {
            inNotification.f4301c = new SecureRandom().nextInt();
        }
        this.f10112b = inNotification;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(@NotNull JSONObject jsonPayload, @NotNull N9.a time) {
        this(new Ka.c(jsonPayload, time), jsonPayload);
        Intrinsics.checkNotNullParameter(jsonPayload, "jsonPayload");
        Intrinsics.checkNotNullParameter(time, "time");
    }

    public final int a() {
        Ka.c cVar = this.f10112b;
        Intrinsics.c(cVar);
        return cVar.f4301c;
    }

    @NotNull
    public final String b() {
        e.f10116a.getClass();
        JSONObject jSONObject = this.f10111a;
        String strOptString = null;
        if (jSONObject != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(jSONObject.getString("custom"));
                if (jSONObject2.has("i")) {
                    strOptString = jSONObject2.optString("i", null);
                } else {
                    S9.a.b("Not a OneSignal formatted FCM message. No 'i' field in custom.");
                }
            } catch (JSONException unused) {
                S9.a.b("Not a OneSignal formatted FCM message. No 'custom' field in the JSONObject.");
            }
        }
        return strOptString == null ? "" : strOptString;
    }

    @Nullable
    public final CharSequence c() {
        Ka.c cVar = this.f10112b;
        Intrinsics.c(cVar);
        return cVar.f4305g;
    }

    @NotNull
    public final String toString() {
        return "NotificationGenerationJob{jsonPayload=" + this.f10111a + ", isRestoring=" + this.f10113c + ", isNotificationToDisplay=" + this.f10114d + ", shownTimeStamp=" + this.f10115e + ", overriddenBodyFromExtender=null, overriddenTitleFromExtender=null, overriddenSound=null, overriddenFlags=null, orgSound=null, notification=" + this.f10112b + '}';
    }
}
