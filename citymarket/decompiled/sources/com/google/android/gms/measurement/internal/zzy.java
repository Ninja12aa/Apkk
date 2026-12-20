package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.collection.a;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzlr;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
final class zzy extends zzjz {
    private String zza;
    private Set<Integer> zzb;
    private Map<Integer, zzt> zzc;
    private Long zzd;
    private Long zze;

    zzy(zzki zzkiVar) {
        super(zzkiVar);
    }

    private final zzt zzc(Integer num) {
        if (this.zzc.containsKey(num)) {
            return this.zzc.get(num);
        }
        zzt zztVar = new zzt(this, this.zza, null);
        this.zzc.put(num, zztVar);
        return zztVar;
    }

    private final boolean zzd(int i10, int i11) {
        BitSet bitSet;
        zzt zztVar = this.zzc.get(Integer.valueOf(i10));
        if (zztVar == null) {
            return false;
        }
        bitSet = zztVar.zze;
        return bitSet.get(i11);
    }

    @Override // com.google.android.gms.measurement.internal.zzjz
    protected final boolean zzaA() {
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(27:0|1|(2:2|(2:4|(2:6|7)(1:514))(2:515|516))|8|(3:10|11|12)|16|(6:19|20|21|22|23|(20:(7:25|26|27|28|(1:30)(3:489|(1:491)(1:493)|492)|31|(1:34)(1:33))|35|36|37|38|39|40|(2:42|43)(3:454|(6:455|456|457|458|459|(1:462)(1:461))|463)|44|(5:286|(3:288|(10:290|291|292|293|294|(1:(4:296|(1:298)|299|300))(1:347)|303|304|(6:307|(2:342|343)(2:311|(8:317|318|(4:321|(2:323|324)(1:326)|325|319)|327|328|(4:331|(2:333|334)(1:336)|335|329)|337|338)(4:313|314|315|316))|339|340|316|305)|345)|362)(1:453)|363|(10:366|(3:370|(4:373|(5:375|376|(1:378)(1:382)|379|380)(1:383)|381|371)|384)|385|(3:389|(4:392|(3:397|398|399)|400|390)|403)|404|(3:406|(6:409|(2:411|(3:413|414|415))(1:418)|416|417|415|407)|419)|420|(3:429|(8:432|(1:434)|435|(1:437)|438|(3:440|441|442)(1:444)|443|430)|445)|446|364)|452)|46|47|(3:172|(4:175|(9:177|(1:179)(1:283)|180|(12:182|183|184|185|186|187|188|189|190|191|192|(4:194|(11:195|196|197|198|199|200|201|(3:203|204|205)(1:249)|206|207|(1:210)(1:209))|211|212)(4:258|259|245|212))(1:282)|213|(4:216|(3:234|235|236)(6:218|219|(2:220|(2:222|(1:224)(2:225|226))(2:232|233))|(1:228)|229|230)|231|214)|237|238|239)(1:284)|240|173)|285)|49|50|(3:52|(6:55|(6:57|58|59|60|61|(3:(9:63|64|65|66|67|68|(1:70)|71|72)|75|76)(4:129|130|125|76))(1:147)|77|(2:78|(2:80|(3:114|115|116)(8:82|(2:83|(4:85|(3:87|(1:89)(1:91)|90)|92|(1:1)(2:96|(1:98)(2:99|100)))(1:113))|107|(1:109)(1:111)|110|102|103|104))(0))|117|53)|148)|149|(9:152|153|154|155|156|157|(2:159|160)(1:162)|161|150)|170|171)(2:497|498))|513|36|37|38|39|40|(0)(0)|44|(0)|46|47|(0)|49|50|(0)|149|(1:150)|170|171|(5:(0)|(0)|(0)|(0)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0a11, code lost:
    
        if (r8 != false) goto L476;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x08f4, code lost:
    
        if (r9 == null) goto L363;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x074f, code lost:
    
        if (r4 != null) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x02fe, code lost:
    
        if (r5 == null) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:481:0x01c5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x01c6, code lost:
    
        r20 = "audience_id";
     */
    /* JADX WARN: Code restructure failed: missing block: B:484:0x022a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:485:0x022b, code lost:
    
        r20 = "audience_id";
     */
    /* JADX WARN: Code restructure failed: missing block: B:486:0x0231, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:487:0x0228, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:488:0x022e, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:502:0x0177, code lost:
    
        if (r5 == null) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0a39  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01b7 A[Catch: all -> 0x01c3, SQLiteException -> 0x01c5, TRY_LEAVE, TryCatch #22 {all -> 0x01c3, blocks: (B:40:0x01b1, B:42:0x01b7, B:454:0x01ca, B:455:0x01cf, B:457:0x01d9, B:458:0x01e9, B:459:0x0211, B:472:0x01f6, B:475:0x020a, B:466:0x0232), top: B:39:0x01b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:454:0x01ca A[Catch: all -> 0x01c3, SQLiteException -> 0x01c5, TRY_ENTER, TryCatch #22 {all -> 0x01c3, blocks: (B:40:0x01b1, B:42:0x01b7, B:454:0x01ca, B:455:0x01cf, B:457:0x01d9, B:458:0x01e9, B:459:0x0211, B:472:0x01f6, B:475:0x020a, B:466:0x0232), top: B:39:0x01b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:507:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0810  */
    /* JADX WARN: Type inference failed for: r0v202, types: [android.content.ContentValues] */
    /* JADX WARN: Type inference failed for: r4v41, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v42, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final List<com.google.android.gms.internal.measurement.zzcy> zzb(String str, List<com.google.android.gms.internal.measurement.zzdc> list, List<com.google.android.gms.internal.measurement.zzdv> list2, Long l10, Long l11) {
        int i10;
        int i11;
        boolean z10;
        Cursor cursor;
        Map map;
        String str2;
        Cursor cursor2;
        Map map2;
        Map map3;
        List<com.google.android.gms.internal.measurement.zzbx> list3;
        String str3;
        String str4;
        ?? r52;
        Cursor cursor3;
        Map map4;
        Iterator it;
        zzao zzaoVar;
        zzu zzuVar;
        Iterator<com.google.android.gms.internal.measurement.zzdc> it2;
        String str5;
        String str6;
        Map map5;
        Cursor cursor4;
        Cursor cursor5;
        String str7;
        a aVar;
        List list4;
        Iterator<Integer> it3;
        com.google.android.gms.internal.measurement.zzcg zzcgVar;
        Cursor cursor6;
        Cursor cursor7;
        com.google.android.gms.internal.measurement.zzcg zzaA;
        a aVar2;
        Cursor cursor8;
        Cursor cursor9;
        List list5;
        String str8 = "current_results";
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(list);
        Preconditions.checkNotNull(list2);
        this.zza = str;
        this.zzb = new HashSet();
        this.zzc = new a();
        this.zzd = l10;
        this.zze = l11;
        Iterator<com.google.android.gms.internal.measurement.zzdc> it4 = list.iterator();
        while (true) {
            i10 = 0;
            i11 = 1;
            if (!it4.hasNext()) {
                z10 = false;
                break;
            }
            if ("_s".equals(it4.next().zzd())) {
                z10 = true;
                break;
            }
        }
        zzlr.zzb();
        boolean zzn = this.zzs.zzc().zzn(this.zza, zzea.zzZ);
        zzlr.zzb();
        boolean zzn2 = this.zzs.zzc().zzn(this.zza, zzea.zzY);
        if (z10) {
            zzai zzi = this.zzf.zzi();
            String str9 = this.zza;
            zzi.zzZ();
            zzi.zzg();
            Preconditions.checkNotEmpty(str9);
            ?? contentValues = new ContentValues();
            int i12 = 0;
            contentValues.put("current_session_count", 0);
            try {
                i12 = new String[]{str9};
                zzi.zze().update("events", contentValues, "app_id = ?", i12);
                cursor = i12;
            } catch (SQLiteException e10) {
                zzi.zzs.zzau().zzb().zzc("Error resetting session-scoped event counts. appId", zzem.zzl(str9), e10);
                cursor = i12;
            }
        }
        Map emptyMap = Collections.emptyMap();
        String str10 = "Failed to merge filter. appId";
        String str11 = "Database error querying filters. appId";
        String str12 = "audience_id";
        try {
            if (zzn2 && zzn) {
                zzai zzi2 = this.zzf.zzi();
                String str13 = this.zza;
                Preconditions.checkNotEmpty(str13);
                a aVar3 = new a();
                try {
                    try {
                        cursor9 = zzi2.zze().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str13}, null, null, null);
                        try {
                        } catch (SQLiteException e11) {
                            e = e11;
                            zzi2.zzs.zzau().zzb().zzc("Database error querying filters. appId", zzem.zzl(str13), e);
                            emptyMap = Collections.emptyMap();
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor8 = cursor;
                        if (cursor8 != null) {
                            cursor8.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e12) {
                    e = e12;
                    cursor9 = null;
                } catch (Throwable th2) {
                    th = th2;
                    cursor8 = null;
                    if (cursor8 != null) {
                    }
                    throw th;
                }
                if (cursor9.moveToFirst()) {
                    while (true) {
                        try {
                            com.google.android.gms.internal.measurement.zzbx zzaA2 = ((com.google.android.gms.internal.measurement.zzbw) zzkk.zzt(com.google.android.gms.internal.measurement.zzbx.zzn(), cursor9.getBlob(i11))).zzaA();
                            if (zzaA2.zzg()) {
                                Integer valueOf = Integer.valueOf(cursor9.getInt(i10));
                                List list6 = (List) aVar3.get(valueOf);
                                if (list6 == null) {
                                    list5 = new ArrayList();
                                    aVar3.put(valueOf, list5);
                                } else {
                                    list5 = list6;
                                }
                                list5.add(zzaA2);
                            }
                        } catch (IOException e13) {
                            zzi2.zzs.zzau().zzb().zzc("Failed to merge filter. appId", zzem.zzl(str13), e13);
                        }
                        if (!cursor9.moveToNext()) {
                            break;
                        }
                        i10 = 0;
                        i11 = 1;
                    }
                    cursor9.close();
                    map = aVar3;
                    zzai zzi3 = this.zzf.zzi();
                    String str14 = this.zza;
                    zzi3.zzZ();
                    zzi3.zzg();
                    Preconditions.checkNotEmpty(str14);
                    cursor2 = zzi3.zze().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str14}, null, null, null);
                    if (cursor2.moveToFirst()) {
                        Map emptyMap2 = Collections.emptyMap();
                        cursor2.close();
                        map2 = emptyMap2;
                        str2 = "audience_id";
                    } else {
                        a aVar4 = new a();
                        while (true) {
                            int i13 = cursor2.getInt(0);
                            try {
                                aVar4.put(Integer.valueOf(i13), ((com.google.android.gms.internal.measurement.zzdq) zzkk.zzt(com.google.android.gms.internal.measurement.zzdr.zzk(), cursor2.getBlob(1))).zzaA());
                                aVar2 = aVar4;
                                str2 = str12;
                            } catch (IOException e14) {
                                aVar2 = aVar4;
                                str2 = str12;
                                try {
                                    zzi3.zzs.zzau().zzb().zzd("Failed to merge filter results. appId, audienceId, error", zzem.zzl(str14), Integer.valueOf(i13), e14);
                                } catch (SQLiteException e15) {
                                    e = e15;
                                    zzi3.zzs.zzau().zzb().zzc("Database error querying filter results. appId", zzem.zzl(str14), e);
                                    Map emptyMap3 = Collections.emptyMap();
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    map2 = emptyMap3;
                                    if (!map2.isEmpty()) {
                                    }
                                    String str15 = str11;
                                    String str16 = str10;
                                    String str17 = str2;
                                    zzs zzsVar = null;
                                    if (!list.isEmpty()) {
                                    }
                                    String str18 = str8;
                                    if (!list2.isEmpty()) {
                                    }
                                    ArrayList arrayList = new ArrayList();
                                    Set<Integer> keySet = this.zzc.keySet();
                                    keySet.removeAll(this.zzb);
                                    it3 = keySet.iterator();
                                    while (it3.hasNext()) {
                                    }
                                    return arrayList;
                                }
                            }
                            if (!cursor2.moveToNext()) {
                                break;
                            }
                            aVar4 = aVar2;
                            str12 = str2;
                        }
                        cursor2.close();
                        map2 = aVar2;
                    }
                    if (!map2.isEmpty()) {
                        HashSet hashSet = new HashSet(map2.keySet());
                        if (z10) {
                            String str19 = this.zza;
                            Preconditions.checkNotEmpty(str19);
                            Preconditions.checkNotNull(map2);
                            a aVar5 = new a();
                            if (!map2.isEmpty()) {
                                zzai zzi4 = this.zzf.zzi();
                                zzi4.zzZ();
                                zzi4.zzg();
                                Preconditions.checkNotEmpty(str19);
                                Map aVar6 = new a();
                                SQLiteDatabase zze = zzi4.zze();
                                try {
                                    try {
                                        cursor3 = zze.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str19, str19});
                                        try {
                                            if (cursor3.moveToFirst()) {
                                                do {
                                                    Integer valueOf2 = Integer.valueOf(cursor3.getInt(0));
                                                    List list7 = (List) aVar6.get(valueOf2);
                                                    if (list7 == null) {
                                                        list7 = new ArrayList();
                                                        aVar6.put(valueOf2, list7);
                                                    }
                                                    list7.add(Integer.valueOf(cursor3.getInt(1)));
                                                } while (cursor3.moveToNext());
                                            } else {
                                                aVar6 = Collections.emptyMap();
                                            }
                                        } catch (SQLiteException e16) {
                                            e = e16;
                                            zzi4.zzs.zzau().zzb().zzc("Database error querying scoped filters. appId", zzem.zzl(str19), e);
                                            aVar6 = Collections.emptyMap();
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r52 = zze;
                                        if (r52 != 0) {
                                            r52.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteException e17) {
                                    e = e17;
                                    cursor3 = null;
                                } catch (Throwable th4) {
                                    th = th4;
                                    r52 = 0;
                                    if (r52 != 0) {
                                    }
                                    throw th;
                                }
                                cursor3.close();
                                Iterator it5 = map2.keySet().iterator();
                                while (it5.hasNext()) {
                                    int intValue = ((Integer) it5.next()).intValue();
                                    Integer valueOf3 = Integer.valueOf(intValue);
                                    com.google.android.gms.internal.measurement.zzdr zzdrVar = (com.google.android.gms.internal.measurement.zzdr) map2.get(valueOf3);
                                    List<Integer> list8 = (List) aVar6.get(valueOf3);
                                    if (list8 == null || list8.isEmpty()) {
                                        map4 = aVar6;
                                        it = it5;
                                        aVar5.put(valueOf3, zzdrVar);
                                    } else {
                                        map4 = aVar6;
                                        List<Long> zzo = this.zzf.zzm().zzo(zzdrVar.zzc(), list8);
                                        if (zzo.isEmpty()) {
                                            aVar6 = map4;
                                        } else {
                                            com.google.android.gms.internal.measurement.zzdq zzbu = zzdrVar.zzbu();
                                            zzbu.zzd();
                                            zzbu.zzc(zzo);
                                            it = it5;
                                            List<Long> zzo2 = this.zzf.zzm().zzo(zzdrVar.zza(), list8);
                                            zzbu.zzb();
                                            zzbu.zza(zzo2);
                                            for (int i14 = 0; i14 < zzdrVar.zzf(); i14++) {
                                                if (list8.contains(Integer.valueOf(zzdrVar.zzg(i14).zzb()))) {
                                                    zzbu.zzf(i14);
                                                }
                                            }
                                            for (int i15 = 0; i15 < zzdrVar.zzi(); i15++) {
                                                if (list8.contains(Integer.valueOf(zzdrVar.zzj(i15).zzb()))) {
                                                    zzbu.zzh(i15);
                                                }
                                            }
                                            aVar5.put(Integer.valueOf(intValue), zzbu.zzaA());
                                        }
                                    }
                                    aVar6 = map4;
                                    it5 = it;
                                }
                            }
                            map3 = aVar5;
                        } else {
                            map3 = map2;
                        }
                        Iterator it6 = hashSet.iterator();
                        while (it6.hasNext()) {
                            int intValue2 = ((Integer) it6.next()).intValue();
                            com.google.android.gms.internal.measurement.zzdr zzdrVar2 = (com.google.android.gms.internal.measurement.zzdr) map3.get(Integer.valueOf(intValue2));
                            BitSet bitSet = new BitSet();
                            BitSet bitSet2 = new BitSet();
                            a aVar7 = new a();
                            if (zzdrVar2 != null && zzdrVar2.zzf() != 0) {
                                for (com.google.android.gms.internal.measurement.zzda zzdaVar : zzdrVar2.zze()) {
                                    if (zzdaVar.zza()) {
                                        aVar7.put(Integer.valueOf(zzdaVar.zzb()), zzdaVar.zzc() ? Long.valueOf(zzdaVar.zzd()) : null);
                                    }
                                }
                            }
                            a aVar8 = new a();
                            if (zzdrVar2 != null && zzdrVar2.zzi() != 0) {
                                Iterator<com.google.android.gms.internal.measurement.zzdt> it7 = zzdrVar2.zzh().iterator();
                                while (it7.hasNext()) {
                                    com.google.android.gms.internal.measurement.zzdt next = it7.next();
                                    if (next.zza() && next.zzd() > 0) {
                                        aVar8.put(Integer.valueOf(next.zzb()), Long.valueOf(next.zze(next.zzd() - 1)));
                                        map3 = map3;
                                        it7 = it7;
                                    }
                                }
                            }
                            Map map6 = map3;
                            if (zzdrVar2 != null) {
                                int i16 = 0;
                                while (i16 < zzdrVar2.zzb() * 64) {
                                    if (zzkk.zzm(zzdrVar2.zza(), i16)) {
                                        str3 = str11;
                                        str4 = str10;
                                        this.zzs.zzau().zzk().zzc("Filter already evaluated. audience ID, filter ID", Integer.valueOf(intValue2), Integer.valueOf(i16));
                                        bitSet2.set(i16);
                                        if (zzkk.zzm(zzdrVar2.zzc(), i16)) {
                                            bitSet.set(i16);
                                            i16++;
                                            str11 = str3;
                                            str10 = str4;
                                        }
                                    } else {
                                        str3 = str11;
                                        str4 = str10;
                                    }
                                    aVar7.remove(Integer.valueOf(i16));
                                    i16++;
                                    str11 = str3;
                                    str10 = str4;
                                }
                            }
                            String str20 = str11;
                            String str21 = str10;
                            Integer valueOf4 = Integer.valueOf(intValue2);
                            com.google.android.gms.internal.measurement.zzdr zzdrVar3 = (com.google.android.gms.internal.measurement.zzdr) map2.get(valueOf4);
                            if (zzn2 && zzn && (list3 = (List) map.get(valueOf4)) != null && this.zze != null && this.zzd != null) {
                                for (com.google.android.gms.internal.measurement.zzbx zzbxVar : list3) {
                                    int zzb = zzbxVar.zzb();
                                    long longValue = this.zze.longValue() / 1000;
                                    if (zzbxVar.zzj()) {
                                        longValue = this.zzd.longValue() / 1000;
                                    }
                                    Integer valueOf5 = Integer.valueOf(zzb);
                                    if (aVar7.containsKey(valueOf5)) {
                                        aVar7.put(valueOf5, Long.valueOf(longValue));
                                    }
                                    if (aVar8.containsKey(valueOf5)) {
                                        aVar8.put(valueOf5, Long.valueOf(longValue));
                                    }
                                }
                            }
                            this.zzc.put(Integer.valueOf(intValue2), new zzt(this, this.zza, zzdrVar3, bitSet, bitSet2, aVar7, aVar8, null));
                            map2 = map2;
                            str11 = str20;
                            map = map;
                            map3 = map6;
                            str10 = str21;
                        }
                    }
                    String str152 = str11;
                    String str162 = str10;
                    String str172 = str2;
                    zzs zzsVar2 = null;
                    if (!list.isEmpty()) {
                        zzu zzuVar2 = new zzu(this, zzsVar2);
                        a aVar9 = new a();
                        Iterator<com.google.android.gms.internal.measurement.zzdc> it8 = list.iterator();
                        while (it8.hasNext()) {
                            com.google.android.gms.internal.measurement.zzdc next2 = it8.next();
                            com.google.android.gms.internal.measurement.zzdc zza = zzuVar2.zza(this.zza, next2);
                            if (zza != null) {
                                zzai zzi5 = this.zzf.zzi();
                                String str22 = this.zza;
                                String zzd = zza.zzd();
                                zzao zzf = zzi5.zzf(str22, next2.zzd());
                                if (zzf == null) {
                                    zzi5.zzs.zzau().zze().zzc("Event aggregate wasn't created during raw event logging. appId, event", zzem.zzl(str22), zzi5.zzs.zzm().zzc(zzd));
                                    zzaoVar = new zzao(str22, next2.zzd(), 1L, 1L, 1L, next2.zzf(), 0L, null, null, null, null);
                                } else {
                                    zzaoVar = new zzao(zzf.zza, zzf.zzb, zzf.zzc + 1, zzf.zzd + 1, zzf.zze + 1, zzf.zzf, zzf.zzg, zzf.zzh, zzf.zzi, zzf.zzj, zzf.zzk);
                                }
                                this.zzf.zzi().zzh(zzaoVar);
                                long j10 = zzaoVar.zzc;
                                String zzd2 = zza.zzd();
                                Map map7 = (Map) aVar9.get(zzd2);
                                if (map7 == null) {
                                    zzai zzi6 = this.zzf.zzi();
                                    String str23 = this.zza;
                                    zzi6.zzZ();
                                    zzi6.zzg();
                                    Preconditions.checkNotEmpty(str23);
                                    Preconditions.checkNotEmpty(zzd2);
                                    a aVar10 = new a();
                                    SQLiteDatabase zze2 = zzi6.zze();
                                    zzuVar = zzuVar2;
                                    try {
                                        try {
                                            String[] strArr = new String[2];
                                            str7 = str172;
                                            try {
                                                strArr[0] = str7;
                                                strArr[1] = "data";
                                                it2 = it8;
                                                try {
                                                    cursor5 = zze2.query("event_filters", strArr, "app_id=? AND event_name=?", new String[]{str23, zzd2}, null, null, null);
                                                } catch (SQLiteException e18) {
                                                    e = e18;
                                                    str172 = str7;
                                                    str5 = str8;
                                                    str6 = str162;
                                                    cursor5 = null;
                                                    zzi6.zzs.zzau().zzb().zzc(str152, zzem.zzl(str23), e);
                                                    map7 = Collections.emptyMap();
                                                }
                                            } catch (SQLiteException e19) {
                                                e = e19;
                                                str172 = str7;
                                                it2 = it8;
                                                str5 = str8;
                                                str6 = str162;
                                                cursor5 = null;
                                                zzi6.zzs.zzau().zzb().zzc(str152, zzem.zzl(str23), e);
                                                map7 = Collections.emptyMap();
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            cursor4 = null;
                                        }
                                    } catch (SQLiteException e20) {
                                        e = e20;
                                    }
                                    try {
                                        try {
                                        } catch (SQLiteException e21) {
                                            e = e21;
                                            str172 = str7;
                                            str5 = str8;
                                        }
                                        if (cursor5.moveToFirst()) {
                                            str5 = str8;
                                            while (true) {
                                                try {
                                                    try {
                                                        com.google.android.gms.internal.measurement.zzbx zzaA3 = ((com.google.android.gms.internal.measurement.zzbw) zzkk.zzt(com.google.android.gms.internal.measurement.zzbx.zzn(), cursor5.getBlob(1))).zzaA();
                                                        Integer valueOf6 = Integer.valueOf(cursor5.getInt(0));
                                                        List list9 = (List) aVar10.get(valueOf6);
                                                        if (list9 == null) {
                                                            str172 = str7;
                                                            try {
                                                                list4 = new ArrayList();
                                                                aVar10.put(valueOf6, list4);
                                                            } catch (SQLiteException e22) {
                                                                e = e22;
                                                                str6 = str162;
                                                                zzi6.zzs.zzau().zzb().zzc(str152, zzem.zzl(str23), e);
                                                                map7 = Collections.emptyMap();
                                                            }
                                                        } else {
                                                            str172 = str7;
                                                            list4 = list9;
                                                        }
                                                        list4.add(zzaA3);
                                                        aVar = aVar10;
                                                        str6 = str162;
                                                    } catch (IOException e23) {
                                                        str172 = str7;
                                                        aVar = aVar10;
                                                        str6 = str162;
                                                        try {
                                                            zzi6.zzs.zzau().zzb().zzc(str6, zzem.zzl(str23), e23);
                                                        } catch (SQLiteException e24) {
                                                            e = e24;
                                                            zzi6.zzs.zzau().zzb().zzc(str152, zzem.zzl(str23), e);
                                                            map7 = Collections.emptyMap();
                                                        }
                                                    }
                                                    if (!cursor5.moveToNext()) {
                                                        break;
                                                    }
                                                    str162 = str6;
                                                    aVar10 = aVar;
                                                    str7 = str172;
                                                } catch (SQLiteException e25) {
                                                    e = e25;
                                                    str172 = str7;
                                                }
                                            }
                                            cursor5.close();
                                            map7 = aVar;
                                            aVar9.put(zzd2, map7);
                                        } else {
                                            str172 = str7;
                                            str5 = str8;
                                            str6 = str162;
                                            map7 = Collections.emptyMap();
                                            cursor5.close();
                                            aVar9.put(zzd2, map7);
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        cursor4 = cursor5;
                                        if (cursor4 != null) {
                                            cursor4.close();
                                        }
                                        throw th;
                                    }
                                } else {
                                    zzuVar = zzuVar2;
                                    it2 = it8;
                                    str5 = str8;
                                    str6 = str162;
                                }
                                Iterator it9 = map7.keySet().iterator();
                                while (it9.hasNext()) {
                                    int intValue3 = ((Integer) it9.next()).intValue();
                                    Set<Integer> set = this.zzb;
                                    Integer valueOf7 = Integer.valueOf(intValue3);
                                    if (set.contains(valueOf7)) {
                                        this.zzs.zzau().zzk().zzb("Skipping failed audience ID", valueOf7);
                                    } else {
                                        Iterator it10 = ((List) map7.get(valueOf7)).iterator();
                                        boolean z11 = true;
                                        while (true) {
                                            if (!it10.hasNext()) {
                                                map5 = map7;
                                                break;
                                            }
                                            com.google.android.gms.internal.measurement.zzbx zzbxVar2 = (com.google.android.gms.internal.measurement.zzbx) it10.next();
                                            zzv zzvVar = new zzv(this, this.zza, intValue3, zzbxVar2);
                                            map5 = map7;
                                            z11 = zzvVar.zzd(this.zzd, this.zze, zza, j10, zzaoVar, zzd(intValue3, zzbxVar2.zzb()));
                                            if (!z11) {
                                                this.zzb.add(Integer.valueOf(intValue3));
                                                break;
                                            }
                                            zzc(Integer.valueOf(intValue3)).zza(zzvVar);
                                            map7 = map5;
                                        }
                                        if (!z11) {
                                            this.zzb.add(Integer.valueOf(intValue3));
                                        }
                                        map7 = map5;
                                    }
                                }
                                it8 = it2;
                                str162 = str6;
                                zzuVar2 = zzuVar;
                                str8 = str5;
                            }
                        }
                    }
                    String str182 = str8;
                    if (!list2.isEmpty()) {
                        a aVar11 = new a();
                        for (com.google.android.gms.internal.measurement.zzdv zzdvVar : list2) {
                            String zzc = zzdvVar.zzc();
                            Map map8 = (Map) aVar11.get(zzc);
                            if (map8 == null) {
                                zzai zzi7 = this.zzf.zzi();
                                String str24 = this.zza;
                                zzi7.zzZ();
                                zzi7.zzg();
                                Preconditions.checkNotEmpty(str24);
                                Preconditions.checkNotEmpty(zzc);
                                a aVar12 = new a();
                                try {
                                    cursor7 = zzi7.zze().query("property_filters", new String[]{str172, "data"}, "app_id=? AND property_name=?", new String[]{str24, zzc}, null, null, null);
                                    try {
                                        try {
                                        } catch (Throwable th7) {
                                            th = th7;
                                            cursor6 = cursor7;
                                            if (cursor6 != null) {
                                                cursor6.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteException e26) {
                                        e = e26;
                                    }
                                } catch (SQLiteException e27) {
                                    e = e27;
                                    cursor7 = null;
                                } catch (Throwable th8) {
                                    th = th8;
                                    cursor6 = null;
                                }
                                if (cursor7.moveToFirst()) {
                                    do {
                                        try {
                                            zzaA = ((com.google.android.gms.internal.measurement.zzcf) zzkk.zzt(com.google.android.gms.internal.measurement.zzcg.zzi(), cursor7.getBlob(1))).zzaA();
                                        } catch (IOException e28) {
                                            zzi7.zzs.zzau().zzb().zzc("Failed to merge filter", zzem.zzl(str24), e28);
                                        }
                                        try {
                                            Integer valueOf8 = Integer.valueOf(cursor7.getInt(0));
                                            List list10 = (List) aVar12.get(valueOf8);
                                            if (list10 == null) {
                                                list10 = new ArrayList();
                                                aVar12.put(valueOf8, list10);
                                            }
                                            list10.add(zzaA);
                                        } catch (SQLiteException e29) {
                                            e = e29;
                                            zzi7.zzs.zzau().zzb().zzc(str152, zzem.zzl(str24), e);
                                            map8 = Collections.emptyMap();
                                        }
                                    } while (cursor7.moveToNext());
                                    cursor7.close();
                                    map8 = aVar12;
                                    aVar11.put(zzc, map8);
                                } else {
                                    map8 = Collections.emptyMap();
                                    cursor7.close();
                                    aVar11.put(zzc, map8);
                                }
                            }
                            Iterator it11 = map8.keySet().iterator();
                            while (true) {
                                if (it11.hasNext()) {
                                    int intValue4 = ((Integer) it11.next()).intValue();
                                    Set<Integer> set2 = this.zzb;
                                    Integer valueOf9 = Integer.valueOf(intValue4);
                                    if (set2.contains(valueOf9)) {
                                        this.zzs.zzau().zzk().zzb("Skipping failed audience ID", valueOf9);
                                        break;
                                    }
                                    Iterator it12 = ((List) map8.get(valueOf9)).iterator();
                                    boolean z12 = true;
                                    while (true) {
                                        if (!it12.hasNext()) {
                                            break;
                                        }
                                        zzcgVar = (com.google.android.gms.internal.measurement.zzcg) it12.next();
                                        if (Log.isLoggable(this.zzs.zzau().zzn(), 2)) {
                                            this.zzs.zzau().zzk().zzd("Evaluating filter. audience, filter, property", Integer.valueOf(intValue4), zzcgVar.zza() ? Integer.valueOf(zzcgVar.zzb()) : null, this.zzs.zzm().zze(zzcgVar.zzc()));
                                            this.zzs.zzau().zzk().zzb("Filter definition", this.zzf.zzm().zzj(zzcgVar));
                                        }
                                        if (!zzcgVar.zza() || zzcgVar.zzb() > 256) {
                                            break;
                                        }
                                        zzx zzxVar = new zzx(this, this.zza, intValue4, zzcgVar);
                                        z12 = zzxVar.zzd(this.zzd, this.zze, zzdvVar, zzd(intValue4, zzcgVar.zzb()));
                                        if (!z12) {
                                            this.zzb.add(Integer.valueOf(intValue4));
                                            break;
                                        }
                                        zzc(Integer.valueOf(intValue4)).zza(zzxVar);
                                    }
                                    this.zzs.zzau().zze().zzc("Invalid property filter ID. appId, id", zzem.zzl(this.zza), String.valueOf(zzcgVar.zza() ? Integer.valueOf(zzcgVar.zzb()) : null));
                                    this.zzb.add(Integer.valueOf(intValue4));
                                }
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Set<Integer> keySet2 = this.zzc.keySet();
                    keySet2.removeAll(this.zzb);
                    it3 = keySet2.iterator();
                    while (it3.hasNext()) {
                        int intValue5 = it3.next().intValue();
                        Map<Integer, zzt> map9 = this.zzc;
                        Integer valueOf10 = Integer.valueOf(intValue5);
                        zzt zztVar = map9.get(valueOf10);
                        Preconditions.checkNotNull(zztVar);
                        com.google.android.gms.internal.measurement.zzcy zzb2 = zztVar.zzb(intValue5);
                        arrayList2.add(zzb2);
                        zzai zzi8 = this.zzf.zzi();
                        String str25 = this.zza;
                        com.google.android.gms.internal.measurement.zzdr zzc2 = zzb2.zzc();
                        zzi8.zzZ();
                        zzi8.zzg();
                        Preconditions.checkNotEmpty(str25);
                        Preconditions.checkNotNull(zzc2);
                        byte[] zzbp = zzc2.zzbp();
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("app_id", str25);
                        String str26 = str172;
                        contentValues2.put(str26, valueOf10);
                        String str27 = str182;
                        contentValues2.put(str27, zzbp);
                        try {
                            try {
                                if (zzi8.zze().insertWithOnConflict("audience_filter_values", null, contentValues2, 5) == -1) {
                                    zzi8.zzs.zzau().zzb().zzb("Failed to insert filter results (got -1). appId", zzem.zzl(str25));
                                }
                            } catch (SQLiteException e30) {
                                e = e30;
                                zzi8.zzs.zzau().zzb().zzc("Error storing filter results. appId", zzem.zzl(str25), e);
                                str182 = str27;
                                str172 = str26;
                            }
                        } catch (SQLiteException e31) {
                            e = e31;
                        }
                        str182 = str27;
                        str172 = str26;
                    }
                    return arrayList2;
                }
                emptyMap = Collections.emptyMap();
                cursor9.close();
            }
            if (cursor2.moveToFirst()) {
            }
            if (!map2.isEmpty()) {
            }
            String str1522 = str11;
            String str1622 = str10;
            String str1722 = str2;
            zzs zzsVar22 = null;
            if (!list.isEmpty()) {
            }
            String str1822 = str8;
            if (!list2.isEmpty()) {
            }
            ArrayList arrayList22 = new ArrayList();
            Set<Integer> keySet22 = this.zzc.keySet();
            keySet22.removeAll(this.zzb);
            it3 = keySet22.iterator();
            while (it3.hasNext()) {
            }
            return arrayList22;
        } catch (Throwable th9) {
            th = th9;
            Cursor cursor10 = cursor2;
            if (cursor10 != null) {
                cursor10.close();
            }
            throw th;
        }
        map = emptyMap;
        zzai zzi32 = this.zzf.zzi();
        String str142 = this.zza;
        zzi32.zzZ();
        zzi32.zzg();
        Preconditions.checkNotEmpty(str142);
        cursor2 = zzi32.zze().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str142}, null, null, null);
    }
}
