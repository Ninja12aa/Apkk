package O;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Observable.java */
/* JADX INFO: loaded from: classes.dex */
public interface c0<T> {

    /* JADX INFO: compiled from: Observable.java */
    public interface a<T> {
        void a(T t10);

        void onError(Throwable th);
    }

    void a(a<? super T> aVar);

    ListenableFuture<T> b();

    void c(Executor executor, a<? super T> aVar);
}
