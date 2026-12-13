package com.google.android.recaptcha.internal;

import A7.a;
import Q7.C;
import Q7.E;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class zzft implements zzfo {
    private final C zza;
    private final zzgf zzb;
    private final zzhx zzc;
    private final Map zzd;

    public zzft(C c3, zzgf zzgfVar, zzhx zzhxVar, Map map) {
        this.zza = c3;
        this.zzb = zzgfVar;
        this.zzc = zzhxVar;
        this.zzd = map;
    }

    public static final /* synthetic */ void zzf(zzft zzftVar, zzuf zzufVar, zzgd zzgdVar) {
        zzjh zzb = zzjh.zzb();
        int zza = zzgdVar.zza();
        zzgx zzgxVar = (zzgx) zzftVar.zzd.get(Integer.valueOf(zzufVar.zzf()));
        if (zzgxVar == null) {
            throw new zzce(5, 2, null);
        }
        int zzg = zzufVar.zzg();
        zzue[] zzueVarArr = (zzue[]) zzufVar.zzj().toArray(new zzue[0]);
        zzgxVar.zza(zzg, zzgdVar, (zzue[]) Arrays.copyOf(zzueVarArr, zzueVarArr.length));
        if (zza == zzgdVar.zza()) {
            zzgdVar.zzg(zzgdVar.zza() + 1);
        }
        zzb.zzf();
        long zza2 = zzb.zza(TimeUnit.MICROSECONDS);
        int i9 = zzbk.zza;
        int zzk = zzufVar.zzk();
        if (zzk == 1) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        zzbk.zza(zzk - 2, zza2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzg(List list, zzgd zzgdVar, InterfaceC1572f interfaceC1572f) {
        Object e9 = E.e(new zzfq(zzgdVar, list, this, null), interfaceC1572f);
        return e9 == a.f168a ? e9 : C1502k.f17666a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzh(Exception exc, zzgd zzgdVar, InterfaceC1572f interfaceC1572f) {
        Object e9 = E.e(new zzfr(exc, zzgdVar, this, null), interfaceC1572f);
        return e9 == a.f168a ? e9 : C1502k.f17666a;
    }

    @Override // com.google.android.recaptcha.internal.zzfo
    public final void zza(String str) {
        E.p(this.zza, new zzfs(new zzgd(this.zzb), this, str, null));
    }
}
