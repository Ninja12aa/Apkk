package p174kotlin.jvm.internal;

import p174kotlin.reflect.c;
import p174kotlin.reflect.f;

/* JADX INFO: compiled from: MutablePropertyReference1Impl.java */
/* JADX INFO: loaded from: classes3.dex */
public class v extends u {
    public v(Class cls, String str, String str2, int i10) {
        super(AbstractC2982f.NO_RECEIVER, cls, str, str2, i10);
    }

    public v(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    public v(f fVar, String str, String str2) {
        super(AbstractC2982f.NO_RECEIVER, ((InterfaceC2983h) fVar).k(), str, str2, !(fVar instanceof c) ? 1 : 0);
    }

    public Object get(Object obj) {
        return c().call(obj);
    }
}
