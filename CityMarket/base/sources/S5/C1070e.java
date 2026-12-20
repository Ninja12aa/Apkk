package S5;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.google.android.gms.internal.measurement.C1644f9;
import com.google.android.gms.internal.measurement.C1913v8;
import com.google.android.gms.internal.measurement.C1963y7;
import com.google.android.gms.internal.measurement.C1980z7;
import com.google.android.gms.internal.measurement.D8;
import com.google.android.gms.internal.measurement.F7;
import com.google.android.gms.internal.measurement.F8;
import com.google.android.gms.internal.measurement.G7;
import com.google.android.gms.internal.measurement.V8;
import com.google.android.gms.internal.measurement.W8;
import com.google.android.gms.internal.measurement.Y8;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1070e extends Z5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f7271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashSet f7272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p080f0.a f7273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Long f7274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Long f7275h;

    public C1070e(p6 p6Var) {
        super(p6Var);
    }

    @Override // S5.Z5
    public final void k() {
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0268  */
    /* JADX WARN: Code duplicated, block: B:109:0x0273  */
    /* JADX WARN: Code duplicated, block: B:111:0x027f  */
    /* JADX WARN: Code duplicated, block: B:113:0x028a  */
    /* JADX WARN: Code duplicated, block: B:117:0x02b4 A[Catch: all -> 0x02cf, SQLiteException -> 0x02d1, LOOP:11: B:117:0x02b4->B:546:?, LOOP_START, TryCatch #25 {all -> 0x02cf, blocks: (B:115:0x02ae, B:117:0x02b4, B:119:0x02c5, B:126:0x02d6, B:129:0x02eb, B:138:0x02fb), top: B:493:0x02a4 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02c5 A[Catch: all -> 0x02cf, SQLiteException -> 0x02d1, TryCatch #25 {all -> 0x02cf, blocks: (B:115:0x02ae, B:117:0x02b4, B:119:0x02c5, B:126:0x02d6, B:129:0x02eb, B:138:0x02fb), top: B:493:0x02a4 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:129:0x02eb A[Catch: all -> 0x02cf, SQLiteException -> 0x02d1, TRY_ENTER, TRY_LEAVE, TryCatch #25 {all -> 0x02cf, blocks: (B:115:0x02ae, B:117:0x02b4, B:119:0x02c5, B:126:0x02d6, B:129:0x02eb, B:138:0x02fb), top: B:493:0x02a4 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0327  */
    /* JADX WARN: Code duplicated, block: B:147:0x0335  */
    /* JADX WARN: Code duplicated, block: B:149:0x034c  */
    /* JADX WARN: Code duplicated, block: B:173:0x0443  */
    /* JADX WARN: Code duplicated, block: B:175:0x0447  */
    /* JADX WARN: Code duplicated, block: B:179:0x0454  */
    /* JADX WARN: Code duplicated, block: B:181:0x0475  */
    /* JADX WARN: Code duplicated, block: B:187:0x048a  */
    /* JADX WARN: Code duplicated, block: B:191:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:192:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:196:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:202:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:208:0x0506  */
    /* JADX WARN: Code duplicated, block: B:211:0x050f  */
    /* JADX WARN: Code duplicated, block: B:213:0x051b  */
    /* JADX WARN: Code duplicated, block: B:215:0x053d  */
    /* JADX WARN: Code duplicated, block: B:216:0x0541  */
    /* JADX WARN: Code duplicated, block: B:221:0x0559 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:249:0x0603  */
    /* JADX WARN: Code duplicated, block: B:252:0x0618  */
    /* JADX WARN: Code duplicated, block: B:312:0x073c  */
    /* JADX WARN: Code duplicated, block: B:321:0x075f  */
    /* JADX WARN: Code duplicated, block: B:327:0x078e  */
    /* JADX WARN: Code duplicated, block: B:329:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:330:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:333:0x07d8 A[LOOP:10: B:325:0x0788->B:333:0x07d8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:337:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:342:0x081b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:399:0x092c  */
    /* JADX WARN: Code duplicated, block: B:528:0x0626 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:529:0x0648 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:532:0x0612 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:533:0x0612 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:538:0x077d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:539:0x0771 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:543:0x07ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:544:0x07e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:548:0x05b7 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:555:0x0496 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:557:0x0484 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:560:0x04dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:563:0x04ca A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:575:0x0352 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:589:0x0231 A[EDGE_INSN: B:589:0x0231->B:91:0x0231 BREAK  A[LOOP:20: B:80:0x01e7->B:92:0x0237], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0192  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ca A[Catch: all -> 0x01d8, SQLiteException -> 0x01db, TRY_LEAVE, TryCatch #5 {SQLiteException -> 0x01db, blocks: (B:69:0x01c4, B:71:0x01ca, B:79:0x01e2, B:80:0x01e7, B:81:0x01f1, B:82:0x0201, B:84:0x0210), top: B:470:0x01c4 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01e2 A[Catch: all -> 0x01d8, SQLiteException -> 0x01db, TRY_ENTER, TryCatch #5 {SQLiteException -> 0x01db, blocks: (B:69:0x01c4, B:71:0x01ca, B:79:0x01e2, B:80:0x01e7, B:81:0x01f1, B:82:0x0201, B:84:0x0210), top: B:470:0x01c4 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0237 A[LOOP:20: B:80:0x01e7->B:92:0x0237, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v139, types: [f0.a, f0.h] */
    /* JADX WARN: Type inference failed for: r0v145, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v146 */
    /* JADX WARN: Type inference failed for: r0v147, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v148 */
    /* JADX WARN: Type inference failed for: r0v149 */
    /* JADX WARN: Type inference failed for: r0v163 */
    /* JADX WARN: Type inference failed for: r0v165 */
    /* JADX WARN: Type inference failed for: r0v167, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v204 */
    /* JADX WARN: Type inference failed for: r0v205 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r20v15 */
    /* JADX WARN: Type inference failed for: r20v16 */
    /* JADX WARN: Type inference failed for: r20v17 */
    /* JADX WARN: Type inference failed for: r20v23 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v35, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public final ArrayList l(String str, List list, List list2, Long l9, Long l10, boolean z10) throws Throwable {
        p6 p6Var;
        String str2;
        String str3;
        String str4;
        String str5;
        K6 k10;
        Iterator it;
        F8 f10;
        F8 f8A;
        Iterator it2;
        String str6;
        String str7;
        Iterator it3;
        Integer num;
        int iIntValue;
        Iterator it4;
        boolean zH;
        Map map;
        Iterator it5;
        p080f0.a aVar;
        C1046b c1046b;
        int iZ;
        J6 j10;
        boolean z11;
        Cursor cursor;
        Cursor cursorQuery;
        List arrayList;
        Iterator it6;
        String str8;
        Cursor cursor2;
        Cursor cursor3;
        List arrayList2;
        boolean z12;
        Map map2;
        Cursor cursor4;
        String str9;
        Cursor cursorQuery2;
        Map mapEmptyMap;
        Map map3;
        Map map4;
        W8 w10;
        BitSet bitSet;
        BitSet bitSet2;
        p080f0.a aVar2;
        List<C1980z7> list3;
        int i10;
        String str10;
        Iterator it7;
        Y8 y10;
        Long lValueOf;
        String str11;
        ?? aVar3;
        SQLiteDatabase sQLiteDatabaseZ;
        ?? r12;
        Cursor cursorRawQuery;
        ?? r10;
        p080f0.a aVar4;
        Iterator it8;
        Integer num2;
        W8 w11;
        List list4;
        ?? r20;
        p6 p6Var2;
        Integer numValueOf;
        List list5;
        List arrayList3;
        p080f0.a aVar5;
        int i11;
        ?? r13;
        Cursor cursorQuery3;
        List arrayList4;
        C3247p.e(str);
        C3247p.h(list);
        C3247p.h(list2);
        this.f7271d = str;
        this.f7272e = new HashSet();
        this.f7273f = new p080f0.a();
        this.f7274g = l9;
        this.f7275h = l10;
        C1178s3 c1178s3 = this.f7124a;
        boolean zQ = c1178s3.n().q(null, C1198v2.f7757o1);
        String str12 = "events";
        String str13 = "current_results";
        String str14 = "Database error querying filters. appId";
        String str15 = "data";
        String str16 = "audience_id";
        ?? r11 = 0;
        p6 p6Var3 = this.f7088b;
        if (zQ) {
            p6Var = p6Var3;
            str2 = "audience_id";
            str3 = "data";
            str4 = "Database error querying filters. appId";
            str5 = "current_results";
        } else {
            Iterator it9 = list.iterator();
            while (true) {
                if (!it9.hasNext()) {
                    z12 = false;
                    break;
                }
                if ("_s".equals(((F8) it9.next()).E())) {
                    z12 = true;
                    break;
                }
            }
            com.google.android.gms.internal.measurement.B3.a();
            boolean zQ2 = c1178s3.n().q(this.f7271d, C1198v2.f7667C0);
            com.google.android.gms.internal.measurement.B3.a();
            boolean zQ3 = c1178s3.n().q(this.f7271d, C1198v2.f7665B0);
            if (z12) {
                com.google.android.gms.internal.measurement.G6 g6H0 = p6Var3.h0();
                String str17 = this.f7271d;
                g6H0.i();
                g6H0.g();
                C3247p.e(str17);
                ContentValues contentValues = new ContentValues();
                ?? Z10 = "current_session_count";
                contentValues.put("current_session_count", (Integer) 0);
                try {
                    Z10 = g6H0.Z();
                    Z10.update("events", contentValues, "app_id = ?", new String[]{str17});
                    r11 = Z10;
                } catch (SQLiteException e10) {
                    g6H0.f7124a.c().k().c(N2.p(str17), e10, "Error resetting session-scoped event counts. appId");
                    r11 = Z10;
                }
            }
            Map mapEmptyMap2 = Collections.emptyMap();
            try {
                try {
                    try {
                        if (zQ3 && zQ2) {
                            com.google.android.gms.internal.measurement.G6 g6H1 = p6Var3.h0();
                            C1178s3 c1178s4 = g6H1.f7124a;
                            String str18 = this.f7271d;
                            C3247p.e(str18);
                            p080f0.a aVar6 = new p080f0.a();
                            try {
                                try {
                                    str15 = "event_filters";
                                    cursorQuery3 = g6H1.Z().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str18}, null, null, null);
                                    try {
                                        try {
                                            if (cursorQuery3.moveToFirst()) {
                                                while (true) {
                                                    try {
                                                        C1980z7 c1980z7 = (C1980z7) ((C1963y7) t6.T(C1980z7.K(), cursorQuery3.getBlob(1))).p();
                                                        if (c1980z7.E()) {
                                                            Integer numValueOf2 = Integer.valueOf(cursorQuery3.getInt(0));
                                                            List list6 = (List) aVar6.get(numValueOf2);
                                                            if (list6 == null) {
                                                                arrayList4 = new ArrayList();
                                                                aVar6.put(numValueOf2, arrayList4);
                                                            } else {
                                                                arrayList4 = list6;
                                                            }
                                                            arrayList4.add(c1980z7);
                                                        } else {
                                                            str15 = str15;
                                                        }
                                                    } catch (IOException e11) {
                                                        str15 = str15;
                                                        c1178s4.c().k().c(N2.p(str18), e11, "Failed to merge filter. appId");
                                                    }
                                                    if (!cursorQuery3.moveToNext()) {
                                                        break;
                                                    }
                                                    str15 = str15;
                                                }
                                                cursorQuery3.close();
                                                map2 = aVar6;
                                            } else {
                                                str15 = "data";
                                                mapEmptyMap2 = Collections.emptyMap();
                                                cursorQuery3.close();
                                            }
                                        } catch (SQLiteException e12) {
                                            e = e12;
                                            c1178s4.c().k().c(N2.p(str18), e, "Database error querying filters. appId");
                                            mapEmptyMap2 = Collections.emptyMap();
                                            if (cursorQuery3 != null) {
                                            }
                                            map2 = mapEmptyMap2;
                                            com.google.android.gms.internal.measurement.G6 g6H2 = p6Var3.h0();
                                            C1178s3 c1178s5 = g6H2.f7124a;
                                            String str19 = this.f7271d;
                                            g6H2.i();
                                            g6H2.g();
                                            C3247p.e(str19);
                                            cursorQuery2 = g6H2.Z().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str19}, null, null, null);
                                            if (cursorQuery2.moveToFirst()) {
                                                aVar5 = new p080f0.a();
                                                while (true) {
                                                    i11 = cursorQuery2.getInt(0);
                                                    try {
                                                        aVar5.put(Integer.valueOf(i11), (W8) ((V8) t6.T(W8.G(), cursorQuery2.getBlob(1))).p());
                                                        str9 = str16;
                                                    } catch (IOException e13) {
                                                        str9 = str16;
                                                        try {
                                                            c1178s5.c().k().d("Failed to merge filter results. appId, audienceId, error", N2.p(str19), Integer.valueOf(i11), e13);
                                                        } catch (SQLiteException e14) {
                                                            e = e14;
                                                            str14 = str14;
                                                            c1178s5.c().k().c(N2.p(str19), e, "Database error querying filter results. appId");
                                                            mapEmptyMap = Collections.emptyMap();
                                                            if (cursorQuery2 != null) {
                                                                cursorQuery2.close();
                                                            }
                                                            map3 = mapEmptyMap;
                                                            if (map3.isEmpty()) {
                                                                p6Var = p6Var3;
                                                            } else {
                                                                HashSet<Integer> hashSet = new HashSet(map3.keySet());
                                                                if (z12) {
                                                                    String str20 = this.f7271d;
                                                                    com.google.android.gms.internal.measurement.G6 g6H3 = p6Var3.h0();
                                                                    str11 = this.f7271d;
                                                                    g6H3.i();
                                                                    g6H3.g();
                                                                    C3247p.e(str11);
                                                                    aVar3 = new p080f0.a();
                                                                    sQLiteDatabaseZ = g6H3.Z();
                                                                    try {
                                                                        try {
                                                                            cursorRawQuery = sQLiteDatabaseZ.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str11, str11});
                                                                            try {
                                                                                if (cursorRawQuery.moveToFirst()) {
                                                                                    do {
                                                                                        numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                                                                        list5 = (List) aVar3.get(numValueOf);
                                                                                        if (list5 == null) {
                                                                                            arrayList3 = new ArrayList();
                                                                                            aVar3.put(numValueOf, arrayList3);
                                                                                        } else {
                                                                                            arrayList3 = list5;
                                                                                        }
                                                                                        arrayList3.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                                                    } while (cursorRawQuery.moveToNext());
                                                                                } else {
                                                                                    aVar3 = Collections.emptyMap();
                                                                                }
                                                                            } catch (SQLiteException e15) {
                                                                                e = e15;
                                                                                g6H3.f7124a.c().k().c(N2.p(str11), e, "Database error querying scoped filters. appId");
                                                                                aVar3 = Collections.emptyMap();
                                                                                r10 = aVar3;
                                                                                if (cursorRawQuery != null) {
                                                                                }
                                                                                C3247p.e(str20);
                                                                                aVar4 = new p080f0.a();
                                                                                if (!map3.isEmpty()) {
                                                                                    it8 = map3.keySet().iterator();
                                                                                    while (it8.hasNext()) {
                                                                                        num2 = (Integer) it8.next();
                                                                                        num2.getClass();
                                                                                        w11 = (W8) map3.get(num2);
                                                                                        list4 = (List) r10.get(num2);
                                                                                        if (list4 != null) {
                                                                                        }
                                                                                        r20 = r10;
                                                                                        p6Var2 = p6Var3;
                                                                                        aVar4.put(num2, w11);
                                                                                        it8 = it8;
                                                                                        r10 = r20;
                                                                                        p6Var3 = p6Var2;
                                                                                    }
                                                                                }
                                                                                p6Var = p6Var3;
                                                                                map4 = aVar4;
                                                                                for (Integer num3 : hashSet) {
                                                                                    num3.getClass();
                                                                                    w10 = (W8) map4.get(num3);
                                                                                    bitSet = new BitSet();
                                                                                    bitSet2 = new BitSet();
                                                                                    aVar2 = new p080f0.a();
                                                                                    if (w10 != null) {
                                                                                        for (D8 d10 : w10.C()) {
                                                                                            if (d10.y()) {
                                                                                                Integer numValueOf3 = Integer.valueOf(d10.z());
                                                                                                if (d10.A()) {
                                                                                                    lValueOf = Long.valueOf(d10.B());
                                                                                                } else {
                                                                                                    lValueOf = null;
                                                                                                }
                                                                                                aVar2.put(numValueOf3, lValueOf);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    p080f0.a aVar7 = new p080f0.a();
                                                                                    if (w10 != null) {
                                                                                        it7 = w10.E().iterator();
                                                                                        while (it7.hasNext()) {
                                                                                            y10 = (Y8) it7.next();
                                                                                            if (!y10.y()) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    Map map5 = map4;
                                                                                    if (w10 != null) {
                                                                                        i10 = 0;
                                                                                        while (i10 < w10.z() * 64) {
                                                                                            if (t6.N((com.google.android.gms.internal.measurement.X1) w10.y(), i10)) {
                                                                                                str10 = str13;
                                                                                                c1178s3.c().o().c(num3, Integer.valueOf(i10), "Filter already evaluated. audience ID, filter ID");
                                                                                                bitSet2.set(i10);
                                                                                                if (t6.N((com.google.android.gms.internal.measurement.X1) w10.A(), i10)) {
                                                                                                    bitSet.set(i10);
                                                                                                }
                                                                                                i10++;
                                                                                                str13 = str10;
                                                                                            } else {
                                                                                                str10 = str13;
                                                                                            }
                                                                                            aVar2.remove(Integer.valueOf(i10));
                                                                                            i10++;
                                                                                            str13 = str10;
                                                                                        }
                                                                                    }
                                                                                    String str21 = str13;
                                                                                    W8 w12 = (W8) map3.get(num3);
                                                                                    if (!zQ3) {
                                                                                    }
                                                                                    this.f7273f.put(num3, new J6(this, this.f7271d, w12, bitSet, bitSet2, aVar2, aVar7, null));
                                                                                    map3 = map3;
                                                                                    str13 = str21;
                                                                                    map4 = map5;
                                                                                    str15 = str15;
                                                                                    map2 = map2;
                                                                                    str9 = str9;
                                                                                }
                                                                                str5 = str13;
                                                                                str3 = str15;
                                                                                str2 = str9;
                                                                                str4 = str14;
                                                                                String str22 = "Skipping failed audience ID";
                                                                                if (!list.isEmpty()) {
                                                                                    k10 = new K6(this, null);
                                                                                    p080f0.a aVar8 = new p080f0.a();
                                                                                    it = list.iterator();
                                                                                    while (it.hasNext()) {
                                                                                        f10 = (F8) it.next();
                                                                                        f8A = k10.a(f10, this.f7271d);
                                                                                        if (f8A != null) {
                                                                                            C1209x c1209xU = p6Var.h0().U(this.f7271d, f10, f8A.E());
                                                                                            p6Var.h0().G(str12, c1209xU);
                                                                                            if (c1178s3.n().q(null, C1198v2.f7757o1)) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                String str23 = str4;
                                                                                if (c1178s3.n().q(null, C1198v2.f7757o1)) {
                                                                                }
                                                                                return new ArrayList();
                                                                            }
                                                                        } catch (Throwable th) {
                                                                            th = th;
                                                                            r12 = sQLiteDatabaseZ;
                                                                            if (r12 != 0) {
                                                                                r12.close();
                                                                            }
                                                                            throw th;
                                                                        }
                                                                    } catch (SQLiteException e16) {
                                                                        e = e16;
                                                                        cursorRawQuery = null;
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        r12 = 0;
                                                                        if (r12 != 0) {
                                                                            r12.close();
                                                                        }
                                                                        throw th;
                                                                    }
                                                                    cursorRawQuery.close();
                                                                    r10 = aVar3;
                                                                    C3247p.e(str20);
                                                                    aVar4 = new p080f0.a();
                                                                    if (!map3.isEmpty()) {
                                                                        it8 = map3.keySet().iterator();
                                                                        while (it8.hasNext()) {
                                                                            num2 = (Integer) it8.next();
                                                                            num2.getClass();
                                                                            w11 = (W8) map3.get(num2);
                                                                            list4 = (List) r10.get(num2);
                                                                            if (list4 != null) {
                                                                            }
                                                                            r20 = r10;
                                                                            p6Var2 = p6Var3;
                                                                            aVar4.put(num2, w11);
                                                                            it8 = it8;
                                                                            r10 = r20;
                                                                            p6Var3 = p6Var2;
                                                                        }
                                                                    }
                                                                    p6Var = p6Var3;
                                                                    map4 = aVar4;
                                                                } else {
                                                                    p6Var = p6Var3;
                                                                    map4 = map3;
                                                                }
                                                                while (r18.hasNext()) {
                                                                    num3.getClass();
                                                                    w10 = (W8) map4.get(num3);
                                                                    bitSet = new BitSet();
                                                                    bitSet2 = new BitSet();
                                                                    aVar2 = new p080f0.a();
                                                                    if (w10 != null) {
                                                                        while (r2.hasNext()) {
                                                                            if (d10.y()) {
                                                                                Integer numValueOf4 = Integer.valueOf(d10.z());
                                                                                if (d10.A()) {
                                                                                    lValueOf = Long.valueOf(d10.B());
                                                                                } else {
                                                                                    lValueOf = null;
                                                                                }
                                                                                aVar2.put(numValueOf4, lValueOf);
                                                                            }
                                                                        }
                                                                    }
                                                                    p080f0.a aVar9 = new p080f0.a();
                                                                    if (w10 != null) {
                                                                        it7 = w10.E().iterator();
                                                                        while (it7.hasNext()) {
                                                                            y10 = (Y8) it7.next();
                                                                            if (!y10.y()) {
                                                                            }
                                                                        }
                                                                    }
                                                                    Map map6 = map4;
                                                                    if (w10 != null) {
                                                                        i10 = 0;
                                                                        while (i10 < w10.z() * 64) {
                                                                            if (t6.N((com.google.android.gms.internal.measurement.X1) w10.y(), i10)) {
                                                                                str10 = str13;
                                                                                c1178s3.c().o().c(num3, Integer.valueOf(i10), "Filter already evaluated. audience ID, filter ID");
                                                                                bitSet2.set(i10);
                                                                                if (t6.N((com.google.android.gms.internal.measurement.X1) w10.A(), i10)) {
                                                                                    bitSet.set(i10);
                                                                                }
                                                                                i10++;
                                                                                str13 = str10;
                                                                            } else {
                                                                                str10 = str13;
                                                                            }
                                                                            aVar2.remove(Integer.valueOf(i10));
                                                                            i10++;
                                                                            str13 = str10;
                                                                        }
                                                                    }
                                                                    String str24 = str13;
                                                                    W8 w13 = (W8) map3.get(num3);
                                                                    if (!zQ3) {
                                                                    }
                                                                    this.f7273f.put(num3, new J6(this, this.f7271d, w13, bitSet, bitSet2, aVar2, aVar9, null));
                                                                    map3 = map3;
                                                                    str13 = str24;
                                                                    map4 = map6;
                                                                    str15 = str15;
                                                                    map2 = map2;
                                                                    str9 = str9;
                                                                }
                                                            }
                                                            str5 = str13;
                                                            str3 = str15;
                                                            str2 = str9;
                                                            str4 = str14;
                                                            String str25 = "Skipping failed audience ID";
                                                            if (!list.isEmpty()) {
                                                                k10 = new K6(this, null);
                                                                p080f0.a aVar10 = new p080f0.a();
                                                                it = list.iterator();
                                                                while (it.hasNext()) {
                                                                    f10 = (F8) it.next();
                                                                    f8A = k10.a(f10, this.f7271d);
                                                                    if (f8A != null) {
                                                                        C1209x c1209xU2 = p6Var.h0().U(this.f7271d, f10, f8A.E());
                                                                        p6Var.h0().G(str12, c1209xU2);
                                                                        if (c1178s3.n().q(null, C1198v2.f7757o1)) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            String str26 = str4;
                                                            if (c1178s3.n().q(null, C1198v2.f7757o1)) {
                                                            }
                                                            return new ArrayList();
                                                        }
                                                    }
                                                    try {
                                                        if (!cursorQuery2.moveToNext()) {
                                                            break;
                                                        }
                                                        aVar5 = aVar5;
                                                        str16 = str9;
                                                        str14 = str14;
                                                    } catch (SQLiteException e17) {
                                                        e = e17;
                                                        c1178s5.c().k().c(N2.p(str19), e, "Database error querying filter results. appId");
                                                        mapEmptyMap = Collections.emptyMap();
                                                        if (cursorQuery2 != null) {
                                                            cursorQuery2.close();
                                                        }
                                                        map3 = mapEmptyMap;
                                                    }
                                                }
                                                cursorQuery2.close();
                                                map3 = aVar5;
                                            } else {
                                                mapEmptyMap = Collections.emptyMap();
                                                cursorQuery2.close();
                                                str9 = "audience_id";
                                                str14 = "Database error querying filters. appId";
                                                map3 = mapEmptyMap;
                                            }
                                            if (map3.isEmpty()) {
                                                p6Var = p6Var3;
                                            } else {
                                                HashSet<Integer> hashSet2 = new HashSet(map3.keySet());
                                                if (z12) {
                                                    String str27 = this.f7271d;
                                                    com.google.android.gms.internal.measurement.G6 g6H4 = p6Var3.h0();
                                                    str11 = this.f7271d;
                                                    g6H4.i();
                                                    g6H4.g();
                                                    C3247p.e(str11);
                                                    aVar3 = new p080f0.a();
                                                    sQLiteDatabaseZ = g6H4.Z();
                                                    cursorRawQuery = sQLiteDatabaseZ.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str11, str11});
                                                    if (cursorRawQuery.moveToFirst()) {
                                                        do {
                                                            numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                                            list5 = (List) aVar3.get(numValueOf);
                                                            if (list5 == null) {
                                                                arrayList3 = new ArrayList();
                                                                aVar3.put(numValueOf, arrayList3);
                                                            } else {
                                                                arrayList3 = list5;
                                                            }
                                                            arrayList3.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                        } while (cursorRawQuery.moveToNext());
                                                    } else {
                                                        aVar3 = Collections.emptyMap();
                                                    }
                                                    cursorRawQuery.close();
                                                    r10 = aVar3;
                                                    C3247p.e(str27);
                                                    aVar4 = new p080f0.a();
                                                    if (!map3.isEmpty()) {
                                                        it8 = map3.keySet().iterator();
                                                        while (it8.hasNext()) {
                                                            num2 = (Integer) it8.next();
                                                            num2.getClass();
                                                            w11 = (W8) map3.get(num2);
                                                            list4 = (List) r10.get(num2);
                                                            if (list4 != null) {
                                                            }
                                                            r20 = r10;
                                                            p6Var2 = p6Var3;
                                                            aVar4.put(num2, w11);
                                                            it8 = it8;
                                                            r10 = r20;
                                                            p6Var3 = p6Var2;
                                                        }
                                                    }
                                                    p6Var = p6Var3;
                                                    map4 = aVar4;
                                                } else {
                                                    p6Var = p6Var3;
                                                    map4 = map3;
                                                }
                                                while (r18.hasNext()) {
                                                    num3.getClass();
                                                    w10 = (W8) map4.get(num3);
                                                    bitSet = new BitSet();
                                                    bitSet2 = new BitSet();
                                                    aVar2 = new p080f0.a();
                                                    if (w10 != null) {
                                                        while (r2.hasNext()) {
                                                            if (d10.y()) {
                                                                Integer numValueOf5 = Integer.valueOf(d10.z());
                                                                if (d10.A()) {
                                                                    lValueOf = Long.valueOf(d10.B());
                                                                } else {
                                                                    lValueOf = null;
                                                                }
                                                                aVar2.put(numValueOf5, lValueOf);
                                                            }
                                                        }
                                                    }
                                                    p080f0.a aVar11 = new p080f0.a();
                                                    if (w10 != null) {
                                                        it7 = w10.E().iterator();
                                                        while (it7.hasNext()) {
                                                            y10 = (Y8) it7.next();
                                                            if (!y10.y()) {
                                                            }
                                                        }
                                                    }
                                                    Map map7 = map4;
                                                    if (w10 != null) {
                                                        i10 = 0;
                                                        while (i10 < w10.z() * 64) {
                                                            if (t6.N((com.google.android.gms.internal.measurement.X1) w10.y(), i10)) {
                                                                str10 = str13;
                                                                c1178s3.c().o().c(num3, Integer.valueOf(i10), "Filter already evaluated. audience ID, filter ID");
                                                                bitSet2.set(i10);
                                                                if (t6.N((com.google.android.gms.internal.measurement.X1) w10.A(), i10)) {
                                                                    bitSet.set(i10);
                                                                }
                                                                i10++;
                                                                str13 = str10;
                                                            } else {
                                                                str10 = str13;
                                                            }
                                                            aVar2.remove(Integer.valueOf(i10));
                                                            i10++;
                                                            str13 = str10;
                                                        }
                                                    }
                                                    String str28 = str13;
                                                    W8 w14 = (W8) map3.get(num3);
                                                    if (!zQ3) {
                                                    }
                                                    this.f7273f.put(num3, new J6(this, this.f7271d, w14, bitSet, bitSet2, aVar2, aVar11, null));
                                                    map3 = map3;
                                                    str13 = str28;
                                                    map4 = map7;
                                                    str15 = str15;
                                                    map2 = map2;
                                                    str9 = str9;
                                                }
                                            }
                                            str5 = str13;
                                            str3 = str15;
                                            str2 = str9;
                                            str4 = str14;
                                            String str29 = "Skipping failed audience ID";
                                            if (!list.isEmpty()) {
                                                k10 = new K6(this, null);
                                                p080f0.a aVar12 = new p080f0.a();
                                                it = list.iterator();
                                                while (it.hasNext()) {
                                                    f10 = (F8) it.next();
                                                    f8A = k10.a(f10, this.f7271d);
                                                    if (f8A != null) {
                                                        C1209x c1209xU3 = p6Var.h0().U(this.f7271d, f10, f8A.E());
                                                        p6Var.h0().G(str12, c1209xU3);
                                                        if (c1178s3.n().q(null, C1198v2.f7757o1)) {
                                                        }
                                                    }
                                                }
                                            }
                                            String str210 = str4;
                                            if (c1178s3.n().q(null, C1198v2.f7757o1)) {
                                            }
                                            return new ArrayList();
                                        }
                                    } catch (SQLiteException e18) {
                                        e = e18;
                                        str15 = str15;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    r13 = r11;
                                    if (r13 != 0) {
                                        r13.close();
                                    }
                                    throw th;
                                }
                            } catch (SQLiteException e19) {
                                e = e19;
                                str15 = "data";
                                cursorQuery3 = null;
                            } catch (Throwable th4) {
                                th = th4;
                                r13 = 0;
                                if (r13 != 0) {
                                    r13.close();
                                }
                                throw th;
                            }
                            com.google.android.gms.internal.measurement.G6 g6H5 = p6Var3.h0();
                            C1178s3 c1178s6 = g6H5.f7124a;
                            String str110 = this.f7271d;
                            g6H5.i();
                            g6H5.g();
                            C3247p.e(str110);
                            cursorQuery2 = g6H5.Z().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str110}, null, null, null);
                            if (cursorQuery2.moveToFirst()) {
                                mapEmptyMap = Collections.emptyMap();
                                cursorQuery2.close();
                                str9 = "audience_id";
                                str14 = "Database error querying filters. appId";
                                map3 = mapEmptyMap;
                            } else {
                                aVar5 = new p080f0.a();
                                while (true) {
                                    i11 = cursorQuery2.getInt(0);
                                    aVar5.put(Integer.valueOf(i11), (W8) ((V8) t6.T(W8.G(), cursorQuery2.getBlob(1))).p());
                                    str9 = str16;
                                    if (!cursorQuery2.moveToNext()) {
                                        break;
                                        break;
                                    }
                                    aVar5 = aVar5;
                                    str16 = str9;
                                    str14 = str14;
                                }
                                cursorQuery2.close();
                                map3 = aVar5;
                            }
                            if (map3.isEmpty()) {
                                p6Var = p6Var3;
                            } else {
                                HashSet<Integer> hashSet3 = new HashSet(map3.keySet());
                                if (z12) {
                                    String str211 = this.f7271d;
                                    com.google.android.gms.internal.measurement.G6 g6H6 = p6Var3.h0();
                                    str11 = this.f7271d;
                                    g6H6.i();
                                    g6H6.g();
                                    C3247p.e(str11);
                                    aVar3 = new p080f0.a();
                                    sQLiteDatabaseZ = g6H6.Z();
                                    cursorRawQuery = sQLiteDatabaseZ.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str11, str11});
                                    if (cursorRawQuery.moveToFirst()) {
                                        do {
                                            numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                            list5 = (List) aVar3.get(numValueOf);
                                            if (list5 == null) {
                                                arrayList3 = new ArrayList();
                                                aVar3.put(numValueOf, arrayList3);
                                            } else {
                                                arrayList3 = list5;
                                            }
                                            arrayList3.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                        } while (cursorRawQuery.moveToNext());
                                    } else {
                                        aVar3 = Collections.emptyMap();
                                    }
                                    cursorRawQuery.close();
                                    r10 = aVar3;
                                    C3247p.e(str211);
                                    aVar4 = new p080f0.a();
                                    if (!map3.isEmpty()) {
                                        it8 = map3.keySet().iterator();
                                        while (it8.hasNext()) {
                                            num2 = (Integer) it8.next();
                                            num2.getClass();
                                            w11 = (W8) map3.get(num2);
                                            list4 = (List) r10.get(num2);
                                            if (list4 != null || list4.isEmpty()) {
                                                r20 = r10;
                                                p6Var2 = p6Var3;
                                                aVar4.put(num2, w11);
                                                it8 = it8;
                                                r10 = r20;
                                                p6Var3 = p6Var2;
                                            } else {
                                                ?? r21 = r10;
                                                List listP = p6Var3.k0().P((com.google.android.gms.internal.measurement.X1) w11.A(), list4);
                                                if (listP.isEmpty()) {
                                                    r10 = r21;
                                                } else {
                                                    V8 v10 = (V8) w11.p();
                                                    v10.t();
                                                    v10.m();
                                                    ((W8) v10.f17495b).K(listP);
                                                    List listP2 = p6Var3.k0().P((com.google.android.gms.internal.measurement.X1) w11.y(), list4);
                                                    v10.s();
                                                    v10.m();
                                                    ((W8) v10.f17495b).I(listP2);
                                                    ArrayList arrayList5 = new ArrayList();
                                                    Iterator it10 = w11.C().iterator();
                                                    while (it10.hasNext()) {
                                                        Iterator it11 = it10;
                                                        D8 d11 = (D8) it10.next();
                                                        p6 p6Var4 = p6Var3;
                                                        if (!list4.contains(Integer.valueOf(d11.z()))) {
                                                            arrayList5.add(d11);
                                                        }
                                                        it10 = it11;
                                                        p6Var3 = p6Var4;
                                                    }
                                                    p6Var2 = p6Var3;
                                                    v10.u();
                                                    v10.m();
                                                    ((W8) v10.f17495b).M(arrayList5);
                                                    ArrayList arrayList6 = new ArrayList();
                                                    for (Y8 y11 : w11.E()) {
                                                        if (!list4.contains(Integer.valueOf(y11.z()))) {
                                                            arrayList6.add(y11);
                                                        }
                                                    }
                                                    v10.v();
                                                    v10.m();
                                                    ((W8) v10.f17495b).O(arrayList6);
                                                    aVar4.put(num2, (W8) v10.p());
                                                    r20 = r21;
                                                    it8 = it8;
                                                    r10 = r20;
                                                    p6Var3 = p6Var2;
                                                }
                                            }
                                        }
                                    }
                                    p6Var = p6Var3;
                                    map4 = aVar4;
                                } else {
                                    p6Var = p6Var3;
                                    map4 = map3;
                                }
                                while (r18.hasNext()) {
                                    num3.getClass();
                                    w10 = (W8) map4.get(num3);
                                    bitSet = new BitSet();
                                    bitSet2 = new BitSet();
                                    aVar2 = new p080f0.a();
                                    if (w10 != null && w10.D() != 0) {
                                        while (r2.hasNext()) {
                                            if (d10.y()) {
                                                Integer numValueOf6 = Integer.valueOf(d10.z());
                                                if (d10.A()) {
                                                    lValueOf = Long.valueOf(d10.B());
                                                } else {
                                                    lValueOf = null;
                                                }
                                                aVar2.put(numValueOf6, lValueOf);
                                            }
                                        }
                                    }
                                    p080f0.a aVar13 = new p080f0.a();
                                    if (w10 != null && w10.F() != 0) {
                                        it7 = w10.E().iterator();
                                        while (it7.hasNext()) {
                                            y10 = (Y8) it7.next();
                                            if (!y10.y() && y10.B() > 0) {
                                                aVar13.put(Integer.valueOf(y10.z()), Long.valueOf(y10.C(y10.B() - 1)));
                                                map4 = map4;
                                                it7 = it7;
                                            }
                                        }
                                    }
                                    Map map8 = map4;
                                    if (w10 != null) {
                                        i10 = 0;
                                        while (i10 < w10.z() * 64) {
                                            if (t6.N((com.google.android.gms.internal.measurement.X1) w10.y(), i10)) {
                                                str10 = str13;
                                                c1178s3.c().o().c(num3, Integer.valueOf(i10), "Filter already evaluated. audience ID, filter ID");
                                                bitSet2.set(i10);
                                                if (t6.N((com.google.android.gms.internal.measurement.X1) w10.A(), i10)) {
                                                    bitSet.set(i10);
                                                }
                                                i10++;
                                                str13 = str10;
                                            } else {
                                                str10 = str13;
                                            }
                                            aVar2.remove(Integer.valueOf(i10));
                                            i10++;
                                            str13 = str10;
                                        }
                                    }
                                    String str212 = str13;
                                    W8 w15 = (W8) map3.get(num3);
                                    if (!zQ3 && zQ2 && (list3 = (List) map2.get(num3)) != null && this.f7275h != null && this.f7274g != null) {
                                        for (C1980z7 c1980z8 : list3) {
                                            int iZ2 = c1980z8.z();
                                            long jLongValue = this.f7275h.longValue() / 1000;
                                            if (c1980z8.H()) {
                                                jLongValue = this.f7274g.longValue() / 1000;
                                            }
                                            Integer numValueOf7 = Integer.valueOf(iZ2);
                                            if (aVar2.containsKey(numValueOf7)) {
                                                aVar2.put(numValueOf7, Long.valueOf(jLongValue));
                                            }
                                            if (aVar13.containsKey(numValueOf7)) {
                                                aVar13.put(numValueOf7, Long.valueOf(jLongValue));
                                            }
                                        }
                                    }
                                    this.f7273f.put(num3, new J6(this, this.f7271d, w15, bitSet, bitSet2, aVar2, aVar13, null));
                                    map3 = map3;
                                    str13 = str212;
                                    map4 = map8;
                                    str15 = str15;
                                    map2 = map2;
                                    str9 = str9;
                                }
                            }
                            str5 = str13;
                            str3 = str15;
                            str2 = str9;
                            str4 = str14;
                        } else {
                            str15 = "data";
                        }
                        if (cursorQuery2.moveToFirst()) {
                            mapEmptyMap = Collections.emptyMap();
                            cursorQuery2.close();
                            str9 = "audience_id";
                            str14 = "Database error querying filters. appId";
                            map3 = mapEmptyMap;
                        } else {
                            aVar5 = new p080f0.a();
                            while (true) {
                                i11 = cursorQuery2.getInt(0);
                                aVar5.put(Integer.valueOf(i11), (W8) ((V8) t6.T(W8.G(), cursorQuery2.getBlob(1))).p());
                                str9 = str16;
                                if (!cursorQuery2.moveToNext()) {
                                    break;
                                    break;
                                }
                                aVar5 = aVar5;
                                str16 = str9;
                                str14 = str14;
                            }
                            cursorQuery2.close();
                            map3 = aVar5;
                        }
                    } catch (SQLiteException e20) {
                        e = e20;
                        str9 = "audience_id";
                    }
                } catch (Throwable th5) {
                    th = th5;
                    cursor4 = cursorQuery2;
                    if (cursor4 != null) {
                        cursor4.close();
                    }
                    throw th;
                }
                cursorQuery2 = g6H5.Z().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str110}, null, null, null);
            } catch (SQLiteException e21) {
                e = e21;
                str9 = "audience_id";
                str14 = "Database error querying filters. appId";
                cursorQuery2 = null;
            } catch (Throwable th6) {
                th = th6;
                cursor4 = null;
            }
            map2 = mapEmptyMap2;
            com.google.android.gms.internal.measurement.G6 g6H7 = p6Var3.h0();
            C1178s3 c1178s7 = g6H7.f7124a;
            String str111 = this.f7271d;
            g6H7.i();
            g6H7.g();
            C3247p.e(str111);
            if (map3.isEmpty()) {
                p6Var = p6Var3;
            } else {
                HashSet<Integer> hashSet4 = new HashSet(map3.keySet());
                if (z12) {
                    String str213 = this.f7271d;
                    com.google.android.gms.internal.measurement.G6 g6H8 = p6Var3.h0();
                    str11 = this.f7271d;
                    g6H8.i();
                    g6H8.g();
                    C3247p.e(str11);
                    aVar3 = new p080f0.a();
                    sQLiteDatabaseZ = g6H8.Z();
                    cursorRawQuery = sQLiteDatabaseZ.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str11, str11});
                    if (cursorRawQuery.moveToFirst()) {
                        do {
                            numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                            list5 = (List) aVar3.get(numValueOf);
                            if (list5 == null) {
                                arrayList3 = new ArrayList();
                                aVar3.put(numValueOf, arrayList3);
                            } else {
                                arrayList3 = list5;
                            }
                            arrayList3.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                        } while (cursorRawQuery.moveToNext());
                    } else {
                        aVar3 = Collections.emptyMap();
                    }
                    cursorRawQuery.close();
                    r10 = aVar3;
                    C3247p.e(str213);
                    aVar4 = new p080f0.a();
                    if (!map3.isEmpty()) {
                        it8 = map3.keySet().iterator();
                        while (it8.hasNext()) {
                            num2 = (Integer) it8.next();
                            num2.getClass();
                            w11 = (W8) map3.get(num2);
                            list4 = (List) r10.get(num2);
                            if (list4 != null) {
                            }
                            r20 = r10;
                            p6Var2 = p6Var3;
                            aVar4.put(num2, w11);
                            it8 = it8;
                            r10 = r20;
                            p6Var3 = p6Var2;
                        }
                    }
                    p6Var = p6Var3;
                    map4 = aVar4;
                } else {
                    p6Var = p6Var3;
                    map4 = map3;
                }
                while (r18.hasNext()) {
                    num3.getClass();
                    w10 = (W8) map4.get(num3);
                    bitSet = new BitSet();
                    bitSet2 = new BitSet();
                    aVar2 = new p080f0.a();
                    if (w10 != null) {
                        while (r2.hasNext()) {
                            if (d10.y()) {
                                Integer numValueOf8 = Integer.valueOf(d10.z());
                                if (d10.A()) {
                                    lValueOf = Long.valueOf(d10.B());
                                } else {
                                    lValueOf = null;
                                }
                                aVar2.put(numValueOf8, lValueOf);
                            }
                        }
                    }
                    p080f0.a aVar14 = new p080f0.a();
                    if (w10 != null) {
                        it7 = w10.E().iterator();
                        while (it7.hasNext()) {
                            y10 = (Y8) it7.next();
                            if (!y10.y()) {
                            }
                        }
                    }
                    Map map9 = map4;
                    if (w10 != null) {
                        i10 = 0;
                        while (i10 < w10.z() * 64) {
                            if (t6.N((com.google.android.gms.internal.measurement.X1) w10.y(), i10)) {
                                str10 = str13;
                                c1178s3.c().o().c(num3, Integer.valueOf(i10), "Filter already evaluated. audience ID, filter ID");
                                bitSet2.set(i10);
                                if (t6.N((com.google.android.gms.internal.measurement.X1) w10.A(), i10)) {
                                    bitSet.set(i10);
                                }
                                i10++;
                                str13 = str10;
                            } else {
                                str10 = str13;
                            }
                            aVar2.remove(Integer.valueOf(i10));
                            i10++;
                            str13 = str10;
                        }
                    }
                    String str214 = str13;
                    W8 w16 = (W8) map3.get(num3);
                    if (!zQ3) {
                    }
                    this.f7273f.put(num3, new J6(this, this.f7271d, w16, bitSet, bitSet2, aVar2, aVar14, null));
                    map3 = map3;
                    str13 = str214;
                    map4 = map9;
                    str15 = str15;
                    map2 = map2;
                    str9 = str9;
                }
            }
            str5 = str13;
            str3 = str15;
            str2 = str9;
            str4 = str14;
        }
        String str215 = "Skipping failed audience ID";
        if (!list.isEmpty()) {
            k10 = new K6(this, null);
            p080f0.a aVar15 = new p080f0.a();
            it = list.iterator();
            while (it.hasNext()) {
                f10 = (F8) it.next();
                f8A = k10.a(f10, this.f7271d);
                if (f8A != null) {
                    C1209x c1209xU4 = p6Var.h0().U(this.f7271d, f10, f8A.E());
                    p6Var.h0().G(str12, c1209xU4);
                    if (c1178s3.n().q(null, C1198v2.f7757o1) && !z10) {
                        String strE = f8A.E();
                        Map mapEmptyMap3 = (Map) aVar15.get(strE);
                        if (mapEmptyMap3 == null) {
                            com.google.android.gms.internal.measurement.G6 g6H9 = p6Var.h0();
                            C1178s3 c1178s8 = g6H9.f7124a;
                            String str30 = this.f7271d;
                            g6H9.i();
                            g6H9.g();
                            C3247p.e(str30);
                            C3247p.e(strE);
                            p080f0.a aVar16 = new p080f0.a();
                            str2 = str2;
                            try {
                                try {
                                    it2 = it;
                                    try {
                                        cursorQuery = g6H9.Z().query("event_filters", new String[]{str2, str3}, "app_id=? AND event_name=?", new String[]{str30, strE}, null, null, null);
                                        try {
                                            try {
                                                if (cursorQuery.moveToFirst()) {
                                                    str6 = str12;
                                                    while (true) {
                                                        try {
                                                            try {
                                                                C1980z7 c1980z9 = (C1980z7) ((C1963y7) t6.T(C1980z7.K(), cursorQuery.getBlob(1))).p();
                                                                Integer numValueOf9 = Integer.valueOf(cursorQuery.getInt(0));
                                                                List list7 = (List) aVar16.get(numValueOf9);
                                                                if (list7 == null) {
                                                                    str2 = str2;
                                                                    try {
                                                                        arrayList = new ArrayList();
                                                                        aVar16.put(numValueOf9, arrayList);
                                                                    } catch (SQLiteException e22) {
                                                                        e = e22;
                                                                        L2 l2K = c1178s8.c().k();
                                                                        M2 m2P = N2.p(str30);
                                                                        str7 = str4;
                                                                        l2K.c(m2P, e, str7);
                                                                        mapEmptyMap3 = Collections.emptyMap();
                                                                        if (cursorQuery != null) {
                                                                            cursorQuery.close();
                                                                        }
                                                                    }
                                                                } else {
                                                                    str2 = str2;
                                                                    arrayList = list7;
                                                                }
                                                                arrayList.add(c1980z9);
                                                            } catch (IOException e23) {
                                                                str2 = str2;
                                                                c1178s8.c().k().c(N2.p(str30), e23, "Failed to merge filter. appId");
                                                            }
                                                            if (!cursorQuery.moveToNext()) {
                                                                break;
                                                            }
                                                            str2 = str2;
                                                        } catch (SQLiteException e24) {
                                                            e = e24;
                                                            str2 = str2;
                                                        }
                                                    }
                                                    cursorQuery.close();
                                                    mapEmptyMap3 = aVar16;
                                                } else {
                                                    str2 = str2;
                                                    str6 = str12;
                                                    mapEmptyMap3 = Collections.emptyMap();
                                                    cursorQuery.close();
                                                }
                                                str7 = str4;
                                            } catch (Throwable th7) {
                                                th = th7;
                                                cursor = cursorQuery;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                throw th;
                                            }
                                        } catch (SQLiteException e25) {
                                            e = e25;
                                            str2 = str2;
                                            str6 = str12;
                                        }
                                    } catch (SQLiteException e26) {
                                        e = e26;
                                        str6 = str12;
                                        cursorQuery = null;
                                        L2 l2K2 = c1178s8.c().k();
                                        M2 m2P2 = N2.p(str30);
                                        str7 = str4;
                                        l2K2.c(m2P2, e, str7);
                                        mapEmptyMap3 = Collections.emptyMap();
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        aVar15.put(strE, mapEmptyMap3);
                                        it3 = mapEmptyMap3.keySet().iterator();
                                        while (it3.hasNext()) {
                                            num = (Integer) it3.next();
                                            iIntValue = num.intValue();
                                            if (this.f7272e.contains(num)) {
                                                c1178s3.c().o().b(num, "Skipping failed audience ID");
                                            } else {
                                                it4 = ((List) mapEmptyMap3.get(num)).iterator();
                                                zH = true;
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        map = mapEmptyMap3;
                                                        it5 = it3;
                                                        aVar = aVar15;
                                                        break;
                                                    }
                                                    C1980z7 c1980z10 = (C1980z7) it4.next();
                                                    map = mapEmptyMap3;
                                                    c1046b = new C1046b(this, this.f7271d, iIntValue, c1980z10);
                                                    Long l11 = this.f7274g;
                                                    it5 = it3;
                                                    Long l12 = this.f7275h;
                                                    iZ = c1980z10.z();
                                                    aVar = aVar15;
                                                    j10 = (J6) this.f7273f.get(num);
                                                    if (j10 == null) {
                                                        z11 = false;
                                                    } else {
                                                        z11 = j10.f6938d.get(iZ);
                                                    }
                                                    zH = c1046b.h(l11, l12, f8A, c1209xU4.f7812c, c1209xU4, z11);
                                                    if (zH) {
                                                        this.f7272e.add(num);
                                                        break;
                                                    }
                                                    m(num).a(c1046b);
                                                    iIntValue = iIntValue;
                                                    mapEmptyMap3 = map;
                                                    it3 = it5;
                                                    aVar15 = aVar;
                                                    it4 = it4;
                                                }
                                                if (!zH) {
                                                    this.f7272e.add(num);
                                                }
                                                mapEmptyMap3 = map;
                                                it3 = it5;
                                                aVar15 = aVar;
                                            }
                                        }
                                        it = it2;
                                        k10 = k10;
                                        str12 = str6;
                                        str4 = str7;
                                    }
                                } catch (SQLiteException e27) {
                                    e = e27;
                                    it2 = it;
                                }
                                aVar15.put(strE, mapEmptyMap3);
                            } catch (Throwable th8) {
                                th = th8;
                                cursor = null;
                            }
                        } else {
                            it2 = it;
                            str6 = str12;
                            str7 = str4;
                        }
                        it3 = mapEmptyMap3.keySet().iterator();
                        while (it3.hasNext()) {
                            num = (Integer) it3.next();
                            iIntValue = num.intValue();
                            if (this.f7272e.contains(num)) {
                                c1178s3.c().o().b(num, "Skipping failed audience ID");
                            } else {
                                it4 = ((List) mapEmptyMap3.get(num)).iterator();
                                zH = true;
                                while (true) {
                                    if (it4.hasNext()) {
                                        map = mapEmptyMap3;
                                        it5 = it3;
                                        aVar = aVar15;
                                        break;
                                    }
                                    C1980z7 c1980z11 = (C1980z7) it4.next();
                                    map = mapEmptyMap3;
                                    c1046b = new C1046b(this, this.f7271d, iIntValue, c1980z11);
                                    Long l13 = this.f7274g;
                                    it5 = it3;
                                    Long l14 = this.f7275h;
                                    iZ = c1980z11.z();
                                    aVar = aVar15;
                                    j10 = (J6) this.f7273f.get(num);
                                    if (j10 == null) {
                                        z11 = false;
                                    } else {
                                        z11 = j10.f6938d.get(iZ);
                                    }
                                    zH = c1046b.h(l13, l14, f8A, c1209xU4.f7812c, c1209xU4, z11);
                                    if (zH) {
                                        this.f7272e.add(num);
                                        break;
                                    }
                                    m(num).a(c1046b);
                                    iIntValue = iIntValue;
                                    mapEmptyMap3 = map;
                                    it3 = it5;
                                    aVar15 = aVar;
                                    it4 = it4;
                                }
                                if (!zH) {
                                    this.f7272e.add(num);
                                }
                                mapEmptyMap3 = map;
                                it3 = it5;
                                aVar15 = aVar;
                            }
                        }
                        it = it2;
                        k10 = k10;
                        str12 = str6;
                        str4 = str7;
                    }
                }
            }
        }
        String str216 = str4;
        if (!c1178s3.n().q(null, C1198v2.f7757o1) || z10) {
            return new ArrayList();
        }
        if (!list2.isEmpty()) {
            p080f0.a aVar17 = new p080f0.a();
            Iterator it12 = list2.iterator();
            while (it12.hasNext()) {
                C1644f9 c1644f9 = (C1644f9) it12.next();
                String strA = c1644f9.A();
                Map mapEmptyMap4 = (Map) aVar17.get(strA);
                if (mapEmptyMap4 == null) {
                    com.google.android.gms.internal.measurement.G6 g6H10 = p6Var.h0();
                    C1178s3 c1178s9 = g6H10.f7124a;
                    String str31 = this.f7271d;
                    g6H10.i();
                    g6H10.g();
                    C3247p.e(str31);
                    C3247p.e(strA);
                    p080f0.a aVar18 = new p080f0.a();
                    str8 = str2;
                    try {
                        Cursor cursorQuery4 = g6H10.Z().query("property_filters", new String[]{str8, str3}, "app_id=? AND property_name=?", new String[]{str31, strA}, null, null, null);
                        try {
                            try {
                                if (cursorQuery4.moveToFirst()) {
                                    while (true) {
                                        try {
                                            G7 g10 = (G7) ((F7) t6.T(G7.G(), cursorQuery4.getBlob(1))).p();
                                            Integer numValueOf10 = Integer.valueOf(cursorQuery4.getInt(0));
                                            List list8 = (List) aVar18.get(numValueOf10);
                                            if (list8 == null) {
                                                it6 = it12;
                                                try {
                                                    arrayList2 = new ArrayList();
                                                    aVar18.put(numValueOf10, arrayList2);
                                                } catch (SQLiteException e28) {
                                                    e = e28;
                                                    cursor3 = cursorQuery4;
                                                    try {
                                                        c1178s9.c().k().c(N2.p(str31), e, str216);
                                                        mapEmptyMap4 = Collections.emptyMap();
                                                        if (cursor3 != null) {
                                                            cursor3.close();
                                                        }
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                        cursor2 = cursor3;
                                                        if (cursor2 != null) {
                                                            cursor2.close();
                                                        }
                                                        throw th;
                                                    }
                                                }
                                            } else {
                                                it6 = it12;
                                                arrayList2 = list8;
                                            }
                                            arrayList2.add(g10);
                                        } catch (IOException e29) {
                                            it6 = it12;
                                            c1178s9.c().k().c(N2.p(str31), e29, "Failed to merge filter");
                                        }
                                        if (!cursorQuery4.moveToNext()) {
                                            break;
                                        }
                                        it12 = it6;
                                        aVar18 = aVar18;
                                    }
                                    cursorQuery4.close();
                                    mapEmptyMap4 = aVar18;
                                } else {
                                    it6 = it12;
                                    mapEmptyMap4 = Collections.emptyMap();
                                    cursorQuery4.close();
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                cursor2 = cursorQuery4;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e30) {
                            e = e30;
                            it6 = it12;
                        }
                    } catch (SQLiteException e31) {
                        e = e31;
                        it6 = it12;
                        cursor3 = null;
                    } catch (Throwable th11) {
                        th = th11;
                        cursor2 = null;
                    }
                    aVar17.put(strA, mapEmptyMap4);
                } else {
                    it6 = it12;
                    str8 = str2;
                }
                for (Integer num4 : mapEmptyMap4.keySet()) {
                    int iIntValue2 = num4.intValue();
                    if (this.f7272e.contains(num4)) {
                        c1178s3.c().o().b(num4, str215);
                        break;
                    }
                    Iterator it13 = ((List) mapEmptyMap4.get(num4)).iterator();
                    boolean zH2 = true;
                    while (true) {
                        if (it13.hasNext()) {
                            G7 g11 = (G7) it13.next();
                            if (Log.isLoggable(c1178s3.c().r(), 2)) {
                                c1178s3.c().o().d("Evaluating filter. audience, filter, property", num4, g11.y() ? Integer.valueOf(g11.z()) : null, c1178s3.o().c(g11.A()));
                                c1178s3.c().o().b(p6Var.k0().K(g11), "Filter definition");
                            } else {
                                mapEmptyMap4 = mapEmptyMap4;
                            }
                            if (!g11.y() || g11.z() > 256) {
                                c1178s3.c().l().c(N2.p(this.f7271d), String.valueOf(g11.y() ? Integer.valueOf(g11.z()) : null), "Invalid property filter ID. appId, id");
                                this.f7272e.add(num4);
                                mapEmptyMap4 = mapEmptyMap4;
                                str215 = str215;
                            } else {
                                C1062d c1062d = new C1062d(this, this.f7271d, iIntValue2, g11);
                                Long l15 = this.f7274g;
                                Long l16 = this.f7275h;
                                int iZ3 = g11.z();
                                J6 j11 = (J6) this.f7273f.get(num4);
                                zH2 = c1062d.h(l15, l16, c1644f9, j11 == null ? false : j11.f6938d.get(iZ3));
                                if (zH2) {
                                    m(num4).a(c1062d);
                                    mapEmptyMap4 = mapEmptyMap4;
                                    str215 = str215;
                                } else {
                                    this.f7272e.add(num4);
                                }
                            }
                        } else {
                            mapEmptyMap4 = mapEmptyMap4;
                            str215 = str215;
                        }
                        if (!zH2) {
                            this.f7272e.add(num4);
                        }
                        mapEmptyMap4 = mapEmptyMap4;
                        str215 = str215;
                    }
                }
                it12 = it6;
                str2 = str8;
            }
        }
        String str32 = str2;
        ArrayList arrayList7 = new ArrayList();
        Set<Integer> setKeySet = this.f7273f.keySet();
        setKeySet.removeAll(this.f7272e);
        for (Integer num5 : setKeySet) {
            int iIntValue3 = num5.intValue();
            J6 j12 = (J6) this.f7273f.get(num5);
            C3247p.h(j12);
            C1913v8 c1913v8B = j12.b(iIntValue3);
            arrayList7.add(c1913v8B);
            com.google.android.gms.internal.measurement.G6 g6H11 = p6Var.h0();
            C1178s3 c1178s10 = g6H11.f7124a;
            String str33 = this.f7271d;
            W8 w8A = c1913v8B.A();
            g6H11.i();
            g6H11.g();
            C3247p.e(str33);
            C3247p.h(w8A);
            byte[] bArrB = w8A.b();
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put(HiAnalyticsConstant.BI_KEY_APP_ID, str33);
            contentValues2.put(str32, num5);
            String str34 = str5;
            contentValues2.put(str34, bArrB);
            try {
                try {
                    if (g6H11.Z().insertWithOnConflict("audience_filter_values", null, contentValues2, 5) == -1) {
                        c1178s10.c().k().b(N2.p(str33), "Failed to insert filter results (got -1). appId");
                    }
                } catch (SQLiteException e32) {
                    e = e32;
                    c1178s10.c().k().c(N2.p(str33), e, "Error storing filter results. appId");
                }
            } catch (SQLiteException e33) {
                e = e33;
            }
            str5 = str34;
        }
        return arrayList7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final J6 m(Integer num) {
        if (this.f7273f.containsKey(num)) {
            return (J6) this.f7273f.get(num);
        }
        J6 j10 = new J6(this, this.f7271d, null);
        this.f7273f.put(num, j10);
        return j10;
    }
}
