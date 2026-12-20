package com.medallia.digital.mobilesdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class b2 extends g1<a2> {

    /* renamed from: a, reason: collision with root package name */
    private static final int f23053a = 10;

    /* renamed from: b, reason: collision with root package name */
    private static final String f23054b = "feedbacks";

    class a extends HashMap<String, String> {
        a() {
            put("feedbackData", "TEXT");
            put("feedbackUUID", "TEXT");
            put("formId", "TEXT");
            put("submittedTimestamp", "INTEGER");
            put("formTriggerType", "TEXT");
            put("numberOfRetries", "INTEGER");
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final String f23056a = "feedbackData";

        /* renamed from: b, reason: collision with root package name */
        private static final String f23057b = "feedbackUUID";

        /* renamed from: c, reason: collision with root package name */
        private static final String f23058c = "formId";

        /* renamed from: d, reason: collision with root package name */
        private static final String f23059d = "submittedTimestamp";

        /* renamed from: e, reason: collision with root package name */
        private static final String f23060e = "formTriggerType";

        /* renamed from: f, reason: collision with root package name */
        private static final String f23061f = "numberOfRetries";

        private b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public boolean a(a2 a2Var) {
        return e1.a().getWritableDatabase().delete(d(), "feedbackUUID=?", new String[]{a2Var.b()}) > 0;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected long b() {
        try {
            return DatabaseUtils.queryNumEntries(e1.a().getWritableDatabase(), f23054b);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return 0L;
        }
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected ArrayList<a2> c(Object... objArr) {
        ArrayList<a2> arrayList = new ArrayList<>();
        Cursor query = e1.a().getReadableDatabase().query(d(), null, null, null, null, null, "submittedTimestamp DESC");
        if (query != null) {
            if (query.moveToFirst()) {
                do {
                    arrayList.add(new a2(r4.f().a(query.getString(query.getColumnIndex("feedbackData"))), query.getString(query.getColumnIndex("feedbackUUID")), query.getString(query.getColumnIndex("formId")), FormTriggerType.valueOf(query.getString(query.getColumnIndex("formTriggerType"))), query.getLong(query.getColumnIndex("submittedTimestamp")), query.getInt(query.getColumnIndex("numberOfRetries"))));
                } while (query.moveToNext());
            }
            query.close();
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public a2 b(Object... objArr) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public ContentValues b(a2 a2Var) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("feedbackData", r4.f().b(a2Var.a()));
        contentValues.put("feedbackUUID", a2Var.b());
        contentValues.put("formId", a2Var.getFormId());
        contentValues.put("submittedTimestamp", Long.valueOf(a2Var.e()));
        contentValues.put("formTriggerType", a2Var.c() != null ? a2Var.c().toString() : null);
        contentValues.put("numberOfRetries", Integer.valueOf(a2Var.d()));
        return contentValues;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected HashMap<String, String> c() {
        return new a();
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected String d() {
        return f23054b;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected boolean a(Object... objArr) {
        Object obj;
        return objArr != null && objArr.length > 0 && (obj = objArr[0]) != null && (obj instanceof Long) && e1.a().getWritableDatabase().delete(d(), "submittedTimestamp<=?", new String[]{String.valueOf(objArr[0])}) > 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public boolean c(a2 a2Var) {
        int size = c(new Object[0]).size();
        if (size >= 10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("submittedTimestamp ASC LIMIT ");
            sb2.append(size - 9);
            Cursor query = e1.a().getReadableDatabase().query(d(), new String[]{"feedbackUUID"}, null, null, null, null, sb2.toString());
            ArrayList arrayList = new ArrayList();
            if (query != null) {
                if (query.moveToFirst()) {
                    do {
                        arrayList.add(query.getString(0));
                    } while (query.moveToNext());
                }
                query.close();
            }
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                e1.a().getWritableDatabase().delete(d(), "feedbackUUID=?", new String[]{(String) arrayList.get(i10)});
            }
        }
        return super.c((b2) a2Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public boolean d(a2 a2Var) {
        return e1.a().getWritableDatabase().update(d(), b(a2Var), "feedbackUUID=?", new String[]{a2Var.b()}) > 0 || super.c((b2) a2Var);
    }
}
