package z;

import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a implements ViewModelProvider.Factory {

    /* renamed from: a, reason: collision with root package name */
    private final d[] f15548a;

    public a(d... dVarArr) {
        h.f(dVarArr, "initializers");
        this.f15548a = dVarArr;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ w a(Class cls) {
        return x.a(this, cls);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public w b(Class cls, CreationExtras creationExtras) {
        h.f(cls, "modelClass");
        h.f(creationExtras, "extras");
        w wVar = null;
        for (d dVar : this.f15548a) {
            if (h.a(dVar.a(), cls)) {
                Object invoke = dVar.b().invoke(creationExtras);
                if (invoke instanceof w) {
                    wVar = (w) invoke;
                } else {
                    wVar = null;
                }
            }
        }
        if (wVar != null) {
            return wVar;
        }
        throw new IllegalArgumentException("No initializer set for given class " + cls.getName());
    }
}
