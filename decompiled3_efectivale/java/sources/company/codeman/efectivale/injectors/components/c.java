package company.codeman.efectivale.injectors.components;

import android.content.Context;
import dagger.internal.Factory;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class c implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final a f11165a;

    private c(a aVar) {
        this.f11165a = aVar;
    }

    public static c a(a aVar) {
        return new c(aVar);
    }

    public static Context c(a aVar) {
        return (Context) dagger.internal.c.e(aVar.b());
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Context get() {
        return c(this.f11165a);
    }
}
