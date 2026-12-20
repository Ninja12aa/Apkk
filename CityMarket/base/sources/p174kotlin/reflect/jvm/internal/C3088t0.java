package p174kotlin.reflect.jvm.internal;

import Zd.l;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3088t0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3090u0 f32901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3090u0.a f32902b;

    public C3088t0(C3090u0 c3090u0, C3090u0.a aVar) {
        this.f32901a = c3090u0;
        this.f32902b = aVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = C3090u0.a.f32907g;
        C3090u0.a aVar = this.f32902b;
        aVar.getClass();
        j<Object> jVar = C3090u0.a.f32907g[1];
        Object objInvoke = aVar.f32909d.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        KDeclarationContainerImpl.MemberBelonginess memberBelonginess = KDeclarationContainerImpl.MemberBelonginess.DECLARED;
        return this.f32901a.y((l) objInvoke, memberBelonginess);
    }
}
