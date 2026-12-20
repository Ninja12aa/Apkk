package p174kotlin.reflect.jvm.internal;

import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.j;

/* JADX INFO: loaded from: classes3.dex */
public class C implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f31285a;

    public C(W w10) {
        this.f31285a = w10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = W.a.f31375m;
        W w10 = this.f31285a;
        return w10.y(w10.a().u().s(), KDeclarationContainerImpl.MemberBelonginess.DECLARED);
    }
}
