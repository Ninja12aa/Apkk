package com.usdk.android;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.URLUtil;
import com.citymarket.nuevaapp.R;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26100c;

    private O(Map map) {
        if (map.get("acsEphemPubKey") instanceof Map) {
            this.f26098a = a0.f26128b.toJson((Map) map.get("acsEphemPubKey"));
        } else {
            this.f26098a = null;
        }
        if (map.get("sdkEphemPubKey") instanceof Map) {
            this.f26099b = a0.f26128b.toJson((Map) map.get("sdkEphemPubKey"));
        } else {
            this.f26099b = null;
        }
        this.f26100c = (String) map.get("acsURL");
    }

    public static O a(Activity activity, String str) {
        O o10 = new O((Map) a0.f26128b.fromJson(str, Map.class));
        StringBuilder sb2 = new StringBuilder("AcsSignedContent#acsEphemPubKey: ");
        String str2 = o10.f26098a;
        sb2.append(str2);
        Log.d("a", sb2.toString());
        StringBuilder sb3 = new StringBuilder("AcsSignedContent#sdkEphemPubKey: ");
        String str3 = o10.f26099b;
        sb3.append(str3);
        Log.d("a", sb3.toString());
        StringBuilder sb4 = new StringBuilder("AcsSignedContent#acsUrl: ");
        String str4 = o10.f26100c;
        sb4.append(str4);
        Log.d("a", sb4.toString());
        if (TextUtils.isEmpty(str2)) {
            throw new RuntimeException(activity.getString(R.string.invlid_payload_parameter, "acsEphemPubKey"));
        }
        if (TextUtils.isEmpty(str3)) {
            throw new RuntimeException(activity.getString(R.string.invlid_payload_parameter, "sdkEphemPubKey"));
        }
        if (TextUtils.isEmpty(str4) || str4.toLowerCase().startsWith("http:") || str4.length() > 2048 || !URLUtil.isValidUrl(str4)) {
            throw new RuntimeException(activity.getString(R.string.invlid_payload_parameter, "acsURL"));
        }
        return o10;
    }
}
