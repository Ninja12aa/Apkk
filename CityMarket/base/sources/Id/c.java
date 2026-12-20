package Id;

import org.jetbrains.annotations.NotNull;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.InterfaceC3365c;

/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public static k a(k kVar, InterfaceC3365c containingDeclaration, Md.g gVar, int i10) {
        if ((i10 & 2) != 0) {
            gVar = null;
        }
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        return new k(kVar.f3236a, gVar != null ? new m(kVar, containingDeclaration, gVar, 0) : kVar.f3237b, kotlin.m.a(LazyThreadSafetyMode.NONE, new a(kVar, containingDeclaration)));
    }

    @NotNull
    public static final k b(@NotNull k kVar, @NotNull p409zd.g additionalAnnotations) {
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        Intrinsics.checkNotNullParameter(additionalAnnotations, "additionalAnnotations");
        if (additionalAnnotations.isEmpty()) {
            return kVar;
        }
        return new k(kVar.f3236a, kVar.f3237b, kotlin.m.a(LazyThreadSafetyMode.NONE, new b(kVar, additionalAnnotations)));
    }
}
