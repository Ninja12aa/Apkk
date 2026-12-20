package com.onesignal;

import android.content.Context;
import android.net.Uri;
import com.google.android.gms.common.internal.ImagesContract;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class n2 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f25393a;

    /* renamed from: b, reason: collision with root package name */
    private final JSONObject f25394b;

    public n2(Context context, JSONObject jSONObject) {
        aa.k.f(context, "context");
        aa.k.f(jSONObject, "fcmPayload");
        this.f25393a = context;
        this.f25394b = jSONObject;
    }

    public final boolean a() {
        return m2.f25361a.a(this.f25393a) && b() == null;
    }

    public final Uri b() {
        m2 m2Var = m2.f25361a;
        if (!m2Var.a(this.f25393a) || m2Var.b(this.f25393a)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(this.f25394b.optString("custom"));
        if (jSONObject.has("u")) {
            String optString = jSONObject.optString("u");
            if (!aa.k.a(optString, "")) {
                aa.k.e(optString, ImagesContract.URL);
                int length = optString.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = aa.k.h(optString.charAt(!z10 ? i10 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        }
                        length--;
                    } else if (z11) {
                        i10++;
                    } else {
                        z10 = true;
                    }
                }
                return Uri.parse(optString.subSequence(i10, length + 1).toString());
            }
        }
        return null;
    }
}
