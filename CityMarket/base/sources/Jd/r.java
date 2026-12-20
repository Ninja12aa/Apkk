package Jd;

import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public class r implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Id.k f4023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f4024b;

    public r(Id.k kVar, B b10) {
        this.f4023a = kVar;
        this.f4024b = b10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i10 = B.f3887v;
        Id.k kVar = this.f4023a;
        return CollectionsKt.l0(kVar.f3236a.f3225x.c(this.f4024b.f3888n, kVar));
    }
}
