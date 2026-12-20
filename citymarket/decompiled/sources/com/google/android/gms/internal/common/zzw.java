package com.google.android.gms.internal.common;

import com.google.android.gms.common.api.Api;

/* loaded from: classes.dex */
abstract class zzw extends zzj {
    final CharSequence zzb;
    final zzo zzc;
    final boolean zzd;
    int zze = 0;
    int zzf;

    protected zzw(zzx zzxVar, CharSequence charSequence) {
        zzo zzoVar;
        boolean z10;
        zzoVar = zzxVar.zza;
        this.zzc = zzoVar;
        z10 = zzxVar.zzb;
        this.zzd = z10;
        this.zzf = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.zzb = charSequence;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
    
        if (r0 >= r1) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        r5.zzb.charAt(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        if (r0 >= r1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        r5.zzb.charAt(r1 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        if (r5.zzd == false) goto L30;
     */
    @Override // com.google.android.gms.internal.common.zzj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final /* bridge */ /* synthetic */ Object zza() {
        int i10;
        int zzd;
        int zzc;
        do {
            i10 = this.zze;
            while (true) {
                int i11 = this.zze;
                if (i11 == -1) {
                    zzb();
                    return null;
                }
                zzd = zzd(i11);
                if (zzd == -1) {
                    zzd = this.zzb.length();
                    this.zze = -1;
                    zzc = -1;
                } else {
                    zzc = zzc(zzd);
                    this.zze = zzc;
                }
                if (zzc != i10) {
                    break;
                }
                int i12 = zzc + 1;
                this.zze = i12;
                if (i12 > this.zzb.length()) {
                    this.zze = -1;
                }
            }
        } while (i10 == zzd);
        int i13 = this.zzf;
        if (i13 == 1) {
            zzd = this.zzb.length();
            this.zze = -1;
            if (zzd > i10) {
                this.zzb.charAt(zzd - 1);
            }
        } else {
            this.zzf = i13 - 1;
        }
        return this.zzb.subSequence(i10, zzd).toString();
    }

    abstract int zzc(int i10);

    abstract int zzd(int i10);
}
