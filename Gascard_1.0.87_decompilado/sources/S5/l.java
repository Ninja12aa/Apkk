package S5;

import O2.J7;
import o5.AbstractC1507D;
import o5.C1506C;
import o5.C1519h;
import o5.C1526o;
import s5.C1686n;
import v0.C1827a;
import w5.EnumC1877a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l implements e {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f4117H = 0;

    /* renamed from: L, reason: collision with root package name */
    public final Object f4118L;

    /* renamed from: M, reason: collision with root package name */
    public final Object f4119M;

    /* renamed from: Q, reason: collision with root package name */
    public final Object f4120Q;

    public l(G5.o oVar, e eVar, C1519h c1519h) {
        this.f4118L = oVar;
        this.f4119M = eVar;
        this.f4120Q = c1519h;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b3  */
    @Override // S5.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, v5.e eVar) {
        k kVar;
        int i6;
        l lVar;
        C1526o c1526o;
        int i7;
        switch (this.f4117H) {
            case 0:
                if (eVar instanceof k) {
                    kVar = (k) eVar;
                    int i8 = kVar.f4116a0;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        kVar.f4116a0 = i8 - Integer.MIN_VALUE;
                        Object obj2 = kVar.f4114Y;
                        EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                        i6 = kVar.f4116a0;
                        C1686n c1686n = C1686n.f12852a;
                        if (i6 == 0) {
                            if (i6 != 1) {
                                if (i6 != 2) {
                                    if (i6 != 3) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                } else {
                                    obj = kVar.f4113X;
                                    lVar = kVar.f4112Q;
                                    J7.b(obj2);
                                    if (!((Boolean) obj2).booleanValue()) {
                                        ((G5.o) lVar.f4118L).f1130H = true;
                                        e eVar2 = (e) lVar.f4119M;
                                        kVar.f4112Q = null;
                                        kVar.f4113X = null;
                                        kVar.f4116a0 = 3;
                                        if (eVar2.c(obj, kVar) == enumC1877a) {
                                            return enumC1877a;
                                        }
                                    }
                                    return c1686n;
                                }
                            }
                            J7.b(obj2);
                            return c1686n;
                        }
                        J7.b(obj2);
                        if (((G5.o) this.f4118L).f1130H) {
                            e eVar3 = (e) this.f4119M;
                            kVar.f4116a0 = 1;
                            if (eVar3.c(obj, kVar) == enumC1877a) {
                                return enumC1877a;
                            }
                            return c1686n;
                        }
                        C1519h c1519h = (C1519h) this.f4120Q;
                        kVar.f4112Q = this;
                        kVar.f4113X = obj;
                        kVar.f4116a0 = 2;
                        obj2 = c1519h.invoke(obj, kVar);
                        if (obj2 != enumC1877a) {
                            lVar = this;
                            if (!((Boolean) obj2).booleanValue()) {
                            }
                            return c1686n;
                        }
                        return enumC1877a;
                    }
                }
                kVar = new k(this, eVar);
                Object obj22 = kVar.f4114Y;
                EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
                i6 = kVar.f4116a0;
                C1686n c1686n2 = C1686n.f12852a;
                if (i6 == 0) {
                }
            case 1:
                Object b6 = T5.j.b((v5.j) this.f4118L, obj, this.f4119M, (T5.d) this.f4120Q, eVar);
                if (b6 != EnumC1877a.COROUTINE_SUSPENDED) {
                    return C1686n.f12852a;
                }
                return b6;
            default:
                if (eVar instanceof C1526o) {
                    c1526o = (C1526o) eVar;
                    int i9 = c1526o.f12280X;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        c1526o.f12280X = i9 - Integer.MIN_VALUE;
                        Object obj3 = c1526o.f12279Q;
                        EnumC1877a enumC1877a3 = EnumC1877a.COROUTINE_SUSPENDED;
                        i7 = c1526o.f12280X;
                        if (i7 == 0) {
                            if (i7 == 1) {
                                J7.b(obj3);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            J7.b(obj3);
                            e eVar4 = (e) this.f4119M;
                            Double d6 = (Double) AbstractC1507D.c(((C1827a) obj).c((v0.c) this.f4118L), ((C1506C) this.f4120Q).f12235M);
                            c1526o.f12280X = 1;
                            if (eVar4.c(d6, c1526o) == enumC1877a3) {
                                return enumC1877a3;
                            }
                        }
                        return C1686n.f12852a;
                    }
                }
                c1526o = new C1526o(this, eVar);
                Object obj32 = c1526o.f12279Q;
                EnumC1877a enumC1877a32 = EnumC1877a.COROUTINE_SUSPENDED;
                i7 = c1526o.f12280X;
                if (i7 == 0) {
                }
                return C1686n.f12852a;
        }
    }

    public l(e eVar, v0.c cVar, C1506C c1506c) {
        this.f4119M = eVar;
        this.f4118L = cVar;
        this.f4120Q = c1506c;
    }

    public l(e eVar, v5.j jVar) {
        this.f4118L = jVar;
        this.f4119M = U5.b.l(jVar);
        this.f4120Q = new T5.d(eVar, (v5.e) null, 2);
    }
}
