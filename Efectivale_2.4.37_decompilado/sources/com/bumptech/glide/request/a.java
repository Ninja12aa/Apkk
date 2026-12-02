package com.bumptech.glide.request;

import com.bumptech.glide.request.RequestCoordinator;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a implements RequestCoordinator, Request {

    /* renamed from: a, reason: collision with root package name */
    private final Object f6697a;

    /* renamed from: b, reason: collision with root package name */
    private final RequestCoordinator f6698b;

    /* renamed from: c, reason: collision with root package name */
    private volatile Request f6699c;

    /* renamed from: d, reason: collision with root package name */
    private volatile Request f6700d;

    /* renamed from: e, reason: collision with root package name */
    private RequestCoordinator.a f6701e;

    /* renamed from: f, reason: collision with root package name */
    private RequestCoordinator.a f6702f;

    public a(Object obj, RequestCoordinator requestCoordinator) {
        RequestCoordinator.a aVar = RequestCoordinator.a.CLEARED;
        this.f6701e = aVar;
        this.f6702f = aVar;
        this.f6697a = obj;
        this.f6698b = requestCoordinator;
    }

    private boolean l(Request request) {
        RequestCoordinator.a aVar = this.f6701e;
        RequestCoordinator.a aVar2 = RequestCoordinator.a.FAILED;
        if (aVar != aVar2) {
            return request.equals(this.f6699c);
        }
        if (request.equals(this.f6700d)) {
            RequestCoordinator.a aVar3 = this.f6702f;
            if (aVar3 == RequestCoordinator.a.SUCCESS || aVar3 == aVar2) {
                return true;
            }
            return false;
        }
        return false;
    }

    private boolean m() {
        RequestCoordinator requestCoordinator = this.f6698b;
        if (requestCoordinator != null && !requestCoordinator.k(this)) {
            return false;
        }
        return true;
    }

    private boolean n() {
        RequestCoordinator requestCoordinator = this.f6698b;
        if (requestCoordinator != null && !requestCoordinator.c(this)) {
            return false;
        }
        return true;
    }

    private boolean o() {
        RequestCoordinator requestCoordinator = this.f6698b;
        if (requestCoordinator != null && !requestCoordinator.f(this)) {
            return false;
        }
        return true;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void a(Request request) {
        synchronized (this.f6697a) {
            try {
                if (!request.equals(this.f6700d)) {
                    this.f6701e = RequestCoordinator.a.FAILED;
                    RequestCoordinator.a aVar = this.f6702f;
                    RequestCoordinator.a aVar2 = RequestCoordinator.a.RUNNING;
                    if (aVar != aVar2) {
                        this.f6702f = aVar2;
                        this.f6700d.i();
                    }
                    return;
                }
                this.f6702f = RequestCoordinator.a.FAILED;
                RequestCoordinator requestCoordinator = this.f6698b;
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
        synchronized (this.f6697a) {
            try {
                if (!this.f6699c.b() && !this.f6700d.b()) {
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
        synchronized (this.f6697a) {
            try {
                if (n() && l(request)) {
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
        synchronized (this.f6697a) {
            try {
                RequestCoordinator.a aVar = RequestCoordinator.a.CLEARED;
                this.f6701e = aVar;
                this.f6699c.clear();
                if (this.f6702f != aVar) {
                    this.f6702f = aVar;
                    this.f6700d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    public boolean d(Request request) {
        if (request instanceof a) {
            a aVar = (a) request;
            if (this.f6699c.d(aVar.f6699c) && this.f6700d.d(aVar.f6700d)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.request.Request
    public void e() {
        synchronized (this.f6697a) {
            try {
                RequestCoordinator.a aVar = this.f6701e;
                RequestCoordinator.a aVar2 = RequestCoordinator.a.RUNNING;
                if (aVar == aVar2) {
                    this.f6701e = RequestCoordinator.a.PAUSED;
                    this.f6699c.e();
                }
                if (this.f6702f == aVar2) {
                    this.f6702f = RequestCoordinator.a.PAUSED;
                    this.f6700d.e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean f(Request request) {
        boolean o6;
        synchronized (this.f6697a) {
            o6 = o();
        }
        return o6;
    }

    @Override // com.bumptech.glide.request.Request
    public boolean g() {
        boolean z6;
        synchronized (this.f6697a) {
            try {
                RequestCoordinator.a aVar = this.f6701e;
                RequestCoordinator.a aVar2 = RequestCoordinator.a.CLEARED;
                if (aVar == aVar2 && this.f6702f == aVar2) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            } finally {
            }
        }
        return z6;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator requestCoordinator;
        synchronized (this.f6697a) {
            try {
                RequestCoordinator requestCoordinator2 = this.f6698b;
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
        synchronized (this.f6697a) {
            try {
                if (request.equals(this.f6699c)) {
                    this.f6701e = RequestCoordinator.a.SUCCESS;
                } else if (request.equals(this.f6700d)) {
                    this.f6702f = RequestCoordinator.a.SUCCESS;
                }
                RequestCoordinator requestCoordinator = this.f6698b;
                if (requestCoordinator != null) {
                    requestCoordinator.h(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    public void i() {
        synchronized (this.f6697a) {
            try {
                RequestCoordinator.a aVar = this.f6701e;
                RequestCoordinator.a aVar2 = RequestCoordinator.a.RUNNING;
                if (aVar != aVar2) {
                    this.f6701e = aVar2;
                    this.f6699c.i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    public boolean isRunning() {
        boolean z6;
        synchronized (this.f6697a) {
            try {
                RequestCoordinator.a aVar = this.f6701e;
                RequestCoordinator.a aVar2 = RequestCoordinator.a.RUNNING;
                if (aVar != aVar2 && this.f6702f != aVar2) {
                    z6 = false;
                }
                z6 = true;
            } finally {
            }
        }
        return z6;
    }

    @Override // com.bumptech.glide.request.Request
    public boolean j() {
        boolean z6;
        synchronized (this.f6697a) {
            try {
                RequestCoordinator.a aVar = this.f6701e;
                RequestCoordinator.a aVar2 = RequestCoordinator.a.SUCCESS;
                if (aVar != aVar2 && this.f6702f != aVar2) {
                    z6 = false;
                }
                z6 = true;
            } finally {
            }
        }
        return z6;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean k(Request request) {
        boolean z6;
        synchronized (this.f6697a) {
            try {
                if (m() && request.equals(this.f6699c)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            } finally {
            }
        }
        return z6;
    }

    public void p(Request request, Request request2) {
        this.f6699c = request;
        this.f6700d = request2;
    }
}
