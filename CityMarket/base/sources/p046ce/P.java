package p046ce;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.a;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p378xd.p;

/* JADX INFO: compiled from: suspendFunctionTypeUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f16760a = new c("kotlin.suspend");

    static {
        c cVar = p.f37456l;
        f fVarJ = f.j("suspend");
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        new a(cVar, fVarJ);
    }
}
