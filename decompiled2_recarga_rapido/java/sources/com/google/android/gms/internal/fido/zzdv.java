package com.google.android.gms.internal.fido;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-fido@@21.0.0 */
/* loaded from: classes3.dex */
public final class zzdv {
    private static final zzdz zza = new zzds();
    private static final zzdy zzb = new zzdt();
    private final zzdz zze;
    private final Map zzc = new HashMap();
    private final Map zzd = new HashMap();
    private zzdy zzf = null;

    public final zzdv zza(zzdy zzdyVar) {
        this.zzf = zzdyVar;
        return this;
    }

    public final zzea zzd() {
        return new zzdx(this, null);
    }

    public final void zzg(zzdk zzdkVar) {
        zzfk.zza(zzdkVar, SDKConstants.PARAM_KEY);
        if (zzdkVar.zzb()) {
            zzdy zzdyVar = zzb;
            zzfk.zza(zzdkVar, SDKConstants.PARAM_KEY);
            if (zzdkVar.zzb()) {
                this.zzc.remove(zzdkVar);
                this.zzd.put(zzdkVar, zzdyVar);
                return;
            }
            throw new IllegalArgumentException("key must be repeating");
        }
        zzdz zzdzVar = zza;
        zzfk.zza(zzdkVar, SDKConstants.PARAM_KEY);
        this.zzd.remove(zzdkVar);
        this.zzc.put(zzdkVar, zzdzVar);
    }
}
