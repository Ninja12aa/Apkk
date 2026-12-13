package com.google.android.gms.internal.p002firebaseauthapi;

import X4.C0302b;
import com.google.android.gms.common.internal.D;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzahe implements zzaes {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private C0302b zze;
    private String zzf;
    private String zzg;

    public zzahe(int i9) {
        this.zza = zza(i9);
    }

    public static zzahe zza(C0302b c0302b, String str, String str2) {
        D.d(str);
        D.d(str2);
        D.g(c0302b);
        return new zzahe(7, c0302b, null, str2, str, null, null);
    }

    public final C0302b zzb() {
        return this.zze;
    }

    public final zzahe zzc(String str) {
        this.zzf = str;
        return this;
    }

    public final zzahe zzd(String str) {
        D.d(str);
        this.zzd = str;
        return this;
    }

    public final zzahe zzb(String str) {
        D.d(str);
        this.zzb = str;
        return this;
    }

    public final String zzc() {
        return this.zzb;
    }

    public final String zzd() {
        return this.zzd;
    }

    private zzahe(int i9, C0302b c0302b, String str, String str2, String str3, String str4, String str5) {
        this.zza = zza(7);
        D.g(c0302b);
        this.zze = c0302b;
        this.zzb = null;
        this.zzc = str2;
        this.zzd = str3;
        this.zzf = null;
        this.zzg = null;
    }

    public final zzahe zza(C0302b c0302b) {
        D.g(c0302b);
        this.zze = c0302b;
        return this;
    }

    public final zzahe zza(String str) {
        this.zzg = str;
        return this;
    }

    private static String zza(int i9) {
        if (i9 == 1) {
            return "PASSWORD_RESET";
        }
        if (i9 == 4) {
            return "VERIFY_EMAIL";
        }
        if (i9 == 6) {
            return "EMAIL_SIGNIN";
        }
        if (i9 != 7) {
            return "REQUEST_TYPE_UNSET_ENUM_VALUE";
        }
        return "VERIFY_AND_CHANGE_EMAIL";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaes
    public final String zza() {
        int i9;
        i9 = 1;
        JSONObject jSONObject = new JSONObject();
        String str = this.zza;
        str.getClass();
        switch (str) {
            case "PASSWORD_RESET":
                break;
            case "VERIFY_EMAIL":
                i9 = 4;
                break;
            case "VERIFY_AND_CHANGE_EMAIL":
                i9 = 7;
                break;
            case "EMAIL_SIGNIN":
                i9 = 6;
                break;
            default:
                i9 = 0;
                break;
        }
        jSONObject.put("requestType", i9);
        String str2 = this.zzb;
        if (str2 != null) {
            jSONObject.put("email", str2);
        }
        String str3 = this.zzc;
        if (str3 != null) {
            jSONObject.put("newEmail", str3);
        }
        String str4 = this.zzd;
        if (str4 != null) {
            jSONObject.put("idToken", str4);
        }
        C0302b c0302b = this.zze;
        if (c0302b != null) {
            jSONObject.put("androidInstallApp", c0302b.f7538e);
            jSONObject.put("canHandleCodeInApp", this.zze.f7540t);
            String str5 = this.zze.f7534a;
            if (str5 != null) {
                jSONObject.put("continueUrl", str5);
            }
            String str6 = this.zze.f7535b;
            if (str6 != null) {
                jSONObject.put("iosBundleId", str6);
            }
            String str7 = this.zze.f7536c;
            if (str7 != null) {
                jSONObject.put("iosAppStoreId", str7);
            }
            String str8 = this.zze.f7537d;
            if (str8 != null) {
                jSONObject.put("androidPackageName", str8);
            }
            String str9 = this.zze.f7539f;
            if (str9 != null) {
                jSONObject.put("androidMinimumVersion", str9);
            }
            String str10 = this.zze.f7543w;
            if (str10 != null) {
                jSONObject.put("dynamicLinkDomain", str10);
            }
            String str11 = this.zze.f7544x;
            if (str11 != null) {
                jSONObject.put("linkDomain", str11);
            }
        }
        String str12 = this.zzf;
        if (str12 != null) {
            jSONObject.put("tenantId", str12);
        }
        String str13 = this.zzg;
        if (str13 != null) {
            zzajc.zza(jSONObject, "captchaResp", str13);
        } else {
            zzajc.zza(jSONObject);
        }
        return jSONObject.toString();
    }
}
