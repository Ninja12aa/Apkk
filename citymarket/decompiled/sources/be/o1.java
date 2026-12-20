package be;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
class o1 {

    /* renamed from: a, reason: collision with root package name */
    private final Annotation[] f5590a;

    /* renamed from: b, reason: collision with root package name */
    private final Method f5591b;

    /* renamed from: c, reason: collision with root package name */
    private final String f5592c;

    public o1(Method method) {
        this.f5590a = method.getDeclaredAnnotations();
        this.f5592c = method.getName();
        this.f5591b = method;
    }

    public Annotation[] a() {
        return this.f5590a;
    }

    public Method b() {
        return this.f5591b;
    }
}
