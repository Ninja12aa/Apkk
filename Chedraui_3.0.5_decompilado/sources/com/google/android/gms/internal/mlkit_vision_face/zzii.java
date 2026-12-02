package com.google.android.gms.internal.mlkit_vision_face;

import com.google.android.gms.common.internal.Objects;

/* compiled from: com.google.android.gms:play-services-mlkit-face-detection@@16.2.0 */
/* loaded from: classes.dex */
public final class zzii {
    private final zzih zza;
    private final Integer zzb;
    private final Integer zzc;
    private final Boolean zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzii(zzig zzigVar, zzif zzifVar) {
        zzih zzihVar;
        Integer num;
        zzihVar = zzigVar.zza;
        this.zza = zzihVar;
        num = zzigVar.zzb;
        this.zzb = num;
        this.zzc = null;
        this.zzd = null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzii)) {
            return false;
        }
        zzii zziiVar = (zzii) obj;
        if (Objects.equal(this.zza, zziiVar.zza) && Objects.equal(this.zzb, zziiVar.zzb)) {
            Integer num = zziiVar.zzc;
            if (Objects.equal(null, null)) {
                Boolean bool = zziiVar.zzd;
                if (Objects.equal(null, null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, this.zzb, null, null);
    }

    public final zzih zza() {
        return this.zza;
    }

    public final Integer zzb() {
        return this.zzb;
    }
}
