package com.onesignal;

import android.content.Context;
import android.net.Uri;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public final class OSNotificationOpenBehaviorFromPushPayload {
    private final Context context;
    private final JSONObject fcmPayload;

    public OSNotificationOpenBehaviorFromPushPayload(@NotNull Context context, @NotNull JSONObject jSONObject) {
        h.f(context, "context");
        h.f(jSONObject, "fcmPayload");
        this.context = context;
        this.fcmPayload = jSONObject;
    }

    public final boolean getShouldOpenApp() {
        if (OSNotificationOpenAppSettings.INSTANCE.getShouldOpenActivity(this.context) && getUri() == null) {
            return true;
        }
        return false;
    }

    @Nullable
    public final Uri getUri() {
        int i6;
        boolean z6;
        OSNotificationOpenAppSettings oSNotificationOpenAppSettings = OSNotificationOpenAppSettings.INSTANCE;
        if (!oSNotificationOpenAppSettings.getShouldOpenActivity(this.context) || oSNotificationOpenAppSettings.getSuppressLaunchURL(this.context)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(this.fcmPayload.optString("custom"));
        if (jSONObject.has("u")) {
            String optString = jSONObject.optString("u");
            if (!h.a(optString, "")) {
                h.e(optString, "url");
                int length = optString.length() - 1;
                int i7 = 0;
                boolean z7 = false;
                while (i7 <= length) {
                    if (!z7) {
                        i6 = i7;
                    } else {
                        i6 = length;
                    }
                    if (h.h(optString.charAt(i6), 32) <= 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (!z7) {
                        if (!z6) {
                            z7 = true;
                        } else {
                            i7++;
                        }
                    } else {
                        if (!z6) {
                            break;
                        }
                        length--;
                    }
                }
                return Uri.parse(optString.subSequence(i7, length + 1).toString());
            }
        }
        return null;
    }
}
