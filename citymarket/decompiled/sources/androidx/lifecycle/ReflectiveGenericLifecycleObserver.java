package androidx.lifecycle;

import androidx.lifecycle.b;
import androidx.lifecycle.i;

@Deprecated
/* loaded from: classes.dex */
class ReflectiveGenericLifecycleObserver implements m {

    /* renamed from: a, reason: collision with root package name */
    private final Object f3844a;

    /* renamed from: b, reason: collision with root package name */
    private final b.a f3845b;

    ReflectiveGenericLifecycleObserver(Object obj) {
        this.f3844a = obj;
        this.f3845b = b.f3868c.c(obj.getClass());
    }

    @Override // androidx.lifecycle.m
    public void c(o oVar, i.a aVar) {
        this.f3845b.a(oVar, aVar, this.f3844a);
    }
}
