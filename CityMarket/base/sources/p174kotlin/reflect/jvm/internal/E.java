package p174kotlin.reflect.jvm.internal;

import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.j;

/* JADX INFO: loaded from: classes3.dex */
public class E implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f31292a;

    public E(W w10) {
        this.f31292a = w10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = W.a.f31375m;
        W w10 = this.f31292a;
        return w10.y(w10.a().u().s(), KDeclarationContainerImpl.MemberBelonginess.INHERITED);
    }
}
