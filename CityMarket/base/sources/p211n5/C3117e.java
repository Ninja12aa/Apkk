package p211n5;

import Dc.a;
import G5.n;
import W5.C1246k;
import W5.K;
import android.app.BroadcastOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.IOException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import p080f0.h;
import p386y5.b;

/* JADX INFO: renamed from: n5.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.4.0 */
/* JADX INFO: loaded from: classes.dex */
public class C3117e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f33626h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static PendingIntent f33627i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final l f33628j = l.f33644a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Pattern f33629k = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f33631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final H f33632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f33633d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Messenger f33635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o f33636g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f33630a = new h();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Messenger f33634e = new Messenger(new J(this, Looper.getMainLooper()));

    public C3117e(@NonNull Context context) {
        this.f33631b = context;
        this.f33632c = new H(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new b("fcm-rpc-timeout-executor"));
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f33633d = scheduledThreadPoolExecutor;
    }

    public final void a(Bundle bundle, String str) {
        h hVar = this.f33630a;
        synchronized (hVar) {
            try {
                C1246k c1246k = (C1246k) hVar.remove(str);
                if (c1246k != null) {
                    c1246k.b(bundle);
                    return;
                }
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 21);
                sb2.append("Missing callback for ");
                sb2.append(str);
                Log.w("Rpc", sb2.toString());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f5  */
    public final K b(Bundle bundle) {
        final String string;
        Context context;
        synchronized (C3117e.class) {
            int i10 = f33626h;
            f33626h = i10 + 1;
            string = Integer.toString(i10);
        }
        final C1246k c1246k = new C1246k();
        h hVar = this.f33630a;
        synchronized (hVar) {
            hVar.put(string, c1246k);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f33632c.a() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        Context context2 = this.f33631b;
        synchronized (C3117e.class) {
            try {
                if (f33627i == null) {
                    Intent intent2 = new Intent();
                    intent2.setPackage("com.google.example.invalidpackage");
                    f33627i = PendingIntent.getBroadcast(context2, 0, intent2, n.f2419a);
                }
                intent.putExtra("app", f33627i);
            } catch (Throwable th) {
                throw th;
            }
        }
        intent.putExtra("kid", a.m(new StringBuilder(String.valueOf(string).length() + 5), "|ID|", string, HiAnalyticsConstant.REPORT_VAL_SEPARATOR));
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Sending ".concat(String.valueOf(intent.getExtras())));
        }
        intent.putExtra("google.messenger", this.f33634e);
        if (this.f33635f != null || this.f33636g != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.f33635f;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    this.f33636g.f33645a.send(messageObtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
                if (this.f33632c.a() == 2) {
                    context = this.f33631b;
                    if (Build.VERSION.SDK_INT < 34) {
                        context.sendBroadcast(intent);
                    } else {
                        context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                    }
                } else {
                    this.f33631b.startService(intent);
                }
            }
        } else if (this.f33632c.a() == 2) {
            context = this.f33631b;
            if (Build.VERSION.SDK_INT < 34) {
                context.sendBroadcast(intent);
            } else {
                context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
            }
        } else {
            this.f33631b.startService(intent);
        }
        final ScheduledFuture<?> scheduledFutureSchedule = this.f33633d.schedule(new Runnable() { // from class: n5.g
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                if (c1246k.c(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                }
            }
        }, 30L, TimeUnit.SECONDS);
        c1246k.f8920a.b(f33628j, new OnCompleteListener() { // from class: n5.h
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final /* synthetic */ void onComplete(Task task) {
                C3117e c3117e = this.f33638a;
                String str = string;
                ScheduledFuture scheduledFuture = scheduledFutureSchedule;
                h hVar2 = c3117e.f33630a;
                synchronized (hVar2) {
                    hVar2.remove(str);
                }
                scheduledFuture.cancel(false);
            }
        });
        return c1246k.f8920a;
    }
}
