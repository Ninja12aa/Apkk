package T5;

import O2.M5;
import R5.r;
import java.util.ArrayList;
import s5.C1686n;
import t5.AbstractC1729h;
import w5.EnumC1877a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class e implements h {

    /* renamed from: H, reason: collision with root package name */
    public final v5.j f4274H;

    /* renamed from: L, reason: collision with root package name */
    public final int f4275L;

    /* renamed from: M, reason: collision with root package name */
    public final R5.a f4276M;

    public e(v5.j jVar, int i6, R5.a aVar) {
        this.f4274H = jVar;
        this.f4275L = i6;
        this.f4276M = aVar;
    }

    public abstract Object a(r rVar, v5.e eVar);

    @Override // S5.d
    public Object k(S5.e eVar, v5.e eVar2) {
        c cVar = new c(eVar, this, null, 0);
        U5.r rVar = new U5.r(eVar2, eVar2.getContext());
        Object a6 = M5.a(rVar, rVar, cVar);
        if (a6 == EnumC1877a.COROUTINE_SUSPENDED) {
            return a6;
        }
        return C1686n.f12852a;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        v5.k kVar = v5.k.f13850H;
        v5.j jVar = this.f4274H;
        if (jVar != kVar) {
            arrayList.add("context=" + jVar);
        }
        int i6 = this.f4275L;
        if (i6 != -3) {
            arrayList.add("capacity=" + i6);
        }
        R5.a aVar = R5.a.SUSPEND;
        R5.a aVar2 = this.f4276M;
        if (aVar2 != aVar) {
            arrayList.add("onBufferOverflow=" + aVar2);
        }
        return getClass().getSimpleName() + '[' + AbstractC1729h.q(arrayList, ", ", null, null, null, 62) + ']';
    }
}
