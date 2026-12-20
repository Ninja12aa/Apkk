package com.medallia.digital.mobilesdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes3.dex */
class f5 extends g1<c5> {

    /* renamed from: a, reason: collision with root package name */
    private static final int f23411a = 7;

    /* renamed from: b, reason: collision with root package name */
    private static final int f23412b = 3;

    /* renamed from: c, reason: collision with root package name */
    private static final String f23413c = "mediaFeedbacks";

    class a extends HashMap<String, String> {
        a() {
            put("mediaCaptureClientCorrelationId", "TEXT");
            put("feedbackClientCorrelationId", "TEXT");
            put("formId", "TEXT");
            put("formName", "TEXT");
            put("submittedTimestamp", "INTEGER");
            put("mediaPath", "TEXT");
            put("mediaType", "TEXT");
            put("ecId", "TEXT");
            put("numberOfRetries", "INTEGER");
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23415a;

        static {
            int[] iArr = new int[d.values().length];
            f23415a = iArr;
            try {
                iArr[d.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23415a[d.AUDIO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        private static final String f23416a = "mediaCaptureClientCorrelationId";

        /* renamed from: b, reason: collision with root package name */
        private static final String f23417b = "feedbackClientCorrelationId";

        /* renamed from: c, reason: collision with root package name */
        private static final String f23418c = "formId";

        /* renamed from: d, reason: collision with root package name */
        private static final String f23419d = "formName";

        /* renamed from: e, reason: collision with root package name */
        private static final String f23420e = "submittedTimestamp";

        /* renamed from: f, reason: collision with root package name */
        private static final String f23421f = "mediaPath";

        /* renamed from: g, reason: collision with root package name */
        private static final String f23422g = "mediaType";

        /* renamed from: h, reason: collision with root package name */
        private static final String f23423h = "ecId";

        /* renamed from: i, reason: collision with root package name */
        private static final String f23424i = "numberOfRetries";

        private c() {
        }
    }

    enum d {
        VIDEO,
        AUDIO
    }

    f5() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public boolean a(c5 c5Var) {
        return e1.a().getWritableDatabase().delete(d(), "mediaCaptureClientCorrelationId=?", new String[]{c5Var.d()}) > 0;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected long b() {
        try {
            return DatabaseUtils.queryNumEntries(e1.a().getWritableDatabase(), f23413c);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005e  */
    @Override // com.medallia.digital.mobilesdk.g1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected ArrayList<c5> c(Object... objArr) {
        SQLiteDatabase readableDatabase;
        String d10;
        String[] strArr;
        String str;
        Cursor cursor;
        ArrayList<c5> arrayList = new ArrayList<>();
        if (objArr != null && objArr.length > 0) {
            Object obj = objArr[0];
            if (obj instanceof d) {
                int i10 = b.f23415a[((d) obj).ordinal()];
                if (i10 == 1) {
                    readableDatabase = e1.a().getReadableDatabase();
                    d10 = d();
                    strArr = null;
                    str = "mediaType='video/mp4'";
                } else if (i10 == 2) {
                    readableDatabase = e1.a().getReadableDatabase();
                    d10 = d();
                    strArr = null;
                    str = "mediaType='audio/wav'";
                }
            }
            cursor = null;
            if (cursor != null) {
                if (cursor.moveToFirst()) {
                    do {
                        arrayList.add(new c5(cursor.getString(cursor.getColumnIndex("mediaCaptureClientCorrelationId")), cursor.getString(cursor.getColumnIndex("feedbackClientCorrelationId")), cursor.getString(cursor.getColumnIndex("mediaPath")), cursor.getString(cursor.getColumnIndex("formId")), cursor.getString(cursor.getColumnIndex("formName")), cursor.getString(cursor.getColumnIndex("mediaType")), cursor.getLong(cursor.getColumnIndex("submittedTimestamp")), cursor.getString(cursor.getColumnIndex("ecId")), cursor.getInt(cursor.getColumnIndex("numberOfRetries"))));
                    } while (cursor.moveToNext());
                }
                cursor.close();
            }
            return arrayList;
        }
        readableDatabase = e1.a().getReadableDatabase();
        d10 = d();
        strArr = null;
        str = null;
        cursor = readableDatabase.query(d10, strArr, str, null, null, null, "submittedTimestamp DESC");
        if (cursor != null) {
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public c5 b(Object... objArr) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public ContentValues b(c5 c5Var) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("mediaCaptureClientCorrelationId", c5Var.d());
        contentValues.put("feedbackClientCorrelationId", c5Var.b());
        contentValues.put("formId", c5Var.getFormId());
        contentValues.put("formName", c5Var.c());
        contentValues.put("submittedTimestamp", Long.valueOf(c5Var.h()));
        contentValues.put("mediaPath", c5Var.e());
        contentValues.put("mediaType", c5Var.f());
        contentValues.put("ecId", c5Var.a());
        contentValues.put("numberOfRetries", Integer.valueOf(c5Var.g()));
        return contentValues;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected HashMap<String, String> c() {
        return new a();
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected String d() {
        return f23413c;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected boolean a(Object... objArr) {
        Object obj;
        return objArr != null && objArr.length > 0 && (obj = objArr[0]) != null && (obj instanceof Long) && e1.a().getWritableDatabase().delete(d(), "submittedTimestamp<=?", new String[]{String.valueOf(objArr[0])}) > 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public boolean c(c5 c5Var) {
        Cursor query;
        String string;
        int size = c(new Object[0]).size();
        int size2 = c(d.VIDEO).size();
        String d10 = h5.d(c5Var.f());
        if (size2 < 3 || d10 == null || !(d10.equals("video") || d10.equals("upload"))) {
            if (size >= 7 && (query = e1.a().getReadableDatabase().query(d(), new String[]{"mediaCaptureClientCorrelationId", "submittedTimestamp", "mediaPath"}, null, null, null, null, "submittedTimestamp ASC ")) != null && query.moveToFirst() && query.getColumnName(0) != null && query.getColumnName(1) != null && query.getColumnName(2) != null) {
                if (Long.parseLong(query.getString(1)) > c5Var.h()) {
                    return false;
                }
                e1.a().getWritableDatabase().delete(d(), "mediaCaptureClientCorrelationId=?", new String[]{query.getString(0)});
                string = query.getString(2);
                e2.c(string);
                query.close();
            }
            return super.c((f5) c5Var);
        }
        query = e1.a().getReadableDatabase().query(d(), new String[]{"mediaCaptureClientCorrelationId", "submittedTimestamp", "mediaPath"}, "mediaType='video/mp4'", null, null, null, "submittedTimestamp ASC ");
        if (query != null && query.getColumnName(0) != null && query.getColumnName(1) != null && query.getColumnName(2) != null && query.moveToFirst()) {
            if (Long.parseLong(query.getString(1)) > c5Var.h()) {
                return false;
            }
            e1.a().getWritableDatabase().delete(d(), "mediaCaptureClientCorrelationId=?", new String[]{query.getString(0)});
            string = query.getColumnName(2);
            e2.c(string);
            query.close();
        }
        return super.c((f5) c5Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public boolean d(c5 c5Var) {
        return e1.a().getWritableDatabase().update(d(), b(c5Var), "mediaCaptureClientCorrelationId=?", new String[]{c5Var.d()}) > 0 || c(c5Var);
    }
}
