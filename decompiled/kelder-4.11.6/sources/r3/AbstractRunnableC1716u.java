package r3;

import B.AbstractC0020i;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* renamed from: r3.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC1716u extends F implements Runnable {

    /* renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ int f11690c0 = 0;

    /* renamed from: a0, reason: collision with root package name */
    public ListenableFuture f11691a0;

    /* renamed from: b0, reason: collision with root package name */
    public Object f11692b0;

    public AbstractRunnableC1716u(ListenableFuture listenableFuture, Object obj) {
        listenableFuture.getClass();
        this.f11691a0 = listenableFuture;
        obj.getClass();
        this.f11692b0 = obj;
    }

    @Override // r3.r
    public final void c() {
        ListenableFuture listenableFuture = this.f11691a0;
        if ((listenableFuture != null) & (this.f11687S instanceof C1701e)) {
            listenableFuture.cancel(p());
        }
        this.f11691a0 = null;
        this.f11692b0 = null;
    }

    @Override // r3.r
    public final String k() {
        String str;
        ListenableFuture listenableFuture = this.f11691a0;
        Object obj = this.f11692b0;
        String k6 = super.k();
        if (listenableFuture != null) {
            str = "inputFuture=[" + listenableFuture + "], ";
        } else {
            str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        if (obj == null) {
            if (k6 != null) {
                return AbstractC0020i.i(str, k6);
            }
            return null;
        }
        return str + "function=[" + obj + "]";
    }

    public abstract Object q(Object obj, Object obj2);

    public abstract void r(Object obj);

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture = this.f11691a0;
        Object obj = this.f11692b0;
        if (((this.f11687S instanceof C1701e) | (listenableFuture == null)) || (obj == null)) {
            return;
        }
        this.f11691a0 = null;
        if (listenableFuture.isCancelled()) {
            o(listenableFuture);
            return;
        }
        try {
            try {
                Object q2 = q(obj, K.b(listenableFuture));
                this.f11692b0 = null;
                r(q2);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    n(th);
                } finally {
                    this.f11692b0 = null;
                }
            }
        } catch (Error e6) {
            n(e6);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e7) {
            n(e7.getCause());
        } catch (Exception e8) {
            n(e8);
        }
    }
}
