package p5;

import aa.k;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import u3.g0;

/* loaded from: classes.dex */
public final class b implements t3.b {

    /* renamed from: a, reason: collision with root package name */
    private final JSONObject f32659a;

    public b(JSONObject jSONObject) {
        k.f(jSONObject, "inner");
        this.f32659a = jSONObject;
    }

    @Override // t3.b
    public boolean a(String str) {
        k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        return h(str, false);
    }

    @Override // t3.b
    public void b(String str, Object obj) {
        k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        try {
            if (obj instanceof b) {
                obj = ((b) obj).f32659a;
            } else if (obj instanceof a) {
                obj = ((a) obj).l();
            }
            this.f32659a.put(str, obj);
        } catch (JSONException e10) {
            g0.f34459d.handle(e10);
        }
    }

    @Override // t3.b
    public t3.b c(String str) {
        k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        JSONObject optJSONObject = this.f32659a.optJSONObject(str);
        if (optJSONObject != null) {
            return new b(optJSONObject);
        }
        return null;
    }

    @Override // t3.b
    public t3.a d(String str) {
        k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        JSONArray optJSONArray = this.f32659a.optJSONArray(str);
        if (optJSONArray != null) {
            return new a(optJSONArray);
        }
        return null;
    }

    @Override // t3.b
    public t3.a e(String str) {
        k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        JSONArray optJSONArray = this.f32659a.optJSONArray(str);
        if (optJSONArray != null) {
            return new a(optJSONArray);
        }
        a aVar = new a(null, 1, null);
        JSONObject optJSONObject = this.f32659a.optJSONObject(str);
        if (optJSONObject != null) {
            aVar.b0(new b(optJSONObject));
        }
        return aVar;
    }

    @Override // t3.b
    public List f(String str) {
        k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        return c.a(this.f32659a.optJSONArray(str));
    }

    @Override // t3.b
    public float g(String str) {
        k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        return (float) p(str);
    }

    @Override // t3.b
    public Object get(String str) {
        Object aVar;
        k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        Object opt = this.f32659a.opt(str);
        if (!(opt instanceof JSONObject)) {
            if (opt instanceof JSONArray) {
                aVar = new a((JSONArray) opt);
            }
            k.e(opt, "when (val value = inner.…  else -> value\n        }");
            return opt;
        }
        aVar = new b((JSONObject) opt);
        opt = aVar;
        k.e(opt, "when (val value = inner.…  else -> value\n        }");
        return opt;
    }

    @Override // t3.b
    public String getString(String str) {
        k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        try {
            return this.f32659a.getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // t3.b
    public boolean h(String str, boolean z10) {
        k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        return g0.f34473r.y(l(str), z10);
    }

    @Override // t3.b
    public String i(String str, String str2) {
        k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        k.f(str2, "defaultValue");
        String optString = this.f32659a.optString(str, str2);
        k.e(optString, "inner.optString(name, defaultValue)");
        return optString;
    }

    @Override // t3.b
    public boolean j(String str) {
        k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        return this.f32659a.has(str);
    }

    @Override // t3.b
    public int k(String str) {
        k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        return this.f32659a.optInt(str);
    }

    @Override // t3.b
    public String l(String str) {
        k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        return i(str, "");
    }

    @Override // t3.b
    public List m() {
        return c.a(this.f32659a.names());
    }

    @Override // t3.b
    public boolean n(String str) {
        k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        try {
            Object obj = this.f32659a.get(str);
            if (obj instanceof JSONObject) {
                return false;
            }
            return !(obj instanceof JSONArray);
        } catch (JSONException unused) {
            return false;
        }
    }

    public final JSONObject o() {
        return this.f32659a;
    }

    public double p(String str) {
        k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        return this.f32659a.optDouble(str);
    }

    public String toString() {
        String jSONObject = this.f32659a.toString();
        k.e(jSONObject, "inner.toString()");
        return jSONObject;
    }
}
