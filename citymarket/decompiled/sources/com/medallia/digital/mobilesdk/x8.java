package com.medallia.digital.mobilesdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes3.dex */
class x8 extends g1<w8> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f24768a = "workerManager";

    /* renamed from: b, reason: collision with root package name */
    private static final int f24769b = 7;

    class a extends HashMap<String, String> {
        a() {
            put("mediaCaptureClientCorrelationId", "TEXT");
            put("requestId", "TEXT");
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final String f24771a = "mediaCaptureClientCorrelationId";

        /* renamed from: b, reason: collision with root package name */
        private static final String f24772b = "requestId";

        private b() {
        }
    }

    x8() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public boolean a(w8 w8Var) {
        return e1.a().getWritableDatabase().delete(d(), "mediaCaptureClientCorrelationId=?", new String[]{w8Var.a()}) > 0;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected long b() {
        try {
            return DatabaseUtils.queryNumEntries(e1.a().getWritableDatabase(), f24768a);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return 0L;
        }
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected ArrayList<w8> c(Object... objArr) {
        ArrayList<w8> arrayList = new ArrayList<>();
        Cursor query = e1.a().getReadableDatabase().query(d(), null, null, null, null, null, null);
        if (query != null) {
            if (query.moveToFirst()) {
                do {
                    arrayList.add(new w8(query.getString(query.getColumnIndex("mediaCaptureClientCorrelationId")), query.getString(query.getColumnIndex("requestId"))));
                } while (query.moveToNext());
            }
            query.close();
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public w8 b(Object... objArr) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public ContentValues b(w8 w8Var) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("mediaCaptureClientCorrelationId", w8Var.a());
        contentValues.put("requestId", w8Var.b());
        return contentValues;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected HashMap<String, String> c() {
        return new a();
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected String d() {
        return f24768a;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected boolean a(Object... objArr) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public boolean c(w8 w8Var) {
        if (c(new Object[0]).size() >= 7) {
            Cursor query = e1.a().getReadableDatabase().query(d(), new String[]{"mediaCaptureClientCorrelationId"}, null, null, null, null, null);
            ArrayList arrayList = new ArrayList();
            if (query != null && query.moveToFirst()) {
                do {
                    arrayList.add(query.getString(0));
                } while (query.moveToNext());
                query.close();
            }
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                e1.a().getWritableDatabase().delete(d(), "mediaCaptureClientCorrelationId=?", new String[]{(String) arrayList.get(i10)});
            }
        }
        return super.c((x8) w8Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public boolean d(w8 w8Var) {
        return e1.a().getWritableDatabase().update(d(), b(w8Var), "mediaCaptureClientCorrelationId=?", new String[]{w8Var.a()}) > 0 || c(w8Var);
    }
}
