package com.google.android.recaptcha.internal;

import I7.p;
import Z7.a;
import Z7.d;
import android.app.Application;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.k;
import o4.AbstractC1032b;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class zzcv {
    private final Application zza;
    private zzdc zzc;
    private final zzl zze;
    private final a zzb = new d();
    private final String zzd = UUID.randomUUID().toString();
    private zzbi zzf = new zzbi();

    /* JADX WARN: Multi-variable type inference failed */
    public zzcv(Application application) {
        Map map;
        Map map2;
        int i9 = 1;
        this.zza = application;
        this.zze = new zzl(null, i9, 0 == true ? 1 : 0);
        int i10 = zzav.zza;
        zzaw[] zzawVarArr = {new zzaw(915034652, new zzaz(null, 1, null)), new zzaw(915034802, new zzfu()), new zzaw(915034662, new zzbe()), new zzaw(915034909, new zzjd()), new zzaw(915034675, new zzbr("https://www.recaptcha.net/recaptcha/api3")), new zzaw(915034774, new zzex(0 == true ? 1 : 0, i9, 0 == true ? 1 : 0)), new zzaw(915034792, new zzfk(true)), new zzaw(735120228, application), new zzaw(915034663, new zzbf(application)), new zzaw(915034791, new zzfj()), new zzaw(915034643, new zzbm(application)), new zzaw(915034775, new zzfa()), new zzaw(915034787, new zzff())};
        for (int i11 = 0; i11 < 13; i11++) {
            zzaw zzawVar = zzawVarArr[i11];
            map = zzav.zzc;
            if (!map.containsKey(Integer.valueOf(zzawVar.zza()))) {
                map2 = zzav.zzc;
                map2.put(Integer.valueOf(zzawVar.zza()), zzawVar);
            }
        }
    }

    public static final /* synthetic */ zzdc zza(zzcv zzcvVar, String str) {
        zzdc zzdcVar = zzcvVar.zzc;
        if (zzdcVar == null) {
            return null;
        }
        if (k.a(zzdcVar.zzd(), str)) {
            return zzdcVar;
        }
        throw new zzbd(zzbb.zzd, zzba.zzam, null);
    }

    public static final /* synthetic */ void zzc(zzcv zzcvVar, long j9) {
        if (j9 < 5000) {
            throw new zzbd(zzbb.zzj, zzba.zzI, null);
        }
        if (J.d.a(zzcvVar.zza, "android.permission.INTERNET") != 0) {
            throw new zzbd(zzbb.zzc, zzba.zzao, null);
        }
    }

    public static final /* synthetic */ zzcn zze(zzcv zzcvVar, String str, zzbi zzbiVar, zzch zzchVar, zzek zzekVar) {
        zzdt zzdtVar = new zzdt(str, zzbiVar, zzekVar, zzcvVar.zze);
        return k.a(zzchVar, zzch.zza) ? new zzef(zzdtVar) : new zzec(zzdtVar, zzbiVar, zzekVar, new zzbo());
    }

    public static /* synthetic */ Object zzh(zzcv zzcvVar, String str, long j9, zzcn zzcnVar, zzbi zzbiVar, zzch zzchVar, InterfaceC1572f interfaceC1572f, int i9, Object obj) {
        if ((i9 & 8) != 0) {
            zzbiVar = zzcvVar.zzf;
        }
        zzbi zzbiVar2 = zzbiVar;
        if ((i9 & 16) != 0) {
            zzchVar = zzch.zza;
        }
        zzch zzchVar2 = zzchVar;
        if ((i9 & 2) != 0) {
            j9 = 10000;
        }
        return zzcvVar.zzg(str, j9, null, zzbiVar2, zzchVar2, interfaceC1572f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzj(String str, int i9, p pVar, InterfaceC1572f interfaceC1572f) {
        zzcu zzcuVar;
        int i10;
        Exception e9;
        zzen zzenVar;
        zzbd e10;
        if (interfaceC1572f instanceof zzcu) {
            zzcuVar = (zzcu) interfaceC1572f;
            int i11 = zzcuVar.zzc;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                zzcuVar.zzc = i11 - Integer.MIN_VALUE;
                Object obj = zzcuVar.zza;
                Object obj2 = A7.a.f168a;
                i10 = zzcuVar.zzc;
                if (i10 != 0) {
                    p8.a.B(obj);
                    zzek zzk = zzk(str, this.zzf, i9);
                    zzen zzf = zzk.zzf(6);
                    try {
                        zzcuVar.zzd = zzf;
                        zzcuVar.zzc = 1;
                        obj = pVar.invoke(zzk, zzcuVar);
                        if (obj == obj2) {
                            return obj2;
                        }
                        zzenVar = zzf;
                    } catch (zzbd e11) {
                        e10 = e11;
                        zzenVar = zzf;
                        zzenVar.zzb(e10);
                        throw e10.zzc();
                    } catch (Exception e12) {
                        e9 = e12;
                        zzenVar = zzf;
                        zzbd zzbdVar = new zzbd(zzbb.zzb, zzba.zza, e9.getMessage());
                        zzenVar.zzb(zzbdVar);
                        throw zzbdVar.zzc();
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    zzenVar = zzcuVar.zzd;
                    try {
                        p8.a.B(obj);
                    } catch (zzbd e13) {
                        e10 = e13;
                        zzenVar.zzb(e10);
                        throw e10.zzc();
                    } catch (Exception e14) {
                        e9 = e14;
                        zzbd zzbdVar2 = new zzbd(zzbb.zzb, zzba.zza, e9.getMessage());
                        zzenVar.zzb(zzbdVar2);
                        throw zzbdVar2.zzc();
                    }
                }
                zzenVar.zza();
                return obj;
            }
        }
        zzcuVar = new zzcu(this, interfaceC1572f);
        Object obj3 = zzcuVar.zza;
        Object obj22 = A7.a.f168a;
        i10 = zzcuVar.zzc;
        if (i10 != 0) {
        }
        zzenVar.zza();
        return obj3;
    }

    private final zzek zzk(String str, zzbi zzbiVar, int i9) {
        String uuid = UUID.randomUUID().toString();
        int i10 = zzav.zza;
        zzes zzesVar = new zzes(this.zza, new zzeu(((zzbr) AbstractC1032b.D(zzcr.zza).getValue()).zzc()), zzbiVar.zza());
        zzek zzekVar = new zzek(str, this.zzd, uuid, i9, this.zza, zzesVar, null);
        zzekVar.zzc(uuid);
        return zzekVar;
    }

    public final zzbi zzd() {
        return this.zzf;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008e A[Catch: all -> 0x00be, TryCatch #1 {all -> 0x00be, blocks: (B:25:0x0084, B:28:0x0099, B:33:0x008e), top: B:24:0x0084 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzg(String str, long j9, zzcn zzcnVar, zzbi zzbiVar, zzch zzchVar, InterfaceC1572f interfaceC1572f) {
        zzcs zzcsVar;
        Object obj;
        A7.a aVar;
        int i9;
        zzbi zzbiVar2;
        zzch zzchVar2;
        long j10;
        zzcv zzcvVar;
        String str2;
        Object obj2;
        Object obj3;
        try {
            if (interfaceC1572f instanceof zzcs) {
                zzcsVar = (zzcs) interfaceC1572f;
                int i10 = zzcsVar.zzg;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    zzcsVar.zzg = i10 - Integer.MIN_VALUE;
                    obj = zzcsVar.zze;
                    aVar = A7.a.f168a;
                    i9 = zzcsVar.zzg;
                    if (i9 != 0) {
                        p8.a.B(obj);
                        a aVar2 = this.zzb;
                        zzcsVar.zza = this;
                        zzcsVar.zzh = str;
                        zzcsVar.zzb = null;
                        zzcsVar.zzj = zzbiVar;
                        zzcsVar.zzi = zzchVar;
                        zzcsVar.zzc = aVar2;
                        zzcsVar.zzd = j9;
                        zzcsVar.zzg = 1;
                        d dVar = (d) aVar2;
                        if (dVar.c(zzcsVar) != aVar) {
                            zzbiVar2 = zzbiVar;
                            zzchVar2 = zzchVar;
                            j10 = j9;
                            zzcvVar = this;
                            str2 = str;
                            obj2 = dVar;
                        }
                        return aVar;
                    }
                    if (i9 != 1) {
                        if (i9 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        obj3 = (a) zzcsVar.zza;
                        try {
                            p8.a.B(obj);
                            zzdc zzdcVar = (zzdc) obj;
                            ((d) obj3).e(null);
                            return zzdcVar;
                        } catch (Throwable th) {
                            th = th;
                            ((d) obj3).e(null);
                            throw th;
                        }
                    }
                    long j11 = zzcsVar.zzd;
                    Object obj4 = (a) zzcsVar.zzc;
                    zzch zzchVar3 = zzcsVar.zzi;
                    zzbi zzbiVar3 = zzcsVar.zzj;
                    String str3 = zzcsVar.zzh;
                    zzcv zzcvVar2 = (zzcv) zzcsVar.zza;
                    p8.a.B(obj);
                    zzchVar2 = zzchVar3;
                    zzbiVar2 = zzbiVar3;
                    str2 = str3;
                    zzcvVar = zzcvVar2;
                    j10 = j11;
                    obj2 = obj4;
                    int i11 = !k.a(zzchVar2, zzch.zza) ? 3 : k.a(zzchVar2, zzch.zzb) ? 4 : 2;
                    zzct zzctVar = new zzct(zzcvVar, str2, j10, null, zzbiVar2, zzchVar2, null);
                    zzcsVar.zza = obj2;
                    zzcsVar.zzh = null;
                    zzcsVar.zzb = null;
                    zzcsVar.zzj = null;
                    zzcsVar.zzi = null;
                    zzcsVar.zzc = null;
                    zzcsVar.zzg = 2;
                    obj = zzcvVar.zzj(str2, i11, zzctVar, zzcsVar);
                    if (obj != aVar) {
                        obj3 = obj2;
                        zzdc zzdcVar2 = (zzdc) obj;
                        ((d) obj3).e(null);
                        return zzdcVar2;
                    }
                    return aVar;
                }
            }
            if (!k.a(zzchVar2, zzch.zza)) {
            }
            zzct zzctVar2 = new zzct(zzcvVar, str2, j10, null, zzbiVar2, zzchVar2, null);
            zzcsVar.zza = obj2;
            zzcsVar.zzh = null;
            zzcsVar.zzb = null;
            zzcsVar.zzj = null;
            zzcsVar.zzi = null;
            zzcsVar.zzc = null;
            zzcsVar.zzg = 2;
            obj = zzcvVar.zzj(str2, i11, zzctVar2, zzcsVar);
            if (obj != aVar) {
            }
            return aVar;
        } catch (Throwable th2) {
            th = th2;
            obj3 = obj2;
            ((d) obj3).e(null);
            throw th;
        }
        zzcsVar = new zzcs(this, interfaceC1572f);
        obj = zzcsVar.zze;
        aVar = A7.a.f168a;
        i9 = zzcsVar.zzg;
        if (i9 != 0) {
        }
    }
}
