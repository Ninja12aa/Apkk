package p174kotlin.jvm.internal;

import p174kotlin.reflect.b;
import p174kotlin.reflect.m;

/* JADX INFO: compiled from: PropertyReference2.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class C extends E implements m {
    public C() {
    }

    public C(Class cls, String str, String str2, int i10) {
        super(AbstractC2982f.NO_RECEIVER, cls, str, str2, i10);
    }

    @Override // p174kotlin.reflect.j
    public final m.a c() {
        return ((m) getReflected()).c();
    }

    @Override // p174kotlin.jvm.internal.AbstractC2982f
    public final b computeReflected() {
        return J.f31221a.g(this);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((D) this).c().call(obj, obj2);
    }
}
