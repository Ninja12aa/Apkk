package T5;

import R5.r;
import R5.t;
import s5.C1686n;
import w5.EnumC1877a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n implements S5.e {

    /* renamed from: H, reason: collision with root package name */
    public final t f4289H;

    public n(r rVar) {
        this.f4289H = rVar;
    }

    @Override // S5.e
    public final Object c(Object obj, v5.e eVar) {
        Object h6 = this.f4289H.h(obj, eVar);
        if (h6 == EnumC1877a.COROUTINE_SUSPENDED) {
            return h6;
        }
        return C1686n.f12852a;
    }
}
