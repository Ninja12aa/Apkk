package p174kotlin.reflect.jvm.internal;

import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.j;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2994d0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KDeclarationContainerImpl f31444a;

    public C2994d0(KDeclarationContainerImpl kDeclarationContainerImpl) {
        this.f31444a = kDeclarationContainerImpl;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = KDeclarationContainerImpl.b.f31326b;
        return X0.a(this.f31444a.k());
    }
}
