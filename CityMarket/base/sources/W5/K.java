package W5;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class K<TResult> extends Task<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8911a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G f8912b = new G();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f8914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Exception f8916f;

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final void a(@NonNull Executor executor, @NonNull InterfaceC1240e interfaceC1240e) {
        this.f8912b.a(new w(executor, interfaceC1240e));
        r();
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnCompleteListener(@NonNull OnCompleteListener<TResult> onCompleteListener) {
        this.f8912b.a(new y(C1247l.f8921a, onCompleteListener));
        r();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final void b(@NonNull Executor executor, @NonNull OnCompleteListener onCompleteListener) {
        this.f8912b.a(new y(executor, onCompleteListener));
        r();
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final K c(@NonNull InterfaceC1241f interfaceC1241f) {
        d(C1247l.f8921a, interfaceC1241f);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final K d(@NonNull Executor executor, @NonNull InterfaceC1241f interfaceC1241f) {
        this.f8912b.a(new A(executor, interfaceC1241f));
        r();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final K e(@NonNull InterfaceC1242g interfaceC1242g) {
        f(C1247l.f8921a, interfaceC1242g);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final K f(@NonNull Executor executor, @NonNull InterfaceC1242g interfaceC1242g) {
        this.f8912b.a(new C(executor, interfaceC1242g));
        r();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final <TContinuationResult> Task<TContinuationResult> g(@NonNull Executor executor, @NonNull InterfaceC1238c<TResult, TContinuationResult> interfaceC1238c) {
        K k10 = new K();
        this.f8912b.a(new s(executor, interfaceC1238c, k10));
        r();
        return k10;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Exception getException() {
        Exception exc;
        synchronized (this.f8911a) {
            exc = this.f8916f;
        }
        return exc;
    }

    @Override // com.google.android.gms.tasks.Task
    public final TResult getResult() {
        TResult tresult;
        synchronized (this.f8911a) {
            try {
                C3247p.j("Task is not yet complete", this.f8913c);
                if (this.f8914d) {
                    throw new CancellationException("Task is already canceled.");
                }
                Exception exc = this.f8916f;
                if (exc != null) {
                    throw new C1244i(exc);
                }
                tresult = (TResult) this.f8915e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tresult;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final <TContinuationResult> Task<TContinuationResult> h(@NonNull Executor executor, @NonNull InterfaceC1238c<TResult, Task<TContinuationResult>> interfaceC1238c) {
        K k10 = new K();
        this.f8912b.a(new u(executor, interfaceC1238c, k10));
        r();
        return k10;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Object i() {
        Object obj;
        synchronized (this.f8911a) {
            try {
                C3247p.j("Task is not yet complete", this.f8913c);
                if (this.f8914d) {
                    throw new CancellationException("Task is already canceled.");
                }
                if (IOException.class.isInstance(this.f8916f)) {
                    throw ((Throwable) IOException.class.cast(this.f8916f));
                }
                Exception exc = this.f8916f;
                if (exc != null) {
                    throw new C1244i(exc);
                }
                obj = this.f8915e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isSuccessful() {
        boolean z10;
        synchronized (this.f8911a) {
            try {
                z10 = false;
                if (this.f8913c && !this.f8914d && this.f8916f == null) {
                    z10 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean j() {
        return this.f8914d;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean k() {
        boolean z10;
        synchronized (this.f8911a) {
            z10 = this.f8913c;
        }
        return z10;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final <TContinuationResult> Task<TContinuationResult> l(@NonNull InterfaceC1245j<TResult, TContinuationResult> interfaceC1245j) {
        J j10 = C1247l.f8921a;
        K k10 = new K();
        this.f8912b.a(new E(j10, interfaceC1245j, k10));
        r();
        return k10;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final <TContinuationResult> Task<TContinuationResult> m(Executor executor, InterfaceC1245j<TResult, TContinuationResult> interfaceC1245j) {
        K k10 = new K();
        this.f8912b.a(new E(executor, interfaceC1245j, k10));
        r();
        return k10;
    }

    public final void n(Object obj) {
        synchronized (this.f8911a) {
            if (this.f8913c) {
                throw C1239d.a(this);
            }
            this.f8913c = true;
            this.f8915e = obj;
        }
        this.f8912b.b(this);
    }

    public final boolean o(Object obj) {
        synchronized (this.f8911a) {
            try {
                if (this.f8913c) {
                    return false;
                }
                this.f8913c = true;
                this.f8915e = obj;
                this.f8912b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void p(@NonNull Exception exc) {
        C3247p.i(exc, "Exception must not be null");
        synchronized (this.f8911a) {
            if (this.f8913c) {
                throw C1239d.a(this);
            }
            this.f8913c = true;
            this.f8916f = exc;
        }
        this.f8912b.b(this);
    }

    public final void q() {
        synchronized (this.f8911a) {
            try {
                if (this.f8913c) {
                    return;
                }
                this.f8913c = true;
                this.f8914d = true;
                this.f8912b.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r() {
        synchronized (this.f8911a) {
            try {
                if (this.f8913c) {
                    this.f8912b.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
