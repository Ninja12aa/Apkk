package Td;

import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class v implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p220ne.l f8231a;

    public v(p220ne.l lVar) {
        this.f8231a = lVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Intrinsics.c(obj);
        this.f8231a.add(obj);
        return Unit.f31176a;
    }
}
