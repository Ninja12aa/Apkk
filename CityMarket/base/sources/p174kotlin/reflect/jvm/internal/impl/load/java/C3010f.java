package p174kotlin.reflect.jvm.internal.impl.load.java;

import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.C;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3010f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3010f f31669a = new C3010f();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CallableMemberDescriptor it = (CallableMemberDescriptor) obj;
        C3012h c3012h = C3012h.f31671m;
        Intrinsics.checkNotNullParameter(it, "it");
        C3012h.f31671m.getClass();
        SpecialGenericSignatures.f31635a.getClass();
        return Boolean.valueOf(CollectionsKt.B(SpecialGenericSignatures.f31641g, C.b(it)));
    }
}
