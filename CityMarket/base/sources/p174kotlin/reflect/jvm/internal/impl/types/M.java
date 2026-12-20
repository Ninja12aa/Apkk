package p174kotlin.reflect.jvm.internal.impl.types;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class M implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final M f32705a = new M();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        P it = (P) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }
}
