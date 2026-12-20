package u1;

import android.graphics.PointF;
import v1.c;

/* loaded from: classes.dex */
public class b0 implements n0 {

    /* renamed from: a, reason: collision with root package name */
    public static final b0 f34379a = new b0();

    private b0() {
    }

    @Override // u1.n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF a(v1.c cVar, float f10) {
        c.b p10 = cVar.p();
        if (p10 != c.b.BEGIN_ARRAY && p10 != c.b.BEGIN_OBJECT) {
            if (p10 == c.b.NUMBER) {
                PointF pointF = new PointF(((float) cVar.h()) * f10, ((float) cVar.h()) * f10);
                while (cVar.f()) {
                    cVar.w();
                }
                return pointF;
            }
            throw new IllegalArgumentException("Cannot convert json to point. Next token is " + p10);
        }
        return s.e(cVar, f10);
    }
}
