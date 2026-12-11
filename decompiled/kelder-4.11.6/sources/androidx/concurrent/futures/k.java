package androidx.concurrent.futures;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public Object f5591a;

    /* renamed from: b, reason: collision with root package name */
    public n f5592b;

    /* renamed from: c, reason: collision with root package name */
    public p f5593c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f5594d;

    public final void a(Runnable runnable, Executor executor) {
        p pVar = this.f5593c;
        if (pVar != null) {
            pVar.addListener(runnable, executor);
        }
    }

    public final boolean b(Object obj) {
        this.f5594d = true;
        n nVar = this.f5592b;
        boolean z2 = nVar != null && nVar.f5597T.set(obj);
        if (z2) {
            this.f5591a = null;
            this.f5592b = null;
            this.f5593c = null;
        }
        return z2;
    }

    public final void c() {
        this.f5594d = true;
        n nVar = this.f5592b;
        if (nVar == null || !nVar.f5597T.cancel(true)) {
            return;
        }
        this.f5591a = null;
        this.f5592b = null;
        this.f5593c = null;
    }

    public final boolean d(Throwable th) {
        this.f5594d = true;
        n nVar = this.f5592b;
        boolean z2 = nVar != null && nVar.f5597T.setException(th);
        if (z2) {
            this.f5591a = null;
            this.f5592b = null;
            this.f5593c = null;
        }
        return z2;
    }

    public final void finalize() {
        p pVar;
        n nVar = this.f5592b;
        if (nVar != null) {
            m mVar = nVar.f5597T;
            if (!mVar.isDone()) {
                mVar.setException(new c("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f5591a, 1));
            }
        }
        if (this.f5594d || (pVar = this.f5593c) == null) {
            return;
        }
        pVar.set(null);
    }
}
