package p174kotlin.reflect.jvm.internal;

import Ed.C0610f;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class e1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e1 f31450a = new e1();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Class cls = (Class) obj;
        Intrinsics.c(cls);
        return C0610f.b(cls);
    }
}
