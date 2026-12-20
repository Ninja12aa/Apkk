package qa;

import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import com.google.api.client.http.HttpMethods;
import com.google.common.net.HttpHeaders;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class d extends k {

    /* renamed from: b, reason: collision with root package name */
    private JSONObject f33017b;

    /* renamed from: c, reason: collision with root package name */
    private int f33018c;

    /* renamed from: d, reason: collision with root package name */
    private Map f33019d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    private Handler f33020e;

    /* renamed from: f, reason: collision with root package name */
    private a f33021f;

    /* renamed from: g, reason: collision with root package name */
    private na.e f33022g;

    public d(JSONObject jSONObject, na.e eVar, Handler handler) {
        this.f33018c = eVar.e();
        this.f33017b = jSONObject;
        this.f33020e = handler;
        this.f33022g = eVar;
        this.f33021f = eVar.d() == null ? new a() : eVar.d();
    }

    public void b() {
        if (this.f33022g.i()) {
            c();
        } else {
            a();
        }
    }

    public void c() {
        try {
            d();
            StringBuilder sb2 = new StringBuilder("https://b.stats.paypal.com/counter.cgi");
            sb2.append("?p=");
            sb2.append(this.f33017b.optString("pairing_id"));
            sb2.append("&i=");
            sb2.append(this.f33017b.optString("ip_addrs"));
            sb2.append("&t=");
            sb2.append(String.valueOf(System.currentTimeMillis() / 1000));
            if (this.f33018c == -1) {
                sb2.append("&s=");
                sb2.append(this.f33017b.optString("app_id"));
            } else {
                sb2.append("&a=");
                sb2.append(this.f33018c);
            }
            Handler handler = this.f33020e;
            if (handler != null) {
                handler.sendMessage(Message.obtain(handler, 20, sb2));
            }
            ra.a a10 = this.f33021f.a(HttpMethods.GET);
            a10.c(this.f33019d);
            a10.d(Uri.parse(sb2.toString()));
            pa.a.a(d.class, 0, "Sending BeaconRequest : " + sb2.toString());
            int a11 = a10.a(null);
            if (a11 != 200) {
                Handler handler2 = this.f33020e;
                if (handler2 != null) {
                    handler2.sendMessage(Message.obtain(handler2, 21, "Beacon return non-200 status code : " + a11));
                }
                pa.a.a(d.class, 3, "BeaconRequest returned HTTP" + a11);
                return;
            }
            String str = new String(a10.e(), "UTF-8");
            pa.a.a(d.class, 0, "BeaconRequest returned HTTP" + a11 + " ,responseString: " + str);
            Handler handler3 = this.f33020e;
            if (handler3 != null) {
                handler3.sendMessage(Message.obtain(handler3, 22, str));
            }
        } catch (Exception e10) {
            pa.a.b(d.class, 3, e10);
            Handler handler4 = this.f33020e;
            if (handler4 != null) {
                handler4.sendMessage(Message.obtain(handler4, 21, "Beacon return non-200 status code : " + e10));
            }
        }
    }

    public void d() {
        this.f33019d.put(HttpHeaders.USER_AGENT, String.format("%s/%s/%s/%s/Android", this.f33017b.optString("app_id"), this.f33017b.optString("app_version"), this.f33017b.optString("app_version"), this.f33017b.optString("app_guid")));
        this.f33019d.put(HttpHeaders.ACCEPT_LANGUAGE, "en-us");
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f33020e == null) {
            return;
        }
        c();
    }
}
