package com.medallia.digital.mobilesdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class k6 extends g1<ResourceContract> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f23768a = "ResourceData";

    class a extends HashMap<String, String> {
        a() {
            put("formId", "TEXT");
            put("remoteUrl", "TEXT");
            put("localUrl", "TEXT");
            put("checksum", "TEXT");
            put("isGlobal", "INTEGER");
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final String f23770a = "formId";

        /* renamed from: b, reason: collision with root package name */
        private static final String f23771b = "remoteUrl";

        /* renamed from: c, reason: collision with root package name */
        private static final String f23772c = "localUrl";

        /* renamed from: d, reason: collision with root package name */
        private static final String f23773d = "checksum";

        /* renamed from: e, reason: collision with root package name */
        private static final String f23774e = "isGlobal";

        private b() {
        }
    }

    private ResourceContract a(Cursor cursor, boolean z10) {
        return new ResourceContract(cursor.getString(cursor.getColumnIndex("formId")), j3.a(cursor.getString(cursor.getColumnIndex("remoteUrl")), z10), j3.a(cursor.getString(cursor.getColumnIndex("localUrl")), z10), cursor.getString(cursor.getColumnIndex("checksum")), cursor.getInt(cursor.getColumnIndex("isGlobal")) == 1);
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected long b() {
        try {
            return DatabaseUtils.queryNumEntries(e1.a().getWritableDatabase(), f23768a);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return 0L;
        }
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected ArrayList<ResourceContract> c(Object... objArr) {
        Cursor query;
        if (objArr == null || objArr.length <= 0) {
            query = e1.a().getReadableDatabase().query(d(), null, null, null, null, null, null);
        } else {
            Object obj = objArr[0];
            if (obj == null || !(obj instanceof Boolean)) {
                return null;
            }
            boolean booleanValue = ((Boolean) obj).booleanValue();
            query = e1.a().getReadableDatabase().rawQuery("select * from '" + d() + "' where isGlobal=?", new String[]{String.valueOf(booleanValue ? 1 : 0)});
        }
        ArrayList<ResourceContract> arrayList = new ArrayList<>();
        if (query != null) {
            if (query.moveToFirst()) {
                do {
                    arrayList.add(a(query, false));
                } while (query.moveToNext());
            }
            query.close();
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public ResourceContract b(Object... objArr) {
        Object obj;
        Cursor cursor;
        if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null && (obj instanceof String)) {
            String str = (String) obj;
            if (objArr.length == 1) {
                cursor = e1.a().getReadableDatabase().query(d(), null, "remoteUrl=?", new String[]{j3.a(str, true)}, null, null, null);
            } else if (objArr.length == 2) {
                Object obj2 = objArr[1];
                if (obj2 == null || !(obj2 instanceof String)) {
                    return null;
                }
                cursor = e1.a().getReadableDatabase().query(d(), null, "formId=? AND remoteUrl=?", new String[]{(String) obj2, j3.a(str, true)}, null, null, null);
            } else {
                cursor = null;
            }
            if (cursor != null) {
                r0 = cursor.moveToFirst() ? a(cursor, false) : null;
                cursor.close();
            }
        }
        return r0;
    }

    protected ArrayList<ResourceContract> a(String str) {
        Cursor query;
        ArrayList<ResourceContract> arrayList = new ArrayList<>();
        if (str != null && (query = e1.a().getReadableDatabase().query(d(), null, "formId=?", new String[]{str}, null, null, null)) != null) {
            if (query.moveToFirst()) {
                do {
                    arrayList.add(a(query, false));
                } while (query.moveToNext());
            }
            query.close();
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public ContentValues b(ResourceContract resourceContract) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("formId", resourceContract.getFormId());
        contentValues.put("remoteUrl", j3.a(resourceContract.getRemoteUrl(), true));
        contentValues.put("localUrl", j3.a(resourceContract.getLocalUrl(), true));
        contentValues.put("checksum", resourceContract.getChecksum());
        contentValues.put("isGlobal", Integer.valueOf(resourceContract.isGlobal().booleanValue() ? 1 : 0));
        return contentValues;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected HashMap<String, String> c() {
        return new a();
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected String d() {
        return f23768a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public boolean a(ResourceContract resourceContract) {
        String[] strArr;
        String str;
        String str2;
        boolean z10 = true;
        if (resourceContract == null) {
            str2 = "delete (invalid data) - record is null";
        } else {
            if (resourceContract.isGlobal().booleanValue()) {
                strArr = new String[]{j3.a(resourceContract.getRemoteUrl(), true)};
                str = "isGlobal=1 AND remoteUrl=?";
            } else if (TextUtils.isEmpty(resourceContract.getFormId())) {
                str2 = "delete (invalid data) formId is not valid";
            } else {
                strArr = new String[]{resourceContract.getFormId(), j3.a(resourceContract.getRemoteUrl(), true)};
                str = "formId=? AND remoteUrl=?";
            }
            r0 = e1.a().getWritableDatabase().delete(d(), str, strArr) > 0;
            z10 = !r0;
            str2 = "delete - " + resourceContract;
        }
        a(z10, str2);
        return r0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public boolean c(ResourceContract resourceContract) {
        if (!TextUtils.isEmpty(resourceContract.getFormId()) && !TextUtils.isEmpty(resourceContract.getRemoteUrl()) && !TextUtils.isEmpty(resourceContract.getLocalUrl())) {
            return super.c((k6) resourceContract);
        }
        a(true, "insert (invalid data from collector) - " + resourceContract);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public boolean d(ResourceContract resourceContract) {
        SQLiteDatabase writableDatabase = e1.a().getWritableDatabase();
        String d10 = d();
        ContentValues b10 = b(resourceContract);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("remoteUrl=? AND localUrl=?");
        sb2.append(TextUtils.isEmpty(resourceContract.getFormId()) ? "" : " AND formId=?");
        return writableDatabase.update(d10, b10, sb2.toString(), TextUtils.isEmpty(resourceContract.getFormId()) ? new String[]{j3.a(resourceContract.getRemoteUrl(), true), j3.a(resourceContract.getLocalUrl(), true)} : new String[]{j3.a(resourceContract.getRemoteUrl(), true), j3.a(resourceContract.getLocalUrl(), true), resourceContract.getFormId()}) > 0 || super.c((k6) resourceContract);
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected boolean a(Object... objArr) {
        Object obj;
        if (objArr == null || objArr.length <= 0 || (obj = objArr[0]) == null || !(obj instanceof Boolean)) {
            return false;
        }
        return e1.a().getWritableDatabase().delete(d(), "isGlobal=?", new String[]{String.valueOf(((Boolean) obj).booleanValue() ? 1 : 0)}) > 0;
    }
}
