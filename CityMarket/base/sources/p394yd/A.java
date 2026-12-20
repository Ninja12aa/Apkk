package p394yd;

import java.util.List;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import p174kotlin.reflect.jvm.internal.impl.storage.n;

/* JADX INFO: loaded from: classes3.dex */
public class A implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f37995a;

    public A(B b10) {
        this.f37995a = b10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC3369g interfaceC3369gA;
        B.a aVar = (B.a) obj;
        Intrinsics.checkNotNullParameter(aVar, "<destruct>");
        b bVar = aVar.f38000a;
        if (bVar.f32387c) {
            throw new UnsupportedOperationException("Unresolved local class: " + bVar);
        }
        b bVarE = bVar.e();
        B b10 = this.f37995a;
        List<Integer> list = aVar.f38001b;
        if (bVarE == null || (interfaceC3369gA = b10.a(bVarE, CollectionsKt.D(list))) == null) {
            interfaceC3369gA = (InterfaceC3365c) ((LockBasedStorageManager.k) b10.f37998c).invoke(bVar.f32385a);
        }
        InterfaceC3369g interfaceC3369g = interfaceC3369gA;
        boolean zG = bVar.g();
        n nVar = b10.f37996a;
        f fVarF = bVar.f();
        Integer num = (Integer) CollectionsKt.firstOrNull(list);
        return new B.b(nVar, interfaceC3369g, fVarF, zG, num != null ? num.intValue() : 0);
    }
}
