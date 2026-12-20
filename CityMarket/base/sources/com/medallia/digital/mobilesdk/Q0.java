package com.medallia.digital.mobilesdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.text.TextUtils;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class Q0 extends AbstractC2559l0<O0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f24169a = "formData";

    public class a extends HashMap<String, String> {
        public a() {
            put("formId", "TEXT");
            put(Constants.NAME, "TEXT");
            put("fromJson", "TEXT");
            put("templatePath", "TEXT");
            put("templateId", "TEXT");
            put("title", "TEXT");
            put("titleTextColor", "TEXT");
            put("titleBackgroundColor", "TEXT");
            put("formType", "TEXT");
            put("formStatus", "INTEGER");
            put("inviteData", "TEXT");
            put("viewType", "TEXT");
            put("isPreloaded", "INTEGER");
            put("formLanguage", "TEXT");
            put("isRtl", "INTEGER");
            put("poweredBy", "INTEGER");
            put("thankYouData", "TEXT");
            put("isBlockNetworkInForm", "INTEGER");
            put("redirectLinks", "TEXT");
            put("templateDebugRemoteUrl", "TEXT");
            put("urlVersion", "TEXT");
            put("shouldDownloadDebugForm", "INTEGER");
            put("headerThemeName", "TEXT");
            put("isDarkModeEnabled", "INTEGER");
            put("closeOrBackWcagString", "TEXT");
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f24171a = "formId";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f24172b = "name";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f24173c = "fromJson";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f24174d = "templatePath";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f24175e = "templateId";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f24176f = "title";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f24177g = "titleTextColor";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f24178h = "titleBackgroundColor";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f24179i = "formType";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f24180j = "formStatus";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f24181k = "inviteData";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f24182l = "viewType";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f24183m = "isPreloaded";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f24184n = "formLanguage";

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f24185o = "isRtl";

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f24186p = "poweredBy";

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f24187q = "thankYouData";

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final String f24188r = "redirectLinks";

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final String f24189s = "isBlockNetworkInForm";

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final String f24190t = "templateDebugRemoteUrl";

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final String f24191u = "urlVersion";

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final String f24192v = "shouldDownloadDebugForm";

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final String f24193w = "headerThemeName";

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f24194x = "isDarkModeEnabled";

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f24195y = "closeOrBackWcagString";

        private b() {
        }
    }

    private InviteData a(Cursor cursor) {
        String string = cursor.getString(cursor.getColumnIndex("inviteData"));
        try {
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return new InviteData(new JSONObject(string));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return null;
        }
    }

    private ArrayList<String> b(Cursor cursor) {
        String string = cursor.getString(cursor.getColumnIndex("redirectLinks"));
        try {
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return ModelFactory.getInstance().getStringArray(new JSONArray(string));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return null;
        }
    }

    private N3 c(Cursor cursor) {
        String string = cursor.getString(cursor.getColumnIndex("thankYouData"));
        try {
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return new N3(new JSONObject(string));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return null;
        }
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public boolean a(O0 o10) {
        if (o10 == null || TextUtils.isEmpty(o10.getFormId())) {
            a(true, "delete (invalid data) - ".concat(o10 == null ? "record is null" : "formId is not valid"));
            return false;
        }
        boolean z10 = C2541i0.a().getWritableDatabase().delete(d(), "formId=?", new String[]{o10.getFormId()}) > 0;
        a(!z10, "delete - " + o10);
        return z10;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public boolean a(Object... objArr) {
        return false;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public long b() {
        try {
            return DatabaseUtils.queryNumEntries(C2541i0.a().getWritableDatabase(), f24169a);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return 0L;
        }
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public ContentValues b(O0 o10) {
        ContentValues contentValues = new ContentValues();
        if (o10 != null) {
            contentValues.put("formId", o10.getFormId());
            contentValues.put(Constants.NAME, o10.b());
            contentValues.put("fromJson", o10.a());
            contentValues.put("templatePath", o10.g());
            contentValues.put("templateId", o10.h());
            contentValues.put("title", o10.getTitle());
            contentValues.put("titleTextColor", o10.getTitleTextColor());
            contentValues.put("titleBackgroundColor", o10.getTitleBackgroundColor());
            contentValues.put("formType", o10.getFormType() != null ? o10.getFormType().toString() : null);
            contentValues.put("formStatus", o10.c() != null ? Integer.valueOf(o10.c().b()) : null);
            contentValues.put("inviteData", o10.getInviteData() != null ? o10.getInviteData().toJsonString() : null);
            contentValues.put("viewType", o10.getFormViewType() != null ? o10.getFormViewType().toString() : null);
            contentValues.put("isPreloaded", Integer.valueOf(o10.k() ? 1 : 0));
            contentValues.put("formLanguage", o10.getFormLanguage());
            contentValues.put("isRtl", Integer.valueOf(o10.isRtl() ? 1 : 0));
            contentValues.put("poweredBy", Integer.valueOf(o10.isPoweredByVisible() ? 1 : 0));
            contentValues.put("thankYouData", o10.i() != null ? o10.i().t() : null);
            contentValues.put("isBlockNetworkInForm", Integer.valueOf(o10.j() ? 1 : 0));
            contentValues.put("redirectLinks", o10.e() != null ? ModelFactory.getInstance().getStringArrayAsJsonString(o10.e()) : null);
            contentValues.put("templateDebugRemoteUrl", o10.getTemplateDebugRemoteUrl());
            contentValues.put("urlVersion", o10.getUrlVersion());
            contentValues.put("shouldDownloadDebugForm", Integer.valueOf(o10.m() ? 1 : 0));
            contentValues.put("headerThemeName", o10.getHeaderThemeName());
            contentValues.put("isDarkModeEnabled", Integer.valueOf(o10.isDarkModeEnabled() ? 1 : 0));
            contentValues.put("closeOrBackWcagString", o10.getCloseOrBackWcagString());
        }
        return contentValues;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public ArrayList<O0> c(Object... objArr) {
        ArrayList<O0> arrayList = new ArrayList<>();
        Cursor cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, null, null, null, null, null);
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                do {
                    arrayList.add(new O0(cursorQuery.getString(cursorQuery.getColumnIndex("formId")), cursorQuery.getString(cursorQuery.getColumnIndex(Constants.NAME)), cursorQuery.getString(cursorQuery.getColumnIndex("fromJson")), cursorQuery.getString(cursorQuery.getColumnIndex("templatePath")), cursorQuery.getString(cursorQuery.getColumnIndex("templateId")), new C2520e3().a(cursorQuery.getString(cursorQuery.getColumnIndex("formId"))), cursorQuery.getString(cursorQuery.getColumnIndex("title")), cursorQuery.getString(cursorQuery.getColumnIndex("titleTextColor")), cursorQuery.getString(cursorQuery.getColumnIndex("titleBackgroundColor")), FormTriggerType.fromString(cursorQuery.getString(cursorQuery.getColumnIndex("formType"))), O0.a.a(cursorQuery.getInt(cursorQuery.getColumnIndex("formStatus"))), a(cursorQuery), FormViewType.fromString(cursorQuery.getString(cursorQuery.getColumnIndex("viewType"))), cursorQuery.getInt(cursorQuery.getColumnIndex("isPreloaded")) == 1, cursorQuery.getString(cursorQuery.getColumnIndex("formLanguage")), cursorQuery.getInt(cursorQuery.getColumnIndex("isRtl")) == 1, cursorQuery.getInt(cursorQuery.getColumnIndex("poweredBy")) == 1, c(cursorQuery), cursorQuery.getInt(cursorQuery.getColumnIndex("isBlockNetworkInForm")) == 1, b(cursorQuery), cursorQuery.getString(cursorQuery.getColumnIndex("templateDebugRemoteUrl")), cursorQuery.getString(cursorQuery.getColumnIndex("urlVersion")), cursorQuery.getInt(cursorQuery.getColumnIndex("shouldDownloadDebugForm")) == 1, cursorQuery.getString(cursorQuery.getColumnIndex("headerThemeName")), cursorQuery.getInt(cursorQuery.getColumnIndex("isDarkModeEnabled")) == 1, cursorQuery.getString(cursorQuery.getColumnIndex("closeOrBackWcagString"))));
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
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean d(O0 o10) {
        return C2541i0.a().getWritableDatabase().update(d(), b(o10), "formId=?", new String[]{o10.getFormId()}) > 0 || super.c(o10);
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public O0 b(Object... objArr) {
        Object obj;
        Cursor cursorQuery;
        O0 o10 = null;
        if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null && (obj instanceof String) && (cursorQuery = C2541i0.a().getReadableDatabase().query(d(), null, "formId=?", new String[]{(String) obj}, null, null, null)) != null) {
            if (cursorQuery.moveToFirst()) {
                o10 = new O0(cursorQuery.getString(cursorQuery.getColumnIndex("formId")), cursorQuery.getString(cursorQuery.getColumnIndex(Constants.NAME)), cursorQuery.getString(cursorQuery.getColumnIndex("fromJson")), cursorQuery.getString(cursorQuery.getColumnIndex("templatePath")), cursorQuery.getString(cursorQuery.getColumnIndex("templateId")), new C2520e3().a(cursorQuery.getString(cursorQuery.getColumnIndex("formId"))), cursorQuery.getString(cursorQuery.getColumnIndex("title")), cursorQuery.getString(cursorQuery.getColumnIndex("titleTextColor")), cursorQuery.getString(cursorQuery.getColumnIndex("titleBackgroundColor")), FormTriggerType.fromString(cursorQuery.getString(cursorQuery.getColumnIndex("formType"))), O0.a.a(cursorQuery.getInt(cursorQuery.getColumnIndex("formStatus"))), a(cursorQuery), FormViewType.fromString(cursorQuery.getString(cursorQuery.getColumnIndex("viewType"))), cursorQuery.getInt(cursorQuery.getColumnIndex("isPreloaded")) == 1, cursorQuery.getString(cursorQuery.getColumnIndex("formLanguage")), cursorQuery.getInt(cursorQuery.getColumnIndex("isRtl")) == 1, cursorQuery.getInt(cursorQuery.getColumnIndex("poweredBy")) == 1, c(cursorQuery), cursorQuery.getInt(cursorQuery.getColumnIndex("isBlockNetworkInForm")) == 1, b(cursorQuery), cursorQuery.getString(cursorQuery.getColumnIndex("templateDebugRemoteUrl")), cursorQuery.getString(cursorQuery.getColumnIndex("urlVersion")), cursorQuery.getInt(cursorQuery.getColumnIndex("shouldDownloadDebugForm")) == 1, cursorQuery.getString(cursorQuery.getColumnIndex("headerThemeName")), cursorQuery.getInt(cursorQuery.getColumnIndex("isDarkModeEnabled")) == 1, cursorQuery.getString(cursorQuery.getColumnIndex("closeOrBackWcagString")));
            }
            cursorQuery.close();
        }
        return o10;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2559l0
    public String d() {
        return f24169a;
    }
}
