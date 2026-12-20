package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import Bd.C0545m;
import java.util.List;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3385x;
import p394yd.T;

/* JADX INFO: loaded from: classes3.dex */
public class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f31537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f31538b;

    public e(g gVar, n nVar) {
        this.f31537a = gVar;
        this.f31538b = nVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        g.a aVar = g.f31540d;
        g gVar = this.f31537a;
        Function1<InterfaceC3385x, InterfaceC3369g> function1 = gVar.f31546b;
        InterfaceC3385x interfaceC3385x = gVar.f31545a;
        InterfaceC3369g interfaceC3369gInvoke = function1.invoke(interfaceC3385x);
        Modality modality = Modality.ABSTRACT;
        ClassKind classKind = ClassKind.INTERFACE;
        List listC = C2979o.c(interfaceC3385x.p().e());
        T.a aVar2 = T.f38018a;
        f fVar = g.f31543g;
        n nVar = this.f31538b;
        C0545m c0545m = new C0545m(interfaceC3369gInvoke, fVar, modality, classKind, listC, aVar2, false, nVar);
        c0545m.K0(new a(nVar, c0545m), EmptySet.f31178a, null);
        return c0545m;
    }
}
