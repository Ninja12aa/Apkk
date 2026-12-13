package com.google.android.recaptcha.internal;

import A7.a;
import B7.i;
import I7.p;
import Q7.C;
import java.util.List;
import java.util.concurrent.TimeUnit;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzfs extends i implements p {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzgd zzd;
    final /* synthetic */ zzft zze;
    final /* synthetic */ String zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgd zzgdVar, zzft zzftVar, String str, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.zzd = zzgdVar;
        this.zze = zzftVar;
        this.zzf = str;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new zzfs(this.zzd, this.zze, this.zzf, interfaceC1572f);
    }

    @Override // I7.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x007f, code lost:
    
        if (r7 != r0) goto L20;
     */
    @Override // B7.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        zzhx zzhxVar;
        Object zzg;
        zzub zzubVar;
        zzjh zzjhVar;
        a aVar = a.f168a;
        int i9 = this.zzc;
        try {
        } catch (Exception e9) {
            zzft zzftVar = this.zze;
            zzgd zzgdVar = this.zzd;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzh = zzftVar.zzh(e9, zzgdVar, this);
        }
        if (i9 == 0) {
            p8.a.B(obj);
            this.zzd.zza = new zzbn();
            zzub zzi = zzub.zzi(zzkh.zzh().zzj(this.zzf));
            zzi.zzf();
            zzhxVar = this.zze.zzc;
            zztz zza = zzhxVar.zza(zzi);
            zzjh zzb = zzjh.zzb();
            zzft zzftVar2 = this.zze;
            List zzi2 = zza.zzi();
            zzgd zzgdVar2 = this.zzd;
            this.zza = zzi;
            this.zzb = zzb;
            this.zzc = 1;
            zzg = zzftVar2.zzg(zzi2, zzgdVar2, this);
            if (zzg != aVar) {
                zzubVar = zzi;
                zzjhVar = zzb;
            }
            return aVar;
        }
        if (i9 != 1) {
            p8.a.B(obj);
            return C1502k.f17666a;
        }
        zzjhVar = (zzjh) this.zzb;
        zzubVar = (zzub) this.zza;
        p8.a.B(obj);
        zzjhVar.zzf();
        new Long(zzjhVar.zza(TimeUnit.MICROSECONDS));
        zzubVar.zzf();
        return C1502k.f17666a;
    }
}
