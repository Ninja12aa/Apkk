package Jd;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;

/* JADX INFO: loaded from: classes3.dex */
public class Z implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p174kotlin.reflect.jvm.internal.impl.name.f f3960a;

    public Z(p174kotlin.reflect.jvm.internal.impl.name.f fVar) {
        this.f3960a = fVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Zd.l it = (Zd.l) obj;
        int i10 = d0.f3974p;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.b(this.f3960a, NoLookupLocation.WHEN_GET_SUPER_MEMBERS);
    }
}
