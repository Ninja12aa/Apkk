package p174kotlin.reflect.jvm.internal.impl.types;

import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3055m implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC3056n f32821a;

    public C3055m(AbstractC3056n abstractC3056n) {
        this.f32821a = abstractC3056n;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        P it = (P) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f32821a.i(it);
        return Unit.f31176a;
    }
}
