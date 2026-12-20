package p174kotlin.jvm.internal;

import p174kotlin.reflect.b;
import p174kotlin.reflect.l;

/* JADX INFO: compiled from: PropertyReference1.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class A extends E implements l {
    public A() {
    }

    public A(Object obj) {
        super(obj);
    }

    public A(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // p174kotlin.reflect.j
    public final l.a c() {
        return ((l) getReflected()).c();
    }

    @Override // p174kotlin.jvm.internal.AbstractC2982f
    public final b computeReflected() {
        return J.f31221a.f(this);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return get(obj);
    }
}
