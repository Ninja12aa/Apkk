package o5;

import O2.J7;
import P5.InterfaceC0599t;
import android.content.Context;
import io.sentry.C1174q;
import java.util.List;
import kotlin.jvm.functions.Function2;
import s0.InterfaceC1650h;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o5.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1520i extends AbstractC1907g implements Function2 {

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ int f12257X;

    /* renamed from: Y, reason: collision with root package name */
    public int f12258Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ C1506C f12259Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ List f12260a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1520i(C1506C c1506c, List list, v5.e eVar, int i6) {
        super(2, eVar);
        this.f12257X = i6;
        this.f12259Z = c1506c;
        this.f12260a0 = list;
    }

    @Override // x5.AbstractC1901a
    public final v5.e e(Object obj, v5.e eVar) {
        switch (this.f12257X) {
            case 0:
                return new C1520i(this.f12259Z, this.f12260a0, eVar, 0);
            case 1:
                return new C1520i(this.f12259Z, this.f12260a0, eVar, 1);
            default:
                return new C1520i(this.f12259Z, this.f12260a0, eVar, 2);
        }
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        switch (this.f12257X) {
            case 0:
                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                int i6 = this.f12258Y;
                if (i6 != 0) {
                    if (i6 == 1) {
                        J7.b(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                J7.b(obj);
                Context context = this.f12259Z.f12233H;
                if (context != null) {
                    InterfaceC1650h a6 = AbstractC1507D.a(context);
                    C1519h c1519h = new C1519h(this.f12260a0, null, 0);
                    this.f12258Y = 1;
                    Object g6 = ((C1174q) a6).g(new v0.b(c1519h, null, 1), this);
                    if (g6 == enumC1877a) {
                        return enumC1877a;
                    }
                    return g6;
                }
                G5.i.i("context");
                throw null;
            case 1:
                EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
                int i7 = this.f12258Y;
                if (i7 != 0) {
                    if (i7 == 1) {
                        J7.b(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                J7.b(obj);
                this.f12258Y = 1;
                Object h6 = C1506C.h(this.f12259Z, this.f12260a0, this);
                if (h6 == enumC1877a2) {
                    return enumC1877a2;
                }
                return h6;
            default:
                EnumC1877a enumC1877a3 = EnumC1877a.COROUTINE_SUSPENDED;
                int i8 = this.f12258Y;
                if (i8 != 0) {
                    if (i8 == 1) {
                        J7.b(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                J7.b(obj);
                this.f12258Y = 1;
                Object h7 = C1506C.h(this.f12259Z, this.f12260a0, this);
                if (h7 == enumC1877a3) {
                    return enumC1877a3;
                }
                return h7;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC0599t interfaceC0599t = (InterfaceC0599t) obj;
        v5.e eVar = (v5.e) obj2;
        switch (this.f12257X) {
            case 0:
                return ((C1520i) e(interfaceC0599t, eVar)).h(C1686n.f12852a);
            case 1:
                return ((C1520i) e(interfaceC0599t, eVar)).h(C1686n.f12852a);
            default:
                return ((C1520i) e(interfaceC0599t, eVar)).h(C1686n.f12852a);
        }
    }
}
