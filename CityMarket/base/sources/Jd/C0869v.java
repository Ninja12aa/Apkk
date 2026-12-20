package Jd;

import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Jd.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0869v implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p174kotlin.reflect.jvm.internal.impl.descriptors.g f4029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f4030b;

    public C0869v(p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar, B b10) {
        this.f4029a = gVar;
        this.f4030b = b10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        p174kotlin.reflect.jvm.internal.impl.name.f accessorName = (p174kotlin.reflect.jvm.internal.impl.name.f) obj;
        int i10 = B.f3887v;
        Intrinsics.checkNotNullParameter(accessorName, "accessorName");
        p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar = this.f4029a;
        if (Intrinsics.a(gVar.getName(), accessorName)) {
            return C2979o.c(gVar);
        }
        B b10 = this.f4030b;
        return CollectionsKt.V(b10.O(accessorName), b10.N(accessorName));
    }
}
