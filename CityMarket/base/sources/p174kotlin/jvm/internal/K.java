package p174kotlin.jvm.internal;

import java.util.List;
import p174kotlin.reflect.c;
import p174kotlin.reflect.f;
import p174kotlin.reflect.g;
import p174kotlin.reflect.i;
import p174kotlin.reflect.k;
import p174kotlin.reflect.l;
import p174kotlin.reflect.m;
import p174kotlin.reflect.n;

/* JADX INFO: compiled from: ReflectionFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class K {
    public g a(o oVar) {
        return oVar;
    }

    public c b(Class cls) {
        return new ClassReference(cls);
    }

    public f c(Class cls) {
        return new PackageReference(cls, "");
    }

    public i d(u uVar) {
        return uVar;
    }

    public k e(y yVar) {
        return yVar;
    }

    public l f(A a10) {
        return a10;
    }

    public m g(C c10) {
        return c10;
    }

    public String h(InterfaceC2985n interfaceC2985n) {
        String string = interfaceC2985n.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String i(Lambda lambda) {
        return h(lambda);
    }

    public n j(c cVar, List list) {
        return new TypeReference(cVar, list, true);
    }
}
