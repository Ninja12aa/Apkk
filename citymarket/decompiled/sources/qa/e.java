package qa;

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.google.api.client.http.HttpMethods;
import com.google.api.client.http.UrlEncodedParser;
import com.google.common.net.HttpHeaders;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class e extends k {

    /* renamed from: b, reason: collision with root package name */
    private HashMap f33023b;

    /* renamed from: c, reason: collision with root package name */
    private Map f33024c;

    /* renamed from: d, reason: collision with root package name */
    private Handler f33025d;

    /* renamed from: e, reason: collision with root package name */
    private a f33026e;

    /* renamed from: f, reason: collision with root package name */
    private na.e f33027f;

    /* renamed from: g, reason: collision with root package name */
    private String f33028g = "****MAGNES DEBUGGING MESSAGE****";

    public e(JSONObject jSONObject, na.e eVar, Handler handler) {
        this.f33026e = eVar.d() == null ? new a() : eVar.d();
        this.f33023b = new HashMap();
        this.f33024c = new HashMap();
        this.f33025d = handler;
        this.f33027f = eVar;
        this.f33023b.put("appGuid", jSONObject.optString("app_guid"));
        this.f33023b.put("libraryVersion", c(jSONObject));
        this.f33023b.put("additionalData", jSONObject.toString());
    }

    private String b(HashMap hashMap) {
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = true;
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append("&");
            }
            sb2.append(URLEncoder.encode((String) entry.getKey(), "UTF-8"));
            sb2.append("=");
            sb2.append(URLEncoder.encode((String) entry.getValue(), "UTF-8"));
        }
        pa.a.a(e.class, 0, "encoded device info payload : " + sb2.toString());
        return sb2.toString();
    }

    private String c(JSONObject jSONObject) {
        return String.format(Locale.US, "Dyson/%S (%S %S)", jSONObject.optString("comp_version"), jSONObject.optString("os_type"), Build.VERSION.RELEASE);
    }

    public void d() {
        if (this.f33027f.i()) {
            e();
        } else {
            a();
        }
    }

    public void e() {
        Handler handler;
        Message obtain;
        String str = "https://c.sandbox.paypal.com/r/v1/device/client-metadata";
        f();
        try {
            ra.a a10 = this.f33026e.a(HttpMethods.POST);
            if (this.f33025d != null) {
                if (this.f33027f.c() == na.a.LIVE) {
                    str = na.d.h().f31769a.l();
                    handler = this.f33025d;
                    obtain = Message.obtain(handler, 0, str);
                } else {
                    handler = this.f33025d;
                    obtain = Message.obtain(handler, 0, "https://c.sandbox.paypal.com/r/v1/device/client-metadata");
                }
                handler.sendMessage(obtain);
            } else {
                str = "https://c.paypal.com/r/v1/device/client-metadata";
            }
            a10.d(Uri.parse(str));
            a10.c(this.f33024c);
            int a11 = a10.a(b(this.f33023b).getBytes("UTF-8"));
            Log.d(this.f33028g, "DeviceInfoRequest returned PayPal-Debug-Id: " + a10.b());
            if (a11 != 200) {
                Handler handler2 = this.f33025d;
                if (handler2 != null) {
                    handler2.sendMessage(Message.obtain(handler2, 1, Integer.valueOf(a11)));
                }
                pa.a.a(e.class, 3, "DeviceInfoRequest returned HTTP" + a11);
                return;
            }
            String str2 = new String(a10.e(), "UTF-8");
            Handler handler3 = this.f33025d;
            if (handler3 != null) {
                handler3.sendMessage(Message.obtain(handler3, 2, str2));
            }
            pa.a.a(e.class, 0, "DeviceInfoRequest returned HTTP" + a11 + " ,responseString: " + str2);
        } catch (Exception e10) {
            pa.a.b(e.class, 3, e10);
            Handler handler4 = this.f33025d;
            if (handler4 != null) {
                handler4.sendMessage(Message.obtain(handler4, 1, e10));
            }
        }
    }

    public void f() {
        Map r10;
        na.e eVar = this.f33027f;
        if (eVar != null && (r10 = na.g.r(eVar.b())) != null) {
            this.f33024c = r10;
            return;
        }
        this.f33024c.put("X-PAYPAL-RESPONSE-DATA-FORMAT", "NV");
        this.f33024c.put("X-PAYPAL-REQUEST-DATA-FORMAT", "NV");
        this.f33024c.put("X-PAYPAL-SERVICE-VERSION", "1.0.0");
        this.f33024c.put(HttpHeaders.CONTENT_TYPE, UrlEncodedParser.CONTENT_TYPE);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f33025d == null) {
            return;
        }
        e();
    }
}
