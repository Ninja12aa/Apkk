package androidx.work;

import android.os.Build;
import com.google.android.gms.common.api.Api;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    final Executor f4982a;

    /* renamed from: b, reason: collision with root package name */
    final Executor f4983b;

    /* renamed from: c, reason: collision with root package name */
    final x f4984c;

    /* renamed from: d, reason: collision with root package name */
    final k f4985d;

    /* renamed from: e, reason: collision with root package name */
    final s f4986e;

    /* renamed from: f, reason: collision with root package name */
    final String f4987f;

    /* renamed from: g, reason: collision with root package name */
    final int f4988g;

    /* renamed from: h, reason: collision with root package name */
    final int f4989h;

    /* renamed from: i, reason: collision with root package name */
    final int f4990i;

    /* renamed from: j, reason: collision with root package name */
    final int f4991j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f4992k;

    class a implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        private final AtomicInteger f4993a = new AtomicInteger(0);

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f4994b;

        a(boolean z10) {
            this.f4994b = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, (this.f4994b ? "WM.task-" : "androidx.work-") + this.f4993a.incrementAndGet());
        }
    }

    /* renamed from: androidx.work.b$b, reason: collision with other inner class name */
    public static final class C0085b {

        /* renamed from: a, reason: collision with root package name */
        Executor f4996a;

        /* renamed from: b, reason: collision with root package name */
        x f4997b;

        /* renamed from: c, reason: collision with root package name */
        k f4998c;

        /* renamed from: d, reason: collision with root package name */
        Executor f4999d;

        /* renamed from: e, reason: collision with root package name */
        s f5000e;

        /* renamed from: f, reason: collision with root package name */
        String f5001f;

        /* renamed from: g, reason: collision with root package name */
        int f5002g = 4;

        /* renamed from: h, reason: collision with root package name */
        int f5003h = 0;

        /* renamed from: i, reason: collision with root package name */
        int f5004i = Api.BaseClientBuilder.API_PRIORITY_OTHER;

        /* renamed from: j, reason: collision with root package name */
        int f5005j = 20;

        public b a() {
            return new b(this);
        }
    }

    b(C0085b c0085b) {
        Executor executor = c0085b.f4996a;
        this.f4982a = executor == null ? a(false) : executor;
        Executor executor2 = c0085b.f4999d;
        if (executor2 == null) {
            this.f4992k = true;
            executor2 = a(true);
        } else {
            this.f4992k = false;
        }
        this.f4983b = executor2;
        x xVar = c0085b.f4997b;
        this.f4984c = xVar == null ? x.c() : xVar;
        k kVar = c0085b.f4998c;
        this.f4985d = kVar == null ? k.c() : kVar;
        s sVar = c0085b.f5000e;
        this.f4986e = sVar == null ? new a1.a() : sVar;
        this.f4988g = c0085b.f5002g;
        this.f4989h = c0085b.f5003h;
        this.f4990i = c0085b.f5004i;
        this.f4991j = c0085b.f5005j;
        this.f4987f = c0085b.f5001f;
    }

    private Executor a(boolean z10) {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), b(z10));
    }

    private ThreadFactory b(boolean z10) {
        return new a(z10);
    }

    public String c() {
        return this.f4987f;
    }

    public i d() {
        return null;
    }

    public Executor e() {
        return this.f4982a;
    }

    public k f() {
        return this.f4985d;
    }

    public int g() {
        return this.f4990i;
    }

    public int h() {
        return Build.VERSION.SDK_INT == 23 ? this.f4991j / 2 : this.f4991j;
    }

    public int i() {
        return this.f4989h;
    }

    public int j() {
        return this.f4988g;
    }

    public s k() {
        return this.f4986e;
    }

    public Executor l() {
        return this.f4983b;
    }

    public x m() {
        return this.f4984c;
    }
}
