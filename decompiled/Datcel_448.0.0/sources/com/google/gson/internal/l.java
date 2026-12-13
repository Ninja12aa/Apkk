package com.google.gson.internal;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class l extends p {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f11255b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11256c;

    public l(Method method, Object obj) {
        this.f11255b = method;
        this.f11256c = obj;
    }

    @Override // com.google.gson.internal.p
    public final Object a(Class cls) {
        String w9 = b5.m.w(cls);
        if (w9 != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(w9));
        }
        return this.f11255b.invoke(this.f11256c, cls);
    }
}
