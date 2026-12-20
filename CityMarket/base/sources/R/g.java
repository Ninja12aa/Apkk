package R;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: Futures.java */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f6424a = new a();

    /* JADX INFO: compiled from: Futures.java */
    public class a implements p301t.a<Object, Object> {
        @Override // p301t.a
        public final Object apply(Object obj) {
            return obj;
        }
    }

    /* JADX INFO: compiled from: Futures.java */
    public static final class b<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Future<V> f6425a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c<? super V> f6426b;

        public b(Future<V> future, c<? super V> cVar) {
            this.f6425a = future;
            this.f6426b = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c<? super V> cVar = this.f6426b;
            try {
                cVar.onSuccess((Object) g.a(this.f6425a));
            } catch (Error e10) {
                e = e10;
                cVar.onFailure(e);
            } catch (RuntimeException e11) {
                e = e11;
                cVar.onFailure(e);
            } catch (ExecutionException e12) {
                Throwable cause = e12.getCause();
                if (cause == null) {
                    cVar.onFailure(e12);
                } else {
                    cVar.onFailure(cause);
                }
            }
        }

        public final String toString() {
            return b.class.getSimpleName() + "," + this.f6426b;
        }
    }

    private g() {
    }

    public static <V> V a(Future<V> future) {
        D0.f.g("Future was expected to be done, " + future, future.isDone());
        return (V) b(future);
    }

    public static <V> V b(Future<V> future) {
        V v10;
        boolean z10 = false;
        while (true) {
            try {
                v10 = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return v10;
    }

    public static j.c c(Object obj) {
        return obj == null ? j.c.f6431b : new j.c(obj);
    }

    public static <V> ListenableFuture<V> d(ListenableFuture<V> listenableFuture) {
        listenableFuture.getClass();
        return listenableFuture.isDone() ? listenableFuture : p111h0.b.a(new e(listenableFuture));
    }

    public static void e(boolean z10, ListenableFuture listenableFuture, a aVar, h0.b.a aVar2, androidx.camera.core.impl.utils.executor.b bVar) {
        listenableFuture.getClass();
        aVar.getClass();
        aVar2.getClass();
        bVar.getClass();
        listenableFuture.c(new b(listenableFuture, new h(aVar2, aVar)), bVar);
        if (z10) {
            i iVar = new i(listenableFuture);
            androidx.camera.core.impl.utils.executor.b bVarA = androidx.camera.core.impl.utils.executor.a.a();
            p111h0.e<Void> eVar = aVar2.f28626c;
            if (eVar != null) {
                eVar.c(iVar, bVarA);
            }
        }
    }

    public static R.b f(ListenableFuture listenableFuture, R.a aVar, Executor executor) {
        R.b bVar = new R.b(aVar, listenableFuture);
        listenableFuture.c(bVar, executor);
        return bVar;
    }
}
