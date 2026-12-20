package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.Arrays;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p093fe.g;
import p174kotlin.jvm.internal.Intrinsics;
import p409zd.o;

/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class B0 {
    @NotNull
    public static final Y a(@NotNull P p10) {
        Intrinsics.checkNotNullParameter(p10, "<this>");
        F0 f0P0 = p10.P0();
        Y y10 = f0P0 instanceof Y ? (Y) f0P0 : null;
        if (y10 != null) {
            return y10;
        }
        throw new IllegalStateException(("This is should be simple type: " + p10).toString());
    }

    @NotNull
    public static final Y b(@NotNull Y y10, @NotNull List<? extends w0> newArguments, @NotNull o0 newAttributes) {
        Intrinsics.checkNotNullParameter(y10, "<this>");
        Intrinsics.checkNotNullParameter(newArguments, "newArguments");
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        if (newArguments.isEmpty() && newAttributes == y10.L0()) {
            return y10;
        }
        if (newArguments.isEmpty()) {
            return y10.S0(newAttributes);
        }
        if (!(y10 instanceof g)) {
            return T.e(newAttributes, y10.M0(), newArguments, y10.N0(), null);
        }
        g gVar = (g) y10;
        gVar.getClass();
        Intrinsics.checkNotNullParameter(newArguments, "newArguments");
        String[] strArr = gVar.f27414g;
        return new g(gVar.f27409b, gVar.f27410c, gVar.f27411d, newArguments, gVar.f27413f, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static P c(P p10, List newArgumentsForUpperBound, p409zd.g newAnnotations, int i10) {
        if ((i10 & 2) != 0) {
            newAnnotations = p10.getAnnotations();
        }
        Intrinsics.checkNotNullParameter(p10, "<this>");
        Intrinsics.checkNotNullParameter(newArgumentsForUpperBound, "newArguments");
        Intrinsics.checkNotNullParameter(newAnnotations, "newAnnotations");
        Intrinsics.checkNotNullParameter(newArgumentsForUpperBound, "newArgumentsForUpperBound");
        if ((newArgumentsForUpperBound.isEmpty() || newArgumentsForUpperBound == p10.K0()) && newAnnotations == p10.getAnnotations()) {
            return p10;
        }
        o0 o0VarL0 = p10.L0();
        if ((newAnnotations instanceof o) && ((o) newAnnotations).isEmpty()) {
            p409zd.g.f38359k3.getClass();
            newAnnotations = zd.g.a.f38361b;
        }
        o0 o0VarC = J.c(o0VarL0, newAnnotations);
        F0 f0P0 = p10.P0();
        if (f0P0 instanceof G) {
            G g10 = (G) f0P0;
            return T.b(b(g10.f32697b, newArgumentsForUpperBound, o0VarC), b(g10.f32698c, newArgumentsForUpperBound, o0VarC));
        }
        if (f0P0 instanceof Y) {
            return b((Y) f0P0, newArgumentsForUpperBound, o0VarC);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ Y d(Y y10, List list, o0 o0Var, int i10) {
        if ((i10 & 1) != 0) {
            list = y10.K0();
        }
        if ((i10 & 2) != 0) {
            o0Var = y10.L0();
        }
        return b(y10, list, o0Var);
    }
}
