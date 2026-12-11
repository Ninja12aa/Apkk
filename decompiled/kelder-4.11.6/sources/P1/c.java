package P1;

import X2.M2;
import android.os.Build;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public String f2848a;

    /* renamed from: b, reason: collision with root package name */
    public a f2849b;

    /* renamed from: c, reason: collision with root package name */
    public JSONArray f2850c;

    /* renamed from: d, reason: collision with root package name */
    public String f2851d;

    /* renamed from: e, reason: collision with root package name */
    public String f2852e;

    /* renamed from: f, reason: collision with root package name */
    public String f2853f;

    /* renamed from: g, reason: collision with root package name */
    public Long f2854g;

    public final boolean a() {
        a aVar = this.f2849b;
        int i5 = aVar == null ? -1 : b.f2847a[aVar.ordinal()];
        Long l6 = this.f2854g;
        if (i5 == 1) {
            return (this.f2850c == null || l6 == null) ? false : true;
        }
        String str = this.f2853f;
        return i5 != 2 ? ((i5 != 3 && i5 != 4 && i5 != 5) || str == null || l6 == null) ? false : true : (str == null || this.f2852e == null || l6 == null) ? false : true;
    }

    public final void b() {
        if (a()) {
            M2.g(this.f2848a, toString());
        }
    }

    public final String toString() {
        a aVar = this.f2849b;
        int i5 = aVar == null ? -1 : b.f2847a[aVar.ordinal()];
        Long l6 = this.f2854g;
        JSONObject jSONObject = null;
        try {
            if (i5 == 1) {
                JSONObject jSONObject2 = new JSONObject();
                JSONArray jSONArray = this.f2850c;
                if (jSONArray != null) {
                    jSONObject2.put("feature_names", jSONArray);
                }
                if (l6 != null) {
                    jSONObject2.put(Constants.TIMESTAMP, l6);
                }
                jSONObject = jSONObject2;
            } else if (i5 == 2 || i5 == 3 || i5 == 4 || i5 == 5) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("device_os_version", Build.VERSION.RELEASE);
                jSONObject3.put("device_model", Build.MODEL);
                String str = this.f2851d;
                if (str != null) {
                    jSONObject3.put("app_version", str);
                }
                if (l6 != null) {
                    jSONObject3.put(Constants.TIMESTAMP, l6);
                }
                String str2 = this.f2852e;
                if (str2 != null) {
                    jSONObject3.put(Constants.REASON, str2);
                }
                String str3 = this.f2853f;
                if (str3 != null) {
                    jSONObject3.put("callstack", str3);
                }
                if (aVar != null) {
                    jSONObject3.put(com.facebook.appevents.internal.Constants.GP_IAP_TYPE, aVar);
                }
                jSONObject = jSONObject3;
            }
        } catch (JSONException unused) {
        }
        if (jSONObject == null) {
            String jSONObject4 = new JSONObject().toString();
            l.e(jSONObject4, "JSONObject().toString()");
            return jSONObject4;
        }
        String jSONObject5 = jSONObject.toString();
        l.e(jSONObject5, "params.toString()");
        return jSONObject5;
    }
}
