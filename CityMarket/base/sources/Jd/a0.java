package Jd;

import java.util.Collection;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.InterfaceC3364b;

/* JADX INFO: loaded from: classes3.dex */
public class a0 implements ne.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f3962a = new a0();

    @Override // ne.b.c
    public final Iterable a(Object obj) {
        int i10 = d0.f3974p;
        Collection<p174kotlin.reflect.jvm.internal.impl.types.P> collectionN = ((InterfaceC3364b) obj).k().n();
        Intrinsics.checkNotNullExpressionValue(collectionN, "getSupertypes(...)");
        p252pe.e eVarL = p252pe.t.l(CollectionsKt.A(collectionN), b0.f3969a);
        Intrinsics.checkNotNullParameter(eVarL, "<this>");
        return new p252pe.r(eVarL);
    }
}
