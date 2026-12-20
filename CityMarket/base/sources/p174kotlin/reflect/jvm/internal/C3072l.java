package p174kotlin.reflect.jvm.internal;

import Ed.C0610f;
import java.lang.reflect.Method;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3072l implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3072l f32863a = new C3072l();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Class<?> returnType = ((Method) obj).getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        return C0610f.b(returnType);
    }
}
