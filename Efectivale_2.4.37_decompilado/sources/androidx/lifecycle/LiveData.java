package androidx.lifecycle;

import androidx.lifecycle.e;
import h.b;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class LiveData {

    /* renamed from: k, reason: collision with root package name */
    static final Object f3730k = new Object();

    /* renamed from: a, reason: collision with root package name */
    final Object f3731a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private h.b f3732b = new h.b();

    /* renamed from: c, reason: collision with root package name */
    int f3733c = 0;

    /* renamed from: d, reason: collision with root package name */
    private boolean f3734d;

    /* renamed from: e, reason: collision with root package name */
    private volatile Object f3735e;

    /* renamed from: f, reason: collision with root package name */
    volatile Object f3736f;

    /* renamed from: g, reason: collision with root package name */
    private int f3737g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f3738h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f3739i;

    /* renamed from: j, reason: collision with root package name */
    private final Runnable f3740j;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class LifecycleBoundObserver extends androidx.lifecycle.LiveData.c implements LifecycleEventObserver {

        /* renamed from: h, reason: collision with root package name */
        final LifecycleOwner f3741h;

        LifecycleBoundObserver(LifecycleOwner lifecycleOwner, Observer observer) {
            super(observer);
            this.f3741h = lifecycleOwner;
        }

        @Override // androidx.lifecycle.LifecycleEventObserver
        public void c(LifecycleOwner lifecycleOwner, e.a aVar) {
            e.b b7 = this.f3741h.getLifecycle().b();
            if (b7 == e.b.DESTROYED) {
                LiveData.this.j(this.f3745b);
                return;
            }
            e.b bVar = null;
            while (bVar != b7) {
                e(h());
                bVar = b7;
                b7 = this.f3741h.getLifecycle().b();
            }
        }

        void f() {
            this.f3741h.getLifecycle().c(this);
        }

        boolean g(LifecycleOwner lifecycleOwner) {
            if (this.f3741h == lifecycleOwner) {
                return true;
            }
            return false;
        }

        boolean h() {
            return this.f3741h.getLifecycle().b().b(e.b.STARTED);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f3731a) {
                obj = LiveData.this.f3736f;
                LiveData.this.f3736f = LiveData.f3730k;
            }
            LiveData.this.k(obj);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class b extends c {
        b(Observer observer) {
            super(observer);
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean h() {
            return true;
        }
    }

    public LiveData() {
        Object obj = f3730k;
        this.f3736f = obj;
        this.f3740j = new a();
        this.f3735e = obj;
        this.f3737g = -1;
    }

    static void a(String str) {
        if (g.c.g().b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void c(c cVar) {
        if (cVar.f3746e) {
            if (!cVar.h()) {
                cVar.e(false);
                return;
            }
            int i6 = cVar.f3747f;
            int i7 = this.f3737g;
            if (i6 >= i7) {
                return;
            }
            cVar.f3747f = i7;
            cVar.f3745b.a(this.f3735e);
        }
    }

    void b(int i6) {
        boolean z6;
        boolean z7;
        int i7 = this.f3733c;
        this.f3733c = i6 + i7;
        if (this.f3734d) {
            return;
        }
        this.f3734d = true;
        while (true) {
            try {
                int i8 = this.f3733c;
                if (i7 != i8) {
                    if (i7 == 0 && i8 > 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (i7 > 0 && i8 == 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z6) {
                        g();
                    } else if (z7) {
                        h();
                    }
                    i7 = i8;
                } else {
                    this.f3734d = false;
                    return;
                }
            } catch (Throwable th) {
                this.f3734d = false;
                throw th;
            }
        }
    }

    void d(c cVar) {
        if (this.f3738h) {
            this.f3739i = true;
            return;
        }
        this.f3738h = true;
        do {
            this.f3739i = false;
            if (cVar != null) {
                c(cVar);
                cVar = null;
            } else {
                b.d c7 = this.f3732b.c();
                while (c7.hasNext()) {
                    c((c) ((Map.Entry) c7.next()).getValue());
                    if (this.f3739i) {
                        break;
                    }
                }
            }
        } while (this.f3739i);
        this.f3738h = false;
    }

    public void e(LifecycleOwner lifecycleOwner, Observer observer) {
        a("observe");
        if (lifecycleOwner.getLifecycle().b() != e.b.DESTROYED) {
            LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(lifecycleOwner, observer);
            c cVar = (c) this.f3732b.f(observer, lifecycleBoundObserver);
            if (cVar != null && !cVar.g(lifecycleOwner)) {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            }
            if (cVar != null) {
                return;
            }
            lifecycleOwner.getLifecycle().a(lifecycleBoundObserver);
        }
    }

    public void f(Observer observer) {
        a("observeForever");
        b bVar = new b(observer);
        c cVar = (c) this.f3732b.f(observer, bVar);
        if (!(cVar instanceof LifecycleBoundObserver)) {
            if (cVar != null) {
                return;
            }
            bVar.e(true);
            return;
        }
        throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void i(Object obj) {
        boolean z6;
        synchronized (this.f3731a) {
            if (this.f3736f == f3730k) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.f3736f = obj;
        }
        if (!z6) {
            return;
        }
        g.c.g().c(this.f3740j);
    }

    public void j(Observer observer) {
        a("removeObserver");
        c cVar = (c) this.f3732b.g(observer);
        if (cVar == null) {
            return;
        }
        cVar.f();
        cVar.e(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void k(Object obj) {
        a("setValue");
        this.f3737g++;
        this.f3735e = obj;
        d(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public abstract class c {

        /* renamed from: b, reason: collision with root package name */
        final Observer f3745b;

        /* renamed from: e, reason: collision with root package name */
        boolean f3746e;

        /* renamed from: f, reason: collision with root package name */
        int f3747f = -1;

        c(Observer observer) {
            this.f3745b = observer;
        }

        void e(boolean z6) {
            int i6;
            if (z6 != this.f3746e) {
                this.f3746e = z6;
                LiveData liveData = LiveData.this;
                if (z6) {
                    i6 = 1;
                } else {
                    i6 = -1;
                }
                liveData.b(i6);
                if (this.f3746e) {
                    LiveData.this.d(this);
                }
            }
        }

        boolean g(LifecycleOwner lifecycleOwner) {
            return false;
        }

        abstract boolean h();

        void f() {
        }
    }

    protected void g() {
    }

    protected void h() {
    }
}
