package Jd;

import java.util.ArrayList;
import p174kotlin.Pair;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class C implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f3896a;

    public C(F f10) {
        this.f3896a = f10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        F f10 = this.f3896a;
        EmptyList<String> emptyListA = f10.f3901h.f3236a.f3213l.a(f10.f660e.f32390a.f32394a);
        ArrayList arrayList = new ArrayList();
        for (String str : emptyListA) {
            kotlin.reflect.jvm.internal.impl.name.b.a aVar = p174kotlin.reflect.jvm.internal.impl.name.b.f32384d;
            p174kotlin.reflect.jvm.internal.impl.name.c cVar = new p174kotlin.reflect.jvm.internal.impl.name.c(Xd.c.d(str).f9850a.replace('/', '.'));
            Intrinsics.checkNotNullExpressionValue(cVar, "getFqNameForTopLevelClassMaybeWithDollars(...)");
            aVar.getClass();
            p174kotlin.reflect.jvm.internal.impl.load.kotlin.x xVarA = p174kotlin.reflect.jvm.internal.impl.load.kotlin.w.a(f10.f3901h.f3236a.f3204c, kotlin.reflect.jvm.internal.impl.name.b.a.b(cVar), f10.f3902i);
            Pair pair = xVarA != null ? new Pair(str, xVarA) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return p174kotlin.collections.I.n(arrayList);
    }
}
