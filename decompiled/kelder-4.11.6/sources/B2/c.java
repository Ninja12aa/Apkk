package B2;

import B.B0;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import h0.C1439j;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import k3.C1498k;
import k3.C1504q;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: h, reason: collision with root package name */
    public static int f326h;

    /* renamed from: i, reason: collision with root package name */
    public static PendingIntent f327i;
    public static final Pattern j = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* renamed from: b, reason: collision with root package name */
    public final Context f329b;

    /* renamed from: c, reason: collision with root package name */
    public final r f330c;

    /* renamed from: d, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f331d;

    /* renamed from: f, reason: collision with root package name */
    public Messenger f333f;

    /* renamed from: g, reason: collision with root package name */
    public h f334g;

    /* renamed from: a, reason: collision with root package name */
    public final C1439j f328a = new C1439j(0);

    /* renamed from: e, reason: collision with root package name */
    public final Messenger f332e = new Messenger(new f(this, Looper.getMainLooper()));

    public c(Context context) {
        this.f329b = context;
        this.f330c = new r(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f331d = scheduledThreadPoolExecutor;
    }

    public final C1504q a(Bundle bundle) {
        String num;
        synchronized (c.class) {
            int i5 = f326h;
            f326h = i5 + 1;
            num = Integer.toString(i5);
        }
        C1498k c1498k = new C1498k();
        synchronized (this.f328a) {
            this.f328a.put(num, c1498k);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f330c.e() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        Context context = this.f329b;
        synchronized (c.class) {
            try {
                if (f327i == null) {
                    Intent intent2 = new Intent();
                    intent2.setPackage("com.google.example.invalidpackage");
                    f327i = PendingIntent.getBroadcast(context, 0, intent2, S2.a.f3040a);
                }
                intent.putExtra("app", f327i);
            } finally {
            }
        }
        intent.putExtra("kid", "|ID|" + num + "|");
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Sending ".concat(String.valueOf(intent.getExtras())));
        }
        intent.putExtra("google.messenger", this.f332e);
        if (this.f333f != null || this.f334g != null) {
            Message obtain = Message.obtain();
            obtain.obj = intent;
            try {
                Messenger messenger = this.f333f;
                if (messenger != null) {
                    messenger.send(obtain);
                } else {
                    Messenger messenger2 = this.f334g.f341S;
                    messenger2.getClass();
                    messenger2.send(obtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
            }
            c1498k.f10495a.b(i.f343U, new B0((Object) this, num, (Object) this.f331d.schedule(new A3.a(1, c1498k), 30L, TimeUnit.SECONDS), 2));
            return c1498k.f10495a;
        }
        if (this.f330c.e() == 2) {
            this.f329b.sendBroadcast(intent);
        } else {
            this.f329b.startService(intent);
        }
        c1498k.f10495a.b(i.f343U, new B0((Object) this, num, (Object) this.f331d.schedule(new A3.a(1, c1498k), 30L, TimeUnit.SECONDS), 2));
        return c1498k.f10495a;
    }

    public final void b(Bundle bundle, String str) {
        synchronized (this.f328a) {
            try {
                C1498k c1498k = (C1498k) this.f328a.remove(str);
                if (c1498k != null) {
                    c1498k.b(bundle);
                    return;
                }
                Log.w("Rpc", "Missing callback for " + str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
