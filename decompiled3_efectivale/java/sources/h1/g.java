package h1;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.time.Clock;
import javax.inject.Provider;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class g implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f11941a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11942b;

    /* renamed from: c, reason: collision with root package name */
    private final Provider f11943c;

    /* renamed from: d, reason: collision with root package name */
    private final Provider f11944d;

    public g(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.f11941a = provider;
        this.f11942b = provider2;
        this.f11943c = provider3;
        this.f11944d = provider4;
    }

    public static g a(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new g(provider, provider2, provider3, provider4);
    }

    public static WorkScheduler c(Context context, EventStore eventStore, com.google.android.datatransport.runtime.scheduling.jobscheduling.f fVar, Clock clock) {
        return (WorkScheduler) e1.c.c(f.a(context, eventStore, fVar, clock), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public WorkScheduler get() {
        return c((Context) this.f11941a.get(), (EventStore) this.f11942b.get(), (com.google.android.datatransport.runtime.scheduling.jobscheduling.f) this.f11943c.get(), (Clock) this.f11944d.get());
    }
}
