package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
final class zzkq extends zzks {
    private String zza;
    private Boolean zzb;
    private Integer zzc;

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzks
    public final zzks zza(boolean z) {
        this.zzb = true;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzks
    public final zzks zzb(int i) {
        this.zzc = 1;
        return this;
    }

    public final zzks zzc(String str) {
        this.zza = "optional-module-face";
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzks
    public final zzkt zzd() {
        Boolean bool;
        String str = this.zza;
        if (str == null || (bool = this.zzb) == null || this.zzc == null) {
            StringBuilder sb = new StringBuilder();
            if (this.zza == null) {
                sb.append(" libraryName");
            }
            if (this.zzb == null) {
                sb.append(" enableFirelog");
            }
            if (this.zzc == null) {
                sb.append(" firelogEventType");
            }
            String valueOf = String.valueOf(sb);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 28);
            sb2.append("Missing required properties:");
            sb2.append(valueOf);
            throw new IllegalStateException(sb2.toString());
        }
        return new zzkr(str, bool.booleanValue(), this.zzc.intValue(), null);
    }
}
