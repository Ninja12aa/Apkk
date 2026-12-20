package a1;

import a1.k;
import android.content.Context;
import android.os.PowerManager;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.l;
import com.google.common.util.concurrent.ListenableFuture;
import i1.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* loaded from: classes.dex */
public class d implements b, g1.a {

    /* renamed from: l, reason: collision with root package name */
    private static final String f353l = l.f("Processor");

    /* renamed from: b, reason: collision with root package name */
    private Context f355b;

    /* renamed from: c, reason: collision with root package name */
    private androidx.work.b f356c;

    /* renamed from: d, reason: collision with root package name */
    private j1.a f357d;

    /* renamed from: e, reason: collision with root package name */
    private WorkDatabase f358e;

    /* renamed from: h, reason: collision with root package name */
    private List f361h;

    /* renamed from: g, reason: collision with root package name */
    private Map f360g = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    private Map f359f = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    private Set f362i = new HashSet();

    /* renamed from: j, reason: collision with root package name */
    private final List f363j = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    private PowerManager.WakeLock f354a = null;

    /* renamed from: k, reason: collision with root package name */
    private final Object f364k = new Object();

    private static class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private b f365a;

        /* renamed from: b, reason: collision with root package name */
        private String f366b;

        /* renamed from: c, reason: collision with root package name */
        private ListenableFuture f367c;

        a(b bVar, String str, ListenableFuture listenableFuture) {
            this.f365a = bVar;
            this.f366b = str;
            this.f367c = listenableFuture;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            try {
                z10 = ((Boolean) this.f367c.get()).booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                z10 = true;
            }
            this.f365a.c(this.f366b, z10);
        }
    }

    public d(Context context, androidx.work.b bVar, j1.a aVar, WorkDatabase workDatabase, List list) {
        this.f355b = context;
        this.f356c = bVar;
        this.f357d = aVar;
        this.f358e = workDatabase;
        this.f361h = list;
    }

    private static boolean e(String str, k kVar) {
        if (kVar == null) {
            l.c().a(f353l, String.format("WorkerWrapper could not be found for %s", str), new Throwable[0]);
            return false;
        }
        kVar.d();
        l.c().a(f353l, String.format("WorkerWrapper interrupted for %s", str), new Throwable[0]);
        return true;
    }

    private void m() {
        synchronized (this.f364k) {
            try {
                if (!(!this.f359f.isEmpty())) {
                    try {
                        this.f355b.startService(androidx.work.impl.foreground.a.e(this.f355b));
                    } catch (Throwable th) {
                        l.c().b(f353l, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.f354a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f354a = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // g1.a
    public void a(String str, androidx.work.g gVar) {
        synchronized (this.f364k) {
            try {
                l.c().d(f353l, String.format("Moving WorkSpec (%s) to the foreground", str), new Throwable[0]);
                k kVar = (k) this.f360g.remove(str);
                if (kVar != null) {
                    if (this.f354a == null) {
                        PowerManager.WakeLock b10 = n.b(this.f355b, "ProcessorForegroundLck");
                        this.f354a = b10;
                        b10.acquire();
                    }
                    this.f359f.put(str, kVar);
                    androidx.core.content.a.startForegroundService(this.f355b, androidx.work.impl.foreground.a.d(this.f355b, str, gVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // g1.a
    public void b(String str) {
        synchronized (this.f364k) {
            this.f359f.remove(str);
            m();
        }
    }

    @Override // a1.b
    public void c(String str, boolean z10) {
        synchronized (this.f364k) {
            try {
                this.f360g.remove(str);
                l.c().a(f353l, String.format("%s %s executed; reschedule = %s", getClass().getSimpleName(), str, Boolean.valueOf(z10)), new Throwable[0]);
                Iterator it = this.f363j.iterator();
                while (it.hasNext()) {
                    ((b) it.next()).c(str, z10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(b bVar) {
        synchronized (this.f364k) {
            this.f363j.add(bVar);
        }
    }

    public boolean f(String str) {
        boolean contains;
        synchronized (this.f364k) {
            contains = this.f362i.contains(str);
        }
        return contains;
    }

    public boolean g(String str) {
        boolean z10;
        synchronized (this.f364k) {
            try {
                z10 = this.f360g.containsKey(str) || this.f359f.containsKey(str);
            } finally {
            }
        }
        return z10;
    }

    public boolean h(String str) {
        boolean containsKey;
        synchronized (this.f364k) {
            containsKey = this.f359f.containsKey(str);
        }
        return containsKey;
    }

    public void i(b bVar) {
        synchronized (this.f364k) {
            this.f363j.remove(bVar);
        }
    }

    public boolean j(String str) {
        return k(str, null);
    }

    public boolean k(String str, WorkerParameters.a aVar) {
        synchronized (this.f364k) {
            try {
                if (g(str)) {
                    l.c().a(f353l, String.format("Work %s is already enqueued for processing", str), new Throwable[0]);
                    return false;
                }
                k a10 = new k.c(this.f355b, this.f356c, this.f357d, this, this.f358e, str).c(this.f361h).b(aVar).a();
                ListenableFuture b10 = a10.b();
                b10.addListener(new a(this, str, b10), this.f357d.a());
                this.f360g.put(str, a10);
                this.f357d.c().execute(a10);
                l.c().a(f353l, String.format("%s: processing %s", getClass().getSimpleName(), str), new Throwable[0]);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean l(String str) {
        boolean e10;
        synchronized (this.f364k) {
            try {
                boolean z10 = true;
                l.c().a(f353l, String.format("Processor cancelling %s", str), new Throwable[0]);
                this.f362i.add(str);
                k kVar = (k) this.f359f.remove(str);
                if (kVar == null) {
                    z10 = false;
                }
                if (kVar == null) {
                    kVar = (k) this.f360g.remove(str);
                }
                e10 = e(str, kVar);
                if (z10) {
                    m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return e10;
    }

    public boolean n(String str) {
        boolean e10;
        synchronized (this.f364k) {
            l.c().a(f353l, String.format("Processor stopping foreground work %s", str), new Throwable[0]);
            e10 = e(str, (k) this.f359f.remove(str));
        }
        return e10;
    }

    public boolean o(String str) {
        boolean e10;
        synchronized (this.f364k) {
            l.c().a(f353l, String.format("Processor stopping background work %s", str), new Throwable[0]);
            e10 = e(str, (k) this.f360g.remove(str));
        }
        return e10;
    }
}
