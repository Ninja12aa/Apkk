package com.google.android.recaptcha.internal;

import A7.a;
import B7.i;
import I7.p;
import Q7.B;
import Q7.C;
import Q7.InterfaceC0226g0;
import java.util.Arrays;
import kotlin.jvm.internal.s;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzfr extends i implements p {
    final /* synthetic */ Exception zza;
    final /* synthetic */ zzgd zzb;
    final /* synthetic */ zzft zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfr(Exception exc, zzgd zzgdVar, zzft zzftVar, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.zza = exc;
        this.zzb = zzgdVar;
        this.zzc = zzftVar;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        zzfr zzfrVar = new zzfr(this.zza, this.zzb, this.zzc, interfaceC1572f);
        zzfrVar.zzd = obj;
        return zzfrVar;
    }

    @Override // I7.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfr) create((C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        zztd zztdVar;
        a aVar = a.f168a;
        p8.a.B(obj);
        C c3 = (C) this.zzd;
        Exception exc = this.zza;
        if (exc instanceof zzce) {
            zztdVar = ((zzce) exc).zza();
            zztdVar.zze(this.zzb.zza());
        } else {
            zzgd zzgdVar = this.zzb;
            zztd zzf = zzte.zzf();
            zzf.zze(zzgdVar.zza());
            zzf.zzr(2);
            zzf.zzq(2);
            zztdVar = zzf;
        }
        zzte zzteVar = (zzte) zztdVar.zzk();
        zzteVar.zzl();
        zzteVar.zzk();
        s.a(this.zza.getClass()).c();
        this.zza.getMessage();
        zzgd zzgdVar2 = this.zzb;
        zzbn zzb = zzgdVar2.zzb();
        zzbn zzbnVar = zzgdVar2.zza;
        if (zzbnVar == null) {
            zzbnVar = null;
        }
        zzrl zza = zzev.zza(zzb, zzbnVar);
        String zzd = this.zzb.zzd();
        if (zzd.length() == 0) {
            zzd = "recaptcha.m.Main.rge";
        }
        InterfaceC0226g0 interfaceC0226g0 = (InterfaceC0226g0) c3.a().get(B.f5504b);
        if (interfaceC0226g0 != null ? interfaceC0226g0.isActive() : true) {
            zzft zzftVar = this.zzc;
            zzkh zzh = zzkh.zzh();
            byte[] zzd2 = zzteVar.zzd();
            String zzi = zzh.zzi(zzd2, 0, zzd2.length);
            zzkh zzh2 = zzkh.zzh();
            byte[] zzd3 = zza.zzd();
            zzftVar.zzb.zzd().zzb(zzd, (String[]) Arrays.copyOf(new String[]{zzi, zzh2.zzi(zzd3, 0, zzd3.length)}, 2));
        }
        return C1502k.f17666a;
    }
}
