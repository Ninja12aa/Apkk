package com.medallia.digital.mobilesdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
class D1 extends AbstractC2559l0<C1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f23430a = "localNotificationData";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f23431b = "getLNWithMinDelay";

    public class a extends HashMap<String, String> {
        public a() {
            put("title", "TEXT");
            put("body", "TEXT");
            put("appIconPath", "TEXT");
            put("expiration", "INTEGER");
            put("activityNameString", "TEXT");
            put("formId", "TEXT");
            put("delay", "INTEGER");
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f23433a = "title";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f23434b = "body";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f23435c = "appIconPath";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f23436d = "expiration";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f23437e = "activityNameString";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f23438f = "formId";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f23439g = "delay";

        private b() {
        }
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public boolean a(C1 c10) {
        if (c10 == null || TextUtils.isEmpty(c10.getFormId())) {
            a(true, "delete (invalid data) - ".concat(c10 == null ? "record is null" : "formId is not valid"));
            return false;
        }
        boolean z10 = C2541i0.a().getWritableDatabase().delete(d(), "formId=?", new String[]{c10.getFormId()}) > 0;
        a(!z10, "delete - " + c10);
        return z10;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public boolean a(Object... objArr) {
        return false;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public long b() {
        try {
            return DatabaseUtils.queryNumEntries(C2541i0.a().getWritableDatabase(), f23430a);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return 0L;
        }
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public ContentValues b(C1 c10) {
        ContentValues contentValues = new ContentValues();
        if (c10 != null) {
            contentValues.put("title", c10.getTitle());
            contentValues.put("body", c10.b());
            contentValues.put("appIconPath", c10.a());
            contentValues.put("expiration", Long.valueOf(c10.d()));
            contentValues.put("formId", c10.getFormId());
            contentValues.put("delay", Long.valueOf(c10.c()));
        }
        return contentValues;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public ArrayList<C1> c(Object... objArr) {
        Object obj;
        ArrayList<C1> arrayList = new ArrayList<>();
        Cursor cursorQuery = (objArr == null || objArr.length <= 0 || (obj = objArr[0]) == null || !(obj instanceof String) || !obj.equals(f23431b)) ? C2541i0.a().getReadableDatabase().query(d(), null, null, null, null, null, null) : C2541i0.a().getReadableDatabase().query(d(), null, null, null, null, null, "delay ASC");
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                do {
                    arrayList.add(new C1(cursorQuery.getString(cursorQuery.getColumnIndex("formId")), cursorQuery.getString(cursorQuery.getColumnIndex("title")), cursorQuery.getString(cursorQuery.getColumnIndex("body")), cursorQuery.getString(cursorQuery.getColumnIndex("appIconPath")), cursorQuery.getLong(cursorQuery.getColumnIndex("expiration")), cursorQuery.getLong(cursorQuery.getColumnIndex("delay"))));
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
    public boolean c(C1 c10) {
        if (c10.getFormId() == null || c10.getTitle() == null || c10.getTitle().isEmpty() || c10.b() == null || c10.b().isEmpty()) {
            return false;
        }
        return super.c(c10);
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C1 b(Object... objArr) {
        Object obj;
        C1 c10 = null;
        if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null && (obj instanceof String)) {
            if (obj.equals(f23431b)) {
                return f();
            }
            Cursor cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, "formId=?", new String[]{(String) objArr[0]}, null, null, null);
            if (cursorQuery != null) {
                c10 = cursorQuery.moveToFirst() ? new C1(cursorQuery.getString(cursorQuery.getColumnIndex("formId")), cursorQuery.getString(cursorQuery.getColumnIndex("title")), cursorQuery.getString(cursorQuery.getColumnIndex("body")), cursorQuery.getString(cursorQuery.getColumnIndex("appIconPath")), cursorQuery.getLong(cursorQuery.getColumnIndex("expiration")), cursorQuery.getLong(cursorQuery.getColumnIndex("delay"))) : null;
                cursorQuery.close();
            }
        }
        return c10;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public String d() {
        return f23430a;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public boolean d(C1 c10) {
        return C2541i0.a().getWritableDatabase().update(d(), b(c10), "formId=?", new String[]{c10.getFormId()}) > 0 || super.c(c10);
    }

    public C1 f() {
        Cursor cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, null, null, null, null, "delay ASC", "1");
        C1 c10 = null;
        if (cursorQuery != null) {
            c10 = cursorQuery.moveToFirst() ? new C1(cursorQuery.getString(cursorQuery.getColumnIndex("formId")), cursorQuery.getString(cursorQuery.getColumnIndex("title")), cursorQuery.getString(cursorQuery.getColumnIndex("body")), cursorQuery.getString(cursorQuery.getColumnIndex("appIconPath")), cursorQuery.getLong(cursorQuery.getColumnIndex("expiration")), cursorQuery.getLong(cursorQuery.getColumnIndex("delay"))) : null;
            cursorQuery.close();
        }
        return c10;
    }
}
