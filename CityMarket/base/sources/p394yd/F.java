package p394yd;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;

/* JADX INFO: loaded from: classes3.dex */
public class F implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f38006a;

    public F(c cVar) {
        this.f38006a = cVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        c it = (c) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.f32390a.c() && it.b().equals(this.f38006a));
    }
}
