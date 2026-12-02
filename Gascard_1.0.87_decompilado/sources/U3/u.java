package U3;

import java.lang.reflect.Method;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class u extends x {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f4484b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4485c;

    public u(int i6, Method method) {
        this.f4484b = method;
        this.f4485c = i6;
    }

    @Override // U3.x
    public final Object a(Class cls) {
        String f2 = io.sentry.internal.debugmeta.b.f(cls);
        if (f2 == null) {
            return this.f4484b.invoke(null, cls, Integer.valueOf(this.f4485c));
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(f2));
    }
}
