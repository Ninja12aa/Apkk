package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.google.android.gms.internal.measurement.zzej;
import com.google.android.gms.internal.measurement.zzer;
import com.google.android.gms.internal.measurement.zzes;
import com.google.android.gms.internal.measurement.zzfo;
import com.google.android.gms.internal.measurement.zzfq;
import com.google.android.gms.internal.measurement.zzfs;
import com.google.android.gms.internal.measurement.zzgg;
import com.google.android.gms.internal.measurement.zzgh;
import com.google.android.gms.internal.measurement.zzgj;
import com.google.android.gms.internal.measurement.zzgl;
import com.google.android.gms.internal.measurement.zzny;
import com.google.android.gms.internal.measurement.zzob;
import com.onesignal.outcomes.OSOutcomeConstants;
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
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b extends i9 {

    /* renamed from: d, reason: collision with root package name */
    private String f8054d;

    /* renamed from: e, reason: collision with root package name */
    private Set f8055e;

    /* renamed from: f, reason: collision with root package name */
    private Map f8056f;

    /* renamed from: g, reason: collision with root package name */
    private Long f8057g;

    /* renamed from: h, reason: collision with root package name */
    private Long f8058h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(u9 u9Var) {
        super(u9Var);
    }

    private final ja n(Integer num) {
        if (this.f8056f.containsKey(num)) {
            return (ja) this.f8056f.get(num);
        }
        ja jaVar = new ja(this, this.f8054d, null);
        this.f8056f.put(num, jaVar);
        return jaVar;
    }

    private final boolean o(int i6, int i7) {
        ja jaVar = (ja) this.f8056f.get(Integer.valueOf(i6));
        if (jaVar == null) {
            return false;
        }
        return ja.b(jaVar).get(i7);
    }

    @Override // com.google.android.gms.measurement.internal.i9
    protected final boolean l() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't wrap try/catch for region: R(25:1|(2:2|(2:4|(2:6|7)(1:543))(2:544|545))|8|(3:10|11|12)|16|(7:19|20|21|22|23|(19:(7:25|26|27|28|(1:30)(3:518|(1:520)(1:522)|521)|31|(1:34)(1:33))|35|36|37|38|39|40|(2:42|43)(3:474|(6:475|476|477|478|479|(1:482)(1:481))|483)|44|(5:280|(12:282|283|284|285|286|(6:457|295|296|(3:390|(6:393|(2:452|453)(2:397|(4:403|404|(7:406|(4:409|(2:411|412)(1:414)|413|407)|415|416|(4:419|(3:421|422|423)(1:425)|424|417)|426|427)(6:431|(4:434|(2:436|437)(1:439)|438|432)|440|441|(4:444|(2:446|447)(1:449)|448|442)|450)|428)(4:399|400|401|402))|429|430|402|391)|455)|298|299)|(4:288|(1:290)|291|292)|295|296|(0)|298|299)(1:473)|300|(11:303|(3:307|(4:310|(5:312|313|(1:315)(1:319)|316|317)(1:320)|318|308)|321)|322|323|(3:327|(4:330|(3:335|336|337)|338|328)|341)|342|(3:344|(6:347|(2:349|(3:351|352|353))(1:356)|354|355|353|345)|357)|358|(3:367|(8:370|(1:372)|373|(1:375)|376|(2:378|379)(1:381)|380|368)|382)|383|301)|389)|46|47|(3:49|(4:52|(10:54|55|(1:57)(1:144)|58|(9:60|61|62|63|64|65|66|67|(4:69|(10:70|71|72|73|74|75|76|(1:78)|79|80)|83|84)(4:123|124|122|84))(1:143)|85|(4:88|(3:106|107|108)(6:90|91|(2:92|(2:94|(1:96)(2:97|98))(2:104|105))|(1:100)|101|102)|103|86)|109|110|111)(1:145)|112|50)|146)|147|(3:149|(6:152|(6:154|155|156|157|158|(3:(9:160|161|162|163|164|(3:166|167|168)(1:229)|169|170|(1:173)(1:172))|174|175)(4:236|237|225|175))(1:253)|176|(2:177|(2:179|(3:216|217|218)(8:181|(2:182|(4:184|(4:186|(1:188)(1:212)|189|190)(1:213)|191|(1:1)(2:195|(1:197)(2:198|199)))(2:214|215))|206|(1:208)(1:210)|209|201|202|203))(0))|219|150)|254)|255|(10:258|259|260|261|262|263|265|(3:267|268|269)(1:271)|270|256)|278|279)|527)|542|36|37|38|39|40|(0)(0)|44|(0)|46|47|(0)|147|(0)|255|(1:256)|278|279|(5:(0)|(0)|(0)|(0)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x077b, code lost:
    
        if (r5 != null) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0a35, code lost:
    
        if (r12 != false) goto L510;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0914, code lost:
    
        if (r13 != null) goto L369;
     */
    /* JADX WARN: Code restructure failed: missing block: B:461:0x02e7, code lost:
    
        if (r6 == null) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x01b5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:510:0x01b6, code lost:
    
        r17 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:511:0x01b8, code lost:
    
        r18 = "data";
     */
    /* JADX WARN: Code restructure failed: missing block: B:513:0x0226, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:514:0x0227, code lost:
    
        r17 = r2;
        r18 = "data";
        r19 = "audience_id";
     */
    /* JADX WARN: Code restructure failed: missing block: B:515:0x0231, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x0224, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:517:0x022e, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:531:0x016a, code lost:
    
        if (r5 == null) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0820  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0a5c  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01a4 A[Catch: all -> 0x01b2, SQLiteException -> 0x01b5, TRY_LEAVE, TryCatch #15 {all -> 0x01b2, blocks: (B:40:0x019e, B:42:0x01a4, B:474:0x01be, B:475:0x01c3, B:477:0x01cd, B:478:0x01dd, B:479:0x0209, B:492:0x01ec, B:497:0x01fc, B:500:0x0202, B:486:0x0232), top: B:39:0x019e }] */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x01be A[Catch: all -> 0x01b2, SQLiteException -> 0x01b5, TRY_ENTER, TryCatch #15 {all -> 0x01b2, blocks: (B:40:0x019e, B:42:0x01a4, B:474:0x01be, B:475:0x01c3, B:477:0x01cd, B:478:0x01dd, B:479:0x0209, B:492:0x01ec, B:497:0x01fc, B:500:0x0202, B:486:0x0232), top: B:39:0x019e }] */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x016f  */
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
    public final List m(String str, List list, List list2, Long l6, Long l7) {
        int i6;
        int i7;
        boolean z6;
        Cursor cursor;
        Map map;
        boolean z7;
        String str2;
        String str3;
        Cursor cursor2;
        ?? r11;
        HashSet<Integer> hashSet;
        k.a aVar;
        List list3;
        boolean z8;
        ?? r52;
        Cursor cursor3;
        Map map2;
        HashSet hashSet2;
        Iterator it;
        Iterator it2;
        Map map3;
        String str4;
        zzes zzesVar;
        Cursor cursor4;
        String str5;
        Cursor cursor5;
        List list4;
        Iterator it3;
        r rVar;
        la laVar;
        r rVar2;
        long j6;
        Map map4;
        Cursor cursor6;
        Cursor cursor7;
        Cursor cursor8;
        List list5;
        t1.e.g(str);
        t1.e.m(list);
        t1.e.m(list2);
        this.f8054d = str;
        this.f8055e = new HashSet();
        this.f8056f = new k.a();
        this.f8057g = l6;
        this.f8058h = l7;
        Iterator it4 = list.iterator();
        while (true) {
            i6 = 0;
            i7 = 1;
            if (!it4.hasNext()) {
                z6 = false;
                break;
            }
            if ("_s".equals(((zzfs) it4.next()).zzh())) {
                z6 = true;
                break;
            }
        }
        zzny.zzc();
        boolean B = this.f8546a.z().B(this.f8054d, b3.Y);
        zzny.zzc();
        boolean B2 = this.f8546a.z().B(this.f8054d, b3.X);
        if (z6) {
            l W = this.f8317b.W();
            String str6 = this.f8054d;
            W.i();
            W.h();
            t1.e.g(str6);
            ContentValues contentValues = new ContentValues();
            contentValues.put("current_session_count", (Integer) 0);
            try {
                ?? P = W.P();
                P.update("events", contentValues, "app_id = ?", new String[]{str6});
                cursor = P;
            } catch (SQLiteException e6) {
                W.f8546a.b().r().c("Error resetting session-scoped event counts. appId", m3.z(str6), e6);
                cursor = "Error resetting session-scoped event counts. appId";
            }
        }
        Map map5 = Collections.EMPTY_MAP;
        String str7 = "data";
        String str8 = "audience_id";
        try {
            if (B2 && B) {
                l W2 = this.f8317b.W();
                String str9 = this.f8054d;
                t1.e.g(str9);
                k.a aVar2 = new k.a();
                try {
                    try {
                        cursor8 = W2.P().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str9}, null, null, null);
                        try {
                        } catch (SQLiteException e7) {
                            e = e7;
                            W2.f8546a.b().r().c("Database error querying filters. appId", m3.z(str9), e);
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
                } catch (SQLiteException e8) {
                    e = e8;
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
                            zzej zzejVar = (zzej) ((com.google.android.gms.internal.measurement.zzei) x9.C(zzej.zzc(), cursor8.getBlob(i7))).zzaE();
                            if (zzejVar.zzo()) {
                                Integer valueOf = Integer.valueOf(cursor8.getInt(i6));
                                List list6 = (List) aVar2.get(valueOf);
                                if (list6 == null) {
                                    list5 = new ArrayList();
                                    aVar2.put(valueOf, list5);
                                } else {
                                    list5 = list6;
                                }
                                list5.add(zzejVar);
                            }
                        } catch (IOException e9) {
                            W2.f8546a.b().r().c("Failed to merge filter. appId", m3.z(str9), e9);
                        }
                        if (!cursor8.moveToNext()) {
                            break;
                        }
                        i6 = 0;
                        i7 = 1;
                    }
                    cursor8.close();
                    map = aVar2;
                    l W3 = this.f8317b.W();
                    String str10 = this.f8054d;
                    W3.i();
                    W3.h();
                    t1.e.g(str10);
                    cursor2 = W3.P().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str10}, null, null, null);
                    if (cursor2.moveToFirst()) {
                        Map map6 = Collections.EMPTY_MAP;
                        cursor2.close();
                        r11 = map6;
                        z7 = z6;
                        str2 = "data";
                        str3 = "audience_id";
                    } else {
                        k.a aVar3 = new k.a();
                        while (true) {
                            int i8 = cursor2.getInt(0);
                            try {
                                aVar3.put(Integer.valueOf(i8), (zzgh) ((zzgg) x9.C(zzgh.zzf(), cursor2.getBlob(1))).zzaE());
                                z7 = z6;
                                str2 = str7;
                                str3 = str8;
                            } catch (IOException e10) {
                                z7 = z6;
                                str2 = str7;
                                try {
                                    str3 = str8;
                                    try {
                                        W3.f8546a.b().r().d("Failed to merge filter results. appId, audienceId, error", m3.z(str10), Integer.valueOf(i8), e10);
                                    } catch (SQLiteException e11) {
                                        e = e11;
                                        W3.f8546a.b().r().c("Database error querying filter results. appId", m3.z(str10), e);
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
                                        Set<Integer> keySet = this.f8056f.keySet();
                                        keySet.removeAll(this.f8055e);
                                        while (r3.hasNext()) {
                                        }
                                        return arrayList;
                                    }
                                } catch (SQLiteException e12) {
                                    e = e12;
                                    str3 = str8;
                                    W3.f8546a.b().r().c("Database error querying filter results. appId", m3.z(str10), e);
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
                                    Set<Integer> keySet2 = this.f8056f.keySet();
                                    keySet2.removeAll(this.f8055e);
                                    while (r3.hasNext()) {
                                    }
                                    return arrayList2;
                                }
                            }
                            if (!cursor2.moveToNext()) {
                                break;
                            }
                            z6 = z7;
                            str7 = str2;
                            str8 = str3;
                        }
                        cursor2.close();
                        r11 = aVar3;
                    }
                    if (!r11.isEmpty()) {
                        HashSet hashSet3 = new HashSet(r11.keySet());
                        if (z7) {
                            String str14 = this.f8054d;
                            l W4 = this.f8317b.W();
                            String str15 = this.f8054d;
                            W4.i();
                            W4.h();
                            t1.e.g(str15);
                            Map aVar4 = new k.a();
                            SQLiteDatabase P2 = W4.P();
                            try {
                                try {
                                    cursor3 = P2.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str15, str15});
                                    try {
                                    } catch (SQLiteException e13) {
                                        e = e13;
                                        W4.f8546a.b().r().c("Database error querying scoped filters. appId", m3.z(str15), e);
                                        aVar4 = Collections.EMPTY_MAP;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    r52 = P2;
                                    if (r52 != 0) {
                                        r52.close();
                                    }
                                    throw th;
                                }
                            } catch (SQLiteException e14) {
                                e = e14;
                                cursor3 = null;
                            } catch (Throwable th4) {
                                th = th4;
                                r52 = 0;
                                if (r52 != 0) {
                                }
                                throw th;
                            }
                            if (!cursor3.moveToFirst()) {
                                aVar4 = Collections.EMPTY_MAP;
                                cursor3.close();
                                t1.e.g(str14);
                                t1.e.m(r11);
                                k.a aVar5 = new k.a();
                                if (!r11.isEmpty()) {
                                    Iterator it5 = r11.keySet().iterator();
                                    while (it5.hasNext()) {
                                        Integer num = (Integer) it5.next();
                                        num.intValue();
                                        zzgh zzghVar = (zzgh) r11.get(num);
                                        List list7 = (List) aVar4.get(num);
                                        if (list7 != null && !list7.isEmpty()) {
                                            map2 = aVar4;
                                            List G = this.f8317b.g0().G(zzghVar.zzk(), list7);
                                            if (G.isEmpty()) {
                                                aVar4 = map2;
                                            } else {
                                                zzgg zzggVar = (zzgg) zzghVar.zzby();
                                                zzggVar.zzf();
                                                zzggVar.zzb(G);
                                                hashSet2 = hashSet3;
                                                List G2 = this.f8317b.g0().G(zzghVar.zzn(), list7);
                                                zzggVar.zzh();
                                                zzggVar.zzd(G2);
                                                zzob.zzc();
                                                it = it5;
                                                if (this.f8546a.z().B(null, b3.C0)) {
                                                    ArrayList arrayList3 = new ArrayList();
                                                    Iterator it6 = zzghVar.zzj().iterator();
                                                    while (it6.hasNext()) {
                                                        zzfq zzfqVar = (zzfq) it6.next();
                                                        Iterator it7 = it6;
                                                        if (!list7.contains(Integer.valueOf(zzfqVar.zza()))) {
                                                            arrayList3.add(zzfqVar);
                                                        }
                                                        it6 = it7;
                                                    }
                                                    zzggVar.zze();
                                                    zzggVar.zza(arrayList3);
                                                    ArrayList arrayList4 = new ArrayList();
                                                    for (zzgj zzgjVar : zzghVar.zzm()) {
                                                        if (!list7.contains(Integer.valueOf(zzgjVar.zzb()))) {
                                                            arrayList4.add(zzgjVar);
                                                        }
                                                    }
                                                    zzggVar.zzg();
                                                    zzggVar.zzc(arrayList4);
                                                } else {
                                                    for (int i9 = 0; i9 < zzghVar.zza(); i9++) {
                                                        if (list7.contains(Integer.valueOf(zzghVar.zze(i9).zza()))) {
                                                            zzggVar.zzi(i9);
                                                        }
                                                    }
                                                    for (int i10 = 0; i10 < zzghVar.zzc(); i10++) {
                                                        if (list7.contains(Integer.valueOf(zzghVar.zzi(i10).zzb()))) {
                                                            zzggVar.zzj(i10);
                                                        }
                                                    }
                                                }
                                                aVar5.put(num, (zzgh) zzggVar.zzaE());
                                            }
                                        } else {
                                            map2 = aVar4;
                                            hashSet2 = hashSet3;
                                            it = it5;
                                            aVar5.put(num, zzghVar);
                                        }
                                        aVar4 = map2;
                                        hashSet3 = hashSet2;
                                        it5 = it;
                                    }
                                }
                                hashSet = hashSet3;
                                aVar = aVar5;
                            }
                            do {
                                Integer valueOf2 = Integer.valueOf(cursor3.getInt(0));
                                List list8 = (List) aVar4.get(valueOf2);
                                if (list8 == null) {
                                    list8 = new ArrayList();
                                    aVar4.put(valueOf2, list8);
                                }
                                list8.add(Integer.valueOf(cursor3.getInt(1)));
                            } while (cursor3.moveToNext());
                            cursor3.close();
                            t1.e.g(str14);
                            t1.e.m(r11);
                            k.a aVar52 = new k.a();
                            if (!r11.isEmpty()) {
                            }
                            hashSet = hashSet3;
                            aVar = aVar52;
                        } else {
                            hashSet = hashSet3;
                            aVar = r11;
                        }
                        Map map8 = r11;
                        for (Integer num2 : hashSet) {
                            num2.intValue();
                            zzgh zzghVar2 = (zzgh) aVar.get(num2);
                            BitSet bitSet = new BitSet();
                            BitSet bitSet2 = new BitSet();
                            k.a aVar6 = new k.a();
                            if (zzghVar2 != null && zzghVar2.zza() != 0) {
                                for (zzfq zzfqVar2 : zzghVar2.zzj()) {
                                    if (zzfqVar2.zzh()) {
                                        k.a aVar7 = aVar;
                                        aVar6.put(Integer.valueOf(zzfqVar2.zza()), zzfqVar2.zzg() ? Long.valueOf(zzfqVar2.zzb()) : null);
                                        aVar = aVar7;
                                    }
                                }
                            }
                            k.a aVar8 = aVar;
                            k.a aVar9 = new k.a();
                            if (zzghVar2 != null && zzghVar2.zzc() != 0) {
                                Iterator it8 = zzghVar2.zzm().iterator();
                                while (it8.hasNext()) {
                                    zzgj zzgjVar2 = (zzgj) it8.next();
                                    if (zzgjVar2.zzi() && zzgjVar2.zza() > 0) {
                                        aVar9.put(Integer.valueOf(zzgjVar2.zzb()), Long.valueOf(zzgjVar2.zzc(zzgjVar2.zza() - 1)));
                                        it8 = it8;
                                        zzghVar2 = zzghVar2;
                                    }
                                }
                            }
                            zzgh zzghVar3 = zzghVar2;
                            if (zzghVar3 != null) {
                                int i11 = 0;
                                while (i11 < zzghVar3.zzd() * 64) {
                                    if (x9.L(zzghVar3.zzn(), i11)) {
                                        z8 = B;
                                        this.f8546a.b().v().c("Filter already evaluated. audience ID, filter ID", num2, Integer.valueOf(i11));
                                        bitSet2.set(i11);
                                        if (x9.L(zzghVar3.zzk(), i11)) {
                                            bitSet.set(i11);
                                            i11++;
                                            B = z8;
                                        }
                                    } else {
                                        z8 = B;
                                    }
                                    aVar6.remove(Integer.valueOf(i11));
                                    i11++;
                                    B = z8;
                                }
                            }
                            boolean z9 = B;
                            zzgh zzghVar4 = (zzgh) map8.get(num2);
                            if (B2 && z9 && (list3 = (List) map.get(num2)) != null && this.f8058h != null && this.f8057g != null) {
                                Iterator it9 = list3.iterator();
                                while (it9.hasNext()) {
                                    zzej zzejVar2 = (zzej) it9.next();
                                    int zzb = zzejVar2.zzb();
                                    Iterator it10 = it9;
                                    long longValue = this.f8058h.longValue() / 1000;
                                    if (zzejVar2.zzm()) {
                                        longValue = this.f8057g.longValue() / 1000;
                                    }
                                    Integer valueOf3 = Integer.valueOf(zzb);
                                    if (aVar6.containsKey(valueOf3)) {
                                        aVar6.put(valueOf3, Long.valueOf(longValue));
                                    }
                                    if (aVar9.containsKey(valueOf3)) {
                                        aVar9.put(valueOf3, Long.valueOf(longValue));
                                    }
                                    it9 = it10;
                                }
                            }
                            this.f8056f.put(num2, new ja(this, this.f8054d, zzghVar4, bitSet, bitSet2, aVar6, aVar9, null));
                            str2 = str2;
                            map = map;
                            str3 = str3;
                            map8 = map8;
                            B = z9;
                            aVar = aVar8;
                        }
                    }
                    String str1122 = str2;
                    String str1222 = str3;
                    String str1322 = "Skipping failed audience ID";
                    if (!list.isEmpty()) {
                        la laVar2 = new la(this, null);
                        k.a aVar10 = new k.a();
                        Iterator it11 = list.iterator();
                        while (it11.hasNext()) {
                            zzfs zzfsVar = (zzfs) it11.next();
                            zzfs a7 = laVar2.a(this.f8054d, zzfsVar);
                            if (a7 != null) {
                                l W5 = this.f8317b.W();
                                String str16 = this.f8054d;
                                String zzh = a7.zzh();
                                r V = W5.V(str16, zzfsVar.zzh());
                                if (V == null) {
                                    W5.f8546a.b().w().c("Event aggregate wasn't created during raw event logging. appId, event", m3.z(str16), W5.f8546a.D().d(zzh));
                                    it3 = it11;
                                    rVar = new r(str16, zzfsVar.zzh(), 1L, 1L, 1L, zzfsVar.zzd(), 0L, null, null, null, null);
                                } else {
                                    it3 = it11;
                                    rVar = new r(V.f8587a, V.f8588b, V.f8589c + 1, V.f8590d + 1, V.f8591e + 1, V.f8592f, V.f8593g, V.f8594h, V.f8595i, V.f8596j, V.f8597k);
                                }
                                this.f8317b.W().q(rVar);
                                long j7 = rVar.f8589c;
                                String zzh2 = a7.zzh();
                                Map map9 = (Map) aVar10.get(zzh2);
                                if (map9 == null) {
                                    l W6 = this.f8317b.W();
                                    String str17 = this.f8054d;
                                    W6.i();
                                    W6.h();
                                    t1.e.g(str17);
                                    t1.e.g(zzh2);
                                    laVar = laVar2;
                                    k.a aVar11 = new k.a();
                                    try {
                                        try {
                                            rVar2 = rVar;
                                        } catch (SQLiteException e15) {
                                            e = e15;
                                            rVar2 = rVar;
                                        }
                                        try {
                                            cursor6 = W6.P().query("event_filters", new String[]{str1222, str1122}, "app_id=? AND event_name=?", new String[]{str17, zzh2}, null, null, null);
                                            try {
                                                try {
                                                } catch (SQLiteException e16) {
                                                    e = e16;
                                                    j6 = j7;
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                if (cursor6 != null) {
                                                    cursor6.close();
                                                }
                                                throw th;
                                            }
                                        } catch (SQLiteException e17) {
                                            e = e17;
                                            j6 = j7;
                                            cursor6 = null;
                                            W6.f8546a.b().r().c("Database error querying filters. appId", m3.z(str17), e);
                                            map9 = Collections.EMPTY_MAP;
                                        }
                                        if (cursor6.moveToFirst()) {
                                            j6 = j7;
                                            do {
                                                try {
                                                    try {
                                                        zzej zzejVar3 = (zzej) ((com.google.android.gms.internal.measurement.zzei) x9.C(zzej.zzc(), cursor6.getBlob(1))).zzaE();
                                                        Integer valueOf4 = Integer.valueOf(cursor6.getInt(0));
                                                        List list9 = (List) aVar11.get(valueOf4);
                                                        if (list9 == null) {
                                                            list9 = new ArrayList();
                                                            aVar11.put(valueOf4, list9);
                                                        }
                                                        list9.add(zzejVar3);
                                                    } catch (IOException e18) {
                                                        W6.f8546a.b().r().c("Failed to merge filter. appId", m3.z(str17), e18);
                                                    }
                                                } catch (SQLiteException e19) {
                                                    e = e19;
                                                    W6.f8546a.b().r().c("Database error querying filters. appId", m3.z(str17), e);
                                                    map9 = Collections.EMPTY_MAP;
                                                }
                                            } while (cursor6.moveToNext());
                                            cursor6.close();
                                            map9 = aVar11;
                                            aVar10.put(zzh2, map9);
                                        } else {
                                            j6 = j7;
                                            map9 = Collections.EMPTY_MAP;
                                            cursor6.close();
                                            aVar10.put(zzh2, map9);
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        cursor6 = null;
                                    }
                                } else {
                                    laVar = laVar2;
                                    rVar2 = rVar;
                                    j6 = j7;
                                }
                                for (Integer num3 : map9.keySet()) {
                                    int intValue = num3.intValue();
                                    if (this.f8055e.contains(num3)) {
                                        this.f8546a.b().v().b("Skipping failed audience ID", num3);
                                    } else {
                                        Iterator it12 = ((List) map9.get(num3)).iterator();
                                        boolean z10 = true;
                                        while (true) {
                                            if (!it12.hasNext()) {
                                                map4 = map9;
                                                break;
                                            }
                                            zzej zzejVar4 = (zzej) it12.next();
                                            ma maVar = new ma(this, this.f8054d, intValue, zzejVar4);
                                            map4 = map9;
                                            z10 = maVar.k(this.f8057g, this.f8058h, a7, j6, rVar2, o(intValue, zzejVar4.zzb()));
                                            if (z10) {
                                                n(num3).c(maVar);
                                                map9 = map4;
                                            } else {
                                                this.f8055e.add(num3);
                                                break;
                                            }
                                        }
                                        if (!z10) {
                                            this.f8055e.add(num3);
                                        }
                                        map9 = map4;
                                    }
                                }
                                it11 = it3;
                                laVar2 = laVar;
                            }
                        }
                    }
                    if (!list2.isEmpty()) {
                        k.a aVar12 = new k.a();
                        Iterator it13 = list2.iterator();
                        while (it13.hasNext()) {
                            zzgl zzglVar = (zzgl) it13.next();
                            String zzf = zzglVar.zzf();
                            Map map10 = (Map) aVar12.get(zzf);
                            if (map10 == null) {
                                l W7 = this.f8317b.W();
                                String str18 = this.f8054d;
                                W7.i();
                                W7.h();
                                t1.e.g(str18);
                                t1.e.g(zzf);
                                k.a aVar13 = new k.a();
                                try {
                                    cursor5 = W7.P().query("property_filters", new String[]{str1222, str1122}, "app_id=? AND property_name=?", new String[]{str18, zzf}, null, null, null);
                                    try {
                                        try {
                                        } catch (Throwable th7) {
                                            th = th7;
                                            cursor4 = cursor5;
                                            if (cursor4 != null) {
                                                cursor4.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteException e20) {
                                        e = e20;
                                        it2 = it13;
                                    }
                                } catch (SQLiteException e21) {
                                    e = e21;
                                    it2 = it13;
                                    str5 = str18;
                                    cursor5 = null;
                                } catch (Throwable th8) {
                                    th = th8;
                                    cursor4 = null;
                                }
                                if (cursor5.moveToFirst()) {
                                    while (true) {
                                        try {
                                            zzes zzesVar2 = (zzes) ((zzer) x9.C(zzes.zzc(), cursor5.getBlob(1))).zzaE();
                                            Integer valueOf5 = Integer.valueOf(cursor5.getInt(0));
                                            List list10 = (List) aVar13.get(valueOf5);
                                            if (list10 == null) {
                                                it2 = it13;
                                                try {
                                                    list4 = new ArrayList();
                                                    aVar13.put(valueOf5, list4);
                                                } catch (SQLiteException e22) {
                                                    e = e22;
                                                    str5 = str18;
                                                    W7.f8546a.b().r().c("Database error querying filters. appId", m3.z(str5), e);
                                                    map10 = Collections.EMPTY_MAP;
                                                }
                                            } else {
                                                it2 = it13;
                                                list4 = list10;
                                            }
                                            list4.add(zzesVar2);
                                            str5 = str18;
                                        } catch (IOException e23) {
                                            it2 = it13;
                                            str5 = str18;
                                            try {
                                                W7.f8546a.b().r().c("Failed to merge filter", m3.z(str5), e23);
                                            } catch (SQLiteException e24) {
                                                e = e24;
                                                W7.f8546a.b().r().c("Database error querying filters. appId", m3.z(str5), e);
                                                map10 = Collections.EMPTY_MAP;
                                            }
                                        }
                                        if (!cursor5.moveToNext()) {
                                            break;
                                        }
                                        it13 = it2;
                                        str18 = str5;
                                    }
                                    cursor5.close();
                                    map10 = aVar13;
                                    aVar12.put(zzf, map10);
                                } else {
                                    it2 = it13;
                                    map10 = Collections.EMPTY_MAP;
                                    cursor5.close();
                                    aVar12.put(zzf, map10);
                                }
                            } else {
                                it2 = it13;
                            }
                            Iterator it14 = map10.keySet().iterator();
                            while (true) {
                                if (it14.hasNext()) {
                                    Integer num4 = (Integer) it14.next();
                                    int intValue2 = num4.intValue();
                                    if (this.f8055e.contains(num4)) {
                                        this.f8546a.b().v().b(str1322, num4);
                                        break;
                                    }
                                    Iterator it15 = ((List) map10.get(num4)).iterator();
                                    boolean z11 = true;
                                    while (true) {
                                        if (!it15.hasNext()) {
                                            map3 = map10;
                                            str4 = str1322;
                                            break;
                                        }
                                        zzesVar = (zzes) it15.next();
                                        if (Log.isLoggable(this.f8546a.b().C(), 2)) {
                                            map3 = map10;
                                            str4 = str1322;
                                            this.f8546a.b().v().d("Evaluating filter. audience, filter, property", num4, zzesVar.zzj() ? Integer.valueOf(zzesVar.zza()) : null, this.f8546a.D().f(zzesVar.zze()));
                                            this.f8546a.b().v().b("Filter definition", this.f8317b.g0().F(zzesVar));
                                        } else {
                                            map3 = map10;
                                            str4 = str1322;
                                        }
                                        if (!zzesVar.zzj() || zzesVar.zza() > 256) {
                                            break;
                                        }
                                        oa oaVar = new oa(this, this.f8054d, intValue2, zzesVar);
                                        z11 = oaVar.k(this.f8057g, this.f8058h, zzglVar, o(intValue2, zzesVar.zza()));
                                        if (z11) {
                                            n(num4).c(oaVar);
                                            map10 = map3;
                                            str1322 = str4;
                                        } else {
                                            this.f8055e.add(num4);
                                            break;
                                        }
                                    }
                                    this.f8546a.b().w().c("Invalid property filter ID. appId, id", m3.z(this.f8054d), String.valueOf(zzesVar.zzj() ? Integer.valueOf(zzesVar.zza()) : null));
                                    this.f8055e.add(num4);
                                    map10 = map3;
                                    str1322 = str4;
                                }
                            }
                            it13 = it2;
                        }
                    }
                    ArrayList arrayList22 = new ArrayList();
                    Set<Integer> keySet22 = this.f8056f.keySet();
                    keySet22.removeAll(this.f8055e);
                    for (Integer num5 : keySet22) {
                        int intValue3 = num5.intValue();
                        ja jaVar = (ja) this.f8056f.get(num5);
                        t1.e.m(jaVar);
                        zzfo a8 = jaVar.a(intValue3);
                        arrayList22.add(a8);
                        l W8 = this.f8317b.W();
                        String str19 = this.f8054d;
                        zzgh zzd = a8.zzd();
                        W8.i();
                        W8.h();
                        t1.e.g(str19);
                        t1.e.m(zzd);
                        byte[] zzbv = zzd.zzbv();
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put(OSOutcomeConstants.APP_ID, str19);
                        contentValues2.put(str1222, num5);
                        contentValues2.put("current_results", zzbv);
                        try {
                            try {
                                if (W8.P().insertWithOnConflict("audience_filter_values", null, contentValues2, 5) == -1) {
                                    W8.f8546a.b().r().b("Failed to insert filter results (got -1). appId", m3.z(str19));
                                }
                            } catch (SQLiteException e25) {
                                e = e25;
                                W8.f8546a.b().r().c("Error storing filter results. appId", m3.z(str19), e);
                            }
                        } catch (SQLiteException e26) {
                            e = e26;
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
            Set<Integer> keySet222 = this.f8056f.keySet();
            keySet222.removeAll(this.f8055e);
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
        l W32 = this.f8317b.W();
        String str102 = this.f8054d;
        W32.i();
        W32.h();
        t1.e.g(str102);
        cursor2 = W32.P().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str102}, null, null, null);
    }
}
