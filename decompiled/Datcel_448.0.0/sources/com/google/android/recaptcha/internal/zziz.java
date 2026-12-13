package com.google.android.recaptcha.internal;

import A7.a;
import B7.i;
import I7.p;
import Q7.C;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zziz extends i implements p {
    Object zza;
    int zzb;
    final /* synthetic */ zzja zzc;
    final /* synthetic */ zzen zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziz(zzja zzjaVar, zzen zzenVar, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.zzc = zzjaVar;
        this.zzd = zzenVar;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new zziz(this.zzc, this.zzd, interfaceC1572f);
    }

    @Override // I7.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zziz) create((C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
    
        if (Q7.E.y(20000, r6, r5) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0029, code lost:
    
        if (r6.zzx(r5) != r0) goto L15;
     */
    @Override // B7.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzbd zzbdVar;
        a aVar = a.f168a;
        int i9 = this.zzb;
        try {
        } catch (Exception e9) {
            e9.getMessage();
            zzbd zza = zzf.zza(e9, new zzbd(zzbb.zzb, zzba.zzV, e9.getMessage()));
            zzcb zzm = this.zzc.zzm();
            zzje zzjeVar = zzje.zza;
            this.zza = zza;
            this.zzb = 3;
            if (zzm.zzc(zzjeVar, this) != aVar) {
                zzbdVar = zza;
            }
            return aVar;
        }
        if (i9 == 0) {
            p8.a.B(obj);
            zzja zzjaVar = this.zzc;
            this.zzb = 1;
        } else {
            if (i9 != 1) {
                if (i9 == 2) {
                    p8.a.B(obj);
                    return C1502k.f17666a;
                }
                zzbdVar = (zzbd) this.zza;
                p8.a.B(obj);
                this.zzd.zzb(zzbdVar);
                return C1502k.f17666a;
            }
            p8.a.B(obj);
        }
        zziy zziyVar = new zziy(this.zzc, this.zzd, null);
        this.zzb = 2;
    }
}
