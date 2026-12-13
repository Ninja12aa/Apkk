package L2;

import E2.e;
import android.os.Build;
import kotlin.jvm.internal.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public String f4319a;

    /* renamed from: b, reason: collision with root package name */
    public b f4320b;

    /* renamed from: c, reason: collision with root package name */
    public JSONArray f4321c;

    /* renamed from: d, reason: collision with root package name */
    public String f4322d;

    /* renamed from: e, reason: collision with root package name */
    public String f4323e;

    /* renamed from: f, reason: collision with root package name */
    public String f4324f;

    /* renamed from: g, reason: collision with root package name */
    public Long f4325g;

    public final boolean a() {
        b bVar = this.f4320b;
        int i9 = bVar == null ? -1 : c.f4318a[bVar.ordinal()];
        Long l = this.f4325g;
        if (i9 == 1) {
            return (this.f4321c == null || l == null) ? false : true;
        }
        String str = this.f4324f;
        return i9 != 2 ? ((i9 != 3 && i9 != 4 && i9 != 5) || str == null || l == null) ? false : true : (str == null || this.f4323e == null || l == null) ? false : true;
    }

    public final void b() {
        if (a()) {
            e.P(this.f4319a, toString());
        }
    }

    public final String toString() {
        b bVar = this.f4320b;
        int i9 = bVar == null ? -1 : c.f4318a[bVar.ordinal()];
        Long l = this.f4325g;
        JSONObject jSONObject = null;
        try {
            if (i9 == 1) {
                JSONObject jSONObject2 = new JSONObject();
                JSONArray jSONArray = this.f4321c;
                if (jSONArray != null) {
                    jSONObject2.put("feature_names", jSONArray);
                }
                if (l != null) {
                    jSONObject2.put("timestamp", l);
                }
                jSONObject = jSONObject2;
            } else if (i9 == 2 || i9 == 3 || i9 == 4 || i9 == 5) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("device_os_version", Build.VERSION.RELEASE);
                jSONObject3.put("device_model", Build.MODEL);
                String str = this.f4322d;
                if (str != null) {
                    jSONObject3.put("app_version", str);
                }
                if (l != null) {
                    jSONObject3.put("timestamp", l);
                }
                String str2 = this.f4323e;
                if (str2 != null) {
                    jSONObject3.put("reason", str2);
                }
                String str3 = this.f4324f;
                if (str3 != null) {
                    jSONObject3.put("callstack", str3);
                }
                if (bVar != null) {
                    jSONObject3.put("type", bVar);
                }
                jSONObject = jSONObject3;
            }
        } catch (JSONException unused) {
        }
        if (jSONObject == null) {
            String jSONObject4 = new JSONObject().toString();
            k.e(jSONObject4, "JSONObject().toString()");
            return jSONObject4;
        }
        String jSONObject5 = jSONObject.toString();
        k.e(jSONObject5, "params.toString()");
        return jSONObject5;
    }
}
