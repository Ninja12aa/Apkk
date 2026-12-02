package com.freshchat.consumer.sdk.j;

import android.content.Context;

/* loaded from: classes3.dex */
public class cw {
    private static final a ir = a.ANDROID;

    /* loaded from: classes3.dex */
    private enum a {
        ANDROID("android"),
        FLUTTER("flutter"),
        REACT_NATIVE("reactnative"),
        PHONEGAP("phonegap");

        String name;

        a(String str) {
            this.name = str;
        }
    }

    public static String bu(Context context) {
        try {
        } catch (Exception e) {
            q.a(e);
        }
        if (ao.u(context, "com.freshchat.consumer.sdk.flutter.FreshchatSdkPlugin") != null) {
            return a.FLUTTER.name;
        }
        if (ao.u(context, "com.freshchat.consumer.sdk.react.RNFreshchatSdk") != null) {
            return a.REACT_NATIVE.name;
        }
        if (ao.u(context, "com.freshdesk.freshchat.android.freshchatPlugin") != null) {
            return a.PHONEGAP.name;
        }
        return ir.name;
    }
}
