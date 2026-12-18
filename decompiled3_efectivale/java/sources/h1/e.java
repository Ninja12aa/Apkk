package h1;

import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.time.Clock;
import javax.inject.Provider;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class e implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f11940a;

    public e(Provider provider) {
        this.f11940a = provider;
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
        return a((Clock) this.f11940a.get());
    }
}
