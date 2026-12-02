package com.google.android.gms.internal.mlkit_vision_face_bundled;

import android.content.Context;
import java.util.Objects;
import javax.annotation.Nullable;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
final class zzg extends zzz {
    private final Context zza;
    private final zzcb<zzbu<zzr>> zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzg(Context context, @Nullable zzcb<zzbu<zzr>> zzcbVar) {
        Objects.requireNonNull(context, "Null context");
        this.zza = context;
        this.zzb = zzcbVar;
    }

    public final boolean equals(Object obj) {
        zzcb<zzbu<zzr>> zzcbVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzz) {
            zzz zzzVar = (zzz) obj;
            if (this.zza.equals(zzzVar.zza()) && ((zzcbVar = this.zzb) != null ? zzcbVar.equals(zzzVar.zzb()) : zzzVar.zzb() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.zza.hashCode() ^ 1000003) * 1000003;
        zzcb<zzbu<zzr>> zzcbVar = this.zzb;
        return hashCode ^ (zzcbVar == null ? 0 : zzcbVar.hashCode());
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zza);
        String valueOf2 = String.valueOf(this.zzb);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 46 + String.valueOf(valueOf2).length());
        sb.append("FlagsContext{context=");
        sb.append(valueOf);
        sb.append(", hermeticFileOverrides=");
        sb.append(valueOf2);
        sb.append("}");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzz
    public final Context zza() {
        return this.zza;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzz
    @Nullable
    public final zzcb<zzbu<zzr>> zzb() {
        return this.zzb;
    }
}
