package p157je;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.F0;

/* JADX INFO: loaded from: classes3.dex */
public class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f30808a = new b();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        F0 f10 = (F0) obj;
        Intrinsics.c(f10);
        Intrinsics.checkNotNullParameter(f10, "<this>");
        return Boolean.valueOf(f10.M0() instanceof Ud.b);
    }
}
