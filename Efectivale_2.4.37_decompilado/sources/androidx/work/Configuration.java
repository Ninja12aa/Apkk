package androidx.work;

import android.os.Build;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class Configuration {

    /* renamed from: a, reason: collision with root package name */
    final Executor f4903a;

    /* renamed from: b, reason: collision with root package name */
    final Executor f4904b;

    /* renamed from: c, reason: collision with root package name */
    final r f4905c;

    /* renamed from: d, reason: collision with root package name */
    final h f4906d;

    /* renamed from: e, reason: collision with root package name */
    final RunnableScheduler f4907e;

    /* renamed from: f, reason: collision with root package name */
    final InitializationExceptionHandler f4908f;

    /* renamed from: g, reason: collision with root package name */
    final String f4909g;

    /* renamed from: h, reason: collision with root package name */
    final int f4910h;

    /* renamed from: i, reason: collision with root package name */
    final int f4911i;

    /* renamed from: j, reason: collision with root package name */
    final int f4912j;

    /* renamed from: k, reason: collision with root package name */
    final int f4913k;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f4914l;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface Provider {
        Configuration a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements ThreadFactory {

        /* renamed from: b, reason: collision with root package name */
        private final AtomicInteger f4915b = new AtomicInteger(0);

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f4916e;

        a(boolean z6) {
            this.f4916e = z6;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            String str;
            if (this.f4916e) {
                str = "WM.task-";
            } else {
                str = "androidx.work-";
            }
            return new Thread(runnable, str + this.f4915b.incrementAndGet());
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        Executor f4918a;

        /* renamed from: b, reason: collision with root package name */
        r f4919b;

        /* renamed from: c, reason: collision with root package name */
        h f4920c;

        /* renamed from: d, reason: collision with root package name */
        Executor f4921d;

        /* renamed from: e, reason: collision with root package name */
        RunnableScheduler f4922e;

        /* renamed from: f, reason: collision with root package name */
        InitializationExceptionHandler f4923f;

        /* renamed from: g, reason: collision with root package name */
        String f4924g;

        /* renamed from: h, reason: collision with root package name */
        int f4925h = 4;

        /* renamed from: i, reason: collision with root package name */
        int f4926i = 0;

        /* renamed from: j, reason: collision with root package name */
        int f4927j = Integer.MAX_VALUE;

        /* renamed from: k, reason: collision with root package name */
        int f4928k = 20;

        public Configuration a() {
            return new Configuration(this);
        }
    }

    Configuration(b bVar) {
        Executor executor = bVar.f4918a;
        if (executor == null) {
            this.f4903a = a(false);
        } else {
            this.f4903a = executor;
        }
        Executor executor2 = bVar.f4921d;
        if (executor2 == null) {
            this.f4914l = true;
            this.f4904b = a(true);
        } else {
            this.f4914l = false;
            this.f4904b = executor2;
        }
        r rVar = bVar.f4919b;
        if (rVar == null) {
            this.f4905c = r.c();
        } else {
            this.f4905c = rVar;
        }
        h hVar = bVar.f4920c;
        if (hVar == null) {
            this.f4906d = h.c();
        } else {
            this.f4906d = hVar;
        }
        RunnableScheduler runnableScheduler = bVar.f4922e;
        if (runnableScheduler == null) {
            this.f4907e = new k0.a();
        } else {
            this.f4907e = runnableScheduler;
        }
        this.f4910h = bVar.f4925h;
        this.f4911i = bVar.f4926i;
        this.f4912j = bVar.f4927j;
        this.f4913k = bVar.f4928k;
        this.f4908f = bVar.f4923f;
        this.f4909g = bVar.f4924g;
    }

    private Executor a(boolean z6) {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), b(z6));
    }

    private ThreadFactory b(boolean z6) {
        return new a(z6);
    }

    public String c() {
        return this.f4909g;
    }

    public InitializationExceptionHandler d() {
        return this.f4908f;
    }

    public Executor e() {
        return this.f4903a;
    }

    public h f() {
        return this.f4906d;
    }

    public int g() {
        return this.f4912j;
    }

    public int h() {
        if (Build.VERSION.SDK_INT == 23) {
            return this.f4913k / 2;
        }
        return this.f4913k;
    }

    public int i() {
        return this.f4911i;
    }

    public int j() {
        return this.f4910h;
    }

    public RunnableScheduler k() {
        return this.f4907e;
    }

    public Executor l() {
        return this.f4904b;
    }

    public r m() {
        return this.f4905c;
    }
}
