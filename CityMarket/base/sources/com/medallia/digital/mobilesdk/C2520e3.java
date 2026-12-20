package com.medallia.digital.mobilesdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.e3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2520e3 extends AbstractC2559l0<ResourceContract> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f24687a = "ResourceData";

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.e3$a */
    public class a extends HashMap<String, String> {
        public a() {
            put("formId", "TEXT");
            put("remoteUrl", "TEXT");
            put("localUrl", "TEXT");
            put("checksum", "TEXT");
            put("isGlobal", "INTEGER");
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.e3$b */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f24689a = "formId";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f24690b = "remoteUrl";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f24691c = "localUrl";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f24692d = "checksum";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f24693e = "isGlobal";

        private b() {
        }
    }

    private ResourceContract a(Cursor cursor, boolean z10) {
        return new ResourceContract(cursor.getString(cursor.getColumnIndex("formId")), C2606t1.a(cursor.getString(cursor.getColumnIndex("remoteUrl")), z10), C2606t1.a(cursor.getString(cursor.getColumnIndex("localUrl")), z10), cursor.getString(cursor.getColumnIndex("checksum")), cursor.getInt(cursor.getColumnIndex("isGlobal")) == 1);
    }

    public ArrayList<ResourceContract> a(String str) {
        Cursor cursorQuery;
        ArrayList<ResourceContract> arrayList = new ArrayList<>();
        if (str != null && (cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, "formId=?", new String[]{str}, null, null, null)) != null) {
            if (cursorQuery.moveToFirst()) {
                do {
                    arrayList.add(a(cursorQuery, false));
                } while (cursorQuery.moveToNext());
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public boolean a(ResourceContract resourceContract) {
        String[] strArr;
        String str;
        if (resourceContract == null) {
            a(true, "delete (invalid data) - record is null");
            return false;
        }
        if (resourceContract.isGlobal().booleanValue()) {
            strArr = new String[]{C2606t1.a(resourceContract.getRemoteUrl(), true)};
            str = "isGlobal=1 AND remoteUrl=?";
        } else {
            if (TextUtils.isEmpty(resourceContract.getFormId())) {
                a(true, "delete (invalid data) formId is not valid");
                return false;
            }
            strArr = new String[]{resourceContract.getFormId(), C2606t1.a(resourceContract.getRemoteUrl(), true)};
            str = "formId=? AND remoteUrl=?";
        }
        boolean z10 = C2541i0.a().getWritableDatabase().delete(d(), str, strArr) > 0;
        a(!z10, "delete - " + resourceContract);
        return z10;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public boolean a(Object... objArr) {
        Object obj;
        if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null && (obj instanceof Boolean)) {
            if (C2541i0.a().getWritableDatabase().delete(d(), "isGlobal=?", new String[]{String.valueOf(((Boolean) obj).booleanValue() ? 1 : 0)}) > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public long b() {
        try {
            return DatabaseUtils.queryNumEntries(C2541i0.a().getWritableDatabase(), f24687a);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return 0L;
        }
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public ContentValues b(ResourceContract resourceContract) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("formId", resourceContract.getFormId());
        contentValues.put("remoteUrl", C2606t1.a(resourceContract.getRemoteUrl(), true));
        contentValues.put("localUrl", C2606t1.a(resourceContract.getLocalUrl(), true));
        contentValues.put("checksum", resourceContract.getChecksum());
        contentValues.put("isGlobal", Integer.valueOf(resourceContract.isGlobal().booleanValue() ? 1 : 0));
        return contentValues;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public ArrayList<ResourceContract> c(Object... objArr) {
        Cursor cursorQuery;
        if (objArr == null || objArr.length <= 0) {
            cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, null, null, null, null, null);
        } else {
            Object obj = objArr[0];
            if (obj == null || !(obj instanceof Boolean)) {
                return null;
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            cursorQuery = C2541i0.a().getReadableDatabase().rawQuery("select * from '" + d() + "' where isGlobal=?", new String[]{String.valueOf(zBooleanValue ? 1 : 0)});
        }
        ArrayList<ResourceContract> arrayList = new ArrayList<>();
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                do {
                    arrayList.add(a(cursorQuery, false));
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
    public boolean c(ResourceContract resourceContract) {
        if (!TextUtils.isEmpty(resourceContract.getFormId()) && !TextUtils.isEmpty(resourceContract.getRemoteUrl()) && !TextUtils.isEmpty(resourceContract.getLocalUrl())) {
            return super.c(resourceContract);
        }
        a(true, "insert (invalid data from collector) - " + resourceContract);
        return false;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public ResourceContract b(Object... objArr) {
        Object obj;
        Cursor cursorQuery;
        ResourceContract resourceContractA = null;
        if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null && (obj instanceof String)) {
            String str = (String) obj;
            if (objArr.length == 1) {
                cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, "remoteUrl=?", new String[]{C2606t1.a(str, true)}, null, null, null);
            } else if (objArr.length == 2) {
                Object obj2 = objArr[1];
                if (obj2 == null || !(obj2 instanceof String)) {
                    return null;
                }
                cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, "formId=? AND remoteUrl=?", new String[]{(String) obj2, C2606t1.a(str, true)}, null, null, null);
            } else {
                cursorQuery = null;
            }
            if (cursorQuery != null) {
                resourceContractA = cursorQuery.moveToFirst() ? a(cursorQuery, false) : null;
                cursorQuery.close();
            }
        }
        return resourceContractA;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public String d() {
        return f24687a;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public boolean d(ResourceContract resourceContract) {
        return C2541i0.a().getWritableDatabase().update(d(), b(resourceContract), "remoteUrl=? AND localUrl=?".concat(TextUtils.isEmpty(resourceContract.getFormId()) ? "" : " AND formId=?"), TextUtils.isEmpty(resourceContract.getFormId()) ? new String[]{C2606t1.a(resourceContract.getRemoteUrl(), true), C2606t1.a(resourceContract.getLocalUrl(), true)} : new String[]{C2606t1.a(resourceContract.getRemoteUrl(), true), C2606t1.a(resourceContract.getLocalUrl(), true), resourceContract.getFormId()}) > 0 || super.c(resourceContract);
    }
}
