package p174kotlin.reflect.jvm.internal;

import Zd.l;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;

/* JADX INFO: loaded from: classes3.dex */
public class F implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f31294a;

    public F(W w10) {
        this.f31294a = w10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = W.a.f31375m;
        W w10 = this.f31294a;
        l lVarS = w10.a().S();
        Intrinsics.checkNotNullExpressionValue(lVarS, "getStaticScope(...)");
        return w10.y(lVarS, KDeclarationContainerImpl.MemberBelonginess.INHERITED);
    }
}
