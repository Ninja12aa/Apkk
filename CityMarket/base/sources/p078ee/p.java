package p078ee;

import Bd.C0550s;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.c;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p394yd.T;

/* JADX INFO: loaded from: classes3.dex */
public class p implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n.c f27091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f27092b;

    public p(n.c cVar, n nVar) {
        this.f27091a = cVar;
        this.f27092b = nVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        f name = (f) obj;
        Intrinsics.checkNotNullParameter(name, "name");
        n.c cVar = this.f27091a;
        c cVar2 = (c) cVar.f27086a.get(name);
        if (cVar2 == null) {
            return null;
        }
        n nVar = this.f27092b;
        return C0550s.K0(nVar.f27066m.f16823a.f16802a, nVar, name, cVar.f27088c, new C2689a(nVar.f27066m.f16823a.f16802a, new r(nVar, cVar2)), T.f38018a);
    }
}
