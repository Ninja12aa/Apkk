package company.codeman.efectivale.injectors.components;

import android.content.Context;
import dagger.internal.Factory;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class c implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final a f11164a;

    private c(a aVar) {
        this.f11164a = aVar;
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
        return c(this.f11164a);
    }
}
