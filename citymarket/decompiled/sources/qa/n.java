package qa;

import android.content.Context;
import android.os.Handler;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class n extends f {

    /* renamed from: a, reason: collision with root package name */
    private Context f33055a;

    /* renamed from: b, reason: collision with root package name */
    private Handler f33056b;

    /* renamed from: c, reason: collision with root package name */
    private na.e f33057c;

    /* renamed from: d, reason: collision with root package name */
    private JSONObject f33058d;

    public n(na.e eVar, Handler handler) {
        this.f33055a = eVar.b();
        this.f33057c = eVar;
        this.f33056b = handler;
        h(d());
        try {
            pa.a.a(getClass(), 0, j().toString(2));
        } catch (JSONException unused) {
        }
    }

    private JSONObject k() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("o", false);
            jSONObject.put("r", 0);
            jSONObject.put("m", "4.4.0");
            jSONObject.put("e", new JSONArray());
            jSONObject.put("ai", new JSONArray());
            jSONObject.put("as", new JSONArray());
        } catch (Exception e10) {
            pa.a.a(getClass(), 3, "Failed to create deafult config due to " + e10.getLocalizedMessage());
        }
        return jSONObject;
    }

    protected JSONObject d() {
        try {
            JSONObject e10 = e("RAMP_CONFIG");
            if (e10 == null) {
                new o(this, this.f33057c, this.f33056b).a();
                return g();
            }
            if (f(e10)) {
                pa.a.a(getClass(), 0, "Cached config used while fetching.");
                new o(this, this.f33057c, this.f33056b).a();
            }
            return e10;
        } catch (Exception e11) {
            pa.a.b(getClass(), 3, e11);
            return g();
        }
    }

    protected JSONObject e(String str) {
        pa.a.a(getClass(), 0, "entering getCachedConfig");
        JSONObject jSONObject = null;
        try {
            String b10 = b(this.f33055a, str);
            if (b10.isEmpty()) {
                pa.a.a(getClass(), 0, "leaving getCachedConfig,cached config loaded empty");
            } else {
                pa.a.a(getClass(), 0, "leaving getCachedConfig,cached config loadsuccessfully");
                jSONObject = new JSONObject(b10);
            }
        } catch (Exception e10) {
            pa.a.b(getClass(), 3, e10);
        }
        return jSONObject;
    }

    protected boolean f(JSONObject jSONObject) {
        return System.currentTimeMillis() > Long.parseLong(c(this.f33055a, "RAMP_CONFIG")) + (jSONObject.optLong("cr_ti", 0L) * 1000);
    }

    protected JSONObject g() {
        pa.a.a(getClass(), 0, "entering getDefaultConfig");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("s", k());
            jSONObject.put("hw", k());
            jSONObject.put("ts", k());
            jSONObject.put("td", k());
            jSONObject.put("cr_ti", 7200);
        } catch (JSONException e10) {
            pa.a.b(getClass(), 3, e10);
        }
        return jSONObject;
    }

    protected void h(JSONObject jSONObject) {
        this.f33058d = jSONObject;
    }

    protected String i() {
        return "https://www.paypalobjects.com/rdaAssets/magnes/magnes_android_rac.json";
    }

    public JSONObject j() {
        return this.f33058d;
    }
}
