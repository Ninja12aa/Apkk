package p046ce;

import p078ee.u;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p394yd.T;

/* JADX INFO: loaded from: classes3.dex */
public class r implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1520t f16833a;

    public r(AbstractC1520t abstractC1520t) {
        this.f16833a = abstractC1520t;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        b it = (b) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        u uVar = this.f16833a.f16836h;
        if (uVar != null) {
            return uVar;
        }
        T.a NO_SOURCE = T.f38018a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }
}
