package com.medallia.digital.mobilesdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class W2 extends AbstractC2559l0<Z2> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f24419a = "quarantineRules";

    public class a extends HashMap<String, String> {
        public a() {
            put("ruleId", "TEXT");
            put("expirationTime", "INTEGER");
            put("status", "INTEGER");
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f24421a = "ruleId";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f24422b = "expirationTime";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f24423c = "status";

        private b() {
        }
    }

    public enum c {
        ASC_EXPIRATION
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ContentValues b(Z2 z10) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("ruleId", z10.f24507a);
        contentValues.put("expirationTime", z10.f24508b);
        Boolean bool = z10.f24509c;
        contentValues.put("status", Integer.valueOf((bool == null || !bool.booleanValue()) ? 0 : 1));
        return contentValues;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public boolean a(Object... objArr) {
        return false;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public long b() {
        try {
            return DatabaseUtils.queryNumEntries(C2541i0.a().getWritableDatabase(), f24419a);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return 0L;
        }
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean d(Z2 z10) {
        return C2541i0.a().getWritableDatabase().update(d(), b(z10), "ruleId=?", new String[]{z10.b()}) > 0 || super.c(z10);
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public ArrayList<Z2> c(Object... objArr) {
        ArrayList<Z2> arrayList = new ArrayList<>();
        Cursor cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, null, null, null, null, null);
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                do {
                    arrayList.add(new Z2(cursorQuery.getString(cursorQuery.getColumnIndex("ruleId")), Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("expirationTime"))), Boolean.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex("status")) == 1)));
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
    public Z2 b(Object... objArr) {
        Object obj;
        Z2 z10 = null;
        if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null && (obj instanceof c)) {
            Cursor cursorQuery = ((c) obj).ordinal() != 0 ? null : C2541i0.a().getReadableDatabase().query(d(), null, null, null, null, null, "expirationTime ASC");
            if (cursorQuery != null) {
                if (cursorQuery.moveToFirst()) {
                    do {
                        z10 = new Z2(cursorQuery.getString(cursorQuery.getColumnIndex("ruleId")), Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("expirationTime"))), Boolean.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex("status")) == 1));
                    } while (cursorQuery.moveToNext());
                }
                cursorQuery.close();
            }
        }
        return z10;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public String d() {
        return f24419a;
    }
}
