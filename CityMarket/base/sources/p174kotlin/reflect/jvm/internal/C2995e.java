package p174kotlin.reflect.jvm.internal;

import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p315td.c;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2995e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2995e f31447a = new C2995e();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Class it = (Class) obj;
        C3003i c3003i = C3001h.f31459a;
        Intrinsics.checkNotNullParameter(it, "it");
        W wA = C3001h.a(it);
        EmptyList emptyList = EmptyList.f31207a;
        return c.a(wA, emptyList, false, emptyList);
    }
}
