package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.f;
import androidx.work.i;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.constraints.WorkConstraintsCallback;
import androidx.work.impl.constraints.b;
import androidx.work.impl.model.k;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import k0.g;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class SystemForegroundDispatcher implements WorkConstraintsCallback, ExecutionListener {

    /* renamed from: n, reason: collision with root package name */
    static final String f5104n = i.f("SystemFgDispatcher");

    /* renamed from: b, reason: collision with root package name */
    private Context f5105b;

    /* renamed from: e, reason: collision with root package name */
    private g f5106e;

    /* renamed from: f, reason: collision with root package name */
    private final TaskExecutor f5107f;

    /* renamed from: g, reason: collision with root package name */
    final Object f5108g = new Object();

    /* renamed from: h, reason: collision with root package name */
    String f5109h;

    /* renamed from: i, reason: collision with root package name */
    final Map f5110i;

    /* renamed from: j, reason: collision with root package name */
    final Map f5111j;

    /* renamed from: k, reason: collision with root package name */
    final Set f5112k;

    /* renamed from: l, reason: collision with root package name */
    final b f5113l;

    /* renamed from: m, reason: collision with root package name */
    private Callback f5114m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface Callback {
        void b(int i6, int i7, Notification notification);

        void c(int i6, Notification notification);

        void d(int i6);

        void stop();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ WorkDatabase f5115b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f5116e;

        a(WorkDatabase workDatabase, String str) {
            this.f5115b = workDatabase;
            this.f5116e = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            k n6 = this.f5115b.B().n(this.f5116e);
            if (n6 != null && n6.b()) {
                synchronized (SystemForegroundDispatcher.this.f5108g) {
                    SystemForegroundDispatcher.this.f5111j.put(this.f5116e, n6);
                    SystemForegroundDispatcher.this.f5112k.add(n6);
                    SystemForegroundDispatcher systemForegroundDispatcher = SystemForegroundDispatcher.this;
                    systemForegroundDispatcher.f5113l.d(systemForegroundDispatcher.f5112k);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SystemForegroundDispatcher(Context context) {
        this.f5105b = context;
        g m6 = g.m(context);
        this.f5106e = m6;
        TaskExecutor r6 = m6.r();
        this.f5107f = r6;
        this.f5109h = null;
        this.f5110i = new LinkedHashMap();
        this.f5112k = new HashSet();
        this.f5111j = new HashMap();
        this.f5113l = new b(this.f5105b, r6, this);
        this.f5106e.o().c(this);
    }

    public static Intent a(Context context, String str, f fVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", fVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", fVar.a());
        intent.putExtra("KEY_NOTIFICATION", fVar.b());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent c(Context context, String str, f fVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NOTIFICATION_ID", fVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", fVar.a());
        intent.putExtra("KEY_NOTIFICATION", fVar.b());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent e(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    private void g(Intent intent) {
        i.c().d(f5104n, String.format("Stopping foreground work for %s", intent), new Throwable[0]);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra != null && !TextUtils.isEmpty(stringExtra)) {
            this.f5106e.h(UUID.fromString(stringExtra));
        }
    }

    private void h(Intent intent) {
        int i6 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        i.c().a(f5104n, String.format("Notifying with (id: %s, workSpecId: %s, notificationType: %s)", Integer.valueOf(intExtra), stringExtra, Integer.valueOf(intExtra2)), new Throwable[0]);
        if (notification != null && this.f5114m != null) {
            this.f5110i.put(stringExtra, new f(intExtra, notification, intExtra2));
            if (TextUtils.isEmpty(this.f5109h)) {
                this.f5109h = stringExtra;
                this.f5114m.b(intExtra, intExtra2, notification);
                return;
            }
            this.f5114m.c(intExtra, notification);
            if (intExtra2 != 0 && Build.VERSION.SDK_INT >= 29) {
                Iterator it = this.f5110i.entrySet().iterator();
                while (it.hasNext()) {
                    i6 |= ((f) ((Map.Entry) it.next()).getValue()).a();
                }
                f fVar = (f) this.f5110i.get(this.f5109h);
                if (fVar != null) {
                    this.f5114m.b(fVar.c(), i6, fVar.b());
                }
            }
        }
    }

    private void i(Intent intent) {
        i.c().d(f5104n, String.format("Started foreground service %s", intent), new Throwable[0]);
        this.f5107f.b(new a(this.f5106e.q(), intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    public void b(List list) {
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                i.c().a(f5104n, String.format("Constraints unmet for WorkSpec %s", str), new Throwable[0]);
                this.f5106e.y(str);
            }
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    public void d(String str, boolean z6) {
        boolean z7;
        Map.Entry entry;
        synchronized (this.f5108g) {
            try {
                k kVar = (k) this.f5111j.remove(str);
                if (kVar != null) {
                    z7 = this.f5112k.remove(kVar);
                } else {
                    z7 = false;
                }
                if (z7) {
                    this.f5113l.d(this.f5112k);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        f fVar = (f) this.f5110i.remove(str);
        if (str.equals(this.f5109h) && this.f5110i.size() > 0) {
            Iterator it = this.f5110i.entrySet().iterator();
            Object next = it.next();
            while (true) {
                entry = (Map.Entry) next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.f5109h = (String) entry.getKey();
            if (this.f5114m != null) {
                f fVar2 = (f) entry.getValue();
                this.f5114m.b(fVar2.c(), fVar2.a(), fVar2.b());
                this.f5114m.d(fVar2.c());
            }
        }
        Callback callback = this.f5114m;
        if (fVar != null && callback != null) {
            i.c().a(f5104n, String.format("Removing Notification (id: %s, workSpecId: %s ,notificationType: %s)", Integer.valueOf(fVar.c()), str, Integer.valueOf(fVar.a())), new Throwable[0]);
            callback.d(fVar.c());
        }
    }

    void j(Intent intent) {
        i.c().d(f5104n, "Stopping foreground service", new Throwable[0]);
        Callback callback = this.f5114m;
        if (callback != null) {
            callback.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k() {
        this.f5114m = null;
        synchronized (this.f5108g) {
            this.f5113l.e();
        }
        this.f5106e.o().i(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            i(intent);
            h(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            h(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            g(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            j(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(Callback callback) {
        if (this.f5114m != null) {
            i.c().b(f5104n, "A callback already exists.", new Throwable[0]);
        } else {
            this.f5114m = callback;
        }
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    public void f(List list) {
    }
}
