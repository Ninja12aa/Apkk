package p174kotlin.reflect.jvm.internal;

import p174kotlin.jvm.functions.Function2;
import p394yd.AbstractC3377o;
import p394yd.C3376n;

/* JADX INFO: loaded from: classes3.dex */
public class Z implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Z f31392a = new Z();

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        KDeclarationContainerImpl.a aVar = KDeclarationContainerImpl.f31323a;
        Integer numB = C3376n.b((AbstractC3377o) obj, (AbstractC3377o) obj2);
        return Integer.valueOf(numB != null ? numB.intValue() : 0);
    }
}
