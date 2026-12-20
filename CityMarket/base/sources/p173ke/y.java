package p173ke;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class y implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f31171a;

    public y(z zVar) {
        this.f31171a = zVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(this.f31171a.f31173b.getAndIncrement());
    }
}
