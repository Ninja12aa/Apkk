package e1;

import com.google.android.datatransport.runtime.dagger.Lazy;
import com.google.android.datatransport.runtime.dagger.internal.Factory;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class b implements Factory, Lazy {

    /* renamed from: b, reason: collision with root package name */
    private static final b f11695b = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private final Object f11696a;

    private b(Object obj) {
        this.f11696a = obj;
    }

    public static Factory a(Object obj) {
        return new b(c.c(obj, "instance cannot be null"));
    }

    @Override // javax.inject.Provider
    public Object get() {
        return this.f11696a;
    }
}
