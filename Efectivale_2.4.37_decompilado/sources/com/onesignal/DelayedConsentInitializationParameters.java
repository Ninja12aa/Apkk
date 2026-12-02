package com.onesignal;

import android.content.Context;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class DelayedConsentInitializationParameters {
    private final String appId;
    private final Context context;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DelayedConsentInitializationParameters(Context context, String str) {
        this.context = context;
        this.appId = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getAppId() {
        return this.appId;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Context getContext() {
        return this.context;
    }
}
