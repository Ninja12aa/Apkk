package com.google.android.recaptcha.internal;

import A7.a;
import B7.i;
import I7.p;
import Q7.C;
import Q7.C0240t;
import Q7.E;
import Q7.InterfaceC0239s;
import kotlin.jvm.internal.r;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzam extends i implements p {
    Object zza;
    int zzb;
    final /* synthetic */ zzan zzc;
    final /* synthetic */ zzen zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzam(zzan zzanVar, zzen zzenVar, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.zzc = zzanVar;
        this.zzd = zzenVar;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new zzam(this.zzc, this.zzd, interfaceC1572f);
    }

    @Override // I7.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzam) create((C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    @Override // B7.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        r rVar;
        Exception e9;
        Throwable th;
        a aVar = a.f168a;
        if (this.zzb != 0) {
            rVar = (r) this.zza;
            try {
                p8.a.B(obj);
            } catch (Exception e10) {
                e9 = e10;
                InterfaceC0239s zzf = this.zzc.zzf();
                th = (Throwable) rVar.f13730a;
                if (th == null) {
                    th = e9;
                }
                ((C0240t) zzf).O(th);
                this.zzc.zze = zzao.zza;
                this.zzd.zzb(new zzbd(zzbb.zzb, zzba.zza, e9.getMessage()));
                return C1502k.f17666a;
            }
        } else {
            p8.a.B(obj);
            r rVar2 = new r();
            try {
                zzal zzalVar = new zzal(this.zzc, this.zzd, rVar2, null);
                this.zza = rVar2;
                this.zzb = 1;
                if (E.y(60000L, zzalVar, this) == aVar) {
                    return aVar;
                }
            } catch (Exception e11) {
                rVar = rVar2;
                e9 = e11;
                InterfaceC0239s zzf2 = this.zzc.zzf();
                th = (Throwable) rVar.f13730a;
                if (th == null) {
                }
                ((C0240t) zzf2).O(th);
                this.zzc.zze = zzao.zza;
                this.zzd.zzb(new zzbd(zzbb.zzb, zzba.zza, e9.getMessage()));
                return C1502k.f17666a;
            }
        }
        return C1502k.f17666a;
    }
}
