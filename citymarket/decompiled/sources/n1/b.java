package n1;

import java.util.List;

/* loaded from: classes.dex */
public class b extends g {
    public b(List list) {
        super(list);
    }

    public int p() {
        return q(b(), d());
    }

    public int q(x1.a aVar, float f10) {
        Integer num;
        if (aVar.f35842b == null || aVar.f35843c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        x1.c cVar = this.f31467e;
        return (cVar == null || (num = (Integer) cVar.b(aVar.f35847g, aVar.f35848h.floatValue(), (Integer) aVar.f35842b, (Integer) aVar.f35843c, f10, e(), f())) == null) ? w1.d.c(w1.k.b(f10, 0.0f, 1.0f), ((Integer) aVar.f35842b).intValue(), ((Integer) aVar.f35843c).intValue()) : num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // n1.a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Integer i(x1.a aVar, float f10) {
        return Integer.valueOf(q(aVar, f10));
    }
}
