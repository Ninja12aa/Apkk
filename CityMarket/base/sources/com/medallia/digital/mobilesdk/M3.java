package com.medallia.digital.mobilesdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
class M3 extends AbstractC2559l0<L3> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f23956a = "templateData";

    public class a extends HashMap<String, String> {
        public a() {
            put("templatePath", "TEXT");
            put("templateUrl", "TEXT");
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f23958a = "templateUrl";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f23959b = "templatePath";

        private b() {
        }
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public boolean a(L3 l9) {
        if (l9 == null || TextUtils.isEmpty(l9.b())) {
            a(true, "delete (invalid data) - ".concat(l9 == null ? "record is null" : "templateUrl is not valid"));
            return false;
        }
        boolean z10 = C2541i0.a().getWritableDatabase().delete(d(), "templateUrl=?", new String[]{l9.b()}) > 0;
        a(!z10, "delete - " + l9);
        return z10;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public boolean a(Object... objArr) {
        Object obj;
        return objArr != null && objArr.length > 0 && (obj = objArr[0]) != null && (obj instanceof String) && C2541i0.a().getWritableDatabase().delete(d(), "templateUrl=?", new String[]{(String) obj}) > 0;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public long b() {
        try {
            return DatabaseUtils.queryNumEntries(C2541i0.a().getWritableDatabase(), f23956a);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return 0L;
        }
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public ContentValues b(L3 l9) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("templatePath", l9.a());
        contentValues.put("templateUrl", l9.b());
        return contentValues;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public ArrayList<L3> c(Object... objArr) {
        ArrayList<L3> arrayList = new ArrayList<>();
        Cursor cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, null, null, null, null, null);
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                do {
                    arrayList.add(new L3(cursorQuery.getString(cursorQuery.getColumnIndex("templatePath")), cursorQuery.getString(cursorQuery.getColumnIndex("templateUrl"))));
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
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public L3 b(Object... objArr) {
        Object obj;
        Cursor cursorQuery;
        L3 l9 = null;
        if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null && (obj instanceof String) && (cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, "templateUrl=?", new String[]{(String) obj}, null, null, null)) != null) {
            l9 = cursorQuery.moveToFirst() ? new L3(cursorQuery.getString(cursorQuery.getColumnIndex("templatePath")), cursorQuery.getString(cursorQuery.getColumnIndex("templateUrl"))) : null;
            cursorQuery.close();
        }
        return l9;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public String d() {
        return f23956a;
    }
}
