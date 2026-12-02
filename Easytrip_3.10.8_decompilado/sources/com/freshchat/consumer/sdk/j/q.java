package com.freshchat.consumer.sdk.j;

import android.os.Build;

/* loaded from: classes3.dex */
public class q {
    public static final String TAG = "com.freshchat.consumer.sdk.j.q";

    public static void a(Throwable th) {
        ai.e("FRESHCHAT", "Exception on " + Build.MANUFACTURER + " " + Build.MODEL + " Android API " + Build.VERSION.RELEASE + " (" + Build.VERSION.SDK_INT + ") >>>>> " + (th != null ? th.getMessage() : ""), th);
    }
}
