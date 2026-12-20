package qa;

import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import com.google.api.client.http.HttpMethods;

/* loaded from: classes3.dex */
public final class o extends k {

    /* renamed from: b, reason: collision with root package name */
    private Handler f33059b;

    /* renamed from: c, reason: collision with root package name */
    private a f33060c;

    /* renamed from: d, reason: collision with root package name */
    private na.e f33061d;

    /* renamed from: e, reason: collision with root package name */
    private n f33062e;

    public o(n nVar, na.e eVar, Handler handler) {
        this.f33059b = handler;
        this.f33062e = nVar;
        this.f33061d = eVar;
        this.f33060c = eVar.d() == null ? new a() : eVar.d();
    }

    public void b() {
        Handler handler;
        Message obtain;
        try {
            ra.a a10 = this.f33060c.a(HttpMethods.GET);
            a10.d(Uri.parse(this.f33062e.i()));
            Handler handler2 = this.f33059b;
            if (handler2 != null) {
                handler2.sendMessage(Message.obtain(handler2, 50, this.f33062e));
            }
            int a11 = a10.a(null);
            String str = new String(a10.e(), "UTF-8");
            if (a11 == 200) {
                this.f33062e.a(this.f33061d.b(), str, "RAMP_CONFIG");
                handler = this.f33059b;
                if (handler == null) {
                    return;
                } else {
                    obtain = Message.obtain(handler, 52, str);
                }
            } else {
                handler = this.f33059b;
                if (handler == null) {
                    return;
                }
                obtain = Message.obtain(handler, 51, a11 + " : " + str);
            }
            handler.sendMessage(obtain);
        } catch (Exception e10) {
            Handler handler3 = this.f33059b;
            if (handler3 != null) {
                handler3.sendMessage(Message.obtain(handler3, 51, e10));
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f33059b == null) {
            return;
        }
        b();
    }
}
