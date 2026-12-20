package N1;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: Processor.java */
/* JADX INFO: loaded from: classes.dex */
public class q implements InterfaceC0917e, U1.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f4941m = androidx.work.l.g("Processor");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f4943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.work.b f4944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final X1.a f4945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WorkDatabase f4946e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List<s> f4950i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f4948g = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f4947f = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashSet f4951j = new HashSet();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f4952k = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PowerManager.WakeLock f4942a = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f4953l = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f4949h = new HashMap();

    /* JADX INFO: compiled from: Processor.java */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final InterfaceC0917e f4954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final V1.k f4955b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public final ListenableFuture<Boolean> f4956c;

        public a(@NonNull InterfaceC0917e interfaceC0917e, @NonNull V1.k kVar, @NonNull ListenableFuture<Boolean> listenableFuture) {
            this.f4954a = interfaceC0917e;
            this.f4955b = kVar;
            this.f4956c = listenableFuture;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean zBooleanValue;
            try {
                zBooleanValue = this.f4956c.get().booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                zBooleanValue = true;
            }
            this.f4954a.b(this.f4955b, zBooleanValue);
        }
    }

    public q(@NonNull Context context, @NonNull androidx.work.b bVar, @NonNull X1.a aVar, @NonNull WorkDatabase workDatabase, @NonNull List<s> list) {
        this.f4943b = context;
        this.f4944c = bVar;
        this.f4945d = aVar;
        this.f4946e = workDatabase;
        this.f4950i = list;
    }

    public static boolean c(G g10, @NonNull String str) {
        if (g10 == null) {
            androidx.work.l.e().a(f4941m, "WorkerWrapper could not be found for " + str);
            return false;
        }
        g10.f4914r = true;
        g10.h();
        g10.f4913q.cancel(true);
        if (g10.f4902f == null || !(g10.f4913q.f16131a instanceof androidx.work.impl.utils.futures.a.c)) {
            androidx.work.l.e().a(G.f4896s, "WorkSpec " + g10.f4901e + " is already done. Not interrupting.");
        } else {
            g10.f4902f.stop();
        }
        androidx.work.l.e().a(f4941m, "WorkerWrapper interrupted for " + str);
        return true;
    }

    public final void a(@NonNull InterfaceC0917e interfaceC0917e) {
        synchronized (this.f4953l) {
            this.f4952k.add(interfaceC0917e);
        }
    }

    @Override // N1.InterfaceC0917e
    public final void b(@NonNull V1.k kVar, boolean z10) {
        synchronized (this.f4953l) {
            try {
                G g10 = (G) this.f4948g.get(kVar.f8436a);
                if (g10 != null && kVar.equals(V1.u.a(g10.f4901e))) {
                    this.f4948g.remove(kVar.f8436a);
                }
                androidx.work.l.e().a(f4941m, getClass().getSimpleName() + " " + kVar.f8436a + " executed; reschedule = " + z10);
                Iterator it = this.f4952k.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0917e) it.next()).b(kVar, z10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d(@NonNull String str) {
        boolean z10;
        synchronized (this.f4953l) {
            try {
                z10 = this.f4948g.containsKey(str) || this.f4947f.containsKey(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public final void e(@NonNull InterfaceC0917e interfaceC0917e) {
        synchronized (this.f4953l) {
            this.f4952k.remove(interfaceC0917e);
        }
    }

    public final void f(@NonNull V1.k kVar) {
        ((X1.b) this.f4945d).f9329c.execute(new A3.c(8, this, kVar));
    }

    public final void g(@NonNull String str, @NonNull androidx.work.e eVar) {
        synchronized (this.f4953l) {
            try {
                androidx.work.l.e().f(f4941m, "Moving WorkSpec (" + str + ") to the foreground");
                G g10 = (G) this.f4948g.remove(str);
                if (g10 != null) {
                    if (this.f4942a == null) {
                        PowerManager.WakeLock wakeLockA = W1.s.a(this.f4943b, "ProcessorForegroundLck");
                        this.f4942a = wakeLockA;
                        wakeLockA.acquire();
                    }
                    this.f4947f.put(str, g10);
                    r0.a.d.b(this.f4943b, U1.c.c(this.f4943b, V1.u.a(g10.f4901e), eVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean h(@NonNull u uVar, WorkerParameters.a aVar) {
        V1.k kVar = uVar.f4959a;
        final String str = kVar.f8436a;
        final ArrayList arrayList = new ArrayList();
        V1.r rVar = (V1.r) this.f4946e.n(new Callable() { // from class: N1.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                WorkDatabase workDatabase = this.f4938a.f4946e;
                V1.w wVarW = workDatabase.w();
                String str2 = str;
                arrayList.addAll(wVarW.a(str2));
                return workDatabase.v().q(str2);
            }
        });
        if (rVar == null) {
            androidx.work.l.e().h(f4941m, "Didn't find WorkSpec for id " + kVar);
            f(kVar);
            return false;
        }
        synchronized (this.f4953l) {
            try {
                if (d(str)) {
                    Set set = (Set) this.f4949h.get(str);
                    if (((u) set.iterator().next()).f4959a.f8437b == kVar.f8437b) {
                        set.add(uVar);
                        androidx.work.l.e().a(f4941m, "Work " + kVar + " is already enqueued for processing");
                    } else {
                        f(kVar);
                    }
                    return false;
                }
                if (rVar.f8468t != kVar.f8437b) {
                    f(kVar);
                    return false;
                }
                G.a aVar2 = new G.a(this.f4943b, this.f4944c, this.f4945d, this, this.f4946e, rVar, arrayList);
                aVar2.f4921g = this.f4950i;
                if (aVar != null) {
                    aVar2.f4923i = aVar;
                }
                G g10 = new G(aVar2);
                androidx.work.impl.utils.futures.b<Boolean> bVar = g10.f4912p;
                bVar.c(new a(this, uVar.f4959a, bVar), ((X1.b) this.f4945d).f9329c);
                this.f4948g.put(str, g10);
                HashSet hashSet = new HashSet();
                hashSet.add(uVar);
                this.f4949h.put(str, hashSet);
                ((X1.b) this.f4945d).f9327a.execute(g10);
                androidx.work.l.e().a(f4941m, getClass().getSimpleName() + ": processing " + kVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i() {
        synchronized (this.f4953l) {
            try {
                if (this.f4947f.isEmpty()) {
                    Context context = this.f4943b;
                    String str = U1.c.f8266j;
                    Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                    intent.setAction("ACTION_STOP_FOREGROUND");
                    try {
                        this.f4943b.startService(intent);
                    } catch (Throwable th) {
                        androidx.work.l.e().d(f4941m, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.f4942a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f4942a = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
