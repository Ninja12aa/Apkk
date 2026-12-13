package com.google.gson.internal;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class m extends p {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f11257b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f11258c;

    public m(int i9, Method method) {
        this.f11257b = method;
        this.f11258c = i9;
    }

    @Override // com.google.gson.internal.p
    public final Object a(Class cls) {
        String w9 = b5.m.w(cls);
        if (w9 != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(w9));
        }
        return this.f11257b.invoke(null, cls, Integer.valueOf(this.f11258c));
    }
}
