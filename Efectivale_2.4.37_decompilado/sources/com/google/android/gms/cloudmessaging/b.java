package com.google.android.gms.cloudmessaging;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.SuccessContinuation;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b {

    /* renamed from: h, reason: collision with root package name */
    private static int f6966h;

    /* renamed from: i, reason: collision with root package name */
    private static PendingIntent f6967i;

    /* renamed from: j, reason: collision with root package name */
    private static final Executor f6968j = new Executor() { // from class: com.google.android.gms.cloudmessaging.b0
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };

    /* renamed from: k, reason: collision with root package name */
    private static final Pattern f6969k = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* renamed from: b, reason: collision with root package name */
    private final Context f6971b;

    /* renamed from: c, reason: collision with root package name */
    private final v f6972c;

    /* renamed from: d, reason: collision with root package name */
    private final ScheduledExecutorService f6973d;

    /* renamed from: f, reason: collision with root package name */
    private Messenger f6975f;

    /* renamed from: g, reason: collision with root package name */
    private zzd f6976g;

    /* renamed from: a, reason: collision with root package name */
    private final k.g f6970a = new k.g();

    /* renamed from: e, reason: collision with root package name */
    private Messenger f6974e = new Messenger(new d(this, Looper.getMainLooper()));

    public b(Context context) {
        this.f6971b = context;
        this.f6972c = new v(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f6973d = scheduledThreadPoolExecutor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ com.google.android.gms.tasks.c b(Bundle bundle) {
        if (j(bundle)) {
            return com.google.android.gms.tasks.f.e(null);
        }
        return com.google.android.gms.tasks.f.e(bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void d(b bVar, Message message) {
        String str;
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                intent.setExtrasClassLoader(new f());
                if (intent.hasExtra("google.messenger")) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof zzd) {
                        bVar.f6976g = (zzd) parcelableExtra;
                    }
                    if (parcelableExtra instanceof Messenger) {
                        bVar.f6975f = (Messenger) parcelableExtra;
                    }
                }
                Intent intent2 = (Intent) message.obj;
                String action = intent2.getAction();
                if (!"com.google.android.c2dm.intent.REGISTRATION".equals(action)) {
                    if (Log.isLoggable("Rpc", 3)) {
                        String valueOf = String.valueOf(action);
                        if (valueOf.length() != 0) {
                            "Unexpected response action: ".concat(valueOf);
                            return;
                        }
                        return;
                    }
                    return;
                }
                String stringExtra = intent2.getStringExtra("registration_id");
                if (stringExtra == null) {
                    stringExtra = intent2.getStringExtra("unregistered");
                }
                if (stringExtra == null) {
                    String stringExtra2 = intent2.getStringExtra("error");
                    if (stringExtra2 == null) {
                        String valueOf2 = String.valueOf(intent2.getExtras());
                        StringBuilder sb = new StringBuilder(valueOf2.length() + 49);
                        sb.append("Unexpected response, no error or registration id ");
                        sb.append(valueOf2);
                        Log.w("Rpc", sb.toString());
                        return;
                    }
                    if (Log.isLoggable("Rpc", 3) && stringExtra2.length() != 0) {
                        "Received InstanceID error ".concat(stringExtra2);
                    }
                    if (stringExtra2.startsWith("|")) {
                        String[] split = stringExtra2.split("\\|");
                        if (split.length > 2 && "ID".equals(split[1])) {
                            String str2 = split[2];
                            String str3 = split[3];
                            if (str3.startsWith(":")) {
                                str3 = str3.substring(1);
                            }
                            bVar.i(str2, intent2.putExtra("error", str3).getExtras());
                            return;
                        }
                        if (stringExtra2.length() != 0) {
                            str = "Unexpected structured response ".concat(stringExtra2);
                        } else {
                            str = new String("Unexpected structured response ");
                        }
                        Log.w("Rpc", str);
                        return;
                    }
                    synchronized (bVar.f6970a) {
                        for (int i6 = 0; i6 < bVar.f6970a.size(); i6++) {
                            try {
                                bVar.i((String) bVar.f6970a.i(i6), intent2.getExtras());
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    return;
                }
                Matcher matcher = f6969k.matcher(stringExtra);
                if (!matcher.matches()) {
                    if (Log.isLoggable("Rpc", 3) && stringExtra.length() != 0) {
                        "Unexpected response string: ".concat(stringExtra);
                        return;
                    }
                    return;
                }
                String group = matcher.group(1);
                String group2 = matcher.group(2);
                if (group != null) {
                    Bundle extras = intent2.getExtras();
                    extras.putString("registration_id", group2);
                    bVar.i(group, extras);
                    return;
                }
                return;
            }
        }
        Log.w("Rpc", "Dropping invalid message");
    }

    private final com.google.android.gms.tasks.c f(Bundle bundle) {
        final String g6 = g();
        final com.google.android.gms.tasks.d dVar = new com.google.android.gms.tasks.d();
        synchronized (this.f6970a) {
            this.f6970a.put(g6, dVar);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f6972c.b() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        h(this.f6971b, intent);
        StringBuilder sb = new StringBuilder(String.valueOf(g6).length() + 5);
        sb.append("|ID|");
        sb.append(g6);
        sb.append("|");
        intent.putExtra("kid", sb.toString());
        if (Log.isLoggable("Rpc", 3)) {
            new StringBuilder(String.valueOf(intent.getExtras()).length() + 8);
        }
        intent.putExtra("google.messenger", this.f6974e);
        if (this.f6975f != null || this.f6976g != null) {
            Message obtain = Message.obtain();
            obtain.obj = intent;
            try {
                Messenger messenger = this.f6975f;
                if (messenger != null) {
                    messenger.send(obtain);
                } else {
                    this.f6976g.d(obtain);
                }
            } catch (RemoteException unused) {
            }
            final ScheduledFuture<?> schedule = this.f6973d.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.a0
                @Override // java.lang.Runnable
                public final void run() {
                    if (com.google.android.gms.tasks.d.this.d(new IOException("TIMEOUT"))) {
                        Log.w("Rpc", "No response");
                    }
                }
            }, 30L, TimeUnit.SECONDS);
            dVar.a().c(f6968j, new OnCompleteListener() { // from class: com.google.android.gms.cloudmessaging.y
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void a(com.google.android.gms.tasks.c cVar) {
                    b.this.e(g6, schedule, cVar);
                }
            });
            return dVar.a();
        }
        if (this.f6972c.b() == 2) {
            this.f6971b.sendBroadcast(intent);
        } else {
            this.f6971b.startService(intent);
        }
        final ScheduledFuture schedule2 = this.f6973d.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.a0
            @Override // java.lang.Runnable
            public final void run() {
                if (com.google.android.gms.tasks.d.this.d(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                }
            }
        }, 30L, TimeUnit.SECONDS);
        dVar.a().c(f6968j, new OnCompleteListener() { // from class: com.google.android.gms.cloudmessaging.y
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void a(com.google.android.gms.tasks.c cVar) {
                b.this.e(g6, schedule2, cVar);
            }
        });
        return dVar.a();
    }

    private static synchronized String g() {
        String num;
        synchronized (b.class) {
            int i6 = f6966h;
            f6966h = i6 + 1;
            num = Integer.toString(i6);
        }
        return num;
    }

    private static synchronized void h(Context context, Intent intent) {
        synchronized (b.class) {
            try {
                if (f6967i == null) {
                    Intent intent2 = new Intent();
                    intent2.setPackage("com.google.example.invalidpackage");
                    f6967i = g2.a.a(context, 0, intent2, g2.a.f11828a);
                }
                intent.putExtra("app", f6967i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void i(String str, Bundle bundle) {
        String str2;
        synchronized (this.f6970a) {
            try {
                com.google.android.gms.tasks.d dVar = (com.google.android.gms.tasks.d) this.f6970a.remove(str);
                if (dVar == null) {
                    String valueOf = String.valueOf(str);
                    if (valueOf.length() != 0) {
                        str2 = "Missing callback for ".concat(valueOf);
                    } else {
                        str2 = new String("Missing callback for ");
                    }
                    Log.w("Rpc", str2);
                    return;
                }
                dVar.c(bundle);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean j(Bundle bundle) {
        if (bundle != null && bundle.containsKey("google.messenger")) {
            return true;
        }
        return false;
    }

    public com.google.android.gms.tasks.c a(final Bundle bundle) {
        if (this.f6972c.a() < 12000000) {
            if (this.f6972c.b() != 0) {
                return f(bundle).h(f6968j, new Continuation() { // from class: com.google.android.gms.cloudmessaging.w
                    @Override // com.google.android.gms.tasks.Continuation
                    public final Object a(com.google.android.gms.tasks.c cVar) {
                        return b.this.c(bundle, cVar);
                    }
                });
            }
            return com.google.android.gms.tasks.f.d(new IOException("MISSING_INSTANCEID_SERVICE"));
        }
        return u.b(this.f6971b).d(1, bundle).g(f6968j, new Continuation() { // from class: com.google.android.gms.cloudmessaging.x
            @Override // com.google.android.gms.tasks.Continuation
            public final Object a(com.google.android.gms.tasks.c cVar) {
                if (cVar.n()) {
                    return (Bundle) cVar.j();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    new StringBuilder(String.valueOf(cVar.i()).length() + 22);
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", cVar.i());
            }
        });
    }

    public final /* synthetic */ com.google.android.gms.tasks.c c(Bundle bundle, com.google.android.gms.tasks.c cVar) {
        if (!cVar.n() || !j((Bundle) cVar.j())) {
            return cVar;
        }
        return f(bundle).p(f6968j, new SuccessContinuation() { // from class: com.google.android.gms.cloudmessaging.z
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final com.google.android.gms.tasks.c a(Object obj) {
                return b.b((Bundle) obj);
            }
        });
    }

    public final /* synthetic */ void e(String str, ScheduledFuture scheduledFuture, com.google.android.gms.tasks.c cVar) {
        synchronized (this.f6970a) {
            this.f6970a.remove(str);
        }
        scheduledFuture.cancel(false);
    }
}
