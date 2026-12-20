package n1;

import java.util.List;

/* loaded from: classes.dex */
public class l extends g {

    /* renamed from: i, reason: collision with root package name */
    private final x1.d f31497i;

    public l(List list) {
        super(list);
        this.f31497i = new x1.d();
    }

    @Override // n1.a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public x1.d i(x1.a aVar, float f10) {
        Object obj;
        x1.d dVar;
        Object obj2 = aVar.f35842b;
        if (obj2 == null || (obj = aVar.f35843c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        x1.d dVar2 = (x1.d) obj2;
        x1.d dVar3 = (x1.d) obj;
        x1.c cVar = this.f31467e;
        if (cVar != null && (dVar = (x1.d) cVar.b(aVar.f35847g, aVar.f35848h.floatValue(), dVar2, dVar3, f10, e(), f())) != null) {
            return dVar;
        }
        this.f31497i.d(w1.k.i(dVar2.b(), dVar3.b(), f10), w1.k.i(dVar2.c(), dVar3.c(), f10));
        return this.f31497i;
    }
}
