package com.google.android.recaptcha.internal;

import A7.a;
import I7.l;
import Q7.C0240t;
import Q7.E;
import Q7.InterfaceC0239s;
import com.google.android.recaptcha.RecaptchaAction;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class zzec implements zzcn {
    private final zzdt zza;
    private final zzek zzb;
    private InterfaceC0239s zzc = E.a();
    private zzbd zzd;
    private zzsc zze;
    private zzcm zzf;
    private final zzbi zzg;

    public zzec(zzdt zzdtVar, zzbi zzbiVar, zzek zzekVar, zzbo zzboVar) {
        zzcl zzclVar;
        this.zza = zzdtVar;
        this.zzg = zzbiVar;
        this.zzb = zzekVar;
        zzclVar = zzcm.zza;
        this.zzf = zzclVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzl(l lVar, InterfaceC1572f interfaceC1572f) {
        zzdv zzdvVar;
        int i9;
        zzbn zzbnVar;
        if (interfaceC1572f instanceof zzdv) {
            zzdvVar = (zzdv) interfaceC1572f;
            int i10 = zzdvVar.zzc;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzdvVar.zzc = i10 - Integer.MIN_VALUE;
                Object obj = zzdvVar.zza;
                Object obj2 = a.f168a;
                i9 = zzdvVar.zzc;
                if (i9 != 0) {
                    p8.a.B(obj);
                    zzbn zzbnVar2 = new zzbn();
                    zzdvVar.zzd = zzbnVar2;
                    zzdvVar.zzc = 1;
                    if (lVar.invoke(zzdvVar) == obj2) {
                        return obj2;
                    }
                    zzbnVar = zzbnVar2;
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    zzbnVar = zzdvVar.zzd;
                    p8.a.B(obj);
                }
                zzbnVar.zzc();
                return new Long(zzbnVar.zza(TimeUnit.MILLISECONDS));
            }
        }
        zzdvVar = new zzdv(this, interfaceC1572f);
        Object obj3 = zzdvVar.zza;
        Object obj22 = a.f168a;
        i9 = zzdvVar.zzc;
        if (i9 != 0) {
        }
        zzbnVar.zzc();
        return new Long(zzbnVar.zza(TimeUnit.MILLISECONDS));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0076 A[Catch: Exception -> 0x002f, TRY_ENTER, TryCatch #1 {Exception -> 0x002f, blocks: (B:12:0x002b, B:13:0x0063, B:19:0x0076, B:20:0x007f), top: B:11:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzm(long j9, InterfaceC1572f interfaceC1572f) {
        zzdw zzdwVar;
        Object obj;
        a aVar;
        int i9;
        zzec zzecVar;
        zzec zzecVar2;
        zzbd zzbdVar;
        zzcm zzcmVar;
        zzci zzciVar;
        zzbd zzbdVar2;
        zzck zzckVar;
        long longValue;
        try {
            if (interfaceC1572f instanceof zzdw) {
                zzdwVar = (zzdw) interfaceC1572f;
                int i10 = zzdwVar.zzd;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    zzdwVar.zzd = i10 - Integer.MIN_VALUE;
                    obj = zzdwVar.zzb;
                    aVar = a.f168a;
                    i9 = zzdwVar.zzd;
                    if (i9 != 0) {
                        p8.a.B(obj);
                        zzdwVar.zze = this;
                        zzdwVar.zza = j9;
                        zzdwVar.zzd = 1;
                        if (zzn(j9, zzdwVar) != aVar) {
                            zzecVar = this;
                        }
                        return aVar;
                    }
                    if (i9 == 1) {
                        j9 = zzdwVar.zza;
                        zzecVar = zzdwVar.zze;
                        p8.a.B(obj);
                    } else {
                        if (i9 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j9 = zzdwVar.zza;
                        zzecVar2 = zzdwVar.zze;
                        try {
                            p8.a.B(obj);
                            longValue = j9 - ((Number) obj).longValue();
                            if (longValue < 500) {
                                return new Long(longValue);
                            }
                            throw new zzbd(zzbb.zzc, zzba.zzar, null);
                        } catch (Exception e9) {
                            e = e9;
                            if (e instanceof zzbd) {
                            }
                            if (zzbdVar == null) {
                            }
                            zzcmVar = zzecVar2.zzf;
                            zzciVar = zzcm.zzd;
                            if (!k.a(zzcmVar, zzciVar)) {
                            }
                            zzbdVar2 = zzecVar2.zzd;
                            if (zzbdVar2 == null) {
                            }
                        }
                    }
                    zzdy zzdyVar = new zzdy(j9, zzecVar, null);
                    zzdwVar.zze = zzecVar;
                    zzdwVar.zza = j9;
                    zzdwVar.zzd = 2;
                    obj = zzecVar.zzl(zzdyVar, zzdwVar);
                    if (obj != aVar) {
                        zzecVar2 = zzecVar;
                        longValue = j9 - ((Number) obj).longValue();
                        if (longValue < 500) {
                        }
                    }
                    return aVar;
                }
            }
            zzdy zzdyVar2 = new zzdy(j9, zzecVar, null);
            zzdwVar.zze = zzecVar;
            zzdwVar.zza = j9;
            zzdwVar.zzd = 2;
            obj = zzecVar.zzl(zzdyVar2, zzdwVar);
            if (obj != aVar) {
            }
            return aVar;
        } catch (Exception e10) {
            e = e10;
            zzecVar2 = zzecVar;
            zzbdVar = e instanceof zzbd ? (zzbd) e : null;
            if (zzbdVar == null) {
                zzbdVar = new zzbd(zzbb.zzc, zzba.zzar, e.getMessage());
            }
            zzcmVar = zzecVar2.zzf;
            zzciVar = zzcm.zzd;
            if (!k.a(zzcmVar, zzciVar)) {
                zzcm zzcmVar2 = zzecVar2.zzf;
                zzckVar = zzcm.zzc;
                if (!k.a(zzcmVar2, zzckVar)) {
                    throw zzbdVar;
                }
            }
            zzbdVar2 = zzecVar2.zzd;
            if (zzbdVar2 == null) {
                throw zzbdVar2;
            }
            throw zzbdVar;
        }
        zzdwVar = new zzdw(this, interfaceC1572f);
        obj = zzdwVar.zzb;
        aVar = a.f168a;
        i9 = zzdwVar.zzd;
        if (i9 != 0) {
        }
    }

    private final Object zzn(long j9, InterfaceC1572f interfaceC1572f) {
        zzcj zzcjVar;
        zzck zzckVar;
        zzci zzciVar;
        zzck zzckVar2;
        zzcm zzcmVar = this.zzf;
        zzcjVar = zzcm.zzb;
        boolean a2 = k.a(zzcmVar, zzcjVar);
        C1502k c1502k = C1502k.f17666a;
        if (!a2) {
            zzcm zzcmVar2 = this.zzf;
            zzckVar = zzcm.zzc;
            if (!k.a(zzcmVar2, zzckVar)) {
                zzcm zzcmVar3 = this.zzf;
                zzciVar = zzcm.zzd;
                if (!k.a(zzcmVar3, zzciVar) || zzo(this.zzd)) {
                    zzckVar2 = zzcm.zzc;
                    this.zzf = zzckVar2;
                    C0240t a4 = E.a();
                    this.zzc = a4;
                    E.p(this.zzg.zza(), new zzeb(this, a4, j9, null));
                }
            }
        }
        return c1502k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zzo(Exception exc) {
        if (!(exc instanceof zzbd)) {
            return true;
        }
        zzbd zzbdVar = (zzbd) exc;
        return (k.a(zzbdVar.zzb(), zzbb.zzd) || k.a(zzbdVar.zzb(), zzbb.zze) || k.a(zzbdVar.zzb(), zzbb.zzf)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    @Override // com.google.android.recaptcha.internal.zzcn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(String str, RecaptchaAction recaptchaAction, long j9, InterfaceC1572f interfaceC1572f) {
        zzdu zzduVar;
        a aVar;
        int i9;
        String str2;
        RecaptchaAction recaptchaAction2;
        Object zzm;
        zzec zzecVar;
        Object zzl;
        String str3;
        double d4;
        zzec zzecVar2;
        zzsc zzscVar;
        String str4;
        zzec zzecVar3;
        try {
            if (interfaceC1572f instanceof zzdu) {
                zzduVar = (zzdu) interfaceC1572f;
                int i10 = zzduVar.zzd;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    zzduVar.zzd = i10 - Integer.MIN_VALUE;
                    zzdu zzduVar2 = zzduVar;
                    Object obj = zzduVar2.zzb;
                    aVar = a.f168a;
                    i9 = zzduVar2.zzd;
                    if (i9 != 0) {
                        p8.a.B(obj);
                        zzduVar2.zze = this;
                        str2 = str;
                        zzduVar2.zzf = str2;
                        recaptchaAction2 = recaptchaAction;
                        zzduVar2.zzg = recaptchaAction2;
                        zzduVar2.zzd = 1;
                        zzm = zzm(j9, zzduVar2);
                        if (zzm == aVar) {
                            return aVar;
                        }
                        zzecVar = this;
                    } else {
                        if (i9 != 1) {
                            if (i9 != 2) {
                                if (i9 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                str4 = zzduVar2.zzf;
                                zzecVar3 = zzduVar2.zze;
                                p8.a.B(obj);
                                zzsr zzsrVar = (zzsr) obj;
                                zzecVar3.zza.zzq(str4, zzsrVar);
                                return zzsrVar.zzj();
                            }
                            d4 = zzduVar2.zza;
                            recaptchaAction2 = zzduVar2.zzg;
                            str3 = zzduVar2.zzf;
                            zzecVar2 = zzduVar2.zze;
                            p8.a.B(obj);
                            zzsi zzsiVar = (zzsi) obj;
                            zzdt zzdtVar = zzecVar2.zza;
                            zzscVar = zzecVar2.zze;
                            if (zzscVar == null) {
                                zzscVar = null;
                            }
                            zzsp zzi = zzdtVar.zzi(recaptchaAction2, zzsiVar, zzscVar);
                            zzdt zzdtVar2 = zzecVar2.zza;
                            long j10 = (long) d4;
                            zzduVar2.zze = zzecVar2;
                            zzduVar2.zzf = str3;
                            zzduVar2.zzg = null;
                            zzduVar2.zzd = 3;
                            String str5 = str3;
                            obj = zzdtVar2.zzm(zzi, str5, j10, zzduVar2);
                            if (obj != aVar) {
                                str4 = str5;
                                zzecVar3 = zzecVar2;
                                zzsr zzsrVar2 = (zzsr) obj;
                                zzecVar3.zza.zzq(str4, zzsrVar2);
                                return zzsrVar2.zzj();
                            }
                            return aVar;
                        }
                        recaptchaAction2 = zzduVar2.zzg;
                        String str6 = zzduVar2.zzf;
                        zzecVar = zzduVar2.zze;
                        p8.a.B(obj);
                        zzm = obj;
                        str2 = str6;
                    }
                    double longValue = ((Number) zzm).longValue();
                    zzdt zzdtVar3 = zzecVar.zza;
                    double d7 = 0.45d * longValue;
                    zzduVar2.zze = zzecVar;
                    zzduVar2.zzf = str2;
                    zzduVar2.zzg = recaptchaAction2;
                    double d9 = longValue * 0.55d;
                    zzduVar2.zza = d9;
                    zzduVar2.zzd = 2;
                    zzl = zzdtVar3.zzl(str2, (long) d7, zzduVar2);
                    if (zzl != aVar) {
                        zzec zzecVar4 = zzecVar;
                        str3 = str2;
                        obj = zzl;
                        d4 = d9;
                        zzecVar2 = zzecVar4;
                        zzsi zzsiVar2 = (zzsi) obj;
                        zzdt zzdtVar4 = zzecVar2.zza;
                        zzscVar = zzecVar2.zze;
                        if (zzscVar == null) {
                        }
                        zzsp zzi2 = zzdtVar4.zzi(recaptchaAction2, zzsiVar2, zzscVar);
                        zzdt zzdtVar22 = zzecVar2.zza;
                        long j102 = (long) d4;
                        zzduVar2.zze = zzecVar2;
                        zzduVar2.zzf = str3;
                        zzduVar2.zzg = null;
                        zzduVar2.zzd = 3;
                        String str52 = str3;
                        obj = zzdtVar22.zzm(zzi2, str52, j102, zzduVar2);
                        if (obj != aVar) {
                        }
                    }
                    return aVar;
                }
            }
            if (i9 != 0) {
            }
            double longValue2 = ((Number) zzm).longValue();
            zzdt zzdtVar32 = zzecVar.zza;
            double d72 = 0.45d * longValue2;
            zzduVar2.zze = zzecVar;
            zzduVar2.zzf = str2;
            zzduVar2.zzg = recaptchaAction2;
            double d92 = longValue2 * 0.55d;
            zzduVar2.zza = d92;
            zzduVar2.zzd = 2;
            zzl = zzdtVar32.zzl(str2, (long) d72, zzduVar2);
            if (zzl != aVar) {
            }
            return aVar;
        } catch (zzbd e9) {
            throw e9;
        } catch (Exception e10) {
            throw new zzbd(zzbb.zzb, zzba.zzay, e10.getMessage());
        }
        zzduVar = new zzdu(this, interfaceC1572f);
        zzdu zzduVar22 = zzduVar;
        Object obj2 = zzduVar22.zzb;
        aVar = a.f168a;
        i9 = zzduVar22.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzcn
    public final Object zzb(long j9, InterfaceC1572f interfaceC1572f) {
        Object zzn = zzn(j9, interfaceC1572f);
        return zzn == a.f168a ? zzn : C1502k.f17666a;
    }
}
