package com.google.android.gms.internal.measurement;

import android.content.Context;

/* loaded from: classes.dex */
final class zzel extends zzfg {
    private final Context zza;
    private final zzfp<zzfn<zzew>> zzb;

    zzel(Context context, zzfp<zzfn<zzew>> zzfpVar) {
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        this.zza = context;
        this.zzb = zzfpVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfg) {
            zzfg zzfgVar = (zzfg) obj;
            if (this.zza.equals(zzfgVar.zza())) {
                zzfp<zzfn<zzew>> zzfpVar = this.zzb;
                zzfp<zzfn<zzew>> zzb = zzfgVar.zzb();
                if (zzfpVar != null ? zzfpVar.equals(zzb) : zzb == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.zza.hashCode() ^ 1000003) * 1000003;
        zzfp<zzfn<zzew>> zzfpVar = this.zzb;
        return hashCode ^ (zzfpVar == null ? 0 : zzfpVar.hashCode());
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zza);
        String valueOf2 = String.valueOf(this.zzb);
        StringBuilder sb2 = new StringBuilder(valueOf.length() + 46 + valueOf2.length());
        sb2.append("FlagsContext{context=");
        sb2.append(valueOf);
        sb2.append(", hermeticFileOverrides=");
        sb2.append(valueOf2);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.measurement.zzfg
    final Context zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzfg
    final zzfp<zzfn<zzew>> zzb() {
        return this.zzb;
    }
}
