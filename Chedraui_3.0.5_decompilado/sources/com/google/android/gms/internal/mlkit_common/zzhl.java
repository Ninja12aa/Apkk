package com.google.android.gms.internal.mlkit_common;

import com.google.android.gms.common.internal.Objects;

/* compiled from: com.google.mlkit:common@@17.2.0 */
/* loaded from: classes.dex */
public final class zzhl {
    private final zzhh zza;
    private final zzhk zzb;
    private final zzhk zzc;
    private final Boolean zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzhl(zzhj zzhjVar, zzhi zzhiVar) {
        zzhh zzhhVar;
        zzhhVar = zzhjVar.zza;
        this.zza = zzhhVar;
        this.zzb = null;
        this.zzc = null;
        this.zzd = null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzhl)) {
            return false;
        }
        zzhl zzhlVar = (zzhl) obj;
        if (Objects.equal(this.zza, zzhlVar.zza)) {
            zzhk zzhkVar = zzhlVar.zzb;
            if (Objects.equal(null, null)) {
                zzhk zzhkVar2 = zzhlVar.zzc;
                if (Objects.equal(null, null)) {
                    Boolean bool = zzhlVar.zzd;
                    if (Objects.equal(null, null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, null, null, null);
    }

    public final zzhh zza() {
        return this.zza;
    }
}
