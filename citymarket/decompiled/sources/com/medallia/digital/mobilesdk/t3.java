package com.medallia.digital.mobilesdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.genexus.android.websockets.WebSocketClient;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes3.dex */
class t3 extends g1<s3> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f24426a = "localNotificationData";

    /* renamed from: b, reason: collision with root package name */
    static final String f24427b = "getLNWithMinDelay";

    class a extends HashMap<String, String> {
        a() {
            put("title", "TEXT");
            put("body", "TEXT");
            put("appIconPath", "TEXT");
            put("expiration", "INTEGER");
            put("activityNameString", "TEXT");
            put("formId", "TEXT");
            put("delay", "INTEGER");
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final String f24429a = "title";

        /* renamed from: b, reason: collision with root package name */
        private static final String f24430b = "body";

        /* renamed from: c, reason: collision with root package name */
        private static final String f24431c = "appIconPath";

        /* renamed from: d, reason: collision with root package name */
        private static final String f24432d = "expiration";

        /* renamed from: e, reason: collision with root package name */
        private static final String f24433e = "activityNameString";

        /* renamed from: f, reason: collision with root package name */
        private static final String f24434f = "formId";

        /* renamed from: g, reason: collision with root package name */
        private static final String f24435g = "delay";

        private b() {
        }
    }

    t3() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public boolean a(s3 s3Var) {
        StringBuilder sb2;
        boolean z10 = true;
        if (s3Var == null || TextUtils.isEmpty(s3Var.getFormId())) {
            sb2 = new StringBuilder();
            sb2.append("delete (invalid data) - ");
            sb2.append(s3Var == null ? "record is null" : "formId is not valid");
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("formId='");
            sb3.append(s3Var.getFormId());
            sb3.append("'");
            r0 = e1.a().getWritableDatabase().delete(d(), sb3.toString(), null) > 0;
            z10 = !r0;
            sb2 = new StringBuilder();
            sb2.append("delete - ");
            sb2.append(s3Var);
        }
        a(z10, sb2.toString());
        return r0;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected long b() {
        try {
            return DatabaseUtils.queryNumEntries(e1.a().getWritableDatabase(), f24426a);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return 0L;
        }
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected ArrayList<s3> c(Object... objArr) {
        SQLiteDatabase readableDatabase;
        String d10;
        String[] strArr;
        String str;
        String[] strArr2;
        String str2;
        String str3;
        String str4;
        Object obj;
        ArrayList<s3> arrayList = new ArrayList<>();
        if (objArr == null || objArr.length <= 0 || (obj = objArr[0]) == null || !(obj instanceof String) || !obj.equals(f24427b)) {
            readableDatabase = e1.a().getReadableDatabase();
            d10 = d();
            strArr = null;
            str = null;
            strArr2 = null;
            str2 = null;
            str3 = null;
            str4 = null;
        } else {
            readableDatabase = e1.a().getReadableDatabase();
            d10 = d();
            strArr = null;
            str = null;
            strArr2 = null;
            str2 = null;
            str3 = null;
            str4 = "delay ASC";
        }
        Cursor query = readableDatabase.query(d10, strArr, str, strArr2, str2, str3, str4);
        if (query != null) {
            if (query.moveToFirst()) {
                do {
                    arrayList.add(new s3(query.getString(query.getColumnIndex("formId")), query.getString(query.getColumnIndex("title")), query.getString(query.getColumnIndex("body")), query.getString(query.getColumnIndex("appIconPath")), query.getLong(query.getColumnIndex("expiration")), query.getLong(query.getColumnIndex("delay"))));
                } while (query.moveToNext());
            }
            query.close();
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public s3 b(Object... objArr) {
        Object obj;
        if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null && (obj instanceof String)) {
            if (obj.equals(f24427b)) {
                return f();
            }
            String str = (String) objArr[0];
            Cursor query = e1.a().getReadableDatabase().query(d(), null, "formId='" + str + "'", null, null, null, null);
            if (query != null) {
                r0 = query.moveToFirst() ? new s3(query.getString(query.getColumnIndex("formId")), query.getString(query.getColumnIndex("title")), query.getString(query.getColumnIndex("body")), query.getString(query.getColumnIndex("appIconPath")), query.getLong(query.getColumnIndex("expiration")), query.getLong(query.getColumnIndex("delay"))) : null;
                query.close();
            }
        }
        return r0;
    }

    s3 f() {
        Cursor query = e1.a().getReadableDatabase().query(d(), null, null, null, null, null, "delay ASC", WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        if (query != null) {
            r1 = query.moveToFirst() ? new s3(query.getString(query.getColumnIndex("formId")), query.getString(query.getColumnIndex("title")), query.getString(query.getColumnIndex("body")), query.getString(query.getColumnIndex("appIconPath")), query.getLong(query.getColumnIndex("expiration")), query.getLong(query.getColumnIndex("delay"))) : null;
            query.close();
        }
        return r1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public ContentValues b(s3 s3Var) {
        ContentValues contentValues = new ContentValues();
        if (s3Var != null) {
            contentValues.put("title", s3Var.getTitle());
            contentValues.put("body", s3Var.b());
            contentValues.put("appIconPath", s3Var.a());
            contentValues.put("expiration", Long.valueOf(s3Var.d()));
            contentValues.put("formId", s3Var.getFormId());
            contentValues.put("delay", Long.valueOf(s3Var.c()));
        }
        return contentValues;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected HashMap<String, String> c() {
        return new a();
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected String d() {
        return f24426a;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected boolean a(Object... objArr) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public boolean c(s3 s3Var) {
        if (s3Var.getFormId() == null || s3Var.getTitle() == null || s3Var.getTitle().isEmpty() || s3Var.b() == null || s3Var.b().isEmpty()) {
            return false;
        }
        return super.c((t3) s3Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public boolean d(s3 s3Var) {
        SQLiteDatabase writableDatabase = e1.a().getWritableDatabase();
        String d10 = d();
        ContentValues b10 = b(s3Var);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("formId='");
        sb2.append(s3Var.getFormId());
        sb2.append("'");
        return writableDatabase.update(d10, b10, sb2.toString(), null) > 0 || super.c((t3) s3Var);
    }
}
