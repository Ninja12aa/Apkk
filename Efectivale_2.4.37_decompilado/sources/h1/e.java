package h1;

import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.time.Clock;
import javax.inject.Provider;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f11943a;

    public e(Provider provider) {
        this.f11943a = provider;
    }

    public static com.google.android.datatransport.runtime.scheduling.jobscheduling.f a(Clock clock) {
        return (com.google.android.datatransport.runtime.scheduling.jobscheduling.f) e1.c.c(d.a(clock), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static e b(Provider provider) {
        return new e(provider);
    }

    @Override // javax.inject.Provider
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.google.android.datatransport.runtime.scheduling.jobscheduling.f get() {
        return a((Clock) this.f11943a.get());
    }
}
