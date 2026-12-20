package p174kotlin.reflect.jvm.internal;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.renderer.m;
import p394yd.M;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2990b0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2990b0 f31395a = new C2990b0();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        M descriptor = (M) obj;
        KDeclarationContainerImpl.a aVar = KDeclarationContainerImpl.f31323a;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m.f32546d.w(descriptor));
        sb2.append(" | ");
        d1.f31445a.getClass();
        sb2.append(d1.b(descriptor).getF32887f());
        return sb2.toString();
    }
}
