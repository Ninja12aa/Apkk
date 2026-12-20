package p197m7;

import com.google.android.gms.internal.measurement.BinderC1707j5;
import com.google.android.gms.internal.measurement.C1590c6;
import com.google.android.gms.internal.measurement.C1860s6;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FirebaseAnalytics f33387a;

    public b(FirebaseAnalytics firebaseAnalytics) {
        Objects.requireNonNull(firebaseAnalytics);
        this.f33387a = firebaseAnalytics;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C1860s6 c1860s6 = this.f33387a.f21413a;
        c1860s6.getClass();
        BinderC1707j5 binderC1707j5 = new BinderC1707j5();
        c1860s6.a(new C1590c6(c1860s6, binderC1707j5));
        return binderC1707j5.M3(120000L);
    }
}
