package com.google.android.recaptcha.internal;

import A7.a;
import Q7.E;
import x7.C1498g;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public abstract class zze {
    private boolean zza;

    public zzen zza(String str) {
        throw null;
    }

    public zzen zzb() {
        throw null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(1:(1:(2:12|13)(2:15|16))(3:17|18|(1:21)(1:20)))(4:22|23|24|25))(5:45|46|47|(1:49)|21)|26|27|(2:29|30)(1:32)))|53|6|7|(0)(0)|26|27|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0094, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0097, code lost:
    
        r16 = r3;
        r4 = r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0090 A[Catch: Exception -> 0x0094, TRY_LEAVE, TryCatch #2 {Exception -> 0x0094, blocks: (B:27:0x0085, B:29:0x0090), top: B:26:0x0085 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0096 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(String str, long j9, InterfaceC1572f interfaceC1572f) {
        zza zzaVar;
        int i9;
        zzen zza;
        Exception exc;
        long j10;
        zzen zzenVar;
        zze zzeVar;
        zze zzeVar2;
        String str2;
        zze zzeVar3;
        String str3;
        String str4 = str;
        long j11 = j9;
        if (interfaceC1572f instanceof zza) {
            zzaVar = (zza) interfaceC1572f;
            int i10 = zzaVar.zze;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzaVar.zze = i10 - Integer.MIN_VALUE;
                zza zzaVar2 = zzaVar;
                Object obj = zzaVar2.zzc;
                a aVar = a.f168a;
                i9 = zzaVar2.zze;
                if (i9 != 0) {
                    p8.a.B(obj);
                    zza = zza(str);
                    try {
                        zzb zzbVar = new zzb(this, str4, null);
                        zzaVar2.zza = this;
                        zzaVar2.zzf = str4;
                        zzaVar2.zzg = zza;
                        zzaVar2.zzb = j11;
                        zzaVar2.zze = 1;
                        obj = E.y(j11, zzbVar, zzaVar2);
                        if (obj != aVar) {
                            zzeVar2 = this;
                        }
                    } catch (Exception e9) {
                        exc = e9;
                        j10 = j11;
                        zzenVar = zza;
                        zzeVar = this;
                        zzbd zza2 = zzf.zza(exc, new zzbd(zzbb.zzb, zzba.zzaa, exc.getMessage()));
                        if (zzenVar != null) {
                        }
                        zzaVar2.zza = zzeVar;
                        zzaVar2.zzf = str4;
                        zzaVar2.zzg = null;
                        zzaVar2.zze = 2;
                        str2 = str4;
                        if (zzeVar.zzi(str2, j10, exc, zzaVar2) != aVar) {
                        }
                    }
                }
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p8.a.B(obj);
                        return obj;
                    }
                    str3 = zzaVar2.zzf;
                    zzeVar3 = (zze) zzaVar2.zza;
                    p8.a.B(obj);
                    zzaVar2.zza = null;
                    zzaVar2.zzf = null;
                    zzaVar2.zze = 3;
                    Object zzd = zzeVar3.zzd(str3, zzaVar2);
                    return zzd != aVar ? aVar : zzd;
                }
                long j12 = zzaVar2.zzb;
                zzenVar = zzaVar2.zzg;
                String str5 = zzaVar2.zzf;
                zzeVar2 = (zze) zzaVar2.zza;
                try {
                    p8.a.B(obj);
                    zza = zzenVar;
                    j11 = j12;
                    str4 = str5;
                } catch (Exception e10) {
                    Exception e11 = e10;
                    long j13 = j12;
                    str4 = str5;
                    zzeVar = zzeVar2;
                    j10 = j13;
                    exc = e11;
                    zzbd zza22 = zzf.zza(exc, new zzbd(zzbb.zzb, zzba.zzaa, exc.getMessage()));
                    if (zzenVar != null) {
                        zzenVar.zzb(zza22);
                    }
                    zzaVar2.zza = zzeVar;
                    zzaVar2.zzf = str4;
                    zzaVar2.zzg = null;
                    zzaVar2.zze = 2;
                    str2 = str4;
                    if (zzeVar.zzi(str2, j10, exc, zzaVar2) != aVar) {
                        zzeVar3 = zzeVar;
                        str3 = str2;
                        zzaVar2.zza = null;
                        zzaVar2.zzf = null;
                        zzaVar2.zze = 3;
                        Object zzd2 = zzeVar3.zzd(str3, zzaVar2);
                        if (zzd2 != aVar) {
                        }
                    }
                }
                Object obj2 = ((C1498g) obj).f17661a;
                p8.a.B(obj2);
                zzsi zzsiVar = (zzsi) obj2;
                if (zza != null) {
                    return zzsiVar;
                }
                zza.zza();
                return zzsiVar;
            }
        }
        zzaVar = new zza(this, interfaceC1572f);
        zza zzaVar22 = zzaVar;
        Object obj3 = zzaVar22.zzc;
        a aVar2 = a.f168a;
        i9 = zzaVar22.zze;
        if (i9 != 0) {
        }
        Object obj22 = ((C1498g) obj3).f17661a;
        p8.a.B(obj22);
        zzsi zzsiVar2 = (zzsi) obj22;
        if (zza != null) {
        }
    }

    public abstract Object zzd(String str, InterfaceC1572f interfaceC1572f);

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0099, code lost:
    
        if (r12 != r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0082 A[Catch: Exception -> 0x0051, TRY_LEAVE, TryCatch #1 {Exception -> 0x0051, blocks: (B:27:0x004d, B:28:0x0077, B:30:0x0082), top: B:26:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(long j9, zzsc zzscVar, InterfaceC1572f interfaceC1572f) {
        zzc zzcVar;
        int i9;
        Exception e9;
        zze zzeVar;
        zzen zzenVar;
        Object obj;
        Object obj2;
        zzbd zzbdVar;
        if (interfaceC1572f instanceof zzc) {
            zzcVar = (zzc) interfaceC1572f;
            int i10 = zzcVar.zzd;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzcVar.zzd = i10 - Integer.MIN_VALUE;
                Object obj3 = zzcVar.zzb;
                Object obj4 = a.f168a;
                i9 = zzcVar.zzd;
                C1502k c1502k = C1502k.f17666a;
                if (i9 != 0) {
                    p8.a.B(obj3);
                    zzen zzb = zzb();
                    if (this.zza) {
                        zzb.zza();
                        return c1502k;
                    }
                    try {
                        zzd zzdVar = new zzd(this, zzscVar, null);
                        zzcVar.zza = this;
                        zzcVar.zze = zzb;
                        zzcVar.zzd = 1;
                        Object y8 = E.y(j9, zzdVar, zzcVar);
                        if (y8 != obj4) {
                            obj = y8;
                            zzenVar = zzb;
                            zzeVar = this;
                        }
                    } catch (Exception e10) {
                        e9 = e10;
                        zzeVar = this;
                        zzenVar = zzb;
                        zzeVar.zza = false;
                        zzcVar.zza = zzeVar;
                        zzcVar.zze = zzenVar;
                        zzcVar.zzd = 2;
                        Object zzj = zzeVar.zzj(e9, zzcVar);
                        obj2 = zzj;
                    }
                    return obj4;
                }
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        zzbdVar = (zzbd) zzcVar.zza;
                        p8.a.B(obj3);
                        return p8.a.e(zzbdVar);
                    }
                    zzenVar = zzcVar.zze;
                    zzeVar = (zze) zzcVar.zza;
                    p8.a.B(obj3);
                    obj2 = obj3;
                    zzbd zzbdVar2 = (zzbd) obj2;
                    if (zzenVar != null) {
                        zzenVar.zzb(zzbdVar2);
                    }
                    zzcVar.zza = zzbdVar2;
                    zzcVar.zze = null;
                    zzcVar.zzd = 3;
                    if (zzeVar.zzg(zzbdVar2, zzcVar) != obj4) {
                        zzbdVar = zzbdVar2;
                        return p8.a.e(zzbdVar);
                    }
                    return obj4;
                }
                zzenVar = zzcVar.zze;
                zzeVar = (zze) zzcVar.zza;
                try {
                    p8.a.B(obj3);
                    obj = obj3;
                } catch (Exception e11) {
                    e9 = e11;
                    zzeVar.zza = false;
                    zzcVar.zza = zzeVar;
                    zzcVar.zze = zzenVar;
                    zzcVar.zzd = 2;
                    Object zzj2 = zzeVar.zzj(e9, zzcVar);
                    obj2 = zzj2;
                }
                p8.a.B(((C1498g) obj).f17661a);
                zzeVar.zza = true;
                if (zzenVar != null) {
                    zzenVar.zza();
                }
                return c1502k;
            }
        }
        zzcVar = new zzc(this, interfaceC1572f);
        Object obj32 = zzcVar.zzb;
        Object obj42 = a.f168a;
        i9 = zzcVar.zzd;
        C1502k c1502k2 = C1502k.f17666a;
        if (i9 != 0) {
        }
        p8.a.B(((C1498g) obj).f17661a);
        zzeVar.zza = true;
        if (zzenVar != null) {
        }
        return c1502k2;
    }

    public abstract Object zzf(String str, InterfaceC1572f interfaceC1572f);

    public Object zzg(zzbd zzbdVar, InterfaceC1572f interfaceC1572f) {
        return C1502k.f17666a;
    }

    public abstract Object zzh(zzsc zzscVar, InterfaceC1572f interfaceC1572f);

    public Object zzi(String str, long j9, Exception exc, InterfaceC1572f interfaceC1572f) {
        return C1502k.f17666a;
    }

    public Object zzj(Exception exc, InterfaceC1572f interfaceC1572f) {
        return zzf.zza(exc, new zzbd(zzbb.zzb, zzba.zzap, exc.getMessage()));
    }

    public void zzk(zzsr zzsrVar) {
    }

    public final boolean zzl() {
        return this.zza;
    }
}
