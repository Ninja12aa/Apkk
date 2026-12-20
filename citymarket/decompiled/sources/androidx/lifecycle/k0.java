package androidx.lifecycle;

import androidx.lifecycle.j0;

/* loaded from: classes.dex */
public abstract /* synthetic */ class k0 {
    public static i0 a(j0.b bVar, Class cls) {
        aa.k.f(cls, "modelClass");
        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
    }

    public static i0 b(j0.b bVar, Class cls, j0.a aVar) {
        aa.k.f(cls, "modelClass");
        aa.k.f(aVar, "extras");
        return bVar.create(cls);
    }
}
