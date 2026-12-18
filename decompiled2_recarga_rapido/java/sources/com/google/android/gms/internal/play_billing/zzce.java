package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import java.util.Objects;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
public final class zzce extends zzbv {
    public zzce() {
        super(4);
    }

    public final zzce zzb(Object obj) {
        obj.getClass();
        int length = this.zza.length;
        int zza = zzbv.zza(length, this.zzb + 1);
        if (zza > length || this.zzc) {
            this.zza = Arrays.copyOf(this.zza, zza);
            this.zzc = false;
        }
        Object[] objArr = this.zza;
        int i = this.zzb;
        this.zzb = i + 1;
        objArr[i] = obj;
        return this;
    }

    public final zzcf zzc() {
        zzcf zzm;
        int i = this.zzb;
        if (i == 0) {
            return zzcp.zza;
        }
        if (i == 1) {
            return new zzcr(Objects.requireNonNull(this.zza[0]));
        }
        zzm = zzcf.zzm(i, this.zza);
        this.zzb = zzm.size();
        this.zzc = true;
        return zzm;
    }
}
