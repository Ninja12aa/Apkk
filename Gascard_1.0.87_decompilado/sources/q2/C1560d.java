package q2;

import android.os.AsyncTask;
import android.util.Log;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import t2.AbstractC1714j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: q2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1560d {

    /* renamed from: a, reason: collision with root package name */
    public E0.a f12419a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12420b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12421c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f12422d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f12423e = false;

    /* renamed from: f, reason: collision with root package name */
    public Executor f12424f;

    /* renamed from: g, reason: collision with root package name */
    public volatile F0.a f12425g;

    /* renamed from: h, reason: collision with root package name */
    public volatile F0.a f12426h;

    /* renamed from: i, reason: collision with root package name */
    public final Semaphore f12427i;
    public final Set j;

    public C1560d(SignInHubActivity signInHubActivity, Set set) {
        signInHubActivity.getApplicationContext();
        this.f12427i = new Semaphore(0);
        this.j = set;
    }

    public final void a() {
        if (this.f12425g != null) {
            boolean z3 = this.f12420b;
            if (!z3) {
                if (z3) {
                    c();
                } else {
                    this.f12423e = true;
                }
            }
            if (this.f12426h != null) {
                this.f12425g.getClass();
                this.f12425g = null;
                return;
            }
            this.f12425g.getClass();
            F0.a aVar = this.f12425g;
            aVar.f936M.set(true);
            if (aVar.f934H.cancel(false)) {
                this.f12426h = this.f12425g;
            }
            this.f12425g = null;
        }
    }

    public final void b() {
        if (this.f12426h == null && this.f12425g != null) {
            this.f12425g.getClass();
            if (this.f12424f == null) {
                this.f12424f = AsyncTask.THREAD_POOL_EXECUTOR;
            }
            F0.a aVar = this.f12425g;
            Executor executor = this.f12424f;
            if (aVar.f935L != F0.e.PENDING) {
                int i6 = F0.d.f942a[aVar.f935L.ordinal()];
                if (i6 != 1) {
                    if (i6 != 2) {
                        throw new IllegalStateException("We should never reach this state");
                    }
                    throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
                }
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            }
            aVar.f935L = F0.e.RUNNING;
            executor.execute(aVar.f934H);
        }
    }

    public final void c() {
        a();
        this.f12425g = new F0.a(this);
        b();
    }

    public final void d() {
        Iterator it = this.j.iterator();
        if (!it.hasNext()) {
            try {
                this.f12427i.tryAcquire(0, 5L, TimeUnit.SECONDS);
                return;
            } catch (InterruptedException e5) {
                Log.i("GACSignInLoader", "Unexpected InterruptedException", e5);
                Thread.currentThread().interrupt();
                return;
            }
        }
        ((AbstractC1714j) it.next()).getClass();
        throw new UnsupportedOperationException();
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
