package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
public final class zzbh {
    private final String zza;
    private final zzbg zzb;
    private zzbg zzc;

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.zza);
        sb.append('{');
        zzbg zzbgVar = this.zzb.zzb;
        String str = "";
        while (zzbgVar != null) {
            Object obj = zzbgVar.zza;
            sb.append(str);
            if (obj != null && obj.getClass().isArray()) {
                sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r3.length() - 1);
            } else {
                sb.append(obj);
            }
            zzbgVar = zzbgVar.zzb;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }

    public final zzbh zza(Object obj) {
        zzbg zzbgVar = new zzbg();
        this.zzc.zzb = zzbgVar;
        this.zzc = zzbgVar;
        zzbgVar.zza = obj;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzbh(String str, zzbi zzbiVar) {
        zzbg zzbgVar = new zzbg();
        this.zzb = zzbgVar;
        this.zzc = zzbgVar;
        str.getClass();
        this.zza = str;
    }
}
