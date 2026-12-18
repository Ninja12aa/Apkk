package androidx.lifecycle;

import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract /* synthetic */ class x {
    public static w a(ViewModelProvider.Factory factory, Class cls) {
        s5.h.f(cls, "modelClass");
        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
    }

    public static w b(ViewModelProvider.Factory factory, Class cls, CreationExtras creationExtras) {
        s5.h.f(cls, "modelClass");
        s5.h.f(creationExtras, "extras");
        return factory.a(cls);
    }
}
