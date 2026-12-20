package com.onesignal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import com.genexus.android.websockets.WebSocketClient;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.onesignal.i2;
import com.onesignal.w3;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
abstract class j0 {

    class a implements i2.d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f25225a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f25226b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f25227c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f25228d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f25229e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f25230f;

        a(boolean z10, JSONObject jSONObject, Context context, int i10, String str, long j10) {
            this.f25225a = z10;
            this.f25226b = jSONObject;
            this.f25227c = context;
            this.f25228d = i10;
            this.f25229e = str;
            this.f25230f = j10;
        }

        @Override // com.onesignal.i2.d
        public void a(boolean z10) {
            if (this.f25225a || !z10) {
                OSNotificationWorkManager.b(this.f25227c, j2.b(this.f25226b), this.f25228d, this.f25229e, this.f25230f, this.f25225a, false);
                if (this.f25225a) {
                    OSUtils.V(100);
                }
            }
        }
    }

    class b implements d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f25231a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f25232b;

        b(f fVar, e eVar) {
            this.f25231a = fVar;
            this.f25232b = eVar;
        }

        @Override // com.onesignal.j0.d
        public void a(boolean z10) {
            if (!z10) {
                this.f25231a.d(true);
            }
            this.f25232b.a(this.f25231a);
        }
    }

    class c implements i2.d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f25233a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f25234b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Bundle f25235c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ d f25236d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ JSONObject f25237e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f25238f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f25239g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ f f25240h;

        c(boolean z10, Context context, Bundle bundle, d dVar, JSONObject jSONObject, long j10, boolean z11, f fVar) {
            this.f25233a = z10;
            this.f25234b = context;
            this.f25235c = bundle;
            this.f25236d = dVar;
            this.f25237e = jSONObject;
            this.f25238f = j10;
            this.f25239g = z11;
            this.f25240h = fVar;
        }

        @Override // com.onesignal.i2.d
        public void a(boolean z10) {
            if (this.f25233a || !z10) {
                OSNotificationWorkManager.b(this.f25234b, j2.b(this.f25237e), this.f25235c.containsKey("android_notif_id") ? this.f25235c.getInt("android_notif_id") : 0, this.f25237e.toString(), this.f25238f, this.f25233a, this.f25239g);
                this.f25240h.g(true);
                this.f25236d.a(true);
                return;
            }
            w3.a(w3.w.DEBUG, "startNotificationProcessing returning, with context: " + this.f25234b + " and bundle: " + this.f25235c);
            this.f25236d.a(false);
        }
    }

    interface d {
        void a(boolean z10);
    }

    interface e {
        void a(f fVar);
    }

    static class f {

        /* renamed from: a, reason: collision with root package name */
        private boolean f25241a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f25242b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f25243c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f25244d;

        f() {
        }

        boolean a() {
            return this.f25242b;
        }

        public boolean b() {
            return this.f25244d;
        }

        boolean c() {
            return !this.f25241a || this.f25242b || this.f25243c || this.f25244d;
        }

        void d(boolean z10) {
            this.f25242b = z10;
        }

        public void e(boolean z10) {
            this.f25243c = z10;
        }

        void f(boolean z10) {
            this.f25241a = z10;
        }

        public void g(boolean z10) {
            this.f25244d = z10;
        }
    }

    static JSONObject a(Bundle bundle) {
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            try {
                jSONObject.put(str, bundle.get(str));
            } catch (JSONException e10) {
                w3.b(w3.w.ERROR, "bundleAsJSONObject error for key: " + str, e10);
            }
        }
        return jSONObject;
    }

    static JSONObject b(JSONObject jSONObject) {
        return new JSONObject(jSONObject.optString("custom"));
    }

    static boolean c(Bundle bundle) {
        return d(bundle, "licon") || d(bundle, "bicon") || bundle.getString("bg_img", null) != null;
    }

    private static boolean d(Bundle bundle, String str) {
        String trim = bundle.getString(str, "").trim();
        return trim.startsWith("http://") || trim.startsWith("https://");
    }

    static void e(k2 k2Var) {
        if (k2Var.m()) {
            w3.a(w3.w.DEBUG, "Marking restored or disabled notifications as dismissed: " + k2Var.toString());
            String str = "android_notification_id = " + k2Var.a();
            d4 g10 = d4.g(k2Var.d());
            ContentValues contentValues = new ContentValues();
            contentValues.put("dismissed", (Integer) 1);
            g10.a("notification", contentValues, str, null);
            j.c(g10, k2Var.d());
        }
    }

    private static void f(Bundle bundle) {
        String str;
        if (bundle.containsKey("o")) {
            try {
                JSONObject jSONObject = new JSONObject(bundle.getString("custom"));
                JSONObject jSONObject2 = jSONObject.has("a") ? jSONObject.getJSONObject("a") : new JSONObject();
                JSONArray jSONArray = new JSONArray(bundle.getString("o"));
                bundle.remove("o");
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                    String string = jSONObject3.getString("n");
                    jSONObject3.remove("n");
                    if (jSONObject3.has("i")) {
                        str = jSONObject3.getString("i");
                        jSONObject3.remove("i");
                    } else {
                        str = string;
                    }
                    jSONObject3.put("id", str);
                    jSONObject3.put("text", string);
                    if (jSONObject3.has("p")) {
                        jSONObject3.put("icon", jSONObject3.getString("p"));
                        jSONObject3.remove("p");
                    }
                }
                jSONObject2.put("actionButtons", jSONArray);
                jSONObject2.put("actionId", "__DEFAULT__");
                if (!jSONObject.has("a")) {
                    jSONObject.put("a", jSONObject2);
                }
                bundle.putString("custom", jSONObject.toString());
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
    }

    static JSONArray g(JSONObject jSONObject) {
        return new JSONArray().put(jSONObject);
    }

    static void h(Context context, Bundle bundle, e eVar) {
        f fVar = new f();
        if (!j2.d(bundle)) {
            eVar.a(fVar);
            return;
        }
        fVar.f(true);
        f(bundle);
        if (!w1.c(context, bundle)) {
            q(context, bundle, fVar, new b(fVar, eVar));
        } else {
            fVar.e(true);
            eVar.a(fVar);
        }
    }

    private static void i(k2 k2Var) {
        if (k2Var.n() || !k2Var.e().has(Constants.MessagePayloadKeys.COLLAPSE_KEY) || "do_not_collapse".equals(k2Var.e().optString(Constants.MessagePayloadKeys.COLLAPSE_KEY))) {
            return;
        }
        Cursor c10 = d4.g(k2Var.d()).c("notification", new String[]{"android_notification_id"}, "collapse_id = ? AND dismissed = 0 AND opened = 0 ", new String[]{k2Var.e().optString(Constants.MessagePayloadKeys.COLLAPSE_KEY)}, null, null, null);
        if (c10.moveToFirst()) {
            k2Var.f().t(c10.getInt(c10.getColumnIndex("android_notification_id")));
        }
        c10.close();
    }

    static void j(Context context, k kVar) {
        w3.O0(context);
        try {
            String string = kVar.getString("json_payload");
            if (string != null) {
                JSONObject jSONObject = new JSONObject(string);
                w3.Z0(context, jSONObject, new a(kVar.b("is_restoring", false), jSONObject, context, kVar.containsKey("android_notif_id") ? kVar.getInt("android_notif_id").intValue() : 0, string, kVar.getLong("timestamp").longValue()));
                return;
            }
            w3.a(w3.w.ERROR, "json_payload key is nonexistent from mBundle passed to ProcessFromFCMIntentService: " + kVar);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    static int k(h2 h2Var, boolean z10) {
        return l(h2Var, false, z10);
    }

    private static int l(h2 h2Var, boolean z10, boolean z11) {
        w3.a(w3.w.DEBUG, "Starting processJobForDisplay opened: " + z10 + " fromBackgroundLogic: " + z11);
        k2 b10 = h2Var.b();
        i(b10);
        int intValue = b10.a().intValue();
        boolean z12 = false;
        if (p(b10)) {
            b10.p(true);
            if (z11 && w3.N1(b10)) {
                h2Var.g(false);
                w3.K(h2Var);
                return intValue;
            }
            z12 = u.n(b10);
        }
        if (!b10.n()) {
            n(b10, z10, z12);
            OSNotificationWorkManager.c(j2.b(h2Var.b().e()));
            w3.I0(b10);
        }
        return intValue;
    }

    static int m(k2 k2Var, boolean z10) {
        return l(new h2(k2Var, k2Var.n(), true), false, z10);
    }

    static void n(k2 k2Var, boolean z10, boolean z11) {
        o(k2Var, z10);
        if (!z11) {
            e(k2Var);
            return;
        }
        String b10 = k2Var.b();
        OSReceiveReceiptController.c().a(k2Var.d(), b10);
        w3.v0().l(b10);
    }

    private static void o(k2 k2Var, boolean z10) {
        w3.w wVar = w3.w.DEBUG;
        w3.a(wVar, "Saving Notification job: " + k2Var.toString());
        Context d10 = k2Var.d();
        JSONObject e10 = k2Var.e();
        try {
            JSONObject b10 = b(k2Var.e());
            d4 g10 = d4.g(k2Var.d());
            if (k2Var.m()) {
                String str = "android_notification_id = " + k2Var.a();
                ContentValues contentValues = new ContentValues();
                contentValues.put("dismissed", (Integer) 1);
                g10.a("notification", contentValues, str, null);
                j.c(g10, d10);
            }
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("notification_id", b10.optString("i"));
            if (e10.has("grp")) {
                contentValues2.put(FirebaseAnalytics.Param.GROUP_ID, e10.optString("grp"));
            }
            if (e10.has(Constants.MessagePayloadKeys.COLLAPSE_KEY) && !"do_not_collapse".equals(e10.optString(Constants.MessagePayloadKeys.COLLAPSE_KEY))) {
                contentValues2.put("collapse_id", e10.optString(Constants.MessagePayloadKeys.COLLAPSE_KEY));
            }
            contentValues2.put("opened", Integer.valueOf(z10 ? 1 : 0));
            if (!z10) {
                contentValues2.put("android_notification_id", k2Var.a());
            }
            if (k2Var.k() != null) {
                contentValues2.put("title", k2Var.k().toString());
            }
            if (k2Var.c() != null) {
                contentValues2.put("message", k2Var.c().toString());
            }
            contentValues2.put("expire_time", Long.valueOf((e10.optLong(Constants.MessagePayloadKeys.SENT_TIME, w3.z0().getCurrentTimeMillis()) / 1000) + e10.optInt(Constants.MessagePayloadKeys.TTL, 259200)));
            contentValues2.put("full_data", e10.toString());
            g10.j("notification", null, contentValues2);
            w3.a(wVar, "Notification saved values: " + contentValues2.toString());
            if (z10) {
                return;
            }
            j.c(g10, d10);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    private static boolean p(k2 k2Var) {
        return k2Var.l() || OSUtils.I(k2Var.e().optString("alert"));
    }

    private static void q(Context context, Bundle bundle, f fVar, d dVar) {
        JSONObject a10 = a(bundle);
        w3.Z0(context, a10, new c(bundle.getBoolean("is_restoring", false), context, bundle, dVar, a10, w3.z0().getCurrentTimeMillis() / 1000, Integer.parseInt(bundle.getString("pri", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED)) > 9, fVar));
    }
}
