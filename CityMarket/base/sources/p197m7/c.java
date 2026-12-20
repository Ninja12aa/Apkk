package p197m7;

import com.google.android.gms.internal.measurement.BinderC1707j5;
import com.google.android.gms.internal.measurement.C1607d6;
import com.google.android.gms.internal.measurement.C1860s6;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FirebaseAnalytics f33388a;

    public c(FirebaseAnalytics firebaseAnalytics) {
        Objects.requireNonNull(firebaseAnalytics);
        this.f33388a = firebaseAnalytics;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C1860s6 c1860s6 = this.f33388a.f21413a;
        c1860s6.getClass();
        BinderC1707j5 binderC1707j5 = new BinderC1707j5();
        c1860s6.a(new C1607d6(c1860s6, binderC1707j5));
        return (Long) BinderC1707j5.U3(binderC1707j5.T3(120000L), Long.class);
    }
}
