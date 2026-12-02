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

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c implements ExecutionListener, ForegroundProcessor {

    /* renamed from: o, reason: collision with root package name */
    private static final String f13123o = i.f("Processor");

    /* renamed from: e, reason: collision with root package name */
    private Context f13125e;

    /* renamed from: f, reason: collision with root package name */
    private Configuration f13126f;

    /* renamed from: g, reason: collision with root package name */
    private TaskExecutor f13127g;

    /* renamed from: h, reason: collision with root package name */
    private WorkDatabase f13128h;

    /* renamed from: k, reason: collision with root package name */
    private List f13131k;

    /* renamed from: j, reason: collision with root package name */
    private Map f13130j = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    private Map f13129i = new HashMap();

    /* renamed from: l, reason: collision with root package name */
    private Set f13132l = new HashSet();

    /* renamed from: m, reason: collision with root package name */
    private final List f13133m = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private PowerManager.WakeLock f13124b = null;

    /* renamed from: n, reason: collision with root package name */
    private final Object f13134n = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private ExecutionListener f13135b;

        /* renamed from: e, reason: collision with root package name */
        private String f13136e;

        /* renamed from: f, reason: collision with root package name */
        private ListenableFuture f13137f;

        a(ExecutionListener executionListener, String str, ListenableFuture listenableFuture) {
            this.f13135b = executionListener;
            this.f13136e = str;
            this.f13137f = listenableFuture;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            boolean z6;
            try {
                z6 = ((Boolean) this.f13137f.get()).booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                z6 = true;
            }
            this.f13135b.d(this.f13136e, z6);
        }
    }

    public c(Context context, Configuration configuration, TaskExecutor taskExecutor, WorkDatabase workDatabase, List list) {
        this.f13125e = context;
        this.f13126f = configuration;
        this.f13127g = taskExecutor;
        this.f13128h = workDatabase;
        this.f13131k = list;
    }

    private static boolean e(String str, h hVar) {
        if (hVar != null) {
            hVar.d();
            i.c().a(f13123o, String.format("WorkerWrapper interrupted for %s", str), new Throwable[0]);
            return true;
        }
        i.c().a(f13123o, String.format("WorkerWrapper could not be found for %s", str), new Throwable[0]);
        return false;
    }

    private void m() {
        synchronized (this.f13134n) {
            try {
                if (this.f13129i.isEmpty()) {
                    try {
                        this.f13125e.startService(SystemForegroundDispatcher.e(this.f13125e));
                    } catch (Throwable th) {
                        i.c().b(f13123o, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.f13124b;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f13124b = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.work.impl.foreground.ForegroundProcessor
    public void a(String str, androidx.work.f fVar) {
        synchronized (this.f13134n) {
            try {
                i.c().d(f13123o, String.format("Moving WorkSpec (%s) to the foreground", str), new Throwable[0]);
                h hVar = (h) this.f13130j.remove(str);
                if (hVar != null) {
                    if (this.f13124b == null) {
                        PowerManager.WakeLock b7 = k.b(this.f13125e, "ProcessorForegroundLck");
                        this.f13124b = b7;
                        b7.acquire();
                    }
                    this.f13129i.put(str, hVar);
                    ContextCompat.l(this.f13125e, SystemForegroundDispatcher.c(this.f13125e, str, fVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.foreground.ForegroundProcessor
    public void b(String str) {
        synchronized (this.f13134n) {
            this.f13129i.remove(str);
            m();
        }
    }

    public void c(ExecutionListener executionListener) {
        synchronized (this.f13134n) {
            this.f13133m.add(executionListener);
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    public void d(String str, boolean z6) {
        synchronized (this.f13134n) {
            try {
                this.f13130j.remove(str);
                i.c().a(f13123o, String.format("%s %s executed; reschedule = %s", getClass().getSimpleName(), str, Boolean.valueOf(z6)), new Throwable[0]);
                Iterator it = this.f13133m.iterator();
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
        synchronized (this.f13134n) {
            contains = this.f13132l.contains(str);
        }
        return contains;
    }

    public boolean g(String str) {
        boolean z6;
        synchronized (this.f13134n) {
            try {
                if (!this.f13130j.containsKey(str) && !this.f13129i.containsKey(str)) {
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
        synchronized (this.f13134n) {
            containsKey = this.f13129i.containsKey(str);
        }
        return containsKey;
    }

    public void i(ExecutionListener executionListener) {
        synchronized (this.f13134n) {
            this.f13133m.remove(executionListener);
        }
    }

    public boolean j(String str) {
        return k(str, null);
    }

    public boolean k(String str, WorkerParameters.a aVar) {
        Throwable th;
        synchronized (this.f13134n) {
            try {
                try {
                    if (g(str)) {
                        try {
                            i.c().a(f13123o, String.format("Work %s is already enqueued for processing", str), new Throwable[0]);
                            return false;
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    }
                    h a7 = new h.c(this.f13125e, this.f13126f, this.f13127g, this, this.f13128h, str).c(this.f13131k).b(aVar).a();
                    ListenableFuture b7 = a7.b();
                    b7.a(new a(this, str, b7), this.f13127g.a());
                    this.f13130j.put(str, a7);
                    this.f13127g.c().execute(a7);
                    i.c().a(f13123o, String.format("%s: processing %s", getClass().getSimpleName(), str), new Throwable[0]);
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
        synchronized (this.f13134n) {
            try {
                boolean z6 = true;
                i.c().a(f13123o, String.format("Processor cancelling %s", str), new Throwable[0]);
                this.f13132l.add(str);
                h hVar = (h) this.f13129i.remove(str);
                if (hVar == null) {
                    z6 = false;
                }
                if (hVar == null) {
                    hVar = (h) this.f13130j.remove(str);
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
        synchronized (this.f13134n) {
            i.c().a(f13123o, String.format("Processor stopping foreground work %s", str), new Throwable[0]);
            e6 = e(str, (h) this.f13129i.remove(str));
        }
        return e6;
    }

    public boolean o(String str) {
        boolean e6;
        synchronized (this.f13134n) {
            i.c().a(f13123o, String.format("Processor stopping background work %s", str), new Throwable[0]);
            e6 = e(str, (h) this.f13130j.remove(str));
        }
        return e6;
    }
}
