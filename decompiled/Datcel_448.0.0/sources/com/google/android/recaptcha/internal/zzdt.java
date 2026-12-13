package com.google.android.recaptcha.internal;

import A7.a;
import O7.e;
import O7.g;
import Q7.B;
import Q7.D0;
import Q7.E;
import Q7.InterfaceC0226g0;
import android.app.Application;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.google.android.recaptcha.RecaptchaAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import o4.AbstractC1032b;
import x7.C1498g;
import x7.C1502k;
import x7.InterfaceC1495d;
import y7.i;
import y7.s;
import z7.InterfaceC1572f;
import z7.k;

/* loaded from: classes.dex */
public final class zzdt {
    private final String zza;
    private final zzek zzb;
    private final zzl zzc;
    private final InterfaceC1495d zzd;
    private final InterfaceC1495d zze;
    private final InterfaceC1495d zzf;
    private final InterfaceC1495d zzg;
    private final InterfaceC1495d zzh;
    private final zzbi zzi;

    public zzdt(String str, zzbi zzbiVar, zzek zzekVar, zzl zzlVar) {
        this.zza = str;
        this.zzi = zzbiVar;
        this.zzb = zzekVar;
        this.zzc = zzlVar;
        int i9 = zzav.zza;
        this.zzd = AbstractC1032b.D(zzdm.zza);
        this.zze = AbstractC1032b.D(zzdn.zza);
        this.zzf = AbstractC1032b.D(zzdo.zza);
        this.zzg = AbstractC1032b.D(zzdp.zza);
        this.zzh = AbstractC1032b.D(zzdq.zza);
    }

    public static final /* synthetic */ zzbr zzd(zzdt zzdtVar) {
        return (zzbr) zzdtVar.zze.getValue();
    }

    public static final /* synthetic */ zzff zzg(zzdt zzdtVar) {
        return (zzff) zzdtVar.zzd.getValue();
    }

    public static final /* synthetic */ zzfj zzh(zzdt zzdtVar) {
        return (zzfj) zzdtVar.zzg.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Application zzr() {
        return (Application) this.zzh.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzbd zzs(Exception exc, zzbd zzbdVar) {
        return !zzx() ? new zzbd(zzbb.zzc, zzba.zzao, exc.getMessage()) : zzbdVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzbf zzt() {
        return (zzbf) this.zzf.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzek zzu(String str) {
        zzek zza = this.zzb.zza();
        zza.zzc(str);
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzv(zzsc zzscVar, long j9, InterfaceC1572f interfaceC1572f) {
        zzdj zzdjVar;
        int i9;
        Object zzc;
        zzdt zzdtVar;
        Throwable a2;
        e children;
        if (interfaceC1572f instanceof zzdj) {
            zzdjVar = (zzdj) interfaceC1572f;
            int i10 = zzdjVar.zzd;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzdjVar.zzd = i10 - Integer.MIN_VALUE;
                zzdj zzdjVar2 = zzdjVar;
                Object obj = zzdjVar2.zzb;
                a aVar = a.f168a;
                i9 = zzdjVar2.zzd;
                if (i9 != 0) {
                    p8.a.B(obj);
                    zzy(zzscVar.zzO());
                    Iterator it = zzw().iterator();
                    while (it.hasNext()) {
                        this.zzc.zzf((zze) it.next());
                    }
                    zzl zzlVar = this.zzc;
                    zzek zzekVar = this.zzb;
                    zzdjVar2.zza = this;
                    zzdjVar2.zzd = 1;
                    zzc = zzlVar.zzc(j9, zzscVar, zzekVar, zzdjVar2);
                    if (zzc != aVar) {
                        zzdtVar = this;
                    }
                    return aVar;
                }
                if (i9 != 1) {
                    if (i9 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th = (Throwable) zzdjVar2.zza;
                    p8.a.B(obj);
                    throw th;
                }
                zzdtVar = (zzdt) zzdjVar2.zza;
                p8.a.B(obj);
                zzc = ((C1498g) obj).f17661a;
                a2 = C1498g.a(zzc);
                if (a2 != null) {
                    return C1502k.f17666a;
                }
                k a4 = zzdtVar.zzi.zzd().a();
                B b9 = B.f5504b;
                InterfaceC0226g0 interfaceC0226g0 = (InterfaceC0226g0) a4.get(b9);
                if (interfaceC0226g0 != null && (children = interfaceC0226g0.getChildren()) != null) {
                    Iterator it2 = children.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC0226g0) it2.next()).cancel(null);
                    }
                }
                k a6 = zzdtVar.zzi.zzd().a();
                InterfaceC0226g0 interfaceC0226g02 = (InterfaceC0226g0) a6.get(b9);
                if (interfaceC0226g02 == null) {
                    throw new IllegalStateException(("Current context doesn't contain Job in it: " + a6).toString());
                }
                List L8 = g.L(interfaceC0226g02.getChildren());
                zzdjVar2.zza = a2;
                zzdjVar2.zzd = 2;
                if (E.n(L8, zzdjVar2) != aVar) {
                    throw a2;
                }
                return aVar;
            }
        }
        zzdjVar = new zzdj(this, interfaceC1572f);
        zzdj zzdjVar22 = zzdjVar;
        Object obj2 = zzdjVar22.zzb;
        a aVar2 = a.f168a;
        i9 = zzdjVar22.zzd;
        if (i9 != 0) {
        }
        a2 = C1498g.a(zzc);
        if (a2 != null) {
        }
    }

    private final List zzw() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zzv(zzr(), this.zzb.zza(), this.zzi, null, 8, null));
        arrayList.add(new zzja(this.zzb, this.zzi));
        return y7.g.c0(arrayList);
    }

    private final boolean zzx() {
        NetworkCapabilities networkCapabilities;
        int i9 = zzav.zza;
        try {
            Object systemService = zzr().getSystemService("connectivity");
            kotlin.jvm.internal.k.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null) {
                return networkCapabilities.hasCapability(16);
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    private static final void zzy(String str) {
        try {
            zzrv zzj = zzrv.zzj(zzbt.zza(str));
            int i9 = zzav.zza;
            ((zzfu) AbstractC1032b.D(zzde.zza).getValue()).zza(zzj);
        } catch (Exception e9) {
            throw new zzbd(zzbb.zzl, zzba.zzan, e9.getMessage());
        }
    }

    public final zzsp zzi(RecaptchaAction recaptchaAction, zzsi zzsiVar, zzsc zzscVar) {
        zzso zzf = zzsp.zzf();
        zzf.zzs(this.zza);
        zzf.zze(recaptchaAction.getAction());
        zzf.zzf(zzscVar.zzN());
        zzf.zzq(zzscVar.zzM());
        zzf.zzr(zzsiVar);
        return (zzsp) zzf.zzk();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzl(String str, long j9, InterfaceC1572f interfaceC1572f) {
        zzdd zzddVar;
        int i9;
        Exception e9;
        zzen zzenVar;
        zzbd e10;
        D0 e11;
        if (interfaceC1572f instanceof zzdd) {
            zzddVar = (zzdd) interfaceC1572f;
            int i10 = zzddVar.zzc;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzddVar.zzc = i10 - Integer.MIN_VALUE;
                Object obj = zzddVar.zza;
                a aVar = a.f168a;
                i9 = zzddVar.zzc;
                if (i9 != 0) {
                    p8.a.B(obj);
                    zzen zzf = zzu(str).zzf(27);
                    try {
                        zzl zzlVar = this.zzc;
                        zzddVar.zzd = zzf;
                        zzddVar.zzc = 1;
                        Object zzb = zzlVar.zzb(str, j9, zzddVar);
                        if (zzb == aVar) {
                            return aVar;
                        }
                        obj = zzb;
                        zzenVar = zzf;
                    } catch (D0 e12) {
                        e11 = e12;
                        zzenVar = zzf;
                        zzbd zzbdVar = new zzbd(zzbb.zzb, zzba.zzb, e11.getMessage());
                        zzenVar.zzb(zzbdVar);
                        throw zzbdVar;
                    } catch (zzbd e13) {
                        e10 = e13;
                        zzenVar = zzf;
                        zzenVar.zzb(e10);
                        throw e10;
                    } catch (Exception e14) {
                        e9 = e14;
                        zzenVar = zzf;
                        zzbd zzbdVar2 = new zzbd(zzbb.zzb, zzba.zzaa, e9.getMessage());
                        zzenVar.zzb(zzbdVar2);
                        throw zzbdVar2;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    zzenVar = zzddVar.zzd;
                    try {
                        p8.a.B(obj);
                    } catch (D0 e15) {
                        e11 = e15;
                        zzbd zzbdVar3 = new zzbd(zzbb.zzb, zzba.zzb, e11.getMessage());
                        zzenVar.zzb(zzbdVar3);
                        throw zzbdVar3;
                    } catch (zzbd e16) {
                        e10 = e16;
                        zzenVar.zzb(e10);
                        throw e10;
                    } catch (Exception e17) {
                        e9 = e17;
                        zzbd zzbdVar22 = new zzbd(zzbb.zzb, zzba.zzaa, e9.getMessage());
                        zzenVar.zzb(zzbdVar22);
                        throw zzbdVar22;
                    }
                }
                zzsi zzsiVar = (zzsi) obj;
                zzenVar.zza();
                return zzsiVar;
            }
        }
        zzddVar = new zzdd(this, interfaceC1572f);
        Object obj2 = zzddVar.zza;
        a aVar2 = a.f168a;
        i9 = zzddVar.zzc;
        if (i9 != 0) {
        }
        zzsi zzsiVar2 = (zzsi) obj2;
        zzenVar.zza();
        return zzsiVar2;
    }

    public final Object zzm(zzsp zzspVar, String str, long j9, InterfaceC1572f interfaceC1572f) {
        return E.x(this.zzi.zza().a(), new zzdg(this, str, j9, zzspVar, null), interfaceC1572f);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzn(zzsc zzscVar, long j9, InterfaceC1572f interfaceC1572f) {
        zzdk zzdkVar;
        int i9;
        try {
            if (interfaceC1572f instanceof zzdk) {
                zzdkVar = (zzdk) interfaceC1572f;
                int i10 = zzdkVar.zzc;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    zzdkVar.zzc = i10 - Integer.MIN_VALUE;
                    Object obj = zzdkVar.zza;
                    a aVar = a.f168a;
                    i9 = zzdkVar.zzc;
                    if (i9 != 0) {
                        p8.a.B(obj);
                        zzdl zzdlVar = new zzdl(this, zzscVar, j9, null);
                        zzdkVar.zzc = 1;
                        if (E.y(j9, zzdlVar, zzdkVar) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i9 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p8.a.B(obj);
                    }
                    return C1502k.f17666a;
                }
            }
            if (i9 != 0) {
            }
            return C1502k.f17666a;
        } catch (D0 e9) {
            throw new zzbd(zzbb.zzb, zzba.zzb, e9.getMessage());
        } catch (zzbd e10) {
            throw e10;
        } catch (Exception e11) {
            throw new zzbd(zzbb.zzb, zzba.zzap, e11.getMessage());
        }
        zzdkVar = new zzdk(this, interfaceC1572f);
        Object obj2 = zzdkVar.zza;
        a aVar2 = a.f168a;
        i9 = zzdkVar.zzc;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzo(long j9, InterfaceC1572f interfaceC1572f) {
        zzdr zzdrVar;
        int i9;
        Exception e9;
        zzen zzenVar;
        zzdt zzdtVar;
        zzbd e10;
        D0 e11;
        if (interfaceC1572f instanceof zzdr) {
            zzdrVar = (zzdr) interfaceC1572f;
            int i10 = zzdrVar.zzc;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzdrVar.zzc = i10 - Integer.MIN_VALUE;
                Object obj = zzdrVar.zza;
                a aVar = a.f168a;
                i9 = zzdrVar.zzc;
                if (i9 != 0) {
                    p8.a.B(obj);
                    zzen zzf = this.zzb.zzf(22);
                    try {
                        zzds zzdsVar = new zzds(this, zzf, null);
                        zzdrVar.zzd = this;
                        zzdrVar.zze = zzf;
                        zzdrVar.zzc = 1;
                        Object y8 = E.y(j9, zzdsVar, zzdrVar);
                        if (y8 == aVar) {
                            return aVar;
                        }
                        obj = y8;
                        zzenVar = zzf;
                        zzdtVar = this;
                    } catch (D0 e12) {
                        e11 = e12;
                        zzenVar = zzf;
                        zzdtVar = this;
                        zzbd zzs = zzdtVar.zzs(e11, new zzbd(zzbb.zzc, zzba.zzb, e11.getMessage()));
                        zzenVar.zzb(zzs);
                        throw zzs;
                    } catch (zzbd e13) {
                        e10 = e13;
                        zzenVar = zzf;
                        zzdtVar = this;
                        if (kotlin.jvm.internal.k.a(e10.zzb(), zzbb.zzc)) {
                        }
                        zzenVar.zzb(e10);
                        throw e10;
                    } catch (Exception e14) {
                        e9 = e14;
                        zzenVar = zzf;
                        zzdtVar = this;
                        zzbd zzs2 = zzdtVar.zzs(e9, new zzbd(zzbb.zzc, zzba.zzaw, e9.getMessage()));
                        zzenVar.zzb(zzs2);
                        throw zzs2;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    zzenVar = zzdrVar.zze;
                    zzdtVar = zzdrVar.zzd;
                    try {
                        p8.a.B(obj);
                    } catch (D0 e15) {
                        e11 = e15;
                        zzbd zzs3 = zzdtVar.zzs(e11, new zzbd(zzbb.zzc, zzba.zzb, e11.getMessage()));
                        zzenVar.zzb(zzs3);
                        throw zzs3;
                    } catch (zzbd e16) {
                        e10 = e16;
                        if (kotlin.jvm.internal.k.a(e10.zzb(), zzbb.zzc)) {
                            e10 = zzdtVar.zzs(e10, e10);
                        }
                        zzenVar.zzb(e10);
                        throw e10;
                    } catch (Exception e17) {
                        e9 = e17;
                        zzbd zzs22 = zzdtVar.zzs(e9, new zzbd(zzbb.zzc, zzba.zzaw, e9.getMessage()));
                        zzenVar.zzb(zzs22);
                        throw zzs22;
                    }
                }
                return (zzsc) obj;
            }
        }
        zzdrVar = new zzdr(this, interfaceC1572f);
        Object obj2 = zzdrVar.zza;
        a aVar2 = a.f168a;
        i9 = zzdrVar.zzc;
        if (i9 != 0) {
        }
        return (zzsc) obj2;
    }

    public final void zzq(String str, zzsr zzsrVar) {
        zzen zzf = zzu(str).zzf(29);
        try {
            List<zzst> zzk = zzsrVar.zzk();
            int D8 = s.D(i.L(zzk));
            if (D8 < 16) {
                D8 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(D8);
            for (zzst zzstVar : zzk) {
                linkedHashMap.put(zzstVar.zzg(), zzstVar.zzi());
            }
            zzt().zzb(linkedHashMap);
            this.zzc.zzg(zzsrVar);
            zzf.zza();
        } catch (zzbd e9) {
            zzf.zzb(e9);
        } catch (Exception e10) {
            zzf.zzb(new zzbd(zzbb.zzb, zzba.zzas, e10.getMessage()));
        }
    }
}
