package company.codeman.efectivale.injectors.components;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final a f11165a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11166b;

    private d(a aVar, Provider provider) {
        this.f11165a = aVar;
        this.f11166b = provider;
    }

    public static d a(a aVar, Provider provider) {
        return new d(aVar, provider);
    }

    public static b5.f c(a aVar, Context context) {
        return (b5.f) dagger.internal.c.e(aVar.c(context));
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b5.f get() {
        return c(this.f11165a, (Context) this.f11166b.get());
    }
}
