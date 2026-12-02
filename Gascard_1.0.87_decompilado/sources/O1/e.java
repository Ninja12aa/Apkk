package O1;

import G5.i;
import O2.AbstractC0216g1;
import android.os.Build;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public String f2288a;

    /* renamed from: b, reason: collision with root package name */
    public c f2289b;

    /* renamed from: c, reason: collision with root package name */
    public JSONArray f2290c;

    /* renamed from: d, reason: collision with root package name */
    public String f2291d;

    /* renamed from: e, reason: collision with root package name */
    public String f2292e;

    /* renamed from: f, reason: collision with root package name */
    public String f2293f;

    /* renamed from: g, reason: collision with root package name */
    public Long f2294g;

    public final boolean a() {
        int i6;
        String str = this.f2293f;
        Long l4 = this.f2294g;
        c cVar = this.f2289b;
        if (cVar == null) {
            i6 = -1;
        } else {
            i6 = d.f2287a[cVar.ordinal()];
        }
        if (i6 != 1) {
            if (i6 != 2) {
                if ((i6 != 3 && i6 != 4 && i6 != 5) || str == null || l4 == null) {
                    return false;
                }
                return true;
            }
            if (str == null || this.f2292e == null || l4 == null) {
                return false;
            }
            return true;
        }
        if (this.f2290c == null || l4 == null) {
            return false;
        }
        return true;
    }

    public final void b() {
        if (!a()) {
            return;
        }
        AbstractC0216g1.g(this.f2288a, toString());
    }

    public final String toString() {
        int i6;
        Long l4 = this.f2294g;
        c cVar = this.f2289b;
        if (cVar == null) {
            i6 = -1;
        } else {
            i6 = d.f2287a[cVar.ordinal()];
        }
        JSONObject jSONObject = null;
        try {
            if (i6 != 1) {
                if (i6 == 2 || i6 == 3 || i6 == 4 || i6 == 5) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("device_os_version", Build.VERSION.RELEASE);
                    jSONObject2.put("device_model", Build.MODEL);
                    String str = this.f2291d;
                    if (str != null) {
                        jSONObject2.put("app_version", str);
                    }
                    if (l4 != null) {
                        jSONObject2.put("timestamp", l4);
                    }
                    String str2 = this.f2292e;
                    if (str2 != null) {
                        jSONObject2.put("reason", str2);
                    }
                    String str3 = this.f2293f;
                    if (str3 != null) {
                        jSONObject2.put("callstack", str3);
                    }
                    if (cVar != null) {
                        jSONObject2.put("type", cVar);
                    }
                    jSONObject = jSONObject2;
                }
            } else {
                JSONObject jSONObject3 = new JSONObject();
                JSONArray jSONArray = this.f2290c;
                if (jSONArray != null) {
                    jSONObject3.put("feature_names", jSONArray);
                }
                if (l4 != null) {
                    jSONObject3.put("timestamp", l4);
                }
                jSONObject = jSONObject3;
            }
        } catch (JSONException unused) {
        }
        if (jSONObject == null) {
            String jSONObject4 = new JSONObject().toString();
            i.e("JSONObject().toString()", jSONObject4);
            return jSONObject4;
        }
        String jSONObject5 = jSONObject.toString();
        i.e("params.toString()", jSONObject5);
        return jSONObject5;
    }
}
