package p174kotlin.jvm.internal;

import p174kotlin.reflect.b;
import p174kotlin.reflect.k;

/* JADX INFO: compiled from: PropertyReference0.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class y extends E implements k {
    public y() {
    }

    public y(Object obj) {
        super(obj);
    }

    public y(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // p174kotlin.reflect.j
    public final k.a c() {
        return ((k) getReflected()).c();
    }

    @Override // p174kotlin.jvm.internal.AbstractC2982f
    public final b computeReflected() {
        return J.f31221a.e(this);
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        return l();
    }
}
