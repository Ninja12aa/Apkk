package Jd;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Jd.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0871x implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f4032a;

    public C0871x(B b10) {
        this.f4032a = b10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        p174kotlin.reflect.jvm.internal.impl.name.f it = (p174kotlin.reflect.jvm.internal.impl.name.f) obj;
        int i10 = B.f3887v;
        Intrinsics.checkNotNullParameter(it, "it");
        return this.f4032a.O(it);
    }
}
