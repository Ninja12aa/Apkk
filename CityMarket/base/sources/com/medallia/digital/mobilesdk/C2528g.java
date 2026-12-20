package com.medallia.digital.mobilesdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.text.TextUtils;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2528g extends AbstractC2559l0<C2552k> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f24739c = "analyticsEvents";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f24740d = 5000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f24741e = 50;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f24742a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f24743b = false;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.g$a */
    public class a extends HashMap<String, String> {
        public a() {
            put("sessionId", "TEXT");
            put(Constants.NAME, "TEXT");
            put("lifetime", "TEXT");
            put(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, "INTEGER");
            put("groupType", "TEXT");
            put("event", "TEXT");
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.g$b */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f24745a = "sessionId";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f24746b = "name";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f24747c = "lifetime";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f24748d = "timestamp";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f24749e = "groupType";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f24750f = "event";

        private b() {
        }
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ContentValues b(C2552k c2552k) {
        ContentValues contentValues = new ContentValues();
        if (c2552k != null) {
            contentValues.put("sessionId", c2552k.e());
            contentValues.put(Constants.NAME, c2552k.a());
            contentValues.put(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, Long.valueOf(c2552k.f()));
            contentValues.put("lifetime", c2552k.c() == null ? null : c2552k.c().name());
            contentValues.put("groupType", c2552k.b() == null ? null : c2552k.b().name());
            contentValues.put("event", c2552k.d() != null ? c2552k.d().toString() : null);
        }
        return contentValues;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public boolean a(Object... objArr) {
        String[] strArr;
        long jLongValue;
        String strConcat;
        boolean z10 = false;
        if (objArr != null && objArr.length != 0) {
            Object obj = objArr[0];
            long jLongValue2 = -1;
            if (obj instanceof Long) {
                jLongValue = ((Long) obj).longValue();
                strArr = new String[]{String.valueOf(jLongValue)};
                strConcat = "timestamp<=?";
            } else {
                strArr = null;
                jLongValue = -1;
                strConcat = null;
            }
            if (objArr.length > 1) {
                Object obj2 = objArr[1];
                if (obj2 instanceof Long) {
                    jLongValue2 = ((Long) obj2).longValue();
                    if (strConcat == null) {
                        strArr = new String[]{String.valueOf(jLongValue2)};
                        strConcat = "timestamp>=?";
                    } else {
                        strConcat = strConcat.concat(" AND timestamp>=?");
                        strArr = (strArr == null || strArr.length <= 0) ? new String[]{String.valueOf(jLongValue2)} : new String[]{strArr[0], String.valueOf(jLongValue2)};
                    }
                }
            }
            String[] strArr2 = strArr;
            String str = strConcat;
            z10 = C2541i0.a().getWritableDatabase().delete(d(), str, strArr2) > 0;
            if (z10) {
                StringBuilder sbM = android.support.v4.media.session.c.m(jLongValue2, "Delete Analytics records from timestamp ", " to timestamp ");
                sbM.append(jLongValue);
                J1.e(sbM.toString());
            }
            a(!z10, "delete " + (!z10 ? C2541i0.a().getReadableDatabase().query(d(), null, str, strArr2, null, null, "timestamp ASC", null).getCount() : -1) + " analytics records from timestamp " + jLongValue2 + " to timestamp " + jLongValue);
        }
        return z10;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public long b() {
        try {
            return DatabaseUtils.queryNumEntries(C2541i0.a().getWritableDatabase(), f24739c);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return 0L;
        }
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean c(C2552k c2552k) {
        if (TextUtils.isEmpty(c2552k.e()) || c2552k.f() <= 0) {
            a(true, "insert (invalid data from analytics) - " + c2552k);
            return false;
        }
        boolean zC = super.c(c2552k);
        if (zC) {
            this.f24742a++;
        } else {
            this.f24742a = 0;
        }
        f();
        return zC;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public ArrayList<C2552k> c(Object... objArr) {
        String strL;
        String[] strArr;
        String str;
        String[] strArr2;
        Object obj;
        Object obj2;
        ArrayList<C2552k> arrayList = new ArrayList<>();
        String strValueOf = null;
        if (objArr == null || objArr.length <= 0) {
            strL = null;
            strArr = null;
        } else {
            Object obj3 = objArr[0];
            if (obj3 instanceof Long) {
                strArr = new String[]{String.valueOf(((Long) obj3).longValue())};
                strL = "timestamp<=?";
            } else {
                strL = null;
                strArr = null;
            }
        }
        if (objArr == null || objArr.length <= 1 || (obj2 = objArr[1]) == null || !(obj2 instanceof Long)) {
            str = strL;
            strArr2 = strArr;
        } else {
            long jLongValue = ((Long) obj2).longValue();
            strL = androidx.camera.camera2.pipe.internal.j.l(strL, " AND timestamp>?");
            if (strArr == null || strArr.length <= 0) {
                strArr = new String[]{String.valueOf(jLongValue)};
                str = strL;
                strArr2 = strArr;
            } else {
                str = strL;
                strArr2 = new String[]{strArr[0], String.valueOf(jLongValue)};
            }
        }
        if (objArr != null && objArr.length > 2 && (obj = objArr[2]) != null && (obj instanceof Integer)) {
            strValueOf = String.valueOf(obj);
        }
        Cursor cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, str, strArr2, null, null, "timestamp ASC", strValueOf);
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                do {
                    arrayList.add(new C2552k(cursorQuery.getString(cursorQuery.getColumnIndex("event")), GroupType.valueOf(cursorQuery.getString(cursorQuery.getColumnIndex("groupType"))), Lifetime.valueOf(cursorQuery.getString(cursorQuery.getColumnIndex("lifetime"))), cursorQuery.getString(cursorQuery.getColumnIndex(Constants.NAME)), cursorQuery.getLong(cursorQuery.getColumnIndex(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP)), cursorQuery.getString(cursorQuery.getColumnIndex("sessionId"))));
                } while (cursorQuery.moveToNext());
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public HashMap<String, String> c() {
        return new a();
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    /* JADX INFO: renamed from: c, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean d(C2552k c2552k) {
        return C2541i0.a().getWritableDatabase().update(d(), b(c2552k), "name=?", new String[]{c2552k.a()}) > 0 || super.c(c2552k);
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C2552k b(Object... objArr) {
        return null;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public String d() {
        return f24739c;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public String e() {
        return io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP;
    }

    public void f() {
        Double maxDbFileSizeInMb;
        Integer numValueOf;
        String strA;
        if (this.f24742a >= 50) {
            this.f24742a = 0;
            try {
                maxDbFileSizeInMb = V.c().a().getSdkConfiguration().getMedalliaDigitalBrain().getMaxDbFileSizeInMb();
            } catch (Exception unused) {
                J1.b("Unable to get maxDbFileSize from config");
                maxDbFileSizeInMb = null;
            }
            try {
                numValueOf = V.c().a().getSdkConfiguration().getMedalliaDigitalBrain().getMaxTableRecordsBeforeClean();
            } catch (Exception unused2) {
                J1.b("Unable to get maxRecordsBeforeClean from config");
                numValueOf = null;
            }
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(f24740d);
            }
            if (C2541i0.a().a(maxDbFileSizeInMb)) {
                J1.b("DB file max size reached");
                if (b() < numValueOf.intValue() || this.f24743b || (strA = C2638z3.b().a(C2638z3.a.SESSION_ID, (String) null)) == null) {
                    return;
                }
                C2541i0.a().getWritableDatabase().delete(d(), "sessionId != ?", new String[]{strA});
                this.f24743b = true;
                J1.b("Older sessions analytics events deletion triggered. Where clause: sessionId != ?, Args: ".concat(strA));
            }
        }
    }
}
