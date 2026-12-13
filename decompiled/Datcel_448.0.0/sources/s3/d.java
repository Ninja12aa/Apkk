package s3;

import android.os.AsyncTask;
import android.util.Log;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.common.api.o;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import q0.C1151a;
import r0.RunnableC1183a;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public C1151a f16001a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f16002b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f16003c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f16004d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f16005e = false;

    /* renamed from: f, reason: collision with root package name */
    public Executor f16006f;

    /* renamed from: g, reason: collision with root package name */
    public volatile RunnableC1183a f16007g;

    /* renamed from: h, reason: collision with root package name */
    public volatile RunnableC1183a f16008h;

    /* renamed from: i, reason: collision with root package name */
    public final Semaphore f16009i;

    /* renamed from: j, reason: collision with root package name */
    public final Set f16010j;

    public d(SignInHubActivity signInHubActivity, Set set) {
        signInHubActivity.getApplicationContext();
        this.f16009i = new Semaphore(0);
        this.f16010j = set;
    }

    public final void a() {
        if (this.f16007g != null) {
            boolean z8 = this.f16002b;
            if (!z8) {
                if (z8) {
                    c();
                } else {
                    this.f16005e = true;
                }
            }
            if (this.f16008h != null) {
                this.f16007g.getClass();
                this.f16007g = null;
                return;
            }
            this.f16007g.getClass();
            RunnableC1183a runnableC1183a = this.f16007g;
            runnableC1183a.f15659c.set(true);
            if (runnableC1183a.f15657a.cancel(false)) {
                this.f16008h = this.f16007g;
            }
            this.f16007g = null;
        }
    }

    public final void b() {
        if (this.f16008h != null || this.f16007g == null) {
            return;
        }
        this.f16007g.getClass();
        if (this.f16006f == null) {
            this.f16006f = AsyncTask.THREAD_POOL_EXECUTOR;
        }
        RunnableC1183a runnableC1183a = this.f16007g;
        Executor executor = this.f16006f;
        if (runnableC1183a.f15658b == 1) {
            runnableC1183a.f15658b = 2;
            executor.execute(runnableC1183a.f15657a);
            return;
        }
        int d4 = B.j.d(runnableC1183a.f15658b);
        if (d4 == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (d4 == 2) {
            throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
        throw new IllegalStateException("We should never reach this state");
    }

    public final void c() {
        a();
        this.f16007g = new RunnableC1183a(this);
        b();
    }

    public final void d() {
        Iterator it = this.f16010j.iterator();
        if (it.hasNext()) {
            ((o) it.next()).getClass();
            throw new UnsupportedOperationException();
        }
        try {
            this.f16009i.tryAcquire(0, 5L, TimeUnit.SECONDS);
        } catch (InterruptedException e9) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e9);
            Thread.currentThread().interrupt();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        Class<?> cls = getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append(" id=0}");
        return sb.toString();
    }
}
