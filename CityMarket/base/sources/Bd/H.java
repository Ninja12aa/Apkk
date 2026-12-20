package Bd;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class H implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f642a;

    public H(I i10) {
        this.f642a = i10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        I i10 = this.f642a;
        F f10 = i10.f647g;
        if (f10 == null) {
            StringBuilder sb2 = new StringBuilder("Dependencies of module ");
            String str = i10.getName().f32399a;
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            sb2.append(str);
            sb2.append(" were not set before querying module content");
            throw new AssertionError(sb2.toString());
        }
        i10.A0();
        List<I> list = f10.f638a;
        list.contains(i10);
        List<I> list2 = list;
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            ((I) it.next()).getClass();
        }
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            p394yd.D d10 = ((I) it2.next()).f648h;
            Intrinsics.c(d10);
            arrayList.add(d10);
        }
        return new C0546n(arrayList, "CompositeProvider@ModuleDescriptor for " + i10.getName());
    }
}
