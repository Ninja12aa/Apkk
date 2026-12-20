package p174kotlin.reflect.jvm.internal;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2991c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2991c f31397a = new C2991c();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Class it = (Class) obj;
        C3003i c3003i = C3001h.f31459a;
        Intrinsics.checkNotNullParameter(it, "it");
        return new W(it);
    }
}
