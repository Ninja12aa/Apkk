package S5;

import kotlin.jvm.internal.Ref$ObjectRef;
import m0.InterfaceC1392a;
import s0.D;
import s0.M;
import s5.C1686n;
import w5.EnumC1877a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o implements e {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f4130H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f4131L;

    public /* synthetic */ o(int i6, Object obj) {
        this.f4130H = i6;
        this.f4131L = obj;
    }

    @Override // S5.e
    public final Object c(Object obj, v5.e eVar) {
        Object e5;
        switch (this.f4130H) {
            case 0:
                ((Ref$ObjectRef) this.f4131L).f11428H = obj;
                throw new T5.a(this);
            case 1:
                ((InterfaceC1392a) this.f4131L).accept(obj);
                return C1686n.f12852a;
            default:
                D d6 = (D) this.f4131L;
                if ((d6.f12607Z.q() instanceof M) || (e5 = D.e(d6, true, eVar)) != EnumC1877a.COROUTINE_SUSPENDED) {
                    return C1686n.f12852a;
                }
                return e5;
        }
    }
}
