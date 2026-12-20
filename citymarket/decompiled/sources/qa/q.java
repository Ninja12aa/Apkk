package qa;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import java.io.IOException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class q extends k {

    /* renamed from: b, reason: collision with root package name */
    private Context f33070b;

    /* renamed from: c, reason: collision with root package name */
    private Handler f33071c;

    /* renamed from: d, reason: collision with root package name */
    private p f33072d;

    public q(Context context, Handler handler, p pVar) {
        this.f33070b = context;
        this.f33071c = handler;
        this.f33072d = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String a10;
        pa.a.a(q.class, 0, "entering LoadRemoteConfigRequest.");
        Handler handler = this.f33071c;
        if (handler == null) {
            return;
        }
        try {
            handler.sendMessage(Message.obtain(handler, 10, "https://www.paypalobjects.com/rdaAssets/magnes/magnes_android_rec.json"));
            a10 = this.f33072d.a();
        } catch (Exception e10) {
            pa.a.b(q.class, 3, e10);
            Handler handler2 = this.f33071c;
            handler2.sendMessage(Message.obtain(handler2, 11, e10));
        }
        if (a10.isEmpty()) {
            throw new IOException("no valid remote config found!");
        }
        JSONObject jSONObject = new JSONObject(a10);
        this.f33072d.b(a10);
        this.f33072d.c(jSONObject);
        if (jSONObject.optJSONArray("nc") != null) {
            this.f33072d.d(true);
        }
        Handler handler3 = this.f33071c;
        handler3.sendMessage(Message.obtain(handler3, 12, a10));
        pa.a.a(q.class, 0, "leaving LoadRemoteConfigRequest.");
    }
}
