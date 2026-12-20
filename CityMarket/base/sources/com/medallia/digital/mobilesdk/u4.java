package com.medallia.digital.mobilesdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
class u4 extends AbstractC2559l0<t4> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f25368a = "workerManager";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f25369b = 7;

    public class a extends HashMap<String, String> {
        public a() {
            put("mediaCaptureClientCorrelationId", "TEXT");
            put("requestId", "TEXT");
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f25371a = "mediaCaptureClientCorrelationId";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f25372b = "requestId";

        private b() {
        }
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public boolean a(t4 t4Var) {
        return C2541i0.a().getWritableDatabase().delete(d(), "mediaCaptureClientCorrelationId=?", new String[]{t4Var.a()}) > 0;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public boolean a(Object... objArr) {
        return false;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public long b() {
        try {
            return DatabaseUtils.queryNumEntries(C2541i0.a().getWritableDatabase(), f25368a);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return 0L;
        }
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public ContentValues b(t4 t4Var) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("mediaCaptureClientCorrelationId", t4Var.a());
        contentValues.put("requestId", t4Var.b());
        return contentValues;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public ArrayList<t4> c(Object... objArr) {
        ArrayList<t4> arrayList = new ArrayList<>();
        Cursor cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, null, null, null, null, null);
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                do {
                    arrayList.add(new t4(cursorQuery.getString(cursorQuery.getColumnIndex("mediaCaptureClientCorrelationId")), cursorQuery.getString(cursorQuery.getColumnIndex("requestId"))));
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
    public boolean c(t4 t4Var) {
        if (c(new Object[0]).size() >= 7) {
            Cursor cursorQuery = C2541i0.a().getReadableDatabase().query(d(), new String[]{"mediaCaptureClientCorrelationId"}, null, null, null, null, null);
            ArrayList arrayList = new ArrayList();
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                do {
                    arrayList.add(cursorQuery.getString(0));
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
            }
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                C2541i0.a().getWritableDatabase().delete(d(), "mediaCaptureClientCorrelationId=?", new String[]{(String) arrayList.get(i10)});
            }
        }
        return super.c(t4Var);
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public t4 b(Object... objArr) {
        return null;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public String d() {
        return f25368a;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public boolean d(t4 t4Var) {
        return C2541i0.a().getWritableDatabase().update(d(), b(t4Var), "mediaCaptureClientCorrelationId=?", new String[]{t4Var.a()}) > 0 || c(t4Var);
    }
}
