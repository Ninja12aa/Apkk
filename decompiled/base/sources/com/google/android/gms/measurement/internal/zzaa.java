package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzoy;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@21.3.0 */
/* loaded from: classes.dex */
public final class zzaa extends zzku {
    private String zza;
    private Set zzb;
    private Map zzc;
    private Long zzd;
    private Long zze;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzaa(zzlh zzlhVar) {
        super(zzlhVar);
    }

    private final zzu zzd(Integer num) {
        if (this.zzc.containsKey(num)) {
            return (zzu) this.zzc.get(num);
        }
        zzu zzuVar = new zzu(this, this.zza, null);
        this.zzc.put(num, zzuVar);
        return zzuVar;
    }

    private final boolean zzf(int i, int i2) {
        zzu zzuVar = (zzu) this.zzc.get(Integer.valueOf(i));
        if (zzuVar == null) {
            return false;
        }
        return zzu.zzb(zzuVar).get(i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't wrap try/catch for region: R(25:1|(2:2|(2:4|(2:6|7)(1:519))(2:520|521))|8|(3:10|11|12)|16|(7:19|20|21|22|23|(19:(7:25|26|27|28|(1:30)(3:494|(1:496)(1:498)|497)|31|(1:34)(1:33))|35|36|37|38|39|40|(2:42|43)(3:450|(6:451|452|453|454|455|(1:458)(1:457))|459)|44|(5:279|(12:281|282|283|284|285|(6:433|294|295|(3:389|(6:392|(2:428|429)(2:396|(8:402|403|(4:406|(2:408|409)(1:411)|410|404)|412|413|(4:416|(3:418|419|420)(1:422)|421|414)|423|424)(4:398|399|400|401))|425|426|401|390)|431)|297|298)|(4:287|(1:289)|290|291)|294|295|(0)|297|298)(1:449)|299|(11:302|(3:306|(4:309|(5:311|312|(1:314)(1:318)|315|316)(1:319)|317|307)|320)|321|322|(3:326|(4:329|(3:334|335|336)|337|327)|340)|341|(3:343|(6:346|(2:348|(3:350|351|352))(1:355)|353|354|352|344)|356)|357|(3:366|(8:369|(1:371)|372|(1:374)|375|(2:377|378)(1:380)|379|367)|381)|382|300)|388)|46|47|(3:49|(4:52|(10:54|55|(1:57)(1:143)|58|(9:60|61|62|63|64|65|66|67|(4:69|(10:70|71|72|73|74|75|76|(1:78)|79|80)|83|84)(4:122|123|121|84))(1:142)|85|(4:88|(3:106|107|108)(6:90|91|(2:92|(2:94|(1:96)(2:97|98))(2:104|105))|(1:100)|101|102)|103|86)|109|110|111)(1:144)|112|50)|145)|146|(3:148|(6:151|(6:153|154|155|156|157|(3:(9:159|160|161|162|163|(3:165|166|167)(1:228)|168|169|(1:172)(1:171))|173|174)(4:235|236|224|174))(1:252)|175|(2:176|(2:178|(3:215|216|217)(6:180|(2:181|(4:183|(4:185|(1:187)(1:211)|188|189)(1:212)|190|(1:1)(2:194|(1:196)(2:197|198)))(2:213|214))|(2:203|202)|200|201|202))(0))|218|149)|253)|254|(10:257|258|259|260|261|262|264|(3:266|267|268)(1:270)|269|255)|277|278)|503)|518|36|37|38|39|40|(0)(0)|44|(0)|46|47|(0)|146|(0)|254|(1:255)|277|278|(5:(0)|(0)|(0)|(0)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x072d, code lost:
    
        if (r5 != null) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x09b9, code lost:
    
        r0 = r39.zzt.zzaA().zzk();
        r2 = com.google.android.gms.measurement.internal.zzet.zzn(r39.zza);
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x09cd, code lost:
    
        if (r12.zzj() == false) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x09cf, code lost:
    
        r7 = java.lang.Integer.valueOf(r12.zza());
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x09d9, code lost:
    
        r0.zzc("Invalid property filter ID. appId, id", r2, java.lang.String.valueOf(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x09d8, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x08c6, code lost:
    
        if (r13 != null) goto L352;
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:0x02e7, code lost:
    
        if (r6 == null) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:485:0x01b5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:486:0x01b6, code lost:
    
        r17 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:487:0x01b8, code lost:
    
        r18 = "data";
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x0226, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:490:0x0227, code lost:
    
        r17 = r2;
        r18 = "data";
        r19 = "audience_id";
     */
    /* JADX WARN: Code restructure failed: missing block: B:491:0x0231, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x0224, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:493:0x022e, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:507:0x016a, code lost:
    
        if (r5 == null) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x07d2  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0a0e  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01a4 A[Catch: all -> 0x01b2, SQLiteException -> 0x01b5, TRY_LEAVE, TryCatch #15 {all -> 0x01b2, blocks: (B:40:0x019e, B:42:0x01a4, B:450:0x01be, B:451:0x01c3, B:453:0x01cd, B:454:0x01dd, B:455:0x0209, B:468:0x01ec, B:473:0x01fc, B:476:0x0202, B:462:0x0232), top: B:39:0x019e }] */
    /* JADX WARN: Removed duplicated region for block: B:443:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x01be A[Catch: all -> 0x01b2, SQLiteException -> 0x01b5, TRY_ENTER, TryCatch #15 {all -> 0x01b2, blocks: (B:40:0x019e, B:42:0x01a4, B:450:0x01be, B:451:0x01c3, B:453:0x01cd, B:454:0x01dd, B:455:0x0209, B:468:0x01ec, B:473:0x01fc, B:476:0x0202, B:462:0x0232), top: B:39:0x019e }] */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x016f  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v49, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v50, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List zza(String str, List list, List list2, Long l, Long l2) {
        int i;
        int i2;
        boolean z;
        Cursor cursor;
        Map map;
        boolean z2;
        String str2;
        String str3;
        Cursor cursor2;
        ?? r11;
        HashSet<Integer> hashSet;
        ArrayMap arrayMap;
        List list3;
        boolean z3;
        ?? r5;
        Cursor cursor3;
        Map map2;
        HashSet hashSet2;
        Iterator it;
        Iterator it2;
        Map map3;
        String str4;
        Cursor cursor4;
        String str5;
        Cursor cursor5;
        List list4;
        Iterator it3;
        zzaq zzaqVar;
        zzw zzwVar;
        zzaq zzaqVar2;
        long j;
        Map map4;
        Cursor cursor6;
        Cursor cursor7;
        Cursor cursor8;
        List list5;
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
            i = 0;
            i2 = 1;
            if (!it4.hasNext()) {
                z = false;
                break;
            }
            if ("_s".equals(((com.google.android.gms.internal.measurement.zzft) it4.next()).zzh())) {
                z = true;
                break;
            }
        }
        zzoy.zzc();
        boolean zzs = this.zzt.zzf().zzs(this.zza, zzeg.zzY);
        zzoy.zzc();
        boolean zzs2 = this.zzt.zzf().zzs(this.zza, zzeg.zzX);
        if (z) {
            zzak zzh = this.zzf.zzh();
            String str6 = this.zza;
            zzh.zzW();
            zzh.zzg();
            Preconditions.checkNotEmpty(str6);
            ContentValues contentValues = new ContentValues();
            contentValues.put("current_session_count", (Integer) 0);
            try {
                ?? zzh2 = zzh.zzh();
                zzh2.update("events", contentValues, "app_id = ?", new String[]{str6});
                cursor = zzh2;
            } catch (SQLiteException e) {
                zzh.zzt.zzaA().zzd().zzc("Error resetting session-scoped event counts. appId", zzet.zzn(str6), e);
                cursor = "Error resetting session-scoped event counts. appId";
            }
        }
        Map map5 = Collections.EMPTY_MAP;
        String str7 = "data";
        String str8 = "audience_id";
        try {
            if (zzs2 && zzs) {
                zzak zzh3 = this.zzf.zzh();
                String str9 = this.zza;
                Preconditions.checkNotEmpty(str9);
                ArrayMap arrayMap2 = new ArrayMap();
                try {
                    try {
                        cursor8 = zzh3.zzh().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str9}, null, null, null);
                        try {
                        } catch (SQLiteException e2) {
                            e = e2;
                            zzh3.zzt.zzaA().zzd().zzc("Database error querying filters. appId", zzet.zzn(str9), e);
                            map5 = Collections.EMPTY_MAP;
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor7 = cursor;
                        if (cursor7 != null) {
                            cursor7.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    cursor8 = null;
                } catch (Throwable th2) {
                    th = th2;
                    cursor7 = null;
                    if (cursor7 != null) {
                    }
                    throw th;
                }
                if (cursor8.moveToFirst()) {
                    while (true) {
                        try {
                            com.google.android.gms.internal.measurement.zzek zzekVar = (com.google.android.gms.internal.measurement.zzek) ((com.google.android.gms.internal.measurement.zzej) zzlj.zzm(com.google.android.gms.internal.measurement.zzek.zzc(), cursor8.getBlob(i2))).zzaD();
                            if (zzekVar.zzo()) {
                                Integer valueOf = Integer.valueOf(cursor8.getInt(i));
                                List list6 = (List) arrayMap2.get(valueOf);
                                if (list6 == null) {
                                    list5 = new ArrayList();
                                    arrayMap2.put(valueOf, list5);
                                } else {
                                    list5 = list6;
                                }
                                list5.add(zzekVar);
                            }
                        } catch (IOException e4) {
                            zzh3.zzt.zzaA().zzd().zzc("Failed to merge filter. appId", zzet.zzn(str9), e4);
                        }
                        if (!cursor8.moveToNext()) {
                            break;
                        }
                        i = 0;
                        i2 = 1;
                    }
                    cursor8.close();
                    map = arrayMap2;
                    zzak zzh4 = this.zzf.zzh();
                    String str10 = this.zza;
                    zzh4.zzW();
                    zzh4.zzg();
                    Preconditions.checkNotEmpty(str10);
                    cursor2 = zzh4.zzh().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str10}, null, null, null);
                    if (cursor2.moveToFirst()) {
                        Map map6 = Collections.EMPTY_MAP;
                        cursor2.close();
                        r11 = map6;
                        z2 = z;
                        str2 = "data";
                        str3 = "audience_id";
                    } else {
                        ArrayMap arrayMap3 = new ArrayMap();
                        while (true) {
                            int i3 = cursor2.getInt(0);
                            try {
                                arrayMap3.put(Integer.valueOf(i3), (com.google.android.gms.internal.measurement.zzgi) ((com.google.android.gms.internal.measurement.zzgh) zzlj.zzm(com.google.android.gms.internal.measurement.zzgi.zze(), cursor2.getBlob(1))).zzaD());
                                z2 = z;
                                str2 = str7;
                                str3 = str8;
                            } catch (IOException e5) {
                                z2 = z;
                                str2 = str7;
                                try {
                                    str3 = str8;
                                    try {
                                        zzh4.zzt.zzaA().zzd().zzd("Failed to merge filter results. appId, audienceId, error", zzet.zzn(str10), Integer.valueOf(i3), e5);
                                    } catch (SQLiteException e6) {
                                        e = e6;
                                        zzh4.zzt.zzaA().zzd().zzc("Database error querying filter results. appId", zzet.zzn(str10), e);
                                        Map map7 = Collections.EMPTY_MAP;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                        r11 = map7;
                                        if (!r11.isEmpty()) {
                                        }
                                        String str11 = str2;
                                        String str12 = str3;
                                        String str13 = "Skipping failed audience ID";
                                        if (!list.isEmpty()) {
                                        }
                                        if (!list2.isEmpty()) {
                                        }
                                        ArrayList arrayList = new ArrayList();
                                        Set<Integer> keySet = this.zzc.keySet();
                                        keySet.removeAll(this.zzb);
                                        while (r3.hasNext()) {
                                        }
                                        return arrayList;
                                    }
                                } catch (SQLiteException e7) {
                                    e = e7;
                                    str3 = str8;
                                    zzh4.zzt.zzaA().zzd().zzc("Database error querying filter results. appId", zzet.zzn(str10), e);
                                    Map map72 = Collections.EMPTY_MAP;
                                    if (cursor2 != null) {
                                    }
                                    r11 = map72;
                                    if (!r11.isEmpty()) {
                                    }
                                    String str112 = str2;
                                    String str122 = str3;
                                    String str132 = "Skipping failed audience ID";
                                    if (!list.isEmpty()) {
                                    }
                                    if (!list2.isEmpty()) {
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    Set<Integer> keySet2 = this.zzc.keySet();
                                    keySet2.removeAll(this.zzb);
                                    while (r3.hasNext()) {
                                    }
                                    return arrayList2;
                                }
                            }
                            if (!cursor2.moveToNext()) {
                                break;
                            }
                            z = z2;
                            str7 = str2;
                            str8 = str3;
                        }
                        cursor2.close();
                        r11 = arrayMap3;
                    }
                    if (!r11.isEmpty()) {
                        HashSet hashSet3 = new HashSet(r11.keySet());
                        if (z2) {
                            String str14 = this.zza;
                            zzak zzh5 = this.zzf.zzh();
                            String str15 = this.zza;
                            zzh5.zzW();
                            zzh5.zzg();
                            Preconditions.checkNotEmpty(str15);
                            Map arrayMap4 = new ArrayMap();
                            SQLiteDatabase zzh6 = zzh5.zzh();
                            try {
                                try {
                                    cursor3 = zzh6.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str15, str15});
                                    try {
                                    } catch (SQLiteException e8) {
                                        e = e8;
                                        zzh5.zzt.zzaA().zzd().zzc("Database error querying scoped filters. appId", zzet.zzn(str15), e);
                                        arrayMap4 = Collections.EMPTY_MAP;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    r5 = zzh6;
                                    if (r5 != 0) {
                                        r5.close();
                                    }
                                    throw th;
                                }
                            } catch (SQLiteException e9) {
                                e = e9;
                                cursor3 = null;
                            } catch (Throwable th4) {
                                th = th4;
                                r5 = 0;
                                if (r5 != 0) {
                                }
                                throw th;
                            }
                            if (!cursor3.moveToFirst()) {
                                arrayMap4 = Collections.EMPTY_MAP;
                                cursor3.close();
                                Preconditions.checkNotEmpty(str14);
                                Preconditions.checkNotNull(r11);
                                ArrayMap arrayMap5 = new ArrayMap();
                                if (!r11.isEmpty()) {
                                    Iterator it5 = r11.keySet().iterator();
                                    while (it5.hasNext()) {
                                        Integer num = (Integer) it5.next();
                                        num.intValue();
                                        com.google.android.gms.internal.measurement.zzgi zzgiVar = (com.google.android.gms.internal.measurement.zzgi) r11.get(num);
                                        List list7 = (List) arrayMap4.get(num);
                                        if (list7 == null || list7.isEmpty()) {
                                            map2 = arrayMap4;
                                            hashSet2 = hashSet3;
                                            it = it5;
                                            arrayMap5.put(num, zzgiVar);
                                        } else {
                                            map2 = arrayMap4;
                                            List zzr = this.zzf.zzu().zzr(zzgiVar.zzi(), list7);
                                            if (zzr.isEmpty()) {
                                                arrayMap4 = map2;
                                            } else {
                                                com.google.android.gms.internal.measurement.zzgh zzghVar = (com.google.android.gms.internal.measurement.zzgh) zzgiVar.zzbB();
                                                zzghVar.zzf();
                                                zzghVar.zzb(zzr);
                                                hashSet2 = hashSet3;
                                                List zzr2 = this.zzf.zzu().zzr(zzgiVar.zzk(), list7);
                                                zzghVar.zzh();
                                                zzghVar.zzd(zzr2);
                                                ArrayList arrayList3 = new ArrayList();
                                                Iterator it6 = zzgiVar.zzh().iterator();
                                                while (it6.hasNext()) {
                                                    Iterator it7 = it6;
                                                    com.google.android.gms.internal.measurement.zzfr zzfrVar = (com.google.android.gms.internal.measurement.zzfr) it6.next();
                                                    Iterator it8 = it5;
                                                    if (!list7.contains(Integer.valueOf(zzfrVar.zza()))) {
                                                        arrayList3.add(zzfrVar);
                                                    }
                                                    it6 = it7;
                                                    it5 = it8;
                                                }
                                                it = it5;
                                                zzghVar.zze();
                                                zzghVar.zza(arrayList3);
                                                ArrayList arrayList4 = new ArrayList();
                                                for (com.google.android.gms.internal.measurement.zzgk zzgkVar : zzgiVar.zzj()) {
                                                    if (!list7.contains(Integer.valueOf(zzgkVar.zzb()))) {
                                                        arrayList4.add(zzgkVar);
                                                    }
                                                }
                                                zzghVar.zzg();
                                                zzghVar.zzc(arrayList4);
                                                arrayMap5.put(num, (com.google.android.gms.internal.measurement.zzgi) zzghVar.zzaD());
                                            }
                                        }
                                        arrayMap4 = map2;
                                        hashSet3 = hashSet2;
                                        it5 = it;
                                    }
                                }
                                hashSet = hashSet3;
                                arrayMap = arrayMap5;
                            }
                            do {
                                Integer valueOf2 = Integer.valueOf(cursor3.getInt(0));
                                List list8 = (List) arrayMap4.get(valueOf2);
                                if (list8 == null) {
                                    list8 = new ArrayList();
                                    arrayMap4.put(valueOf2, list8);
                                }
                                list8.add(Integer.valueOf(cursor3.getInt(1)));
                            } while (cursor3.moveToNext());
                            cursor3.close();
                            Preconditions.checkNotEmpty(str14);
                            Preconditions.checkNotNull(r11);
                            ArrayMap arrayMap52 = new ArrayMap();
                            if (!r11.isEmpty()) {
                            }
                            hashSet = hashSet3;
                            arrayMap = arrayMap52;
                        } else {
                            hashSet = hashSet3;
                            arrayMap = r11;
                        }
                        Map map8 = r11;
                        for (Integer num2 : hashSet) {
                            num2.intValue();
                            com.google.android.gms.internal.measurement.zzgi zzgiVar2 = (com.google.android.gms.internal.measurement.zzgi) arrayMap.get(num2);
                            BitSet bitSet = new BitSet();
                            BitSet bitSet2 = new BitSet();
                            ArrayMap arrayMap6 = new ArrayMap();
                            if (zzgiVar2 != null && zzgiVar2.zza() != 0) {
                                for (com.google.android.gms.internal.measurement.zzfr zzfrVar2 : zzgiVar2.zzh()) {
                                    if (zzfrVar2.zzh()) {
                                        ArrayMap arrayMap7 = arrayMap;
                                        arrayMap6.put(Integer.valueOf(zzfrVar2.zza()), zzfrVar2.zzg() ? Long.valueOf(zzfrVar2.zzb()) : null);
                                        arrayMap = arrayMap7;
                                    }
                                }
                            }
                            ArrayMap arrayMap8 = arrayMap;
                            ArrayMap arrayMap9 = new ArrayMap();
                            if (zzgiVar2 != null && zzgiVar2.zzc() != 0) {
                                Iterator it9 = zzgiVar2.zzj().iterator();
                                while (it9.hasNext()) {
                                    com.google.android.gms.internal.measurement.zzgk zzgkVar2 = (com.google.android.gms.internal.measurement.zzgk) it9.next();
                                    if (zzgkVar2.zzi() && zzgkVar2.zza() > 0) {
                                        arrayMap9.put(Integer.valueOf(zzgkVar2.zzb()), Long.valueOf(zzgkVar2.zzc(zzgkVar2.zza() - 1)));
                                        it9 = it9;
                                        zzgiVar2 = zzgiVar2;
                                    }
                                }
                            }
                            com.google.android.gms.internal.measurement.zzgi zzgiVar3 = zzgiVar2;
                            if (zzgiVar3 != null) {
                                int i4 = 0;
                                while (i4 < zzgiVar3.zzd() * 64) {
                                    if (zzlj.zzw(zzgiVar3.zzk(), i4)) {
                                        z3 = zzs;
                                        this.zzt.zzaA().zzj().zzc("Filter already evaluated. audience ID, filter ID", num2, Integer.valueOf(i4));
                                        bitSet2.set(i4);
                                        if (zzlj.zzw(zzgiVar3.zzi(), i4)) {
                                            bitSet.set(i4);
                                            i4++;
                                            zzs = z3;
                                        }
                                    } else {
                                        z3 = zzs;
                                    }
                                    arrayMap6.remove(Integer.valueOf(i4));
                                    i4++;
                                    zzs = z3;
                                }
                            }
                            boolean z4 = zzs;
                            com.google.android.gms.internal.measurement.zzgi zzgiVar4 = (com.google.android.gms.internal.measurement.zzgi) map8.get(num2);
                            if (zzs2 && z4 && (list3 = (List) map.get(num2)) != null && this.zze != null && this.zzd != null) {
                                Iterator it10 = list3.iterator();
                                while (it10.hasNext()) {
                                    com.google.android.gms.internal.measurement.zzek zzekVar2 = (com.google.android.gms.internal.measurement.zzek) it10.next();
                                    int zzb = zzekVar2.zzb();
                                    Iterator it11 = it10;
                                    long longValue = this.zze.longValue() / 1000;
                                    if (zzekVar2.zzm()) {
                                        longValue = this.zzd.longValue() / 1000;
                                    }
                                    Integer valueOf3 = Integer.valueOf(zzb);
                                    if (arrayMap6.containsKey(valueOf3)) {
                                        arrayMap6.put(valueOf3, Long.valueOf(longValue));
                                    }
                                    if (arrayMap9.containsKey(valueOf3)) {
                                        arrayMap9.put(valueOf3, Long.valueOf(longValue));
                                    }
                                    it10 = it11;
                                }
                            }
                            this.zzc.put(num2, new zzu(this, this.zza, zzgiVar4, bitSet, bitSet2, arrayMap6, arrayMap9, null));
                            str2 = str2;
                            map = map;
                            str3 = str3;
                            map8 = map8;
                            zzs = z4;
                            arrayMap = arrayMap8;
                        }
                    }
                    String str1122 = str2;
                    String str1222 = str3;
                    String str1322 = "Skipping failed audience ID";
                    if (!list.isEmpty()) {
                        zzw zzwVar2 = new zzw(this, null);
                        ArrayMap arrayMap10 = new ArrayMap();
                        Iterator it12 = list.iterator();
                        while (it12.hasNext()) {
                            com.google.android.gms.internal.measurement.zzft zzftVar = (com.google.android.gms.internal.measurement.zzft) it12.next();
                            com.google.android.gms.internal.measurement.zzft zza = zzwVar2.zza(this.zza, zzftVar);
                            if (zza != null) {
                                zzak zzh7 = this.zzf.zzh();
                                String str16 = this.zza;
                                String zzh8 = zza.zzh();
                                zzaq zzn = zzh7.zzn(str16, zzftVar.zzh());
                                if (zzn == null) {
                                    zzh7.zzt.zzaA().zzk().zzc("Event aggregate wasn't created during raw event logging. appId, event", zzet.zzn(str16), zzh7.zzt.zzj().zzd(zzh8));
                                    it3 = it12;
                                    zzaqVar = new zzaq(str16, zzftVar.zzh(), 1L, 1L, 1L, zzftVar.zzd(), 0L, null, null, null, null);
                                } else {
                                    it3 = it12;
                                    zzaqVar = new zzaq(zzn.zza, zzn.zzb, zzn.zzc + 1, zzn.zzd + 1, zzn.zze + 1, zzn.zzf, zzn.zzg, zzn.zzh, zzn.zzi, zzn.zzj, zzn.zzk);
                                }
                                this.zzf.zzh().zzE(zzaqVar);
                                long j2 = zzaqVar.zzc;
                                String zzh9 = zza.zzh();
                                Map map9 = (Map) arrayMap10.get(zzh9);
                                if (map9 == null) {
                                    zzak zzh10 = this.zzf.zzh();
                                    String str17 = this.zza;
                                    zzh10.zzW();
                                    zzh10.zzg();
                                    Preconditions.checkNotEmpty(str17);
                                    Preconditions.checkNotEmpty(zzh9);
                                    zzwVar = zzwVar2;
                                    ArrayMap arrayMap11 = new ArrayMap();
                                    try {
                                        try {
                                            zzaqVar2 = zzaqVar;
                                        } catch (SQLiteException e10) {
                                            e = e10;
                                            zzaqVar2 = zzaqVar;
                                        }
                                        try {
                                            cursor6 = zzh10.zzh().query("event_filters", new String[]{str1222, str1122}, "app_id=? AND event_name=?", new String[]{str17, zzh9}, null, null, null);
                                        } catch (SQLiteException e11) {
                                            e = e11;
                                            j = j2;
                                            cursor6 = null;
                                            zzh10.zzt.zzaA().zzd().zzc("Database error querying filters. appId", zzet.zzn(str17), e);
                                            map9 = Collections.EMPTY_MAP;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        cursor6 = null;
                                    }
                                    try {
                                        try {
                                        } catch (SQLiteException e12) {
                                            e = e12;
                                            j = j2;
                                        }
                                        if (cursor6.moveToFirst()) {
                                            j = j2;
                                            do {
                                                try {
                                                    try {
                                                        com.google.android.gms.internal.measurement.zzek zzekVar3 = (com.google.android.gms.internal.measurement.zzek) ((com.google.android.gms.internal.measurement.zzej) zzlj.zzm(com.google.android.gms.internal.measurement.zzek.zzc(), cursor6.getBlob(1))).zzaD();
                                                        Integer valueOf4 = Integer.valueOf(cursor6.getInt(0));
                                                        List list9 = (List) arrayMap11.get(valueOf4);
                                                        if (list9 == null) {
                                                            list9 = new ArrayList();
                                                            arrayMap11.put(valueOf4, list9);
                                                        }
                                                        list9.add(zzekVar3);
                                                    } catch (IOException e13) {
                                                        zzh10.zzt.zzaA().zzd().zzc("Failed to merge filter. appId", zzet.zzn(str17), e13);
                                                    }
                                                } catch (SQLiteException e14) {
                                                    e = e14;
                                                    zzh10.zzt.zzaA().zzd().zzc("Database error querying filters. appId", zzet.zzn(str17), e);
                                                    map9 = Collections.EMPTY_MAP;
                                                }
                                            } while (cursor6.moveToNext());
                                            cursor6.close();
                                            map9 = arrayMap11;
                                            arrayMap10.put(zzh9, map9);
                                        } else {
                                            j = j2;
                                            map9 = Collections.EMPTY_MAP;
                                            cursor6.close();
                                            arrayMap10.put(zzh9, map9);
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        if (cursor6 != null) {
                                            cursor6.close();
                                        }
                                        throw th;
                                    }
                                } else {
                                    zzwVar = zzwVar2;
                                    zzaqVar2 = zzaqVar;
                                    j = j2;
                                }
                                for (Integer num3 : map9.keySet()) {
                                    int intValue = num3.intValue();
                                    if (this.zzb.contains(num3)) {
                                        this.zzt.zzaA().zzj().zzb("Skipping failed audience ID", num3);
                                    } else {
                                        Iterator it13 = ((List) map9.get(num3)).iterator();
                                        boolean z5 = true;
                                        while (true) {
                                            if (!it13.hasNext()) {
                                                map4 = map9;
                                                break;
                                            }
                                            com.google.android.gms.internal.measurement.zzek zzekVar4 = (com.google.android.gms.internal.measurement.zzek) it13.next();
                                            zzx zzxVar = new zzx(this, this.zza, intValue, zzekVar4);
                                            map4 = map9;
                                            z5 = zzxVar.zzd(this.zzd, this.zze, zza, j, zzaqVar2, zzf(intValue, zzekVar4.zzb()));
                                            if (!z5) {
                                                this.zzb.add(num3);
                                                break;
                                            }
                                            zzd(num3).zzc(zzxVar);
                                            map9 = map4;
                                        }
                                        if (!z5) {
                                            this.zzb.add(num3);
                                        }
                                        map9 = map4;
                                    }
                                }
                                it12 = it3;
                                zzwVar2 = zzwVar;
                            }
                        }
                    }
                    if (!list2.isEmpty()) {
                        ArrayMap arrayMap12 = new ArrayMap();
                        Iterator it14 = list2.iterator();
                        while (it14.hasNext()) {
                            com.google.android.gms.internal.measurement.zzgm zzgmVar = (com.google.android.gms.internal.measurement.zzgm) it14.next();
                            String zzf = zzgmVar.zzf();
                            Map map10 = (Map) arrayMap12.get(zzf);
                            if (map10 == null) {
                                zzak zzh11 = this.zzf.zzh();
                                String str18 = this.zza;
                                zzh11.zzW();
                                zzh11.zzg();
                                Preconditions.checkNotEmpty(str18);
                                Preconditions.checkNotEmpty(zzf);
                                ArrayMap arrayMap13 = new ArrayMap();
                                try {
                                    cursor5 = zzh11.zzh().query("property_filters", new String[]{str1222, str1122}, "app_id=? AND property_name=?", new String[]{str18, zzf}, null, null, null);
                                    try {
                                        try {
                                        } catch (SQLiteException e15) {
                                            e = e15;
                                            it2 = it14;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        cursor4 = cursor5;
                                        if (cursor4 != null) {
                                            cursor4.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteException e16) {
                                    e = e16;
                                    it2 = it14;
                                    str5 = str18;
                                    cursor5 = null;
                                } catch (Throwable th8) {
                                    th = th8;
                                    cursor4 = null;
                                }
                                if (cursor5.moveToFirst()) {
                                    while (true) {
                                        try {
                                            com.google.android.gms.internal.measurement.zzet zzetVar = (com.google.android.gms.internal.measurement.zzet) ((com.google.android.gms.internal.measurement.zzes) zzlj.zzm(com.google.android.gms.internal.measurement.zzet.zzc(), cursor5.getBlob(1))).zzaD();
                                            Integer valueOf5 = Integer.valueOf(cursor5.getInt(0));
                                            List list10 = (List) arrayMap13.get(valueOf5);
                                            if (list10 == null) {
                                                it2 = it14;
                                                try {
                                                    list4 = new ArrayList();
                                                    arrayMap13.put(valueOf5, list4);
                                                } catch (SQLiteException e17) {
                                                    e = e17;
                                                    str5 = str18;
                                                    zzh11.zzt.zzaA().zzd().zzc("Database error querying filters. appId", zzet.zzn(str5), e);
                                                    map10 = Collections.EMPTY_MAP;
                                                }
                                            } else {
                                                it2 = it14;
                                                list4 = list10;
                                            }
                                            list4.add(zzetVar);
                                            str5 = str18;
                                        } catch (IOException e18) {
                                            it2 = it14;
                                            str5 = str18;
                                            try {
                                                zzh11.zzt.zzaA().zzd().zzc("Failed to merge filter", zzet.zzn(str5), e18);
                                            } catch (SQLiteException e19) {
                                                e = e19;
                                                zzh11.zzt.zzaA().zzd().zzc("Database error querying filters. appId", zzet.zzn(str5), e);
                                                map10 = Collections.EMPTY_MAP;
                                            }
                                        }
                                        if (!cursor5.moveToNext()) {
                                            break;
                                        }
                                        it14 = it2;
                                        str18 = str5;
                                    }
                                    cursor5.close();
                                    map10 = arrayMap13;
                                    arrayMap12.put(zzf, map10);
                                } else {
                                    it2 = it14;
                                    map10 = Collections.EMPTY_MAP;
                                    cursor5.close();
                                    arrayMap12.put(zzf, map10);
                                }
                            } else {
                                it2 = it14;
                            }
                            Iterator it15 = map10.keySet().iterator();
                            while (true) {
                                if (it15.hasNext()) {
                                    Integer num4 = (Integer) it15.next();
                                    int intValue2 = num4.intValue();
                                    if (this.zzb.contains(num4)) {
                                        this.zzt.zzaA().zzj().zzb(str1322, num4);
                                        break;
                                    }
                                    Iterator it16 = ((List) map10.get(num4)).iterator();
                                    boolean z6 = true;
                                    while (true) {
                                        if (!it16.hasNext()) {
                                            map3 = map10;
                                            str4 = str1322;
                                            break;
                                        }
                                        com.google.android.gms.internal.measurement.zzet zzetVar2 = (com.google.android.gms.internal.measurement.zzet) it16.next();
                                        if (Log.isLoggable(this.zzt.zzaA().zzr(), 2)) {
                                            map3 = map10;
                                            str4 = str1322;
                                            this.zzt.zzaA().zzj().zzd("Evaluating filter. audience, filter, property", num4, zzetVar2.zzj() ? Integer.valueOf(zzetVar2.zza()) : null, this.zzt.zzj().zzf(zzetVar2.zze()));
                                            this.zzt.zzaA().zzj().zzb("Filter definition", this.zzf.zzu().zzq(zzetVar2));
                                        } else {
                                            map3 = map10;
                                            str4 = str1322;
                                        }
                                        if (!zzetVar2.zzj() || zzetVar2.zza() > 256) {
                                            break;
                                        }
                                        zzz zzzVar = new zzz(this, this.zza, intValue2, zzetVar2);
                                        z6 = zzzVar.zzd(this.zzd, this.zze, zzgmVar, zzf(intValue2, zzetVar2.zza()));
                                        if (!z6) {
                                            this.zzb.add(num4);
                                            break;
                                        }
                                        zzd(num4).zzc(zzzVar);
                                        map10 = map3;
                                        str1322 = str4;
                                    }
                                    if (z6) {
                                        map10 = map3;
                                        str1322 = str4;
                                    }
                                    this.zzb.add(num4);
                                    map10 = map3;
                                    str1322 = str4;
                                }
                            }
                            it14 = it2;
                        }
                    }
                    ArrayList arrayList22 = new ArrayList();
                    Set<Integer> keySet22 = this.zzc.keySet();
                    keySet22.removeAll(this.zzb);
                    for (Integer num5 : keySet22) {
                        int intValue3 = num5.intValue();
                        zzu zzuVar = (zzu) this.zzc.get(num5);
                        Preconditions.checkNotNull(zzuVar);
                        com.google.android.gms.internal.measurement.zzfp zza2 = zzuVar.zza(intValue3);
                        arrayList22.add(zza2);
                        zzak zzh12 = this.zzf.zzh();
                        String str19 = this.zza;
                        com.google.android.gms.internal.measurement.zzgi zzd = zza2.zzd();
                        zzh12.zzW();
                        zzh12.zzg();
                        Preconditions.checkNotEmpty(str19);
                        Preconditions.checkNotNull(zzd);
                        byte[] zzbx = zzd.zzbx();
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("app_id", str19);
                        contentValues2.put(str1222, num5);
                        contentValues2.put("current_results", zzbx);
                        try {
                            try {
                                if (zzh12.zzh().insertWithOnConflict("audience_filter_values", null, contentValues2, 5) == -1) {
                                    zzh12.zzt.zzaA().zzd().zzb("Failed to insert filter results (got -1). appId", zzet.zzn(str19));
                                }
                            } catch (SQLiteException e20) {
                                e = e20;
                                zzh12.zzt.zzaA().zzd().zzc("Error storing filter results. appId", zzet.zzn(str19), e);
                            }
                        } catch (SQLiteException e21) {
                            e = e21;
                        }
                    }
                    return arrayList22;
                }
                cursor8.close();
            }
            if (cursor2.moveToFirst()) {
            }
            if (!r11.isEmpty()) {
            }
            String str11222 = str2;
            String str12222 = str3;
            String str13222 = "Skipping failed audience ID";
            if (!list.isEmpty()) {
            }
            if (!list2.isEmpty()) {
            }
            ArrayList arrayList222 = new ArrayList();
            Set<Integer> keySet222 = this.zzc.keySet();
            keySet222.removeAll(this.zzb);
            while (r3.hasNext()) {
            }
            return arrayList222;
        } catch (Throwable th9) {
            th = th9;
            Cursor cursor9 = cursor2;
            if (cursor9 != null) {
                cursor9.close();
            }
            throw th;
        }
        map = map5;
        zzak zzh42 = this.zzf.zzh();
        String str102 = this.zza;
        zzh42.zzW();
        zzh42.zzg();
        Preconditions.checkNotEmpty(str102);
        cursor2 = zzh42.zzh().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str102}, null, null, null);
    }

    @Override // com.google.android.gms.measurement.internal.zzku
    protected final boolean zzb() {
        return false;
    }
}
