package Kd;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeFlexibility;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.E;
import p174kotlin.reflect.jvm.internal.impl.types.F;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.v0;
import p174kotlin.reflect.jvm.internal.impl.types.w0;
import p174kotlin.reflect.jvm.internal.impl.types.y0;
import p394yd.Y;

/* JADX INFO: compiled from: RawProjectionComputer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends E {

    /* JADX INFO: compiled from: RawProjectionComputer.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4412a;

        static {
            int[] iArr = new int[JavaTypeFlexibility.values().length];
            try {
                iArr[JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JavaTypeFlexibility.INFLEXIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4412a = iArr;
        }
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.E
    @NotNull
    public final w0 a(@NotNull Y parameter, @NotNull F typeAttr, @NotNull v0 typeParameterUpperBoundEraser, @NotNull P erasedUpperBound) {
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(typeAttr, "typeAttr");
        Intrinsics.checkNotNullParameter(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        Intrinsics.checkNotNullParameter(erasedUpperBound, "erasedUpperBound");
        if (!(typeAttr instanceof Kd.a)) {
            return super.a(parameter, typeAttr, typeParameterUpperBoundEraser, erasedUpperBound);
        }
        Kd.a aVarF = (Kd.a) typeAttr;
        if (!aVarF.f4398f) {
            aVarF = aVarF.f(JavaTypeFlexibility.INFLEXIBLE);
        }
        int i10 = a.f4412a[aVarF.f4397e.ordinal()];
        if (i10 == 1) {
            return new y0(Variance.INVARIANT, erasedUpperBound);
        }
        if (i10 != 2 && i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (!parameter.o().getAllowsOutPosition()) {
            return new y0(Variance.INVARIANT, Wd.e.e(parameter).o());
        }
        List<Y> parameters = erasedUpperBound.M0().getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        return !parameters.isEmpty() ? new y0(Variance.OUT_VARIANCE, erasedUpperBound) : D0.m(parameter, aVarF);
    }
}
