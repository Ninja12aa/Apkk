package p111h0;

import androidx.annotation.NonNull;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: CallbackToFutureAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f28624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d<T> f28625b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public e<Void> f28626c = e.t();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f28627d;

        public final boolean a(T t10) {
            this.f28627d = true;
            d<T> dVar = this.f28625b;
            boolean z10 = dVar != null && dVar.f28629b.q(t10);
            if (z10) {
                this.f28624a = null;
                this.f28625b = null;
                this.f28626c = null;
            }
            return z10;
        }

        public final void b() {
            this.f28627d = true;
            d<T> dVar = this.f28625b;
            if (dVar == null || !dVar.f28629b.cancel(true)) {
                return;
            }
            this.f28624a = null;
            this.f28625b = null;
            this.f28626c = null;
        }

        public final boolean c(@NonNull Throwable th) {
            this.f28627d = true;
            d<T> dVar = this.f28625b;
            boolean z10 = dVar != null && dVar.f28629b.r(th);
            if (z10) {
                this.f28624a = null;
                this.f28625b = null;
                this.f28626c = null;
            }
            return z10;
        }

        public final void finalize() {
            e<Void> eVar;
            d<T> dVar = this.f28625b;
            if (dVar != null) {
                d.a aVar = dVar.f28629b;
                if (!aVar.isDone()) {
                    aVar.r(new C0333b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f28624a));
                }
            }
            if (this.f28627d || (eVar = this.f28626c) == null) {
                return;
            }
            eVar.q(null);
        }
    }

    /* JADX INFO: renamed from: h0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    public static final class C0333b extends Throwable {
        public C0333b(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public final synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    public interface c<T> {
        Object f(@NonNull a<T> aVar);
    }

    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    public static final class d<T> implements ListenableFuture<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<a<T>> f28628a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f28629b = new a();

        /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
        public class a extends p111h0.a<T> {
            public a() {
            }

            @Override // p111h0.a
            public final String n() {
                a<T> aVar = d.this.f28628a.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f28624a + "]";
            }
        }

        public d(a<T> aVar) {
            this.f28628a = new WeakReference<>(aVar);
        }

        @Override // com.google.common.util.concurrent.ListenableFuture
        public final void c(@NonNull Runnable runnable, @NonNull Executor executor) {
            this.f28629b.c(runnable, executor);
        }

        @Override // java.util.concurrent.Future
        public final boolean cancel(boolean z10) {
            a<T> aVar = this.f28628a.get();
            boolean zCancel = this.f28629b.cancel(z10);
            if (zCancel && aVar != null) {
                aVar.f28624a = null;
                aVar.f28625b = null;
                aVar.f28626c.q(null);
            }
            return zCancel;
        }

        @Override // java.util.concurrent.Future
        public final T get() {
            return this.f28629b.get();
        }

        @Override // java.util.concurrent.Future
        public final T get(long j10, @NonNull TimeUnit timeUnit) {
            return this.f28629b.get(j10, timeUnit);
        }

        @Override // java.util.concurrent.Future
        public final boolean isCancelled() {
            return this.f28629b.f28602a instanceof h0.a.c;
        }

        @Override // java.util.concurrent.Future
        public final boolean isDone() {
            return this.f28629b.isDone();
        }

        public final String toString() {
            return this.f28629b.toString();
        }
    }

    private b() {
    }

    @NonNull
    public static d a(@NonNull c cVar) {
        a aVar = new a();
        d<T> dVar = new d<>(aVar);
        aVar.f28625b = dVar;
        aVar.f28624a = cVar.getClass();
        try {
            Object objF = cVar.f(aVar);
            if (objF != null) {
                aVar.f28624a = objF;
            }
        } catch (Exception e10) {
            dVar.f28629b.r(e10);
        }
        return dVar;
    }
}
