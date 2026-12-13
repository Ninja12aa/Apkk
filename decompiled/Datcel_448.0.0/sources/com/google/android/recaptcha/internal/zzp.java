package com.google.android.recaptcha.internal;

import o4.AbstractC1032b;
import r2.AbstractC1198l;
import x7.C1496e;
import x7.C1502k;
import x7.InterfaceC1495d;
import y7.s;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class zzp implements zzy {
    private final zzek zza;
    private final InterfaceC1495d zzb;
    private boolean zzc;

    public zzp(zzek zzekVar) {
        this.zza = zzekVar;
        int i9 = zzav.zza;
        this.zzb = AbstractC1032b.D(zzo.zza);
        this.zzc = true;
    }

    private final zzbf zzg() {
        return (zzbf) this.zzb.getValue();
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final int zza() {
        return 25;
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final zzek zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final Object zzc(String str, InterfaceC1572f interfaceC1572f) {
        zzen zzb = zzz.zzb(this, str);
        String zza = zzg().zza();
        zzb.zza();
        zztf zzf = zzti.zzf();
        zztg zzf2 = zzth.zzf();
        zzf2.zzw(zza);
        zzf.zze(AbstractC1198l.m(zzf2.zzk()));
        return zzz.zza(this, (zzti) zzf.zzk());
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final Object zzd(zzse zzseVar, InterfaceC1572f interfaceC1572f) {
        zzen zzc = zzz.zzc(this);
        int length = zzseVar.zzl().length();
        C1502k c1502k = C1502k.f17666a;
        if (length == 0) {
            this.zzc = false;
            zzc.zzb(new zzbd(zzbb.zzb, zzba.zzab, null));
            return c1502k;
        }
        zzg().zzb(s.E(new C1496e("_GRECAPTCHA_KC", zzseVar.zzl())));
        zzc.zza();
        return c1502k;
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final void zze(zzsr zzsrVar) {
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final boolean zzf() {
        return this.zzc;
    }
}
