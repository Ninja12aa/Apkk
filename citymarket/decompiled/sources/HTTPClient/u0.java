package HTTPClient;

/* loaded from: classes.dex */
class u0 extends Thread {

    /* renamed from: a, reason: collision with root package name */
    protected boolean f270a;

    /* renamed from: b, reason: collision with root package name */
    a[] f271b;

    /* renamed from: c, reason: collision with root package name */
    int f272c;

    class a {

        /* renamed from: d, reason: collision with root package name */
        x0 f276d;

        /* renamed from: a, reason: collision with root package name */
        boolean f273a = false;

        /* renamed from: b, reason: collision with root package name */
        boolean f274b = false;

        /* renamed from: c, reason: collision with root package name */
        boolean f275c = true;

        /* renamed from: e, reason: collision with root package name */
        a f277e = null;

        /* renamed from: f, reason: collision with root package name */
        a f278f = null;

        a(x0 x0Var) {
            this.f276d = x0Var;
        }

        void a() {
            if (this.f275c) {
                this.f274b = true;
            }
        }

        void b() {
            this.f275c = false;
            this.f273a = false;
            this.f274b = false;
            synchronized (u0.this.f271b) {
                try {
                    a aVar = this.f278f;
                    if (aVar == null) {
                        return;
                    }
                    a aVar2 = this.f277e;
                    aVar2.f278f = aVar;
                    this.f278f.f277e = aVar2;
                    this.f278f = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void c() {
            this.f274b = false;
            if (this.f273a) {
                return;
            }
            this.f273a = true;
            synchronized (u0.this.f271b) {
                try {
                    if (this.f275c) {
                        a aVar = this.f277e;
                        aVar.f278f = this.f278f;
                        this.f278f.f277e = aVar;
                        u0 u0Var = u0.this;
                        a aVar2 = u0Var.f271b[u0Var.f272c];
                        this.f277e = aVar2;
                        a aVar3 = aVar2.f278f;
                        this.f278f = aVar3;
                        aVar3.f277e = this;
                        this.f277e.f278f = this;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    u0(int i10) {
        super("SocketTimeout");
        this.f270a = true;
        try {
            setDaemon(true);
        } catch (SecurityException unused) {
        }
        setPriority(10);
        this.f271b = new a[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.f271b[i11] = new a(null);
            a aVar = this.f271b[i11];
            aVar.f278f = aVar;
            aVar.f277e = aVar;
        }
        this.f272c = 0;
    }

    public void a() {
        this.f270a = false;
    }

    public a b(x0 x0Var) {
        a aVar = new a(x0Var);
        synchronized (this.f271b) {
            a aVar2 = this.f271b[this.f272c];
            aVar.f277e = aVar2;
            a aVar3 = aVar2.f278f;
            aVar.f278f = aVar3;
            aVar3.f277e = aVar;
            aVar.f277e.f278f = aVar;
        }
        return aVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        a[] aVarArr;
        int i10;
        a aVar = null;
        while (this.f270a) {
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException unused) {
            }
            synchronized (this.f271b) {
                try {
                    a aVar2 = this.f271b[this.f272c];
                    while (true) {
                        aVar2 = aVar2.f277e;
                        aVarArr = this.f271b;
                        i10 = this.f272c;
                        if (aVar2 == aVarArr[i10]) {
                            break;
                        } else {
                            aVar2.f273a = false;
                        }
                    }
                    int i11 = i10 + 1;
                    this.f272c = i11;
                    if (i11 >= aVarArr.length) {
                        this.f272c = 0;
                    }
                    a aVar3 = aVarArr[this.f272c];
                    while (true) {
                        aVar3 = aVar3.f277e;
                        if (aVar3 == this.f271b[this.f272c]) {
                            break;
                        }
                        if (aVar3.f275c && !aVar3.f274b) {
                            a aVar4 = aVar3.f278f;
                            aVar3.b();
                            aVar3.f277e = aVar;
                            aVar = aVar3;
                            aVar3 = aVar4;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            while (aVar != null) {
                aVar.f276d.j(null);
                aVar = aVar.f277e;
            }
        }
    }
}
