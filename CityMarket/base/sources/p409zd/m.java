package p409zd;

import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class m implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f38369a = new m();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        g it = (g) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.A(it);
    }
}
