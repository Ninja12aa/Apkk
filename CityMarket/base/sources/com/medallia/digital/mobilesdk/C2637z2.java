package com.medallia.digital.mobilesdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.z2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2637z2 extends AbstractC2559l0<C2622w2> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f25531a = 7;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f25532b = 3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f25533c = "mediaFeedbacks";

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.z2$a */
    public class a extends HashMap<String, String> {
        public a() {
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

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.z2$b */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f25535a = "mediaCaptureClientCorrelationId";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f25536b = "feedbackClientCorrelationId";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f25537c = "formId";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f25538d = "formName";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f25539e = "submittedTimestamp";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f25540f = "mediaPath";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f25541g = "mediaType";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f25542h = "ecId";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f25543i = "numberOfRetries";

        private b() {
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.z2$c */
    public enum c {
        VIDEO,
        AUDIO
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public boolean a(C2622w2 c2622w2) {
        return C2541i0.a().getWritableDatabase().delete(d(), "mediaCaptureClientCorrelationId=?", new String[]{c2622w2.d()}) > 0;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public boolean a(Object... objArr) {
        Object obj;
        return objArr != null && objArr.length > 0 && (obj = objArr[0]) != null && (obj instanceof Long) && C2541i0.a().getWritableDatabase().delete(d(), "submittedTimestamp<=?", new String[]{String.valueOf(objArr[0])}) > 0;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public long b() {
        try {
            return DatabaseUtils.queryNumEntries(C2541i0.a().getWritableDatabase(), f25533c);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return 0L;
        }
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public ContentValues b(C2622w2 c2622w2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("mediaCaptureClientCorrelationId", c2622w2.d());
        contentValues.put("feedbackClientCorrelationId", c2622w2.b());
        contentValues.put("formId", c2622w2.getFormId());
        contentValues.put("formName", c2622w2.c());
        contentValues.put("submittedTimestamp", Long.valueOf(c2622w2.h()));
        contentValues.put("mediaPath", c2622w2.e());
        contentValues.put("mediaType", c2622w2.f());
        contentValues.put("ecId", c2622w2.a());
        contentValues.put("numberOfRetries", Integer.valueOf(c2622w2.g()));
        return contentValues;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004f  */
    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public ArrayList<C2622w2> c(Object... objArr) {
        Cursor cursorQuery;
        ArrayList<C2622w2> arrayList = new ArrayList<>();
        if (objArr == null || objArr.length <= 0) {
            cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, null, null, null, null, "submittedTimestamp DESC");
        } else {
            Object obj = objArr[0];
            if (obj instanceof c) {
                int iOrdinal = ((c) obj).ordinal();
                if (iOrdinal == 0) {
                    cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, "mediaType='video/mp4'", null, null, null, "submittedTimestamp DESC");
                } else if (iOrdinal != 1) {
                    cursorQuery = null;
                } else {
                    cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, "mediaType='audio/wav'", null, null, null, "submittedTimestamp DESC");
                }
            } else {
                cursorQuery = null;
            }
        }
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                do {
                    arrayList.add(new C2622w2(cursorQuery.getString(cursorQuery.getColumnIndex("mediaCaptureClientCorrelationId")), cursorQuery.getString(cursorQuery.getColumnIndex("feedbackClientCorrelationId")), cursorQuery.getString(cursorQuery.getColumnIndex("mediaPath")), cursorQuery.getString(cursorQuery.getColumnIndex("formId")), cursorQuery.getString(cursorQuery.getColumnIndex("formName")), cursorQuery.getString(cursorQuery.getColumnIndex("mediaType")), cursorQuery.getLong(cursorQuery.getColumnIndex("submittedTimestamp")), cursorQuery.getString(cursorQuery.getColumnIndex("ecId")), cursorQuery.getInt(cursorQuery.getColumnIndex("numberOfRetries"))));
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
    public boolean c(C2622w2 c2622w2) {
        Cursor cursorQuery;
        int size = c(new Object[0]).size();
        int size2 = c(c.VIDEO).size();
        String strD = B2.d(c2622w2.f());
        if (size2 >= 3 && strD != null && (strD.equals("video") || strD.equals("upload"))) {
            Cursor cursorQuery2 = C2541i0.a().getReadableDatabase().query(d(), new String[]{"mediaCaptureClientCorrelationId", "submittedTimestamp", "mediaPath"}, "mediaType='video/mp4'", null, null, null, "submittedTimestamp ASC ");
            if (cursorQuery2 != null && cursorQuery2.getColumnName(0) != null && cursorQuery2.getColumnName(1) != null && cursorQuery2.getColumnName(2) != null && cursorQuery2.moveToFirst()) {
                if (Long.parseLong(cursorQuery2.getString(1)) > c2622w2.h()) {
                    return false;
                }
                C2541i0.a().getWritableDatabase().delete(d(), "mediaCaptureClientCorrelationId=?", new String[]{cursorQuery2.getString(0)});
                L0.c(cursorQuery2.getColumnName(2));
                cursorQuery2.close();
            }
        } else if (size >= 7 && (cursorQuery = C2541i0.a().getReadableDatabase().query(d(), new String[]{"mediaCaptureClientCorrelationId", "submittedTimestamp", "mediaPath"}, null, null, null, null, "submittedTimestamp ASC ")) != null && cursorQuery.moveToFirst() && cursorQuery.getColumnName(0) != null && cursorQuery.getColumnName(1) != null && cursorQuery.getColumnName(2) != null) {
            if (Long.parseLong(cursorQuery.getString(1)) > c2622w2.h()) {
                return false;
            }
            C2541i0.a().getWritableDatabase().delete(d(), "mediaCaptureClientCorrelationId=?", new String[]{cursorQuery.getString(0)});
            L0.c(cursorQuery.getString(2));
            cursorQuery.close();
        }
        return super.c(c2622w2);
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C2622w2 b(Object... objArr) {
        return null;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public String d() {
        return f25533c;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public boolean d(C2622w2 c2622w2) {
        return C2541i0.a().getWritableDatabase().update(d(), b(c2622w2), "mediaCaptureClientCorrelationId=?", new String[]{c2622w2.d()}) > 0 || c(c2622w2);
    }
}
