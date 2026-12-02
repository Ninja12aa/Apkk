package com.onesignal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.ChecksSdkIntAtLeast;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class OSInAppMessagePreviewHandler {

    @NotNull
    public static final OSInAppMessagePreviewHandler INSTANCE = new OSInAppMessagePreviewHandler();

    private OSInAppMessagePreviewHandler() {
    }

    @JvmStatic
    @Nullable
    public static final String inAppPreviewPushUUID(@NotNull JSONObject jSONObject) {
        JSONObject optJSONObject;
        h.f(jSONObject, "payload");
        try {
            JSONObject customJSONObject = NotificationBundleProcessor.getCustomJSONObject(jSONObject);
            h.e(customJSONObject, "NotificationBundleProces…CustomJSONObject(payload)");
            if (customJSONObject.has(NotificationBundleProcessor.PUSH_ADDITIONAL_DATA_KEY) && (optJSONObject = customJSONObject.optJSONObject(NotificationBundleProcessor.PUSH_ADDITIONAL_DATA_KEY)) != null && optJSONObject.has("os_in_app_message_preview_id")) {
                return optJSONObject.optString("os_in_app_message_preview_id");
            }
        } catch (JSONException unused) {
        }
        return null;
    }

    @JvmStatic
    public static final boolean notificationOpened(@NotNull Activity activity, @NotNull JSONObject jSONObject) {
        h.f(activity, "activity");
        h.f(jSONObject, "jsonData");
        String inAppPreviewPushUUID = inAppPreviewPushUUID(jSONObject);
        if (inAppPreviewPushUUID != null) {
            OneSignal.openDestinationActivity(activity, new JSONArray().put(jSONObject));
            OneSignal.getInAppMessageController().displayPreviewMessage(inAppPreviewPushUUID);
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean notificationReceived(@Nullable Context context, @Nullable Bundle bundle) {
        JSONObject bundleAsJSONObject = NotificationBundleProcessor.bundleAsJSONObject(bundle);
        h.e(bundleAsJSONObject, "NotificationBundleProces…undleAsJSONObject(bundle)");
        String inAppPreviewPushUUID = inAppPreviewPushUUID(bundleAsJSONObject);
        if (inAppPreviewPushUUID != null) {
            if (OneSignal.isAppActive()) {
                OneSignal.getInAppMessageController().displayPreviewMessage(inAppPreviewPushUUID);
                return true;
            }
            if (INSTANCE.shouldDisplayNotification()) {
                GenerateNotification.displayIAMPreviewNotification(new OSNotificationGenerationJob(context, bundleAsJSONObject));
                return true;
            }
            return true;
        }
        return false;
    }

    @ChecksSdkIntAtLeast
    private final boolean shouldDisplayNotification() {
        return true;
    }
}
