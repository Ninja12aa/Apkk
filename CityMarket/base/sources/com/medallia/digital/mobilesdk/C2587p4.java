package com.medallia.digital.mobilesdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.text.TextUtils;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.p4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2587p4 extends AbstractC2559l0<B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f25227a = "userJourney";

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.p4$a */
    public class a extends HashMap<String, String> {
        public a() {
            put("sessionId", "TEXT");
            put(Constants.NAME, "TEXT");
            put("value", "TEXT");
            put("valueType", "TEXT");
            put("lifetime", "TEXT");
            put(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, "INTEGER");
            put("groupType", "TEXT");
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.p4$b */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f25229a = "sessionId";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f25230b = "name";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f25231c = "value";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f25232d = "valueType";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f25233e = "lifetime";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f25234f = "timestamp";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f25235g = "groupType";

        private b() {
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.p4$c */
    public enum c {
        ALL,
        ALL_DESC,
        SESSION,
        EVENTS_SESSION,
        DISTINCT_LATEST_NO_CP,
        DISTINCT_SESSION_COLLECTORS,
        CUSTOM_PARAMS_DESC,
        CUSTOM_PARAMS_SESSION
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ContentValues b(B b10) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("sessionId", b10.g());
        contentValues.put(Constants.NAME, b10.getName());
        contentValues.put("value", b10.i() == null ? null : b10.i().toString());
        contentValues.put("valueType", b10.j() == null ? null : b10.j().name());
        contentValues.put(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, Long.valueOf(b10.h()));
        contentValues.put("lifetime", b10.f() == null ? null : b10.f().name());
        contentValues.put("groupType", b10.e() != null ? b10.e().name() : null);
        return contentValues;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public boolean a(Object... objArr) {
        String strL;
        String[] strArr;
        boolean z10 = false;
        if (objArr != null && objArr.length != 0) {
            Object obj = objArr[0];
            Lifetime lifetime = Lifetime.Session;
            Lifetime lifetime2 = obj instanceof Lifetime ? (Lifetime) obj : lifetime;
            if (lifetime2 != Lifetime.Forever) {
                strArr = new String[]{lifetime2.name()};
                if (objArr.length > 1) {
                    Object obj2 = objArr[1];
                    if (obj2 instanceof GroupType) {
                        strArr = new String[]{lifetime2.name(), ((GroupType) obj2).name()};
                        strL = "lifetime=? AND groupType!=?";
                    } else {
                        strL = "lifetime=?";
                    }
                } else {
                    strL = "lifetime=?";
                }
                if (lifetime2 == Lifetime.Application) {
                    strL = androidx.camera.camera2.pipe.internal.j.l(strL, " OR lifetime=?");
                    strArr = strArr.length > 1 ? new String[]{lifetime2.name(), strArr[1], lifetime.name()} : new String[]{lifetime2.name(), lifetime.name()};
                }
            } else {
                strL = null;
                strArr = null;
            }
            z10 = C2541i0.a().getWritableDatabase().delete(d(), strL, strArr) > 0;
            if (z10) {
                J1.e("Delete records by criterion " + lifetime2.name());
            }
            a(!z10, "delete by " + lifetime2.name() + " criterion");
        }
        return z10;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public long b() {
        try {
            return DatabaseUtils.queryNumEntries(C2541i0.a().getWritableDatabase(), f25227a);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return 0L;
        }
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean c(B b10) {
        if (!TextUtils.isEmpty(b10.g()) && b10.h() > 0) {
            return super.c(b10);
        }
        a(true, "insert (invalid data from event) - " + b10);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0127  */
    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public ArrayList<B> c(Object... objArr) {
        Cursor cursorQuery;
        ArrayList<B> arrayList = new ArrayList<>();
        if (objArr == null || objArr.length <= 0) {
            cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, null, null, null, null, "timestamp ASC");
        } else {
            if (objArr[0] instanceof c) {
                switch ((c) r2) {
                    case ALL:
                        cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, null, null, null, null, "timestamp ASC");
                        break;
                    case ALL_DESC:
                        cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, null, null, null, null, "timestamp DESC");
                        break;
                    case SESSION:
                        cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, "sessionId=?", new String[]{String.valueOf(objArr[1])}, null, null, "timestamp ASC");
                        break;
                    case EVENTS_SESSION:
                        cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, "sessionId=? AND groupType != collector", new String[]{String.valueOf(objArr[1])}, null, null, "timestamp ASC", null);
                        break;
                    case DISTINCT_LATEST_NO_CP:
                        cursorQuery = C2541i0.a().getReadableDatabase().query(true, d(), null, androidx.camera.camera2.pipe.internal.j.n("name != ? AND timestamp = (SELECT MAX(timestamp) FROM ", d(), " AS record WHERE record.name = ", d(), ".name)"), new String[]{"CustomParameters"}, Constants.NAME, null, null, null);
                        break;
                    case DISTINCT_SESSION_COLLECTORS:
                        cursorQuery = C2541i0.a().getReadableDatabase().query(true, d(), null, "sessionId=? AND groupType == collector", new String[]{String.valueOf(objArr[1])}, null, null, "timestamp ASC", null);
                        break;
                    case CUSTOM_PARAMS_DESC:
                        cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, "name='CustomParameters'", null, null, null, "timestamp DESC");
                        break;
                    case CUSTOM_PARAMS_SESSION:
                        cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, "name='CustomParameters' AND sessionId=?", new String[]{String.valueOf(objArr[1])}, null, null, "timestamp ASC");
                        break;
                    default:
                        cursorQuery = null;
                        break;
                }
            } else {
                cursorQuery = null;
            }
        }
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                do {
                    arrayList.add(new B(cursorQuery.getString(cursorQuery.getColumnIndex("value")), GroupType.valueOf(cursorQuery.getString(cursorQuery.getColumnIndex("groupType"))), Lifetime.valueOf(cursorQuery.getString(cursorQuery.getColumnIndex("lifetime"))), ValueType.fromString(cursorQuery.getString(cursorQuery.getColumnIndex("valueType"))), cursorQuery.getString(cursorQuery.getColumnIndex(Constants.NAME)), cursorQuery.getLong(cursorQuery.getColumnIndex(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP)), cursorQuery.getString(cursorQuery.getColumnIndex("sessionId"))));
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
    public boolean d(B b10) {
        StringBuilder sb2 = new StringBuilder("name=?");
        ArrayList arrayList = new ArrayList();
        arrayList.add(b10.getName());
        if (b10 instanceof C2539h4) {
            sb2.append(" AND value=?");
            C2539h4 c2539h4 = (C2539h4) b10;
            arrayList.add("Name: " + c2539h4.n() + " Value: " + c2539h4.m());
        }
        return C2541i0.a().getWritableDatabase().update(d(), b(b10), sb2.toString(), (String[]) arrayList.toArray(new String[0])) > 0 || super.c(b10);
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public B b(Object... objArr) {
        return null;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public String d() {
        return f25227a;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public String e() {
        return io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP;
    }
}
