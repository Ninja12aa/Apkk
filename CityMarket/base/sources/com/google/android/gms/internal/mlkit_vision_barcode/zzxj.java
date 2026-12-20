package com.google.android.gms.internal.mlkit_vision_barcode;

import android.util.Log;
import p275r5.C3241j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
final class zzxj implements zzeh {
    final /* synthetic */ zzrc zza;
    final /* synthetic */ float zzb;
    final /* synthetic */ zzxn zzc;
    final /* synthetic */ float zzd;
    final /* synthetic */ zzxk zze;

    public zzxj(zzxk zzxkVar, zzrc zzrcVar, float f10, zzxn zzxnVar, float f11) {
        this.zza = zzrcVar;
        this.zzb = f10;
        this.zzc = zzxnVar;
        this.zzd = f11;
        this.zze = zzxkVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzeh
    public final void zza(Throwable th) {
        C3241j c3241j = zzxk.zzf;
        String str = "Unable to set zoom to " + this.zzd;
        if (Log.isLoggable(c3241j.f35598a, 5)) {
            Log.w("AutoZoom", c3241j.f(str), th);
        }
        this.zze.zzg.set(false);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzeh
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        Float f10 = (Float) obj;
        if (f10.floatValue() >= 1.0f) {
            zzxk.zzg(this.zze, f10.floatValue());
            this.zze.zzq(this.zza, this.zzb, f10.floatValue(), this.zzc);
        }
        this.zze.zzg.set(false);
    }
}
