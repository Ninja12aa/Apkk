package Id;

import Md.InterfaceC0894a;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f3227a;

    public f(g gVar) {
        this.f3227a = gVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC0894a annotation = (InterfaceC0894a) obj;
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        Hd.e eVar = Hd.e.f2882a;
        g gVar = this.f3227a;
        k kVar = gVar.f3228a;
        eVar.getClass();
        return Hd.e.b(kVar, annotation, gVar.f3230c);
    }
}
