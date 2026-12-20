package com.medallia.digital.mobilesdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.text.TextUtils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.medallia.digital.mobilesdk.h2;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class i2 extends g1<h2> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f23617a = "formData";

    class a extends HashMap<String, String> {
        a() {
            put("formId", "TEXT");
            put(AppMeasurementSdk.ConditionalUserProperty.NAME, "TEXT");
            put("fromJson", "TEXT");
            put("templatePath", "TEXT");
            put("templateId", "TEXT");
            put("title", "TEXT");
            put("titleTextColor", "TEXT");
            put("titleBackgroundColor", "TEXT");
            put("formType", "TEXT");
            put("formStatus", "INTEGER");
            put("transitionType", "TEXT");
            put("inviteData", "TEXT");
            put("viewType", "TEXT");
            put("isPreloaded", "INTEGER");
            put("formLanguage", "TEXT");
            put("poweredBy", "INTEGER");
            put("thankYouData", "TEXT");
            put("isBlockNetworkInForm", "INTEGER");
            put("redirectLinks", "TEXT");
            put("templateDebugRemoteUrl", "TEXT");
            put("urlVersion", "TEXT");
            put("shouldDownloadDebugForm", "INTEGER");
            put("headerThemeName", "TEXT");
            put("isDarkModeEnabled", "INTEGER");
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final String f23619a = "formId";

        /* renamed from: b, reason: collision with root package name */
        private static final String f23620b = "name";

        /* renamed from: c, reason: collision with root package name */
        private static final String f23621c = "fromJson";

        /* renamed from: d, reason: collision with root package name */
        private static final String f23622d = "templatePath";

        /* renamed from: e, reason: collision with root package name */
        private static final String f23623e = "templateId";

        /* renamed from: f, reason: collision with root package name */
        private static final String f23624f = "title";

        /* renamed from: g, reason: collision with root package name */
        private static final String f23625g = "titleTextColor";

        /* renamed from: h, reason: collision with root package name */
        private static final String f23626h = "titleBackgroundColor";

        /* renamed from: i, reason: collision with root package name */
        private static final String f23627i = "formType";

        /* renamed from: j, reason: collision with root package name */
        private static final String f23628j = "formStatus";

        /* renamed from: k, reason: collision with root package name */
        private static final String f23629k = "transitionType";

        /* renamed from: l, reason: collision with root package name */
        private static final String f23630l = "inviteData";

        /* renamed from: m, reason: collision with root package name */
        private static final String f23631m = "viewType";

        /* renamed from: n, reason: collision with root package name */
        private static final String f23632n = "isPreloaded";

        /* renamed from: o, reason: collision with root package name */
        private static final String f23633o = "formLanguage";

        /* renamed from: p, reason: collision with root package name */
        private static final String f23634p = "poweredBy";

        /* renamed from: q, reason: collision with root package name */
        private static final String f23635q = "thankYouData";

        /* renamed from: r, reason: collision with root package name */
        private static final String f23636r = "redirectLinks";

        /* renamed from: s, reason: collision with root package name */
        private static final String f23637s = "isBlockNetworkInForm";

        /* renamed from: t, reason: collision with root package name */
        private static final String f23638t = "templateDebugRemoteUrl";

        /* renamed from: u, reason: collision with root package name */
        private static final String f23639u = "urlVersion";

        /* renamed from: v, reason: collision with root package name */
        private static final String f23640v = "shouldDownloadDebugForm";

        /* renamed from: w, reason: collision with root package name */
        private static final String f23641w = "headerThemeName";

        /* renamed from: x, reason: collision with root package name */
        private static final String f23642x = "isDarkModeEnabled";

        private b() {
        }
    }

    i2() {
    }

    private InviteData a(Cursor cursor) {
        String string = cursor.getString(cursor.getColumnIndex("inviteData"));
        try {
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return new InviteData(new JSONObject(string));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return null;
        }
    }

    private q7 c(Cursor cursor) {
        String string = cursor.getString(cursor.getColumnIndex("thankYouData"));
        try {
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return new q7(new JSONObject(string));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return null;
        }
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected long b() {
        try {
            return DatabaseUtils.queryNumEntries(e1.a().getWritableDatabase(), f23617a);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public h2 b(Object... objArr) {
        Object obj;
        Cursor query;
        h2 h2Var = null;
        if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null && (obj instanceof String) && (query = e1.a().getReadableDatabase().query(d(), null, "formId=?", new String[]{(String) obj}, null, null, null)) != null) {
            if (query.moveToFirst()) {
                h2Var = new h2(query.getString(query.getColumnIndex("formId")), query.getString(query.getColumnIndex(AppMeasurementSdk.ConditionalUserProperty.NAME)), query.getString(query.getColumnIndex("fromJson")), query.getString(query.getColumnIndex("templatePath")), query.getString(query.getColumnIndex("templateId")), new k6().a(query.getString(query.getColumnIndex("formId"))), query.getString(query.getColumnIndex("title")), query.getString(query.getColumnIndex("titleTextColor")), query.getString(query.getColumnIndex("titleBackgroundColor")), FormTriggerType.fromString(query.getString(query.getColumnIndex("formType"))), h2.a.a(query.getInt(query.getColumnIndex("formStatus"))), b8.a(query.getString(query.getColumnIndex("transitionType"))), a(query), FormViewType.fromString(query.getString(query.getColumnIndex("viewType"))), query.getInt(query.getColumnIndex("isPreloaded")) == 1, query.getString(query.getColumnIndex("formLanguage")), query.getInt(query.getColumnIndex("poweredBy")) == 1, c(query), query.getInt(query.getColumnIndex("isBlockNetworkInForm")) == 1, b(query), query.getString(query.getColumnIndex("templateDebugRemoteUrl")), query.getString(query.getColumnIndex("urlVersion")), query.getInt(query.getColumnIndex("shouldDownloadDebugForm")) == 1, query.getString(query.getColumnIndex("headerThemeName")), query.getInt(query.getColumnIndex("isDarkModeEnabled")) == 1);
            }
            query.close();
        }
        return h2Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public boolean a(h2 h2Var) {
        StringBuilder sb2;
        boolean z10 = true;
        if (h2Var == null || TextUtils.isEmpty(h2Var.getFormId())) {
            sb2 = new StringBuilder();
            sb2.append("delete (invalid data) - ");
            sb2.append(h2Var == null ? "record is null" : "formId is not valid");
        } else {
            r0 = e1.a().getWritableDatabase().delete(d(), "formId=?", new String[]{h2Var.getFormId()}) > 0;
            z10 = !r0;
            sb2 = new StringBuilder();
            sb2.append("delete - ");
            sb2.append(h2Var);
        }
        a(z10, sb2.toString());
        return r0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    public ContentValues b(h2 h2Var) {
        ContentValues contentValues = new ContentValues();
        if (h2Var != null) {
            contentValues.put("formId", h2Var.getFormId());
            contentValues.put(AppMeasurementSdk.ConditionalUserProperty.NAME, h2Var.b());
            contentValues.put("fromJson", h2Var.a());
            contentValues.put("templatePath", h2Var.g());
            contentValues.put("templateId", h2Var.h());
            contentValues.put("title", h2Var.getTitle());
            contentValues.put("titleTextColor", h2Var.getTitleTextColor());
            contentValues.put("titleBackgroundColor", h2Var.getTitleBackgroundColor());
            contentValues.put("formType", h2Var.getFormType() != null ? h2Var.getFormType().toString() : null);
            contentValues.put("formStatus", h2Var.c() != null ? Integer.valueOf(h2Var.c().a()) : null);
            contentValues.put("transitionType", h2Var.j() != null ? h2Var.j().a() : null);
            contentValues.put("inviteData", h2Var.getInviteData() != null ? h2Var.getInviteData().toJsonString() : null);
            contentValues.put("viewType", h2Var.getFormViewType() != null ? h2Var.getFormViewType().toString() : null);
            contentValues.put("isPreloaded", Integer.valueOf(h2Var.l() ? 1 : 0));
            contentValues.put("formLanguage", h2Var.getFormLanguage());
            contentValues.put("poweredBy", Integer.valueOf(h2Var.isPoweredByVisible() ? 1 : 0));
            contentValues.put("thankYouData", h2Var.i() != null ? h2Var.i().t() : null);
            contentValues.put("isBlockNetworkInForm", Integer.valueOf(h2Var.k() ? 1 : 0));
            contentValues.put("redirectLinks", h2Var.e() != null ? ModelFactory.getInstance().getStringArrayAsJsonString(h2Var.e()) : null);
            contentValues.put("templateDebugRemoteUrl", h2Var.getTemplateDebugRemoteUrl());
            contentValues.put("urlVersion", h2Var.getUrlVersion());
            contentValues.put("shouldDownloadDebugForm", Integer.valueOf(h2Var.n() ? 1 : 0));
            contentValues.put("headerThemeName", h2Var.getHeaderThemeName());
            contentValues.put("isDarkModeEnabled", Integer.valueOf(h2Var.isDarkModeEnabled() ? 1 : 0));
        }
        return contentValues;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected ArrayList<h2> c(Object... objArr) {
        ArrayList<h2> arrayList = new ArrayList<>();
        Cursor query = e1.a().getReadableDatabase().query(d(), null, null, null, null, null, null);
        if (query != null) {
            if (query.moveToFirst()) {
                do {
                    arrayList.add(new h2(query.getString(query.getColumnIndex("formId")), query.getString(query.getColumnIndex(AppMeasurementSdk.ConditionalUserProperty.NAME)), query.getString(query.getColumnIndex("fromJson")), query.getString(query.getColumnIndex("templatePath")), query.getString(query.getColumnIndex("templateId")), new k6().a(query.getString(query.getColumnIndex("formId"))), query.getString(query.getColumnIndex("title")), query.getString(query.getColumnIndex("titleTextColor")), query.getString(query.getColumnIndex("titleBackgroundColor")), FormTriggerType.fromString(query.getString(query.getColumnIndex("formType"))), h2.a.a(query.getInt(query.getColumnIndex("formStatus"))), b8.a(query.getString(query.getColumnIndex("transitionType"))), a(query), FormViewType.fromString(query.getString(query.getColumnIndex("viewType"))), query.getInt(query.getColumnIndex("isPreloaded")) == 1, query.getString(query.getColumnIndex("formLanguage")), query.getInt(query.getColumnIndex("poweredBy")) == 1, c(query), query.getInt(query.getColumnIndex("isBlockNetworkInForm")) == 1, b(query), query.getString(query.getColumnIndex("templateDebugRemoteUrl")), query.getString(query.getColumnIndex("urlVersion")), query.getInt(query.getColumnIndex("shouldDownloadDebugForm")) == 1, query.getString(query.getColumnIndex("headerThemeName")), query.getInt(query.getColumnIndex("isDarkModeEnabled")) == 1));
                } while (query.moveToNext());
            }
            query.close();
        }
        return arrayList;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected String d() {
        return f23617a;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected HashMap<String, String> c() {
        return new a();
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected boolean a(Object... objArr) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean d(h2 h2Var) {
        return e1.a().getWritableDatabase().update(d(), b(h2Var), "formId=?", new String[]{h2Var.getFormId()}) > 0 || super.c((i2) h2Var);
    }

    private ArrayList<String> b(Cursor cursor) {
        String string = cursor.getString(cursor.getColumnIndex("redirectLinks"));
        try {
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return ModelFactory.getInstance().getStringArray(new JSONArray(string));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return null;
        }
    }
}
