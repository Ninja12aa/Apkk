package Jd;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Jd.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0870w implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f4031a;

    public C0870w(B b10) {
        this.f4031a = b10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        p174kotlin.reflect.jvm.internal.impl.name.f it = (p174kotlin.reflect.jvm.internal.impl.name.f) obj;
        int i10 = B.f3887v;
        Intrinsics.checkNotNullParameter(it, "it");
        return this.f4031a.N(it);
    }
}
