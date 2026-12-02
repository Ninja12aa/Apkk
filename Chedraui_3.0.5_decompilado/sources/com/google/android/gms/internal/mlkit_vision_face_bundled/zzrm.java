package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzrm implements zzrl {
    public static final zzaa<Boolean> zza;
    public static final zzaa<Boolean> zzb;
    public static final zzaa<Boolean> zzc;
    public static final zzaa<Boolean> zzd;
    public static final zzaa<Boolean> zze;
    public static final zzaa<Boolean> zzf;
    public static final zzaa<Boolean> zzg;
    public static final zzaa<Boolean> zzh;
    public static final zzaa<Boolean> zzi;
    public static final zzaa<Boolean> zzj;

    static {
        zzy zza2 = new zzy(zzt.zza("com.google.android.gms.vision.sdk")).zza("vision.sdk:");
        zza = zza2.zzb("MlkitRequests__allow_barcode_request", true);
        zzb = zza2.zzb("MlkitRequests__allow_face_request", true);
        zzc = zza2.zzb("MlkitRequests__allow_label_request", true);
        zzd = zza2.zzb("MlkitRequests__allow_text_request", true);
        zze = zza2.zzb("MlkitRequests__enable_barcode_telemetry_logging", false);
        zzf = zza2.zzb("MlkitRequests__enable_face_telemetry_logging", false);
        zzg = zza2.zzb("MlkitRequests__enable_label_telemetry_logging", false);
        zzh = zza2.zzb("MlkitRequests__enable_text_telemetry_logging", false);
        zzi = zza2.zzb("MlkitRequests__enable_vision_custom_ica_telemetry_logging", false);
        zzj = zza2.zzb("MlkitRequests__switch_face_to_mlkit_logging", false);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzrl
    public final boolean zza() {
        return zzf.zzb().booleanValue();
    }
}
