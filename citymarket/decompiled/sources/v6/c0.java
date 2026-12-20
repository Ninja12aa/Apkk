package v6;

import h2.q0;

/* loaded from: classes.dex */
class c0 extends Thread {

    /* renamed from: a, reason: collision with root package name */
    private boolean f34691a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f34692b;

    /* renamed from: c, reason: collision with root package name */
    private q0 f34693c;

    /* renamed from: d, reason: collision with root package name */
    private int f34694d;

    /* renamed from: e, reason: collision with root package name */
    private Object[] f34695e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f34696f;

    public c0(int i10) {
        super("SubmitThread-" + i10);
        this.f34691a = false;
        this.f34692b = false;
        this.f34696f = false;
    }

    public synchronized boolean a() {
        return this.f34692b;
    }

    public synchronized boolean b() {
        return this.f34696f;
    }

    public synchronized void c() {
        this.f34691a = true;
    }

    public synchronized void d(q0 q0Var, int i10, Object[] objArr) {
        this.f34693c = q0Var;
        this.f34694d = i10;
        this.f34695e = objArr;
        this.f34692b = true;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        synchronized (this) {
            this.f34696f = true;
        }
        while (!this.f34691a) {
            synchronized (this) {
                if (!this.f34692b) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                    if (this.f34691a) {
                        return;
                    }
                }
            }
            try {
                m6.u.a();
                this.f34693c.b(this.f34694d, this.f34695e);
                m6.u.b();
            } catch (Throwable th) {
                th.printStackTrace();
            }
            this.f34693c = null;
            this.f34695e = null;
            d0.a();
            Object[] c10 = d0.c();
            synchronized (this) {
                if (c10 != null) {
                    try {
                        d((q0) c10[0], ((Integer) c10[1]).intValue(), (Object[]) new h2.w((byte[]) c10[2]).d());
                    } finally {
                    }
                } else {
                    this.f34692b = false;
                }
            }
        }
    }
}
