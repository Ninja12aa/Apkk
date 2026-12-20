package com.google.android.gms.internal.mlkit_common;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzt {
    private static boolean zza;
    private final String zzb;
    private final zzs zzc;
    private zzs zzd;

    /* synthetic */ zzt(String str, zzr zzrVar) {
        zzs zzsVar = new zzs(null);
        this.zzc = zzsVar;
        this.zzd = zzsVar;
        if (!zza) {
            synchronized (zzt.class) {
                try {
                    if (!zza) {
                        zza = true;
                    }
                } finally {
                }
            }
        }
        str.getClass();
        this.zzb = str;
    }

    private final zzt zzc(String str, Object obj) {
        zzs zzsVar = new zzs(null);
        this.zzd.zzc = zzsVar;
        this.zzd = zzsVar;
        zzsVar.zzb = obj;
        zzsVar.zza = str;
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.zzb);
        sb2.append('{');
        zzs zzsVar = this.zzc.zzc;
        String str = "";
        while (zzsVar != null) {
            Object obj = zzsVar.zzb;
            sb2.append(str);
            String str2 = zzsVar.zza;
            if (str2 != null) {
                sb2.append(str2);
                sb2.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb2.append(obj);
            } else {
                sb2.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r3.length() - 1);
            }
            zzsVar = zzsVar.zzc;
            str = ", ";
        }
        sb2.append('}');
        return sb2.toString();
    }

    public final zzt zza(String str, Object obj) {
        zzc(str, obj);
        return this;
    }

    public final zzt zzb(String str, boolean z10) {
        zzc("isManifestFile", String.valueOf(z10));
        return this;
    }
}
