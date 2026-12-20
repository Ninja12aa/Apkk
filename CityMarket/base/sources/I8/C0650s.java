package I8;

import android.os.Build;
import android.text.TextUtils;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: I8.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0650s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<C0637e> f3078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0646n f3079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Z f3080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public D f3081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f3082e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f3083f;

    public C0650s(String str) {
        this.f3083f = str;
    }

    public final JSONObject a() throws JSONException {
        String str;
        List<C0637e> list = this.f3078a;
        if (list == null || list.size() == 0) {
            str = "Not have actionEvent to send";
        } else if (this.f3079b == null || this.f3080c == null || this.f3081d == null) {
            str = "model in wrong format";
        } else {
            JSONObject jSONObject = new JSONObject();
            C0646n c0646n = this.f3079b;
            c0646n.getClass();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("protocol_version", "3");
            jSONObject2.put("compress_mode", "1");
            jSONObject2.put("serviceid", c0646n.f2947d);
            jSONObject2.put("appid", c0646n.f2944a);
            jSONObject2.put("hmac", c0646n.f3056g);
            jSONObject2.put("chifer", c0646n.f2949f);
            jSONObject2.put(Constants.TIMESTAMP, c0646n.f2945b);
            jSONObject2.put("servicetag", c0646n.f2946c);
            jSONObject2.put("requestid", c0646n.f2948e);
            jSONObject.put("header", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            D d10 = this.f3081d;
            d10.getClass();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("androidid", d10.f3008a);
            jSONObject4.put("oaid", d10.f2962g);
            jSONObject4.put("uuid", d10.f2961f);
            jSONObject4.put("upid", d10.f2960e);
            jSONObject4.put("imei", d10.f2957b);
            jSONObject4.put("sn", d10.f2958c);
            jSONObject4.put("udid", d10.f2959d);
            Z z10 = this.f3080c;
            z10.getClass();
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("_rom_ver", z10.f3021h);
            jSONObject5.put("_emui_ver", z10.f3003a);
            jSONObject5.put("_model", Build.MODEL);
            jSONObject5.put("_mcc", z10.f3019f);
            jSONObject5.put("_mnc", z10.f3020g);
            jSONObject5.put("_package_name", z10.f3004b);
            jSONObject5.put("_app_ver", z10.f3005c);
            jSONObject5.put("_lib_ver", "2.2.0.315");
            jSONObject5.put("_channel", z10.f3006d);
            jSONObject5.put("_lib_name", "hianalytics");
            jSONObject5.put("_oaid_tracking_flag", z10.f3007e);
            jSONObject4.put("properties", jSONObject5);
            try {
                jSONObject4.put("events_global_properties", new JSONObject(this.f3082e));
            } catch (JSONException unused) {
                jSONObject4.put("events_global_properties", this.f3082e);
            }
            jSONObject3.put("events_common", jSONObject4);
            JSONArray jSONArray = new JSONArray();
            Iterator<C0637e> it = this.f3078a.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectA = it.next().a();
                if (jSONObjectA != null) {
                    jSONArray.put(jSONObjectA);
                } else {
                    W.e("hmsSdk", "custom event is empty,delete this event");
                }
            }
            jSONObject3.put("events", jSONArray);
            try {
                String strB = I.b(this.f3083f, B8.h.i(jSONObject3.toString().getBytes("UTF-8")));
                if (TextUtils.isEmpty(strB)) {
                    W.e("hmsSdk", "eventInfo encrypt failed,report over!");
                    return null;
                }
                jSONObject.put("event", strB);
                return jSONObject;
            } catch (UnsupportedEncodingException unused2) {
                str = "getBitZip(): Unsupported coding : utf-8";
            }
        }
        W.e("hmsSdk", str);
        return null;
    }
}
