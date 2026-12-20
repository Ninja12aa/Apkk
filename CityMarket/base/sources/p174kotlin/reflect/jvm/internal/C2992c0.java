package p174kotlin.reflect.jvm.internal;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.renderer.m;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2992c0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2992c0 f31398a = new C2992c0();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        e descriptor = (e) obj;
        KDeclarationContainerImpl.a aVar = KDeclarationContainerImpl.f31323a;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m.f32546d.w(descriptor));
        sb2.append(" | ");
        d1.f31445a.getClass();
        sb2.append(d1.c(descriptor).getF32873b());
        return sb2.toString();
    }
}
