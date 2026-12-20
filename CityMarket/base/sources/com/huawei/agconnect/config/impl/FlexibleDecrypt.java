package com.huawei.agconnect.config.impl;

import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.config.AesDecrypt;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class FlexibleDecrypt implements AesDecrypt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public DecryptLocalResource f22499c;

    public FlexibleDecrypt(Context context, String str) {
        Log.d("AGC_FlexibleDecrypt", "init");
        this.f22497a = context;
        this.f22498b = str;
    }

    @Override // com.huawei.agconnect.config.AesDecrypt
    public final String a(String str) {
        DecryptLocalResource decryptLocalResource;
        DecryptLocalResource decryptLocalResource2 = this.f22499c;
        String str2 = this.f22498b;
        Context context = this.f22497a;
        if (decryptLocalResource2 == null) {
            String strB = ResourcesUtils.b(context, str2, "agc_plugin_", "crypto_component");
            if (strB != null) {
                try {
                    JSONObject jSONObject = new JSONObject(new String(Hex.a(strB), "utf-8"));
                    decryptLocalResource = new DecryptLocalResource(new AesParam(jSONObject.getString("rx"), jSONObject.getString("ry"), jSONObject.getString("rz"), jSONObject.getString("salt"), jSONObject.getString("algorithm"), jSONObject.getInt("iterationCount")));
                } catch (UnsupportedEncodingException | IllegalArgumentException | JSONException e10) {
                    Log.e("AGC_FlexibleDecrypt", "FlexibleDecrypt exception: " + e10.getMessage());
                    decryptLocalResource = null;
                }
            } else {
                decryptLocalResource = null;
            }
            this.f22499c = decryptLocalResource;
        }
        if (this.f22499c == null) {
            Log.w("AGC_FlexibleDecrypt", "decrypt Flexible Decrypt error, use old instead");
            this.f22499c = (DecryptLocalResource) new FixedDecrypt(context, str2).b();
        }
        return this.f22499c.a(ResourcesUtils.b(context, str2, "agc_plugin_", str));
    }
}
