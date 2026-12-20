package n1;

import java.util.List;

/* loaded from: classes.dex */
public class f extends g {
    public f(List list) {
        super(list);
    }

    public int p() {
        return q(b(), d());
    }

    int q(x1.a aVar, float f10) {
        Integer num;
        if (aVar.f35842b == null || aVar.f35843c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        x1.c cVar = this.f31467e;
        return (cVar == null || (num = (Integer) cVar.b(aVar.f35847g, aVar.f35848h.floatValue(), (Integer) aVar.f35842b, (Integer) aVar.f35843c, f10, e(), f())) == null) ? w1.k.j(aVar.h(), aVar.e(), f10) : num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // n1.a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Integer i(x1.a aVar, float f10) {
        return Integer.valueOf(q(aVar, f10));
    }
}
