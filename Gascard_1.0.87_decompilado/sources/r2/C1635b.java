package r2;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import n.w0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: r2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1635b {

    /* renamed from: h, reason: collision with root package name */
    public static int f12491h;

    /* renamed from: i, reason: collision with root package name */
    public static PendingIntent f12492i;
    public static final Pattern j = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* renamed from: b, reason: collision with root package name */
    public final Context f12494b;

    /* renamed from: c, reason: collision with root package name */
    public final K4.b f12495c;

    /* renamed from: d, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f12496d;

    /* renamed from: f, reason: collision with root package name */
    public Messenger f12498f;

    /* renamed from: g, reason: collision with root package name */
    public g f12499g;

    /* renamed from: a, reason: collision with root package name */
    public final Y.k f12493a = new Y.k(0);

    /* renamed from: e, reason: collision with root package name */
    public final Messenger f12497e = new Messenger(new e(this, Looper.getMainLooper()));

    public C1635b(Context context) {
        this.f12494b = context;
        this.f12495c = new K4.b(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f12496d = scheduledThreadPoolExecutor;
    }

    public final b3.o a(Bundle bundle) {
        String num;
        synchronized (C1635b.class) {
            int i6 = f12491h;
            f12491h = i6 + 1;
            num = Integer.toString(i6);
        }
        b3.j jVar = new b3.j();
        synchronized (this.f12493a) {
            this.f12493a.put(num, jVar);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f12495c.o() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        Context context = this.f12494b;
        synchronized (C1635b.class) {
            try {
                if (f12492i == null) {
                    Intent intent2 = new Intent();
                    intent2.setPackage("com.google.example.invalidpackage");
                    f12492i = PendingIntent.getBroadcast(context, 0, intent2, J2.a.f1567a);
                }
                intent.putExtra("app", f12492i);
            } finally {
            }
        }
        intent.putExtra("kid", "|ID|" + num + "|");
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Sending ".concat(String.valueOf(intent.getExtras())));
        }
        intent.putExtra("google.messenger", this.f12497e);
        if (this.f12498f != null || this.f12499g != null) {
            Message obtain = Message.obtain();
            obtain.obj = intent;
            try {
                Messenger messenger = this.f12498f;
                if (messenger != null) {
                    messenger.send(obtain);
                } else {
                    Messenger messenger2 = this.f12499g.f12506H;
                    messenger2.getClass();
                    messenger2.send(obtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
            }
            jVar.f6233a.i(h.f12508M, new e3.m(this, num, this.f12496d.schedule(new w0(2, jVar), 30L, TimeUnit.SECONDS), 28));
            return jVar.f6233a;
        }
        if (this.f12495c.o() == 2) {
            this.f12494b.sendBroadcast(intent);
        } else {
            this.f12494b.startService(intent);
        }
        jVar.f6233a.i(h.f12508M, new e3.m(this, num, this.f12496d.schedule(new w0(2, jVar), 30L, TimeUnit.SECONDS), 28));
        return jVar.f6233a;
    }

    public final void b(String str, Bundle bundle) {
        synchronized (this.f12493a) {
            try {
                b3.j jVar = (b3.j) this.f12493a.remove(str);
                if (jVar == null) {
                    Log.w("Rpc", "Missing callback for " + str);
                    return;
                }
                jVar.b(bundle);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
