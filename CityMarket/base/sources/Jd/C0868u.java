package Jd;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Jd.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0868u implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0868u f4028a = new C0868u();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Md.p it = (Md.p) obj;
        int i10 = B.f3887v;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.I());
    }
}
