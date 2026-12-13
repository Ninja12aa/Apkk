package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
abstract class zzac extends zzd<String> {
    final CharSequence zza;
    private final zzf zzb;
    private final boolean zzc;
    private int zzd = 0;
    private int zze;

    public zzac(zzv zzvVar, CharSequence charSequence) {
        zzf zzfVar;
        int i9;
        zzfVar = zzvVar.zza;
        this.zzb = zzfVar;
        this.zzc = false;
        i9 = zzvVar.zzc;
        this.zze = i9;
        this.zza = charSequence;
    }

    public abstract int zza(int i9);

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzd
    public final /* synthetic */ String zza() {
        int i9 = this.zzd;
        while (true) {
            int i10 = this.zzd;
            if (i10 == -1) {
                zzb();
                return null;
            }
            int zzb = zzb(i10);
            if (zzb == -1) {
                zzb = this.zza.length();
                this.zzd = -1;
            } else {
                this.zzd = zza(zzb);
            }
            int i11 = this.zzd;
            if (i11 != i9) {
                while (i9 < zzb && this.zzb.zza(this.zza.charAt(i9))) {
                    i9++;
                }
                while (zzb > i9 && this.zzb.zza(this.zza.charAt(zzb - 1))) {
                    zzb--;
                }
                int i12 = this.zze;
                if (i12 == 1) {
                    zzb = this.zza.length();
                    this.zzd = -1;
                    while (zzb > i9 && this.zzb.zza(this.zza.charAt(zzb - 1))) {
                        zzb--;
                    }
                } else {
                    this.zze = i12 - 1;
                }
                return this.zza.subSequence(i9, zzb).toString();
            }
            int i13 = i11 + 1;
            this.zzd = i13;
            if (i13 > this.zza.length()) {
                this.zzd = -1;
            }
        }
    }

    public abstract int zzb(int i9);
}
