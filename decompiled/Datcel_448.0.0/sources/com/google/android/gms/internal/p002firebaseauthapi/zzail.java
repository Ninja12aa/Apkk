package com.google.android.gms.internal.p002firebaseauthapi;

import B3.e;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zzail implements zzaer<zzail> {
    private static final String zza = "zzail";
    private String zzb;

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    /* renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final zzail zza(String str) {
        try {
            JSONObject optJSONObject = new JSONObject(str).optJSONObject("phoneResponseInfo");
            if (optJSONObject == null) {
                return this;
            }
            this.zzb = e.a(optJSONObject.optString("sessionInfo"));
            return this;
        } catch (NullPointerException | JSONException e9) {
            throw zzajc.zza(e9, zza, str);
        }
    }

    public final String zza() {
        return this.zzb;
    }
}
