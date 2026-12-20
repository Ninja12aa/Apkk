package com.google.android.gms.internal.mlkit_vision_common;

import com.google.android.datatransport.Priority;

/* loaded from: classes.dex */
final class zzhd extends zzhf {
    private final String zza;
    private final boolean zzb;
    private final boolean zzc;
    private final Priority zzd;
    private final int zze;

    /* synthetic */ zzhd(String str, boolean z10, boolean z11, Priority priority, int i10, zzhb zzhbVar) {
        this.zza = str;
        this.zzb = z10;
        this.zzc = z11;
        this.zzd = priority;
        this.zze = i10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzhf) {
            zzhf zzhfVar = (zzhf) obj;
            if (this.zza.equals(zzhfVar.zza()) && this.zzb == zzhfVar.zzb() && this.zzc == zzhfVar.zzc() && this.zzd.equals(zzhfVar.zzd()) && this.zze == zzhfVar.zze()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.zza.hashCode() ^ 1000003) * 1000003) ^ (true != this.zzb ? 1237 : 1231)) * 1000003) ^ (true != this.zzc ? 1237 : 1231)) * 1000003) ^ this.zzd.hashCode()) * 1000003) ^ this.zze;
    }

    public final String toString() {
        String str = this.zza;
        boolean z10 = this.zzb;
        boolean z11 = this.zzc;
        String valueOf = String.valueOf(this.zzd);
        int i10 = this.zze;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 129 + valueOf.length());
        sb2.append("MLKitLoggingOptions{libraryName=");
        sb2.append(str);
        sb2.append(", enableClearcut=");
        sb2.append(z10);
        sb2.append(", enableFirelog=");
        sb2.append(z11);
        sb2.append(", firelogEventPriority=");
        sb2.append(valueOf);
        sb2.append(", firelogEventType=");
        sb2.append(i10);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhf
    public final String zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhf
    public final boolean zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhf
    public final boolean zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhf
    public final Priority zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhf
    public final int zze() {
        return this.zze;
    }
}
