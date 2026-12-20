package Jd;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class X implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final X f3958a = new X();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Md.p it = (Md.p) obj;
        int i10 = d0.f3974p;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.I());
    }
}
