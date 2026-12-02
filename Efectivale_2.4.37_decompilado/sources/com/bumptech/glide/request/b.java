package com.bumptech.glide.request;

import com.bumptech.glide.request.RequestCoordinator;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b implements RequestCoordinator, Request {

    /* renamed from: a, reason: collision with root package name */
    private final RequestCoordinator f6703a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f6704b;

    /* renamed from: c, reason: collision with root package name */
    private volatile Request f6705c;

    /* renamed from: d, reason: collision with root package name */
    private volatile Request f6706d;

    /* renamed from: e, reason: collision with root package name */
    private RequestCoordinator.a f6707e;

    /* renamed from: f, reason: collision with root package name */
    private RequestCoordinator.a f6708f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f6709g;

    public b(Object obj, RequestCoordinator requestCoordinator) {
        RequestCoordinator.a aVar = RequestCoordinator.a.CLEARED;
        this.f6707e = aVar;
        this.f6708f = aVar;
        this.f6704b = obj;
        this.f6703a = requestCoordinator;
    }

    private boolean l() {
        RequestCoordinator requestCoordinator = this.f6703a;
        if (requestCoordinator != null && !requestCoordinator.k(this)) {
            return false;
        }
        return true;
    }

    private boolean m() {
        RequestCoordinator requestCoordinator = this.f6703a;
        if (requestCoordinator != null && !requestCoordinator.c(this)) {
            return false;
        }
        return true;
    }

    private boolean n() {
        RequestCoordinator requestCoordinator = this.f6703a;
        if (requestCoordinator != null && !requestCoordinator.f(this)) {
            return false;
        }
        return true;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void a(Request request) {
        synchronized (this.f6704b) {
            try {
                if (!request.equals(this.f6705c)) {
                    this.f6708f = RequestCoordinator.a.FAILED;
                    return;
                }
                this.f6707e = RequestCoordinator.a.FAILED;
                RequestCoordinator requestCoordinator = this.f6703a;
                if (requestCoordinator != null) {
                    requestCoordinator.a(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.Request
    public boolean b() {
        boolean z6;
        synchronized (this.f6704b) {
            try {
                if (!this.f6706d.b() && !this.f6705c.b()) {
                    z6 = false;
                }
                z6 = true;
            } finally {
            }
        }
        return z6;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean c(Request request) {
        boolean z6;
        synchronized (this.f6704b) {
            try {
                if (m() && request.equals(this.f6705c) && !b()) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            } finally {
            }
        }
        return z6;
    }

    @Override // com.bumptech.glide.request.Request
    public void clear() {
        synchronized (this.f6704b) {
            this.f6709g = false;
            RequestCoordinator.a aVar = RequestCoordinator.a.CLEARED;
            this.f6707e = aVar;
            this.f6708f = aVar;
            this.f6706d.clear();
            this.f6705c.clear();
        }
    }

    @Override // com.bumptech.glide.request.Request
    public boolean d(Request request) {
        if (request instanceof b) {
            b bVar = (b) request;
            if (this.f6705c != null ? this.f6705c.d(bVar.f6705c) : bVar.f6705c == null) {
                if (this.f6706d == null) {
                    if (bVar.f6706d == null) {
                        return true;
                    }
                } else if (this.f6706d.d(bVar.f6706d)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.request.Request
    public void e() {
        synchronized (this.f6704b) {
            try {
                if (!this.f6708f.b()) {
                    this.f6708f = RequestCoordinator.a.PAUSED;
                    this.f6706d.e();
                }
                if (!this.f6707e.b()) {
                    this.f6707e = RequestCoordinator.a.PAUSED;
                    this.f6705c.e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean f(Request request) {
        boolean z6;
        synchronized (this.f6704b) {
            try {
                if (!n() || (!request.equals(this.f6705c) && this.f6707e == RequestCoordinator.a.SUCCESS)) {
                    z6 = false;
                }
                z6 = true;
            } finally {
            }
        }
        return z6;
    }

    @Override // com.bumptech.glide.request.Request
    public boolean g() {
        boolean z6;
        synchronized (this.f6704b) {
            if (this.f6707e == RequestCoordinator.a.CLEARED) {
                z6 = true;
            } else {
                z6 = false;
            }
        }
        return z6;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator requestCoordinator;
        synchronized (this.f6704b) {
            try {
                RequestCoordinator requestCoordinator2 = this.f6703a;
                if (requestCoordinator2 != null) {
                    requestCoordinator = requestCoordinator2.getRoot();
                } else {
                    requestCoordinator = this;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return requestCoordinator;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void h(Request request) {
        synchronized (this.f6704b) {
            try {
                if (request.equals(this.f6706d)) {
                    this.f6708f = RequestCoordinator.a.SUCCESS;
                    return;
                }
                this.f6707e = RequestCoordinator.a.SUCCESS;
                RequestCoordinator requestCoordinator = this.f6703a;
                if (requestCoordinator != null) {
                    requestCoordinator.h(this);
                }
                if (!this.f6708f.b()) {
                    this.f6706d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    public void i() {
        synchronized (this.f6704b) {
            try {
                this.f6709g = true;
                try {
                    if (this.f6707e != RequestCoordinator.a.SUCCESS) {
                        RequestCoordinator.a aVar = this.f6708f;
                        RequestCoordinator.a aVar2 = RequestCoordinator.a.RUNNING;
                        if (aVar != aVar2) {
                            this.f6708f = aVar2;
                            this.f6706d.i();
                        }
                    }
                    if (this.f6709g) {
                        RequestCoordinator.a aVar3 = this.f6707e;
                        RequestCoordinator.a aVar4 = RequestCoordinator.a.RUNNING;
                        if (aVar3 != aVar4) {
                            this.f6707e = aVar4;
                            this.f6705c.i();
                        }
                    }
                    this.f6709g = false;
                } catch (Throwable th) {
                    this.f6709g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    public boolean isRunning() {
        boolean z6;
        synchronized (this.f6704b) {
            if (this.f6707e == RequestCoordinator.a.RUNNING) {
                z6 = true;
            } else {
                z6 = false;
            }
        }
        return z6;
    }

    @Override // com.bumptech.glide.request.Request
    public boolean j() {
        boolean z6;
        synchronized (this.f6704b) {
            if (this.f6707e == RequestCoordinator.a.SUCCESS) {
                z6 = true;
            } else {
                z6 = false;
            }
        }
        return z6;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean k(Request request) {
        boolean z6;
        synchronized (this.f6704b) {
            try {
                if (l() && request.equals(this.f6705c) && this.f6707e != RequestCoordinator.a.PAUSED) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            } finally {
            }
        }
        return z6;
    }

    public void o(Request request, Request request2) {
        this.f6705c = request;
        this.f6706d = request2;
    }
}
