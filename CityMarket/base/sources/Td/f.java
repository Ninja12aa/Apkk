package Td;

import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p394yd.InterfaceC3366d;
import p394yd.Y;

/* JADX INFO: loaded from: classes3.dex */
public class f implements kotlin.reflect.jvm.internal.impl.types.checker.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p174kotlin.reflect.jvm.internal.impl.descriptors.a f8214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p174kotlin.reflect.jvm.internal.impl.descriptors.a f8215c;

    public f(boolean z10, p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar, p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar2) {
        this.f8213a = z10;
        this.f8214b = aVar;
        this.f8215c = aVar2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.e.a
    public final boolean a(p0 c10, p0 c11) {
        p174kotlin.reflect.jvm.internal.impl.resolve.a aVar = p174kotlin.reflect.jvm.internal.impl.resolve.a.f32631a;
        Intrinsics.checkNotNullParameter(c10, "c1");
        Intrinsics.checkNotNullParameter(c11, "c2");
        if (Intrinsics.a(c10, c11)) {
            return true;
        }
        InterfaceC3366d interfaceC3366dQ = c10.q();
        InterfaceC3366d interfaceC3366dQ2 = c11.q();
        if (!(interfaceC3366dQ instanceof Y) || !(interfaceC3366dQ2 instanceof Y)) {
            return false;
        }
        g gVar = new g(this.f8214b, this.f8215c);
        return p174kotlin.reflect.jvm.internal.impl.resolve.a.f32631a.b((Y) interfaceC3366dQ, (Y) interfaceC3366dQ2, this.f8213a, gVar);
    }
}
