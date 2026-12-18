package company.codeman.efectivale.injectors.components;

import android.app.Application;
import dagger.internal.Factory;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class b implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final a f11164a;

    private b(a aVar) {
        this.f11164a = aVar;
    }

    public static b a(a aVar) {
        return new b(aVar);
    }

    public static Application c(a aVar) {
        return (Application) dagger.internal.c.e(aVar.a());
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Application get() {
        return c(this.f11164a);
    }
}
