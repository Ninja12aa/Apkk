package com.google.android.gms.internal.p002firebaseauthapi;

import X4.C0303c;
import X4.C0305e;
import android.util.Log;
import com.google.android.gms.common.internal.D;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zzagp implements zzaes {
    private static final String zza = "zzagp";
    private final String zzb;
    private final String zzc;
    private final C0305e zzd;
    private final String zze;
    private final String zzf;

    static {
        String[] strArr = new String[0];
        if (strArr.length != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (String str : strArr) {
                if (sb.length() > 1) {
                    sb.append(",");
                }
                sb.append(str);
            }
            sb.append("] ");
        }
        for (int i9 = 2; i9 <= 7 && !Log.isLoggable(zza, i9); i9++) {
        }
    }

    public zzagp(C0305e c0305e, String str, String str2) {
        D.g(c0305e);
        this.zzd = c0305e;
        String str3 = c0305e.f7549a;
        D.d(str3);
        this.zzb = str3;
        String str4 = c0305e.f7551c;
        D.d(str4);
        this.zzc = str4;
        this.zze = str;
        this.zzf = str2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaes
    public final String zza() {
        C0303c c0303c;
        String str = this.zzc;
        zzan zzanVar = C0303c.f7545d;
        D.d(str);
        try {
            c0303c = new C0303c(str);
        } catch (IllegalArgumentException unused) {
            c0303c = null;
        }
        String str2 = c0303c != null ? c0303c.f7546a : null;
        String str3 = c0303c != null ? c0303c.f7548c : null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("email", this.zzb);
        if (str2 != null) {
            jSONObject.put("oobCode", str2);
        }
        if (str3 != null) {
            jSONObject.put("tenantId", str3);
        }
        String str4 = this.zze;
        if (str4 != null) {
            jSONObject.put("idToken", str4);
        }
        String str5 = this.zzf;
        if (str5 != null) {
            zzajc.zza(jSONObject, "captchaResp", str5);
        } else {
            zzajc.zza(jSONObject);
        }
        return jSONObject.toString();
    }

    public final C0305e zzb() {
        return this.zzd;
    }

    public final String zzc() {
        return this.zzf;
    }
}
