package com.onesignal;

import android.content.Context;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface PushRegistrator {

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public interface RegisteredHandler {
        void complete(String str, int i6);
    }

    void registerForPush(Context context, String str, RegisteredHandler registeredHandler);
}
