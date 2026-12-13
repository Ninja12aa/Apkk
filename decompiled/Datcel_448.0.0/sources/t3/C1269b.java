package t3;

import X4.L;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.internal.cloudmessaging.zza;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import x.C1432j;

/* renamed from: t3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1269b {

    /* renamed from: h, reason: collision with root package name */
    public static int f16256h;

    /* renamed from: i, reason: collision with root package name */
    public static PendingIntent f16257i;

    /* renamed from: j, reason: collision with root package name */
    public static final Pattern f16258j = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* renamed from: b, reason: collision with root package name */
    public final Context f16260b;

    /* renamed from: c, reason: collision with root package name */
    public final E.g f16261c;

    /* renamed from: d, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f16262d;

    /* renamed from: f, reason: collision with root package name */
    public Messenger f16264f;

    /* renamed from: g, reason: collision with root package name */
    public h f16265g;

    /* renamed from: a, reason: collision with root package name */
    public final C1432j f16259a = new C1432j(0);

    /* renamed from: e, reason: collision with root package name */
    public final Messenger f16263e = new Messenger(new f(this, Looper.getMainLooper()));

    public C1269b(Context context) {
        this.f16260b = context;
        this.f16261c = new E.g(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f16262d = scheduledThreadPoolExecutor;
    }

    public final Task a(Bundle bundle) {
        String num;
        synchronized (C1269b.class) {
            int i9 = f16256h;
            f16256h = i9 + 1;
            num = Integer.toString(i9);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        synchronized (this.f16259a) {
            this.f16259a.put(num, taskCompletionSource);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f16261c.j() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        Context context = this.f16260b;
        synchronized (C1269b.class) {
            try {
                if (f16257i == null) {
                    Intent intent2 = new Intent();
                    intent2.setPackage("com.google.example.invalidpackage");
                    f16257i = PendingIntent.getBroadcast(context, 0, intent2, zza.zza);
                }
                intent.putExtra("app", f16257i);
            } finally {
            }
        }
        intent.putExtra("kid", "|ID|" + num + "|");
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Sending ".concat(String.valueOf(intent.getExtras())));
        }
        intent.putExtra("google.messenger", this.f16263e);
        if (this.f16264f != null || this.f16265g != null) {
            Message obtain = Message.obtain();
            obtain.obj = intent;
            try {
                Messenger messenger = this.f16264f;
                if (messenger != null) {
                    messenger.send(obtain);
                } else {
                    Messenger messenger2 = this.f16265g.f16274a;
                    messenger2.getClass();
                    messenger2.send(obtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
            }
            taskCompletionSource.getTask().addOnCompleteListener(i.f16276c, new L(this, num, this.f16262d.schedule(new e(taskCompletionSource, 0), 30L, TimeUnit.SECONDS)));
            return taskCompletionSource.getTask();
        }
        if (this.f16261c.j() == 2) {
            this.f16260b.sendBroadcast(intent);
        } else {
            this.f16260b.startService(intent);
        }
        taskCompletionSource.getTask().addOnCompleteListener(i.f16276c, new L(this, num, this.f16262d.schedule(new e(taskCompletionSource, 0), 30L, TimeUnit.SECONDS)));
        return taskCompletionSource.getTask();
    }

    public final void b(String str, Bundle bundle) {
        synchronized (this.f16259a) {
            try {
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f16259a.remove(str);
                if (taskCompletionSource != null) {
                    taskCompletionSource.setResult(bundle);
                    return;
                }
                Log.w("Rpc", "Missing callback for " + str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
