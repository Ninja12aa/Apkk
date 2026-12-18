package company.codeman.efectivale.injectors.components;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class d implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final a f11166a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11167b;

    private d(a aVar, Provider provider) {
        this.f11166a = aVar;
        this.f11167b = provider;
    }

    public static d a(a aVar, Provider provider) {
        return new d(aVar, provider);
    }

    public static b5.h c(a aVar, Context context) {
        return (b5.h) dagger.internal.c.e(aVar.c(context));
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b5.h get() {
        return c(this.f11166a, (Context) this.f11167b.get());
    }
}
