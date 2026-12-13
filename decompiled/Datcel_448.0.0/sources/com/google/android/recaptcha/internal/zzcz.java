package com.google.android.recaptcha.internal;

import A7.a;
import B7.i;
import I7.p;
import com.google.android.recaptcha.RecaptchaAction;
import x7.C1498g;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzcz extends i implements p {
    int zza;
    final /* synthetic */ zzdc zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ RecaptchaAction zzd;
    final /* synthetic */ String zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcz(zzdc zzdcVar, long j9, RecaptchaAction recaptchaAction, String str, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.zzb = zzdcVar;
        this.zzc = j9;
        this.zzd = recaptchaAction;
        this.zze = str;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new zzcz(this.zzb, this.zzc, this.zzd, this.zze, interfaceC1572f);
    }

    @Override // I7.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcz) create((zzek) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        zzcn zzcnVar;
        a aVar = a.f168a;
        int i9 = this.zza;
        p8.a.B(obj);
        if (i9 == 0) {
            zzdc.zze(this.zzb, this.zzc, this.zzd);
            zzdc zzdcVar = this.zzb;
            String str = this.zze;
            RecaptchaAction recaptchaAction = this.zzd;
            long j9 = this.zzc;
            zzcnVar = zzdcVar.zzb;
            this.zza = 1;
            obj = zzcnVar.zza(str, recaptchaAction, j9, this);
            if (obj == aVar) {
                return aVar;
            }
        }
        return new C1498g((String) obj);
    }
}
