package k0;

import android.content.Context;
import android.os.PowerManager;
import androidx.core.content.ContextCompat;
import androidx.work.Configuration;
import androidx.work.WorkerParameters;
import androidx.work.i;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.ForegroundProcessor;
import androidx.work.impl.foreground.SystemForegroundDispatcher;
import androidx.work.impl.utils.k;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import k0.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class c implements ExecutionListener, ForegroundProcessor {

    /* renamed from: o, reason: collision with root package name */
    private static final String f13120o = i.f("Processor");

    /* renamed from: e, reason: collision with root package name */
    private Context f13122e;

    /* renamed from: f, reason: collision with root package name */
    private Configuration f13123f;

    /* renamed from: g, reason: collision with root package name */
    private TaskExecutor f13124g;

    /* renamed from: h, reason: collision with root package name */
    private WorkDatabase f13125h;

    /* renamed from: k, reason: collision with root package name */
    private List f13128k;

    /* renamed from: j, reason: collision with root package name */
    private Map f13127j = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    private Map f13126i = new HashMap();

    /* renamed from: l, reason: collision with root package name */
    private Set f13129l = new HashSet();

    /* renamed from: m, reason: collision with root package name */
    private final List f13130m = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private PowerManager.WakeLock f13121b = null;

    /* renamed from: n, reason: collision with root package name */
    private final Object f13131n = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private ExecutionListener f13132b;

        /* renamed from: e, reason: collision with root package name */
        private String f13133e;

        /* renamed from: f, reason: collision with root package name */
        private ListenableFuture f13134f;

        a(ExecutionListener executionListener, String str, ListenableFuture listenableFuture) {
            this.f13132b = executionListener;
            this.f13133e = str;
            this.f13134f = listenableFuture;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            boolean z6;
            try {
                z6 = ((Boolean) this.f13134f.get()).booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                z6 = true;
            }
            this.f13132b.d(this.f13133e, z6);
        }
    }

    public c(Context context, Configuration configuration, TaskExecutor taskExecutor, WorkDatabase workDatabase, List list) {
        this.f13122e = context;
        this.f13123f = configuration;
        this.f13124g = taskExecutor;
        this.f13125h = workDatabase;
        this.f13128k = list;
    }

    private static boolean e(String str, h hVar) {
        if (hVar != null) {
            hVar.d();
            i.c().a(f13120o, String.format("WorkerWrapper interrupted for %s", str), new Throwable[0]);
            return true;
        }
        i.c().a(f13120o, String.format("WorkerWrapper could not be found for %s", str), new Throwable[0]);
        return false;
    }

    private void m() {
        synchronized (this.f13131n) {
            try {
                if (this.f13126i.isEmpty()) {
                    try {
                        this.f13122e.startService(SystemForegroundDispatcher.e(this.f13122e));
                    } catch (Throwable th) {
                        i.c().b(f13120o, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.f13121b;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f13121b = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.work.impl.foreground.ForegroundProcessor
    public void a(String str, androidx.work.f fVar) {
        synchronized (this.f13131n) {
            try {
                i.c().d(f13120o, String.format("Moving WorkSpec (%s) to the foreground", str), new Throwable[0]);
                h hVar = (h) this.f13127j.remove(str);
                if (hVar != null) {
                    if (this.f13121b == null) {
                        PowerManager.WakeLock b7 = k.b(this.f13122e, "ProcessorForegroundLck");
                        this.f13121b = b7;
                        b7.acquire();
                    }
                    this.f13126i.put(str, hVar);
                    ContextCompat.l(this.f13122e, SystemForegroundDispatcher.c(this.f13122e, str, fVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.foreground.ForegroundProcessor
    public void b(String str) {
        synchronized (this.f13131n) {
            this.f13126i.remove(str);
            m();
        }
    }

    public void c(ExecutionListener executionListener) {
        synchronized (this.f13131n) {
            this.f13130m.add(executionListener);
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    public void d(String str, boolean z6) {
        synchronized (this.f13131n) {
            try {
                this.f13127j.remove(str);
                i.c().a(f13120o, String.format("%s %s executed; reschedule = %s", getClass().getSimpleName(), str, Boolean.valueOf(z6)), new Throwable[0]);
                Iterator it = this.f13130m.iterator();
                while (it.hasNext()) {
                    ((ExecutionListener) it.next()).d(str, z6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean f(String str) {
        boolean contains;
        synchronized (this.f13131n) {
            contains = this.f13129l.contains(str);
        }
        return contains;
    }

    public boolean g(String str) {
        boolean z6;
        synchronized (this.f13131n) {
            try {
                if (!this.f13127j.containsKey(str) && !this.f13126i.containsKey(str)) {
                    z6 = false;
                }
                z6 = true;
            } finally {
            }
        }
        return z6;
    }

    public boolean h(String str) {
        boolean containsKey;
        synchronized (this.f13131n) {
            containsKey = this.f13126i.containsKey(str);
        }
        return containsKey;
    }

    public void i(ExecutionListener executionListener) {
        synchronized (this.f13131n) {
            this.f13130m.remove(executionListener);
        }
    }

    public boolean j(String str) {
        return k(str, null);
    }

    public boolean k(String str, WorkerParameters.a aVar) {
        Throwable th;
        synchronized (this.f13131n) {
            try {
                try {
                    if (g(str)) {
                        try {
                            i.c().a(f13120o, String.format("Work %s is already enqueued for processing", str), new Throwable[0]);
                            return false;
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    }
                    h a7 = new h.c(this.f13122e, this.f13123f, this.f13124g, this, this.f13125h, str).c(this.f13128k).b(aVar).a();
                    ListenableFuture b7 = a7.b();
                    b7.a(new a(this, str, b7), this.f13124g.a());
                    this.f13127j.put(str, a7);
                    this.f13124g.c().execute(a7);
                    i.c().a(f13120o, String.format("%s: processing %s", getClass().getSimpleName(), str), new Throwable[0]);
                    return true;
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                throw th;
            }
        }
    }

    public boolean l(String str) {
        boolean e6;
        synchronized (this.f13131n) {
            try {
                boolean z6 = true;
                i.c().a(f13120o, String.format("Processor cancelling %s", str), new Throwable[0]);
                this.f13129l.add(str);
                h hVar = (h) this.f13126i.remove(str);
                if (hVar == null) {
                    z6 = false;
                }
                if (hVar == null) {
                    hVar = (h) this.f13127j.remove(str);
                }
                e6 = e(str, hVar);
                if (z6) {
                    m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return e6;
    }

    public boolean n(String str) {
        boolean e6;
        synchronized (this.f13131n) {
            i.c().a(f13120o, String.format("Processor stopping foreground work %s", str), new Throwable[0]);
            e6 = e(str, (h) this.f13126i.remove(str));
        }
        return e6;
    }

    public boolean o(String str) {
        boolean e6;
        synchronized (this.f13131n) {
            i.c().a(f13120o, String.format("Processor stopping background work %s", str), new Throwable[0]);
            e6 = e(str, (h) this.f13127j.remove(str));
        }
        return e6;
    }
}
