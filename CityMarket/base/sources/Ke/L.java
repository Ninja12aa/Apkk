package Ke;

import Je.AbstractC0874a;
import kotlinx.serialization.json.internal.WriteMode;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WriteMode.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class L {
    @NotNull
    public static final Ge.f a(@NotNull Ge.f descriptor, @NotNull Le.c module) {
        Ge.f fVarA;
        Ee.b bVarB;
        Intrinsics.checkNotNullParameter(descriptor, "<this>");
        Intrinsics.checkNotNullParameter(module, "module");
        if (!Intrinsics.a(descriptor.getF2488b(), Ge.k.a.f2502a)) {
            return descriptor.getF3248l() ? a(descriptor.m(0), module) : descriptor;
        }
        Intrinsics.checkNotNullParameter(module, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        p174kotlin.reflect.c<?> cVarA = Ge.b.a(descriptor);
        Ge.f fVarA2 = null;
        if (cVarA != null && (bVarB = module.b(cVarA, EmptyList.f31207a)) != null) {
            fVarA2 = bVarB.a();
        }
        return (fVarA2 == null || (fVarA = a(fVarA2, module)) == null) ? descriptor : fVarA;
    }

    @NotNull
    public static final WriteMode b(@NotNull Ge.f desc, @NotNull AbstractC0874a abstractC0874a) {
        Intrinsics.checkNotNullParameter(abstractC0874a, "<this>");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Ge.k f2488b = desc.getF2488b();
        if (f2488b instanceof Ge.d) {
            return WriteMode.POLY_OBJ;
        }
        if (Intrinsics.a(f2488b, Ge.l.b.f2505a)) {
            return WriteMode.LIST;
        }
        if (!Intrinsics.a(f2488b, Ge.l.c.f2506a)) {
            return WriteMode.OBJ;
        }
        Ge.f fVarA = a(desc.m(0), abstractC0874a.f4045b);
        Ge.k f2488b2 = fVarA.getF2488b();
        if ((f2488b2 instanceof Ge.e) || Intrinsics.a(f2488b2, Ge.k.b.f2503a)) {
            return WriteMode.MAP;
        }
        if (abstractC0874a.f4044a.f4073d) {
            return WriteMode.LIST;
        }
        throw s.c(fVarA);
    }
}
