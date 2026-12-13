package com.google.android.recaptcha.internal;

import A7.a;
import B7.i;
import I7.p;
import Q7.C;
import Q7.C0240t;
import Q7.InterfaceC0239s;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzeb extends i implements p {
    int zza;
    final /* synthetic */ zzec zzb;
    final /* synthetic */ InterfaceC0239s zzc;
    final /* synthetic */ long zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeb(zzec zzecVar, InterfaceC0239s interfaceC0239s, long j9, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.zzb = zzecVar;
        this.zzc = interfaceC0239s;
        this.zzd = j9;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new zzeb(this.zzb, this.zzc, this.zzd, interfaceC1572f);
    }

    @Override // I7.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeb) create((C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        zzbd zzbdVar;
        zzeb zzebVar;
        zzci zzciVar;
        zzbd e9;
        zzbq zzbqVar;
        zzdz zzdzVar;
        zzea zzeaVar;
        a aVar = a.f168a;
        if (this.zza != 0) {
            try {
                p8.a.B(obj);
                zzebVar = this;
            } catch (zzbd e10) {
                zzbdVar = e10;
                zzebVar = this;
                zzec zzecVar = zzebVar.zzb;
                zzciVar = zzcm.zzd;
                zzecVar.zzf = zzciVar;
                ((C0240t) zzebVar.zzc).O(zzbdVar);
                return C1502k.f17666a;
            }
        } else {
            p8.a.B(obj);
            try {
                zzbqVar = zzbq.zza;
                zzdzVar = new zzdz(this.zzb);
                zzeaVar = new zzea(this.zzb, this.zzd, this.zzc, null);
                this.zza = 1;
                zzebVar = this;
            } catch (zzbd e11) {
                e9 = e11;
                zzebVar = this;
                zzbdVar = e9;
                zzec zzecVar2 = zzebVar.zzb;
                zzciVar = zzcm.zzd;
                zzecVar2.zzf = zzciVar;
                ((C0240t) zzebVar.zzc).O(zzbdVar);
                return C1502k.f17666a;
            }
            try {
                obj = zzbqVar.zza(zzdzVar, 100L, 1000L, 2.0d, zzeaVar, zzebVar);
                if (obj == aVar) {
                    return aVar;
                }
            } catch (zzbd e12) {
                e9 = e12;
                zzbdVar = e9;
                zzec zzecVar22 = zzebVar.zzb;
                zzciVar = zzcm.zzd;
                zzecVar22.zzf = zzciVar;
                ((C0240t) zzebVar.zzc).O(zzbdVar);
                return C1502k.f17666a;
            }
        }
        ((Boolean) obj).getClass();
        return C1502k.f17666a;
    }
}
