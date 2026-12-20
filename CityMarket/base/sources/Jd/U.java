package Jd;

import java.util.ArrayList;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p394yd.InterfaceC3369g;

/* JADX INFO: loaded from: classes3.dex */
public class U implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f3936a;

    public U(W w10) {
        this.f3936a = w10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        p174kotlin.reflect.jvm.internal.impl.name.f name = (p174kotlin.reflect.jvm.internal.impl.name.f) obj;
        p174kotlin.reflect.j<Object>[] jVarArr = W.f3938m;
        Intrinsics.checkNotNullParameter(name, "name");
        ArrayList arrayList = new ArrayList();
        W w10 = this.f3936a;
        p220ne.a.a(arrayList, w10.f3944g.invoke(name));
        w10.n(arrayList, name);
        InterfaceC3369g interfaceC3369gQ = w10.q();
        int i10 = Td.i.f8218a;
        if (Td.i.n(interfaceC3369gQ, ClassKind.ANNOTATION_CLASS)) {
            return CollectionsKt.i0(arrayList);
        }
        Id.k kVar = w10.f3939b;
        return CollectionsKt.i0(kVar.f3236a.f3219r.c(kVar, arrayList));
    }
}
