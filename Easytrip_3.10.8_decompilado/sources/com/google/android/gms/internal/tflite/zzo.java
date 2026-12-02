package com.google.android.gms.internal.tflite;

import android.content.Context;
import javax.annotation.Nullable;

/* compiled from: com.google.android.gms:play-services-tflite-impl@@16.3.0 */
/* loaded from: classes2.dex */
final class zzo extends zzr {
    private final Context zza;

    @Nullable
    private final zzu zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzo(Context context, @Nullable zzu zzuVar) {
        this.zza = context;
        this.zzb = zzuVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzr) {
            zzr zzrVar = (zzr) obj;
            if (this.zza.equals(zzrVar.zza()) && this.zzb.equals(zzrVar.zzb())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode();
    }

    public final String toString() {
        zzu zzuVar = this.zzb;
        return "FlagsContext{context=" + this.zza.toString() + ", hermeticFileOverrides=" + zzuVar.toString() + "}";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.tflite.zzr
    public final Context zza() {
        return this.zza;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.tflite.zzr
    @Nullable
    public final zzu zzb() {
        return this.zzb;
    }
}
