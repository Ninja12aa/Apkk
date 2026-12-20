package com.onesignal;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class o1 {

    /* renamed from: a, reason: collision with root package name */
    private String f25399a;

    /* renamed from: b, reason: collision with root package name */
    private String f25400b;

    /* renamed from: c, reason: collision with root package name */
    private a f25401c;

    /* renamed from: d, reason: collision with root package name */
    private String f25402d;

    /* renamed from: e, reason: collision with root package name */
    private String f25403e;

    /* renamed from: f, reason: collision with root package name */
    private List f25404f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private List f25405g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    private c2 f25406h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f25407i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f25408j;

    public enum a {
        IN_APP_WEBVIEW("webview"),
        BROWSER("browser"),
        REPLACE_CONTENT("replacement");


        /* renamed from: a, reason: collision with root package name */
        private String f25413a;

        a(String str) {
            this.f25413a = str;
        }

        public static a a(String str) {
            for (a aVar : values()) {
                if (aVar.f25413a.equalsIgnoreCase(str)) {
                    return aVar;
                }
            }
            return null;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f25413a;
        }
    }

    o1(JSONObject jSONObject) {
        this.f25399a = jSONObject.optString("id", null);
        this.f25400b = jSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME, null);
        this.f25402d = jSONObject.optString(ImagesContract.URL, null);
        this.f25403e = jSONObject.optString("pageId", null);
        a a10 = a.a(jSONObject.optString("url_target", null));
        this.f25401c = a10;
        if (a10 == null) {
            this.f25401c = a.IN_APP_WEBVIEW;
        }
        this.f25408j = jSONObject.optBoolean("close", true);
        if (jSONObject.has("outcomes")) {
            h(jSONObject);
        }
        if (jSONObject.has("tags")) {
            this.f25406h = new c2(jSONObject.getJSONObject("tags"));
        }
        if (jSONObject.has("prompts")) {
            i(jSONObject);
        }
    }

    private void h(JSONObject jSONObject) {
        JSONArray jSONArray = jSONObject.getJSONArray("outcomes");
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            this.f25404f.add(new u1((JSONObject) jSONArray.get(i10)));
        }
    }

    private void i(JSONObject jSONObject) {
        List list;
        x1 z1Var;
        JSONArray jSONArray = jSONObject.getJSONArray("prompts");
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            String string = jSONArray.getString(i10);
            string.hashCode();
            if (string.equals("push")) {
                list = this.f25405g;
                z1Var = new z1();
            } else if (string.equals(FirebaseAnalytics.Param.LOCATION)) {
                list = this.f25405g;
                z1Var = new t1();
            }
            list.add(z1Var);
        }
    }

    String a() {
        return this.f25399a;
    }

    public String b() {
        return this.f25402d;
    }

    public List c() {
        return this.f25404f;
    }

    public List d() {
        return this.f25405g;
    }

    public c2 e() {
        return this.f25406h;
    }

    public a f() {
        return this.f25401c;
    }

    public boolean g() {
        return this.f25407i;
    }

    void j(boolean z10) {
        this.f25407i = z10;
    }
}
