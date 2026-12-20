package p174kotlin.jvm.internal;

import p174kotlin.reflect.c;
import p174kotlin.reflect.f;

/* JADX INFO: compiled from: PropertyReference0Impl.java */
/* JADX INFO: loaded from: classes3.dex */
public class z extends y {
    public z(Class cls, String str, String str2, int i10) {
        super(AbstractC2982f.NO_RECEIVER, cls, str, str2, i10);
    }

    public z(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    public z(f fVar, String str, String str2) {
        super(AbstractC2982f.NO_RECEIVER, ((InterfaceC2983h) fVar).k(), str, str2, !(fVar instanceof c) ? 1 : 0);
    }

    @Override // p174kotlin.reflect.k
    public Object l() {
        return c().call(new Object[0]);
    }
}
