package p174kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.types.F0;

/* JADX INFO: loaded from: classes3.dex */
public class m implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f32767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f32768b;

    public m(n nVar, g gVar) {
        this.f32767a = nVar;
        this.f32768b = gVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        Iterable iterable = (List) this.f32767a.f32773e.getValue();
        if (iterable == null) {
            iterable = EmptyList.f31207a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(q.m(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(((F0) it.next()).O0(this.f32768b));
        }
        return arrayList;
    }
}
