package p174kotlin.reflect.jvm.internal.impl.load.java;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3014j implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3014j f31677a = new C3014j();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CallableMemberDescriptor it = (CallableMemberDescriptor) obj;
        C3015k c3015k = C3015k.f31678a;
        Intrinsics.checkNotNullParameter(it, "it");
        C3015k.f31678a.getClass();
        return Boolean.valueOf(C3015k.b(it));
    }
}
