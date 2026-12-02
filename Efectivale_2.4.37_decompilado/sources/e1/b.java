package e1;

import com.google.android.datatransport.runtime.dagger.Lazy;
import com.google.android.datatransport.runtime.dagger.internal.Factory;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b implements Factory, Lazy {

    /* renamed from: b, reason: collision with root package name */
    private static final b f11698b = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private final Object f11699a;

    private b(Object obj) {
        this.f11699a = obj;
    }

    public static Factory a(Object obj) {
        return new b(c.c(obj, "instance cannot be null"));
    }

    @Override // javax.inject.Provider
    public Object get() {
        return this.f11699a;
    }
}
