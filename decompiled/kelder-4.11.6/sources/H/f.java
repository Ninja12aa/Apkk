package H;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeoutException;
import k3.AbstractC1497j;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1743a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f1744b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1745c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1746d;

    public /* synthetic */ f(androidx.concurrent.futures.k kVar, ListenableFuture listenableFuture, long j) {
        this.f1745c = kVar;
        this.f1746d = listenableFuture;
        this.f1744b = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        AbstractC1497j lambda$log$3;
        switch (this.f1743a) {
            case 0:
                return Boolean.valueOf(((androidx.concurrent.futures.k) this.f1745c).d(new TimeoutException("Future[" + ((ListenableFuture) this.f1746d) + "] is not done within " + this.f1744b + " ms.")));
            default:
                lambda$log$3 = ((CrashlyticsCore) this.f1745c).lambda$log$3(this.f1744b, (String) this.f1746d);
                return lambda$log$3;
        }
    }

    public /* synthetic */ f(CrashlyticsCore crashlyticsCore, long j, String str) {
        this.f1745c = crashlyticsCore;
        this.f1744b = j;
        this.f1746d = str;
    }
}
