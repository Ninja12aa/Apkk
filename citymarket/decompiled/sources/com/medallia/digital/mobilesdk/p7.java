package com.medallia.digital.mobilesdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes3.dex */
class p7 extends g1<o7> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f24127a = "templateData";

    class a extends HashMap<String, String> {
        a() {
            put("templatePath", "TEXT");
            put("templateUrl", "TEXT");
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final String f24129a = "templateUrl";

        /* renamed from: b, reason: collision with root package name */
        private static final String f24130b = "templatePath";

        private b() {
        }
    }

    p7() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public boolean a(o7 o7Var) {
        StringBuilder sb2;
        boolean z10 = true;
        if (o7Var == null || TextUtils.isEmpty(o7Var.b())) {
            sb2 = new StringBuilder();
            sb2.append("delete (invalid data) - ");
            sb2.append(o7Var == null ? "record is null" : "templateUrl is not valid");
        } else {
            r0 = e1.a().getWritableDatabase().delete(d(), "templateUrl=?", new String[]{o7Var.b()}) > 0;
            z10 = !r0;
            sb2 = new StringBuilder();
            sb2.append("delete - ");
            sb2.append(o7Var);
        }
        a(z10, sb2.toString());
        return r0;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected long b() {
        try {
            return DatabaseUtils.queryNumEntries(e1.a().getWritableDatabase(), f24127a);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return 0L;
        }
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected ArrayList<o7> c(Object... objArr) {
        ArrayList<o7> arrayList = new ArrayList<>();
        Cursor query = e1.a().getReadableDatabase().query(d(), null, null, null, null, null, null);
        if (query != null) {
            if (query.moveToFirst()) {
                do {
                    arrayList.add(new o7(query.getString(query.getColumnIndex("templatePath")), query.getString(query.getColumnIndex("templateUrl"))));
                } while (query.moveToNext());
            }
            query.close();
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public o7 b(Object... objArr) {
        Object obj;
        Cursor query;
        if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null && (obj instanceof String) && (query = e1.a().getReadableDatabase().query(d(), null, "templateUrl=?", new String[]{(String) obj}, null, null, null)) != null) {
            r0 = query.moveToFirst() ? new o7(query.getString(query.getColumnIndex("templatePath")), query.getString(query.getColumnIndex("templateUrl"))) : null;
            query.close();
        }
        return r0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public ContentValues b(o7 o7Var) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("templatePath", o7Var.a());
        contentValues.put("templateUrl", o7Var.b());
        return contentValues;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected HashMap<String, String> c() {
        return new a();
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected String d() {
        return f24127a;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected boolean a(Object... objArr) {
        Object obj;
        return objArr != null && objArr.length > 0 && (obj = objArr[0]) != null && (obj instanceof String) && e1.a().getWritableDatabase().delete(d(), "templateUrl=?", new String[]{(String) obj}) > 0;
    }
}
