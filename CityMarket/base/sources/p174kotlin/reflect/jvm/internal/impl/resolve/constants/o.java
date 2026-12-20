package p174kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.p;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import p174kotlin.reflect.jvm.internal.impl.types.B0;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.y0;
import p378xd.j;
import p394yd.InterfaceC3385x;

/* JADX INFO: loaded from: classes3.dex */
public class o implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IntegerLiteralTypeConstructor f32649a;

    public o(IntegerLiteralTypeConstructor integerLiteralTypeConstructor) {
        this.f32649a = integerLiteralTypeConstructor;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        IntegerLiteralTypeConstructor integerLiteralTypeConstructor = this.f32649a;
        Y yU = integerLiteralTypeConstructor.f32634b.p().k("Comparable").u();
        Intrinsics.checkNotNullExpressionValue(yU, "getDefaultType(...)");
        ArrayList arrayListI = p.i(B0.d(yU, C2979o.c(new y0(Variance.IN_VARIANCE, integerLiteralTypeConstructor.f32636d)), null, 2));
        InterfaceC3385x interfaceC3385x = integerLiteralTypeConstructor.f32634b;
        Intrinsics.checkNotNullParameter(interfaceC3385x, "<this>");
        j jVarP = interfaceC3385x.p();
        jVarP.getClass();
        Y yT = jVarP.t(PrimitiveType.INT);
        if (yT == null) {
            j.a(59);
            throw null;
        }
        j jVarP2 = interfaceC3385x.p();
        jVarP2.getClass();
        Y yT2 = jVarP2.t(PrimitiveType.LONG);
        if (yT2 == null) {
            j.a(60);
            throw null;
        }
        j jVarP3 = interfaceC3385x.p();
        jVarP3.getClass();
        Y yT3 = jVarP3.t(PrimitiveType.BYTE);
        if (yT3 == null) {
            j.a(57);
            throw null;
        }
        j jVarP4 = interfaceC3385x.p();
        jVarP4.getClass();
        Y yT4 = jVarP4.t(PrimitiveType.SHORT);
        if (yT4 == null) {
            j.a(58);
            throw null;
        }
        List listG = p.g(yT, yT2, yT3, yT4);
        if (!(listG instanceof Collection) || !listG.isEmpty()) {
            Iterator it = listG.iterator();
            while (it.hasNext()) {
                if (integerLiteralTypeConstructor.f32635c.contains((P) it.next())) {
                    Y yU2 = interfaceC3385x.p().k("Number").u();
                    if (yU2 != null) {
                        arrayListI.add(yU2);
                        break;
                    }
                    j.a(56);
                    throw null;
                }
            }
        }
        return arrayListI;
    }
}
