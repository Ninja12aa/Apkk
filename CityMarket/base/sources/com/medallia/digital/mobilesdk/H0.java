package com.medallia.digital.mobilesdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class H0 extends AbstractC2559l0<G0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f23792a = 10;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f23793b = "feedbacks";

    public class a extends HashMap<String, String> {
        public a() {
            put("feedbackData", "TEXT");
            put("feedbackUUID", "TEXT");
            put("formId", "TEXT");
            put("submittedTimestamp", "INTEGER");
            put("formTriggerType", "TEXT");
            put("numberOfRetries", "INTEGER");
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f23795a = "feedbackData";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f23796b = "feedbackUUID";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f23797c = "formId";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f23798d = "submittedTimestamp";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f23799e = "formTriggerType";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f23800f = "numberOfRetries";

        private b() {
        }
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public boolean a(G0 g10) {
        return C2541i0.a().getWritableDatabase().delete(d(), "feedbackUUID=?", new String[]{g10.b()}) > 0;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public boolean a(Object... objArr) {
        Object obj;
        return objArr != null && objArr.length > 0 && (obj = objArr[0]) != null && (obj instanceof Long) && C2541i0.a().getWritableDatabase().delete(d(), "submittedTimestamp<=?", new String[]{String.valueOf(objArr[0])}) > 0;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public long b() {
        try {
            return DatabaseUtils.queryNumEntries(C2541i0.a().getWritableDatabase(), f23793b);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return 0L;
        }
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public ContentValues b(G0 g10) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("feedbackData", C2561l2.c().c(g10.a()));
        contentValues.put("feedbackUUID", g10.b());
        contentValues.put("formId", g10.getFormId());
        contentValues.put("submittedTimestamp", Long.valueOf(g10.e()));
        contentValues.put("formTriggerType", g10.c() != null ? g10.c().toString() : null);
        contentValues.put("numberOfRetries", Integer.valueOf(g10.d()));
        return contentValues;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public ArrayList<G0> c(Object... objArr) {
        ArrayList<G0> arrayList = new ArrayList<>();
        Cursor cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, null, null, null, null, "submittedTimestamp DESC");
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                do {
                    arrayList.add(new G0(C2561l2.c().a(cursorQuery.getString(cursorQuery.getColumnIndex("feedbackData"))), cursorQuery.getString(cursorQuery.getColumnIndex("feedbackUUID")), cursorQuery.getString(cursorQuery.getColumnIndex("formId")), FormTriggerType.valueOf(cursorQuery.getString(cursorQuery.getColumnIndex("formTriggerType"))), cursorQuery.getLong(cursorQuery.getColumnIndex("submittedTimestamp")), cursorQuery.getInt(cursorQuery.getColumnIndex("numberOfRetries"))));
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
    public boolean c(G0 g10) {
        int size = c(new Object[0]).size();
        if (size >= 10) {
            Cursor cursorQuery = C2541i0.a().getReadableDatabase().query(d(), new String[]{"feedbackUUID"}, null, null, null, null, Dc.a.k(size - 9, "submittedTimestamp ASC LIMIT "));
            ArrayList arrayList = new ArrayList();
            if (cursorQuery != null) {
                if (cursorQuery.moveToFirst()) {
                    do {
                        arrayList.add(cursorQuery.getString(0));
                    } while (cursorQuery.moveToNext());
                }
                cursorQuery.close();
            }
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                C2541i0.a().getWritableDatabase().delete(d(), "feedbackUUID=?", new String[]{(String) arrayList.get(i10)});
            }
        }
        return super.c(g10);
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public G0 b(Object... objArr) {
        return null;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public String d() {
        return f23793b;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public boolean d(G0 g10) {
        return C2541i0.a().getWritableDatabase().update(d(), b(g10), "feedbackUUID=?", new String[]{g10.b()}) > 0 || super.c(g10);
    }
}
