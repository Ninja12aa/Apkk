package com.onesignal;

import android.content.Context;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface PushRegistrator {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface RegisteredHandler {
        void complete(String str, int i6);
    }

    void registerForPush(Context context, String str, RegisteredHandler registeredHandler);
}
