package androidx.lifecycle;

import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
