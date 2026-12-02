package com.google.android.gms.tflite.dynamite.internal;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.tflite.zzm;

/* compiled from: com.google.android.gms:play-services-tflite-impl@@16.3.0 */
/* loaded from: classes2.dex */
public final class zzj {
    private final Context zzc;
    private final CustomerInfo zzd;
    private final com.google.android.gms.tflite.dynamite.zzc zze;
    private final int zzf;
    private final boolean zzg;
    private static final String zzb = "com.google.android.gms.".concat(String.valueOf(zzm.zza.getName()));
    public static final long zza = zzm.zza.getVersion();

    private zzj(Context context, CustomerInfo customerInfo, com.google.android.gms.tflite.dynamite.zzc zzcVar, int i, boolean z, boolean z2) {
        this.zzc = context;
        this.zzd = customerInfo;
        this.zze = zzcVar;
        this.zzf = i;
        this.zzg = z;
    }

    public static zzi zza(Context context, long j) throws DynamiteModule.LoadingException {
        com.google.android.gms.internal.tflite.zzh zzhVar = new com.google.android.gms.internal.tflite.zzh(DynamiteModule.PREFER_HIGHEST_OR_LOCAL_VERSION);
        DynamiteModule load = DynamiteModule.load(context, zzhVar, zzb);
        int zza2 = zzhVar.zza();
        if (zza2 == 0 || zza2 >= j) {
            return new zzi(load, zza2);
        }
        throw new IllegalStateException(String.format("Dynamite module version %d does not meet minimum requirement of %d", Integer.valueOf(zza2), Long.valueOf(j)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object zzc() throws RemoteException, DynamiteModule.LoadingException {
        if (this.zzf >= 221902000) {
            return ObjectWrapper.unwrap(this.zze.zzf(ObjectWrapper.wrap(this.zzc), new zzb(this.zzd, this.zzg, false)));
        }
        Preconditions.checkState(!this.zzg);
        if (this.zzf < 214812000) {
            long zzd = this.zze.zzd(ObjectWrapper.wrap(this.zzc), this.zzd);
            Context context = this.zzc;
            return new zzd(zzd, ObjectWrapper.unwrap(com.google.android.gms.tflite.dynamite.zze.zza(zza(context, zza).zzb("com.google.android.gms.tflite.dynamite.TfLiteLoggerCreator")).zzd(ObjectWrapper.wrap(context), this.zzd)), false);
        }
        return ObjectWrapper.unwrap(this.zze.zze(ObjectWrapper.wrap(this.zzc), this.zzd));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzj zzb(Context context, CustomerInfo customerInfo, boolean z, boolean z2) throws DynamiteModule.LoadingException {
        zzi zza2 = zza(context, z ? 221902000L : zza);
        return new zzj(context, customerInfo, com.google.android.gms.tflite.dynamite.zzb.zza(zza2.zzb("com.google.android.gms.tflite.dynamite.TfLiteDynamiteLoaderImpl")), zza2.zza(), z, false);
    }
}
