package p174kotlin.reflect.jvm.internal.impl.load.java;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.g;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.C;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3008d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f31656a;

    public C3008d(g gVar) {
        this.f31656a = gVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CallableMemberDescriptor it = (CallableMemberDescriptor) obj;
        C3009e c3009e = C3009e.f31668m;
        Intrinsics.checkNotNullParameter(it, "it");
        SpecialGenericSignatures.f31635a.getClass();
        return Boolean.valueOf(SpecialGenericSignatures.f31644j.containsKey(C.b(this.f31656a)));
    }
}
