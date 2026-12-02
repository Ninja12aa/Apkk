package com.google.android.gms.internal.measurement;

import androidx.camera.camera2.internal.Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class zzkz implements zzll {
    private final zzkt zza;
    private final zzmf zzb;
    private final boolean zzc;
    private final zziz zzd;

    @Override // com.google.android.gms.internal.measurement.zzll
    public final int zza(Object obj) {
        zzmf zzmfVar = this.zzb;
        int zzb = zzmfVar.zzb(zzmfVar.zzd(obj));
        return this.zzc ? zzb + this.zzd.zza(obj).zza() : zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final int zzb(Object obj) {
        int hashCode = this.zzb.zzd(obj).hashCode();
        return this.zzc ? (hashCode * 53) + this.zzd.zza(obj).hashCode() : hashCode;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzkz zza(zzmf zzmfVar, zziz zzizVar, zzkt zzktVar) {
        return new zzkz(zzmfVar, zzizVar, zzktVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final Object zza() {
        zzkt zzktVar = this.zza;
        if (zzktVar instanceof zzjk) {
            return ((zzjk) zzktVar).zzcd();
        }
        return zzktVar.zzch().zzaj();
    }

    private zzkz(zzmf zzmfVar, zziz zzizVar, zzkt zzktVar) {
        this.zzb = zzmfVar;
        this.zzc = zzizVar.zza(zzktVar);
        this.zzd = zzizVar;
        this.zza = zzktVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final void zzc(Object obj) {
        this.zzb.zzf(obj);
        this.zzd.zzc(obj);
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final void zza(Object obj, Object obj2) {
        zzln.zza(this.zzb, obj, obj2);
        if (this.zzc) {
            zzln.zza(this.zzd, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final void zza(Object obj, byte[] bArr, int i, int i2, zzhv zzhvVar) {
        zzjk zzjkVar = (zzjk) obj;
        if (zzjkVar.zzb == zzme.zzc()) {
            zzjkVar.zzb = zzme.zzd();
        }
        Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0.m(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final void zza(Object obj, zzna zznaVar) {
        Iterator zzd = this.zzd.zza(obj).zzd();
        if (zzd.hasNext()) {
            Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0.m(((Map.Entry) zzd.next()).getKey());
            throw null;
        }
        zzmf zzmfVar = this.zzb;
        zzmfVar.zza(zzmfVar.zzd(obj), zznaVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final boolean zzb(Object obj, Object obj2) {
        if (!this.zzb.zzd(obj).equals(this.zzb.zzd(obj2))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zza(obj).equals(this.zzd.zza(obj2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final boolean zzd(Object obj) {
        return this.zzd.zza(obj).zzg();
    }
}
