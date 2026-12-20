package Jd;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Jd.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0860l implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0862n f3998a;

    public C0860l(C0862n c0862n) {
        this.f3998a = c0862n;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        p174kotlin.reflect.jvm.internal.impl.types.checker.g it = (p174kotlin.reflect.jvm.internal.impl.types.checker.g) obj;
        int i10 = C0862n.f4000y;
        Intrinsics.checkNotNullParameter(it, "it");
        C0862n c0862n = this.f3998a;
        return new B(c0862n.f4004l, c0862n, c0862n.f4002j, c0862n.f4003k != null, c0862n.f4011s);
    }
}
