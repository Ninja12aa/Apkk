package androidx.lifecycle;

import android.os.Handler;
import androidx.lifecycle.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    private final h f3842a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f3843b;

    /* renamed from: c, reason: collision with root package name */
    private a f3844c;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final h f3845b;

        /* renamed from: e, reason: collision with root package name */
        private final e.a f3846e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f3847f;

        public a(h hVar, e.a aVar) {
            s5.h.f(hVar, "registry");
            s5.h.f(aVar, "event");
            this.f3845b = hVar;
            this.f3846e = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f3847f) {
                this.f3845b.h(this.f3846e);
                this.f3847f = true;
            }
        }
    }

    public v(LifecycleOwner lifecycleOwner) {
        s5.h.f(lifecycleOwner, "provider");
        this.f3842a = new h(lifecycleOwner);
        this.f3843b = new Handler();
    }

    private final void f(e.a aVar) {
        a aVar2 = this.f3844c;
        if (aVar2 != null) {
            aVar2.run();
        }
        a aVar3 = new a(this.f3842a, aVar);
        this.f3844c = aVar3;
        Handler handler = this.f3843b;
        s5.h.c(aVar3);
        handler.postAtFrontOfQueue(aVar3);
    }

    public e a() {
        return this.f3842a;
    }

    public void b() {
        f(e.a.ON_START);
    }

    public void c() {
        f(e.a.ON_CREATE);
    }

    public void d() {
        f(e.a.ON_STOP);
        f(e.a.ON_DESTROY);
    }

    public void e() {
        f(e.a.ON_START);
    }
}
