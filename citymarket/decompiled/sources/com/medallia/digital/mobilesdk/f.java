package com.medallia.digital.mobilesdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.text.TextUtils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.messaging.Constants;
import com.medallia.digital.mobilesdk.c7;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes3.dex */
class f extends g1<i> {

    /* renamed from: c, reason: collision with root package name */
    private static final String f23363c = "analyticsEvents";

    /* renamed from: d, reason: collision with root package name */
    private static final int f23364d = 5000;

    /* renamed from: e, reason: collision with root package name */
    private static final int f23365e = 50;

    /* renamed from: a, reason: collision with root package name */
    private int f23366a = 0;

    /* renamed from: b, reason: collision with root package name */
    private boolean f23367b = false;

    class a extends HashMap<String, String> {
        a() {
            put("sessionId", "TEXT");
            put(AppMeasurementSdk.ConditionalUserProperty.NAME, "TEXT");
            put("lifetime", "TEXT");
            put("timestamp", "INTEGER");
            put("groupType", "TEXT");
            put(Constants.FirelogAnalytics.PARAM_EVENT, "TEXT");
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final String f23369a = "sessionId";

        /* renamed from: b, reason: collision with root package name */
        private static final String f23370b = "name";

        /* renamed from: c, reason: collision with root package name */
        private static final String f23371c = "lifetime";

        /* renamed from: d, reason: collision with root package name */
        private static final String f23372d = "timestamp";

        /* renamed from: e, reason: collision with root package name */
        private static final String f23373e = "groupType";

        /* renamed from: f, reason: collision with root package name */
        private static final String f23374f = "event";

        private b() {
        }
    }

    f() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ContentValues b(i iVar) {
        ContentValues contentValues = new ContentValues();
        if (iVar != null) {
            contentValues.put("sessionId", iVar.e());
            contentValues.put(AppMeasurementSdk.ConditionalUserProperty.NAME, iVar.a());
            contentValues.put("timestamp", Long.valueOf(iVar.f()));
            contentValues.put("lifetime", iVar.c() == null ? null : iVar.c().name());
            contentValues.put("groupType", iVar.b() == null ? null : iVar.b().name());
            contentValues.put(Constants.FirelogAnalytics.PARAM_EVENT, iVar.d() != null ? iVar.d().toString() : null);
        }
        return contentValues;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected long b() {
        try {
            return DatabaseUtils.queryNumEntries(e1.a().getWritableDatabase(), f23363c);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
    @Override // com.medallia.digital.mobilesdk.g1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected ArrayList<i> c(Object... objArr) {
        String[] strArr;
        String str;
        Cursor query;
        Object obj;
        Object obj2;
        ArrayList<i> arrayList = new ArrayList<>();
        String str2 = null;
        if (objArr != null && objArr.length > 0) {
            Object obj3 = objArr[0];
            if (obj3 instanceof Long) {
                strArr = new String[]{String.valueOf(((Long) obj3).longValue())};
                str = "timestamp<=?";
                if (objArr != null && objArr.length > 1 && (obj2 = objArr[1]) != null && (obj2 instanceof Long)) {
                    long longValue = ((Long) obj2).longValue();
                    str = str + " AND timestamp>?";
                    strArr = (strArr != null || strArr.length <= 0) ? new String[]{String.valueOf(longValue)} : new String[]{strArr[0], String.valueOf(longValue)};
                }
                String[] strArr2 = strArr;
                String str3 = str;
                if (objArr != null && objArr.length > 2 && (obj = objArr[2]) != null && (obj instanceof Integer)) {
                    str2 = String.valueOf(obj);
                }
                query = e1.a().getReadableDatabase().query(d(), null, str3, strArr2, null, null, "timestamp ASC", str2);
                if (query != null) {
                    if (query.moveToFirst()) {
                        do {
                            arrayList.add(new i(query.getString(query.getColumnIndex(Constants.FirelogAnalytics.PARAM_EVENT)), GroupType.valueOf(query.getString(query.getColumnIndex("groupType"))), Lifetime.valueOf(query.getString(query.getColumnIndex("lifetime"))), query.getString(query.getColumnIndex(AppMeasurementSdk.ConditionalUserProperty.NAME)), query.getLong(query.getColumnIndex("timestamp")), query.getString(query.getColumnIndex("sessionId"))));
                        } while (query.moveToNext());
                    }
                    query.close();
                }
                return arrayList;
            }
        }
        strArr = null;
        str = null;
        if (objArr != null) {
            long longValue2 = ((Long) obj2).longValue();
            str = str + " AND timestamp>?";
            if (strArr != null) {
            }
        }
        String[] strArr22 = strArr;
        String str32 = str;
        if (objArr != null) {
            str2 = String.valueOf(obj);
        }
        query = e1.a().getReadableDatabase().query(d(), null, str32, strArr22, null, null, "timestamp ASC", str2);
        if (query != null) {
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public i b(Object... objArr) {
        return null;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected String e() {
        return "timestamp";
    }

    protected void f() {
        Double d10;
        Integer num;
        String a10;
        if (this.f23366a >= 50) {
            this.f23366a = 0;
            try {
                d10 = t0.c().a().getSdkConfiguration().getMedalliaDigitalBrain().getMaxDbFileSizeInMb();
            } catch (Exception unused) {
                z3.b("Unable to get maxDbFileSize from config");
                d10 = null;
            }
            try {
                num = t0.c().a().getSdkConfiguration().getMedalliaDigitalBrain().getMaxTableRecordsBeforeClean();
            } catch (Exception unused2) {
                z3.b("Unable to get maxRecordsBeforeClean from config");
                num = null;
            }
            if (num == null) {
                num = Integer.valueOf(f23364d);
            }
            if (e1.a().a(d10)) {
                z3.b("DB file max size reached");
                if (b() < num.intValue() || this.f23367b || (a10 = c7.b().a(c7.a.SESSION_ID, (String) null)) == null) {
                    return;
                }
                String str = "DELETE FROM " + d() + " WHERE sessionId != '" + a10 + "'";
                e1.a().getWritableDatabase().execSQL(str);
                this.f23367b = true;
                z3.b("Older sessions analytics events deletion triggered. Query: " + str);
            }
        }
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected boolean a(Object... objArr) {
        String[] strArr;
        long j10;
        String str;
        if (objArr != null && objArr.length != 0) {
            Object obj = objArr[0];
            long j11 = -1;
            if (obj instanceof Long) {
                j10 = ((Long) obj).longValue();
                strArr = new String[]{String.valueOf(j10)};
                str = "timestamp<=?";
            } else {
                strArr = null;
                j10 = -1;
                str = null;
            }
            if (objArr.length > 1) {
                Object obj2 = objArr[1];
                if (obj2 instanceof Long) {
                    j11 = ((Long) obj2).longValue();
                    if (str == null) {
                        strArr = new String[]{String.valueOf(j11)};
                        str = "timestamp>=?";
                    } else {
                        str = str + " AND timestamp>=?";
                        strArr = (strArr == null || strArr.length <= 0) ? new String[]{String.valueOf(j11)} : new String[]{strArr[0], String.valueOf(j11)};
                    }
                }
            }
            String[] strArr2 = strArr;
            String str2 = str;
            r1 = e1.a().getWritableDatabase().delete(d(), str2, strArr2) > 0;
            if (r1) {
                z3.e("Delete Analytics records from timestamp " + j11 + " to timestamp " + j10);
            }
            a(!r1, "delete " + (!r1 ? e1.a().getReadableDatabase().query(d(), null, str2, strArr2, null, null, "timestamp ASC", null).getCount() : -1) + " analytics records from timestamp " + j11 + " to timestamp " + j10);
        }
        return r1;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected HashMap<String, String> c() {
        return new a();
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected String d() {
        return f23363c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    /* renamed from: c, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean d(i iVar) {
        return e1.a().getWritableDatabase().update(d(), b(iVar), "name=?", new String[]{iVar.a()}) > 0 || super.c((f) iVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    /* renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean c(i iVar) {
        if (TextUtils.isEmpty(iVar.e()) || iVar.f() <= 0) {
            a(true, "insert (invalid data from analytics) - " + iVar);
            return false;
        }
        boolean c10 = super.c((f) iVar);
        if (c10) {
            this.f23366a++;
        } else {
            this.f23366a = 0;
        }
        f();
        return c10;
    }
}
