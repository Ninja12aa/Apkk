package p174kotlin.reflect.jvm.internal.impl.resolve.constants;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;

/* JADX INFO: loaded from: classes3.dex */
public class p implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f32650a = new p();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        P it = (P) obj;
        IntegerLiteralTypeConstructor.Companion companion = IntegerLiteralTypeConstructor.f32632f;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }
}
