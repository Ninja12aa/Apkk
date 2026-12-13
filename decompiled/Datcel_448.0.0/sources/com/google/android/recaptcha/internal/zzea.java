package com.google.android.recaptcha.internal;

import A7.a;
import B7.i;
import I7.l;
import Q7.C0240t;
import Q7.InterfaceC0239s;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzea extends i implements l {
    Object zza;
    int zzb;
    final /* synthetic */ zzec zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ InterfaceC0239s zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzea(zzec zzecVar, long j9, InterfaceC0239s interfaceC0239s, InterfaceC1572f interfaceC1572f) {
        super(1, interfaceC1572f);
        this.zzc = zzecVar;
        this.zzd = j9;
        this.zze = interfaceC0239s;
    }

    @Override // B7.a
    public final InterfaceC1572f create(InterfaceC1572f interfaceC1572f) {
        return new zzea(this.zzc, this.zzd, this.zze, interfaceC1572f);
    }

    @Override // I7.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzea) create((InterfaceC1572f) obj)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        zzek zzekVar;
        zzen zzenVar;
        zzbd e9;
        zzdt zzdtVar;
        zzen zzenVar2;
        zzdt zzdtVar2;
        zzcj zzcjVar;
        a aVar = a.f168a;
        int i9 = this.zzb;
        if (i9 == 0) {
            p8.a.B(obj);
            zzekVar = this.zzc.zzb;
            zzen zzf = zzekVar.zzf(41);
            try {
                zzdtVar = this.zzc.zza;
                long j9 = this.zzd;
                this.zza = zzf;
                this.zzb = 1;
                Object zzo = zzdtVar.zzo(j9, this);
                if (zzo != aVar) {
                    zzenVar2 = zzf;
                    obj = zzo;
                }
                return aVar;
            } catch (zzbd e10) {
                zzenVar = zzf;
                e9 = e10;
                this.zzc.zzd = e9;
                zzenVar.zzb(e9);
                throw e9;
            }
        }
        if (i9 != 1) {
            zzenVar = (zzen) this.zza;
            try {
                p8.a.B(obj);
                zzenVar.zza();
                zzec zzecVar = this.zzc;
                zzcjVar = zzcm.zzb;
                zzecVar.zzf = zzcjVar;
                return Boolean.valueOf(((C0240t) this.zze).C(C1502k.f17666a));
            } catch (zzbd e11) {
                e9 = e11;
                this.zzc.zzd = e9;
                zzenVar.zzb(e9);
                throw e9;
            }
        }
        zzenVar2 = (zzen) this.zza;
        try {
            p8.a.B(obj);
        } catch (zzbd e12) {
            e9 = e12;
            zzenVar = zzenVar2;
            this.zzc.zzd = e9;
            zzenVar.zzb(e9);
            throw e9;
        }
        zzsc zzscVar = (zzsc) obj;
        this.zzc.zze = zzscVar;
        zzdtVar2 = this.zzc.zza;
        long j10 = this.zzd;
        this.zza = zzenVar2;
        this.zzb = 2;
        if (zzdtVar2.zzn(zzscVar, j10, this) != aVar) {
            zzenVar = zzenVar2;
            zzenVar.zza();
            zzec zzecVar2 = this.zzc;
            zzcjVar = zzcm.zzb;
            zzecVar2.zzf = zzcjVar;
            return Boolean.valueOf(((C0240t) this.zze).C(C1502k.f17666a));
        }
        return aVar;
    }
}
