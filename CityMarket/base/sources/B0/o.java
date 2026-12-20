package B0;

import android.os.Handler;
import androidx.annotation.NonNull;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: RequestExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public class o<T> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Callable<T> f352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final D0.a<T> f353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Handler f354c;

    /* JADX INFO: compiled from: RequestExecutor.java */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ D0.a f355a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f356b;

        public a(o oVar, D0.a aVar, Object obj) {
            this.f355a = aVar;
            this.f356b = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            this.f355a.accept(this.f356b);
        }
    }

    public o(@NonNull Handler handler, @NonNull Callable<T> callable, @NonNull D0.a<T> aVar) {
        this.f352a = callable;
        this.f353b = aVar;
        this.f354c = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        T tCall;
        try {
            tCall = this.f352a.call();
        } catch (Exception unused) {
            tCall = null;
        }
        this.f354c.post(new a(this, this.f353b, tCall));
    }
}
