package com.google.android.gms.internal.common;

/* loaded from: classes.dex */
final class zzu extends zzx {
    final /* synthetic */ zzp zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzu(zzy zzyVar, CharSequence charSequence, zzp zzpVar) {
        super(zzyVar, charSequence);
        this.zza = zzpVar;
    }

    @Override // com.google.android.gms.internal.common.zzx
    public final int zzc(int i9) {
        CharSequence charSequence = ((zzx) this).zzb;
        int length = charSequence.length();
        zzt.zzc(i9, length, "index");
        while (i9 < length) {
            if (this.zza.zza(charSequence.charAt(i9))) {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.common.zzx
    public final int zzd(int i9) {
        return i9 + 1;
    }
}
