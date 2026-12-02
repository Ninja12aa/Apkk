package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzff$zzb;
import com.google.android.gms.internal.measurement.zzff$zze;
import com.google.android.gms.internal.measurement.zzfn$zzd;
import com.google.android.gms.internal.measurement.zzfn$zze;
import com.google.android.gms.internal.measurement.zzfn$zzf;
import com.google.android.gms.internal.measurement.zzfn$zzm;
import com.google.android.gms.internal.measurement.zzfn$zzn;
import com.google.android.gms.internal.measurement.zzfn$zzo;
import com.google.android.gms.internal.measurement.zzoc;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzu extends zzmx {
    private String zza;
    private Set zzb;
    private Map zzc;
    private Long zzd;
    private Long zze;

    private final zzw zza(Integer num) {
        if (this.zzc.containsKey(num)) {
            return (zzw) this.zzc.get(num);
        }
        zzw zzwVar = new zzw(this, this.zza);
        this.zzc.put(num, zzwVar);
        return zzwVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzmx
    protected final boolean zzc() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final List zza(String str, List list, List list2, Long l, Long l2) {
        return zza(str, list, list2, l, l2, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final List zza(String str, List list, List list2, Long l, Long l2, boolean z) {
        boolean z2;
        Map map;
        List<zzff$zzb> list3;
        Iterator it;
        Iterator it2;
        Map map2;
        Map map3;
        Iterator it3;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(list);
        Preconditions.checkNotNull(list2);
        this.zza = str;
        this.zzb = new HashSet();
        this.zzc = new ArrayMap();
        this.zzd = l;
        this.zze = l2;
        Iterator it4 = list.iterator();
        while (true) {
            if (!it4.hasNext()) {
                z2 = false;
                break;
            }
            if ("_s".equals(((zzfn$zzf) it4.next()).zzg())) {
                z2 = true;
                break;
            }
        }
        boolean z3 = zzoc.zza() && zze().zzf(this.zza, zzbf.zzbk);
        boolean z4 = zzoc.zza() && zze().zzf(this.zza, zzbf.zzbj);
        if (z2) {
            zzal zzh = zzh();
            String str2 = this.zza;
            zzh.zzal();
            zzh.zzt();
            Preconditions.checkNotEmpty(str2);
            ContentValues contentValues = new ContentValues();
            contentValues.put("current_session_count", (Integer) 0);
            try {
                zzh.e_().update("events", contentValues, "app_id = ?", new String[]{str2});
            } catch (SQLiteException e) {
                zzh.zzj().zzg().zza("Error resetting session-scoped event counts. appId", zzfw.zza(str2), e);
            }
        }
        Map emptyMap = Collections.emptyMap();
        if (z4 && z3) {
            emptyMap = zzh().zzm(this.zza);
        }
        Map zzl = zzh().zzl(this.zza);
        if (!zzl.isEmpty()) {
            HashSet hashSet = new HashSet(zzl.keySet());
            if (z2) {
                String str3 = this.zza;
                Map zzn = zzh().zzn(this.zza);
                Preconditions.checkNotEmpty(str3);
                Preconditions.checkNotNull(zzl);
                Map arrayMap = new ArrayMap();
                if (!zzl.isEmpty()) {
                    Iterator it5 = zzl.keySet().iterator();
                    while (it5.hasNext()) {
                        Integer num = (Integer) it5.next();
                        num.intValue();
                        zzfn$zzm zzfn_zzm = (zzfn$zzm) zzl.get(num);
                        List list4 = (List) zzn.get(num);
                        if (list4 == null || list4.isEmpty()) {
                            map3 = zzn;
                            it3 = it5;
                            arrayMap.put(num, zzfn_zzm);
                        } else {
                            List zza = g_().zza(zzfn_zzm.zzi(), list4);
                            if (!zza.isEmpty()) {
                                zzfn$zzm.zza zzb = ((zzfn$zzm.zza) zzfn_zzm.zzcc()).zzb().zzb(zza);
                                zzb.zzd().zzd(g_().zza(zzfn_zzm.zzk(), list4));
                                ArrayList arrayList = new ArrayList();
                                for (zzfn$zze zzfn_zze : zzfn_zzm.zzh()) {
                                    Map map4 = zzn;
                                    Iterator it6 = it5;
                                    if (!list4.contains(Integer.valueOf(zzfn_zze.zza()))) {
                                        arrayList.add(zzfn_zze);
                                    }
                                    zzn = map4;
                                    it5 = it6;
                                }
                                map3 = zzn;
                                it3 = it5;
                                zzb.zza().zza(arrayList);
                                ArrayList arrayList2 = new ArrayList();
                                for (zzfn$zzn zzfn_zzn : zzfn_zzm.zzj()) {
                                    if (!list4.contains(Integer.valueOf(zzfn_zzn.zzb()))) {
                                        arrayList2.add(zzfn_zzn);
                                    }
                                }
                                zzb.zzc().zzc(arrayList2);
                                arrayMap.put(num, (zzfn$zzm) ((com.google.android.gms.internal.measurement.zzjk) zzb.zzai()));
                            }
                        }
                        zzn = map3;
                        it5 = it3;
                    }
                }
                map = arrayMap;
            } else {
                map = zzl;
            }
            Iterator it7 = hashSet.iterator();
            Map map5 = zzl;
            while (it7.hasNext()) {
                Integer num2 = (Integer) it7.next();
                num2.intValue();
                zzfn$zzm zzfn_zzm2 = (zzfn$zzm) map.get(num2);
                BitSet bitSet = new BitSet();
                BitSet bitSet2 = new BitSet();
                ArrayMap arrayMap2 = new ArrayMap();
                if (zzfn_zzm2 != null && zzfn_zzm2.zza() != 0) {
                    for (zzfn$zze zzfn_zze2 : zzfn_zzm2.zzh()) {
                        if (zzfn_zze2.zzf()) {
                            arrayMap2.put(Integer.valueOf(zzfn_zze2.zza()), zzfn_zze2.zze() ? Long.valueOf(zzfn_zze2.zzb()) : null);
                        }
                    }
                }
                ArrayMap arrayMap3 = new ArrayMap();
                if (zzfn_zzm2 != null && zzfn_zzm2.zzc() != 0) {
                    Iterator it8 = zzfn_zzm2.zzj().iterator();
                    while (it8.hasNext()) {
                        zzfn$zzn zzfn_zzn2 = (zzfn$zzn) it8.next();
                        if (!zzfn_zzn2.zzf() || zzfn_zzn2.zza() <= 0) {
                            it2 = it8;
                            map2 = map;
                        } else {
                            it2 = it8;
                            map2 = map;
                            arrayMap3.put(Integer.valueOf(zzfn_zzn2.zzb()), Long.valueOf(zzfn_zzn2.zza(zzfn_zzn2.zza() - 1)));
                        }
                        it8 = it2;
                        map = map2;
                    }
                }
                Map map6 = map;
                if (zzfn_zzm2 != null) {
                    int i = 0;
                    while (i < (zzfn_zzm2.zzd() << 6)) {
                        if (zznl.zza(zzfn_zzm2.zzk(), i)) {
                            it = it7;
                            zzj().zzp().zza("Filter already evaluated. audience ID, filter ID", num2, Integer.valueOf(i));
                            bitSet2.set(i);
                            if (zznl.zza(zzfn_zzm2.zzi(), i)) {
                                bitSet.set(i);
                                i++;
                                it7 = it;
                            }
                        } else {
                            it = it7;
                        }
                        arrayMap2.remove(Integer.valueOf(i));
                        i++;
                        it7 = it;
                    }
                }
                Iterator it9 = it7;
                zzfn$zzm zzfn_zzm3 = (zzfn$zzm) map5.get(num2);
                if (z4 && z3 && (list3 = (List) emptyMap.get(num2)) != null && this.zze != null && this.zzd != null) {
                    for (zzff$zzb zzff_zzb : list3) {
                        int zzb2 = zzff_zzb.zzb();
                        long longValue = this.zze.longValue() / 1000;
                        if (zzff_zzb.zzi()) {
                            longValue = this.zzd.longValue() / 1000;
                        }
                        if (arrayMap2.containsKey(Integer.valueOf(zzb2))) {
                            arrayMap2.put(Integer.valueOf(zzb2), Long.valueOf(longValue));
                        }
                        if (arrayMap3.containsKey(Integer.valueOf(zzb2))) {
                            arrayMap3.put(Integer.valueOf(zzb2), Long.valueOf(longValue));
                        }
                    }
                }
                this.zzc.put(num2, new zzw(this, this.zza, zzfn_zzm3, bitSet, bitSet2, arrayMap2, arrayMap3));
                it7 = it9;
                map5 = map5;
                map = map6;
            }
        }
        if (com.google.android.gms.internal.measurement.zznk.zza() && zze().zzf(null, zzbf.zzcv)) {
            zza(list, z);
            if (z) {
                return new ArrayList();
            }
            zza(list2);
            return zzu();
        }
        zza(list, true);
        zza(list2);
        return zzu();
    }

    private final List zzu() {
        ArrayList arrayList = new ArrayList();
        Set<Integer> keySet = this.zzc.keySet();
        keySet.removeAll(this.zzb);
        for (Integer num : keySet) {
            int intValue = num.intValue();
            zzw zzwVar = (zzw) this.zzc.get(num);
            Preconditions.checkNotNull(zzwVar);
            zzfn$zzd zza = zzwVar.zza(intValue);
            arrayList.add(zza);
            zzal zzh = zzh();
            String str = this.zza;
            zzfn$zzm zzd = zza.zzd();
            zzh.zzal();
            zzh.zzt();
            Preconditions.checkNotEmpty(str);
            Preconditions.checkNotNull(zzd);
            byte[] zzbz = zzd.zzbz();
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("audience_id", num);
            contentValues.put("current_results", zzbz);
            try {
                if (zzh.e_().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                    zzh.zzj().zzg().zza("Failed to insert filter results (got -1). appId", zzfw.zza(str));
                }
            } catch (SQLiteException e) {
                zzh.zzj().zzg().zza("Error storing filter results. appId", zzfw.zza(str), e);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzu(zznc zzncVar) {
        super(zzncVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zza(List list, boolean z) {
        zzaz zzazVar;
        zzy zzyVar;
        Integer num;
        Map map;
        long j;
        if (list.isEmpty()) {
            return;
        }
        String str = null;
        zzy zzyVar2 = new zzy(this);
        ArrayMap arrayMap = new ArrayMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzfn$zzf zzfn_zzf = (zzfn$zzf) it.next();
            zzfn$zzf zza = zzyVar2.zza(this.zza, zzfn_zzf);
            if (zza != null) {
                zzal zzh = zzh();
                String str2 = this.zza;
                String zzg = zza.zzg();
                zzaz zzd = zzh.zzd(str2, zzfn_zzf.zzg());
                if (zzd == null) {
                    zzh.zzj().zzu().zza("Event aggregate wasn't created during raw event logging. appId, event", zzfw.zza(str2), zzh.zzi().zza(zzg));
                    zzazVar = new zzaz(str2, zzfn_zzf.zzg(), 1L, 1L, 1L, zzfn_zzf.zzd(), 0L, null, null, null, null);
                } else {
                    zzazVar = new zzaz(zzd.zza, zzd.zzb, zzd.zzc + 1, zzd.zzd + 1, zzd.zze + 1, zzd.zzf, zzd.zzg, zzd.zzh, zzd.zzi, zzd.zzj, zzd.zzk);
                }
                zzaz zzazVar2 = zzazVar;
                zzh().zza(zzazVar2);
                if (!com.google.android.gms.internal.measurement.zznk.zza() || !zze().zzf(str, zzbf.zzcv) || !z) {
                    long j2 = zzazVar2.zzc;
                    String zzg2 = zza.zzg();
                    Map map2 = (Map) arrayMap.get(zzg2);
                    if (map2 == null) {
                        map2 = zzh().zzf(this.zza, zzg2);
                        arrayMap.put(zzg2, map2);
                    }
                    Map map3 = map2;
                    for (Integer num2 : map3.keySet()) {
                        int intValue = num2.intValue();
                        if (this.zzb.contains(num2)) {
                            zzj().zzp().zza("Skipping failed audience ID", num2);
                        } else {
                            Iterator it2 = ((List) map3.get(num2)).iterator();
                            boolean z2 = true;
                            while (true) {
                                if (!it2.hasNext()) {
                                    zzyVar = zzyVar2;
                                    num = num2;
                                    map = map3;
                                    j = j2;
                                    break;
                                }
                                zzff$zzb zzff_zzb = (zzff$zzb) it2.next();
                                zzaa zzaaVar = new zzaa(this, this.zza, intValue, zzff_zzb);
                                zzyVar = zzyVar2;
                                num = num2;
                                int i = intValue;
                                map = map3;
                                j = j2;
                                z2 = zzaaVar.zza(this.zzd, this.zze, zza, j2, zzazVar2, zza(intValue, zzff_zzb.zzb()));
                                if (z2) {
                                    zza(num).zza(zzaaVar);
                                    num2 = num;
                                    zzyVar2 = zzyVar;
                                    intValue = i;
                                    map3 = map;
                                    j2 = j;
                                } else {
                                    this.zzb.add(num);
                                    break;
                                }
                            }
                            if (!z2) {
                                this.zzb.add(num);
                            }
                            zzyVar2 = zzyVar;
                            map3 = map;
                            j2 = j;
                            str = null;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00fb, code lost:
    
        r5 = zzj().zzu();
        r6 = com.google.android.gms.measurement.internal.zzfw.zza(r13.zza);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x010d, code lost:
    
        if (r7.zzi() == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x010f, code lost:
    
        r9 = java.lang.Integer.valueOf(r7.zza());
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0117, code lost:
    
        r5.zza("Invalid property filter ID. appId, id", r6, java.lang.String.valueOf(r9));
        r7 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zza(List list) {
        if (list.isEmpty()) {
            return;
        }
        ArrayMap arrayMap = new ArrayMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzfn$zzo zzfn_zzo = (zzfn$zzo) it.next();
            String zzg = zzfn_zzo.zzg();
            Map map = (Map) arrayMap.get(zzg);
            if (map == null) {
                map = zzh().zzg(this.zza, zzg);
                arrayMap.put(zzg, map);
            }
            Iterator it2 = map.keySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    Integer num = (Integer) it2.next();
                    int intValue = num.intValue();
                    if (this.zzb.contains(num)) {
                        zzj().zzp().zza("Skipping failed audience ID", num);
                        break;
                    }
                    Iterator it3 = ((List) map.get(num)).iterator();
                    boolean z = true;
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        zzff$zze zzff_zze = (zzff$zze) it3.next();
                        Integer num2 = null;
                        if (zzj().zza(2)) {
                            zzj().zzp().zza("Evaluating filter. audience, filter, property", num, zzff_zze.zzi() ? Integer.valueOf(zzff_zze.zza()) : null, zzi().zzc(zzff_zze.zze()));
                            zzj().zzp().zza("Filter definition", g_().zza(zzff_zze));
                        }
                        if (zzff_zze.zzi() && zzff_zze.zza() <= 256) {
                            zzac zzacVar = new zzac(this, this.zza, intValue, zzff_zze);
                            z = zzacVar.zza(this.zzd, this.zze, zzfn_zzo, zza(intValue, zzff_zze.zza()));
                            if (z) {
                                zza(num).zza(zzacVar);
                            } else {
                                this.zzb.add(num);
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (!z) {
                        this.zzb.add(num);
                    }
                }
            }
        }
    }

    private final boolean zza(int i, int i2) {
        zzw zzwVar = (zzw) this.zzc.get(Integer.valueOf(i));
        if (zzwVar == null) {
            return false;
        }
        return zzw.zza(zzwVar).get(i2);
    }
}
