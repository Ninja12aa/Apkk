package p174kotlin.reflect.jvm.internal;

import Ed.C0610f;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3076n implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3076n f32875a = new C3076n();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Class cls = (Class) obj;
        Intrinsics.c(cls);
        return C0610f.b(cls);
    }
}
