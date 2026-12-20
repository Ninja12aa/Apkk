package p174kotlin.reflect.jvm.internal.impl.resolve.constants;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p394yd.InterfaceC3385x;

/* JADX INFO: loaded from: classes3.dex */
public class h implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PrimitiveType f32643a;

    public h(PrimitiveType primitiveType) {
        this.f32643a = primitiveType;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC3385x it = (InterfaceC3385x) obj;
        i iVar = i.f32644a;
        Intrinsics.checkNotNullParameter(it, "it");
        Y yR = it.p().r(this.f32643a);
        Intrinsics.checkNotNullExpressionValue(yR, "getPrimitiveArrayKotlinType(...)");
        return yR;
    }
}
