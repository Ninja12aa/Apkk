package com.google.gson.internal;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class n extends p {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f11259b;

    public n(Method method) {
        this.f11259b = method;
    }

    @Override // com.google.gson.internal.p
    public final Object a(Class cls) {
        String w9 = b5.m.w(cls);
        if (w9 != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(w9));
        }
        return this.f11259b.invoke(null, cls, Object.class);
    }
}
