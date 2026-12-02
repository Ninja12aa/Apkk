package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.i;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.utils.WorkTimer;
import androidx.work.impl.utils.h;
import androidx.work.impl.utils.k;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k0.g;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class SystemAlarmDispatcher implements ExecutionListener {

    /* renamed from: n, reason: collision with root package name */
    static final String f5014n = i.f("SystemAlarmDispatcher");

    /* renamed from: b, reason: collision with root package name */
    final Context f5015b;

    /* renamed from: e, reason: collision with root package name */
    private final TaskExecutor f5016e;

    /* renamed from: f, reason: collision with root package name */
    private final WorkTimer f5017f;

    /* renamed from: g, reason: collision with root package name */
    private final k0.c f5018g;

    /* renamed from: h, reason: collision with root package name */
    private final g f5019h;

    /* renamed from: i, reason: collision with root package name */
    final androidx.work.impl.background.systemalarm.b f5020i;

    /* renamed from: j, reason: collision with root package name */
    private final Handler f5021j;

    /* renamed from: k, reason: collision with root package name */
    final List f5022k;

    /* renamed from: l, reason: collision with root package name */
    Intent f5023l;

    /* renamed from: m, reason: collision with root package name */
    private CommandsCompletedListener f5024m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface CommandsCompletedListener {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemAlarmDispatcher systemAlarmDispatcher;
            c cVar;
            synchronized (SystemAlarmDispatcher.this.f5022k) {
                SystemAlarmDispatcher systemAlarmDispatcher2 = SystemAlarmDispatcher.this;
                systemAlarmDispatcher2.f5023l = (Intent) systemAlarmDispatcher2.f5022k.get(0);
            }
            Intent intent = SystemAlarmDispatcher.this.f5023l;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = SystemAlarmDispatcher.this.f5023l.getIntExtra("KEY_START_ID", 0);
                i c7 = i.c();
                String str = SystemAlarmDispatcher.f5014n;
                c7.a(str, String.format("Processing command %s, %s", SystemAlarmDispatcher.this.f5023l, Integer.valueOf(intExtra)), new Throwable[0]);
                PowerManager.WakeLock b7 = k.b(SystemAlarmDispatcher.this.f5015b, String.format("%s (%s)", action, Integer.valueOf(intExtra)));
                try {
                    i.c().a(str, String.format("Acquiring operation wake lock (%s) %s", action, b7), new Throwable[0]);
                    b7.acquire();
                    SystemAlarmDispatcher systemAlarmDispatcher3 = SystemAlarmDispatcher.this;
                    systemAlarmDispatcher3.f5020i.o(systemAlarmDispatcher3.f5023l, intExtra, systemAlarmDispatcher3);
                    i.c().a(str, String.format("Releasing operation wake lock (%s) %s", action, b7), new Throwable[0]);
                    b7.release();
                    systemAlarmDispatcher = SystemAlarmDispatcher.this;
                    cVar = new c(systemAlarmDispatcher);
                } catch (Throwable th) {
                    try {
                        i c8 = i.c();
                        String str2 = SystemAlarmDispatcher.f5014n;
                        c8.b(str2, "Unexpected error in onHandleIntent", th);
                        i.c().a(str2, String.format("Releasing operation wake lock (%s) %s", action, b7), new Throwable[0]);
                        b7.release();
                        systemAlarmDispatcher = SystemAlarmDispatcher.this;
                        cVar = new c(systemAlarmDispatcher);
                    } catch (Throwable th2) {
                        i.c().a(SystemAlarmDispatcher.f5014n, String.format("Releasing operation wake lock (%s) %s", action, b7), new Throwable[0]);
                        b7.release();
                        SystemAlarmDispatcher systemAlarmDispatcher4 = SystemAlarmDispatcher.this;
                        systemAlarmDispatcher4.k(new c(systemAlarmDispatcher4));
                        throw th2;
                    }
                }
                systemAlarmDispatcher.k(cVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final SystemAlarmDispatcher f5026b;

        /* renamed from: e, reason: collision with root package name */
        private final Intent f5027e;

        /* renamed from: f, reason: collision with root package name */
        private final int f5028f;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(SystemAlarmDispatcher systemAlarmDispatcher, Intent intent, int i6) {
            this.f5026b = systemAlarmDispatcher;
            this.f5027e = intent;
            this.f5028f = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5026b.a(this.f5027e, this.f5028f);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class c implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final SystemAlarmDispatcher f5029b;

        c(SystemAlarmDispatcher systemAlarmDispatcher) {
            this.f5029b = systemAlarmDispatcher;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5029b.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SystemAlarmDispatcher(Context context) {
        this(context, null, null);
    }

    private void b() {
        if (this.f5021j.getLooper().getThread() == Thread.currentThread()) {
        } else {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    private boolean i(String str) {
        b();
        synchronized (this.f5022k) {
            try {
                Iterator it = this.f5022k.iterator();
                while (it.hasNext()) {
                    if (str.equals(((Intent) it.next()).getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void l() {
        b();
        PowerManager.WakeLock b7 = k.b(this.f5015b, "ProcessCommand");
        try {
            b7.acquire();
            this.f5019h.r().b(new a());
        } finally {
            b7.release();
        }
    }

    public boolean a(Intent intent, int i6) {
        i c7 = i.c();
        String str = f5014n;
        c7.a(str, String.format("Adding command %s (%s)", intent, Integer.valueOf(i6)), new Throwable[0]);
        b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            i.c().h(str, "Unknown command. Ignoring", new Throwable[0]);
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && i("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        }
        intent.putExtra("KEY_START_ID", i6);
        synchronized (this.f5022k) {
            try {
                boolean isEmpty = this.f5022k.isEmpty();
                this.f5022k.add(intent);
                if (isEmpty) {
                    l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    void c() {
        i c7 = i.c();
        String str = f5014n;
        c7.a(str, "Checking if commands are complete.", new Throwable[0]);
        b();
        synchronized (this.f5022k) {
            try {
                if (this.f5023l != null) {
                    i.c().a(str, String.format("Removing command %s", this.f5023l), new Throwable[0]);
                    if (((Intent) this.f5022k.remove(0)).equals(this.f5023l)) {
                        this.f5023l = null;
                    } else {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                }
                h c8 = this.f5016e.c();
                if (!this.f5020i.n() && this.f5022k.isEmpty() && !c8.a()) {
                    i.c().a(str, "No more commands & intents.", new Throwable[0]);
                    CommandsCompletedListener commandsCompletedListener = this.f5024m;
                    if (commandsCompletedListener != null) {
                        commandsCompletedListener.a();
                    }
                } else if (!this.f5022k.isEmpty()) {
                    l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    public void d(String str, boolean z6) {
        k(new b(this, androidx.work.impl.background.systemalarm.b.c(this.f5015b, str, z6), 0));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k0.c e() {
        return this.f5018g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TaskExecutor f() {
        return this.f5016e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g g() {
        return this.f5019h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public WorkTimer h() {
        return this.f5017f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j() {
        i.c().a(f5014n, "Destroying SystemAlarmDispatcher", new Throwable[0]);
        this.f5018g.i(this);
        this.f5017f.a();
        this.f5024m = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(Runnable runnable) {
        this.f5021j.post(runnable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(CommandsCompletedListener commandsCompletedListener) {
        if (this.f5024m != null) {
            i.c().b(f5014n, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
        } else {
            this.f5024m = commandsCompletedListener;
        }
    }

    SystemAlarmDispatcher(Context context, k0.c cVar, g gVar) {
        Context applicationContext = context.getApplicationContext();
        this.f5015b = applicationContext;
        this.f5020i = new androidx.work.impl.background.systemalarm.b(applicationContext);
        this.f5017f = new WorkTimer();
        gVar = gVar == null ? g.m(context) : gVar;
        this.f5019h = gVar;
        cVar = cVar == null ? gVar.o() : cVar;
        this.f5018g = cVar;
        this.f5016e = gVar.r();
        cVar.c(this);
        this.f5022k = new ArrayList();
        this.f5023l = null;
        this.f5021j = new Handler(Looper.getMainLooper());
    }
}
