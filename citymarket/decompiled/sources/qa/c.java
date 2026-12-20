package qa;

import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.google.api.client.http.HttpMethods;
import com.google.common.net.HttpHeaders;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class c extends k {

    /* renamed from: c, reason: collision with root package name */
    private Handler f33011c;

    /* renamed from: d, reason: collision with root package name */
    private a f33012d;

    /* renamed from: e, reason: collision with root package name */
    private na.e f33013e;

    /* renamed from: g, reason: collision with root package name */
    private JSONObject f33015g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f33016h;

    /* renamed from: f, reason: collision with root package name */
    private String f33014f = "****MAGNES DEBUGGING MESSAGE****";

    /* renamed from: b, reason: collision with root package name */
    private Map f33010b = new HashMap();

    public c(String str, JSONObject jSONObject, na.e eVar, Handler handler, boolean z10) {
        this.f33016h = true;
        this.f33011c = handler;
        this.f33013e = eVar;
        this.f33012d = eVar.d() == null ? new a() : eVar.d();
        this.f33015g = jSONObject;
        this.f33016h = z10;
    }

    public void b() {
        if (this.f33013e.i()) {
            c();
        } else {
            a();
        }
    }

    public void c() {
        Handler handler;
        Message obtain;
        d();
        try {
            ra.a a10 = this.f33012d.a(HttpMethods.POST);
            String str = "https://c.paypal.com/r/v1/device/mg-audit";
            if (this.f33011c != null) {
                if (this.f33013e.c() == na.a.LIVE) {
                    if (!this.f33016h) {
                        str = "https://c.paypal.com/r/v1/device/mg";
                    }
                    handler = this.f33011c;
                    obtain = Message.obtain(handler, 43, str);
                } else {
                    str = this.f33016h ? "https://www.stage2du13.stage.paypal.com/r/v1/device/mg-audit" : "https://www.stage2du13.stage.paypal.com/r/v1/device/mg";
                    handler = this.f33011c;
                    obtain = Message.obtain(handler, 43, str);
                }
                handler.sendMessage(obtain);
            }
            a10.d(Uri.parse(str));
            a10.c(this.f33010b);
            int a11 = a10.a(this.f33015g.toString().getBytes("UTF-8"));
            Log.d(this.f33014f, "MG Request returned PayPal-Debug-Id: " + a10.b());
            if (a11 != 200) {
                Handler handler2 = this.f33011c;
                if (handler2 != null) {
                    handler2.sendMessage(Message.obtain(handler2, 44, Integer.valueOf(a11)));
                }
                pa.a.a(getClass(), 3, "MG Request returned HTTP" + a11);
                return;
            }
            String str2 = new String(a10.e(), "UTF-8");
            Handler handler3 = this.f33011c;
            if (handler3 != null) {
                handler3.sendMessage(Message.obtain(handler3, 45, str2));
            }
            pa.a.a(getClass(), 0, "MG Request returned HTTP" + a11 + " ,responseString: " + str2);
        } catch (Exception e10) {
            pa.a.b(getClass(), 3, e10);
            Handler handler4 = this.f33011c;
            if (handler4 != null) {
                handler4.sendMessage(Message.obtain(handler4, 44, e10));
            }
        }
    }

    public void d() {
        Map p10;
        na.e eVar = this.f33013e;
        if (eVar == null || (p10 = na.g.p(eVar.b())) == null) {
            this.f33010b.put(HttpHeaders.CONTENT_TYPE, "application/json");
        } else {
            this.f33010b = p10;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f33011c == null) {
            return;
        }
        c();
    }
}
