package com.onesignal;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.onesignal.j4;
import com.onesignal.w3;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class i4 {

    /* renamed from: a, reason: collision with root package name */
    private static int f25192a;

    class a extends j4.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f25193a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f25194b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ c f25195c;

        /* renamed from: com.onesignal.i4$a$a, reason: collision with other inner class name */
        class RunnableC0178a implements Runnable {
            RunnableC0178a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int i10 = (i4.f25192a * ModuleDescriptor.MODULE_VERSION) + 30000;
                if (i10 > 90000) {
                    i10 = 90000;
                }
                w3.a(w3.w.INFO, "Failed to get Android parameters, trying again in " + (i10 / 1000) + " seconds.");
                try {
                    Thread.sleep(i10);
                    i4.b();
                    a aVar = a.this;
                    i4.e(aVar.f25193a, aVar.f25194b, aVar.f25195c);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
            }
        }

        a(String str, String str2, c cVar) {
            this.f25193a = str;
            this.f25194b = str2;
            this.f25195c = cVar;
        }

        @Override // com.onesignal.j4.g
        void a(int i10, String str, Throwable th) {
            if (i10 == 403) {
                w3.a(w3.w.FATAL, "403 error getting OneSignal params, omitting further retries!");
            } else {
                new Thread(new RunnableC0178a(), "OS_PARAMS_REQUEST").start();
            }
        }

        @Override // com.onesignal.j4.g
        void b(String str) {
            i4.f(str, this.f25195c);
        }
    }

    class b extends f {

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ JSONObject f25197p;

        b(JSONObject jSONObject) {
            this.f25197p = jSONObject;
            this.f25210b = jSONObject.optBoolean("enterp", false);
            this.f25211c = jSONObject.optBoolean("require_email_auth", false);
            this.f25212d = jSONObject.optBoolean("require_user_id_auth", false);
            this.f25213e = jSONObject.optJSONArray("chnl_lst");
            this.f25214f = jSONObject.optBoolean("fba", false);
            this.f25215g = jSONObject.optBoolean("restore_ttl_filter", true);
            this.f25209a = jSONObject.optString("android_sender_id", null);
            this.f25216h = jSONObject.optBoolean("clear_group_on_summary_click", true);
            this.f25217i = jSONObject.optBoolean("receive_receipts_enable", false);
            this.f25218j = !jSONObject.has("disable_gms_missing_prompt") ? null : Boolean.valueOf(jSONObject.optBoolean("disable_gms_missing_prompt", false));
            this.f25219k = !jSONObject.has("unsubscribe_on_notifications_disabled") ? null : Boolean.valueOf(jSONObject.optBoolean("unsubscribe_on_notifications_disabled", true));
            this.f25220l = !jSONObject.has("location_shared") ? null : Boolean.valueOf(jSONObject.optBoolean("location_shared", true));
            this.f25221m = !jSONObject.has("requires_user_privacy_consent") ? null : Boolean.valueOf(jSONObject.optBoolean("requires_user_privacy_consent", false));
            this.f25222n = new e();
            if (jSONObject.has("outcomes")) {
                i4.g(jSONObject.optJSONObject("outcomes"), this.f25222n);
            }
            this.f25223o = new d();
            if (jSONObject.has("fcm")) {
                JSONObject optJSONObject = jSONObject.optJSONObject("fcm");
                this.f25223o.f25200c = optJSONObject.optString("api_key", null);
                this.f25223o.f25199b = optJSONObject.optString("app_id", null);
                this.f25223o.f25198a = optJSONObject.optString("project_id", null);
            }
        }
    }

    interface c {
        void a(f fVar);
    }

    static class d {

        /* renamed from: a, reason: collision with root package name */
        String f25198a;

        /* renamed from: b, reason: collision with root package name */
        String f25199b;

        /* renamed from: c, reason: collision with root package name */
        String f25200c;

        d() {
        }
    }

    public static class e {

        /* renamed from: a, reason: collision with root package name */
        int f25201a = 1440;

        /* renamed from: b, reason: collision with root package name */
        int f25202b = 10;

        /* renamed from: c, reason: collision with root package name */
        int f25203c = 1440;

        /* renamed from: d, reason: collision with root package name */
        int f25204d = 10;

        /* renamed from: e, reason: collision with root package name */
        boolean f25205e = false;

        /* renamed from: f, reason: collision with root package name */
        boolean f25206f = false;

        /* renamed from: g, reason: collision with root package name */
        boolean f25207g = false;

        /* renamed from: h, reason: collision with root package name */
        boolean f25208h = false;

        public int a() {
            return this.f25204d;
        }

        public int b() {
            return this.f25203c;
        }

        public int c() {
            return this.f25201a;
        }

        public int d() {
            return this.f25202b;
        }

        public boolean e() {
            return this.f25205e;
        }

        public boolean f() {
            return this.f25206f;
        }

        public boolean g() {
            return this.f25207g;
        }

        public String toString() {
            return "InfluenceParams{indirectNotificationAttributionWindow=" + this.f25201a + ", notificationLimit=" + this.f25202b + ", indirectIAMAttributionWindow=" + this.f25203c + ", iamLimit=" + this.f25204d + ", directEnabled=" + this.f25205e + ", indirectEnabled=" + this.f25206f + ", unattributedEnabled=" + this.f25207g + '}';
        }
    }

    static class f {

        /* renamed from: a, reason: collision with root package name */
        String f25209a;

        /* renamed from: b, reason: collision with root package name */
        boolean f25210b;

        /* renamed from: c, reason: collision with root package name */
        boolean f25211c;

        /* renamed from: d, reason: collision with root package name */
        boolean f25212d;

        /* renamed from: e, reason: collision with root package name */
        JSONArray f25213e;

        /* renamed from: f, reason: collision with root package name */
        boolean f25214f;

        /* renamed from: g, reason: collision with root package name */
        boolean f25215g;

        /* renamed from: h, reason: collision with root package name */
        boolean f25216h;

        /* renamed from: i, reason: collision with root package name */
        boolean f25217i;

        /* renamed from: j, reason: collision with root package name */
        Boolean f25218j;

        /* renamed from: k, reason: collision with root package name */
        Boolean f25219k;

        /* renamed from: l, reason: collision with root package name */
        Boolean f25220l;

        /* renamed from: m, reason: collision with root package name */
        Boolean f25221m;

        /* renamed from: n, reason: collision with root package name */
        e f25222n;

        /* renamed from: o, reason: collision with root package name */
        d f25223o;

        f() {
        }
    }

    static /* synthetic */ int b() {
        int i10 = f25192a;
        f25192a = i10 + 1;
        return i10;
    }

    static void e(String str, String str2, c cVar) {
        a aVar = new a(str, str2, cVar);
        String str3 = "apps/" + str + "/android_params.js";
        if (str2 != null) {
            str3 = str3 + "?player_id=" + str2;
        }
        w3.a(w3.w.DEBUG, "Starting request to get Android parameters.");
        j4.e(str3, aVar, "CACHE_KEY_REMOTE_PARAMS");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(String str, c cVar) {
        try {
            cVar.a(new b(new JSONObject(str)));
        } catch (NullPointerException | JSONException e10) {
            w3.w wVar = w3.w.FATAL;
            w3.b(wVar, "Error parsing android_params!: ", e10);
            w3.a(wVar, "Response that errored from android_params!: " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g(JSONObject jSONObject, e eVar) {
        if (jSONObject.has("v2_enabled")) {
            eVar.f25208h = jSONObject.optBoolean("v2_enabled");
        }
        if (jSONObject.has("direct")) {
            eVar.f25205e = jSONObject.optJSONObject("direct").optBoolean("enabled");
        }
        if (jSONObject.has("indirect")) {
            JSONObject optJSONObject = jSONObject.optJSONObject("indirect");
            eVar.f25206f = optJSONObject.optBoolean("enabled");
            if (optJSONObject.has("notification_attribution")) {
                JSONObject optJSONObject2 = optJSONObject.optJSONObject("notification_attribution");
                eVar.f25201a = optJSONObject2.optInt("minutes_since_displayed", 1440);
                eVar.f25202b = optJSONObject2.optInt("limit", 10);
            }
            if (optJSONObject.has("in_app_message_attribution")) {
                JSONObject optJSONObject3 = optJSONObject.optJSONObject("in_app_message_attribution");
                eVar.f25203c = optJSONObject3.optInt("minutes_since_displayed", 1440);
                eVar.f25204d = optJSONObject3.optInt("limit", 10);
            }
        }
        if (jSONObject.has("unattributed")) {
            eVar.f25207g = jSONObject.optJSONObject("unattributed").optBoolean("enabled");
        }
    }
}
