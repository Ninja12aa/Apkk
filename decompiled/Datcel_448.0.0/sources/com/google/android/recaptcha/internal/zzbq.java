package com.google.android.recaptcha.internal;

import A7.a;
import I7.l;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class zzbq {
    public static final zzbq zza = new zzbq();

    private zzbq() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ad, code lost:
    
        if (Q7.E.f(r7, r1) != r3) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0081 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00ad -> B:11:0x003d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(l lVar, long j9, long j10, double d4, l lVar2, InterfaceC1572f interfaceC1572f) {
        zzbp zzbpVar;
        int i9;
        long j11;
        long j12;
        double d7;
        l lVar3;
        zzbp zzbpVar2;
        l lVar4;
        l lVar5;
        long j13;
        double d9;
        Exception e9;
        if (interfaceC1572f instanceof zzbp) {
            zzbpVar = (zzbp) interfaceC1572f;
            int i10 = zzbpVar.zzh;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzbpVar.zzh = i10 - Integer.MIN_VALUE;
                Object obj = zzbpVar.zzf;
                a aVar = a.f168a;
                i9 = zzbpVar.zzh;
                if (i9 != 0) {
                    p8.a.B(obj);
                    j11 = j9;
                    j12 = j10;
                    d7 = d4;
                    lVar3 = lVar2;
                    zzbpVar2 = zzbpVar;
                    lVar4 = lVar;
                    zzbpVar2.zza = lVar4;
                    zzbpVar2.zzb = lVar3;
                    zzbpVar2.zzc = j12;
                    zzbpVar2.zze = d7;
                    zzbpVar2.zzd = j11;
                    zzbpVar2.zzh = 1;
                    Object invoke = lVar3.invoke(zzbpVar2);
                    if (invoke != aVar) {
                    }
                } else {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j11 = zzbpVar.zzd;
                        d9 = zzbpVar.zze;
                        j13 = zzbpVar.zzc;
                        lVar3 = (l) zzbpVar.zzb;
                        lVar5 = (l) zzbpVar.zza;
                        p8.a.B(obj);
                        l lVar6 = lVar5;
                        zzbpVar2 = zzbpVar;
                        lVar4 = lVar6;
                        long j14 = j13;
                        d7 = d9;
                        j12 = j14;
                        try {
                        } catch (Exception e10) {
                            e9 = e10;
                            zzbp zzbpVar3 = zzbpVar2;
                            lVar5 = lVar4;
                            zzbpVar = zzbpVar3;
                            double d10 = d7;
                            j13 = j12;
                            d9 = d10;
                            if (((Boolean) lVar5.invoke(e9)).booleanValue()) {
                            }
                        }
                        zzbpVar2.zza = lVar4;
                        zzbpVar2.zzb = lVar3;
                        zzbpVar2.zzc = j12;
                        zzbpVar2.zze = d7;
                        zzbpVar2.zzd = j11;
                        zzbpVar2.zzh = 1;
                        Object invoke2 = lVar3.invoke(zzbpVar2);
                        return invoke2 != aVar ? aVar : invoke2;
                    }
                    j11 = zzbpVar.zzd;
                    d9 = zzbpVar.zze;
                    j13 = zzbpVar.zzc;
                    lVar3 = (l) zzbpVar.zzb;
                    lVar5 = (l) zzbpVar.zza;
                    try {
                        p8.a.B(obj);
                        return obj;
                    } catch (Exception e11) {
                        e9 = e11;
                        if (((Boolean) lVar5.invoke(e9)).booleanValue()) {
                            throw e9;
                        }
                        j11 = (long) (j11 * d9);
                        if (j11 > j13) {
                            j11 = j13;
                        }
                        zzbpVar.zza = lVar5;
                        zzbpVar.zzb = lVar3;
                        zzbpVar.zzc = j13;
                        zzbpVar.zze = d9;
                        zzbpVar.zzd = j11;
                        zzbpVar.zzh = 2;
                    }
                }
            }
        }
        zzbpVar = new zzbp(this, interfaceC1572f);
        Object obj2 = zzbpVar.zzf;
        a aVar2 = a.f168a;
        i9 = zzbpVar.zzh;
        if (i9 != 0) {
        }
    }
}
