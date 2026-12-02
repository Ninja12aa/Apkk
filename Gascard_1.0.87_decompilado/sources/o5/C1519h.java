package o5;

import O2.J7;
import java.util.List;
import kotlin.jvm.functions.Function2;
import s0.C1646d;
import s0.X;
import s5.C1686n;
import v0.C1827a;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o5.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1519h extends AbstractC1907g implements Function2 {

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ int f12254X;

    /* renamed from: Y, reason: collision with root package name */
    public /* synthetic */ Object f12255Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ Object f12256Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1519h(Object obj, v5.e eVar, int i6) {
        super(2, eVar);
        this.f12254X = i6;
        this.f12256Z = obj;
    }

    @Override // x5.AbstractC1901a
    public final v5.e e(Object obj, v5.e eVar) {
        switch (this.f12254X) {
            case 0:
                C1519h c1519h = new C1519h((List) this.f12256Z, eVar, 0);
                c1519h.f12255Y = obj;
                return c1519h;
            default:
                C1519h c1519h2 = new C1519h((X) this.f12256Z, eVar, 1);
                c1519h2.f12255Y = obj;
                return c1519h2;
        }
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        boolean z3;
        int i6 = this.f12254X;
        Object obj2 = this.f12256Z;
        switch (i6) {
            case 0:
                C1827a c1827a = (C1827a) this.f12255Y;
                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                J7.b(obj);
                List<String> list = (List) obj2;
                if (list != null) {
                    for (String str : list) {
                        G5.i.f("name", str);
                        v0.c cVar = new v0.c(str);
                        c1827a.b();
                        c1827a.f13683a.remove(cVar);
                    }
                } else {
                    c1827a.b();
                    c1827a.f13683a.clear();
                }
                return C1686n.f12852a;
            default:
                EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
                J7.b(obj);
                X x6 = (X) this.f12255Y;
                if ((x6 instanceof C1646d) && ((C1646d) x6).f12664a <= ((C1646d) ((X) obj2)).f12664a) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f12254X) {
            case 0:
                C1519h c1519h = (C1519h) e((C1827a) obj, (v5.e) obj2);
                C1686n c1686n = C1686n.f12852a;
                c1519h.h(c1686n);
                return c1686n;
            default:
                return ((C1519h) e((X) obj, (v5.e) obj2)).h(C1686n.f12852a);
        }
    }
}
