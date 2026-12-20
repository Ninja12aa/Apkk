package p174kotlin.reflect.jvm.internal.impl.load.java;

import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.C;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3011g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3011g f31670a = new C3011g();

    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z10;
        CallableMemberDescriptor it = (CallableMemberDescriptor) obj;
        C3012h c3012h = C3012h.f31671m;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof e) {
            C3012h.f31671m.getClass();
            SpecialGenericSignatures.f31635a.getClass();
            if (CollectionsKt.B(SpecialGenericSignatures.f31641g, C.b(it))) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
