package com.onesignal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public static final w f25633a = new w();

    private w() {
    }

    private final Intent b(Uri uri) {
        if (uri == null) {
            return null;
        }
        return OSUtils.O(uri);
    }

    private final boolean c(boolean z10, JSONObject jSONObject) {
        return z10 | (w1.a(jSONObject) != null);
    }

    public final v a(Context context, JSONObject jSONObject) {
        aa.k.f(context, "context");
        aa.k.f(jSONObject, "fcmPayload");
        n2 n2Var = new n2(context, jSONObject);
        return new v(context, b(n2Var.b()), c(n2Var.a(), jSONObject));
    }
}
