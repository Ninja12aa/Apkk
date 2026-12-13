package com.google.android.recaptcha.internal;

import A7.a;
import com.google.android.recaptcha.RecaptchaAction;
import kotlin.jvm.internal.k;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class zzef implements zzcn {
    private final zzdt zza;
    private zzcm zzb;
    private zzsc zzc;

    public zzef(zzdt zzdtVar) {
        zzcl zzclVar;
        this.zza = zzdtVar;
        zzclVar = zzcm.zza;
        this.zzb = zzclVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0055  */
    @Override // com.google.android.recaptcha.internal.zzcn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(String str, RecaptchaAction recaptchaAction, long j9, InterfaceC1572f interfaceC1572f) {
        zzed zzedVar;
        Object obj;
        a aVar;
        int i9;
        zzcj zzcjVar;
        String str2;
        RecaptchaAction recaptchaAction2;
        double d4;
        zzef zzefVar;
        zzsc zzscVar;
        String str3;
        zzef zzefVar2;
        try {
            if (interfaceC1572f instanceof zzed) {
                zzedVar = (zzed) interfaceC1572f;
                int i10 = zzedVar.zzd;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    zzedVar.zzd = i10 - Integer.MIN_VALUE;
                    zzed zzedVar2 = zzedVar;
                    obj = zzedVar2.zzb;
                    aVar = a.f168a;
                    i9 = zzedVar2.zzd;
                    if (i9 != 0) {
                        p8.a.B(obj);
                        zzcm zzcmVar = this.zzb;
                        zzcjVar = zzcm.zzb;
                        if (!k.a(zzcmVar, zzcjVar)) {
                            throw new zzbd(zzbb.zzb, zzba.zzar, null);
                        }
                        double d7 = j9;
                        zzdt zzdtVar = this.zza;
                        double d9 = 0.45d * d7;
                        zzedVar2.zze = this;
                        zzedVar2.zzf = str;
                        zzedVar2.zzg = recaptchaAction;
                        double d10 = d7 * 0.55d;
                        zzedVar2.zza = d10;
                        zzedVar2.zzd = 1;
                        obj = zzdtVar.zzl(str, (long) d9, zzedVar2);
                        if (obj != aVar) {
                            str2 = str;
                            recaptchaAction2 = recaptchaAction;
                            d4 = d10;
                            zzefVar = this;
                        }
                        return aVar;
                    }
                    if (i9 != 1) {
                        if (i9 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str3 = zzedVar2.zzf;
                        zzefVar2 = zzedVar2.zze;
                        p8.a.B(obj);
                        zzsr zzsrVar = (zzsr) obj;
                        zzefVar2.zza.zzq(str3, zzsrVar);
                        return zzsrVar.zzj();
                    }
                    double d11 = zzedVar2.zza;
                    recaptchaAction2 = zzedVar2.zzg;
                    String str4 = zzedVar2.zzf;
                    zzef zzefVar3 = zzedVar2.zze;
                    p8.a.B(obj);
                    d4 = d11;
                    zzefVar = zzefVar3;
                    str2 = str4;
                    zzsi zzsiVar = (zzsi) obj;
                    zzdt zzdtVar2 = zzefVar.zza;
                    zzscVar = zzefVar.zzc;
                    if (zzscVar == null) {
                        zzscVar = null;
                    }
                    zzsp zzi = zzdtVar2.zzi(recaptchaAction2, zzsiVar, zzscVar);
                    zzedVar2.zze = zzefVar;
                    zzedVar2.zzf = str2;
                    zzedVar2.zzg = null;
                    zzedVar2.zzd = 2;
                    obj = zzefVar.zza.zzm(zzi, str2, (long) d4, zzedVar2);
                    if (obj != aVar) {
                        str3 = str2;
                        zzefVar2 = zzefVar;
                        zzsr zzsrVar2 = (zzsr) obj;
                        zzefVar2.zza.zzq(str3, zzsrVar2);
                        return zzsrVar2.zzj();
                    }
                    return aVar;
                }
            }
            if (i9 != 0) {
            }
            zzsi zzsiVar2 = (zzsi) obj;
            zzdt zzdtVar22 = zzefVar.zza;
            zzscVar = zzefVar.zzc;
            if (zzscVar == null) {
            }
            zzsp zzi2 = zzdtVar22.zzi(recaptchaAction2, zzsiVar2, zzscVar);
            zzedVar2.zze = zzefVar;
            zzedVar2.zzf = str2;
            zzedVar2.zzg = null;
            zzedVar2.zzd = 2;
            obj = zzefVar.zza.zzm(zzi2, str2, (long) d4, zzedVar2);
            if (obj != aVar) {
            }
            return aVar;
        } catch (zzbd e9) {
            throw e9;
        } catch (Exception e10) {
            throw new zzbd(zzbb.zzb, zzba.zzaz, e10.getMessage());
        }
        zzedVar = new zzed(this, interfaceC1572f);
        zzed zzedVar22 = zzedVar;
        obj = zzedVar22.zzb;
        aVar = a.f168a;
        i9 = zzedVar22.zzd;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0099, code lost:
    
        if (r13 == r1) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v9, types: [com.google.android.recaptcha.internal.zzef] */
    @Override // com.google.android.recaptcha.internal.zzcn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(long j9, InterfaceC1572f interfaceC1572f) {
        zzee zzeeVar;
        int i9;
        zzci zzciVar;
        zzcj zzcjVar;
        zzci zzciVar2;
        zzck zzckVar;
        Object obj;
        double d4;
        zzef zzefVar;
        zzcj zzcjVar2;
        try {
            if (interfaceC1572f instanceof zzee) {
                zzeeVar = (zzee) interfaceC1572f;
                int i10 = zzeeVar.zzd;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    zzeeVar.zzd = i10 - Integer.MIN_VALUE;
                    Object obj2 = zzeeVar.zzb;
                    a aVar = a.f168a;
                    i9 = zzeeVar.zzd;
                    C1502k c1502k = C1502k.f17666a;
                    if (i9 != 0) {
                        p8.a.B(obj2);
                        zzcm zzcmVar = this.zzb;
                        zzcjVar = zzcm.zzb;
                        if (!k.a(zzcmVar, zzcjVar)) {
                            zzcm zzcmVar2 = this.zzb;
                            zzciVar2 = zzcm.zzd;
                            if (!k.a(zzcmVar2, zzciVar2)) {
                                zzckVar = zzcm.zzc;
                                this.zzb = zzckVar;
                                double d7 = j9;
                                try {
                                    zzdt zzdtVar = this.zza;
                                    double d9 = 0.6d * d7;
                                    zzeeVar.zze = this;
                                    double d10 = d7 * 0.4d;
                                    zzeeVar.zza = d10;
                                    zzeeVar.zzd = 1;
                                    Object zzo = zzdtVar.zzo((long) d9, zzeeVar);
                                    if (zzo != aVar) {
                                        obj = zzo;
                                        d4 = d10;
                                        zzefVar = this;
                                    }
                                    return aVar;
                                } catch (zzbd e9) {
                                    e = e9;
                                    j9 = this;
                                    zzciVar = zzcm.zzd;
                                    j9.zzb = zzciVar;
                                    throw e;
                                }
                            }
                        }
                        return c1502k;
                    }
                    if (i9 != 1) {
                        if (i9 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        zzef zzefVar2 = zzeeVar.zze;
                        p8.a.B(obj2);
                        j9 = zzefVar2;
                        zzcjVar2 = zzcm.zzb;
                        j9.zzb = zzcjVar2;
                        return c1502k;
                    }
                    double d11 = zzeeVar.zza;
                    zzef zzefVar3 = zzeeVar.zze;
                    try {
                        p8.a.B(obj2);
                        obj = obj2;
                        d4 = d11;
                        zzefVar = zzefVar3;
                    } catch (zzbd e10) {
                        e = e10;
                        j9 = zzefVar3;
                        zzciVar = zzcm.zzd;
                        j9.zzb = zzciVar;
                        throw e;
                    }
                    zzsc zzscVar = (zzsc) obj;
                    zzefVar.zzc = zzscVar;
                    zzeeVar.zze = zzefVar;
                    zzeeVar.zzd = 2;
                    Object zzn = zzefVar.zza.zzn(zzscVar, (long) d4, zzeeVar);
                    j9 = zzefVar;
                }
            }
            if (i9 != 0) {
            }
            zzsc zzscVar2 = (zzsc) obj;
            zzefVar.zzc = zzscVar2;
            zzeeVar.zze = zzefVar;
            zzeeVar.zzd = 2;
            Object zzn2 = zzefVar.zza.zzn(zzscVar2, (long) d4, zzeeVar);
            j9 = zzefVar;
        } catch (zzbd e11) {
            e = e11;
        }
        zzeeVar = new zzee(this, interfaceC1572f);
        Object obj22 = zzeeVar.zzb;
        a aVar2 = a.f168a;
        i9 = zzeeVar.zzd;
        C1502k c1502k2 = C1502k.f17666a;
    }
}
