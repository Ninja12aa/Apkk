package O;

import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.utils.executor.SequentialExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: LiveDataObservable.java */
/* JADX INFO: loaded from: classes.dex */
public final class Y<T> implements c0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.z<a<T>> f5315a = new androidx.lifecycle.z<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f5316b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public X f5317c;

    /* JADX INFO: compiled from: LiveDataObservable.java */
    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f5318a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Throwable f5319b;

        private a(T t10, Throwable th) {
            this.f5318a = t10;
            this.f5319b = th;
        }

        public static a a(CameraInternal.State state) {
            return new a(state, null);
        }

        public final String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder("[Result: <");
            Throwable th = this.f5319b;
            if (th == null) {
                str = "Value: " + this.f5318a;
            } else {
                str = "Error: " + th;
            }
            return p246p8.a.h(str, ">]", sb2);
        }
    }

    @Override // O.c0
    public final void a(c0.a<? super T> aVar) {
        synchronized (this.f5316b) {
            this.f5316b.remove(aVar);
            if (this.f5316b.isEmpty()) {
                androidx.camera.core.impl.utils.executor.a.d().execute(new W(this, 0));
            }
        }
    }

    @Override // O.c0
    public final ListenableFuture<T> b() {
        return p111h0.b.a(new B.q(this, 11));
    }

    @Override // O.c0
    public final void c(Executor executor, c0.a<? super T> aVar) {
        synchronized (this.f5316b) {
            boolean zIsEmpty = this.f5316b.isEmpty();
            this.f5316b.put(aVar, executor);
            if (zIsEmpty) {
                androidx.camera.core.impl.utils.executor.a.d().execute(new W(this, 1));
            } else {
                ((SequentialExecutor) executor).execute(new A3.c(10, this, aVar));
            }
        }
    }
}
