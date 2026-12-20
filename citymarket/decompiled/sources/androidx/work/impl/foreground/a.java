package androidx.work.impl.foreground;

import a1.j;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.g;
import androidx.work.impl.WorkDatabase;
import androidx.work.l;
import d1.c;
import d1.d;
import h1.p;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes.dex */
public class a implements c, a1.b {

    /* renamed from: k, reason: collision with root package name */
    static final String f5124k = l.f("SystemFgDispatcher");

    /* renamed from: a, reason: collision with root package name */
    private Context f5125a;

    /* renamed from: b, reason: collision with root package name */
    private j f5126b;

    /* renamed from: c, reason: collision with root package name */
    private final j1.a f5127c;

    /* renamed from: d, reason: collision with root package name */
    final Object f5128d = new Object();

    /* renamed from: e, reason: collision with root package name */
    String f5129e;

    /* renamed from: f, reason: collision with root package name */
    final Map f5130f;

    /* renamed from: g, reason: collision with root package name */
    final Map f5131g;

    /* renamed from: h, reason: collision with root package name */
    final Set f5132h;

    /* renamed from: i, reason: collision with root package name */
    final d f5133i;

    /* renamed from: j, reason: collision with root package name */
    private b f5134j;

    /* renamed from: androidx.work.impl.foreground.a$a, reason: collision with other inner class name */
    class RunnableC0087a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ WorkDatabase f5135a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f5136b;

        RunnableC0087a(WorkDatabase workDatabase, String str) {
            this.f5135a = workDatabase;
            this.f5136b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            p m10 = this.f5135a.B().m(this.f5136b);
            if (m10 == null || !m10.b()) {
                return;
            }
            synchronized (a.this.f5128d) {
                a.this.f5131g.put(this.f5136b, m10);
                a.this.f5132h.add(m10);
                a aVar = a.this;
                aVar.f5133i.d(aVar.f5132h);
            }
        }
    }

    interface b {
        void b(int i10, int i11, Notification notification);

        void c(int i10, Notification notification);

        void d(int i10);

        void stop();
    }

    a(Context context) {
        this.f5125a = context;
        j m10 = j.m(context);
        this.f5126b = m10;
        j1.a r10 = m10.r();
        this.f5127c = r10;
        this.f5129e = null;
        this.f5130f = new LinkedHashMap();
        this.f5132h = new HashSet();
        this.f5131g = new HashMap();
        this.f5133i = new d(this.f5125a, r10, this);
        this.f5126b.o().d(this);
    }

    public static Intent a(Context context, String str, g gVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", gVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", gVar.a());
        intent.putExtra("KEY_NOTIFICATION", gVar.b());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent d(Context context, String str, g gVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NOTIFICATION_ID", gVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", gVar.a());
        intent.putExtra("KEY_NOTIFICATION", gVar.b());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent e(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    private void g(Intent intent) {
        l.c().d(f5124k, String.format("Stopping foreground work for %s", intent), new Throwable[0]);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f5126b.b(UUID.fromString(stringExtra));
    }

    private void h(Intent intent) {
        int i10 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        l.c().a(f5124k, String.format("Notifying with (id: %s, workSpecId: %s, notificationType: %s)", Integer.valueOf(intExtra), stringExtra, Integer.valueOf(intExtra2)), new Throwable[0]);
        if (notification == null || this.f5134j == null) {
            return;
        }
        this.f5130f.put(stringExtra, new g(intExtra, notification, intExtra2));
        if (TextUtils.isEmpty(this.f5129e)) {
            this.f5129e = stringExtra;
            this.f5134j.b(intExtra, intExtra2, notification);
            return;
        }
        this.f5134j.c(intExtra, notification);
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator it = this.f5130f.entrySet().iterator();
        while (it.hasNext()) {
            i10 |= ((g) ((Map.Entry) it.next()).getValue()).a();
        }
        g gVar = (g) this.f5130f.get(this.f5129e);
        if (gVar != null) {
            this.f5134j.b(gVar.c(), i10, gVar.b());
        }
    }

    private void i(Intent intent) {
        l.c().d(f5124k, String.format("Started foreground service %s", intent), new Throwable[0]);
        this.f5127c.b(new RunnableC0087a(this.f5126b.q(), intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    @Override // d1.c
    public void b(List list) {
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            l.c().a(f5124k, String.format("Constraints unmet for WorkSpec %s", str), new Throwable[0]);
            this.f5126b.y(str);
        }
    }

    @Override // a1.b
    public void c(String str, boolean z10) {
        Map.Entry entry;
        synchronized (this.f5128d) {
            try {
                p pVar = (p) this.f5131g.remove(str);
                if (pVar != null && this.f5132h.remove(pVar)) {
                    this.f5133i.d(this.f5132h);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        g gVar = (g) this.f5130f.remove(str);
        if (str.equals(this.f5129e) && this.f5130f.size() > 0) {
            Iterator it = this.f5130f.entrySet().iterator();
            do {
                entry = (Map.Entry) it.next();
            } while (it.hasNext());
            this.f5129e = (String) entry.getKey();
            if (this.f5134j != null) {
                g gVar2 = (g) entry.getValue();
                this.f5134j.b(gVar2.c(), gVar2.a(), gVar2.b());
                this.f5134j.d(gVar2.c());
            }
        }
        b bVar = this.f5134j;
        if (gVar == null || bVar == null) {
            return;
        }
        l.c().a(f5124k, String.format("Removing Notification (id: %s, workSpecId: %s ,notificationType: %s)", Integer.valueOf(gVar.c()), str, Integer.valueOf(gVar.a())), new Throwable[0]);
        bVar.d(gVar.c());
    }

    @Override // d1.c
    public void f(List list) {
    }

    void j(Intent intent) {
        l.c().d(f5124k, "Stopping foreground service", new Throwable[0]);
        b bVar = this.f5134j;
        if (bVar != null) {
            bVar.stop();
        }
    }

    void k() {
        this.f5134j = null;
        synchronized (this.f5128d) {
            this.f5133i.e();
        }
        this.f5126b.o().i(this);
    }

    void l(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            i(intent);
        } else if (!"ACTION_NOTIFY".equals(action)) {
            if ("ACTION_CANCEL_WORK".equals(action)) {
                g(intent);
                return;
            } else {
                if ("ACTION_STOP_FOREGROUND".equals(action)) {
                    j(intent);
                    return;
                }
                return;
            }
        }
        h(intent);
    }

    void m(b bVar) {
        if (this.f5134j != null) {
            l.c().b(f5124k, "A callback already exists.", new Throwable[0]);
        } else {
            this.f5134j = bVar;
        }
    }
}
