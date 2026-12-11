package k3;

import java.util.concurrent.Executor;
import r3.I;

/* renamed from: k3.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1502o implements InterfaceC1503p, InterfaceC1493f, InterfaceC1492e, InterfaceC1490c {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10510S;

    /* renamed from: T, reason: collision with root package name */
    public final Executor f10511T;

    /* renamed from: U, reason: collision with root package name */
    public final Object f10512U;

    /* renamed from: V, reason: collision with root package name */
    public final Object f10513V;

    public C1502o(Executor executor, InterfaceC1490c interfaceC1490c) {
        this.f10510S = 0;
        this.f10512U = new Object();
        this.f10511T = executor;
        this.f10513V = interfaceC1490c;
    }

    @Override // k3.InterfaceC1503p
    public final void a(AbstractC1497j abstractC1497j) {
        switch (this.f10510S) {
            case 0:
                if (((C1504q) abstractC1497j).f10517d) {
                    synchronized (this.f10512U) {
                        try {
                            if (((InterfaceC1490c) this.f10513V) != null) {
                                this.f10511T.execute(new A3.a(this));
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
            case 1:
                synchronized (this.f10512U) {
                }
                this.f10511T.execute(new H.k(this, abstractC1497j));
                return;
            case 2:
                if (abstractC1497j.k() || ((C1504q) abstractC1497j).f10517d) {
                    return;
                }
                synchronized (this.f10512U) {
                    try {
                        if (((InterfaceC1492e) this.f10513V) != null) {
                            this.f10511T.execute(new I(this, abstractC1497j));
                        }
                    } finally {
                    }
                }
                return;
            case 3:
                if (abstractC1497j.k()) {
                    synchronized (this.f10512U) {
                        try {
                            if (((InterfaceC1493f) this.f10513V) != null) {
                                this.f10511T.execute(new H.k(this, abstractC1497j, (byte) 0));
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
            default:
                this.f10511T.execute(new I(this, abstractC1497j, (byte) 0));
                return;
        }
    }

    @Override // k3.InterfaceC1490c
    public void onCanceled() {
        ((C1504q) this.f10513V).r();
    }

    @Override // k3.InterfaceC1492e
    public void onFailure(Exception exc) {
        ((C1504q) this.f10513V).q(exc);
    }

    @Override // k3.InterfaceC1493f
    public void onSuccess(Object obj) {
        ((C1504q) this.f10513V).o(obj);
    }

    public C1502o(Executor executor, InterfaceC1491d interfaceC1491d) {
        this.f10510S = 1;
        this.f10512U = new Object();
        this.f10511T = executor;
        this.f10513V = interfaceC1491d;
    }

    public C1502o(Executor executor, InterfaceC1492e interfaceC1492e) {
        this.f10510S = 2;
        this.f10512U = new Object();
        this.f10511T = executor;
        this.f10513V = interfaceC1492e;
    }

    public C1502o(Executor executor, InterfaceC1493f interfaceC1493f) {
        this.f10510S = 3;
        this.f10512U = new Object();
        this.f10511T = executor;
        this.f10513V = interfaceC1493f;
    }

    public C1502o(Executor executor, InterfaceC1496i interfaceC1496i, C1504q c1504q) {
        this.f10510S = 4;
        this.f10511T = executor;
        this.f10512U = interfaceC1496i;
        this.f10513V = c1504q;
    }
}
