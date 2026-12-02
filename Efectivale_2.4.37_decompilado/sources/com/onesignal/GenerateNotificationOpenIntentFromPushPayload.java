package com.onesignal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class GenerateNotificationOpenIntentFromPushPayload {

    @NotNull
    public static final GenerateNotificationOpenIntentFromPushPayload INSTANCE = new GenerateNotificationOpenIntentFromPushPayload();

    private GenerateNotificationOpenIntentFromPushPayload() {
    }

    private final Intent openBrowserIntent(Uri uri) {
        if (uri == null) {
            return null;
        }
        return OSUtils.openURLInBrowserIntent(uri);
    }

    private final boolean shouldOpenApp(boolean z6, JSONObject jSONObject) {
        boolean z7;
        if (OSInAppMessagePreviewHandler.inAppPreviewPushUUID(jSONObject) != null) {
            z7 = true;
        } else {
            z7 = false;
        }
        return z6 | z7;
    }

    @NotNull
    public final GenerateNotificationOpenIntent create(@NotNull Context context, @NotNull JSONObject jSONObject) {
        h.f(context, "context");
        h.f(jSONObject, "fcmPayload");
        OSNotificationOpenBehaviorFromPushPayload oSNotificationOpenBehaviorFromPushPayload = new OSNotificationOpenBehaviorFromPushPayload(context, jSONObject);
        return new GenerateNotificationOpenIntent(context, openBrowserIntent(oSNotificationOpenBehaviorFromPushPayload.getUri()), shouldOpenApp(oSNotificationOpenBehaviorFromPushPayload.getShouldOpenApp(), jSONObject));
    }
}
