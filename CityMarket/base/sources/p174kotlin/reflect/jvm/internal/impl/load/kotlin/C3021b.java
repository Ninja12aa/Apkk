package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3021b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3021b f31733a = new C3021b();

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C3027h loadConstantFromProperty = (C3027h) obj;
        A it = (A) obj2;
        int i10 = AbstractC3024e.f31742d;
        Intrinsics.checkNotNullParameter(loadConstantFromProperty, "$this$loadConstantFromProperty");
        Intrinsics.checkNotNullParameter(it, "it");
        return loadConstantFromProperty.f31748c.get(it);
    }
}
