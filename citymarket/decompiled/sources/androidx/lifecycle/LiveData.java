package androidx.lifecycle;

import androidx.lifecycle.i;
import java.util.Map;
import l.b;

/* loaded from: classes.dex */
public abstract class LiveData {

    /* renamed from: k, reason: collision with root package name */
    static final Object f3825k = new Object();

    /* renamed from: a, reason: collision with root package name */
    final Object f3826a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private l.b f3827b = new l.b();

    /* renamed from: c, reason: collision with root package name */
    int f3828c = 0;

    /* renamed from: d, reason: collision with root package name */
    private boolean f3829d;

    /* renamed from: e, reason: collision with root package name */
    private volatile Object f3830e;

    /* renamed from: f, reason: collision with root package name */
    volatile Object f3831f;

    /* renamed from: g, reason: collision with root package name */
    private int f3832g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f3833h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f3834i;

    /* renamed from: j, reason: collision with root package name */
    private final Runnable f3835j;

    class LifecycleBoundObserver extends androidx.lifecycle.LiveData.c implements m {

        /* renamed from: e, reason: collision with root package name */
        final o f3836e;

        LifecycleBoundObserver(o oVar, u uVar) {
            super(uVar);
            this.f3836e = oVar;
        }

        @Override // androidx.lifecycle.m
        public void c(o oVar, i.a aVar) {
            i.b b10 = this.f3836e.getLifecycle().b();
            if (b10 == i.b.DESTROYED) {
                LiveData.this.m(this.f3840a);
                return;
            }
            i.b bVar = null;
            while (bVar != b10) {
                h(k());
                bVar = b10;
                b10 = this.f3836e.getLifecycle().b();
            }
        }

        void i() {
            this.f3836e.getLifecycle().c(this);
        }

        boolean j(o oVar) {
            return this.f3836e == oVar;
        }

        boolean k() {
            return this.f3836e.getLifecycle().b().b(i.b.STARTED);
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f3826a) {
                obj = LiveData.this.f3831f;
                LiveData.this.f3831f = LiveData.f3825k;
            }
            LiveData.this.n(obj);
        }
    }

    private class b extends c {
        b(u uVar) {
            super(uVar);
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean k() {
            return true;
        }
    }

    private abstract class c {

        /* renamed from: a, reason: collision with root package name */
        final u f3840a;

        /* renamed from: b, reason: collision with root package name */
        boolean f3841b;

        /* renamed from: c, reason: collision with root package name */
        int f3842c = -1;

        c(u uVar) {
            this.f3840a = uVar;
        }

        void h(boolean z10) {
            if (z10 == this.f3841b) {
                return;
            }
            this.f3841b = z10;
            LiveData.this.c(z10 ? 1 : -1);
            if (this.f3841b) {
                LiveData.this.e(this);
            }
        }

        void i() {
        }

        boolean j(o oVar) {
            return false;
        }

        abstract boolean k();
    }

    public LiveData() {
        Object obj = f3825k;
        this.f3831f = obj;
        this.f3835j = new a();
        this.f3830e = obj;
        this.f3832g = -1;
    }

    static void b(String str) {
        if (k.c.g().b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void d(c cVar) {
        if (cVar.f3841b) {
            if (!cVar.k()) {
                cVar.h(false);
                return;
            }
            int i10 = cVar.f3842c;
            int i11 = this.f3832g;
            if (i10 >= i11) {
                return;
            }
            cVar.f3842c = i11;
            cVar.f3840a.onChanged(this.f3830e);
        }
    }

    void c(int i10) {
        int i11 = this.f3828c;
        this.f3828c = i10 + i11;
        if (this.f3829d) {
            return;
        }
        this.f3829d = true;
        while (true) {
            try {
                int i12 = this.f3828c;
                if (i11 == i12) {
                    this.f3829d = false;
                    return;
                }
                boolean z10 = i11 == 0 && i12 > 0;
                boolean z11 = i11 > 0 && i12 == 0;
                if (z10) {
                    j();
                } else if (z11) {
                    k();
                }
                i11 = i12;
            } catch (Throwable th) {
                this.f3829d = false;
                throw th;
            }
        }
    }

    void e(c cVar) {
        if (this.f3833h) {
            this.f3834i = true;
            return;
        }
        this.f3833h = true;
        do {
            this.f3834i = false;
            if (cVar != null) {
                d(cVar);
                cVar = null;
            } else {
                b.d o10 = this.f3827b.o();
                while (o10.hasNext()) {
                    d((c) ((Map.Entry) o10.next()).getValue());
                    if (this.f3834i) {
                        break;
                    }
                }
            }
        } while (this.f3834i);
        this.f3833h = false;
    }

    public Object f() {
        Object obj = this.f3830e;
        if (obj != f3825k) {
            return obj;
        }
        return null;
    }

    public boolean g() {
        return this.f3828c > 0;
    }

    public void h(o oVar, u uVar) {
        b("observe");
        if (oVar.getLifecycle().b() == i.b.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(oVar, uVar);
        c cVar = (c) this.f3827b.t(uVar, lifecycleBoundObserver);
        if (cVar != null && !cVar.j(oVar)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (cVar != null) {
            return;
        }
        oVar.getLifecycle().a(lifecycleBoundObserver);
    }

    public void i(u uVar) {
        b("observeForever");
        b bVar = new b(uVar);
        c cVar = (c) this.f3827b.t(uVar, bVar);
        if (cVar instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (cVar != null) {
            return;
        }
        bVar.h(true);
    }

    protected void j() {
    }

    protected void k() {
    }

    protected void l(Object obj) {
        boolean z10;
        synchronized (this.f3826a) {
            z10 = this.f3831f == f3825k;
            this.f3831f = obj;
        }
        if (z10) {
            k.c.g().c(this.f3835j);
        }
    }

    public void m(u uVar) {
        b("removeObserver");
        c cVar = (c) this.f3827b.u(uVar);
        if (cVar == null) {
            return;
        }
        cVar.i();
        cVar.h(false);
    }

    protected void n(Object obj) {
        b("setValue");
        this.f3832g++;
        this.f3830e = obj;
        e(null);
    }
}
