package Nd;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.F0;

/* JADX INFO: loaded from: classes3.dex */
public class i0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i0 f5209a = new i0();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        F0 it = (F0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof Kd.i);
    }
}
