package be;

import java.lang.reflect.Method;

/* loaded from: classes3.dex */
class b1 {

    /* renamed from: a, reason: collision with root package name */
    private final Method f5357a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f5358b;

    public b1(Method method, boolean z10) {
        this.f5358b = z10;
        this.f5357a = method;
    }

    public Object a(w wVar, Object obj) {
        if (obj != null) {
            return this.f5358b ? this.f5357a.invoke(obj, wVar.f().a()) : this.f5357a.invoke(obj, new Object[0]);
        }
        return null;
    }
}
