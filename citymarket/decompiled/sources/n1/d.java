package n1;

import java.util.List;

/* loaded from: classes.dex */
public class d extends g {
    public d(List list) {
        super(list);
    }

    public float p() {
        return q(b(), d());
    }

    float q(x1.a aVar, float f10) {
        Float f11;
        if (aVar.f35842b == null || aVar.f35843c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        x1.c cVar = this.f31467e;
        return (cVar == null || (f11 = (Float) cVar.b(aVar.f35847g, aVar.f35848h.floatValue(), (Float) aVar.f35842b, (Float) aVar.f35843c, f10, e(), f())) == null) ? w1.k.i(aVar.g(), aVar.d(), f10) : f11.floatValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // n1.a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Float i(x1.a aVar, float f10) {
        return Float.valueOf(q(aVar, f10));
    }
}
