package androidx.lifecycle.viewmodel;

import androidx.lifecycle.viewmodel.CreationExtras;
import s5.f;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a extends CreationExtras {
    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // androidx.lifecycle.viewmodel.CreationExtras
    public Object a(CreationExtras.Key key) {
        h.f(key, "key");
        return b().get(key);
    }

    public final void c(CreationExtras.Key key, Object obj) {
        h.f(key, "key");
        b().put(key, obj);
    }

    public a(CreationExtras creationExtras) {
        h.f(creationExtras, "initialExtras");
        b().putAll(creationExtras.b());
    }

    public /* synthetic */ a(CreationExtras creationExtras, int i6, f fVar) {
        this((i6 & 1) != 0 ? CreationExtras.a.f3849b : creationExtras);
    }
}
