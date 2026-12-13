package com.google.android.recaptcha.internal;

import A7.a;
import B6.b;
import Q7.C;
import Q7.E;
import android.content.Context;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.f;
import u3.g;
import x7.C1498g;
import y7.h;
import y7.i;
import y7.p;
import y7.s;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class zzv extends zze {
    private final zzek zza;
    private final List zzb;
    private zzle zzc;
    private final Map zzd;

    public zzv(Context context, zzek zzekVar, zzbi zzbiVar, List list, int i9, f fVar) {
        zzab zzabVar = new zzab(zzekVar.zza());
        zzp zzpVar = new zzp(zzekVar.zza());
        zzm zzmVar = new zzm(zzekVar.zza(), context.getContentResolver());
        zzn zznVar = new zzn(zzekVar.zza());
        zzek zza = zzekVar.zza();
        C zzc = zzbiVar.zzc();
        List K8 = h.K(zzabVar, zzpVar, zzmVar, zznVar, new zzae(zza, context, zzc, new zzan(context, zzc, zza, IntegrityManagerFactory.createStandard(context), 28800000L), new zzbs(g.f16544b)));
        this.zza = zzekVar;
        this.zzb = K8;
        this.zzd = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzsi zzq(String str) {
        Map map;
        List<zzaa> list = (List) this.zzd.remove(str);
        if (list != null) {
            int D8 = s.D(i.L(list));
            if (D8 < 16) {
                D8 = 16;
            }
            map = new LinkedHashMap(D8);
            for (zzaa zzaaVar : list) {
                map.put(Integer.valueOf(zzaaVar.zzb()), zzaaVar);
            }
        } else {
            map = p.f17860a;
        }
        zzsz zzs = zzs(map, str);
        zzsh zzf = zzsi.zzf();
        zzf.zze(str);
        zzsf zzf2 = zzsg.zzf();
        byte[] zzd = zzs.zzd();
        zzf2.zze(zzkh.zzh().zzi(zzd, 0, zzd.length));
        zzf.zzf(zzf2);
        return (zzsi) zzf.zzk();
    }

    private final zzsx zzr(zzaa zzaaVar) {
        zzle zzleVar;
        zzsv zzf = zzsx.zzf();
        zzf.zzq(3);
        if (zzaaVar instanceof zzx) {
            zzti zza = ((zzx) zzaaVar).zza();
            zzle zzleVar2 = this.zzc;
            zzleVar = zzleVar2 != null ? zzleVar2 : null;
            byte[] zzd = zza.zzd();
            zzf.zzf(zzcf.zza(zzkh.zzh().zzi(zzd, 0, zzd.length), zzleVar));
        } else {
            if (!(zzaaVar instanceof zzw)) {
                throw new b();
            }
            zzte zza2 = ((zzw) zzaaVar).zza();
            zzle zzleVar3 = this.zzc;
            zzleVar = zzleVar3 != null ? zzleVar3 : null;
            byte[] zzd2 = zza2.zzd();
            zzf.zze(zzcf.zza(zzkh.zzh().zzi(zzd2, 0, zzd2.length), zzleVar));
        }
        return (zzsx) zzf.zzk();
    }

    private final zzsz zzs(Map map, String str) {
        zzsy zzf = zzsz.zzf();
        zzf.zzq(str);
        List list = this.zzb;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((zzy) obj).zzf()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            zzy zzyVar = (zzy) it.next();
            if (!map.containsKey(Integer.valueOf(zzyVar.zza()))) {
                int zza = zzyVar.zza();
                zztd zzf2 = zzte.zzf();
                zzf2.zzf(zza);
                zzf2.zzr(13);
                zzf2.zzq(27);
                zzf.zzf(zzr(new zzw(zza, (zzte) zzf2.zzk())));
            }
        }
        Collection values = map.values();
        ArrayList arrayList2 = new ArrayList(i.L(values));
        Iterator it2 = values.iterator();
        while (it2.hasNext()) {
            arrayList2.add(zzr((zzaa) it2.next()));
        }
        zzf.zze(arrayList2);
        return (zzsz) zzf.zzk();
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final zzen zza(String str) {
        zzek zzekVar = this.zza;
        zzekVar.zzc(str);
        return zzekVar.zzf(35);
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final zzen zzb() {
        zzek zzekVar = this.zza;
        zzekVar.zzc(zzekVar.zzd());
        return zzekVar.zzf(34);
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final Object zzd(String str, InterfaceC1572f interfaceC1572f) {
        return zzq(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.google.android.recaptcha.internal.zze
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzf(String str, InterfaceC1572f interfaceC1572f) {
        zzq zzqVar;
        int i9;
        if (interfaceC1572f instanceof zzq) {
            zzqVar = (zzq) interfaceC1572f;
            int i10 = zzqVar.zzc;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzqVar.zzc = i10 - Integer.MIN_VALUE;
                Object obj = zzqVar.zza;
                a aVar = a.f168a;
                i9 = zzqVar.zzc;
                if (i9 != 0) {
                    p8.a.B(obj);
                    zzs zzsVar = new zzs(this, str, null);
                    zzqVar.zzc = 1;
                    obj = E.e(zzsVar, zzqVar);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p8.a.B(obj);
                }
                return ((C1498g) obj).f17661a;
            }
        }
        zzqVar = new zzq(this, interfaceC1572f);
        Object obj2 = zzqVar.zza;
        a aVar2 = a.f168a;
        i9 = zzqVar.zzc;
        if (i9 != 0) {
        }
        return ((C1498g) obj2).f17661a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.google.android.recaptcha.internal.zze
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzh(zzsc zzscVar, InterfaceC1572f interfaceC1572f) {
        zzt zztVar;
        int i9;
        if (interfaceC1572f instanceof zzt) {
            zztVar = (zzt) interfaceC1572f;
            int i10 = zztVar.zzc;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zztVar.zzc = i10 - Integer.MIN_VALUE;
                Object obj = zztVar.zza;
                a aVar = a.f168a;
                i9 = zztVar.zzc;
                if (i9 != 0) {
                    p8.a.B(obj);
                    zzu zzuVar = new zzu(zzscVar, this, null);
                    zztVar.zzc = 1;
                    obj = E.e(zzuVar, zztVar);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p8.a.B(obj);
                }
                return ((C1498g) obj).f17661a;
            }
        }
        zztVar = new zzt(this, interfaceC1572f);
        Object obj2 = zztVar.zza;
        a aVar2 = a.f168a;
        i9 = zztVar.zzc;
        if (i9 != 0) {
        }
        return ((C1498g) obj2).f17661a;
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final void zzk(zzsr zzsrVar) {
        Iterator it = this.zzb.iterator();
        while (it.hasNext()) {
            ((zzy) it.next()).zze(zzsrVar);
        }
    }

    public final Map zzo() {
        return this.zzd;
    }
}
