package com.onesignal;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.firebase.messaging.Constants;
import com.onesignal.j4;
import com.onesignal.w3;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class b2 {

    /* renamed from: a, reason: collision with root package name */
    private final d4 f24978a;

    /* renamed from: b, reason: collision with root package name */
    private final e2 f24979b;

    /* renamed from: c, reason: collision with root package name */
    private final a3 f24980c;

    /* renamed from: d, reason: collision with root package name */
    private int f24981d = 0;

    class a extends JSONObject {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24982a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f24983b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f24984c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f24985d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f24986e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f24987f;

        a(String str, int i10, String str2, String str3, String str4, boolean z10) {
            this.f24982a = str;
            this.f24983b = i10;
            this.f24984c = str2;
            this.f24985d = str3;
            this.f24986e = str4;
            this.f24987f = z10;
            put("app_id", str);
            put("device_type", i10);
            put("player_id", str2);
            put("click_id", str3);
            put("variant_id", str4);
            if (z10) {
                put("first_click", true);
            }
        }
    }

    class b extends j4.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Set f24989a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f24990b;

        b(Set set, i iVar) {
            this.f24989a = set;
            this.f24990b = iVar;
        }

        @Override // com.onesignal.j4.g
        void a(int i10, String str, Throwable th) {
            b2.this.u("engagement", i10, str);
            this.f24990b.a(str);
        }

        @Override // com.onesignal.j4.g
        void b(String str) {
            b2.this.v("engagement", str);
            b2.this.w(this.f24989a);
        }
    }

    class c extends JSONObject {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24992a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24993b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f24994c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f24995d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f24996e;

        c(String str, String str2, String str3, int i10, String str4) {
            this.f24992a = str;
            this.f24993b = str2;
            this.f24994c = str3;
            this.f24995d = i10;
            this.f24996e = str4;
            put("app_id", str);
            put("player_id", str2);
            put("variant_id", str3);
            put("device_type", i10);
            put("page_id", str4);
        }
    }

    class d extends j4.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Set f24998a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f24999b;

        d(Set set, i iVar) {
            this.f24998a = set;
            this.f24999b = iVar;
        }

        @Override // com.onesignal.j4.g
        void a(int i10, String str, Throwable th) {
            b2.this.u("page impression", i10, str);
            this.f24999b.a(str);
        }

        @Override // com.onesignal.j4.g
        void b(String str) {
            b2.this.v("page impression", str);
            b2.this.C(this.f24998a);
        }
    }

    class e extends JSONObject {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f25001a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f25002b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f25003c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f25004d;

        e(String str, String str2, String str3, int i10) {
            this.f25001a = str;
            this.f25002b = str2;
            this.f25003c = str3;
            this.f25004d = i10;
            put("app_id", str);
            put("player_id", str2);
            put("variant_id", str3);
            put("device_type", i10);
            put("first_impression", true);
        }
    }

    class f extends j4.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Set f25006a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f25007b;

        f(Set set, i iVar) {
            this.f25006a = set;
            this.f25007b = iVar;
        }

        @Override // com.onesignal.j4.g
        void a(int i10, String str, Throwable th) {
            b2.this.u("impression", i10, str);
            this.f25007b.a(str);
        }

        @Override // com.onesignal.j4.g
        void b(String str) {
            b2.this.v("impression", str);
            b2.this.z(this.f25006a);
        }
    }

    class g extends j4.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f25009a;

        g(i iVar) {
            this.f25009a = iVar;
        }

        @Override // com.onesignal.j4.g
        void a(int i10, String str, Throwable th) {
            b2.this.u("html", i10, str);
            this.f25009a.a(str);
        }

        @Override // com.onesignal.j4.g
        void b(String str) {
            this.f25009a.onSuccess(str);
        }
    }

    class h extends j4.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f25011a;

        h(i iVar) {
            this.f25011a = iVar;
        }

        @Override // com.onesignal.j4.g
        void a(int i10, String str, Throwable th) {
            b2.this.u("html", i10, str);
            JSONObject jSONObject = new JSONObject();
            try {
                if (!OSUtils.U(i10) || b2.this.f24981d >= OSUtils.f24881a) {
                    b2.this.f24981d = 0;
                    jSONObject.put("retry", false);
                } else {
                    b2.g(b2.this);
                    jSONObject.put("retry", true);
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            this.f25011a.a(jSONObject.toString());
        }

        @Override // com.onesignal.j4.g
        void b(String str) {
            b2.this.f24981d = 0;
            this.f25011a.onSuccess(str);
        }
    }

    interface i {
        void a(String str);

        void onSuccess(String str);
    }

    b2(d4 d4Var, e2 e2Var, a3 a3Var) {
        this.f24978a = d4Var;
        this.f24979b = e2Var;
        this.f24980c = a3Var;
    }

    static /* synthetic */ int g(b2 b2Var) {
        int i10 = b2Var.f24981d;
        b2Var.f24981d = i10 + 1;
        return i10;
    }

    private void i(Set set) {
        String str;
        Set g10;
        if (set == null || set.size() <= 0 || (g10 = h4.g((str = h4.f25168a), "PREFS_OS_CLICKED_CLICK_IDS_IAMS", null)) == null || g10.size() <= 0) {
            return;
        }
        g10.removeAll(set);
        h4.n(str, "PREFS_OS_CLICKED_CLICK_IDS_IAMS", g10);
    }

    private void j(Set set) {
        if (set == null || set.size() <= 0) {
            return;
        }
        String str = h4.f25168a;
        Set g10 = h4.g(str, "PREFS_OS_DISPLAYED_IAMS", null);
        Set g11 = h4.g(str, "PREFS_OS_IMPRESSIONED_IAMS", null);
        if (g10 != null && g10.size() > 0) {
            g10.removeAll(set);
            h4.n(str, "PREFS_OS_DISPLAYED_IAMS", g10);
        }
        if (g11 == null || g11.size() <= 0) {
            return;
        }
        g11.removeAll(set);
        h4.n(str, "PREFS_OS_IMPRESSIONED_IAMS", g11);
    }

    private String t(String str, String str2, String str3) {
        if (str2 == null) {
            this.f24979b.c("Unable to find a variant for in-app message " + str);
            return null;
        }
        return "in_app_messages/" + str + "/variants/" + str2 + "/html?app_id=" + str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(String str, int i10, String str2) {
        this.f24979b.c("Encountered a " + i10 + " error while attempting in-app message " + str + " request: " + str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(String str, String str2) {
        this.f24979b.b("Successful post for in-app message " + str + " request: " + str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(Set set) {
        this.f24980c.g(h4.f25168a, "PREFS_OS_CLICKED_CLICK_IDS_IAMS", set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(Set set) {
        this.f24980c.g(h4.f25168a, "PREFS_OS_IMPRESSIONED_IAMS", set);
    }

    synchronized void A(s1 s1Var) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(Constants.MessagePayloadKeys.MSGID_SERVER, s1Var.f25392a);
        contentValues.put("display_quantity", Integer.valueOf(s1Var.e().a()));
        contentValues.put("last_display", Long.valueOf(s1Var.e().b()));
        contentValues.put("click_ids", s1Var.c().toString());
        contentValues.put("displayed_in_session", Boolean.valueOf(s1Var.g()));
        if (this.f24978a.a("in_app_message", contentValues, "message_id = ?", new String[]{s1Var.f25392a}) == 0) {
            this.f24978a.e("in_app_message", null, contentValues);
        }
    }

    void B(Date date) {
        this.f24980c.i(h4.f25168a, "PREFS_OS_LAST_TIME_IAM_DISMISSED", date != null ? date.toString() : null);
    }

    void C(Set set) {
        this.f24980c.g(h4.f25168a, "PREFS_OS_PAGE_IMPRESSIONED_IAMS", set);
    }

    void D(String str, String str2, String str3, int i10, String str4, String str5, boolean z10, Set set, i iVar) {
        try {
            j4.j("in_app_messages/" + str4 + "/click", new a(str, i10, str2, str5, str3, z10), new b(set, iVar));
        } catch (JSONException e10) {
            e10.printStackTrace();
            this.f24979b.c("Unable to execute in-app message action HTTP request due to invalid JSON");
        }
    }

    void E(String str, String str2, String str3, int i10, String str4, Set set, i iVar) {
        try {
            j4.j("in_app_messages/" + str4 + "/impression", new e(str, str2, str3, i10), new f(set, iVar));
        } catch (JSONException e10) {
            e10.printStackTrace();
            this.f24979b.c("Unable to execute in-app message impression HTTP request due to invalid JSON");
        }
    }

    void F(String str, String str2, String str3, int i10, String str4, String str5, Set set, i iVar) {
        try {
            j4.j("in_app_messages/" + str4 + "/pageImpression", new c(str, str2, str3, i10, str5), new d(set, iVar));
        } catch (JSONException e10) {
            e10.printStackTrace();
            this.f24979b.c("Unable to execute in-app message impression HTTP request due to invalid JSON");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x007a, code lost:
    
        if (r12.isClosed() == false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    synchronized void h() {
        String[] strArr = {Constants.MessagePayloadKeys.MSGID_SERVER, "click_ids"};
        String[] strArr2 = {String.valueOf((System.currentTimeMillis() / 1000) - 15552000)};
        Set K = OSUtils.K();
        Set K2 = OSUtils.K();
        Cursor cursor = null;
        try {
            try {
                cursor = this.f24978a.c("in_app_message", strArr, "last_display < ?", strArr2, null, null, null);
                if (cursor != null && cursor.getCount() != 0) {
                    if (cursor.moveToFirst()) {
                        do {
                            String string = cursor.getString(cursor.getColumnIndex(Constants.MessagePayloadKeys.MSGID_SERVER));
                            String string2 = cursor.getString(cursor.getColumnIndex("click_ids"));
                            K.add(string);
                            K2.addAll(OSUtils.L(new JSONArray(string2)));
                        } while (cursor.moveToNext());
                    }
                }
                w3.g1(w3.w.DEBUG, "Attempted to clean 6 month old IAM data, but none exists!");
            } finally {
                if (0 != 0 && !cursor.isClosed()) {
                    cursor.close();
                }
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
            if (0 != 0 && !cursor.isClosed()) {
                cursor.close();
            }
            this.f24978a.d("in_app_message", "last_display < ?", strArr2);
            j(K);
            i(K2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0077, code lost:
    
        if (r1.isClosed() == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0079, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008c, code lost:
    
        if (r1.isClosed() == false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    synchronized List k() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = this.f24978a.c("in_app_message", null, null, null, null, null, null);
                if (cursor.moveToFirst()) {
                    do {
                        String string = cursor.getString(cursor.getColumnIndex(Constants.MessagePayloadKeys.MSGID_SERVER));
                        String string2 = cursor.getString(cursor.getColumnIndex("click_ids"));
                        int i10 = cursor.getInt(cursor.getColumnIndex("display_quantity"));
                        long j10 = cursor.getLong(cursor.getColumnIndex("last_display"));
                        boolean z10 = true;
                        if (cursor.getInt(cursor.getColumnIndex("displayed_in_session")) != 1) {
                            z10 = false;
                        }
                        arrayList.add(new s1(string, OSUtils.L(new JSONArray(string2)), z10, new a2(i10, j10)));
                    } while (cursor.moveToNext());
                }
            } catch (JSONException e10) {
                w3.b(w3.w.ERROR, "Generating JSONArray from iam click ids:JSON Failed.", e10);
                if (cursor != null) {
                }
                return arrayList;
            }
        } catch (Throwable th) {
            if (cursor != null && !cursor.isClosed()) {
                cursor.close();
            }
            throw th;
        }
        return arrayList;
    }

    Set l() {
        return this.f24980c.c(h4.f25168a, "PREFS_OS_CLICKED_CLICK_IDS_IAMS", null);
    }

    Set m() {
        return this.f24980c.c(h4.f25168a, "PREFS_OS_DISPLAYED_IAMS", null);
    }

    void n(String str, String str2, String str3, i iVar) {
        j4.e(t(str2, str3, str), new h(iVar), null);
    }

    void o(String str, String str2, i iVar) {
        j4.e("in_app_messages/device_preview?preview_id=" + str2 + "&app_id=" + str, new g(iVar), null);
    }

    Set p() {
        return this.f24980c.c(h4.f25168a, "PREFS_OS_IMPRESSIONED_IAMS", null);
    }

    Date q() {
        String e10 = this.f24980c.e(h4.f25168a, "PREFS_OS_LAST_TIME_IAM_DISMISSED", null);
        if (e10 == null) {
            return null;
        }
        try {
            return new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy", Locale.ENGLISH).parse(e10);
        } catch (ParseException e11) {
            w3.g1(w3.w.ERROR, e11.getLocalizedMessage());
            return null;
        }
    }

    String r() {
        return this.f24980c.e(h4.f25168a, "PREFS_OS_CACHED_IAMS", null);
    }

    Set s() {
        return this.f24980c.c(h4.f25168a, "PREFS_OS_PAGE_IMPRESSIONED_IAMS", null);
    }

    void x(Set set) {
        this.f24980c.g(h4.f25168a, "PREFS_OS_DISPLAYED_IAMS", set);
    }

    void y(String str) {
        this.f24980c.i(h4.f25168a, "PREFS_OS_CACHED_IAMS", str);
    }
}
