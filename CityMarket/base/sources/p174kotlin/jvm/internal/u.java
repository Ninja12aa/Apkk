package p174kotlin.jvm.internal;

import p174kotlin.reflect.b;
import p174kotlin.reflect.i;
import p174kotlin.reflect.l;

/* JADX INFO: compiled from: MutablePropertyReference1.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class u extends w implements i {
    public u() {
    }

    public u(Object obj) {
        super(obj);
    }

    public u(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // p174kotlin.reflect.j
    public final l.a c() {
        return ((i) getReflected()).c();
    }

    @Override // p174kotlin.jvm.internal.AbstractC2982f
    public final b computeReflected() {
        return J.f31221a.d(this);
    }

    @Override // p174kotlin.reflect.h
    public final i.a g() {
        return ((i) getReflected()).g();
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return get(obj);
    }
}
