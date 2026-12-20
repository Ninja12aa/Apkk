package p174kotlin.reflect.jvm.internal.impl.builtins.functions;

import Zd.g;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p394yd.InterfaceC3364b;

/* JADX INFO: compiled from: FunctionClassScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull n storageManager, @NotNull b containingClass) {
        super(storageManager, containingClass);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingClass, "containingClass");
    }

    @Override // Zd.g
    @NotNull
    public final List<e> h() {
        InterfaceC3364b interfaceC3364b = this.f10405b;
        Intrinsics.d(interfaceC3364b, "null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
        b bVar = (b) interfaceC3364b;
        e.a aVar = e.a.f31488c;
        e eVar = bVar.f31479h;
        if (Intrinsics.a(eVar, aVar)) {
            d.f31485E.getClass();
            return C2979o.c(d.a.a(bVar, false));
        }
        if (!Intrinsics.a(eVar, e.d.f31491c)) {
            return EmptyList.f31207a;
        }
        d.f31485E.getClass();
        return C2979o.c(d.a.a(bVar, true));
    }
}
