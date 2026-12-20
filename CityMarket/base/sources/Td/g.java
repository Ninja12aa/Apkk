package Td;

import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.InterfaceC3369g;

/* JADX INFO: loaded from: classes3.dex */
public class g implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p174kotlin.reflect.jvm.internal.impl.descriptors.a f8216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p174kotlin.reflect.jvm.internal.impl.descriptors.a f8217b;

    public g(p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar, p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar2) {
        this.f8216a = aVar;
        this.f8217b = aVar2;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC3369g interfaceC3369g = (InterfaceC3369g) obj2;
        p174kotlin.reflect.jvm.internal.impl.resolve.a aVar = p174kotlin.reflect.jvm.internal.impl.resolve.a.f32631a;
        return Boolean.valueOf(Intrinsics.a((InterfaceC3369g) obj, this.f8216a) && Intrinsics.a(interfaceC3369g, this.f8217b));
    }
}
