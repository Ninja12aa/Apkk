package F0;

import G4.m;
import R4.p;
import X2.AbstractC0323t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class k extends K4.h implements p {

    /* renamed from: S, reason: collision with root package name */
    public /* synthetic */ Object f1483S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Set f1484T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Set set, I4.f fVar) {
        super(2, fVar);
        this.f1484T = set;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        k kVar = new k(this.f1484T, fVar);
        kVar.f1483S = obj;
        return kVar;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((k) create((G0.g) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        AbstractC0323t.b(obj);
        Set keySet = ((G0.g) this.f1483S).a().keySet();
        ArrayList arrayList = new ArrayList(m.i(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((G0.e) it.next()).f1696a);
        }
        LinkedHashSet linkedHashSet = l.f1485a;
        boolean z2 = true;
        Set set = this.f1484T;
        if (set != linkedHashSet) {
            if (set == null || !set.isEmpty()) {
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    if (!arrayList.contains((String) it2.next())) {
                        break;
                    }
                }
            }
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }
}
