package com.google.android.gms.measurement.internal;

import androidx.collection.a;
import com.google.android.gms.internal.measurement.zzlr;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
final class zzt {
    final /* synthetic */ zzy zza;
    private String zzb;
    private boolean zzc;
    private com.google.android.gms.internal.measurement.zzdr zzd;
    private BitSet zze;
    private BitSet zzf;
    private Map<Integer, Long> zzg;
    private Map<Integer, List<Long>> zzh;

    /* synthetic */ zzt(zzy zzyVar, String str, com.google.android.gms.internal.measurement.zzdr zzdrVar, BitSet bitSet, BitSet bitSet2, Map map, Map map2, zzs zzsVar) {
        this.zza = zzyVar;
        this.zzb = str;
        this.zze = bitSet;
        this.zzf = bitSet2;
        this.zzg = map;
        this.zzh = new a();
        for (Integer num : map2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) map2.get(num));
            this.zzh.put(num, arrayList);
        }
        this.zzc = false;
        this.zzd = zzdrVar;
    }

    final void zza(zzw zzwVar) {
        int zza = zzwVar.zza();
        Boolean bool = zzwVar.zzd;
        if (bool != null) {
            this.zzf.set(zza, bool.booleanValue());
        }
        Boolean bool2 = zzwVar.zze;
        if (bool2 != null) {
            this.zze.set(zza, bool2.booleanValue());
        }
        if (zzwVar.zzf != null) {
            Map<Integer, Long> map = this.zzg;
            Integer valueOf = Integer.valueOf(zza);
            Long l10 = map.get(valueOf);
            long longValue = zzwVar.zzf.longValue() / 1000;
            if (l10 == null || longValue > l10.longValue()) {
                this.zzg.put(valueOf, Long.valueOf(longValue));
            }
        }
        if (zzwVar.zzg != null) {
            Map<Integer, List<Long>> map2 = this.zzh;
            Integer valueOf2 = Integer.valueOf(zza);
            List<Long> list = map2.get(valueOf2);
            if (list == null) {
                list = new ArrayList<>();
                this.zzh.put(valueOf2, list);
            }
            if (zzwVar.zzb()) {
                list.clear();
            }
            zzlr.zzb();
            zzae zzc = this.zza.zzs.zzc();
            String str = this.zzb;
            zzdz<Boolean> zzdzVar = zzea.zzZ;
            if (zzc.zzn(str, zzdzVar) && zzwVar.zzc()) {
                list.clear();
            }
            zzlr.zzb();
            boolean zzn = this.zza.zzs.zzc().zzn(this.zzb, zzdzVar);
            Long valueOf3 = Long.valueOf(zzwVar.zzg.longValue() / 1000);
            if (!zzn) {
                list.add(valueOf3);
            } else {
                if (list.contains(valueOf3)) {
                    return;
                }
                list.add(valueOf3);
            }
        }
    }

    final com.google.android.gms.internal.measurement.zzcy zzb(int i10) {
        ArrayList arrayList;
        List list;
        com.google.android.gms.internal.measurement.zzcx zzh = com.google.android.gms.internal.measurement.zzcy.zzh();
        zzh.zza(i10);
        zzh.zzd(this.zzc);
        com.google.android.gms.internal.measurement.zzdr zzdrVar = this.zzd;
        if (zzdrVar != null) {
            zzh.zzc(zzdrVar);
        }
        com.google.android.gms.internal.measurement.zzdq zzk = com.google.android.gms.internal.measurement.zzdr.zzk();
        zzk.zzc(zzkk.zzn(this.zze));
        zzk.zza(zzkk.zzn(this.zzf));
        Map<Integer, Long> map = this.zzg;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(map.size());
            Iterator<Integer> it = this.zzg.keySet().iterator();
            while (it.hasNext()) {
                int intValue = it.next().intValue();
                Long l10 = this.zzg.get(Integer.valueOf(intValue));
                if (l10 != null) {
                    com.google.android.gms.internal.measurement.zzcz zze = com.google.android.gms.internal.measurement.zzda.zze();
                    zze.zza(intValue);
                    zze.zzb(l10.longValue());
                    arrayList2.add(zze.zzaA());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            zzk.zze(arrayList);
        }
        Map<Integer, List<Long>> map2 = this.zzh;
        if (map2 == null) {
            list = Collections.emptyList();
        } else {
            ArrayList arrayList3 = new ArrayList(map2.size());
            for (Integer num : this.zzh.keySet()) {
                com.google.android.gms.internal.measurement.zzds zzf = com.google.android.gms.internal.measurement.zzdt.zzf();
                zzf.zza(num.intValue());
                List<Long> list2 = this.zzh.get(num);
                if (list2 != null) {
                    Collections.sort(list2);
                    zzf.zzb(list2);
                }
                arrayList3.add((com.google.android.gms.internal.measurement.zzdt) zzf.zzaA());
            }
            list = arrayList3;
        }
        zzk.zzg(list);
        zzh.zzb(zzk);
        return zzh.zzaA();
    }

    /* synthetic */ zzt(zzy zzyVar, String str, zzs zzsVar) {
        this.zza = zzyVar;
        this.zzb = str;
        this.zzc = true;
        this.zze = new BitSet();
        this.zzf = new BitSet();
        this.zzg = new a();
        this.zzh = new a();
    }
}
