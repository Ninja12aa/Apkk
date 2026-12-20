package com.medallia.digital.mobilesdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes3.dex */
class s8 extends g1<b0> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f24396a = "userJourney";

    class a extends HashMap<String, String> {
        a() {
            put("sessionId", "TEXT");
            put(AppMeasurementSdk.ConditionalUserProperty.NAME, "TEXT");
            put("value", "TEXT");
            put("valueType", "TEXT");
            put("lifetime", "TEXT");
            put("timestamp", "INTEGER");
            put("groupType", "TEXT");
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24398a;

        static {
            int[] iArr = new int[d.values().length];
            f24398a = iArr;
            try {
                iArr[d.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24398a[d.ALL_DESC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24398a[d.SESSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24398a[d.EVENTS_SESSION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24398a[d.DISTINCT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f24398a[d.DISTINCT_SESSION_COLLECTORS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f24398a[d.CUSTOM_PARAMS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f24398a[d.CUSTOM_PARAMS_SESSION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        private static final String f24399a = "sessionId";

        /* renamed from: b, reason: collision with root package name */
        private static final String f24400b = "name";

        /* renamed from: c, reason: collision with root package name */
        private static final String f24401c = "value";

        /* renamed from: d, reason: collision with root package name */
        private static final String f24402d = "valueType";

        /* renamed from: e, reason: collision with root package name */
        private static final String f24403e = "lifetime";

        /* renamed from: f, reason: collision with root package name */
        private static final String f24404f = "timestamp";

        /* renamed from: g, reason: collision with root package name */
        private static final String f24405g = "groupType";

        private c() {
        }
    }

    enum d {
        ALL,
        ALL_DESC,
        SESSION,
        EVENTS_SESSION,
        DISTINCT,
        DISTINCT_SESSION_COLLECTORS,
        CUSTOM_PARAMS,
        CUSTOM_PARAMS_SESSION
    }

    s8() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ContentValues b(b0 b0Var) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("sessionId", b0Var.g());
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.NAME, b0Var.getName());
        contentValues.put("value", b0Var.i() == null ? null : b0Var.i().toString());
        contentValues.put("valueType", b0Var.j() == null ? null : b0Var.j().name());
        contentValues.put("timestamp", Long.valueOf(b0Var.h()));
        contentValues.put("lifetime", b0Var.f() == null ? null : b0Var.f().name());
        contentValues.put("groupType", b0Var.e() != null ? b0Var.e().name() : null);
        return contentValues;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected long b() {
        try {
            return DatabaseUtils.queryNumEntries(e1.a().getWritableDatabase(), f24396a);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x010c  */
    @Override // com.medallia.digital.mobilesdk.g1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected ArrayList<b0> c(Object... objArr) {
        SQLiteDatabase readableDatabase;
        String d10;
        String[] strArr;
        String str;
        String str2;
        String str3;
        String str4;
        String[] strArr2;
        Cursor query;
        ArrayList<b0> arrayList = new ArrayList<>();
        if (objArr != null && objArr.length > 0) {
            Object obj = objArr[0];
            if (obj instanceof d) {
                switch (b.f24398a[((d) obj).ordinal()]) {
                    case 2:
                        readableDatabase = e1.a().getReadableDatabase();
                        d10 = d();
                        strArr = null;
                        str = null;
                        strArr2 = null;
                        str4 = null;
                        str3 = null;
                        str2 = "timestamp DESC";
                        query = readableDatabase.query(d10, strArr, str, strArr2, str4, str3, str2);
                        break;
                    case 3:
                        query = e1.a().getReadableDatabase().query(d(), null, "sessionId=?", new String[]{String.valueOf(objArr[1])}, null, null, "timestamp ASC");
                        break;
                    case 4:
                        query = e1.a().getReadableDatabase().query(d(), null, "sessionId=? AND groupType != collector", new String[]{String.valueOf(objArr[1])}, null, null, "timestamp ASC", null);
                        break;
                    case 5:
                        query = e1.a().getReadableDatabase().query(true, d(), null, null, null, AppMeasurementSdk.ConditionalUserProperty.NAME, null, "timestamp ASC", null);
                        break;
                    case 6:
                        query = e1.a().getReadableDatabase().query(true, d(), null, "sessionId=? AND groupType == collector", new String[]{String.valueOf(objArr[1])}, null, null, "timestamp ASC", null);
                        break;
                    case 7:
                        readableDatabase = e1.a().getReadableDatabase();
                        d10 = d();
                        strArr = null;
                        str = "name='CustomParameters'";
                        strArr2 = null;
                        str4 = null;
                        str3 = null;
                        str2 = "timestamp ASC";
                        query = readableDatabase.query(d10, strArr, str, strArr2, str4, str3, str2);
                        break;
                    case 8:
                        query = e1.a().getReadableDatabase().query(d(), null, "name='CustomParameters' AND sessionId=?", new String[]{String.valueOf(objArr[1])}, null, null, "timestamp ASC");
                        break;
                }
                if (query != null) {
                    if (query.moveToFirst()) {
                        do {
                            arrayList.add(new b0(query.getString(query.getColumnIndex("value")), GroupType.valueOf(query.getString(query.getColumnIndex("groupType"))), Lifetime.valueOf(query.getString(query.getColumnIndex("lifetime"))), ValueType.fromString(query.getString(query.getColumnIndex("valueType"))), query.getString(query.getColumnIndex(AppMeasurementSdk.ConditionalUserProperty.NAME)), query.getLong(query.getColumnIndex("timestamp")), query.getString(query.getColumnIndex("sessionId"))));
                        } while (query.moveToNext());
                    }
                    query.close();
                }
                return arrayList;
            }
            query = null;
            if (query != null) {
            }
            return arrayList;
        }
        readableDatabase = e1.a().getReadableDatabase();
        d10 = d();
        strArr = null;
        str = null;
        strArr2 = null;
        str4 = null;
        str3 = null;
        str2 = "timestamp ASC";
        query = readableDatabase.query(d10, strArr, str, strArr2, str4, str3, str2);
        if (query != null) {
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public b0 b(Object... objArr) {
        return null;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected String e() {
        return "timestamp";
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected boolean a(Object... objArr) {
        String[] strArr;
        String str;
        if (objArr != null && objArr.length != 0) {
            Object obj = objArr[0];
            Lifetime lifetime = Lifetime.Session;
            Lifetime lifetime2 = obj instanceof Lifetime ? (Lifetime) obj : lifetime;
            if (lifetime2 != Lifetime.Forever) {
                strArr = new String[]{lifetime2.name()};
                str = "lifetime=?";
                if (objArr.length > 1) {
                    Object obj2 = objArr[1];
                    if (obj2 instanceof GroupType) {
                        str = "lifetime=? AND groupType!=?";
                        strArr = new String[]{lifetime2.name(), ((GroupType) obj2).name()};
                    }
                }
                if (lifetime2 == Lifetime.Application) {
                    str = str + " OR lifetime=?";
                    strArr = strArr.length > 1 ? new String[]{lifetime2.name(), strArr[1], lifetime.name()} : new String[]{lifetime2.name(), lifetime.name()};
                }
            } else {
                strArr = null;
                str = null;
            }
            r0 = e1.a().getWritableDatabase().delete(d(), str, strArr) > 0;
            if (r0) {
                z3.e("Delete records by criterion " + lifetime2.name());
            }
            a(!r0, "delete by " + lifetime2.name() + " criterion");
        }
        return r0;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected HashMap<String, String> c() {
        return new a();
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected String d() {
        return f24396a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    /* renamed from: c, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean d(b0 b0Var) {
        return e1.a().getWritableDatabase().update(d(), b(b0Var), "name=?", new String[]{b0Var.getName()}) > 0 || super.c((s8) b0Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    /* renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean c(b0 b0Var) {
        if (!TextUtils.isEmpty(b0Var.g()) && b0Var.h() > 0) {
            return super.c((s8) b0Var);
        }
        a(true, "insert (invalid data from event) - " + b0Var);
        return false;
    }
}
